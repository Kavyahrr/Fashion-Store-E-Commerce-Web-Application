<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<jsp:include page="partials/header.jsp" />
<jsp:include page="partials/navbar.jsp" />

<main class="page-wrapper">

	<section class="hero-section">
		<div class="hero-content">
			<p class="hero-label">New Season Collection</p>
			<h1>Find Your Everyday Fashion</h1>
			<p class="hero-text">Explore fresh styles for men, women, kids,
				footwear and accessories.</p>
			<a href="${pageContext.request.contextPath}/products"
				class="primary-btn">Shop Now</a>
		</div>
	</section>

	<section class="section-block">
		<div class="section-title-row">
			<h2>Shop by Category</h2>
		</div>

		<div class="category-grid">
			<c:forEach var="category" items="${categories}">
				<div class="category-card">
					<h3>${category.categoryName}</h3>
					<p>${category.description}</p>
					<a
						href="${pageContext.request.contextPath}/products?categoryId=${category.categoryId}">
						View Products </a>
				</div>
			</c:forEach>
		</div>
	</section>

	<section class="section-block">
		<div class="section-title-row">
			<h2>Latest Products</h2>
			<a href="${pageContext.request.contextPath}/products"
				class="text-link">View All</a>
		</div>

		<div class="product-grid">
			<c:forEach var="product" items="${latestProducts}">
				<div class="product-card">
					<div class="product-image-wrap image-fallback">
						<img src="${pageContext.request.contextPath}/${product.imageUrl}"
							alt="${product.productName}"
							onerror="this.onerror=null; this.src='${pageContext.request.contextPath}/assets/images/fashion-placeholder.svg';">

					</div>


					<div class="product-info">
						<h3>${product.productName}</h3>
						<p class="price">₹${product.price}</p>
						<a
							href="${pageContext.request.contextPath}/product-details?id=${product.productId}"
							class="small-btn"> View Details </a>
					</div>
				</div>
			</c:forEach>
		</div>
	</section>

</main>

<jsp:include page="partials/footer.jsp" />
