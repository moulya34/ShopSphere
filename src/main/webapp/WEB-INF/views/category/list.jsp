<%@ include file="../common/header.jspf" %>

<div class="d-flex justify-content-between align-items-center mb-4">
    <div>
        <h1 class="h3 mb-1">Categories</h1>
        <p class="text-muted mb-0">Explore products by department.</p>
    </div>
</div>

<div class="row g-4">
    <c:forEach var="category" items="${categories}">
        <div class="col-md-6 col-lg-4">
            <a class="category-tile" href="${ctx}/categories/${category.id}/products">
                <span class="category-icon"><c:out value="${fn:substring(category.name, 0, 1)}" /></span>
                <span>
                    <strong><c:out value="${category.name}" /></strong>
                    <small><c:out value="${category.description}" /></small>
                </span>
            </a>
        </div>
    </c:forEach>
</div>

<c:if test="${empty categories}">
    <div class="empty-state">No categories have been added yet.</div>
</c:if>

<%@ include file="../common/footer.jspf" %>
