package com.lge.os;

import android.os.ServiceManager;
import android.util.Log;
import com.lge.os.IPropertyService;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class PropertyUtils {
    private static final String TAG = "PropertyUtils";
    private static PropertyUtils sInstance = null;
    private static IPropertyService mPropertyService = null;

    public static class PROP_CODE {
        public static final int AAT_CAMERA_OIS = 1913;
        public static final int AAT_LDCAL_CALCOUNT = 1919;
        public static final int AAT_LDCAL_CALSTATUS = 1917;
        public static final int AAT_LDCAL_ERRORSTATUS = 1918;
        public static final int AAT_LDCAL_REALVALUE = 1916;
        public static final int BLUEFACTORYMODE = 2400;
        public static final int BT_DUT_READY = 500;
        public static final int CAMERA_PD_TEST_RESULT = 1925;
        public static final int CAMERA_PD_TEST_STATE = 1926;
        public static final int COMPACTMODE_ENABLED = 3300;
        public static final int DATA_IFACE_MTU_CCMNI0 = 247;
        public static final int DATA_IFACE_MTU_CCMNI1 = 248;
        public static final int DATA_IFACE_MTU_CCMNI2 = 249;
        public static final int DATA_IFACE_MTU_CCMNI3 = 250;
        public static final int DATA_IFACE_MTU_CCMNI4 = 251;
        public static final int DATA_IFACE_MTU_CCMNI5 = 252;
        public static final int DATA_IFACE_MTU_CCMNI6 = 253;
        public static final int DATA_IFACE_MTU_CCMNI7 = 254;
        public static final int DATA_IFACE_MTU_CCMNI8 = 255;
        public static final int DATA_IFACE_MTU_CCMNI9 = 256;
        public static final int DATA_INACTIVETIME_1 = 209;
        public static final int DATA_INACTIVETIME_2 = 210;
        public static final int DATA_INACTIVETIME_3 = 211;
        public static final int DATA_INACTIVETIME_4 = 212;
        public static final int DATA_INACTIVETIME_5 = 213;
        public static final int DATA_INACTIVETIME_6 = 214;
        public static final int DATA_INACTIVETIME_7 = 215;
        public static final int DATA_INACTIVETIME_8 = 216;
        public static final int DATA_IWLAN_CND = 200;
        public static final int DATA_IWLAN_GLADDR0 = 222;
        public static final int DATA_IWLAN_GLADDR1 = 223;
        public static final int DATA_IWLAN_GLADDR2 = 224;
        public static final int DATA_IWLAN_GLADDR3 = 225;
        public static final int DATA_IWLAN_GLADDR4 = 226;
        public static final int DATA_IWLAN_HOADDR0 = 217;
        public static final int DATA_IWLAN_HOADDR1 = 218;
        public static final int DATA_IWLAN_HOADDR2 = 219;
        public static final int DATA_IWLAN_HOADDR3 = 220;
        public static final int DATA_IWLAN_HOADDR4 = 221;
        public static final int DATA_IWLAN_HO_SRCIFACES = 237;
        public static final int DATA_IWLAN_HO_SUB1_SRCIFACES = 238;
        public static final int DATA_IWLAN_SUB1_GLADDR0 = 232;
        public static final int DATA_IWLAN_SUB1_GLADDR1 = 233;
        public static final int DATA_IWLAN_SUB1_GLADDR2 = 234;
        public static final int DATA_IWLAN_SUB1_GLADDR3 = 235;
        public static final int DATA_IWLAN_SUB1_GLADDR4 = 236;
        public static final int DATA_IWLAN_SUB1_HOADDR0 = 227;
        public static final int DATA_IWLAN_SUB1_HOADDR1 = 228;
        public static final int DATA_IWLAN_SUB1_HOADDR2 = 229;
        public static final int DATA_IWLAN_SUB1_HOADDR3 = 230;
        public static final int DATA_IWLAN_SUB1_HOADDR4 = 231;
        public static final int DATA_LTE_IPV4_DEV0 = 201;
        public static final int DATA_LTE_IPV4_DEV1 = 202;
        public static final int DATA_LTE_IPV4_DEV2 = 203;
        public static final int DATA_LTE_IPV4_DEV3 = 204;
        public static final int DATA_LTE_IPV4_DEV4 = 205;
        public static final int DATA_LTE_IPV4_DEV5 = 206;
        public static final int DATA_LTE_IPV4_DEV6 = 207;
        public static final int DATA_LTE_IPV4_DEV7 = 208;
        public static final int DATA_MIPNAI = 241;
        public static final int DATA_OIS_RESULT = 1914;
        public static final int DATA_SIPNAI = 240;
        public static final int DATA_TETHER_FLAG = 239;
        public static final int DD_TOUCH_ENABLE = 3800;
        public static final int FACEPRINT_ENABLE_LOGGING = 3602;
        public static final int FACEPRINT_INFORM_CAMERA = 3601;
        public static final int FACEPRINT_USE_CAMERA = 3600;
        public static final int FACTORY_CPPRELOADS = 2407;
        public static final int FACTORY_LDU_CSN = 2402;
        public static final int FACTORY_PIF = 2408;
        public static final int FACTORY_QEM = 2412;
        public static final int GSM_LTE_T3402 = 2000;
        public static final int HANDID_ENABLE_LOGGING = 4000;
        public static final int HDMI_BLOCKING = 1704;
        public static final int HDR_DISABLE = 1702;
        public static final int HDR_DISABLE2 = 1703;
        public static final int HW_CAMCORDER_FPSRANGE = 1900;
        public static final int HW_FTM_PTT_START = 1115;
        public static final int LGSETUPWIZARD_FRP_UNTRUSTED = 3202;
        public static final int LGSETUPWIZARD_STATUS = 3200;
        public static final int MDM_OSUPGRADE = 3503;
        public static final int PERSIST_AUDIO_HIFI_ADV_SUPPORT = 1400;
        public static final int PERSIST_AUDIO_HIFI_DAC = 1401;
        public static final int PERSIST_AUDIO_VOICE_CLARITY = 1403;
        public static final int PERSIST_BT_NONAFH = 1601;
        public static final int PERSIST_BT_SAP = 1600;
        public static final int PERSIST_CAMERA_EEPROM_AAT = 1903;
        public static final int PERSIST_CAMERA_PDAF_AAT = 1911;
        public static final int PERSIST_CAMERA_PROBE_FAILED = 1924;
        public static final int PERSIST_CNE_FEATURE = 4001;
        public static final int PERSIST_DATA_FRONT_MINFPS = 1905;
        public static final int PERSIST_DATA_LTEDSDS = 242;
        public static final int PERSIST_DATA_NETMGRD_MTU = 245;
        public static final int PERSIST_DATA_NETMGRD_MTU_0 = 243;
        public static final int PERSIST_DATA_NETMGRD_MTU_1 = 244;
        public static final int PERSIST_DATA_OIS_VENDOR = 1912;
        public static final int PERSIST_DATA_REAR_MINFPS = 1906;
        public static final int PERSIST_ECC_HIDDENMENU = 709;
        public static final int PERSIST_GNSS_LPPE_SUPPORT = 3700;
        public static final int PERSIST_GNSS_RUNTIME_LOG_LEVEL = 3702;
        public static final int PERSIST_GNSS_WEEK_NUMBER = 3701;
        public static final int PERSIST_HARDRESET = 1205;
        public static final int PERSIST_IMS_ATCMD_SUPPORTED = 2300;
        public static final int PERSIST_IMS_DUALVOLTE = 2301;
        public static final int PERSIST_LIVEDEMOUNIT = 1802;
        public static final int PERSIST_MODEMPORT_ENABLED = 2414;
        public static final int PERSIST_MODEM_DATA_CLEAR = 2413;
        public static final int PERSIST_OTA_ENABLE = 1106;
        public static final int PERSIST_RADIO_ADB_LOG_ON_LG = 3003;
        public static final int PERSIST_RADIO_ADB_QMI_ON = 3000;
        public static final int PERSIST_RADIO_CLIR0 = 2007;
        public static final int PERSIST_RADIO_CLIR1 = 2008;
        public static final int PERSIST_RADIO_CLIR2 = 2009;
        public static final int PERSIST_RADIO_ENABLE_TEMP_DDS = 246;
        public static final int PERSIST_RIL_LTESIMINFO = 704;
        public static final int PERSIST_RIL_LTESIMINFO0 = 705;
        public static final int PERSIST_RIL_LTESIMINFO1 = 706;
        public static final int PERSIST_RIL_LTESIMINFO2 = 707;
        public static final int PERSIST_RIL_LTESIMINFO3 = 708;
        public static final int PERSIST_SAR_DEPENDMODE = 3900;
        public static final int PERSIST_SAR_FAKESTATUS = 3901;
        public static final int PERSIST_SAR_KEEPONOFF = 3902;
        public static final int PERSIST_SERVICE_BSM_ENABLE = 2208;
        public static final int PERSIST_SERVICE_BSM_STATUS = 1224;
        public static final int PERSIST_SERVICE_CHG_MODE = 1202;
        public static final int PERSIST_SERVICE_CRASH_ENABLE = 2205;
        public static final int PERSIST_SERVICE_EVENTS_ENABLE = 2202;
        public static final int PERSIST_SERVICE_FAKEBATT = 1200;
        public static final int PERSIST_SERVICE_FG_ENABLE = 2207;
        public static final int PERSIST_SERVICE_HVDCPFAKEMODE = 1204;
        public static final int PERSIST_SERVICE_KERNEL_ENABLE = 2204;
        public static final int PERSIST_SERVICE_MAIN_ENABLE = 2200;
        public static final int PERSIST_SERVICE_POWER_ENABLE = 2206;
        public static final int PERSIST_SERVICE_RADIO_ENABLE = 2203;
        public static final int PERSIST_SERVICE_SETWIZ_ENABLE = 3201;
        public static final int PERSIST_SERVICE_SYSTEM_ENABLE = 2201;
        public static final int PERSIST_SERVICE_USBCURRENTMAX = 1203;
        public static final int PERSIST_SMS_CBTESTMODE = 801;
        public static final int PERSIST_SMS_DISABLELOG = 800;
        public static final int PERSIST_SYS_ENABLE_HARDRESET = 1210;
        public static final int PERSIST_SYS_HIGHLUX_MENU_ON = 1206;
        public static final int PERSIST_SYS_STORE_DEMO_ENABLED = 1201;
        public static final int PERSIST_SYS_THERMALD_MITI_OFF2 = 1209;
        public static final int PERSIST_TUWB = 710;
        public static final int PERSIST_USB_COMPLIANCE_MODE = 3100;
        public static final int PERSIST_USB_DIAG_ENABLE = 3101;
        public static final int PERSIST_USB_HOST_DISABLE = 3102;
        public static final int PERSIST_USB_MOISTURE_EN = 3105;
        public static final int PERSIST_USB_PD_REV3_DISABLE = 3103;
        public static final int PERSIST_USB_PROVISIONED = 1000;
        public static final int PERSIST_USB_TYPEC_MODE = 3106;
        public static final int PERSIST_VIDEO_ENHANCER = 1700;
        public static final int PERSIST_WLAN_CHAIN = 1104;
        public static final int PERSIST_WLAN_KPI_START = 1105;
        public static final int PLATFORM_TYPE = 2;
        public static final int PROPERTY_HAL_TEST = 1;
        public static final int PROP_LAOP_PROP_RO_LGE_SIMNUM = 2777;
        public static final int PROP_LAOP_SAP_ETC_SYMLINKS = 2776;
        public static final int PROP_PERSIST_COTA_CHANGED = 2702;
        public static final int PROP_PERSIST_COTA_COUNTRY = 2703;
        public static final int PROP_PERSIST_COTA_OPERATOR = 2704;
        public static final int PROP_PERSIST_FLEX_ENABLE = 2731;
        public static final int PROP_PERSIST_FLEX_ICCID = 2732;
        public static final int PROP_PERSIST_FLEX_NT_MCCMNC = 2733;
        public static final int PROP_PERSIST_LAOT_ENABLE = 2718;
        public static final int PROP_PERSIST_LAOT_ICCID = 2719;
        public static final int PROP_PERSIST_NAOP_LAST_CARRIER = 2722;
        public static final int PROP_PERSIST_NAOP_LAST_ICCID = 2723;
        public static final int PROP_PERSIST_NAOP_UICC_ICCID = 2724;
        public static final int PROP_PERSIST_NTCODE_LIST = 2778;
        public static final int PROP_PERSIST_SBP_BACKUP = 2700;
        public static final int PROP_PERSIST_SBP_CLIENTID_CHANGED = 2701;
        public static final int PROP_PERSIST_SBP_CUPSS_CHANGED = 2705;
        public static final int PROP_PERSIST_SBP_CUPSS_NEXTROOT = 2706;
        public static final int PROP_PERSIST_SBP_CUPSS_PREV_ROOTDIR = 2707;
        public static final int PROP_PERSIST_SBP_CUPSS_SUBCA_PREV = 2708;
        public static final int PROP_PERSIST_SBP_CUPSS_SUBCA_PROP = 2709;
        public static final int PROP_PERSIST_SBP_DATA_UPDATE = 2711;
        public static final int PROP_PERSIST_SBP_FIRST_BOOT = 2712;
        public static final int PROP_PERSIST_SBP_FIRST_MCC = 2713;
        public static final int PROP_PERSIST_SBP_FIRST_MCCMNC = 2714;
        public static final int PROP_PERSIST_SBP_ICCID = 2715;
        public static final int PROP_PERSIST_SBP_ICCID_MCC = 2716;
        public static final int PROP_PERSIST_SBP_LAOP_INCREMENTAL = 2717;
        public static final int PROP_PERSIST_SBP_NTCODE = 2725;
        public static final int PROP_PERSIST_SBP_NTCODE_CHANGED = 2726;
        public static final int PROP_PERSIST_SBP_NTCODE_MCCMNC_LIST = 2721;
        public static final int PROP_PERSIST_SBP_NTCODE_MCC_LIST = 2720;
        public static final int PROP_PERSIST_SBP_NT_SUBSETLIST = 2745;
        public static final int PROP_PERSIST_SBP_OP_INFO = 2727;
        public static final int PROP_PERSIST_SBP_RADIO_FIRST_MCCMNC = 2728;
        public static final int PROP_PERSIST_SBP_REGINAL_MCC = 2730;
        public static final int PROP_PERSIST_SBP_SIM2_COUNTRY = 2739;
        public static final int PROP_PERSIST_SBP_SIM2_OPERATOR = 2740;
        public static final int PROP_PERSIST_SBP_SIM2_OPERATOR_SUB = 2741;
        public static final int PROP_PERSIST_SBP_SIM_CHANGED = 2742;
        public static final int PROP_PERSIST_SBP_SIM_COUNTRY = 2734;
        public static final int PROP_PERSIST_SBP_SIM_FIXED = 2729;
        public static final int PROP_PERSIST_SBP_SIM_OPERATOR = 2735;
        public static final int PROP_PERSIST_SBP_SIM_OPERATOR_FIRST = 2736;
        public static final int PROP_PERSIST_SBP_SIM_OPERATOR_SUB = 2737;
        public static final int PROP_PERSIST_SBP_SIM_PROFILE = 2738;
        public static final int PROP_PERSIST_SBP_UNIFIED_VERSION = 2710;
        public static final int PROP_PERSIST_SMARTCA_CHANGED = 2743;
        public static final int PROP_PERSIST_SMARTCA_UNDO = 2744;
        public static final int PROP_RIL_SBP_READ_ICCID = 2774;
        public static final int PROP_RO_BUILD_UI_BASE_CA = 2746;
        public static final int PROP_RO_FINGERPRINT_SENSOR = 2753;
        public static final int PROP_RO_GYRO = 2754;
        public static final int PROP_RO_LAOP = 2755;
        public static final int PROP_RO_LAOP_BRAND = 2756;
        public static final int PROP_RO_LAOP_DEFAULT_COUNTRY = 2757;
        public static final int PROP_RO_LAOP_DEFAULT_OPERATOR = 2758;
        public static final int PROP_RO_LGE_BUILD_DEFAULT_COUNTRY = 2747;
        public static final int PROP_RO_LGE_PETNAME = 2763;
        public static final int PROP_RO_LGE_REVSHARE_VER = 2764;
        public static final int PROP_RO_NAOP = 2759;
        public static final int PROP_RO_NAOP_SUPPORT_SPRINT = 2760;
        public static final int PROP_RO_OP_INTEGRATION = 2765;
        public static final int PROP_RO_SBP = 2766;
        public static final int PROP_RO_SBP_CROSS_DOWNLOAD = 2751;
        public static final int PROP_RO_SBP_CUPSSGROUP = 2752;
        public static final int PROP_RO_SBP_CUPSS_OPDIR = 2748;
        public static final int PROP_RO_SBP_CUPSS_ROOTDIR = 2749;
        public static final int PROP_RO_SBP_DEL_COUNTRY_APK = 2750;
        public static final int PROP_RO_SBP_NTCODE_MCC = 2761;
        public static final int PROP_RO_SBP_OPENSW = 2762;
        public static final int PROP_RO_SBP_OPRESIZE_ENABLED = 2768;
        public static final int PROP_RO_SBP_OP_PRELOADTYPE = 2767;
        public static final int PROP_RO_SBP_SIM_OPERATOR_USE = 2771;
        public static final int PROP_RO_SBP_SINGLECA_ENABLE = 2772;
        public static final int PROP_RO_SBP_SINGLECA_SUBMIT = 2773;
        public static final int PROP_RO_SBP_UI = 2769;
        public static final int PROP_RO_SBP_VERSION = 2770;
        public static final int PROP_SYS_SBP_SIM_COUNTRY = 2775;
        public static final int QNOVO_QNI_HEALTH = 1220;
        public static final int QNOVO_QNI_PROJECTED = 1223;
        public static final int QNOVO_QNI_SAFETY = 1221;
        public static final int QNOVO_QNI_VT_WARNING = 1222;
        public static final int RCTD_FLAG = 3501;
        public static final int RCTD_ROOTED = 3502;
        public static final int RIL_CSCATEGORY = 700;
        public static final int RIL_ECCLIST_AUTOPROFILE = 701;
        public static final int RIL_ECCLIST_AUTOPROFILE1 = 702;
        public static final int RIL_ECCLIST_AUTOPROFILE2 = 703;
        public static final int RIL_ECCLIST_WITHCAT = 2002;
        public static final int RIL_ECCLIST_WITHCAT1 = 2003;
        public static final int RIL_LTE_INFO = 2004;
        public static final int RIL_LTE_ULCA = 2001;
        public static final int RIL_MODEMBSP_BOOTUP = 1301;
        public static final int RIL_MODEM_UUID_INFO = 1300;
        public static final int RIL_NITZ_RECEIVED = 600;
        public static final int RIL_ROAMING_MASK = 2005;
        public static final int RIL_SIM_INSERTED_SLOT1 = 100;
        public static final int RIL_SIM_INSERTED_SLOT2 = 101;
        public static final int RIL_SIM_INSERTED_SLOT3 = 102;
        public static final int RIL_SIM_INSERTED_SLOT4 = 103;
        public static final int RIL_VSS_COMMON_INIT = 3001;
        public static final int RIL_VSS_NV_INIT = 3002;
        public static final int RIL_WCDMA_SSMENU = 2006;
        public static final int RO_AUX_CAMERA = 1922;
        public static final int RO_BETAPOPUP = 1805;
        public static final int RO_BOOT_DDR_INFO = 902;
        public static final int RO_BOOT_DTV = 2405;
        public static final int RO_BOOT_FMRADIO = 2406;
        public static final int RO_BOOT_HW_CABLE = 1208;
        public static final int RO_BOOT_HW_REVISION = 1207;
        public static final int RO_BOOT_HW_SUBREV = 900;
        public static final int RO_BOOT_HYDRA = 1800;
        public static final int RO_BOOT_NFC_VENDOR = 1500;
        public static final int RO_BOOT_SPECIAL_EDITION = 1801;
        public static final int RO_CHIP_VENDOR = 1804;
        public static final int RO_DEV_FMODE = 1904;
        public static final int RO_DEV_FMODE_EXIF = 1901;
        public static final int RO_DEV_FMODE_EXIF_ATNT = 1902;
        public static final int RO_LOGICAL_CAMERA = 1923;
        public static final int RO_MINIOS_BOOTCOMPLETE = 2409;
        public static final int RO_MINIOS_BOOTSTART = 2410;
        public static final int RO_MINIOS_ENABLE = 2404;
        public static final int RO_PHYSICAL_CAMERA = 1921;
        public static final int RO_SUFFIX = 2403;
        public static final int RO_SWVERSION_DISP = 1807;
        public static final int RO_SWVERSION_SHORTDATE = 2401;
        public static final int RO_SWVERSION_SVN = 2411;
        public static final int RO_USE_OPR_WALLPAPER = 1808;
        public static final int RO_VIB_MAGNITUDE_INDEX = 1402;
        public static final int RO_WMC = 400;
        public static final int RUNTIME_LDU_RES = 1803;
        public static final int SAATTEST = 1920;
        public static final int SAAT_OFFSETCAL = 1915;
        public static final int SERVICE_KEYGUARD_STATUS = 2100;
        public static final int SETUPDATAENABLE_STATUS = 3203;
        public static final int USB_ADB_SKIP_AUTH = 901;
        public static final int USB_COMPLIANCE_STATE = 3104;
        public static final int USB_TYPEC_STATE = 3107;
        public static final int VIDEO_PLAYER_VE_ENABLE = 1701;
        public static final int VOLD_PUBLICVOLUME_UUID = 2600;
        public static final int VRCORE_MODE_ON = 1212;
        public static final int VTMODE = 1211;
        public static final int WFD_SPMIRRORING_BACKLIGHT = 3400;
        public static final int WIFI_FCC_VERSION = 1107;
        public static final int WIFI_FTM_TEST = 1108;
        public static final int WIFI_FTM_WIFIFTMD_START = 1113;
        public static final int WIFI_LGE_KPI = 1118;
        public static final int WIFI_SSR = 1109;
        public static final int WINE_IME = 2415;
        public static final int WLAN_CHIP_QCA_VERSION = 1116;
        public static final int WLAN_CHIP_VENDOR = 1100;
        public static final int WLAN_CHIP_VERSION = 1101;
        public static final int WLAN_CMCC_CONNECT_TYPE = 1110;
        public static final int WLAN_EARPIECE = 1102;
        public static final int WLAN_FTMTEST_AUTOCAL = 1111;
        public static final int WLAN_MDM_AUTOCONNECTPOLICY = 3500;
        public static final int WLAN_PASSPOINT_SETTING = 1114;
        public static final int WLAN_START_RUNTIME = 1103;
        public static final int WLAN_WIFISHARING_PH1 = 1112;
    }

    public static PropertyUtils getInstance() {
        if (sInstance == null) {
            synchronized (PropertyUtils.class) {
                if (sInstance == null) {
                    sInstance = new PropertyUtils();
                }
            }
        }
        return sInstance;
    }

    private PropertyUtils() {
        try {
            mPropertyService = getPropertyService();
        } catch (Exception e) {
            throw new RuntimeException("Can not get IProperty service");
        }
    }

    private IPropertyService getPropertyService() {
        return IPropertyService.Stub.asInterface(ServiceManager.getService("lge_property"));
    }

    public String get(int key, String def) {
        Objects.requireNonNull(def, "def must not be null.");
        if (mPropertyService == null) {
            mPropertyService = getPropertyService();
            if (mPropertyService == null) {
                Log.w(TAG, "PropertyService not ready, get: " + key + ", " + def);
                return def;
            }
        }
        try {
            return mPropertyService.getVendorProperty(key, def);
        } catch (Exception e) {
            Log.w(TAG, "Not found LG vendor property: " + key + " - " + def + " returns", e);
            return def;
        }
    }

    public int getInt(int key, int def) {
        String val = get(key, String.valueOf(def));
        try {
            return Integer.parseInt(val);
        } catch (NumberFormatException e) {
            Log.w(TAG, "Invalid number format: " + val);
            return def;
        }
    }

    public long getLong(int key, long def) {
        String val = get(key, String.valueOf(def));
        try {
            return Long.parseLong(val);
        } catch (NumberFormatException e) {
            Log.w(TAG, "Invalid number format: " + val);
            return def;
        }
    }

    public boolean getBoolean(int key, boolean def) {
        String val = get(key, String.valueOf(def));
        try {
            return Boolean.parseBoolean(val);
        } catch (Exception e) {
            Log.w(TAG, "Invalid format: " + val);
            return def;
        }
    }

    public void set(int key, String val) {
        Objects.requireNonNull(val, "val must not be null.");
        if (mPropertyService == null) {
            mPropertyService = getPropertyService();
            if (mPropertyService == null) {
                Log.w(TAG, "PropertyService not ready, set: " + key + ", " + val);
                return;
            }
        }
        try {
            mPropertyService.setVendorProperty(key, val);
        } catch (Exception e) {
            Log.w(TAG, "Can not set LG vendor property: " + key + " as " + val, e);
        }
    }
}