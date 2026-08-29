<%@ include file="../common/header.jspf" %>

<div class="row g-4">
    <aside class="col-lg-3">
        <div class="side-panel">
            <h1 class="h5 mb-3">Categories</h1>
            <div class="list-group">
                <a href="${ctx}/products" class="list-group-item list-group-item-action ${empty selectedCategoryId ? 'active' : ''}">All Products</a>
                <c:forEach var="category" items="${categories}">
                    <a href="${ctx}/products?categoryId=${category.id}"
                       class="list-group-item list-group-item-action ${selectedCategoryId == category.id ? 'active' : ''}">
                        <c:out value="${category.name}" />
                    </a>
                </c:forEach>
            </div>
        </div>
    </aside>
    <section class="col-lg-9">
        <div class="d-flex justify-content-between align-items-start mb-3">
            <div>
                <h1 class="h3 mb-1">
                    <c:choose>
                        <c:when test="${not empty selectedCategory}"><c:out value="${selectedCategory.name}" /></c:when>
                        <c:otherwise>All Products</c:otherwise>
                    </c:choose>
                </h1>
                <p class="text-muted mb-0">${fn:length(products)} product(s) found</p>
            </div>
        </div>
        <div class="row g-4">
            <c:forEach var="product" items="${products}">
                <div class="col-sm-6 col-xl-4">
                    <div class="product-card h-100">
                        <a href="${ctx}/products/${product.id}" class="product-image-link">
                            <c:choose>
                                <c:when test="${not empty product.displayImageUrl}">
                                    <img src="${product.displayImageUrl}" class="product-image" alt="${product.name}"
                                         onerror="this.onerror=null;this.src='${ctx}/resources/images/placeholder.svg';">
                                </c:when>
                                <c:otherwise>
                                    <img src="${ctx}/resources/images/placeholder.svg" class="product-image" alt="${product.name}">
                                </c:otherwise>
                            </c:choose>
                        </a>
                        <div class="p-3">
                            <div class="small text-muted mb-1"><c:out value="${product.category.name}" /></div>
                            <h2 class="h6 product-title"><a href="${ctx}/products/${product.id}"><c:out value="${product.name}" /></a></h2>
                            <p class="small text-muted product-summary"><c:out value="${product.description}" /></p>
                            <div class="d-flex align-items-center justify-content-between">
                                <span class="fw-bold"><fmt:formatNumber value="${product.price}" type="currency" currencyCode="INR" /></span>
                                <span class="badge text-bg-light">${product.stockQuantity} in stock</span>
                            </div>
                            <form action="${ctx}/cart/add" method="post" class="mt-3 d-flex gap-2">
                                <input type="hidden" name="productId" value="${product.id}">
                                <input type="hidden" name="quantity" value="1">
                                <a class="btn btn-outline-dark btn-sm flex-fill" href="${ctx}/products/${product.id}">Details</a>
                                <c:choose>
                                    <c:when test="${product.stockQuantity <= 0}">
                                        <button class="btn btn-dark btn-sm flex-fill" type="submit" disabled="disabled">Sold Out</button>
                                    </c:when>
                                    <c:otherwise>
                                        <button class="btn btn-dark btn-sm flex-fill" type="submit">Add</button>
                                    </c:otherwise>
                                </c:choose>
                            </form>
                        </div>
                    </div>
                </div>
            </c:forEach>
        </div>
        <c:if test="${empty products}">
            <div class="empty-state">No products match this category.</div>
        </c:if>
    </section>
</div>

<%@ include file="../common/footer.jspf" %>
