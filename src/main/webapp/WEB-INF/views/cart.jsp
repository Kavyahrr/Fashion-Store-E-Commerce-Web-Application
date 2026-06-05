<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<jsp:include page="/WEB-INF/views/partials/header.jsp" />
<jsp:include page="/WEB-INF/views/partials/navbar.jsp" />

<main class="cart-page">
    <section class="cart-header">
        <div>
            <p class="hero-label">Your Picks</p>
            <h1>Shopping Cart</h1>
        </div>

        <a href="${pageContext.request.contextPath}/products" class="text-link">
            Continue Shopping
        </a>
    </section>

    <c:choose>
        <c:when test="${empty cartItems}">
            <section class="empty-cart">
                <h2>Your cart is empty</h2>
                <p>Explore fresh fashion styles and add your favorites here.</p>

                <a href="${pageContext.request.contextPath}/products" class="primary-btn">
                    Shop Products
                </a>
            </section>
        </c:when>

        <c:otherwise>
            <section class="cart-layout">
                <div class="cart-items">
                    <c:forEach var="item" items="${cartItems}">
                        <article class="cart-item-card">
                            <div class="cart-item-image image-fallback">
                                <img src="${pageContext.request.contextPath}/${item.imageUrl}"
                                    alt="${item.productName}"
                                    onerror="this.onerror=null; this.src='${pageContext.request.contextPath}/assets/images/fashion-placeholder.svg';">
                            </div>

                            <div class="cart-item-info">
                                <h2>${item.productName}</h2>

                                <c:if test="${item.size != 'One Size'}">
                                    <p>Size: ${item.size}</p>
                                </c:if>

                                <p class="cart-price">₹${item.price}</p>
                            </div>

                            <form action="${pageContext.request.contextPath}/cart"
                                method="post" class="quantity-form">
                                <input type="hidden" name="action" value="update">
                                <input type="hidden" name="cartItemId" value="${item.cartItemId}">

                                <input type="number" name="quantity" value="${item.quantity}" min="1">

                                <button type="submit">Update</button>
                            </form>

                            <div class="cart-item-total">
                                <span>Total</span>
                                <strong>₹${item.itemTotal}</strong>
                            </div>

                            <form action="${pageContext.request.contextPath}/cart" method="post">
                                <input type="hidden" name="action" value="remove">
                                <input type="hidden" name="cartItemId" value="${item.cartItemId}">

                                <button type="submit" class="remove-btn">
                                    Remove
                                </button>
                            </form>
                        </article>
                    </c:forEach>
                </div>

                <aside class="cart-summary">
                    <h2>Order Summary</h2>

                    <div class="summary-row">
                        <span>Subtotal</span>
                        <strong>₹${cartTotal}</strong>
                    </div>

                    <div class="summary-row">
                        <span>Delivery</span>
                        <strong>Free</strong>
                    </div>

                    <div class="summary-total">
                        <span>Total</span>
                        <strong>₹${cartTotal}</strong>
                    </div>

                    <a href="${pageContext.request.contextPath}/checkout"
                        class="primary-btn checkout-btn">
                        Place Order
                    </a>
                </aside>
            </section>
        </c:otherwise>
    </c:choose>
</main>

<jsp:include page="/WEB-INF/views/partials/footer.jsp" />
