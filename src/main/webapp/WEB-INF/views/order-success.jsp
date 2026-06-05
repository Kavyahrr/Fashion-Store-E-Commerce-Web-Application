<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<jsp:include page="/WEB-INF/views/partials/header.jsp" />
<jsp:include page="/WEB-INF/views/partials/navbar.jsp" />

<main class="order-success-page">
    <section class="order-success-card">
        <div class="success-mark">✓</div>

        <p class="success-label">Payment Complete</p>
        <h1>Order Placed Successfully</h1>
        <p class="success-text">Your order has been confirmed and will be processed shortly.</p>

        <div class="success-order-box">
            <span>Order ID</span>
            <strong>#${orderId}</strong>
        </div>

        <div class="success-actions">
            <a href="${pageContext.request.contextPath}/orders" class="success-primary-btn">
                View My Orders
            </a>

            <a href="${pageContext.request.contextPath}/products" class="success-secondary-btn">
                Continue Shopping
            </a>
        </div>
    </section>
</main>

<jsp:include page="/WEB-INF/views/partials/footer.jsp" />