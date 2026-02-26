package dc0;

import android.content.Context;
import android.content.IntentFilter;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.xstate.network.NetworkStateReceiver;
import p315j$.util.concurrent.ConcurrentHashMap;

/* renamed from: dc0.b */
/* loaded from: classes6.dex */
public abstract class AbstractC14010b {

    /* renamed from: a */
    public static ConcurrentHashMap f41522a = null;

    /* renamed from: b */
    public static NetworkStateReceiver f41523b = null;

    /* renamed from: c */
    public static Context f41524c = null;

    /* renamed from: d */
    public static volatile boolean f41525d = false;

    /* renamed from: a */
    public static void m49587a(Context context) {
        try {
            if (f41525d) {
                return;
            }
            if (context == null) {
                TBSdkLog.m61546d("mtopsdk.XStateDelegate", "[checkInit]parameter context for init(Context context) is null.");
                return;
            }
            if (f41522a == null) {
                f41522a = new ConcurrentHashMap();
            }
            f41524c = context;
            if (f41523b == null) {
                f41523b = new NetworkStateReceiver();
                try {
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                    context.registerReceiver(f41523b, intentFilter);
                } catch (Throwable th2) {
                    TBSdkLog.m61549g("mtopsdk.XStateDelegate", "[registerReceive]registerReceive failed", th2);
                }
            }
            f41525d = true;
            if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.m61550h("mtopsdk.XStateDelegate", "[checkInit] init XState OK,isInit=" + f41525d);
            }
        } catch (Throwable th3) {
            TBSdkLog.m61546d("mtopsdk.XStateDelegate", "[checkInit] checkInit error --" + th3.toString());
        }
    }

    /* renamed from: b */
    public static String m49588b(String str) {
        ConcurrentHashMap concurrentHashMap = f41522a;
        if (concurrentHashMap == null || str == null) {
            return null;
        }
        return (String) concurrentHashMap.get(str);
    }

    /* renamed from: c */
    public static void m49589c(Context context) {
        if (f41525d) {
            return;
        }
        m49587a(context);
    }

    /* renamed from: d */
    public static String m49590d(String str) {
        if (f41522a == null || str == null) {
            return null;
        }
        if (TBSdkLog.m61552j(TBSdkLog.LogEnable.DebugEnable)) {
            TBSdkLog.m61544b("mtopsdk.XStateDelegate", "remove XState key=" + str);
        }
        return (String) f41522a.remove(str);
    }

    /* renamed from: e */
    public static void m49591e(String str, String str2) {
        ConcurrentHashMap concurrentHashMap = f41522a;
        if (concurrentHashMap == null || str == null || str2 == null) {
            if (TBSdkLog.m61552j(TBSdkLog.LogEnable.DebugEnable)) {
                TBSdkLog.m61544b("mtopsdk.XStateDelegate", "[setValue]set  XStateID failed,key=" + str + ",value=" + str2);
                return;
            }
            return;
        }
        concurrentHashMap.put(str, str2);
        if (TBSdkLog.m61552j(TBSdkLog.LogEnable.DebugEnable)) {
            TBSdkLog.m61544b("mtopsdk.XStateDelegate", "[setValue]set  XStateID succeed," + str + "=" + str2);
        }
    }

    /* renamed from: f */
    public static void m49592f() {
        if (f41525d) {
            try {
                if (f41525d) {
                    ConcurrentHashMap concurrentHashMap = f41522a;
                    if (concurrentHashMap != null) {
                        concurrentHashMap.clear();
                        f41522a = null;
                    }
                    Context context = f41524c;
                    if (context == null) {
                        TBSdkLog.m61546d("mtopsdk.XStateDelegate", "[unInit] context in Class XState is null.");
                        return;
                    }
                    try {
                        NetworkStateReceiver networkStateReceiver = f41523b;
                        if (networkStateReceiver != null) {
                            context.unregisterReceiver(networkStateReceiver);
                            f41523b = null;
                        }
                    } catch (Throwable th2) {
                        TBSdkLog.m61549g("mtopsdk.XStateDelegate", "[unRegisterReceive]unRegisterReceive failed", th2);
                    }
                    f41525d = false;
                    if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
                        TBSdkLog.m61550h("mtopsdk.XStateDelegate", "[unInit] unInit XState OK,isInit=" + f41525d);
                    }
                }
            } catch (Exception e11) {
                TBSdkLog.m61546d("mtopsdk.XStateDelegate", "[unInit] unInit error --" + e11.toString());
            }
        }
    }
}
