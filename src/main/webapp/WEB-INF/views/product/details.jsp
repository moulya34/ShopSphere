<%@ include file="../common/header.jspf" %>

<div class="row g-5 align-items-start">
    <div class="col-lg-6">
        <div class="detail-image-wrap">
            <c:choose>
                <c:when test="${not empty product.displayImageUrl}">
                    <img id="mainProductImage" src="${product.displayImageUrl}" class="detail-image" alt="${product.name}"
                         onerror="this.onerror=null;this.src='${ctx}/resources/images/placeholder.svg';">
                </c:when>
                <c:otherwise>
                    <img id="mainProductImage" src="${ctx}/resources/images/placeholder.svg" class="detail-image" alt="${product.name}">
                </c:otherwise>
            </c:choose>
        </div>
        <c:if test="${not empty product.resolvedImages}">
            <div class="product-gallery mt-3" aria-label="Product image gallery">
                <c:forEach var="image" items="${product.resolvedImages}" varStatus="loop">
                    <button type="button"
                            class="product-gallery-thumb ${loop.first ? 'active' : ''}"
                            data-image="${image.imageUrl}"
                            data-alt="${product.name} ${image.viewLabel}">
                        <img src="${image.imageUrl}" alt="${product.name} ${image.viewLabel}"
                             onerror="this.onerror=null;this.src='${ctx}/resources/images/placeholder.svg';">
                        <span><c:out value="${image.viewLabel}" /></span>
                    </button>
                </c:forEach>
            </div>
        </c:if>
    </div>
    <div class="col-lg-6">
        <div class="small text-muted mb-2"><c:out value="${product.category.name}" /></div>
        <h1 class="display-6 fw-bold"><c:out value="${product.name}" /></h1>
        <div class="fs-3 fw-bold my-3"><fmt:formatNumber value="${product.price}" type="currency" currencyCode="INR" /></div>
        <p class="lead"><c:out value="${product.description}" /></p>
        <p>
            <c:choose>
                <c:when test="${product.stockQuantity > 0}">
                    <span class="badge text-bg-success">${product.stockQuantity} in stock</span>
                </c:when>
                <c:otherwise>
                    <span class="badge text-bg-danger">Out of stock</span>
                </c:otherwise>
            </c:choose>
        </p>
        <form action="${ctx}/cart/add" method="post" class="row g-3 needs-validation" novalidate>
            <input type="hidden" name="productId" value="${product.id}">
            <div class="col-4">
                <label for="quantity" class="form-label">Quantity</label>
                <input type="number" class="form-control" id="quantity" name="quantity" min="1" max="${product.stockQuantity}" value="1" required>
                <div class="invalid-feedback">Choose a valid quantity.</div>
            </div>
            <div class="col-8 d-flex align-items-end">
                <c:choose>
                    <c:when test="${product.stockQuantity <= 0}">
                        <button type="submit" class="btn btn-dark btn-lg w-100" disabled="disabled">Out of Stock</button>
                    </c:when>
                    <c:otherwise>
                        <button type="submit" class="btn btn-dark btn-lg w-100">Add to Cart</button>
                    </c:otherwise>
                </c:choose>
            </div>
        </form>
    </div>
</div>

<%@ include file="../common/footer.jspf" %>
