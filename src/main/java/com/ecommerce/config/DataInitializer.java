package com.ecommerce.config;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.context.ApplicationListener;
import org.springframework.context.event.ContextRefreshedEvent;

import com.ecommerce.dto.CategoryDto;
import com.ecommerce.dto.ProductDto;
import com.ecommerce.entity.Category;
import com.ecommerce.entity.Product;
import com.ecommerce.service.CategoryService;
import com.ecommerce.service.ProductService;

public class DataInitializer implements ApplicationListener<ContextRefreshedEvent> {

    private boolean initialized;
    private final CategoryService categoryService;
    private final ProductService productService;

    public DataInitializer(CategoryService categoryService, ProductService productService) {
        this.categoryService = categoryService;
        this.productService = productService;
    }

    @Override
    public synchronized void onApplicationEvent(ContextRefreshedEvent event) {
        if (initialized) {
            return;
        }
        initialized = true;
        seedCatalog();
    }

    private void seedCatalog() {
        Map<String, Category> categories = ensureCategories();
        Map<String, Product> products = existingProducts();

        upsertSeedProduct(products, categories, "Electronics", "Wireless Headphones",
                "Comfortable Bluetooth headphones with long battery life and balanced sound.",
                "6499.00", 25,
                "https://images.unsplash.com/photo-1505740420928-5e560c06d30e?auto=format&fit=crop&w=900&q=80");

        upsertSeedProduct(products, categories, "Electronics", "Smart Watch",
                "Water-resistant smart watch with health tracking, notifications, and all-day battery.",
                "12999.00", 18,
                "https://images.unsplash.com/photo-1523275335684-37898b6baf30?auto=format&fit=crop&w=900&q=80");

        upsertSeedProduct(products, categories, "Fashion", "Cotton Hoodie",
                "Soft midweight hoodie with a clean fit for daily wear.",
                "1899.00", 40,
                "https://images.unsplash.com/photo-1556821840-3a63f95609a7?auto=format&fit=crop&w=900&q=80");

        upsertSeedProduct(products, categories, "Home", "Desk Lamp",
                "Adjustable LED desk lamp with warm and cool light settings.",
                "1499.00", 32,
                "https://images.unsplash.com/photo-1507473885765-e6ed057f782c?auto=format&fit=crop&w=900&q=80");

        upsertSeedProduct(products, categories, "Fitness", "Yoga Mat",
                "Non-slip mat with comfortable cushioning for yoga and floor workouts.",
                "899.00", 55,
                "https://images.unsplash.com/photo-1601925260368-ae2f83cf8b7f?auto=format&fit=crop&w=900&q=80");

        upsertSeedProduct(products, categories, "Home", "Ceramic Mug Set",
                "Set of four stackable ceramic mugs for coffee, tea, and cocoa.",
                "699.00", 28,
                "https://images.unsplash.com/photo-1514228742587-6b1558fcca3d?auto=format&fit=crop&w=900&q=80");

        upsertSeedProduct(products, categories, "Electronics", "Bluetooth Speaker",
                "Compact waterproof speaker with rich bass, hands-free calling, and 12-hour battery life.",
                "2999.00", 34,
                "https://images.unsplash.com/photo-1608043152269-423dbba4e7e1?auto=format&fit=crop&w=900&q=80");

        upsertSeedProduct(products, categories, "Electronics", "Mechanical Keyboard",
                "Backlit mechanical keyboard with tactile switches, metal top plate, and detachable USB-C cable.",
                "5499.00", 21,
                "https://images.unsplash.com/photo-1587829741301-dc798b83add3?auto=format&fit=crop&w=900&q=80");

        upsertSeedProduct(products, categories, "Electronics", "USB-C Hub",
                "Seven-in-one aluminum USB-C hub with HDMI, card reader, USB ports, and power delivery.",
                "1899.00", 47,
                "https://images.unsplash.com/photo-1625842268584-8f3296236761?auto=format&fit=crop&w=900&q=80");

        upsertSeedProduct(products, categories, "Electronics", "Portable Power Bank",
                "Compact 20000 mAh power bank with dual USB output, fast charging, and LED battery indicator.",
                "1599.00", 50, "");

        upsertSeedProduct(products, categories, "Electronics", "Noise Cancelling Headphones",
                "Over-ear wireless headphones with active noise cancellation and deep cushioned ear cups.",
                "8999.00", 16, "");

        upsertSeedProduct(products, categories, "Fashion", "Canvas Backpack",
                "Durable everyday backpack with padded laptop storage, water-resistant canvas, and organizer pockets.",
                "2499.00", 26,
                "https://images.unsplash.com/photo-1553062407-98eeb64c6a62?auto=format&fit=crop&w=900&q=80");

        upsertSeedProduct(products, categories, "Fashion", "Running Sneakers",
                "Lightweight breathable sneakers designed for daily walks, gym sessions, and casual wear.",
                "3499.00", 38,
                "https://images.unsplash.com/photo-1542291026-7eec264c27ff?auto=format&fit=crop&w=900&q=80");

        upsertSeedProduct(products, categories, "Fashion", "Classic Denim Jacket",
                "Timeless denim jacket with a relaxed fit, metal buttons, and sturdy cotton construction.",
                "2799.00", 19,
                "https://images.unsplash.com/photo-1576871337622-98d48d1cf531?auto=format&fit=crop&w=900&q=80");

        upsertSeedProduct(products, categories, "Fashion", "Linen Shirt",
                "Breathable linen shirt with a relaxed summer fit and clean button-down styling.",
                "1299.00", 44, "");

        upsertSeedProduct(products, categories, "Fashion", "Analog Watch",
                "Minimal analog wrist watch with stainless steel case and comfortable leather strap.",
                "2199.00", 33, "");

        upsertSeedProduct(products, categories, "Home", "Aroma Diffuser",
                "Quiet ultrasonic diffuser with ambient lighting and automatic shutoff for bedrooms and workspaces.",
                "1199.00", 42,
                "https://images.unsplash.com/photo-1608571423902-eed4a5ad8108?auto=format&fit=crop&w=900&q=80");

        upsertSeedProduct(products, categories, "Home", "Storage Basket Set",
                "Set of woven storage baskets for shelves, wardrobes, linens, and daily household organization.",
                "999.00", 30,
                "https://images.unsplash.com/photo-1600489000022-c2086d79f9d4?auto=format&fit=crop&w=900&q=80");

        upsertSeedProduct(products, categories, "Home", "Stainless Water Bottle",
                "Insulated stainless steel bottle that keeps drinks cold or hot through long workdays.",
                "799.00", 64,
                "https://images.unsplash.com/photo-1602143407151-7111542de6e8?auto=format&fit=crop&w=900&q=80");

        upsertSeedProduct(products, categories, "Home", "Bedsheet Set",
                "Soft cotton double bedsheet set with two pillow covers and fade-resistant print.",
                "1499.00", 36, "");

        upsertSeedProduct(products, categories, "Home", "Non-stick Cookware Set",
                "Three-piece non-stick cookware set with stay-cool handles for daily Indian cooking.",
                "2499.00", 22, "");

        upsertSeedProduct(products, categories, "Fitness", "Adjustable Dumbbells",
                "Space-saving adjustable dumbbell pair for strength training at home.",
                "7499.00", 14,
                "https://images.unsplash.com/photo-1517836357463-d25dfeac3438?auto=format&fit=crop&w=900&q=80");

        upsertSeedProduct(products, categories, "Fitness", "Resistance Bands Kit",
                "Five-band training kit with handles, door anchor, ankle straps, and carry pouch.",
                "899.00", 58,
                "https://images.unsplash.com/photo-1599058917212-d750089bc07e?auto=format&fit=crop&w=900&q=80");

        upsertSeedProduct(products, categories, "Fitness", "Foam Roller",
                "High-density foam roller for mobility, recovery, warmups, and post-workout muscle care.",
                "799.00", 45,
                "https://images.unsplash.com/photo-1591291621164-2c6367723315?auto=format&fit=crop&w=900&q=80");

        upsertSeedProduct(products, categories, "Fitness", "Skipping Rope",
                "Adjustable speed skipping rope with foam grip handles for cardio and warmup sessions.",
                "399.00", 80, "");

        upsertSeedProduct(products, categories, "Fitness", "Gym Gloves",
                "Padded workout gloves with wrist support and breathable mesh panels.",
                "599.00", 46, "");

        upsertSeedProduct(products, categories, "Mobiles", "5G Android Smartphone",
                "Feature-packed 5G smartphone with AMOLED display, fast charging, and a 64MP camera system.",
                "21999.00", 20,
                "https://images.unsplash.com/photo-1598327105666-5b89351aff97?auto=format&fit=crop&w=900&q=80");

        upsertSeedProduct(products, categories, "Mobiles", "Wireless Earbuds",
                "True wireless earbuds with active noise cancellation, touch controls, and pocket charging case.",
                "2499.00", 52,
                "https://images.unsplash.com/photo-1606220945770-b5b6c2c55bf1?auto=format&fit=crop&w=900&q=80");

        upsertSeedProduct(products, categories, "Mobiles", "Fast Charger 33W",
                "Compact 33W wall charger with USB-C output and built-in protection for daily charging.",
                "799.00", 75,
                "https://images.unsplash.com/photo-1622043227953-c546fea28a6d?auto=format&fit=crop&w=900&q=80");

        upsertSeedProduct(products, categories, "Mobiles", "Shockproof Phone Case",
                "Clear shockproof phone case with raised edges and flexible anti-yellowing material.",
                "399.00", 95, "");

        upsertSeedProduct(products, categories, "Mobiles", "Tempered Glass Pack",
                "Pack of two tempered glass screen protectors with easy alignment frame.",
                "299.00", 110, "");

        upsertSeedProduct(products, categories, "Groceries", "Basmati Rice 5 kg",
                "Long-grain premium basmati rice suitable for biryani, pulao, and everyday meals.",
                "699.00", 85,
                "https://images.unsplash.com/photo-1536304929831-ee1ca9d44906?auto=format&fit=crop&w=900&q=80");

        upsertSeedProduct(products, categories, "Groceries", "Cold Pressed Groundnut Oil",
                "One-litre cold pressed groundnut oil with a rich aroma for Indian cooking.",
                "349.00", 60,
                "https://images.unsplash.com/photo-1474979266404-7eaacbcd87c5?auto=format&fit=crop&w=900&q=80");

        upsertSeedProduct(products, categories, "Groceries", "Masala Tea Pack",
                "Aromatic tea blend with cardamom, ginger, cloves, and robust Assam leaves.",
                "249.00", 90,
                "https://images.unsplash.com/photo-1576092768241-dec231879fc3?auto=format&fit=crop&w=900&q=80");

        upsertSeedProduct(products, categories, "Groceries", "Organic Tur Dal 1 kg",
                "Protein-rich organic tur dal for dal tadka, sambar, and everyday Indian meals.",
                "189.00", 100, "");

        upsertSeedProduct(products, categories, "Groceries", "Dry Fruit Mix",
                "Premium mix of almonds, cashews, raisins, and pistachios packed for healthy snacking.",
                "499.00", 62, "");

        upsertSeedProduct(products, categories, "Beauty", "Aloe Vera Face Gel",
                "Lightweight aloe vera gel for soothing hydration after sun, shaving, or daily cleansing.",
                "299.00", 70,
                "https://images.unsplash.com/photo-1556228578-8c89e6adf883?auto=format&fit=crop&w=900&q=80");

        upsertSeedProduct(products, categories, "Beauty", "Vitamin C Serum",
                "Daily brightening serum with vitamin C and hyaluronic acid for a fresh skin routine.",
                "649.00", 44,
                "https://images.unsplash.com/photo-1620916566398-39f1143ab7be?auto=format&fit=crop&w=900&q=80");

        upsertSeedProduct(products, categories, "Beauty", "Herbal Shampoo",
                "Gentle herbal shampoo with amla and hibiscus extracts for regular hair care.",
                "399.00", 63,
                "https://images.unsplash.com/photo-1626768427958-1f9e76ec1f3e?auto=format&fit=crop&w=900&q=80");

        upsertSeedProduct(products, categories, "Beauty", "Matte Lipstick Set",
                "Set of long-stay matte lipsticks in wearable shades for daily and festive looks.",
                "799.00", 41, "");

        upsertSeedProduct(products, categories, "Beauty", "Sunscreen SPF 50",
                "Lightweight broad-spectrum SPF 50 sunscreen with non-sticky finish for everyday use.",
                "549.00", 68, "");

        upsertSeedProduct(products, categories, "Books", "Java Full Stack Handbook",
                "Practical guide covering Java, Spring MVC, Hibernate, JSP, Maven, and deployment fundamentals.",
                "599.00", 35,
                "https://images.unsplash.com/photo-1512820790803-83ca734da794?auto=format&fit=crop&w=900&q=80");

        upsertSeedProduct(products, categories, "Books", "Clean Code Notebook",
                "Hardbound engineering notebook for architecture sketches, code notes, and sprint planning.",
                "349.00", 48,
                "https://images.unsplash.com/photo-1517842645767-c639042777db?auto=format&fit=crop&w=900&q=80");

        upsertSeedProduct(products, categories, "Books", "Spring MVC Interview Guide",
                "Concise question bank and examples for Spring MVC, Hibernate, JSP, servlets, and Maven interviews.",
                "449.00", 40, "");

        upsertSeedProduct(products, categories, "Books", "Children's Story Book Set",
                "Colorful story book set with short illustrated tales for early readers.",
                "699.00", 29, "");

        upsertSeedProduct(products, categories, "Toys", "STEM Building Blocks",
                "Creative building block kit for problem-solving, model making, and screen-free play.",
                "999.00", 31,
                "https://images.unsplash.com/photo-1587654780291-39c9404d746b?auto=format&fit=crop&w=900&q=80");

        upsertSeedProduct(products, categories, "Toys", "Remote Control Car",
                "Rechargeable remote control stunt car with bright colors and durable wheels.",
                "1499.00", 24,
                "https://images.unsplash.com/photo-1594787318286-3d835c1d207f?auto=format&fit=crop&w=900&q=80");

        upsertSeedProduct(products, categories, "Toys", "Board Game Family Pack",
                "Family board game pack with strategy, word, and quick-play games for weekends.",
                "1299.00", 32, "");

        upsertSeedProduct(products, categories, "Toys", "Art and Craft Kit",
                "Complete craft kit with colors, papers, stickers, glue, and child-safe scissors.",
                "799.00", 52, "");
    }

    private Map<String, Category> ensureCategories() {
        Map<String, Category> categories = new HashMap<String, Category>();
        List<Category> existingCategories = categoryService.findAllCategories();
        for (Category category : existingCategories) {
            categories.put(key(category.getName()), category);
        }

        ensureCategory(categories, "Electronics", "Smart devices, audio gear, and useful accessories.");
        ensureCategory(categories, "Fashion", "Everyday apparel and accessories.");
        ensureCategory(categories, "Home", "Functional products for a better living space.");
        ensureCategory(categories, "Fitness", "Equipment and accessories for active routines.");
        ensureCategory(categories, "Mobiles", "Smartphones, chargers, earbuds, and mobile essentials.");
        ensureCategory(categories, "Groceries", "Daily staples, pantry items, and household food essentials.");
        ensureCategory(categories, "Beauty", "Personal care, grooming, and skincare products.");
        ensureCategory(categories, "Books", "Books, notebooks, and learning material.");
        ensureCategory(categories, "Toys", "Games, toys, and creative play products.");
        return categories;
    }

    private void ensureCategory(Map<String, Category> categories, String name, String description) {
        if (categories.containsKey(key(name))) {
            return;
        }
        CategoryDto dto = new CategoryDto();
        dto.setName(name);
        dto.setDescription(description);
        Category category = categoryService.saveCategory(dto);
        categories.put(key(name), category);
    }

    private Map<String, Product> existingProducts() {
        Map<String, Product> products = new HashMap<String, Product>();
        for (Product product : productService.findAllProducts()) {
            products.put(key(product.getName()), product);
        }
        return products;
    }

    private void upsertSeedProduct(Map<String, Product> products,
                                   Map<String, Category> categories,
                                   String categoryName,
                                   String name,
                                   String description,
                                   String price,
                                   int stockQuantity,
                                   String imageUrl) {
        Category category = categories.get(key(categoryName));
        if (category == null) {
            return;
        }

        Product existing = products.get(key(name));
        ProductDto product = toSeedDto(category, name, description, price, stockQuantity, imageUrl);
        if (existing == null) {
            Product savedProduct = productService.saveProduct(product);
            products.put(key(name), savedProduct);
            return;
        }

        if (needsSeedRefresh(existing)) {
            product.setStockQuantity(existing.getStockQuantity());
            product.setActive(existing.isActive());
            if (!isOldDemoPrice(existing)) {
                product.setPrice(existing.getPrice());
            }
            productService.updateProduct(existing.getId(), product);
        }
    }

    private ProductDto toSeedDto(Category category,
                                 String name,
                                 String description,
                                 String price,
                                 int stockQuantity,
                                 String imageUrl) {
        String mainImageUrl = resolveImageUrl(category.getName(), name, imageUrl);
        ProductDto product = new ProductDto();
        product.setName(name);
        product.setDescription(description);
        product.setPrice(new BigDecimal(price));
        product.setStockQuantity(stockQuantity);
        product.setImageUrl(mainImageUrl);
        product.setImageUrls(galleryImageUrls(category.getName(), name, mainImageUrl));
        product.setActive(true);
        product.setCategoryId(category.getId());
        return product;
    }

    private boolean needsSeedRefresh(Product product) {
        return isOldDemoPrice(product)
                || product.getImageUrl() == null
                || isGeneratedImageRoute(product.getImageUrl())
                || hasMissingGallery(product);
    }

    private boolean isOldDemoPrice(Product product) {
        return product.getPrice() != null && product.getPrice().compareTo(new BigDecimal("200.00")) < 0;
    }

    private boolean hasMissingGallery(Product product) {
        if (product.getImages() == null || product.getImages().size() < 3) {
            return true;
        }
        for (com.ecommerce.entity.ProductImage image : product.getImages()) {
            if (isBlank(image.getImageUrl()) || isGeneratedImageRoute(image.getImageUrl())) {
                return true;
            }
        }
        return false;
    }

    private boolean isGeneratedImageRoute(String imageUrl) {
        return !isBlank(imageUrl) && imageUrl.trim().startsWith("/product-images/");
    }

    private List<String> galleryImageUrls(String categoryName, String productName, String mainImageUrl) {
        List<String> urls = new ArrayList<String>();
        addDistinct(urls, mainImageUrl);
        addDistinct(urls, productSpecificImageUrl(productName));
        for (String categoryImageUrl : categoryGalleryImageUrls(categoryName)) {
            addDistinct(urls, categoryImageUrl);
            if (urls.size() >= 3) {
                break;
            }
        }
        return urls;
    }

    private void addDistinct(List<String> urls, String imageUrl) {
        if (isBlank(imageUrl)) {
            return;
        }
        String trimmed = imageUrl.trim();
        if (!urls.contains(trimmed)) {
            urls.add(trimmed);
        }
    }

    private String resolveImageUrl(String categoryName, String productName, String providedImageUrl) {
        if (!isBlank(providedImageUrl)) {
            return providedImageUrl.trim();
        }
        String productImageUrl = productSpecificImageUrl(productName);
        if (!isBlank(productImageUrl)) {
            return productImageUrl;
        }
        return categoryGalleryImageUrls(categoryName).get(0);
    }

    private String productSpecificImageUrl(String productName) {
        switch (key(productName)) {
            case "portable power bank":
                return "https://images.unsplash.com/photo-1625842268584-8f3296236761?auto=format&fit=crop&w=900&q=80";
            case "noise cancelling headphones":
                return "https://images.unsplash.com/photo-1505740420928-5e560c06d30e?auto=format&fit=crop&w=900&q=80";
            case "linen shirt":
                return "https://images.unsplash.com/photo-1598033129183-c4f50c736f10?auto=format&fit=crop&w=900&q=80";
            case "analog watch":
                return "https://images.unsplash.com/photo-1524592094714-0f0654e20314?auto=format&fit=crop&w=900&q=80";
            case "bedsheet set":
                return "https://images.unsplash.com/photo-1583847268964-b28dc8f51f92?auto=format&fit=crop&w=900&q=80";
            case "non-stick cookware set":
                return "https://images.unsplash.com/photo-1556911220-bff31c812dba?auto=format&fit=crop&w=900&q=80";
            case "skipping rope":
                return "https://images.unsplash.com/photo-1434682881908-b43d0467b798?auto=format&fit=crop&w=900&q=80";
            case "gym gloves":
                return "https://images.unsplash.com/photo-1571019614242-c5c5dee9f50b?auto=format&fit=crop&w=900&q=80";
            case "shockproof phone case":
                return "https://images.unsplash.com/photo-1585060544812-6b45742d762f?auto=format&fit=crop&w=900&q=80";
            case "tempered glass pack":
                return "https://images.unsplash.com/photo-1598327105666-5b89351aff97?auto=format&fit=crop&w=900&q=80";
            case "organic tur dal 1 kg":
                return "https://images.unsplash.com/photo-1586201375761-83865001e31c?auto=format&fit=crop&w=900&q=80";
            case "dry fruit mix":
                return "https://images.unsplash.com/photo-1599599810769-bcde5a160d32?auto=format&fit=crop&w=900&q=80";
            case "matte lipstick set":
                return "https://images.unsplash.com/photo-1586495777744-4413f21062fa?auto=format&fit=crop&w=900&q=80";
            case "sunscreen spf 50":
                return "https://images.unsplash.com/photo-1556229010-6c3f2c9ca5f8?auto=format&fit=crop&w=900&q=80";
            case "spring mvc interview guide":
                return "https://images.unsplash.com/photo-1512820790803-83ca734da794?auto=format&fit=crop&w=900&q=80";
            case "children's story book set":
                return "https://images.unsplash.com/photo-1516979187457-637abb4f9353?auto=format&fit=crop&w=900&q=80";
            case "board game family pack":
                return "https://images.unsplash.com/photo-1610890716171-6b1bb98ffd09?auto=format&fit=crop&w=900&q=80";
            case "art and craft kit":
                return "https://images.unsplash.com/photo-1513364776144-60967b0f800f?auto=format&fit=crop&w=900&q=80";
            default:
                return null;
        }
    }

    private List<String> categoryGalleryImageUrls(String categoryName) {
        List<String> urls = new ArrayList<String>();
        switch (key(categoryName)) {
            case "electronics":
                urls.add("https://images.unsplash.com/photo-1505740420928-5e560c06d30e?auto=format&fit=crop&w=900&q=80");
                urls.add("https://images.unsplash.com/photo-1587829741301-dc798b83add3?auto=format&fit=crop&w=900&q=80");
                urls.add("https://images.unsplash.com/photo-1608043152269-423dbba4e7e1?auto=format&fit=crop&w=900&q=80");
                break;
            case "fashion":
                urls.add("https://images.unsplash.com/photo-1556821840-3a63f95609a7?auto=format&fit=crop&w=900&q=80");
                urls.add("https://images.unsplash.com/photo-1542291026-7eec264c27ff?auto=format&fit=crop&w=900&q=80");
                urls.add("https://images.unsplash.com/photo-1524592094714-0f0654e20314?auto=format&fit=crop&w=900&q=80");
                break;
            case "home":
                urls.add("https://images.unsplash.com/photo-1507473885765-e6ed057f782c?auto=format&fit=crop&w=900&q=80");
                urls.add("https://images.unsplash.com/photo-1514228742587-6b1558fcca3d?auto=format&fit=crop&w=900&q=80");
                urls.add("https://images.unsplash.com/photo-1556911220-bff31c812dba?auto=format&fit=crop&w=900&q=80");
                break;
            case "fitness":
                urls.add("https://images.unsplash.com/photo-1517836357463-d25dfeac3438?auto=format&fit=crop&w=900&q=80");
                urls.add("https://images.unsplash.com/photo-1599058917212-d750089bc07e?auto=format&fit=crop&w=900&q=80");
                urls.add("https://images.unsplash.com/photo-1601925260368-ae2f83cf8b7f?auto=format&fit=crop&w=900&q=80");
                break;
            case "mobiles":
                urls.add("https://images.unsplash.com/photo-1598327105666-5b89351aff97?auto=format&fit=crop&w=900&q=80");
                urls.add("https://images.unsplash.com/photo-1606220945770-b5b6c2c55bf1?auto=format&fit=crop&w=900&q=80");
                urls.add("https://images.unsplash.com/photo-1622043227953-c546fea28a6d?auto=format&fit=crop&w=900&q=80");
                break;
            case "groceries":
                urls.add("https://images.unsplash.com/photo-1536304929831-ee1ca9d44906?auto=format&fit=crop&w=900&q=80");
                urls.add("https://images.unsplash.com/photo-1474979266404-7eaacbcd87c5?auto=format&fit=crop&w=900&q=80");
                urls.add("https://images.unsplash.com/photo-1576092768241-dec231879fc3?auto=format&fit=crop&w=900&q=80");
                break;
            case "beauty":
                urls.add("https://images.unsplash.com/photo-1556228578-8c89e6adf883?auto=format&fit=crop&w=900&q=80");
                urls.add("https://images.unsplash.com/photo-1620916566398-39f1143ab7be?auto=format&fit=crop&w=900&q=80");
                urls.add("https://images.unsplash.com/photo-1586495777744-4413f21062fa?auto=format&fit=crop&w=900&q=80");
                break;
            case "books":
                urls.add("https://images.unsplash.com/photo-1512820790803-83ca734da794?auto=format&fit=crop&w=900&q=80");
                urls.add("https://images.unsplash.com/photo-1517842645767-c639042777db?auto=format&fit=crop&w=900&q=80");
                urls.add("https://images.unsplash.com/photo-1516979187457-637abb4f9353?auto=format&fit=crop&w=900&q=80");
                break;
            case "toys":
                urls.add("https://images.unsplash.com/photo-1587654780291-39c9404d746b?auto=format&fit=crop&w=900&q=80");
                urls.add("https://images.unsplash.com/photo-1594787318286-3d835c1d207f?auto=format&fit=crop&w=900&q=80");
                urls.add("https://images.unsplash.com/photo-1513364776144-60967b0f800f?auto=format&fit=crop&w=900&q=80");
                break;
            default:
                urls.add("https://images.unsplash.com/photo-1607082349566-187342175e2f?auto=format&fit=crop&w=900&q=80");
                urls.add("https://images.unsplash.com/photo-1472851294608-062f824d29cc?auto=format&fit=crop&w=900&q=80");
                urls.add("https://images.unsplash.com/photo-1441986300917-64674bd600d8?auto=format&fit=crop&w=900&q=80");
                break;
        }
        return urls;
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    private String key(String value) {
        return value == null ? "" : value.trim().toLowerCase();
    }
}
