<%@ include file="../common/header.jspf" %>

<div class="row g-4">
    <div class="col-lg-5">
        <div class="form-panel">
            <h1 class="h4 mb-3">Add Category</h1>
            <form action="${ctx}/admin/categories" method="post" class="needs-validation" novalidate>
                <div class="mb-3">
                    <label for="name" class="form-label">Name</label>
                    <input type="text" class="form-control" id="name" name="name" value="${category.name}" required>
                    <div class="invalid-feedback">Category name is required.</div>
                </div>
                <div class="mb-3">
                    <label for="description" class="form-label">Description</label>
                    <textarea class="form-control" id="description" name="description" rows="4">${category.description}</textarea>
                </div>
                <button class="btn btn-dark" type="submit">Save Category</button>
            </form>
        </div>
    </div>
    <div class="col-lg-7">
        <div class="soft-table table-responsive">
            <table class="table align-middle mb-0">
                <thead>
                <tr>
                    <th>Name</th>
                    <th>Description</th>
                    <th></th>
                </tr>
                </thead>
                <tbody>
                <c:forEach var="item" items="${categories}">
                    <tr>
                        <td class="fw-semibold"><c:out value="${item.name}" /></td>
                        <td><c:out value="${item.description}" /></td>
                        <td class="text-end">
                            <form action="${ctx}/admin/categories/${item.id}/delete" method="post">
                                <button type="submit" class="btn btn-outline-danger btn-sm" data-confirm="Delete this category?">Delete</button>
                            </form>
                        </td>
                    </tr>
                </c:forEach>
                <c:if test="${empty categories}">
                    <tr><td colspan="3" class="text-muted">No categories found.</td></tr>
                </c:if>
                </tbody>
            </table>
        </div>
    </div>
</div>

<%@ include file="../common/footer.jspf" %>
