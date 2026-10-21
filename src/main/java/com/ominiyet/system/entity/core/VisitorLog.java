package com.ominiyet.system.entity.core;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.UuidGenerator;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(
    name = "visitor_logs",
    indexes = {
        @Index(name = "idx_visitor_visited_at", columnList = "visited_at"),
        @Index(name = "idx_visitor_ip_address", columnList = "ip_address")
    }
)
public class VisitorLog {

    @Id
    @GeneratedValue
    @UuidGenerator
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(name = "id", updatable = false, nullable = false, length = 36)
    private UUID id;

    @Column(name = "ip_address", length = 45)
    private String ipAddress;

    @Column(name = "latitude")
    private Double latitude;

    @Column(name = "longitude")
    private Double longitude;

    @Column(name = "accuracy")
    private Double accuracy;

    @Column(name = "city", length = 100)
    private String city;

    @Column(name = "country", length = 100)
    private String country;

    @Column(name = "country_code", length = 10)
    private String countryCode;

    @Column(name = "page_url", length = 500)
    private String pageUrl;

    @Column(name = "referrer", length = 500)
    private String referrer;

    @Column(name = "user_agent", length = 512)
    private String userAgent;

    @Column(name = "device", length = 50)
    private String device;

    @CreationTimestamp
    @Column(name = "visited_at", nullable = false, updatable = false)
    private LocalDateTime visitedAt;

    public VisitorLog() {
    }

    public VisitorLog(UUID id, String ipAddress, Double latitude, Double longitude, Double accuracy,
                      String city, String country, String countryCode, String pageUrl,
                      String referrer, String userAgent, String device, LocalDateTime visitedAt) {
        this.id = id;
        this.ipAddress = ipAddress;
        this.latitude = latitude;
        this.longitude = longitude;
        this.accuracy = accuracy;
        this.city = city;
        this.country = country;
        this.countryCode = countryCode;
        this.pageUrl = pageUrl;
        this.referrer = referrer;
        this.userAgent = userAgent;
        this.device = device;
        this.visitedAt = visitedAt;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    public Double getLatitude() {
        return latitude;
    }

    public void setLatitude(Double latitude) {
        this.latitude = latitude;
    }

    public Double getLongitude() {
        return longitude;
    }

    public void setLongitude(Double longitude) {
        this.longitude = longitude;
    }

    public Double getAccuracy() {
        return accuracy;
    }

    public void setAccuracy(Double accuracy) {
        this.accuracy = accuracy;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getCountryCode() {
        return countryCode;
    }

    public void setCountryCode(String countryCode) {
        this.countryCode = countryCode;
    }

    public String getPageUrl() {
        return pageUrl;
    }

    public void setPageUrl(String pageUrl) {
        this.pageUrl = pageUrl;
    }

    public String getReferrer() {
        return referrer;
    }

    public void setReferrer(String referrer) {
        this.referrer = referrer;
    }

    public String getUserAgent() {
        return userAgent;
    }

    public void setUserAgent(String userAgent) {
        this.userAgent = userAgent;
    }

    public String getDevice() {
        return device;
    }

    public void setDevice(String device) {
        this.device = device;
    }

    public LocalDateTime getVisitedAt() {
        return visitedAt;
    }

    public void setVisitedAt(LocalDateTime visitedAt) {
        this.visitedAt = visitedAt;
    }

    public static VisitorLogBuilder builder() {
        return new VisitorLogBuilder();
    }

    public static class VisitorLogBuilder {
        private UUID id;
        private String ipAddress;
        private Double latitude;
        private Double longitude;
        private Double accuracy;
        private String city;
        private String country;
        private String countryCode;
        private String pageUrl;
        private String referrer;
        private String userAgent;
        private String device;
        private LocalDateTime visitedAt;

        VisitorLogBuilder() {
        }

        public VisitorLogBuilder id(UUID id) {
            this.id = id;
            return this;
        }

        public VisitorLogBuilder ipAddress(String ipAddress) {
            this.ipAddress = ipAddress;
            return this;
        }

        public VisitorLogBuilder latitude(Double latitude) {
            this.latitude = latitude;
            return this;
        }

        public VisitorLogBuilder longitude(Double longitude) {
            this.longitude = longitude;
            return this;
        }

        public VisitorLogBuilder accuracy(Double accuracy) {
            this.accuracy = accuracy;
            return this;
        }

        public VisitorLogBuilder city(String city) {
            this.city = city;
            return this;
        }

        public VisitorLogBuilder country(String country) {
            this.country = country;
            return this;
        }

        public VisitorLogBuilder countryCode(String countryCode) {
            this.countryCode = countryCode;
            return this;
        }

        public VisitorLogBuilder pageUrl(String pageUrl) {
            this.pageUrl = pageUrl;
            return this;
        }

        public VisitorLogBuilder referrer(String referrer) {
            this.referrer = referrer;
            return this;
        }

        public VisitorLogBuilder userAgent(String userAgent) {
            this.userAgent = userAgent;
            return this;
        }

        public VisitorLogBuilder device(String device) {
            this.device = device;
            return this;
        }

        public VisitorLogBuilder visitedAt(LocalDateTime visitedAt) {
            this.visitedAt = visitedAt;
            return this;
        }

        public VisitorLog build() {
            return new VisitorLog(
                id, ipAddress, latitude, longitude, accuracy,
                city, country, countryCode, pageUrl, referrer,
                userAgent, device, visitedAt
            );
        }
    }
}
