package com.ecommerce.entity;

import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OrderBy;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 180)
    private String name;

    @Column(nullable = false, length = 1000)
    private String description;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @Column(name = "stock_quantity", nullable = false)
    private int stockQuantity;

    @Column(name = "image_url", length = 500)
    private String imageUrl;

    @Column(nullable = false)
    private boolean active = true;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

    @OneToMany(mappedBy = "product")
    private Set<CartItem> cartItems = new HashSet<CartItem>();

    @OneToMany(mappedBy = "product")
    private Set<OrderItem> orderItems = new HashSet<OrderItem>();

    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("displayOrder asc")
    private List<ProductImage> images = new ArrayList<ProductImage>();

    public void addImage(ProductImage image) {
        image.setProduct(this);
        images.add(image);
    }

    public void clearImages() {
        for (ProductImage image : new ArrayList<ProductImage>(images)) {
            image.setProduct(null);
            images.remove(image);
        }
    }

    @Transient
    public String getDisplayImageUrl() {
        String primaryImageUrl = cleanRenderableImageUrl(imageUrl);
        if (primaryImageUrl != null) {
            return primaryImageUrl;
        }

        String galleryImageUrl = firstGalleryImageUrl();
        if (galleryImageUrl != null) {
            return galleryImageUrl;
        }

        return buildImageDataUri("front");
    }

    @Transient
    public List<ProductImage> getResolvedImages() {
        List<ProductImage> resolvedImages = new ArrayList<ProductImage>();
        if (images != null) {
            for (ProductImage image : images) {
                String resolvedUrl = cleanRenderableImageUrl(image.getImageUrl());
                if (resolvedUrl != null) {
                    resolvedImages.add(new ProductImage(resolvedUrl, image.getViewLabel(), image.getDisplayOrder()));
                }
            }
        }

        if (resolvedImages.isEmpty()) {
            String primaryImageUrl = cleanRenderableImageUrl(imageUrl);
            if (primaryImageUrl != null) {
                resolvedImages.add(new ProductImage(primaryImageUrl, "Front", 0));
            }
        }

        if (!resolvedImages.isEmpty()) {
            return resolvedImages;
        }

        List<ProductImage> generatedFallback = new ArrayList<ProductImage>();
        generatedFallback.add(new ProductImage(buildImageDataUri("front"), "Front", 0));
        generatedFallback.add(new ProductImage(buildImageDataUri("back"), "Back", 1));
        generatedFallback.add(new ProductImage(buildImageDataUri("side"), "Side", 2));
        return generatedFallback;
    }

    private String firstGalleryImageUrl() {
        if (images == null) {
            return null;
        }
        for (ProductImage image : images) {
            String imageUrl = cleanRenderableImageUrl(image.getImageUrl());
            if (imageUrl != null) {
                return imageUrl;
            }
        }
        return null;
    }

    private String cleanRenderableImageUrl(String candidate) {
        if (candidate == null) {
            return null;
        }
        String trimmed = candidate.trim();
        if (trimmed.isEmpty() || trimmed.startsWith("/product-images/")) {
            return null;
        }
        if (trimmed.startsWith("http://")
                || trimmed.startsWith("https://")
                || trimmed.startsWith("data:image/")) {
            return trimmed;
        }
        return null;
    }

    private String buildImageDataUri(String view) {
        String svg = buildArtworkSvg(view);
        String encoded = Base64.getEncoder().encodeToString(svg.getBytes(StandardCharsets.UTF_8));
        return "data:image/svg+xml;base64," + encoded;
    }

    private String buildArtworkSvg(String view) {
        String productName = safeText(name, "Product");
        String categoryName = category == null ? "Catalog" : safeText(category.getName(), "Catalog");
        String viewName = safeText(viewLabel(view), "Front");
        String initials = escapeXml(initials(productName));
        int seed = Math.abs((productName + "|" + categoryName).hashCode());
        int hue = seed % 360;
        int accentHue = (hue + 36) % 360;
        int darkHue = (hue + 188) % 360;
        String background = "hsl(" + hue + ", 62%, 97%)";
        String wash = "hsl(" + accentHue + ", 74%, 88%)";
        String primary = "hsl(" + hue + ", 72%, 46%)";
        String accent = "hsl(" + accentHue + ", 70%, 56%)";
        String dark = "hsl(" + darkHue + ", 24%, 24%)";
        String muted = "hsl(" + darkHue + ", 12%, 60%)";
        String soft = "hsl(" + hue + ", 28%, 96%)";

        String artwork;
        if ("back".equalsIgnoreCase(view)) {
            artwork = backArtwork(primary, accent, dark, muted, soft, initials);
        } else if ("side".equalsIgnoreCase(view)) {
            artwork = sideArtwork(primary, accent, dark, muted, soft, initials);
        } else {
            artwork = frontArtwork(primary, accent, dark, muted, soft, initials);
        }

        return "<svg xmlns=\"http://www.w3.org/2000/svg\" width=\"900\" height=\"700\" viewBox=\"0 0 900 700\" role=\"img\" aria-label=\""
                + escapeXml(productName + " " + viewName) + "\">"
                + "<defs>"
                + "<linearGradient id=\"bg\" x1=\"0\" x2=\"1\" y1=\"0\" y2=\"1\">"
                + "<stop offset=\"0\" stop-color=\"" + background + "\"/>"
                + "<stop offset=\"1\" stop-color=\"" + wash + "\"/>"
                + "</linearGradient>"
                + "<filter id=\"shadow\" x=\"-20%\" y=\"-20%\" width=\"140%\" height=\"140%\">"
                + "<feDropShadow dx=\"0\" dy=\"20\" stdDeviation=\"20\" flood-color=\"#0f172a\" flood-opacity=\".18\"/>"
                + "</filter>"
                + "</defs>"
                + "<rect width=\"900\" height=\"700\" fill=\"url(#bg)\"/>"
                + "<rect x=\"54\" y=\"48\" width=\"792\" height=\"604\" rx=\"34\" fill=\"#ffffff\" stroke=\"#e2e8f0\" stroke-width=\"4\"/>"
                + "<circle cx=\"154\" cy=\"132\" r=\"58\" fill=\"" + wash + "\" opacity=\".62\"/>"
                + "<circle cx=\"738\" cy=\"564\" r=\"82\" fill=\"" + wash + "\" opacity=\".5\"/>"
                + artwork
                + "<text x=\"112\" y=\"118\" font-family=\"Arial, sans-serif\" font-size=\"18\" font-weight=\"700\" fill=\"" + muted + "\">"
                + escapeXml(categoryName.toUpperCase())
                + "</text>"
                + "<text x=\"112\" y=\"154\" font-family=\"Arial, sans-serif\" font-size=\"28\" font-weight=\"700\" fill=\"" + dark + "\">"
                + escapeXml(viewName)
                + "</text>"
                + "<text x=\"450\" y=\"562\" text-anchor=\"middle\" font-family=\"Arial, sans-serif\" font-size=\"34\" font-weight=\"700\" fill=\"#111827\">"
                + escapeXml(productName)
                + "</text>"
                + "<text x=\"450\" y=\"608\" text-anchor=\"middle\" font-family=\"Arial, sans-serif\" font-size=\"24\" fill=\"#64748b\">"
                + escapeXml(categoryName) + " Collection"
                + "</text>"
                + "</svg>";
    }

    private String frontArtwork(String primary, String accent, String dark, String muted, String soft, String initials) {
        return "<g filter=\"url(#shadow)\">"
                + "<rect x=\"278\" y=\"128\" width=\"344\" height=\"388\" rx=\"38\" fill=\"" + primary + "\"/>"
                + "<rect x=\"312\" y=\"170\" width=\"276\" height=\"236\" rx=\"24\" fill=\"" + soft + "\"/>"
                + "<rect x=\"364\" y=\"104\" width=\"172\" height=\"32\" rx=\"16\" fill=\"" + dark + "\"/>"
                + "<rect x=\"338\" y=\"430\" width=\"224\" height=\"26\" rx=\"13\" fill=\"" + accent + "\"/>"
                + "<circle cx=\"450\" cy=\"445\" r=\"18\" fill=\"#ffffff\"/>"
                + "<circle cx=\"520\" cy=\"246\" r=\"28\" fill=\"" + accent + "\" opacity=\".94\"/>"
                + "<text x=\"450\" y=\"276\" text-anchor=\"middle\" font-family=\"Arial, sans-serif\" font-size=\"68\" font-weight=\"700\" fill=\"" + dark + "\">"
                + initials
                + "</text>"
                + "<rect x=\"338\" y=\"302\" width=\"220\" height=\"16\" rx=\"8\" fill=\"" + muted + "\" opacity=\".32\"/>"
                + "<rect x=\"338\" y=\"336\" width=\"180\" height=\"16\" rx=\"8\" fill=\"" + muted + "\" opacity=\".32\"/>"
                + "<rect x=\"338\" y=\"370\" width=\"204\" height=\"16\" rx=\"8\" fill=\"" + muted + "\" opacity=\".32\"/>"
                + "</g>";
    }

    private String backArtwork(String primary, String accent, String dark, String muted, String soft, String initials) {
        return "<g filter=\"url(#shadow)\">"
                + "<rect x=\"296\" y=\"136\" width=\"308\" height=\"372\" rx=\"36\" fill=\"" + dark + "\"/>"
                + "<rect x=\"328\" y=\"178\" width=\"244\" height=\"252\" rx=\"22\" fill=\"" + soft + "\"/>"
                + "<rect x=\"346\" y=\"202\" width=\"208\" height=\"20\" rx=\"10\" fill=\"" + muted + "\" opacity=\".28\"/>"
                + "<rect x=\"346\" y=\"238\" width=\"176\" height=\"16\" rx=\"8\" fill=\"" + muted + "\" opacity=\".28\"/>"
                + "<rect x=\"346\" y=\"272\" width=\"220\" height=\"16\" rx=\"8\" fill=\"" + muted + "\" opacity=\".28\"/>"
                + "<rect x=\"346\" y=\"306\" width=\"190\" height=\"16\" rx=\"8\" fill=\"" + muted + "\" opacity=\".28\"/>"
                + "<rect x=\"346\" y=\"340\" width=\"208\" height=\"16\" rx=\"8\" fill=\"" + muted + "\" opacity=\".28\"/>"
                + "<rect x=\"346\" y=\"386\" width=\"120\" height=\"52\" rx=\"18\" fill=\"" + primary + "\"/>"
                + "<text x=\"406\" y=\"420\" text-anchor=\"middle\" font-family=\"Arial, sans-serif\" font-size=\"42\" font-weight=\"700\" fill=\"#ffffff\">"
                + initials
                + "</text>"
                + "<rect x=\"486\" y=\"386\" width=\"70\" height=\"52\" rx=\"14\" fill=\"" + accent + "\"/>"
                + "<circle cx=\"520\" cy=\"412\" r=\"10\" fill=\"#ffffff\"/>"
                + "</g>";
    }

    private String sideArtwork(String primary, String accent, String dark, String muted, String soft, String initials) {
        return "<g filter=\"url(#shadow)\">"
                + "<path d=\"M330 170h172l78 56v240l-78 42H330z\" fill=\"" + primary + "\"/>"
                + "<path d=\"M502 170l78 56v240l-78 42z\" fill=\"" + dark + "\"/>"
                + "<rect x=\"362\" y=\"214\" width=\"116\" height=\"222\" rx=\"20\" fill=\"" + soft + "\"/>"
                + "<rect x=\"390\" y=\"234\" width=\"68\" height=\"16\" rx=\"8\" fill=\"" + muted + "\" opacity=\".34\"/>"
                + "<rect x=\"390\" y=\"266\" width=\"92\" height=\"16\" rx=\"8\" fill=\"" + muted + "\" opacity=\".34\"/>"
                + "<rect x=\"390\" y=\"298\" width=\"84\" height=\"16\" rx=\"8\" fill=\"" + muted + "\" opacity=\".34\"/>"
                + "<rect x=\"390\" y=\"330\" width=\"72\" height=\"16\" rx=\"8\" fill=\"" + muted + "\" opacity=\".34\"/>"
                + "<rect x=\"390\" y=\"362\" width=\"94\" height=\"16\" rx=\"8\" fill=\"" + muted + "\" opacity=\".34\"/>"
                + "<circle cx=\"450\" cy=\"456\" r=\"16\" fill=\"" + accent + "\"/>"
                + "<text x=\"450\" y=\"408\" text-anchor=\"middle\" font-family=\"Arial, sans-serif\" font-size=\"52\" font-weight=\"700\" fill=\"" + dark + "\">"
                + initials
                + "</text>"
                + "</g>";
    }

    private String viewLabel(String view) {
        if ("back".equalsIgnoreCase(view)) {
            return "Back";
        }
        if ("side".equalsIgnoreCase(view)) {
            return "Side";
        }
        return "Front";
    }

    private String initials(String value) {
        String cleaned = safeText(value, "Product");
        String[] parts = cleaned.split("\\s+");
        StringBuilder builder = new StringBuilder();
        for (String part : parts) {
            if (part.isEmpty()) {
                continue;
            }
            builder.append(Character.toUpperCase(part.charAt(0)));
            if (builder.length() == 2) {
                break;
            }
        }
        return builder.length() == 0 ? "P" : builder.toString();
    }

    private String safeText(String value, String fallback) {
        String trimmed = value == null ? null : value.trim();
        return (trimmed == null || trimmed.isEmpty()) ? fallback : trimmed;
    }

    private String escapeXml(String value) {
        if (value == null) {
            return "";
        }
        return value.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&apos;");
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(int stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public Set<CartItem> getCartItems() {
        return cartItems;
    }

    public void setCartItems(Set<CartItem> cartItems) {
        this.cartItems = cartItems;
    }

    public Set<OrderItem> getOrderItems() {
        return orderItems;
    }

    public void setOrderItems(Set<OrderItem> orderItems) {
        this.orderItems = orderItems;
    }

    public List<ProductImage> getImages() {
        return images;
    }

    public void setImages(List<ProductImage> images) {
        this.images = images;
    }
}
