<%@ include file="../common/header.jspf" %>

<div class="d-flex justify-content-between align-items-start mb-4">
    <div>
        <h1 class="h3 mb-1">Order #${order.id}</h1>
        <p class="text-muted mb-0">Placed on ${order.createdAt}</p>
    </div>
    <span class="badge text-bg-dark">${order.status}</span>
</div>

<div class="alert alert-success d-flex align-items-center gap-2" role="alert">
    <strong>Order placed successfully.</strong>
    <span>This order is saved in your order history.</span>
</div>

<div class="row g-4">
    <div class="col-lg-8">
        <div class="soft-table table-responsive">
            <table class="table align-middle mb-0">
                <thead>
                <tr>
                    <th>Product</th>
                    <th>Unit Price</th>
                    <th>Qty</th>
                    <th>Total</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach var="item" items="${order.items}">
                    <tr>
                        <td><c:out value="${item.product.name}" /></td>
                        <td><fmt:formatNumber value="${item.unitPrice}" type="currency" currencyCode="INR" /></td>
                        <td>${item.quantity}</td>
                        <td><fmt:formatNumber value="${item.lineTotal}" type="currency" currencyCode="INR" /></td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </div>
    </div>
    <div class="col-lg-4">
        <div class="summary-panel">
            <h2 class="h5 mb-3">Shipping</h2>
            <p class="mb-1"><strong>Phone:</strong> <c:out value="${order.phoneNumber}" /></p>
            <p class="text-muted"><c:out value="${order.shippingAddress}" /></p>
            <hr>
            <div class="d-flex justify-content-between fs-5">
                <span>Total</span>
                <strong><fmt:formatNumber value="${order.totalAmount}" type="currency" currencyCode="INR" /></strong>
            </div>
        </div>
    </div>
</div>

<%@ include file="../common/footer.jspf" %>
