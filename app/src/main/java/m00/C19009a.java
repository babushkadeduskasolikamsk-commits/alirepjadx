package m00;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import com.p125uc.webview.export.extension.UCCore;
import d00.AbstractC13910m;
import d00.InterfaceC13909l1;
import java.util.NoSuchElementException;
import java.util.concurrent.Executor;
import n00.AbstractC19281o;
import p00.C20001d;
import p315j$.util.concurrent.ConcurrentHashMap;

/* renamed from: m00.a */
/* loaded from: classes.dex */
public class C19009a {

    /* renamed from: b */
    public static final Object f55376b = new Object();

    /* renamed from: c */
    public static volatile C19009a f55377c;

    /* renamed from: a */
    public final ConcurrentHashMap f55378a = new ConcurrentHashMap();

    /* renamed from: b */
    public static C19009a m60967b() {
        if (f55377c == null) {
            synchronized (f55376b) {
                try {
                    if (f55377c == null) {
                        f55377c = new C19009a();
                    }
                } finally {
                }
            }
        }
        C19009a c19009a = f55377c;
        AbstractC13910m.m49335l(c19009a);
        return c19009a;
    }

    /* renamed from: f */
    public static boolean m60968f(ServiceConnection serviceConnection) {
        return !(serviceConnection instanceof InterfaceC13909l1);
    }

    /* renamed from: g */
    public static void m60969g(Context context, ServiceConnection serviceConnection) {
        try {
            context.unbindService(serviceConnection);
        } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused) {
        }
    }

    /* renamed from: h */
    public static final boolean m60970h(Context context, Intent intent, ServiceConnection serviceConnection, int i11, Executor executor) {
        if (executor == null) {
            executor = null;
        }
        return (!AbstractC19281o.m61938g() || executor == null) ? context.bindService(intent, serviceConnection, i11) : context.bindService(intent, i11, executor, serviceConnection);
    }

    /* renamed from: a */
    public boolean m60971a(Context context, Intent intent, ServiceConnection serviceConnection, int i11) {
        return m60974e(context, context.getClass().getName(), intent, serviceConnection, i11, true, null);
    }

    /* renamed from: c */
    public void m60972c(Context context, ServiceConnection serviceConnection) {
        if (m60968f(serviceConnection)) {
            ConcurrentHashMap concurrentHashMap = this.f55378a;
            if (concurrentHashMap.containsKey(serviceConnection)) {
                try {
                    m60969g(context, (ServiceConnection) concurrentHashMap.get(serviceConnection));
                    return;
                } finally {
                    this.f55378a.remove(serviceConnection);
                }
            }
        }
        m60969g(context, serviceConnection);
    }

    /* renamed from: d */
    public final boolean m60973d(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i11, Executor executor) {
        return m60974e(context, str, intent, serviceConnection, 4225, true, executor);
    }

    /* renamed from: e */
    public final boolean m60974e(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i11, boolean z11, Executor executor) {
        ComponentName component = intent.getComponent();
        if (component != null) {
            String packageName = component.getPackageName();
            "com.google.android.gms".equals(packageName);
            try {
                if ((C20001d.m64268a(context).m64263c(packageName, 0).flags & UCCore.VERIFY_POLICY_WITH_SHA1) != 0) {
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (!m60968f(serviceConnection)) {
            return m60970h(context, intent, serviceConnection, i11, executor);
        }
        ServiceConnection serviceConnection2 = (ServiceConnection) this.f55378a.putIfAbsent(serviceConnection, serviceConnection);
        if (serviceConnection2 != null && serviceConnection != serviceConnection2) {
            String.format("Duplicate binding with the same ServiceConnection: %s, %s, %s.", serviceConnection, str, intent.getAction());
        }
        try {
            boolean zM60970h = m60970h(context, intent, serviceConnection, i11, executor);
            if (zM60970h) {
                return zM60970h;
            }
            return false;
        } finally {
            this.f55378a.remove(serviceConnection, serviceConnection);
        }
    }
}
