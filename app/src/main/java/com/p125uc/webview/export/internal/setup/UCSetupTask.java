package com.p125uc.webview.export.internal.setup;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import com.p125uc.webview.export.Build;
import com.p125uc.webview.export.annotations.Reflection;
import com.p125uc.webview.export.cyclone.Log;
import com.p125uc.webview.export.cyclone.UCCyclone;
import com.p125uc.webview.export.cyclone.UCElapseTime;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.internal.SDKFactory;
import com.p125uc.webview.export.internal.p127uc.startup.C13233b;
import com.p125uc.webview.export.internal.setup.C13157aj;
import com.p125uc.webview.export.internal.setup.UCSetupTask;
import com.p125uc.webview.export.internal.utility.C13253e;
import com.p125uc.webview.export.internal.utility.C13257i;
import com.p125uc.webview.export.internal.utility.C13264p;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes5.dex */
public abstract class UCSetupTask<RETURN_TYPE extends UCSetupTask<RETURN_TYPE, CALLBACK_TYPE>, CALLBACK_TYPE extends UCSetupTask<RETURN_TYPE, CALLBACK_TYPE>> extends BaseSetupTask<RETURN_TYPE, CALLBACK_TYPE> {

    /* renamed from: b */
    private static UCMRunningInfo f39083b;

    /* renamed from: d */
    private static UCSetupTask f39084d;

    /* renamed from: e */
    private static UCAsyncTask f39085e;

    /* renamed from: f */
    private static int f39086f;

    /* renamed from: a */
    private UCMRunningInfo f39089a;

    /* renamed from: c */
    private UCMRepairInfo f39090c;

    /* renamed from: i */
    private String f39091i;
    protected static final List<UCSetupTask> sTotalSetupTasks = new ArrayList(2);

    /* renamed from: g */
    private static boolean f39087g = true;

    /* renamed from: h */
    private static final AtomicBoolean f39088h = new AtomicBoolean(false);

    public UCSetupTask() {
        List<UCSetupTask> list = sTotalSetupTasks;
        synchronized (list) {
            list.add(this);
        }
    }

    /* renamed from: a */
    private void m46999a(String str, Object obj) {
        Object option;
        boolean z11;
        boolean z12;
        boolean z13;
        Object obj2;
        option = getOption(str);
        str.getClass();
        boolean z14 = true;
        z11 = false;
        switch (str) {
            case "PRIVATE_DATA_DIRECTORY_SUFFIX":
                if (C13264p.m47395a((String) option) && obj != null) {
                    option = obj;
                    str = UCCore.PROCESS_PRIVATE_DATA_DIR_SUFFIX_OPTION;
                    z12 = false;
                    z13 = true;
                    break;
                } else {
                    str = UCCore.PROCESS_PRIVATE_DATA_DIR_SUFFIX_OPTION;
                    z12 = false;
                    z13 = false;
                    break;
                }
            case "AC":
                Boolean bool = (Boolean) option;
                option = Integer.valueOf((bool == null || !bool.booleanValue()) ? 0 : 1);
                z12 = false;
                z13 = false;
                break;
            case "twd_alarm_duration":
            case "twd_dump_rate":
            case "twd_watch_list":
                String strM47288b = C13253e.m47288b(str);
                if (!TextUtils.isEmpty(strM47288b)) {
                    Log.m46909d("UCSetupTask", "use DynamicSetting " + str + "=" + strM47288b + ", preValue:" + option);
                    option = strM47288b;
                }
                z12 = false;
                z13 = false;
                break;
            case "startup_policy":
                Integer numM47283a = C13253e.m47283a(str);
                if (numM47283a != null) {
                    Log.m46909d("UCSetupTask", "use DynamicSetting " + str + "=" + numM47283a + ", preValue:" + option);
                    option = numM47283a;
                }
            case "ucbsinit_log_policy":
            case "VERIFY_POLICY":
                z12 = true;
                z11 = true;
                z13 = false;
                break;
            case "app_st_t":
                Long l11 = (Long) option;
                if (option != null) {
                    option = Long.valueOf(SystemClock.elapsedRealtime() - l11.longValue());
                    str = UCCore.STARTUP_ELAPSE_BEETWEEN_UC_INIT_AND_APP;
                }
                z12 = false;
                z13 = false;
                break;
            case "VIDEO_AC":
                Boolean bool2 = (Boolean) option;
                option = Integer.valueOf((bool2 == null || !bool2.booleanValue()) ? 0 : 1);
                z12 = false;
                z13 = false;
                break;
            default:
                z12 = false;
                z11 = true;
                z13 = false;
                break;
        }
        if (!z11 || obj == null || option != null) {
            obj = option;
            z14 = z13;
        }
        if (obj == null) {
            Log.m46909d("UCSetupTask", "setupGlobalOption: " + str + "= [NoConfig]");
            return;
        }
        if (z12 && (obj instanceof Integer)) {
            obj2 = "0b" + Integer.toBinaryString(((Integer) obj).intValue());
        } else {
            obj2 = null;
        }
        StringBuilder sb2 = new StringBuilder("setupGlobalOption: ");
        sb2.append(str);
        sb2.append("=");
        if (obj2 == null) {
            obj2 = obj;
        }
        sb2.append(obj2);
        sb2.append(z14 ? " [UseDefault]" : "");
        Log.m46909d("UCSetupTask", sb2.toString());
        C13257i.m47307a().m47309a(str, obj);
    }

    @Reflection
    public static Class<?> classForName(String str) throws ClassNotFoundException {
        UCMRunningInfo totalLoadedUCM = getTotalLoadedUCM();
        ClassLoader classLoader = totalLoadedUCM == null ? null : totalLoadedUCM.classLoader;
        return classLoader == null ? Class.forName(str) : Class.forName(str, true, classLoader);
    }

    public static UCSetupTask getDefault() {
        return f39084d;
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (wrap:java.lang.Class:0x0000: CONST_CLASS  A[WRAPPED] (LINE:1) com.uc.webview.export.internal.setup.UCSetupTask.class) */
    public static synchronized UCAsyncTask getRoot() {
        UCAsyncTask uCAsyncTask;
        synchronized (UCSetupTask.class) {
            try {
                if (f39085e == null) {
                    f39085e = new C13198bx(Integer.valueOf(f39086f), Boolean.valueOf(f39087g)).onEvent("start", new C13197bw()).onEvent(UCCore.EVENT_DIE, new C13196bv());
                }
                uCAsyncTask = f39085e;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return uCAsyncTask;
    }

    public static UCMRunningInfo getTotalLoadedUCM() {
        return f39083b;
    }

    public static boolean isSetupThread() {
        return getRoot().inThread();
    }

    public static void resumeAll() {
        synchronized (sTotalSetupTasks) {
            int i11 = 0;
            while (true) {
                try {
                    List<UCSetupTask> list = sTotalSetupTasks;
                    if (i11 < list.size()) {
                        list.get(i11).resume();
                        i11++;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public static void setEnableRootTaskCreateThread(Boolean bool) {
        f39087g = bool.booleanValue();
    }

    public static void setRootTaskPriority(int i11) {
        f39086f = i11;
    }

    public final String getCrashCode() {
        return this.f39091i != null ? C13157aj.a.m47042a(this, getContext(), this.f39091i).f39171a : "";
    }

    @Reflection
    public final UCMRunningInfo getLoadedUCM() {
        return this.f39089a;
    }

    @Reflection
    public final UCMRepairInfo getRepairInfo() {
        return this.f39090c;
    }

    public C13157aj getSetupCrashImprover(Context context, String str) {
        if (C13264p.m47395a(str)) {
            return null;
        }
        this.f39091i = str;
        return C13157aj.a.m47042a(this, context, str);
    }

    public void resetCrashFlag() {
        if (this.f39091i != null) {
            C13157aj.a.m47042a(this, getContext(), this.f39091i).m47039a();
        }
    }

    public void setDefault(UCSetupTask uCSetupTask) {
        f39084d = uCSetupTask;
    }

    public final void setLoadedUCM(UCMRunningInfo uCMRunningInfo) {
        this.f39089a = uCMRunningInfo;
    }

    public final void setRepairInfo(UCMRepairInfo uCMRepairInfo) {
        this.f39090c = uCMRepairInfo;
    }

    public final void setTotalLoadedUCM(UCMRunningInfo uCMRunningInfo) {
        f39083b = uCMRunningInfo;
    }

    public void setupGlobalOnce() {
        if (f39088h.getAndSet(true)) {
            return;
        }
        Log.m46909d("UCSetupTask", "setupGlobalOnce");
        C13233b.m47169a(292);
        SDKFactory.m46942e(getContext().getApplicationContext());
        UCElapseTime uCElapseTime = new UCElapseTime();
        Object[] objArr = (Object[]) getOption(UCCore.OPTION_LOG_CONFIG);
        if (!Log.enabled() && objArr != null && objArr.length == 5) {
            Boolean bool = (Boolean) objArr[0];
            Boolean bool2 = (Boolean) objArr[1];
            Log.setup(bool != null ? bool.booleanValue() : false, bool2 != null ? bool2.booleanValue() : false, (ValueCallback) objArr[2]);
        }
        UCCyclone.enableDebugLog = Log.enabled();
        C13233b.m47170a(226, uCElapseTime.getMilis());
        Log.rInfo("UCSetupTask", "setupPrintLog log_conf=" + Arrays.toString(objArr) + ", enabled:" + Log.enabled());
        Log.m46909d("UCSetupTask", "setupGlobalOption: ucbs version:" + Build.Version.NAME + "_" + Build.Version.BUILD_SERIAL);
        m46999a(UCCore.OPTION_APP_STARTUP_TIME, (Object) null);
        m46999a(UCCore.OPTION_APP_STARTUP_OPPORTUNITY, (Object) 0);
        m46999a(UCCore.OPTION_PRIVATE_DATA_DIRECTORY_SUFFIX, "0");
        m46999a(UCCore.OPTION_SDK_INTERNATIONAL_ENV, (Object) null);
        m46999a(UCCore.OPTION_WEBVIEW_POLICY, (Object) 1);
        m46999a(UCCore.OPTION_WEBVIEW_POLICY_WAIT_MILLIS, (Object) null);
        m46999a(UCCore.OPTION_USE_SDK_SETUP, (Object) null);
        m46999a(UCCore.OPTION_MULTI_CORE_TYPE, (Object) null);
        m46999a(UCCore.OPTION_HARDWARE_ACCELERATED, (Object) null);
        m46999a(UCCore.OPTION_VIDEO_HARDWARE_ACCELERATED, (Object) null);
        m46999a(UCCore.OPTION_GRANT_ALL_BUILDS, (Object) null);
        m46999a(UCCore.OPTION_CONNECTION_CONNECT_TIMEOUT, (Object) null);
        m46999a(UCCore.OPTION_CONNECTION_READ_TIMEOUT, (Object) null);
        m46999a(UCCore.OPTION_EXACT_OLD_KERNEL_CHECK, (Object) null);
        m46999a(UCCore.OPTION_EXACT_LAST_MODIFIED_CHECK, (Object) null);
        m46999a(UCCore.OPTION_UC_PLAYER_ROOT, (Object) null);
        m46999a(UCCore.OPTION_USE_UC_PLAYER, Boolean.TRUE);
        m46999a(UCCore.OPTION_BUSINESS_INIT_TYPE, (Object) null);
        m46999a(UCCore.OPTION_STARTUP_POLICY, (Object) 16);
        m46999a(UCCore.OPTION_VERIFY_POLICY, (Object) null);
        m46999a(UCCore.OPTION_INIT_FAILED_LOG_POLICY, (Object) 3);
        m46999a(UCCore.OPTION_WEBVIEW_MULTI_PROCESS, (Object) 0);
        m46999a(UCCore.OPTION_WEBVIEW_MULTI_PROCESS_FALLBACK_TIMEOUT, (Object) 0);
        Boolean bool3 = Boolean.FALSE;
        m46999a(UCCore.OPTION_WEBVIEW_MULTI_PROCESS_ENABLE_SERVICE_SPEEDUP, bool3);
        m46999a(UCCore.OPTION_WEBVIEW_MULTI_PROCESS_ENABLE_SECCOMP, bool3);
        m46999a(UCCore.OPTION_GPU_PROCESS_MODE, (Object) 0);
        m46999a(UCCore.OPTION_THREAD_WATCHDOG_WATCH_LIST, (Object) null);
        m46999a(UCCore.OPTION_TRHEAD_WATCHDOG_ALARM_DURATION, (Object) null);
        m46999a("twd_dump_rate", (Object) null);
        if (C13257i.m47307a().m47311c(UCCore.OPTION_INIT_FAILED_LOG_POLICY) == 0) {
            Log.flushCachedLogs(null);
        }
        for (Map.Entry<String, Object> entry : this.mOptions.entrySet()) {
            String key = entry.getKey();
            if (!C13257i.m47307a().f39490a.containsKey(key)) {
                Log.m46909d("UCSetupTask", "otherInitOption: " + key + "=" + entry.getValue());
            }
        }
        C13233b.m47169a(293);
    }

    @Override // com.p125uc.webview.export.internal.setup.UCAsyncTask
    public synchronized RETURN_TYPE start() {
        try {
            if (getParent() != null) {
                return (RETURN_TYPE) super.start();
            }
            C13233b.m47169a(328);
            Integer num = (Integer) this.mOptions.get(UCCore.OPTION_SETUP_THREAD_PRIORITY);
            if (num != null) {
                setRootTaskPriority(num.intValue());
            }
            Boolean bool = (Boolean) this.mOptions.get(UCCore.OPTION_SETUP_CREATE_THREAD);
            if (!C13264p.m47395a((String) this.mOptions.get(UCCore.OPTION_UCM_UPD_URL))) {
                bool = Boolean.TRUE;
            }
            if (bool != null) {
                setEnableRootTaskCreateThread(bool);
            }
            C13233b.m47169a(329);
            UCAsyncTask root = getRoot();
            setParent(root);
            C13233b.m47169a(330);
            RETURN_TYPE return_type = (RETURN_TYPE) super.start();
            root.start();
            return return_type;
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
