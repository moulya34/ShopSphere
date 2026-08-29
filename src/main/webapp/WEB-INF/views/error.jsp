<%@ include file="common/header.jspf" %>

<div class="empty-state">
    <div class="display-6 fw-bold mb-2">${statusCode}</div>
    <h1 class="h4">We could not complete that request.</h1>
    <p class="text-muted mb-4"><c:out value="${message}" /></p>
    <a class="btn btn-dark" href="${ctx}/home">Back to Home</a>
</div>

<%@ include file="common/footer.jspf" %>
