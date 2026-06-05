<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<jsp:include page="/WEB-INF/views/partials/header.jsp" />
<jsp:include page="/WEB-INF/views/partials/navbar.jsp" />

<main class="product-page-layout">
    <div class="product-page-container">

        <aside class="left-filter-sidebar">
            <form action="${pageContext.request.contextPath}/products" method="get" class="left-filter-form">
                <h3>Filters</h3>

                <input class="filter-search-box" type="text" placeholder="Search in filters">

                <div class="filter-section">
                    <h4>Category</h4>
                    <c:forEach var="category" items="${categories}">
                        <label class="filter-option">
                            <input type="checkbox" name="categoryId" value="${category.categoryId}"
                                <c:if test="${selectedCategoryId == category.categoryId}">checked</c:if>>
                            <span>${category.categoryName}</span>
                        </label>
                    </c:forEach>
                </div>

                <div class="filter-section">
                    <h4>Price</h4>
                    <label class="filter-option">
                        <input type="radio" name="sortBy" value="price_low_high"
                            <c:if test="${selectedSortBy == 'price_low_high'}">checked</c:if>>
                        <span>Low to High</span>
                    </label>

                    <label class="filter-option">
                        <input type="radio" name="sortBy" value="price_high_low"
                            <c:if test="${selectedSortBy == 'price_high_low'}">checked</c:if>>
                        <span>High to Low</span>
                    </label>

                    <div class="filter-price-row">
                        <input type="number" name="minPrice" value="${selectedMinPrice}" placeholder="Min">
                        <input type="number" name="maxPrice" value="${selectedMaxPrice}" placeholder="Max">
                    </div>
                </div>

                <div class="filter-section">
                    <h4>Size</h4>
                    <div class="filter-size-row">
                        <label><input type="radio" name="size" value="S" <c:if test="${selectedSize == 'S'}">checked</c:if>><span>S</span></label>
                        <label><input type="radio" name="size" value="M" <c:if test="${selectedSize == 'M'}">checked</c:if>><span>M</span></label>
                        <label><input type="radio" name="size" value="L" <c:if test="${selectedSize == 'L'}">checked</c:if>><span>L</span></label>
                        <label><input type="radio" name="size" value="XL" <c:if test="${selectedSize == 'XL'}">checked</c:if>><span>XL</span></label>
                    </div>
                </div>

                <div class="filter-section">
                    <h4>Color</h4>
                    <div class="filter-color-row">
                        <span class="color-dot black"></span>
                        <span class="color-dot white"></span>
                        <span class="color-dot blue"></span>
                        <span class="color-dot red"></span>
                        <span class="color-dot green"></span>
                    </div>
                </div>

                <div class="filter-button-row">
                    <button type="submit">Apply</button>
                    <a href="${pageContext.request.contextPath}/products">Clear</a>
                </div>
            </form>
        </aside>

        <section class="right-product-section">
            <div class="right-product-header">
                <h2>Products For You</h2>
            </div>

            <div class="right-products-grid">
                <c:forEach var="product" items="${products}">
                    <div class="product-card">
                        <div class="product-image-wrap image-fallback">
                            <img src="${pageContext.request.contextPath}/${product.imageUrl}"
                                 alt="${product.productName}"
                                 onerror="this.onerror=null; this.src='${pageContext.request.contextPath}/assets/images/fashion-placeholder.svg';">
                        </div>

                        <div class="product-info">
                            <h3>${product.productName}</h3>
                            <p class="price">₹${product.price}</p>
                            <a href="${pageContext.request.contextPath}/product-details?id=${product.productId}" class="small-btn">
                                View Details
                            </a>
                        </div>
                    </div>
                </c:forEach>
            </div>
        </section>

    </div>
</main>

<jsp:include page="/WEB-INF/views/partials/footer.jsp" />
