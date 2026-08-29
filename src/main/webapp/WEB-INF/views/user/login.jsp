<%@ include file="../common/header.jspf" %>

<div class="auth-wrapper">
    <div class="auth-card">
        <h1 class="h3 mb-2">Login</h1>
        <p class="text-muted mb-4">Access your cart, checkout, and order history.</p>
        <form action="${ctx}/login" method="post" class="needs-validation" novalidate>
            <div class="mb-3">
                <label for="email" class="form-label">Email</label>
                <input type="email" class="form-control" id="email" name="email" value="${login.email}" required>
                <div class="invalid-feedback">Enter a valid email address.</div>
            </div>
            <div class="mb-3">
                <label for="password" class="form-label">Password</label>
                <input type="password" class="form-control" id="password" name="password" required>
                <div class="invalid-feedback">Password is required.</div>
            </div>
            <button type="submit" class="btn btn-dark w-100">Login</button>
        </form>
        <p class="text-center mt-4 mb-0">New customer? <a href="${ctx}/register">Create an account</a></p>
    </div>
</div>

<%@ include file="../common/footer.jspf" %>
