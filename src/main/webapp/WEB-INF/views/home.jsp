<%@ include file="common/header.jspf" %>

<section class="hero-panel text-white mb-5">
    <div class="hero-overlay">
        <div class="row align-items-center g-4">
            <div class="col-lg-7">
                <p class="text-uppercase fw-semibold small mb-2">Fresh picks, real value</p>
                <h1 class="display-5 fw-bold mb-3">ShopSphere</h1>
                <p class="lead mb-4">Browse practical electronics, fashion, home essentials, and daily-use products from a clean Spring MVC storefront.</p>
                <a class="btn btn-warning btn-lg" href="${ctx}/products">Shop Products</a>
            </div>
        </div>
    </div>
</section>

<div class="d-flex justify-content-between align-items-center mb-3">
    <div>
        <h2 class="h3 mb-1">Featured Products</h2>
        <p class="text-muted mb-0">Available items from the current catalog.</p>
    </div>
    <a class="btn btn-outline-dark" href="${ctx}/products">View All</a>
</div>

<div class="row g-4">
    <c:forEach var="product" items="${products}" begin="0" end="7">
        <div class="col-sm-6 col-lg-3">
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
                    <h3 class="h6 product-title"><a href="${ctx}/products/${product.id}"><c:out value="${product.name}" /></a></h3>
                    <div class="fw-bold mb-3"><fmt:formatNumber value="${product.price}" type="currency" currencyCode="INR" /></div>
                    <form action="${ctx}/cart/add" method="post" class="d-flex gap-2">
                        <input type="hidden" name="productId" value="${product.id}">
                        <input type="hidden" name="quantity" value="1">
                        <c:choose>
                            <c:when test="${product.stockQuantity <= 0}">
                                <button class="btn btn-dark btn-sm flex-fill" type="submit" disabled="disabled">Out of Stock</button>
                            </c:when>
                            <c:otherwise>
                                <button class="btn btn-dark btn-sm flex-fill" type="submit">Add to Cart</button>
                            </c:otherwise>
                        </c:choose>
                    </form>
                </div>
            </div>
        </div>
    </c:forEach>
</div>

<c:if test="${empty products}">
    <div class="empty-state">No products are available yet.</div>
</c:if>

<%@ include file="common/footer.jspf" %>
