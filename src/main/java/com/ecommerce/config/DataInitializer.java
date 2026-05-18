package com.ecommerce.config;

import com.ecommerce.model.*;
import com.ecommerce.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired private UserRepo userRepo;
    @Autowired private CategoryRepo categoryRepo;
    @Autowired private ProductRepo productRepo;
    @Autowired private CartRepo cartRepo;
    @Autowired private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (userRepo.count() > 0) return; // Skip if already seeded

        System.out.println("🌱 Seeding demo data...");

        // ===== USERS =====
        User admin = userRepo.save(User.builder()
                .firstName("Admin").lastName("User")
                .email("admin@ecommerce.com")
                .password(passwordEncoder.encode("admin123"))
                .phone("9999999999")
                .role(User.Role.ADMIN)
                .build());

        User customer = userRepo.save(User.builder()
                .firstName("John").lastName("Doe")
                .email("john@example.com")
                .password(passwordEncoder.encode("john123"))
                .phone("8888888888")
                .role(User.Role.CUSTOMER)
                .build());

        cartRepo.save(Cart.builder().user(admin).build());
        cartRepo.save(Cart.builder().user(customer).build());

        // ===== CATEGORIES =====
        Category electronics = categoryRepo.save(Category.builder()
                .name("Electronics")
                .description("Latest gadgets and electronics")
                .imageUrl("https://via.placeholder.com/300x200?text=Electronics")
                .build());

        Category clothing = categoryRepo.save(Category.builder()
                .name("Clothing")
                .description("Fashion and apparel")
                .imageUrl("https://via.placeholder.com/300x200?text=Clothing")
                .build());

        Category books = categoryRepo.save(Category.builder()
                .name("Books")
                .description("Books and educational materials")
                .imageUrl("https://via.placeholder.com/300x200?text=Books")
                .build());

        Category homeAppliances = categoryRepo.save(Category.builder()
                .name("Home Appliances")
                .description("Home and kitchen appliances")
                .imageUrl("https://via.placeholder.com/300x200?text=Appliances")
                .build());

        // ===== PRODUCTS =====
        productRepo.save(Product.builder()
                .name("iPhone 15 Pro").brand("Apple")
                .description("Latest iPhone with A17 Pro chip, 48MP camera system")
                .price(new BigDecimal("129999")).discountedPrice(new BigDecimal("119999"))
                .stockQuantity(50).category(electronics).active(true)
                .imageUrl("https://via.placeholder.com/300x300?text=iPhone+15")
                .build());

        productRepo.save(Product.builder()
                .name("Samsung Galaxy S24").brand("Samsung")
                .description("Flagship Android phone with AI features")
                .price(new BigDecimal("89999")).discountedPrice(new BigDecimal("79999"))
                .stockQuantity(75).category(electronics).active(true)
                .imageUrl("https://via.placeholder.com/300x300?text=Galaxy+S24")
                .build());

        productRepo.save(Product.builder()
                .name("Sony WH-1000XM5").brand("Sony")
                .description("Industry-leading noise cancelling headphones")
                .price(new BigDecimal("29999")).discountedPrice(new BigDecimal("24999"))
                .stockQuantity(100).category(electronics).active(true)
                .imageUrl("https://via.placeholder.com/300x300?text=Sony+WH")
                .build());

        productRepo.save(Product.builder()
                .name("MacBook Air M3").brand("Apple")
                .description("Thin, light, and powerful laptop with M3 chip")
                .price(new BigDecimal("114900")).discountedPrice(new BigDecimal("109900"))
                .stockQuantity(30).category(electronics).active(true)
                .imageUrl("https://via.placeholder.com/300x300?text=MacBook+Air")
                .build());

        productRepo.save(Product.builder()
                .name("Levi's 511 Slim Jeans").brand("Levi's")
                .description("Classic slim fit jeans in stretch denim")
                .price(new BigDecimal("3999")).discountedPrice(new BigDecimal("2999"))
                .stockQuantity(200).category(clothing).active(true)
                .imageUrl("https://via.placeholder.com/300x300?text=Levis+Jeans")
                .build());

        productRepo.save(Product.builder()
                .name("Nike Air Max 270").brand("Nike")
                .description("Comfortable running shoes with Air Max cushioning")
                .price(new BigDecimal("8999")).discountedPrice(new BigDecimal("7499"))
                .stockQuantity(150).category(clothing).active(true)
                .imageUrl("https://via.placeholder.com/300x300?text=Nike+Air+Max")
                .build());

        productRepo.save(Product.builder()
                .name("Clean Code by Robert Martin").brand("Prentice Hall")
                .description("A handbook of agile software craftsmanship")
                .price(new BigDecimal("2999")).discountedPrice(new BigDecimal("1999"))
                .stockQuantity(300).category(books).active(true)
                .imageUrl("https://via.placeholder.com/300x300?text=Clean+Code")
                .build());

        productRepo.save(Product.builder()
                .name("Spring Boot in Action").brand("Manning")
                .description("A practical guide to Spring Boot development")
                .price(new BigDecimal("3499")).discountedPrice(new BigDecimal("2499"))
                .stockQuantity(250).category(books).active(true)
                .imageUrl("https://via.placeholder.com/300x300?text=Spring+Boot+Book")
                .build());

        productRepo.save(Product.builder()
                .name("Dyson V15 Detect").brand("Dyson")
                .description("Powerful cordless vacuum with laser dust detection")
                .price(new BigDecimal("54900")).discountedPrice(new BigDecimal("49900"))
                .stockQuantity(40).category(homeAppliances).active(true)
                .imageUrl("https://via.placeholder.com/300x300?text=Dyson+V15")
                .build());

        productRepo.save(Product.builder()
                .name("Instant Pot Duo 7-in-1").brand("Instant Pot")
                .description("Multi-use pressure cooker, slow cooker, rice cooker and more")
                .price(new BigDecimal("8999")).discountedPrice(new BigDecimal("6999"))
                .stockQuantity(80).category(homeAppliances).active(true)
                .imageUrl("https://via.placeholder.com/300x300?text=Instant+Pot")
                .build());

        System.out.println("✅ Demo data seeded successfully!");
        System.out.println("   👤 Admin:    admin@ecommerce.com / admin123");
        System.out.println("   👤 Customer: john@example.com / john123");
    }
}
