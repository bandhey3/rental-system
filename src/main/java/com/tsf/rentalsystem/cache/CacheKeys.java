package com.tsf.rentalsystem.cache;

public final class CacheKeys {
    private CacheKeys() {}

    public static final String USER_PREFIX = "user:";
    public static final String PROPERTY_PREFIX = "property:";
    public static final String PLAN_CONFIG_PREFIX = "plan:";
    public static final String FEATURED_PROPERTIES = "featured_properties";
    public static final String UNREAD_COUNT_PREFIX = "unread:";
    public static final String OTP_PREFIX = "otp:";

    public static String userKey(Long userId) { return USER_PREFIX + userId; }
    public static String propertyKey(Long propertyId) { return PROPERTY_PREFIX + propertyId; }
    public static String unreadKey(Long userId) { return UNREAD_COUNT_PREFIX + userId; }
}
