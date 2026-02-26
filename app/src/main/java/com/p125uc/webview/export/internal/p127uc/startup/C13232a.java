package com.p125uc.webview.export.internal.p127uc.startup;

import android.content.Context;
import com.p125uc.webview.export.internal.interfaces.InvokeObject;
import com.p125uc.webview.export.internal.p127uc.CoreFactory;
import com.p125uc.webview.export.internal.setup.C13153af;
import com.p125uc.webview.export.internal.utility.C13253e;
import com.p125uc.webview.export.internal.utility.C13262n;
import com.p125uc.webview.export.internal.utility.Log;
import com.p125uc.webview.export.internal.utility.ReflectionUtil;
import java.util.HashMap;

/* renamed from: com.uc.webview.export.internal.uc.startup.a */
/* loaded from: classes5.dex */
public final class C13232a implements InvokeObject {

    /* renamed from: a */
    private static final C13232a f39393a = new C13232a();

    /* renamed from: b */
    private static InvokeObject f39394b = null;

    /* renamed from: a */
    public static synchronized void m47164a() {
        if (f39394b != null) {
            return;
        }
        try {
            f39394b = (InvokeObject) ReflectionUtil.invoke(Class.forName("com.uc.sdk_glue.StartupBridge", true, C13153af.m47026e()), "doBridge", new Class[]{InvokeObject.class}, new Object[]{f39393a});
            if (m47167b()) {
                C13253e.m47284a();
            }
        } catch (Throwable th2) {
            m47165a("sdk.StartupBridge", "setupBridge fail.", th2);
        }
    }

    /* renamed from: b */
    public static boolean m47167b() {
        return f39394b != null;
    }

    @Override // com.p125uc.webview.export.internal.interfaces.InvokeObject
    public final Object invoke(int i11, Object[] objArr) {
        try {
        } catch (Throwable th2) {
            m47165a("sdk.StartupBridge", "onCalled failed", th2);
        }
        switch (i11) {
            case 9100:
                C13262n.m47368a((Runnable) objArr[0]);
                return null;
            case 9101:
                m47165a((String) objArr[0], (String) objArr[1], (Throwable) objArr[2]);
                return null;
            case 9102:
                Integer num = (Integer) objArr[0];
                if (objArr.length == 1) {
                    C13233b.m47169a(num.intValue());
                } else {
                    C13233b.m47171a(num.intValue(), (String) objArr[1]);
                }
                return null;
            case 9103:
                return C13233b.m47173c();
            case 9104:
                Integer num2 = (Integer) objArr[0];
                if (num2 != null) {
                    C13153af.m47015a(num2.intValue());
                }
                return null;
            default:
                m47165a("sdk.StartupBridge", "error methodID:" + i11, null);
                return null;
        }
    }

    /* renamed from: b */
    private static Object m47166b(int i11, Object[] objArr) {
        try {
            if (i11 != 9002) {
                m47165a("sdk.StartupBridge", "fallback error no fallback methodID:" + i11, null);
            } else {
                m47165a("sdk.StartupBridge", "fallback to corefactroy methodID:" + i11, null);
                CoreFactory.initUCMobileWebkitCoreSoEnv((Context) objArr[0], (HashMap) objArr[1]);
            }
        } catch (Throwable unused) {
            m47165a("sdk.StartupBridge", "fallback to corefactroy error. methodID:" + i11, null);
        }
        return null;
    }

    /* renamed from: a */
    public static Object m47163a(int i11, Object[] objArr) {
        m47165a("sdk.StartupBridge", "StartupBridge call methodID:" + i11, null);
        if (!m47167b()) {
            m47165a("sdk.StartupBridge", "StartupBridge not enable. fallback to corefactroy methodID:" + i11, null);
            return m47166b(i11, objArr);
        }
        return f39394b.invoke(i11, objArr);
    }

    /* renamed from: a */
    private static void m47165a(String str, String str2, Throwable th2) {
        Thread threadCurrentThread = Thread.currentThread();
        Log.m47246i("sdk.StartupBridge", "(" + threadCurrentThread.getId() + " " + threadCurrentThread.getName() + ") " + str + "." + str2, th2);
    }
}
