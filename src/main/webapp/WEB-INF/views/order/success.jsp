<%@ include file="../common/header.jspf" %>

<section class="order-success-wrap">
    <div class="order-success-card">
        <div class="success-check" aria-hidden="true"></div>
        <p class="text-uppercase fw-semibold small text-success mb-2">Order confirmed</p>
        <h1 class="h2 fw-bold mb-2">Order placed successfully</h1>
        <p class="text-muted mb-4">Your order #${order.id} has been placed and is now visible in your orders.</p>

        <div class="success-summary">
            <div>
                <span>Status</span>
                <strong>${order.status}</strong>
            </div>
            <div>
                <span>Total paid</span>
                <strong><fmt:formatNumber value="${order.totalAmount}" type="currency" currencyCode="INR" /></strong>
            </div>
            <div>
                <span>Phone</span>
                <strong><c:out value="${order.phoneNumber}" /></strong>
            </div>
        </div>

        <div class="success-actions">
            <a class="btn btn-dark btn-lg" href="${ctx}/orders/${order.id}">View Order</a>
            <a class="btn btn-outline-dark btn-lg" href="${ctx}/orders">My Orders</a>
            <a class="btn btn-warning btn-lg" href="${ctx}/products">Continue Shopping</a>
        </div>
    </div>
</section>

<%@ include file="../common/footer.jspf" %>
