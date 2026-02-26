package com.p125uc.webview.export.extension;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Pair;
import android.webkit.ValueCallback;
import com.p125uc.webview.export.WebResourceResponse;
import com.p125uc.webview.export.WebView;
import com.p125uc.webview.export.annotations.Api;
import com.p125uc.webview.export.annotations.Interface;
import com.p125uc.webview.export.cyclone.Log;
import com.p125uc.webview.export.cyclone.UCCyclone;
import com.p125uc.webview.export.cyclone.UCKnownException;
import com.p125uc.webview.export.internal.SDKFactory;
import com.p125uc.webview.export.internal.interfaces.INetLogger;
import com.p125uc.webview.export.internal.interfaces.INetwork;
import com.p125uc.webview.export.internal.interfaces.INetworkDecider;
import com.p125uc.webview.export.internal.interfaces.INetworkDelegate;
import com.p125uc.webview.export.internal.interfaces.InvokeObject;
import com.p125uc.webview.export.internal.interfaces.UCMobileWebKit;
import com.p125uc.webview.export.internal.p126cd.C13141a;
import com.p125uc.webview.export.internal.p127uc.C13229a;
import com.p125uc.webview.export.internal.p127uc.startup.C13233b;
import com.p125uc.webview.export.internal.setup.C13153af;
import com.p125uc.webview.export.internal.setup.C13160am;
import com.p125uc.webview.export.internal.setup.C13216o;
import com.p125uc.webview.export.internal.setup.UCSetupException;
import com.p125uc.webview.export.internal.update.C13241b;
import com.p125uc.webview.export.internal.utility.C13257i;
import com.p125uc.webview.export.internal.utility.C13264p;
import com.p125uc.webview.export.internal.utility.ReflectionUtil;
import com.p125uc.webview.export.media.MediaPlayerFactory;
import com.p125uc.webview.export.utility.SetupTask;
import java.io.File;
import java.io.FilenameFilter;
import java.util.Map;

@Api
/* loaded from: classes5.dex */
public class UCCore {
    public static final int AC_FLAG_DEFAULT = -1;
    public static final int AC_FLAG_HAC = 1;
    public static final int AC_FLAG_SWAC = 0;
    public static final String ADAPTER_BUILD_TIMING = "adapter_build_timing";
    public static final String ADAPTER_BUILD_VERSOPM = "adapter_build_version";
    public static final String BUSINESS_INIT_BY_NEW_CORE_DEX_DIR = "bit_by_new_dex_dir";
    public static final String BUSINESS_INIT_BY_NEW_CORE_ZIP_FILE = "bit_by_new_zip_file";
    public static final String BUSINESS_INIT_BY_OLD_CORE_DEX_DIR = "bit_by_old_dex_dir";
    public static final String CD_DISABLE_UCDNS = "disable_ucdns";
    public static final String CD_ENABLE_NET_THREAD_REDUCE = "dec_thread";
    public static final String CD_ENABLE_TRAFFIC_STAT = "traffic_stat";
    public static final int COMPATIBLE_POLICY_ALL = 7;
    public static final int COMPATIBLE_POLICY_ARMV5 = 1;
    public static final int COMPATIBLE_POLICY_ARMV7 = 2;
    public static final int COMPATIBLE_POLICY_X86 = 4;
    public static final int CORE_EVENT_CLEAR_DNS_CACHE = 0;
    public static final int CORE_EVENT_CLEAR_HTTP_CACHE = 3;
    public static final int CORE_EVENT_CONSOLE_CALLBACK = 6;
    public static final int CORE_EVENT_DELETE_SERVICEWORKER_CACHE = 4;
    public static final int CORE_EVENT_DELETE_SERVICEWORKER_CACHE_SYNC = 9;
    public static final int CORE_EVENT_DISPATCH_WEBGL_EVENT = 18;
    public static final int CORE_EVENT_GET_HTTP_CACHE_SIZE = 1;
    public static final int CORE_EVENT_GET_U4_MEMORY_INFO = 19;
    public static final int CORE_EVENT_HTTP2_HOST_LIST = 8;
    public static final int CORE_EVENT_INIT_WPK = 13;
    public static final int CORE_EVENT_MAX_REQUEST_LIMITATION = 7;
    public static final int CORE_EVENT_ON_ACTIVITY_RECREATE = 11;
    public static final int CORE_EVENT_PUSH_DNS_RESULT = 5;
    public static final int CORE_EVENT_SERVICEWORKER_PUSHMESSAGE = 2;
    public static final int CORE_EVENT_SET_MAX_CACHESIZE = 10;
    public static final int CORE_EVENT_SET_WPK_CALLBACK = 14;
    public static final int CORE_EVENT_SET_WPK_COMMON_CUSTOM_FILELDS = 15;
    public static final int CORE_EVENT_SET_WPK_CONFIGS = 16;
    public static final int CORE_EVENT_THIRDPARTY_NETWORK_REQUEST_RETRY = 20;
    public static final int DELETE_CORE_POLICY_ALL = 63;
    public static final int DELETE_CORE_POLICY_FILE_VERIFY_FAILED = 16;
    public static final int DELETE_CORE_POLICY_LOAD_SO_ERROR = 2;
    public static final int DELETE_CORE_POLICY_MULTI_CRASH = 4;
    public static final int DELETE_CORE_POLICY_NONE = 0;
    public static final int DELETE_CORE_POLICY_OTHER = 32;
    public static final int DELETE_CORE_POLICY_SO_HASH_MISMATCH = 8;
    public static final int DELETE_CORE_POLICY_SO_SIZE_MISMATCH = 1;
    public static final int DEX2OAT_POLICY_DEFAULT = 0;
    public static final int DEX2OAT_POLICY_DELAY = 1;
    public static final String ENABLE_WEBVIEW_LISTENER_STANDARDIZATION_OPTION = "enable_webview_listener_standardization";
    public static final String EVENT_COST = "cost";
    public static final String EVENT_DELAY_SEARCH_CORE_FILE = "e_delay_search_core_file";
    public static final String EVENT_DELETE_FILE_FINISH = "be_del_fi";
    public static final String EVENT_DIE = "die";
    public static final String EVENT_DOWNLOAD_EXCEPTION = "downloadException";
    public static final String EVENT_DOWNLOAD_FILE_DELETE = "downloadFileDelete";
    public static final String EVENT_EXCEPTION = "exception";
    public static final String EVENT_GONE = "gone";
    public static final String EVENT_INIT_CORE_EXCEPTON = "be_init_exception";
    public static final String EVENT_INIT_CORE_SUCCESS = "be_init_success";
    public static final String EVENT_ODEX_DONE = "e_odex_done";
    public static final String EVENT_PAUSE = "pause";
    public static final String EVENT_PROGRESS = "progress";
    public static final String EVENT_REPAIR = "repair";
    public static final String EVENT_RESUME = "resume";
    public static final String EVENT_START = "start";
    public static final String EVENT_STAT = "stat";
    public static final String EVENT_STOP = "stop";
    public static final String EVENT_SUCCESS = "success";
    public static final String EVENT_UPDATE_PROGRESS = "updateProgress";
    public static final String EVENT_UPDATE_SHARE_CORE = "shareCoreEvt";
    public static final String GLOBAL_OPTION_IS_BROWSER_RUNTIME = "go_is_bw_rt";
    public static final int GPU_PROCESS_FULL = 2;
    public static final int GPU_PROCESS_IN_PROCESS = 1;
    public static final int GPU_PROCESS_NONE = 0;
    public static final int INIT_FAILED_LOG_POLICY_DEFAULT = 3;
    public static final int INIT_FAILED_LOG_POLICY_NONE = 0;
    public static final int INIT_FAILED_LOG_POLICY_SDK_FAILED = 1;
    public static final int INIT_FAILED_LOG_POLICY_WEBVIEW_FAILED = 2;
    public static final String LEGACY_EVENT_INIT = "init";
    public static final String LEGACY_EVENT_LOAD = "load";
    public static final String LEGACY_EVENT_SETUP = "setup";
    public static final String LEGACY_EVENT_SWITCH = "switch";
    public static final String LOAD_POLICY_SPECIFIED_ONLY = "SPECIFIED_ONLY";
    public static final String LOAD_POLICY_SPECIFIED_OR_UCMOBILE = "SPECIFIED_OR_UCMOBILE";
    public static final String LOAD_POLICY_UCMOBILE_ONLY = "UCMOBILE_ONLY";
    public static final String LOAD_POLICY_UCMOBILE_OR_SPECIFIED = "UCMOBILE_OR_SPECIFIED";
    public static final String OPTION_ALONE_LAUNCHER_THREAD = "AloneLauncherThread";
    public static final String OPTION_APP_STARTUP_OPPORTUNITY = "app_st_o";
    public static final String OPTION_APP_STARTUP_TIME = "app_st_t";
    public static final String OPTION_BUSINESS_DECOMPRESS_ROOT_PATH = "bo_dec_r_p";
    public static final String OPTION_BUSINESS_INIT_TYPE = "bo_init_type";
    public static final String OPTION_CHECK_DECOMPRESS_FINISH = "chkDecFinish";
    public static final String OPTION_CHECK_MULTI_CORE = "chkMultiCore";
    public static final String OPTION_COMPATIBLE_POLICY = "COMPATIBLE_POLICY";
    public static final String OPTION_CONNECTION_CONNECT_TIMEOUT = "conn_to";
    public static final String OPTION_CONNECTION_READ_TIMEOUT = "read_to";
    public static final String OPTION_CONTEXT = "CONTEXT";
    public static final String OPTION_CONTINUE_ODEX_ON_DECOMPRESSED = "bo_continue_odex";
    public static final String OPTION_CORE_VERSION_EXCLUDE = "core_ver_excludes";
    public static final String OPTION_CURRENT_IS_UC_CORE = "o_st_cisuc";
    public static final String OPTION_DECOMPRESS_AND_ODEX_CALLBACK = "bo_dec_odex_cb";
    public static final String OPTION_DECOMPRESS_AND_ODEX_TASK_WAIT_MILIS = "bo_dec_odex_wm";
    public static final String OPTION_DECOMPRESS_CALLBACK = "bo_dec_cl";
    public static final String OPTION_DECOMPRESS_ROOT_DIR = "bo_dec_root_dir";
    public static final String OPTION_DEC_FILE = "o_dec_file";
    public static final String OPTION_DELETE_AFTER_EXTRACT = "bo_del_aft_extract";
    public static final String OPTION_DELETE_CORE_POLICY = "delete_core";
    public static final String OPTION_DELETE_OLD_DEX_DIR = "bo_dex_old_dex_dir";
    public static final String OPTION_DEX2OAT_POLICY = "DEX2OAT_POLICY";
    public static final String OPTION_DEX_FILE_PATH = "dexFilePath";
    public static final String OPTION_DISABLE_CRITICAL_MEMORY_PRESSURE = "ucm_disable_critical_memory_pressure";
    public static final String OPTION_DISTINGUISH_JS_ERROR = "distinguish_js_error";
    public static final String OPTION_DOWNLOAD_CHECKER = "dlChecker";
    public static final String OPTION_DWN_RETRY_MAX_WAIT_MILIS = "dwnRetryMaxWait";
    public static final String OPTION_DWN_RETRY_WAIT_MILIS = "dwnRetryWait";
    public static final String OPTION_ENABLE_LOAD_CLASS = "bo_enable_load_class";
    public static final String OPTION_EXACT_LAST_MODIFIED_CHECK = "exact_mod";

    @Deprecated
    public static final String OPTION_EXACT_OLD_KERNEL_CHECK = "exact_old";
    public static final String OPTION_FIRST_USE_SYSTEM_WEBVIEW = "first_use_sw";
    public static final String OPTION_FORBID_GEN_REPAIR_DIR = "forbid_repair";
    public static final String OPTION_FORCE_USE_BUSINESS_DECOMPRESS_ROOT_PATH = "bo_f_u_dec_r_p";
    public static final String OPTION_GPU_INFO_CACHE = "GPUInfoCache";
    public static final String OPTION_GPU_PROCESS_MODE = "gpu_process_mode";
    public static final String OPTION_GPU_PROC_INIT_TIMEOUT = "ucm_gpu_proc_init_timeout";
    public static final String OPTION_GPU_WARM_UP_TIME = "ucm_gpu_warm_up_time";
    public static final String OPTION_GRANT_ALL_BUILDS = "grant_all_builds";
    public static final String OPTION_HARDWARE_ACCELERATED = "AC";
    public static final String OPTION_HAS_UPDATE_SOURCE = "o_st_hupds";
    public static final String OPTION_INIT_FAILED_LOG_POLICY = "ucbsinit_log_policy";

    @Deprecated
    public static final String OPTION_INIT_IN_SETUP_THREAD = "init_setup_thread";
    public static final String OPTION_INJECT_LIBRARY_PATH_CALLBACK = "e_in_lp_cb";
    public static final String OPTION_LOAD_KERNEL_TYPE = "load";
    public static final String OPTION_LOAD_POLICY = "loadPolicy";
    public static final String OPTION_LOAD_SHARE_CORE_HOST = "load_share_core_host";
    public static final String OPTION_LOCAL_DIR = "o_local_dir";
    public static final String OPTION_LOG_CONFIG = "log_conf";
    public static final String OPTION_MULTI_CORE_TYPE = "MULTI_CORE_TYPE";
    public static final String OPTION_MULTI_PROCESS_DISABLE_FALLBACK_TO_SINGLE_PROCESS = "ucm_multi_process_disable_fallback_to_single_process";
    public static final String OPTION_MULTI_PROCESS_STARTUP_TIMEOUT = "ucm_multi_process_startup_timeout";
    public static final String OPTION_MULTI_UNKNOWN_CRASH_DISABLE = "disable_multi_unknown_crash";
    public static final String OPTION_NEW_UCM_ZIP_FILE = "bo_new_ucm_zf";
    public static final String OPTION_NEW_UCM_ZIP_TYPE = "bo_new_ucm_z_type";
    public static final String OPTION_NOT_SWITCH_UCCORE = "oNotSwUCCore";
    public static final String OPTION_NOT_USE_7Z_CORE = "not_use_7z_core";
    public static final String OPTION_OLD_DEX_DIR_PATH = "bo_old_dex_dp";
    public static final String OPTION_ONLY_STAT_DEVICES_HAS_CORE_SHARE = "o_st_dhcs";
    public static final String OPTION_PRECREATE_WEBVIEW = "precreate_webview";
    public static final String OPTION_PRECREATE_WEBVIEW_URL = "precreate_webview_url";
    public static final String OPTION_PRIVATE_DATA_DIRECTORY_SUFFIX = "PRIVATE_DATA_DIRECTORY_SUFFIX";
    public static final String OPTION_PROMISE_SPECIAL_VERSION_CORE_INIT = "bo_prom_sp_v_c_i";
    public static final String OPTION_PROVIDED_KEYS = "provided_keys";
    public static final String OPTION_RES_FILE_PATH = "resFilePath";
    public static final String OPTION_ROOT_TASK_KEY = "root_task_key";
    public static final String OPTION_SDK_INTERNATIONAL_ENV = "sdk_international_env";
    public static final String OPTION_SDK_VERSION_EXCLUDE = "sdk_ver_excludes";
    public static final String OPTION_SETUP_CREATE_THREAD = "setup_create_thread";
    public static final String OPTION_SETUP_THREAD_PRIORITY = "setup_priority";
    public static final String OPTION_SET_ODEX_ROOT_PATH = "set_odex_path";
    public static final String OPTION_SHARE_CORE_SETUP_TASK_FLAG = "scst_flag";
    public static final String OPTION_SKIP_OLD_KERNEL = "skip_old_extra_kernel";
    public static final String OPTION_SKIP_PRECONDITIONS_IO_CHECK = "bo_skip_io_dc";
    public static final String OPTION_SO_FILE_PATH = "soFilePath";
    public static final String OPTION_SPEEDUP_DEXOPT_POLICY = "speedup_dexopt";
    public static final String OPTION_STARTUP_POLICY = "startup_policy";
    public static final String OPTION_START_INIT_UC_CORE = "bo_s_i_uc_core";
    public static final String OPTION_THICK_INTEGRATION = "THICK_INTEGRATION";
    public static final String OPTION_THREAD_WATCHDOG_WATCH_LIST = "twd_watch_list";
    public static final String OPTION_TRHEAD_WATCHDOG_ALARM_DURATION = "twd_alarm_duration";
    public static final String OPTION_TRHEAD_WATCHDOG_DUMP_RATE = "twd_dump_rate";
    public static final String OPTION_UCMOBILE_INIT = "bo_ucm_init";
    public static final String OPTION_UCM_CFG_FILE = "ucmCfgFile";
    public static final String OPTION_UCM_KRL_DIR = "ucmKrlDir";
    public static final String OPTION_UCM_LIB_DIR = "ucmLibDir";
    public static final String OPTION_UCM_PATCH_DIR = "ucmPatDir";
    public static final String OPTION_UCM_UPD_URL = "ucmUpdUrl";
    public static final String OPTION_UCM_ZIP_DIR = "ucmZipDir";
    public static final String OPTION_UCM_ZIP_FILE = "ucmZipFile";
    public static final String OPTION_UC_PLAYER_ROOT = "ucPlayerRoot";
    public static final String OPTION_UC_PROXY_ADBLOCK = "proxy_adblock";
    public static final String OPTION_UPD_SETUP_TASK_WAIT_MILIS = "updWait";
    public static final String OPTION_USE_SDK_SETUP = "sdk_setup";
    public static final String OPTION_USE_SYSTEM_WEBVIEW = "SYSTEM_WEBVIEW";
    public static final String OPTION_USE_UC_PLAYER = "ucPlayer";
    public static final String OPTION_VERIFY_POLICY = "VERIFY_POLICY";
    public static final String OPTION_VIDEO_HARDWARE_ACCELERATED = "VIDEO_AC";
    public static final String OPTION_VMSIZE_SAVING = "vmsize_saving";
    public static final String OPTION_WAP_DENY = "wap_deny";
    public static final String OPTION_WEBVIEW_MULTI_PROCESS = "webview_multi_process";
    public static final String OPTION_WEBVIEW_MULTI_PROCESS_ENABLE_SECCOMP = "ucm_multi_process_enable_seccomp";
    public static final String OPTION_WEBVIEW_MULTI_PROCESS_ENABLE_SERVICE_SPEEDUP = "webview_multi_process_enable_service_speedup";
    public static final String OPTION_WEBVIEW_MULTI_PROCESS_FALLBACK_TIMEOUT = "webview_multi_process_fallback_timeout";
    public static final String OPTION_WEBVIEW_POLICY = "WEBVIEW_POLICY";
    public static final String OPTION_WEBVIEW_POLICY_WAIT_MILLIS = "wait_fallback_sys";
    public static final String OPTION_ZIP_FILE_TYPE = "o_zio_file_type";
    public static final int PRE_INIT_EVENT_DECOMPRESS = 0;
    public static final int PRE_INIT_EVENT_ICU = 9;
    public static final int PRE_INIT_EVENT_INIT_WEBVIEW_PROVIDER = 6;
    public static final int PRE_INIT_EVENT_LOAD_CORE_CLASS = 3;
    public static final int PRE_INIT_EVENT_LOAD_IO = 1;
    public static final int PRE_INIT_EVENT_LOAD_JAR = 4;
    public static final int PRE_INIT_EVENT_LOAD_SDK_CLASS = 2;
    public static final int PRE_INIT_EVENT_LOAD_SO = 5;
    public static final int PRE_INIT_EVENT_PAK = 8;
    public static final int PRE_INIT_EVENT_PRE_PROCESS = 10;
    public static final int PRE_INIT_EVENT_START_CORE_ENGINE = 7;
    public static final String PROCESS_PRIVATE_DATA_DIR_SUFFIX_OPTION = "process_private_data_dir_suffix";
    public static final int QUICK_VERIFIED_RESULT_FAILED = 2;
    public static final int QUICK_VERIFIED_RESULT_NOFLAG = 0;
    public static final int QUICK_VERIFIED_RESULT_SUCCESS = 1;
    public static final int SPEEDUP_DEXOPT_POLICY_ALL = 2047;
    public static final int SPEEDUP_DEXOPT_POLICY_ART = 1920;
    public static final int SPEEDUP_DEXOPT_POLICY_DAVIK = 127;
    public static final int SPEEDUP_DEXOPT_POLICY_NONE = 0;
    public static final String STARTUP_ELAPSE_BEETWEEN_UC_INIT_AND_APP = "st_el_b_uc_and_app";
    public static final int STARTUP_POLICY_DEFAULT = 16;
    public static final int STARTUP_POLICY_DISABLE_PRE_START_CORE_ENGINE = 256;
    public static final int STARTUP_POLICY_ENABLE_ALL_STARTUP_OPT = 16;
    public static final int STARTUP_POLICY_NONE = 0;
    public static final int VERIFY_POLICY_ALL = 1073741871;
    public static final int VERIFY_POLICY_ALL_FULL_HASH = -1073741697;
    public static final int VERIFY_POLICY_ASYNC = Integer.MIN_VALUE;
    public static final int VERIFY_POLICY_BROWSER_IF = 2;
    public static final int VERIFY_POLICY_CORE_IMPL = 4;
    public static final int VERIFY_POLICY_NONE = 0;
    public static final int VERIFY_POLICY_PAK = 32;
    public static final int VERIFY_POLICY_PAK_FULL_HASH = 64;
    public static final int VERIFY_POLICY_PAK_QUICK = 536870912;
    public static final int VERIFY_POLICY_QUICK = 1073741824;
    public static final int VERIFY_POLICY_SDK_SHELL = 1;
    public static final int VERIFY_POLICY_SO = 8;
    public static final int VERIFY_POLICY_SO_FULL_HASH = 16;
    public static final int VERIFY_POLICY_SO_QUICK = 268435456;
    public static final int VERIFY_POLICY_WITH_MD5 = 1048576;
    public static final int VERIFY_POLICY_WITH_SHA1 = 2097152;
    public static final int VERIFY_POLICY_WITH_SHA256 = 4194304;
    public static final int VIDEO_AC_FLAG_DEFAULT = -1;
    public static final int VIDEO_AC_FLAG_HAC = 1;
    public static final int VIDEO_AC_FLAG_SWAC = 0;
    public static final int WEBVIEW_MULTI_PROCESS_ISOLATE = 2;
    public static final int WEBVIEW_MULTI_PROCESS_NONE = 0;
    public static final int WEBVIEW_MULTI_PROCESS_NORMAL = 1;
    public static final int WEBVIEW_POLICY_WAIT_UNTIL_EXCEPTION = 3;
    public static final int WEBVIEW_POLICY_WAIT_UNTIL_FALLBACK_SYSTEM = 2;
    public static final int WEBVIEW_POLICY_WAIT_UNTIL_LOADED = 1;

    @Interface
    public interface Callable<V, T> {
        V call(T t11) throws Exception;
    }

    static {
        Log.enabled();
    }

    public static int checkQuickVerifiedResult(Context context, String str) {
        return C13264p.m47409c(context, str);
    }

    public static void clearPrecacheResources(String[] strArr) {
        UCMobileWebKit uCMobileWebKit;
        if (WebView.getCoreType() != 3 || (uCMobileWebKit = SDKFactory.f38980d) == null) {
            return;
        }
        try {
            uCMobileWebKit.invoke(104, new Object[]{strArr});
        } catch (AbstractMethodError unused) {
        }
    }

    public static boolean extractWebCoreLibraryIfNeeded(Context context, String str, String str2, boolean z11) throws UCKnownException {
        C13233b.m47169a(20);
        File file = new File(str);
        File file2 = new File(str2);
        C13153af.m47019a(file, file2);
        boolean zDecompressIfNeeded = UCCyclone.decompressIfNeeded(context, true, file, file2, (FilenameFilter) null, z11);
        C13233b.m47169a(21);
        C13233b.m47171a(19, zDecompressIfNeeded ? "1" : "0");
        return zDecompressIfNeeded;
    }

    public static String getCoreInfo() throws RuntimeException {
        return SDKFactory.m46934c();
    }

    public static String getExtractDirPath(String str, String str2) {
        File file = new File(str2);
        return new File(str, UCCyclone.getSourceHash(file.getAbsolutePath()) + "/" + UCCyclone.getSourceHash(file.length(), file.lastModified())).getAbsolutePath();
    }

    public static String getExtractDirPathByUrl(Context context, String str) {
        return new File(C13264p.m47376a(context, "updates"), UCCyclone.getSourceHash(str)).getAbsolutePath();
    }

    public static String getExtractRootDirPath(Context context) {
        return C13264p.m47376a(context, "decompresses2").getAbsolutePath();
    }

    public static Object getGlobalOption(String str) {
        return C13257i.m47307a().m47308a(str);
    }

    public static String getODexDirPath(Context context, String str) {
        return C13264p.m47397b(C13264p.m47376a(context, "odexs"), C13264p.m47418e(C13264p.m47399b(context, str))).getAbsolutePath();
    }

    public static String getParam(String str) {
        return C13141a.m46971b(str);
    }

    public static WebResourceResponse getResponseByUrl(String str) {
        return SDKFactory.m46927b(str);
    }

    public static Pair<Long, Long> getTraffic() {
        return SDKFactory.m46949i();
    }

    public static void getUsingSoDirPath(ValueCallback<String> valueCallback) {
        C13153af.m47016a(valueCallback);
    }

    public static Object notifyCoreEvent(int i11, Object obj) {
        UCMobileWebKit uCMobileWebKit;
        if (WebView.getCoreType() == 1 && SDKFactory.f38980d != null) {
            Log.m46909d("notifyCoreEvent", "notifyCoreEvent");
            try {
                return ReflectionUtil.invoke(SDKFactory.f38980d, "notifyCoreEvent", new Class[]{InvokeObject.class}, new Object[]{new C13229a(i11, obj)});
            } catch (Throwable th2) {
                Log.m46912e("notifyCoreEvent", "notifyCoreEvent", th2);
                return null;
            }
        }
        if (WebView.getCoreType() != 3 || (uCMobileWebKit = SDKFactory.f38980d) == null) {
            return null;
        }
        try {
            return uCMobileWebKit.notifyCoreEvent(i11, obj);
        } catch (Exception e11) {
            Log.m46912e("notifyCoreEvent", "notifyCoreEvent error=", e11);
            return null;
        }
    }

    public static void onLowMemory() {
        UCMobileWebKit uCMobileWebKit = SDKFactory.f38980d;
        if (uCMobileWebKit != null) {
            try {
                uCMobileWebKit.onLowMemory();
            } catch (Throwable unused) {
            }
        }
    }

    public static void onTrimMemory(int i11) {
        UCMobileWebKit uCMobileWebKit = SDKFactory.f38980d;
        if (uCMobileWebKit != null) {
            try {
                uCMobileWebKit.onTrimMemory(i11);
            } catch (Throwable unused) {
            }
        }
    }

    public static Object preInitCore(int i11, Context context, Object[] objArr) {
        return C13160am.m47044a(i11, context, objArr);
    }

    public static void precacheResources(Map<String, WebResourceResponse> map, Map<String, String> map2) {
        UCMobileWebKit uCMobileWebKit;
        if (WebView.getCoreType() != 3 || (uCMobileWebKit = SDKFactory.f38980d) == null) {
            return;
        }
        try {
            uCMobileWebKit.invoke(103, new Object[]{map, map2});
        } catch (AbstractMethodError unused) {
        }
    }

    public static void setDrawableResource(String str, Drawable drawable) {
        UCMobileWebKit uCMobileWebKit = SDKFactory.f38980d;
        if (uCMobileWebKit != null) {
            uCMobileWebKit.getWebResources().setDrawable(str, drawable);
        }
    }

    public static boolean setForbidHomoDisabler(Context context, boolean z11) {
        File file;
        try {
            file = new File(new File(context.getApplicationInfo().dataDir), "forbid_homodisabler");
        } catch (Throwable unused) {
        }
        if (z11) {
            if (!file.exists()) {
                file.createNewFile();
            }
            return file.exists();
        }
        if (file.exists()) {
            file.delete();
        }
        return !file.exists();
    }

    public static boolean setGlobalOption(String str, Object obj) {
        return C13257i.m47307a().m47309a(str, obj);
    }

    public static void setInitCallback(InitCallback initCallback) {
        SDKFactory.f38985i = initCallback;
    }

    public static void setLocationManager(ILocationManager iLocationManager) {
        UCMobileWebKit uCMobileWebKit = SDKFactory.f38980d;
        if (uCMobileWebKit != null) {
            uCMobileWebKit.setLocationManagerUC(iLocationManager);
        }
    }

    public static void setMediaPlayerFactory(MediaPlayerFactory mediaPlayerFactory) {
        UCMobileWebKit uCMobileWebKit;
        if (WebView.getCoreType() != 3 || (uCMobileWebKit = SDKFactory.f38980d) == null) {
            Log.m46911e("UCCore.ucmedia", "setMediaPlayerFactory failed - env invalid");
        } else {
            uCMobileWebKit.setMediaPlayerFactory(mediaPlayerFactory);
        }
    }

    public static void setNetLogger(INetLogger iNetLogger) {
        SDKFactory.f38980d.setNetLogger(iNetLogger);
    }

    public static void setNetworkDelegate(INetworkDelegate iNetworkDelegate) {
        if (SDKFactory.f38980d != null) {
            Log.m46911e("network delegate", "UCCore U4 setNetworkDelegate");
            try {
                SDKFactory.f38980d.setNetworkDelegate(iNetworkDelegate);
            } catch (Exception e11) {
                Log.m46912e("network delegate", "setNetworkDelegate", e11);
            }
        }
    }

    public static void setNotAvailableUCListener(NotAvailableUCListener notAvailableUCListener) {
        SDKFactory.f38977a = notAvailableUCListener;
    }

    public static void setParam(String str) {
        C13141a.m46970a(str);
    }

    public static void setPrintLog(boolean z11) {
        Log.setup(z11, z11, null);
    }

    public static void setSetupExceptionListener(ValueCallback<UCSetupException> valueCallback) {
        SDKFactory.f38990n = valueCallback;
    }

    public static void setStatDataCallback(ValueCallback<String> valueCallback) {
        SDKFactory.f38988l = valueCallback;
    }

    public static void setStatDataCheckCallback(ValueCallback<String> valueCallback) {
        SDKFactory.f38989m = valueCallback;
    }

    public static void setThirdNetwork(INetwork iNetwork, INetworkDecider iNetworkDecider) {
        UCMobileWebKit uCMobileWebKit;
        if (WebView.getCoreType() == 2 || (uCMobileWebKit = SDKFactory.f38980d) == null) {
            return;
        }
        uCMobileWebKit.setThirdNetwork(iNetwork, iNetworkDecider);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static SetupTask setup(String str, Object obj) {
        C13153af.m47017a(C13153af.a.INIT_START, obj instanceof Context ? obj : null);
        return (SetupTask) C13216o.m47120a().setup(str, obj);
    }

    @Deprecated
    public static void startDownload() {
    }

    public static void startTCPDevtools(String str, int i11) {
        notifyCoreEvent(101, new Object[]{str, Integer.valueOf(i11)});
    }

    public static void update(Context context, String str, java.util.concurrent.Callable<Boolean> callable) throws UCSetupException {
        C13216o.m47120a().m47140a(str, callable);
    }

    public static void updateUCCore(Context context, String str, java.util.concurrent.Callable<Boolean> callable, Map<String, ValueCallback> map, Map<String, Object> map2) throws UCSetupException {
        C13241b.m47226a(context, str, callable, map, map2);
    }

    public static void updateUCPlayer(Context context, String str, java.util.concurrent.Callable<Boolean> callable) throws UCSetupException {
        updateUCPlayer(context, str, callable, null);
    }

    @Deprecated
    public static void uploadCrashLogs() {
    }

    public static void warmUpGpuProcess() {
        C13153af.m47027f();
    }

    public static void updateUCPlayer(Context context, String str, java.util.concurrent.Callable<Boolean> callable, Map<String, ValueCallback> map) throws UCSetupException {
        C13241b.m47225a(context, str, callable, map);
    }

    public static String getExtractDirPath(Context context, String str) {
        return getExtractDirPath(C13264p.m47376a(context, "decompresses2").getAbsolutePath(), str);
    }

    public static boolean extractWebCoreLibraryIfNeeded(Context context, String str, String str2, String str3, boolean z11) throws UCKnownException {
        C13233b.m47169a(20);
        File file = new File(str);
        File file2 = new File(str3);
        C13153af.m47019a(file, file2);
        boolean zDecompressIfNeeded = UCCyclone.decompressIfNeeded(context, str2, file, file2, (FilenameFilter) null, z11);
        C13233b.m47169a(21);
        C13233b.m47171a(19, zDecompressIfNeeded ? "1" : "0");
        return zDecompressIfNeeded;
    }

    public static Object notifyCoreEvent(int i11, Object obj, ValueCallback<Object> valueCallback) {
        UCMobileWebKit uCMobileWebKit;
        if (WebView.getCoreType() != 3 || (uCMobileWebKit = SDKFactory.f38980d) == null) {
            return null;
        }
        try {
            return uCMobileWebKit.notifyCoreEvent(i11, obj, valueCallback);
        } catch (Exception e11) {
            Log.m46912e("notifyCoreEvent", "notifyCoreEvent error=", e11);
            return null;
        }
    }
}
