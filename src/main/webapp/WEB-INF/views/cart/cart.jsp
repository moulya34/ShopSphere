<%@ include file="../common/header.jspf" %>

<h1 class="h3 mb-4">Shopping Cart</h1>

<c:choose>
    <c:when test="${empty cart.items}">
        <div class="empty-state">
            Your cart is empty.
            <div class="mt-3"><a class="btn btn-dark" href="${ctx}/products">Continue Shopping</a></div>
        </div>
    </c:when>
    <c:otherwise>
        <div class="row g-4">
            <div class="col-lg-8">
                <div class="table-responsive soft-table">
                    <table class="table align-middle mb-0">
                        <thead>
                        <tr>
                            <th>Product</th>
                            <th>Price</th>
                            <th style="width: 160px;">Quantity</th>
                            <th>Total</th>
                            <th></th>
                        </tr>
                        </thead>
                        <tbody>
                        <c:forEach var="item" items="${cart.items}">
                            <tr>
                                <td>
                                    <div class="d-flex align-items-center gap-3">
                                        <c:choose>
                                            <c:when test="${not empty item.product.displayImageUrl}">
                                                <img src="${item.product.displayImageUrl}" class="cart-thumb" alt="${item.product.name}"
                                                     onerror="this.onerror=null;this.src='${ctx}/resources/images/placeholder.svg';">
                                            </c:when>
                                            <c:otherwise>
                                                <img src="${ctx}/resources/images/placeholder.svg" class="cart-thumb" alt="${item.product.name}">
                                            </c:otherwise>
                                        </c:choose>
                                        <div>
                                            <a class="fw-semibold text-decoration-none text-dark" href="${ctx}/products/${item.product.id}">
                                                <c:out value="${item.product.name}" />
                                            </a>
                                            <div class="small text-muted"><c:out value="${item.product.category.name}" /></div>
                                        </div>
                                    </div>
                                </td>
                                <td><fmt:formatNumber value="${item.product.price}" type="currency" currencyCode="INR" /></td>
                                <td>
                                    <form action="${ctx}/cart/items/${item.id}/update" method="post" class="d-flex gap-2">
                                        <input type="number" class="form-control form-control-sm" name="quantity" min="0" max="${item.product.stockQuantity}" value="${item.quantity}">
                                        <button class="btn btn-outline-dark btn-sm" type="submit">Update</button>
                                    </form>
                                </td>
                                <td class="fw-semibold"><fmt:formatNumber value="${item.lineTotal}" type="currency" currencyCode="INR" /></td>
                                <td class="text-end">
                                    <form action="${ctx}/cart/items/${item.id}/remove" method="post">
                                        <button class="btn btn-link text-danger p-0" type="submit" data-confirm="Remove this item?">Remove</button>
                                    </form>
                                </td>
                            </tr>
                        </c:forEach>
                        </tbody>
                    </table>
                </div>
            </div>
            <div class="col-lg-4">
                <div class="summary-panel">
                    <h2 class="h5 mb-3">Order Summary</h2>
                    <div class="d-flex justify-content-between mb-2">
                        <span>Subtotal</span>
                        <strong><fmt:formatNumber value="${cart.total}" type="currency" currencyCode="INR" /></strong>
                    </div>
                    <div class="d-flex justify-content-between text-muted mb-3">
                        <span>Shipping</span>
                        <span>Calculated at checkout</span>
                    </div>
                    <a class="btn btn-dark w-100" href="${ctx}/checkout">Checkout</a>
                    <a class="btn btn-outline-dark w-100 mt-2" href="${ctx}/products">Continue Shopping</a>
                </div>
            </div>
        </div>
    </c:otherwise>
</c:choose>

<%@ include file="../common/footer.jspf" %>
