<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<jsp:include page="/WEB-INF/views/partials/header.jsp" />
<jsp:include page="/WEB-INF/views/partials/navbar.jsp" />

<main class="auth-page">
    <section class="auth-card">
        <div class="auth-form-box">
            <p class="hero-label">Fashion Store</p>
            <h1>Create Account</h1>
            <p class="auth-subtitle">Join Fashion Store and start shopping.</p>

            <c:if test="${not empty errorMessage}">
                <p class="error-message">${errorMessage}</p>
            </c:if>

            <form action="${pageContext.request.contextPath}/register" method="post" class="auth-form">
                <div class="form-grid">
                    <input type="text" name="name" placeholder="Full Name" required>
                    <input type="email" name="email" placeholder="Email Address" required>
                    <input type="password" name="password" placeholder="Password" required>
                    <input type="text" name="phone" placeholder="Phone Number" required>
                </div>

                <textarea name="address" placeholder="Address" required></textarea>

                <button type="submit" class="primary-btn auth-btn">Sign Up</button>
            </form>

            <p class="auth-switch">
                Already have an account?
                <a href="${pageContext.request.contextPath}/login">Login</a>
            </p>
        </div>
    </section>
</main>

<jsp:include page="/WEB-INF/views/partials/footer.jsp" />
