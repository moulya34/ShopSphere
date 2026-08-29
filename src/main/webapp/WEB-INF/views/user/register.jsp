<%@ include file="../common/header.jspf" %>

<div class="auth-wrapper">
    <div class="auth-card">
        <h1 class="h3 mb-2">Create Account</h1>
        <p class="text-muted mb-4">Register to start shopping and track orders.</p>
        <form action="${ctx}/register" method="post" class="needs-validation" novalidate data-password-match>
            <div class="mb-3">
                <label for="fullName" class="form-label">Full Name</label>
                <input type="text" class="form-control" id="fullName" name="fullName" value="${registration.fullName}" required minlength="2">
                <div class="invalid-feedback">Full name is required.</div>
            </div>
            <div class="mb-3">
                <label for="email" class="form-label">Email</label>
                <input type="email" class="form-control" id="email" name="email" value="${registration.email}" required>
                <div class="invalid-feedback">Enter a valid email address.</div>
            </div>
            <div class="mb-3">
                <label for="password" class="form-label">Password</label>
                <input type="password" class="form-control" id="password" name="password" required minlength="6">
                <div class="invalid-feedback">Password must be at least 6 characters.</div>
            </div>
            <div class="mb-3">
                <label for="confirmPassword" class="form-label">Confirm Password</label>
                <input type="password" class="form-control" id="confirmPassword" name="confirmPassword" required minlength="6">
                <div class="invalid-feedback">Passwords must match.</div>
            </div>
            <button type="submit" class="btn btn-dark w-100">Register</button>
        </form>
        <p class="text-center mt-4 mb-0">Already registered? <a href="${ctx}/login">Login</a></p>
    </div>
</div>

<%@ include file="../common/footer.jspf" %>
