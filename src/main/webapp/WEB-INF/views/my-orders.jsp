<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<jsp:include page="/WEB-INF/views/partials/header.jsp" />
<jsp:include page="/WEB-INF/views/partials/navbar.jsp" />

<main class="orders-page">
    <section class="orders-header">
        <p class="hero-label">Purchase History</p>
        <h1>My Orders</h1>
    </section>

    <c:choose>
        <c:when test="${empty orders}">
            <section class="empty-orders">
                <h2>No orders yet</h2>
                <p>Your placed orders will appear here.</p>
                <a href="${pageContext.request.contextPath}/products" class="primary-btn">Start Shopping</a>
            </section>
        </c:when>

        <c:otherwise>
            <section class="orders-list">
                <c:forEach var="order" items="${orders}">
                    <article class="order-card">
                        <div>
                            <span class="order-label">Order ID</span>
                            <h2>#${order.orderId}</h2>
                        </div>

                        <div>
                            <span class="order-label">Date</span>
                            <p>${order.orderDate}</p>
                        </div>

                        <div>
                            <span class="order-label">Amount</span>
                            <p>₹${order.totalAmount}</p>
                        </div>

                        <div>
                            <span class="order-label">Payment</span>
                            <p>${order.paymentMethod}</p>
                        </div>

                        <div>
                            <span class="order-status">${order.orderStatus}</span>
                        </div>

                        <a href="${pageContext.request.contextPath}/order-details?id=${order.orderId}" class="small-btn">
                            View Details
                        </a>
                    </article>
                </c:forEach>
            </section>
        </c:otherwise>
    </c:choose>
</main>

<jsp:include page="/WEB-INF/views/partials/footer.jsp" />
