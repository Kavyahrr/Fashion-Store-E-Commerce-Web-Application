<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<jsp:include page="/WEB-INF/views/partials/header.jsp" />
<jsp:include page="/WEB-INF/views/partials/navbar.jsp" />

<main class="product-details-page">
    <section class="product-details-card">

        <div class="details-image-wrap image-fallback">
            <img src="${pageContext.request.contextPath}/${product.imageUrl}"
                alt="${product.productName}"
                onerror="this.onerror=null; this.src='${pageContext.request.contextPath}/assets/images/fashion-placeholder.svg';">
        </div>

        <div class="details-content">
            <p class="hero-label">Fashion Store</p>
            <h1>${product.productName}</h1>
            <p class="details-price">₹${product.price}</p>
            <p class="details-description">${product.description}</p>

            <form action="${pageContext.request.contextPath}/cart" method="post" class="details-form">
                <input type="hidden" name="productId" value="${product.productId}">

                <div class="form-row">

                    <c:choose>
                        <c:when test="${product.categoryId == 5}">
                            <c:forEach var="size" items="${sizes}" varStatus="loop">
                                <c:if test="${loop.first}">
                                    <input type="hidden" name="sizeId" value="${size.sizeId}">
                                </c:if>
                            </c:forEach>
                        </c:when>

                        <c:otherwise>
                            <div class="form-group">
                                <label for="sizeId">Select Size</label>
                                <select name="sizeId" id="sizeId" required>
                                    <option value="">Choose size</option>
                                    <c:forEach var="size" items="${sizes}">
                                        <option value="${size.sizeId}">
                                            ${size.size} - Stock: ${size.stockQuantity}
                                        </option>
                                    </c:forEach>
                                </select>
                            </div>
                        </c:otherwise>
                    </c:choose>

                    <div class="form-group quantity-group">
                        <label for="quantity">Quantity</label>
                        <input type="number" id="quantity" name="quantity" value="1" min="1" required>
                    </div>
                </div>

                <button type="submit" class="primary-btn details-btn">Add to Cart</button>
            </form>

            <a href="${pageContext.request.contextPath}/products" class="back-link">Back to Products</a>
        </div>

    </section>
</main>

<jsp:include page="/WEB-INF/views/partials/footer.jsp" />
