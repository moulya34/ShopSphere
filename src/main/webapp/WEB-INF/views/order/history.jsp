<%@ include file="../common/header.jspf" %>

<h1 class="h3 mb-4">Order History</h1>

<c:choose>
    <c:when test="${empty orders}">
        <div class="empty-state">
            You have not placed any orders yet.
            <div class="mt-3"><a class="btn btn-dark" href="${ctx}/products">Start Shopping</a></div>
        </div>
    </c:when>
    <c:otherwise>
        <div class="soft-table table-responsive">
            <table class="table align-middle mb-0">
                <thead>
                <tr>
                    <th>Order</th>
                    <th>Date</th>
                    <th>Status</th>
                    <th>Total</th>
                    <th></th>
                </tr>
                </thead>
                <tbody>
                <c:forEach var="order" items="${orders}">
                    <tr>
                        <td>#${order.id}</td>
                        <td>${order.createdAt}</td>
                        <td>
                            <span class="badge text-bg-success">${order.status}</span>
                            <div class="small text-muted mt-1">Order placed</div>
                        </td>
                        <td><fmt:formatNumber value="${order.totalAmount}" type="currency" currencyCode="INR" /></td>
                        <td class="text-end"><a class="btn btn-outline-dark btn-sm" href="${ctx}/orders/${order.id}">View</a></td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </div>
    </c:otherwise>
</c:choose>

<%@ include file="../common/footer.jspf" %>
