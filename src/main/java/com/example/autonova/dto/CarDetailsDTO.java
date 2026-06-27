package com.example.autonova.dto;

import java.math.BigDecimal;
import java.util.List;
import java.util.ArrayList;

public class CarDetailsDTO {
    private Long id;
    private String model;
    private String variant;
    private BigDecimal price;
    private String specs;
    private String brandName;
    private Long brandId;
    private List<String> imageUrls = new ArrayList<>();
    private String primaryImageUrl;

    public CarDetailsDTO() {}

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    public String getVariant() { return variant; }
    public void setVariant(String variant) { this.variant = variant; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
    public String getSpecs() { return specs; }
    public void setSpecs(String specs) { this.specs = specs; }
    public String getBrandName() { return brandName; }
    public void setBrandName(String brandName) { this.brandName = brandName; }
    public Long getBrandId() { return brandId; }
    public void setBrandId(Long brandId) { this.brandId = brandId; }
    public List<String> getImageUrls() { return imageUrls; }
    public void setImageUrls(List<String> imageUrls) { this.imageUrls = imageUrls; }
    public String getPrimaryImageUrl() { return primaryImageUrl; }
    public void setPrimaryImageUrl(String primaryImageUrl) { this.primaryImageUrl = primaryImageUrl; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final CarDetailsDTO dto = new CarDetailsDTO();
        public Builder id(Long id) { dto.setId(id); return this; }
        public Builder model(String model) { dto.setModel(model); return this; }
        public Builder variant(String variant) { dto.setVariant(variant); return this; }
        public Builder price(BigDecimal price) { dto.setPrice(price); return this; }
        public Builder specs(String specs) { dto.setSpecs(specs); return this; }
        public Builder brandName(String brandName) { dto.setBrandName(brandName); return this; }
        public Builder brandId(Long brandId) { dto.setBrandId(brandId); return this; }
        public Builder imageUrls(List<String> urls) { dto.setImageUrls(urls); return this; }
        public Builder primaryImageUrl(String url) { dto.setPrimaryImageUrl(url); return this; }
        public CarDetailsDTO build() { return dto; }
    }
}
