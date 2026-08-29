<%@ include file="../common/header.jspf" %>

<div class="d-flex justify-content-between align-items-center mb-4">
    <div>
        <h1 class="h3 mb-1">Admin Dashboard</h1>
        <p class="text-muted mb-0">Manage catalog, orders, users, and categories.</p>
    </div>
</div>

<div class="row g-4 mb-4">
    <div class="col-md-3">
        <a class="metric-card" href="${ctx}/admin/products">
            <span>Products</span>
            <strong>${fn:length(products)}</strong>
        </a>
    </div>
    <div class="col-md-3">
        <a class="metric-card" href="${ctx}/admin/orders">
            <span>Orders</span>
            <strong>${fn:length(orders)}</strong>
        </a>
    </div>
    <div class="col-md-3">
        <a class="metric-card" href="${ctx}/admin/users">
            <span>Users</span>
            <strong>${fn:length(users)}</strong>
        </a>
    </div>
    <div class="col-md-3">
        <a class="metric-card" href="${ctx}/admin/categories">
            <span>Categories</span>
            <strong>${fn:length(categories)}</strong>
        </a>
    </div>
</div>

<div class="row g-4">
    <div class="col-lg-7">
        <div class="soft-table table-responsive">
            <div class="table-heading">
                <h2 class="h5 mb-0">Recent Orders</h2>
                <a href="${ctx}/admin/orders">View All</a>
            </div>
            <table class="table align-middle mb-0">
                <thead>
                <tr>
                    <th>Order</th>
                    <th>Customer</th>
                    <th>Status</th>
                    <th>Total</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach var="order" items="${orders}" begin="0" end="4">
                    <tr>
                        <td>#${order.id}</td>
                        <td><c:out value="${order.user.fullName}" /></td>
                        <td><span class="badge text-bg-dark">${order.status}</span></td>
                        <td><fmt:formatNumber value="${order.totalAmount}" type="currency" currencyCode="INR" /></td>
                    </tr>
                </c:forEach>
                <c:if test="${empty orders}">
                    <tr><td colspan="4" class="text-muted">No orders yet.</td></tr>
                </c:if>
                </tbody>
            </table>
        </div>
    </div>
    <div class="col-lg-5">
        <div class="action-panel">
            <h2 class="h5 mb-3">Quick Actions</h2>
            <div class="d-grid gap-2">
                <a class="btn btn-dark" href="${ctx}/admin/products/new">Add Product</a>
                <a class="btn btn-outline-dark" href="${ctx}/admin/categories">Add Category</a>
                <a class="btn btn-outline-dark" href="${ctx}/products">View Storefront</a>
            </div>
        </div>
    </div>
</div>

<%@ include file="../common/footer.jspf" %>
