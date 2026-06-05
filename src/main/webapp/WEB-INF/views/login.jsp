<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<jsp:include page="/WEB-INF/views/partials/header.jsp" />
<jsp:include page="/WEB-INF/views/partials/navbar.jsp" />

<main class="auth-page">
    <section class="auth-card">
        <div class="auth-image login-image"></div>

        <div class="auth-form-box">
            <h1>Login Account</h1>
            <p class="auth-subtitle">Welcome back to Fashion Store.</p>

            <c:if test="${not empty successMessage}">
                <p class="success-message">${successMessage}</p>
            </c:if>

            <c:if test="${not empty errorMessage}">
                <p class="error-message">${errorMessage}</p>
            </c:if>

            <form action="${pageContext.request.contextPath}/login" method="post" class="auth-form">
                <input type="email" name="email" placeholder="Email Address" required>
                <input type="password" name="password" placeholder="Password" required>

                <button type="submit" class="primary-btn auth-btn">Log In</button>
            </form>

            <p class="auth-switch">
                Don’t have an account?
                <a href="${pageContext.request.contextPath}/register">Sign Up</a>
            </p>
        </div>
    </section>
</main>

<jsp:include page="/WEB-INF/views/partials/footer.jsp" />
