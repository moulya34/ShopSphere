<%@ include file="../common/header.jspf" %>

<div class="d-flex justify-content-between align-items-center mb-4">
    <div>
        <h1 class="h3 mb-1">Manage Users</h1>
        <p class="text-muted mb-0">Enable or disable user accounts.</p>
    </div>
</div>

<div class="soft-table table-responsive">
    <table class="table align-middle mb-0">
        <thead>
        <tr>
            <th>Name</th>
            <th>Email</th>
            <th>Roles</th>
            <th>Status</th>
            <th></th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="user" items="${users}">
            <tr>
                <td class="fw-semibold"><c:out value="${user.fullName}" /></td>
                <td><c:out value="${user.email}" /></td>
                <td>
                    <c:forEach var="role" items="${user.roles}" varStatus="loop">
                        <span class="badge text-bg-light"><c:out value="${role.name}" /></span>
                    </c:forEach>
                </td>
                <td>
                    <c:choose>
                        <c:when test="${user.enabled}"><span class="badge text-bg-success">Enabled</span></c:when>
                        <c:otherwise><span class="badge text-bg-secondary">Disabled</span></c:otherwise>
                    </c:choose>
                </td>
                <td class="text-end">
                    <c:choose>
                        <c:when test="${user.enabled}">
                            <form action="${ctx}/admin/users/${user.id}/enabled" method="post">
                                <input type="hidden" name="enabled" value="false">
                                <button class="btn btn-outline-danger btn-sm" type="submit" data-confirm="Disable this user?">Disable</button>
                            </form>
                        </c:when>
                        <c:otherwise>
                            <form action="${ctx}/admin/users/${user.id}/enabled" method="post">
                                <input type="hidden" name="enabled" value="true">
                                <button class="btn btn-outline-dark btn-sm" type="submit">Enable</button>
                            </form>
                        </c:otherwise>
                    </c:choose>
                </td>
            </tr>
        </c:forEach>
        <c:if test="${empty users}">
            <tr><td colspan="5" class="text-muted">No users found.</td></tr>
        </c:if>
        </tbody>
    </table>
</div>

<%@ include file="../common/footer.jspf" %>
