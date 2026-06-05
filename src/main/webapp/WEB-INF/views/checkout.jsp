<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<jsp:include page="/WEB-INF/views/partials/header.jsp" />
<jsp:include page="/WEB-INF/views/partials/navbar.jsp" />

<main class="payment-page">
    <form action="${pageContext.request.contextPath}/checkout" method="post" id="checkoutForm">

        <section class="payment-top">
            <a href="${pageContext.request.contextPath}/cart" class="back-button">‹</a>
            <h1>Payment Method</h1>
            <span>Step 2/2</span>
        </section>

        <section class="offer-strip">
            Secure payment for your Fashion Store order
        </section>

        <section class="payment-layout">
            <div class="payment-main">
                <h2>Select payment method</h2>

                <label class="payment-card">
                    <div class="payment-price">₹${cartTotal}</div>
                    <div class="payment-info">
                        <strong>Cash on Delivery</strong>
                        <small>Pay when your order arrives</small>
                    </div>
                    <input type="radio" name="paymentType" value="cod" checked>
                </label>

                <div class="payment-card online-card">
                    <label class="payment-row">
                        <div class="payment-price">₹${cartTotal}</div>
                        <div class="payment-info">
                            <strong>Pay Online</strong>
                            <small>GPay, PhonePe, Paytm and UPI</small>
                        </div>
                        <input type="radio" name="paymentType" value="gpay">
                    </label>

                    <div class="online-benefit">
                        Extra discount with bank offers
                        <span>Payment offers</span>
                    </div>

                    <div class="wallet-list">
                        <label class="wallet-option">
                            <span class="wallet-logo gpay">G</span>
                            <strong>GPay</strong>
                            <input type="radio" name="paymentType" value="gpay">
                        </label>

                        <label class="wallet-option">
                            <span class="wallet-logo phonepe">P</span>
                            <strong>PhonePe</strong>
                            <input type="radio" name="paymentType" value="phonepe">
                        </label>

                        <label class="wallet-option">
                            <span class="wallet-logo paytm">Pay</span>
                            <strong>Paytm</strong>
                            <input type="radio" name="paymentType" value="paytm">
                        </label>

                        <label class="wallet-option">
                            <span class="wallet-logo upi">UPI</span>
                            <strong>UPI</strong>
                            <input type="radio" name="paymentType" value="upi">
                        </label>
                    </div>
                </div>

                <div class="payment-card card-payment-card">
                    <label class="payment-row">
                        <div class="payment-price">₹${cartTotal}</div>
                        <div class="payment-info">
                            <strong>Debit/Credit Card</strong>
                            <small>Enter card details</small>
                        </div>
                        <input type="radio" name="paymentType" value="card">
                    </label>

                    <div class="card-fields" id="cardPanel">
                        <input type="text" name="cardNumber" placeholder="Card Number">
                        <input type="text" name="cardName" placeholder="Name on Card">
                        <input type="text" name="expiry" placeholder="MM/YY">
                        <input type="password" name="cvv" placeholder="CVV">
                    </div>
                </div>

                <section class="checkout-card">
                    <h2>Delivery Address</h2>
                    <p class="user-name">${user.name}</p>
                    <p class="address-text">${user.address}</p>
                    <p class="address-text">Phone: ${user.phone}</p>
                </section>

                <section class="checkout-card">
                    <h2>Items</h2>

                    <div class="checkout-items">
                        <c:forEach var="item" items="${cartItems}">
                            <div class="checkout-item">
                                <div class="checkout-item-image">
                                    <img
                                        src="${pageContext.request.contextPath}/${item.imageUrl}"
                                        alt="${item.productName}"
                                        onerror="this.onerror=null; this.src='${pageContext.request.contextPath}/assets/images/fashion-placeholder.svg';">
                                </div>

                                <div>
                                    <h3>${item.productName}</h3>
                                    <p>Size: ${item.size}</p>
                                    <p>Qty: ${item.quantity}</p>
                                </div>

                                <strong>₹${item.itemTotal}</strong>
                            </div>
                        </c:forEach>
                    </div>
                </section>
            </div>

            <aside class="payment-summary">
                <h2>Price Details</h2>

                <div class="summary-row">
                    <span>Total Amount</span>
                    <strong>₹${cartTotal}</strong>
                </div>

                <div class="summary-row">
                    <span>Delivery</span>
                    <strong>Free</strong>
                </div>

                <div class="summary-total">
                    <span>Payable Amount</span>
                    <strong>₹${cartTotal}</strong>
                </div>

                <button type="submit" class="place-order-btn">
                    Place Order
                </button>
            </aside>
        </section>
    </form>
</main>

<div class="payment-modal" id="paymentModal">
    <div class="payment-modal-box">
        <div class="loader"></div>
        <h2>Processing Payment</h2>
        <p>Please wait while we complete your payment.</p>
    </div>
</div>

<script src="${pageContext.request.contextPath}/assets/js/payment.js"></script>

<jsp:include page="/WEB-INF/views/partials/footer.jsp" />