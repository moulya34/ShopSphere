<%@ include file="../common/header.jspf" %>

<h1 class="h3 mb-4">Checkout</h1>
<div class="row g-4">
    <div class="col-lg-7">
        <div class="form-panel">
            <form action="${ctx}/checkout" method="post" class="needs-validation" novalidate>
                <div class="mb-3">
                    <label for="shippingAddress" class="form-label">Shipping Address</label>
                    <textarea class="form-control" id="shippingAddress" name="shippingAddress" rows="5" required minlength="10">${checkout.shippingAddress}</textarea>
                    <div class="invalid-feedback">Enter a complete shipping address.</div>
                </div>
                <div class="mb-3">
                    <label for="phoneNumber" class="form-label">Phone Number</label>
                    <input type="tel" class="form-control" id="phoneNumber" name="phoneNumber" value="${checkout.phoneNumber}" required>
                    <div class="invalid-feedback">Phone number is required.</div>
                </div>
                <button type="submit" class="btn btn-dark btn-lg">Place Order</button>
            </form>
        </div>
    </div>
    <div class="col-lg-5">
        <div class="summary-panel">
            <h2 class="h5 mb-3">Cart Summary</h2>
            <c:forEach var="item" items="${cart.items}">
                <div class="d-flex justify-content-between mb-2">
                    <span><c:out value="${item.product.name}" /> x ${item.quantity}</span>
                    <strong><fmt:formatNumber value="${item.lineTotal}" type="currency" currencyCode="INR" /></strong>
                </div>
            </c:forEach>
            <hr>
            <div class="d-flex justify-content-between fs-5">
                <span>Total</span>
                <strong><fmt:formatNumber value="${cart.total}" type="currency" currencyCode="INR" /></strong>
            </div>
        </div>
    </div>
</div>

<%@ include file="../common/footer.jspf" %>
