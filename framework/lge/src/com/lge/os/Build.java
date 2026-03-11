package com.lge.os;

import android.os.SystemProperties;

/* JADX INFO: loaded from: classes3.dex */
public class Build {
    private static final String TARGET_OPERATOR_PROPERTY_FALLBACK = "ro.vendor.lge.build.target_operator";
    private static final String TARGET_COUNTRY_PROPERTY_FALLBACK = "ro.vendor.lge.build.target_country";
    private static final String LGE_PLATFORM_VERSION_ORIGINAL_PROPERTY = "ro.build.version.lge_original";
    private static final String LGE_OS_UPGRADED_PROPERTY = "ro.lge.os.upgraded";
    private static final String UNKNOWN = "unknown";
    private static final String DEFAULT_LGE_UPGRADE_FLAG = "false";

    public static class CA_TARGET {
        public static final String OPERATOR = SystemProperties.get(resolveLgeAutoprofilingProperty("SYSTEM_PROP_TARGET_OPERATOR", TARGET_OPERATOR_PROPERTY_FALLBACK), "unknown");
        public static final String COUNTRY = SystemProperties.get(resolveLgeAutoprofilingProperty("SYSTEM_PROP_TARGET_COUNTRY", TARGET_COUNTRY_PROPERTY_FALLBACK), "unknown");
        public static final String REGION = SystemProperties.get("ro.vendor.lge.build.target_region", "unknown");
    }

    public static class LGAPI {
        public static final String VERSION = SystemProperties.get("ro.lge.apiversion", "unknown");
    }

    public static class LGUI_VERSION_CODES {
        public static final int BASE = 1;
        public static final int EMERALD = 2;
        public static final int GARNET = 5;
        public static final int ONYX = 8;
        public static final int OPAL = 7;
        public static final int PEARL = 3;
        public static final int PERIDOT = 9;
        public static final int RUBY = 4;
        public static final int TOPAZ = 6;
        public static final int V7_1 = 71;
        public static final int V7_2 = 72;
        public static final int V8_0 = 80;
        public static final int V9_0 = 90;
    }

    public static class LGUI_VERSION_NAMES {
        public static final int V4_0 = 1;
        public static final int V4_1 = 2;
        public static final int V4_2 = 3;
        public static final int V5_0 = 4;
        public static final int V5_1 = 5;
        public static final int V6_0 = 6;
        public static final int V6_1 = 7;
        public static final int V6_2 = 8;
        public static final int V7_0 = 9;
        public static final int V7_1 = 71;
        public static final int V7_2 = 72;
        public static final int V8_0 = 80;
        public static final int V9_0 = 90;
    }

    public static class VERSION {
        public static final String ORIGINAL_RELEASE = resolveLgeFeature("PLATFORM_VERSION_ORIGINAL", SystemProperties.get(LGE_PLATFORM_VERSION_ORIGINAL_PROPERTY, UNKNOWN));
        public static final boolean IS_OS_UPGRADED = resolveLgeFeature("IS_OS_UPGRADED", DEFAULT_LGE_UPGRADE_FLAG).equalsIgnoreCase("true");
    }

    private static String resolveLgeAutoprofilingProperty(String fieldName, String fallback) {
        return resolveStaticStringField("com.android.internal.telephony.lgeautoprofiling.LgeAutoProfilingConstants", fieldName, fallback);
    }

    private static String resolveLgeFeature(String fieldName, String fallback) {
        return resolveStaticStringField("com.lge.config.Features", fieldName, fallback);
    }

    private static String resolveStaticStringField(String className, String fieldName, String fallback) {
        try {
            Object value = Class.forName(className).getField(fieldName).get(null);
            if (value instanceof String) {
                return (String) value;
            }
        } catch (Exception ignored) {
            // Keep fallback when class/field is not available in this tree.
        }
        return fallback;
    }

    public static class LGUI_VERSION {
        public static final int RELEASE;

        static {
            int release = LGUI_VERSION_CODES.BASE;
            String uiVersion = SystemProperties.get("ro.lge.lguiversion", "");
            switch (uiVersion) {
                case "9.0":
                    release = LGUI_VERSION_CODES.V9_0;
                    break;
                case "8.0":
                    release = LGUI_VERSION_CODES.V8_0;
                    break;
                case "7.2":
                    release = LGUI_VERSION_CODES.V7_2;
                    break;
                case "7.1":
                    release = LGUI_VERSION_CODES.V7_1;
                    break;
                default:
                    release = LGUI_VERSION_CODES.BASE;
                    break;
            }
            RELEASE = release;
        }
    }
}
