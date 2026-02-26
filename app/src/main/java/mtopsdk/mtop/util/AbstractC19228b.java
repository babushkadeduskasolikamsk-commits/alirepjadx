package mtopsdk.mtop.util;

import com.network.diagnosis.INetworkDiagnosisCenter;
import com.network.diagnosis.NetworkDiagnosis;
import com.taobao.analysis.v3.FalcoNetworkAbilitySpan;
import mtopsdk.common.util.TBSdkLog;

/* renamed from: mtopsdk.mtop.util.b */
/* loaded from: classes3.dex */
public abstract class AbstractC19228b {

    /* renamed from: a */
    public static boolean f56164a;

    static {
        try {
            Class.forName("com.taobao.analysis.v3.FalcoGlobalTracer");
            Class.forName("com.network.diagnosis.INetworkDiagnosisCenter");
            f56164a = true;
        } catch (Throwable unused) {
            f56164a = false;
            TBSdkLog.m61546d("mtop.FullTraceHelper", "FullTraceAnalysis is not fount.");
        }
    }

    /* renamed from: a */
    public static void m61666a(Object obj, String str) {
        m61667b(obj, str, "");
    }

    /* renamed from: b */
    public static void m61667b(Object obj, String str, String str2) {
        if (obj != null) {
            try {
                if (obj instanceof FalcoNetworkAbilitySpan) {
                    ((FalcoNetworkAbilitySpan) obj).releaseLog("module=mtop,stage=" + str + ",content=" + str2);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: c */
    public static void m61668c(Object obj, String str) {
        if (f56164a) {
            m61667b(obj, "bizFinish", str);
        }
    }

    /* renamed from: d */
    public static void m61669d(C19231e c19231e) {
        c19231e.f56195J = System.currentTimeMillis();
        if (f56164a) {
            m61666a(c19231e.f56259u0, "bizReqProcessStart");
        }
    }

    /* renamed from: e */
    public static void m61670e(C19231e c19231e) {
        INetworkDiagnosisCenter iNetworkDiagnosisCenter;
        if (!f56164a || (iNetworkDiagnosisCenter = NetworkDiagnosis.get()) == null) {
            return;
        }
        iNetworkDiagnosisCenter.getMtopDetector().signFinish(c19231e.f56261v0);
    }

    /* renamed from: f */
    public static void m61671f(C19231e c19231e) {
        INetworkDiagnosisCenter iNetworkDiagnosisCenter;
        if (!f56164a || (iNetworkDiagnosisCenter = NetworkDiagnosis.get()) == null) {
            return;
        }
        iNetworkDiagnosisCenter.getMtopDetector().signStart(c19231e.f56261v0);
    }

    /* renamed from: g */
    public static void m61672g(C19231e c19231e, String str) {
        c19231e.f56193I = System.currentTimeMillis();
        if (f56164a) {
            m61667b(c19231e.f56259u0, "bizReqStart", "api=" + str);
        }
    }

    /* renamed from: h */
    public static void m61673h(C19231e c19231e) {
        c19231e.f56199L = System.currentTimeMillis();
        if (f56164a) {
            m61666a(c19231e.f56259u0, "bizRspCbDispatch");
        }
    }

    /* renamed from: i */
    public static void m61674i(C19231e c19231e) {
        c19231e.f56203N = System.currentTimeMillis();
        if (f56164a) {
            m61666a(c19231e.f56259u0, "bizRspCbEnd");
        }
    }

    /* renamed from: j */
    public static void m61675j(C19231e c19231e) {
        c19231e.f56201M = System.currentTimeMillis();
        if (f56164a) {
            m61666a(c19231e.f56259u0, "bizRspCbStart");
        }
    }

    /* renamed from: k */
    public static void m61676k(C19231e c19231e) {
        c19231e.f56197K = System.currentTimeMillis();
        if (f56164a) {
            m61666a(c19231e.f56259u0, "bizRspProcessStart");
        }
    }
}
