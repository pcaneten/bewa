package com.patriccodes.bewa.entity;

import java.time.OffsetDateTime;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name = "companies")
public class Company {

    // add fields
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "name", nullable = false, length = 255)
    private String name;

    @Column (name = "website_url", length = 500) 
    private String websiteUrl;

    @Column (name = "street", length = 255)
    private String street;

    @Column (name = "postcode", length = 20)
    private String postcode;

    @Column (name = "city", length = 120)
    private String city;

    @Column (name = "industry", length = 120)
    private String industry;

    @Column (name = "summary", columnDefinition = "TEXT")
    private String summary;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column (name = "extra_json", columnDefinition = "jsonb")
    private String extraJson;

    @Column (name = "created_at", nullable = false, updatable = false)
    private OffsetDateTime createdAt;

    // add constructors
    public Company() {
    }

    public Company(String name, String websiteUrl, String city) {
        this.name = name;
        this.websiteUrl = websiteUrl;
        this.city = city;
    }
    
    

    // add getters and setters 
 
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getWebsiteUrl() {
        return websiteUrl;
    }

    public void setWebsiteUrl(String websiteUrl) {
        this.websiteUrl = websiteUrl;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getPostcode() {
        return postcode;
    }

    public void setPostcode(String postcode) {
        this.postcode = postcode;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getIndustry() {
        return industry;
    }

    public void setIndustry(String industry) {
        this.industry = industry;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getExtraJson() {
        return extraJson;
    }

    public void setExtraJson(String extraJson) {
        this.extraJson = extraJson;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }


    // Other Methods, like @PrePersist to set createdAt before persisting

    @PrePersist
    protected void onCreate() {
        if (this.createdAt == null) {
            this.createdAt = OffsetDateTime.now();
        }
    }


}
