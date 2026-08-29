<%@ include file="../common/header.jspf" %>

<div class="d-flex justify-content-between align-items-center mb-4">
    <div>
        <h1 class="h3 mb-1">Manage Products</h1>
        <p class="text-muted mb-0">Add, edit, or disable catalog products.</p>
    </div>
    <a class="btn btn-dark" href="${ctx}/admin/products/new">Add Product</a>
</div>

<div class="soft-table table-responsive">
    <table class="table align-middle mb-0">
        <thead>
        <tr>
            <th>Name</th>
            <th>Category</th>
            <th>Price</th>
            <th>Stock</th>
            <th>Status</th>
            <th></th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="product" items="${products}">
            <tr>
                <td>
                    <div class="d-flex align-items-center gap-3">
                        <c:choose>
                            <c:when test="${not empty product.displayImageUrl}">
                                <img src="${product.displayImageUrl}" class="cart-thumb" alt="${product.name}"
                                     onerror="this.onerror=null;this.src='${ctx}/resources/images/placeholder.svg';">
                            </c:when>
                            <c:otherwise>
                                <img src="${ctx}/resources/images/placeholder.svg" class="cart-thumb" alt="${product.name}">
                            </c:otherwise>
                        </c:choose>
                        <span class="fw-semibold"><c:out value="${product.name}" /></span>
                    </div>
                </td>
                <td><c:out value="${product.category.name}" /></td>
                <td><fmt:formatNumber value="${product.price}" type="currency" currencyCode="INR" /></td>
                <td>${product.stockQuantity}</td>
                <td>
                    <c:choose>
                        <c:when test="${product.active}"><span class="badge text-bg-success">Active</span></c:when>
                        <c:otherwise><span class="badge text-bg-secondary">Disabled</span></c:otherwise>
                    </c:choose>
                </td>
                <td class="text-end">
                    <a class="btn btn-outline-dark btn-sm" href="${ctx}/admin/products/${product.id}/edit">Edit</a>
                    <form action="${ctx}/admin/products/${product.id}/delete" method="post" class="d-inline">
                        <button type="submit" class="btn btn-outline-danger btn-sm" data-confirm="Disable this product?">Disable</button>
                    </form>
                </td>
            </tr>
        </c:forEach>
        <c:if test="${empty products}">
            <tr><td colspan="6" class="text-muted">No products found.</td></tr>
        </c:if>
        </tbody>
    </table>
</div>

<%@ include file="../common/footer.jspf" %>
