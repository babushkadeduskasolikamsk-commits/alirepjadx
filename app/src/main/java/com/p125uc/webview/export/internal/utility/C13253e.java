package com.p125uc.webview.export.internal.utility;

import android.text.TextUtils;
import com.p125uc.webview.export.cyclone.Log;
import com.p125uc.webview.export.extension.SettingKeys;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.internal.p127uc.startup.C13232a;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: com.uc.webview.export.internal.utility.e */
/* loaded from: classes5.dex */
public final class C13253e {

    /* renamed from: a */
    private static final HashMap<String, a> f39473a = new HashMap<>();

    /* renamed from: b */
    private static boolean f39474b = false;

    /* renamed from: com.uc.webview.export.internal.utility.e$a */
    public static final class a {

        /* renamed from: a */
        String f39475a;

        /* renamed from: b */
        Object f39476b;

        /* renamed from: c */
        int f39477c;

        /* renamed from: d */
        boolean f39478d;

        public a(String str, int i11, boolean z11) {
            this.f39475a = str;
            this.f39477c = i11;
            this.f39478d = z11;
        }

        public final String toString() {
            return this.f39475a + "=" + this.f39476b + ", type=" + this.f39477c + ", toCore=" + this.f39478d;
        }
    }

    static {
        m47286a(UCCore.OPTION_STARTUP_POLICY, 1, false);
        m47286a(UCCore.OPTION_LOG_CONFIG, 0, false);
        m47286a(UCCore.OPTION_THREAD_WATCHDOG_WATCH_LIST, 2, false);
        m47286a(UCCore.OPTION_TRHEAD_WATCHDOG_ALARM_DURATION, 2, false);
        m47286a("twd_dump_rate", 2, false);
        m47286a(SettingKeys.ExtImgDecoderOn, 0, true);
        m47286a(SettingKeys.DisableHiddenApiReflect, 0, true);
        m47286a(SettingKeys.GpuProcInitTimeout, 1, true);
        m47286a("AloneLauncherThread", 1, true);
        m47286a("GPUInfoCache", 1, true);
        m47286a(SettingKeys.RemoveImageFromCache, 0, true);
        m47286a(SettingKeys.DecodeFailIsOn, 0, true);
        m47286a(SettingKeys.SendDecodeFailWebviewEvent, 0, true);
        m47286a(SettingKeys.RenderingOptimization, 0, true);
        m47286a(SettingKeys.EnableMediaPlayerService, 0, true);
        m47286a(SettingKeys.EnableWebAudioStats, 0, true);
        m47286a(SettingKeys.GLErrorDetail, 0, true);
        m47286a(SettingKeys.EnableFDSanitizer, 1, true);
    }

    /* renamed from: a */
    public static void m47287a(String str, String str2) {
        a aVar;
        Boolean boolM47289c;
        if (TextUtils.isEmpty(str) || str2 == null) {
            return;
        }
        HashMap<String, a> map = f39473a;
        synchronized (map) {
            try {
                aVar = map.get(str);
            } catch (Exception unused) {
                Log.rInfo("DynamicSettings", "invalid int setting value: " + str2);
            } finally {
            }
            if (aVar == null) {
                Log.rInfo("DynamicSettings", "unsupport update key:" + str + ", value:" + str2);
                return;
            }
            int i11 = aVar.f39477c;
            if (i11 == 0) {
                aVar.f39476b = Boolean.valueOf(str2);
            } else if (i11 == 1) {
                aVar.f39476b = Integer.valueOf(str2);
            } else if (i11 != 2) {
                Log.rInfo("DynamicSettings", "unsupport value type: " + aVar.f39477c);
            } else {
                aVar.f39476b = str2;
            }
            if (UCCore.OPTION_LOG_CONFIG.equals(str) && (boolM47289c = m47289c(str)) != null && boolM47289c.booleanValue()) {
                UCCore.setPrintLog(true);
            }
            Log.rInfo("DynamicSettings", "update " + str + "=" + aVar.f39476b);
            if (f39474b) {
                m47285a(aVar);
            }
        }
    }

    /* renamed from: b */
    public static String m47288b(String str) {
        try {
            return (String) m47290d(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: c */
    private static Boolean m47289c(String str) {
        try {
            return (Boolean) m47290d(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: d */
    private static Object m47290d(String str) {
        HashMap<String, a> map = f39473a;
        synchronized (map) {
            try {
                a aVar = map.get(str);
                if (aVar != null) {
                    return aVar.f39476b;
                }
                Log.rInfo("DynamicSettings", "unsupport key: " + str);
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    public static void m47284a() {
        HashMap<String, a> map = f39473a;
        synchronized (map) {
            try {
                Iterator<Map.Entry<String, a>> it = map.entrySet().iterator();
                while (it.hasNext()) {
                    m47285a(it.next().getValue());
                }
                f39474b = true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    public static Integer m47283a(String str) {
        try {
            return (Integer) m47290d(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    private static void m47286a(String str, int i11, boolean z11) {
        f39473a.put(str, new a(str, i11, z11));
    }

    /* renamed from: a */
    private static void m47285a(a aVar) {
        Object obj;
        if (!aVar.f39478d || (obj = aVar.f39476b) == null) {
            return;
        }
        C13232a.m47163a(9012, new Object[]{aVar.f39475a, obj});
    }
}
