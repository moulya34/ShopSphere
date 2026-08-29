<%@ include file="../common/header.jspf" %>

<c:choose>
    <c:when test="${empty product.id}">
        <c:set var="formAction" value="${ctx}/admin/products" />
    </c:when>
    <c:otherwise>
        <c:set var="formAction" value="${ctx}/admin/products/${product.id}/edit" />
    </c:otherwise>
</c:choose>

<div class="row justify-content-center">
    <div class="col-lg-8">
        <div class="form-panel">
            <h1 class="h3 mb-4"><c:out value="${pageTitle}" /></h1>
            <form action="${formAction}" method="post" class="needs-validation" novalidate>
                <div class="row g-3">
                    <div class="col-md-8">
                        <label for="name" class="form-label">Product Name</label>
                        <input type="text" class="form-control" id="name" name="name" value="${product.name}" required>
                        <div class="invalid-feedback">Product name is required.</div>
                    </div>
                    <div class="col-md-4">
                        <label for="categoryId" class="form-label">Category</label>
                        <select class="form-select" id="categoryId" name="categoryId" required>
                            <option value="">Select category</option>
                            <c:forEach var="category" items="${categories}">
                                <c:choose>
                                    <c:when test="${product.categoryId == category.id}">
                                        <option value="${category.id}" selected="selected"><c:out value="${category.name}" /></option>
                                    </c:when>
                                    <c:otherwise>
                                        <option value="${category.id}"><c:out value="${category.name}" /></option>
                                    </c:otherwise>
                                </c:choose>
                            </c:forEach>
                        </select>
                        <div class="invalid-feedback">Select a category.</div>
                    </div>
                    <div class="col-md-4">
                        <label for="price" class="form-label">Price (INR)</label>
                        <input type="number" class="form-control" id="price" name="price" step="0.01" min="0.01" value="${product.price}" required>
                        <div class="invalid-feedback">Enter a valid price.</div>
                    </div>
                    <div class="col-md-4">
                        <label for="stockQuantity" class="form-label">Stock Quantity</label>
                        <input type="number" class="form-control" id="stockQuantity" name="stockQuantity" min="0" value="${product.stockQuantity}" required>
                        <div class="invalid-feedback">Stock cannot be negative.</div>
                    </div>
                    <div class="col-md-4">
                        <label for="imageUrl" class="form-label">Image URL</label>
                        <input type="url" class="form-control" id="imageUrl" name="imageUrl" value="${product.imageUrl}">
                    </div>
                    <div class="col-md-4">
                        <label for="frontImageUrl" class="form-label">Front Image URL</label>
                        <input type="url" class="form-control" id="frontImageUrl" name="imageUrls[0]" value="${product.imageUrls[0]}">
                    </div>
                    <div class="col-md-4">
                        <label for="backImageUrl" class="form-label">Back Image URL</label>
                        <input type="url" class="form-control" id="backImageUrl" name="imageUrls[1]" value="${product.imageUrls[1]}">
                    </div>
                    <div class="col-md-4">
                        <label for="sideImageUrl" class="form-label">Side Image URL</label>
                        <input type="url" class="form-control" id="sideImageUrl" name="imageUrls[2]" value="${product.imageUrls[2]}">
                    </div>
                    <div class="col-12">
                        <label for="description" class="form-label">Description</label>
                        <textarea class="form-control" id="description" name="description" rows="5" required>${product.description}</textarea>
                        <div class="invalid-feedback">Description is required.</div>
                    </div>
                    <div class="col-12">
                        <input type="hidden" name="_active" value="on">
                        <div class="form-check form-switch">
                            <c:choose>
                                <c:when test="${product.active}">
                                    <input class="form-check-input" type="checkbox" id="active" name="active" value="true" checked="checked">
                                </c:when>
                                <c:otherwise>
                                    <input class="form-check-input" type="checkbox" id="active" name="active" value="true">
                                </c:otherwise>
                            </c:choose>
                            <label class="form-check-label" for="active">Active product</label>
                        </div>
                    </div>
                </div>
                <div class="d-flex gap-2 mt-4">
                    <button class="btn btn-dark" type="submit">Save Product</button>
                    <a class="btn btn-outline-dark" href="${ctx}/admin/products">Cancel</a>
                </div>
            </form>
        </div>
    </div>
</div>

<%@ include file="../common/footer.jspf" %>
