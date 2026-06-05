<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<jsp:include page="/WEB-INF/views/partials/header.jsp" />
<jsp:include page="/WEB-INF/views/partials/navbar.jsp" />

<main class="orders-page">
	<section class="orders-header">
		<p class="hero-label">Order Details</p>
		<h1>Order #${order.orderId}</h1>
	</section>

	<section class="order-detail-layout">
		<div class="order-detail-card">
			<h2>Order Summary</h2>

			<div class="detail-row">
				<span>Order Date</span> <strong>${order.orderDate}</strong>
			</div>

			<div class="detail-row">
				<span>Payment</span> <strong>${order.paymentMethod}</strong>
			</div>

			<div class="detail-row">
				<span>Status</span> <strong>${order.orderStatus}</strong>
			</div>

			<div class="detail-row total-row">
				<span>Total Amount</span> <strong>₹${order.totalAmount}</strong>
			</div>
		</div>

		<div class="order-items-panel">
			<h2>Items</h2>

			<c:forEach var="item" items="${orderItems}">
				<article class="order-item-row">
					<div class="order-item-image image-fallback">
						<img src="${pageContext.request.contextPath}/${item.imageUrl}"
							alt="${item.productName}"
							onerror="this.onerror=null; this.src='${pageContext.request.contextPath}/assets/images/fashion-placeholder.svg';">

					</div>
					<div>
						<h3>${item.productName}</h3>
						<p>Size: ${item.size}</p>
						<p>Qty: ${item.quantity}</p>
					</div>

					<div class="order-item-price">
						<span>Price</span> <strong>₹${item.price}</strong>
					</div>

					<div class="order-item-price">
						<span>Total</span> <strong>₹${item.itemTotal}</strong>
					</div>
				</article>
			</c:forEach>

			<a href="${pageContext.request.contextPath}/orders" class="text-link">Back
				to My Orders</a>
		</div>
	</section>
</main>

<jsp:include page="/WEB-INF/views/partials/footer.jsp" />
