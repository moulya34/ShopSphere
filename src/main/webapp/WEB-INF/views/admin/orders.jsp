<%@ include file="../common/header.jspf" %>

<div class="d-flex justify-content-between align-items-center mb-4">
    <div>
        <h1 class="h3 mb-1">Manage Orders</h1>
        <p class="text-muted mb-0">Review and update customer order status.</p>
    </div>
</div>

<div class="soft-table table-responsive">
    <table class="table align-middle mb-0">
        <thead>
        <tr>
            <th>Order</th>
            <th>Customer</th>
            <th>Date</th>
            <th>Total</th>
            <th>Status</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="order" items="${orders}">
            <tr>
                <td>#${order.id}</td>
                <td>
                    <div class="fw-semibold"><c:out value="${order.user.fullName}" /></div>
                    <div class="small text-muted"><c:out value="${order.user.email}" /></div>
                </td>
                <td>${order.createdAt}</td>
                <td><fmt:formatNumber value="${order.totalAmount}" type="currency" currencyCode="INR" /></td>
                <td>
                    <form action="${ctx}/admin/orders/${order.id}/status" method="post" class="d-flex gap-2">
                        <select class="form-select form-select-sm" name="status">
                            <c:forEach var="status" items="${statuses}">
                                <c:choose>
                                    <c:when test="${order.status == status}">
                                        <option value="${status}" selected="selected">${status}</option>
                                    </c:when>
                                    <c:otherwise>
                                        <option value="${status}">${status}</option>
                                    </c:otherwise>
                                </c:choose>
                            </c:forEach>
                        </select>
                        <button class="btn btn-outline-dark btn-sm" type="submit">Save</button>
                    </form>
                </td>
            </tr>
        </c:forEach>
        <c:if test="${empty orders}">
            <tr><td colspan="5" class="text-muted">No orders found.</td></tr>
        </c:if>
        </tbody>
    </table>
</div>

<%@ include file="../common/footer.jspf" %>
