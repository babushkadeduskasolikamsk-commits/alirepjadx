package d00;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.StrictMode;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.zzaf;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executor;
import m00.C19009a;
import n00.AbstractC19288v;
import p315j$.util.Objects;

/* renamed from: d00.i1 */
/* loaded from: classes.dex */
public final class ServiceConnectionC13900i1 implements ServiceConnection, InterfaceC13909l1 {

    /* renamed from: a */
    public final Map f41314a;

    /* renamed from: b */
    public int f41315b;

    /* renamed from: c */
    public boolean f41316c;

    /* renamed from: d */
    public IBinder f41317d;

    /* renamed from: e */
    public final C13897h1 f41318e;

    /* renamed from: f */
    public ComponentName f41319f;

    /* renamed from: g */
    public final /* synthetic */ C13906k1 f41320g;

    public ServiceConnectionC13900i1(C13906k1 c13906k1, C13897h1 c13897h1) {
        Objects.requireNonNull(c13906k1);
        this.f41320g = c13906k1;
        this.f41318e = c13897h1;
        this.f41314a = new HashMap();
        this.f41315b = 2;
    }

    /* renamed from: a */
    public final void m49301a(String str) {
        C13897h1 c13897h1 = this.f41318e;
        C13906k1 c13906k1 = this.f41320g;
        c13906k1.m49319j().removeMessages(1, c13897h1);
        c13906k1.m49320k().m60972c(c13906k1.m49318i(), this);
        this.f41316c = false;
        this.f41315b = 2;
    }

    /* renamed from: b */
    public final void m49302b(ServiceConnection serviceConnection, ServiceConnection serviceConnection2, String str) {
        this.f41314a.put(serviceConnection, serviceConnection2);
    }

    /* renamed from: c */
    public final void m49303c(ServiceConnection serviceConnection, String str) {
        this.f41314a.remove(serviceConnection);
    }

    /* renamed from: d */
    public final boolean m49304d() {
        return this.f41316c;
    }

    /* renamed from: e */
    public final int m49305e() {
        return this.f41315b;
    }

    /* renamed from: f */
    public final boolean m49306f(ServiceConnection serviceConnection) {
        return this.f41314a.containsKey(serviceConnection);
    }

    /* renamed from: g */
    public final boolean m49307g() {
        return this.f41314a.isEmpty();
    }

    /* renamed from: h */
    public final IBinder m49308h() {
        return this.f41317d;
    }

    /* renamed from: i */
    public final ComponentName m49309i() {
        return this.f41319f;
    }

    /* renamed from: j */
    public final /* synthetic */ ConnectionResult m49310j(String str, Executor executor) throws Throwable {
        try {
            Intent intentM49376a = AbstractC13934v0.m49376a(this.f41320g.m49318i(), this.f41318e);
            this.f41315b = 3;
            StrictMode.VmPolicy vmPolicyM61954a = AbstractC19288v.m61954a();
            try {
                C13906k1 c13906k1 = this.f41320g;
                C19009a c19009aM49320k = c13906k1.m49320k();
                Context contextM49318i = c13906k1.m49318i();
                C13897h1 c13897h1 = this.f41318e;
                try {
                    boolean zM60973d = c19009aM49320k.m60973d(contextM49318i, str, intentM49376a, this, 4225, executor);
                    this.f41316c = zM60973d;
                    if (zM60973d) {
                        c13906k1.m49319j().sendMessageDelayed(c13906k1.m49319j().obtainMessage(1, c13897h1), c13906k1.m49321l());
                        ConnectionResult connectionResult = ConnectionResult.f28102e;
                        StrictMode.setVmPolicy(vmPolicyM61954a);
                        return connectionResult;
                    }
                    this.f41315b = 2;
                    try {
                        c13906k1.m49320k().m60972c(c13906k1.m49318i(), this);
                    } catch (IllegalArgumentException unused) {
                    }
                    ConnectionResult connectionResult2 = new ConnectionResult(16);
                    StrictMode.setVmPolicy(vmPolicyM61954a);
                    return connectionResult2;
                } catch (Throwable th2) {
                    th = th2;
                    Throwable th3 = th;
                    StrictMode.setVmPolicy(vmPolicyM61954a);
                    throw th3;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (zzaf e11) {
            return e11.zza;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        C13906k1 c13906k1 = this.f41320g;
        synchronized (c13906k1.m49317h()) {
            try {
                c13906k1.m49319j().removeMessages(1, this.f41318e);
                this.f41317d = iBinder;
                this.f41319f = componentName;
                Iterator it = this.f41314a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
                }
                this.f41315b = 1;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        C13906k1 c13906k1 = this.f41320g;
        synchronized (c13906k1.m49317h()) {
            try {
                c13906k1.m49319j().removeMessages(1, this.f41318e);
                this.f41317d = null;
                this.f41319f = componentName;
                Iterator it = this.f41314a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceDisconnected(componentName);
                }
                this.f41315b = 2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
