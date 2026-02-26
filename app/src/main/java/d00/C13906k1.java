package d00;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.internal.common.HandlerC9125l;
import java.util.HashMap;
import java.util.concurrent.Executor;
import m00.C19009a;
import p764y.C23082f;

/* renamed from: d00.k1 */
/* loaded from: classes5.dex */
public final class C13906k1 extends AbstractC13889f {

    /* renamed from: g */
    public final HashMap f41327g = new HashMap();

    /* renamed from: h */
    public final Context f41328h;

    /* renamed from: i */
    public volatile Handler f41329i;

    /* renamed from: j */
    public final C13903j1 f41330j;

    /* renamed from: k */
    public final C19009a f41331k;

    /* renamed from: l */
    public final long f41332l;

    /* renamed from: m */
    public final long f41333m;

    /* renamed from: n */
    public volatile Executor f41334n;

    public C13906k1(Context context, Looper looper, Executor executor) {
        C13903j1 c13903j1 = new C13903j1(this, null);
        this.f41330j = c13903j1;
        this.f41328h = context.getApplicationContext();
        this.f41329i = new HandlerC9125l(looper, c13903j1);
        this.f41331k = C19009a.m60967b();
        this.f41332l = 5000L;
        this.f41333m = C23082f.UPDATE_MAX_AGE;
        this.f41334n = executor;
    }

    @Override // d00.AbstractC13889f
    /* renamed from: e */
    public final ConnectionResult mo49279e(C13897h1 c13897h1, ServiceConnection serviceConnection, String str, Executor executor) {
        ConnectionResult connectionResultM49310j;
        AbstractC13910m.m49336m(serviceConnection, "ServiceConnection must not be null");
        HashMap map = this.f41327g;
        synchronized (map) {
            try {
                ServiceConnectionC13900i1 serviceConnectionC13900i1 = (ServiceConnectionC13900i1) map.get(c13897h1);
                if (executor == null) {
                    executor = this.f41334n;
                }
                if (serviceConnectionC13900i1 == null) {
                    serviceConnectionC13900i1 = new ServiceConnectionC13900i1(this, c13897h1);
                    serviceConnectionC13900i1.m49302b(serviceConnection, serviceConnection, str);
                    connectionResultM49310j = serviceConnectionC13900i1.m49310j(str, executor);
                    map.put(c13897h1, serviceConnectionC13900i1);
                } else {
                    this.f41329i.removeMessages(0, c13897h1);
                    if (serviceConnectionC13900i1.m49306f(serviceConnection)) {
                        String string = c13897h1.toString();
                        StringBuilder sb2 = new StringBuilder(string.length() + 81);
                        sb2.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                        sb2.append(string);
                        throw new IllegalStateException(sb2.toString());
                    }
                    serviceConnectionC13900i1.m49302b(serviceConnection, serviceConnection, str);
                    int iM49305e = serviceConnectionC13900i1.m49305e();
                    if (iM49305e == 1) {
                        serviceConnection.onServiceConnected(serviceConnectionC13900i1.m49309i(), serviceConnectionC13900i1.m49308h());
                    } else if (iM49305e == 2) {
                        connectionResultM49310j = serviceConnectionC13900i1.m49310j(str, executor);
                    }
                    connectionResultM49310j = null;
                }
                if (serviceConnectionC13900i1.m49304d()) {
                    return ConnectionResult.f28102e;
                }
                if (connectionResultM49310j == null) {
                    connectionResultM49310j = new ConnectionResult(-1);
                }
                return connectionResultM49310j;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // d00.AbstractC13889f
    /* renamed from: g */
    public final void mo49281g(C13897h1 c13897h1, ServiceConnection serviceConnection, String str) {
        AbstractC13910m.m49336m(serviceConnection, "ServiceConnection must not be null");
        HashMap map = this.f41327g;
        synchronized (map) {
            try {
                ServiceConnectionC13900i1 serviceConnectionC13900i1 = (ServiceConnectionC13900i1) map.get(c13897h1);
                if (serviceConnectionC13900i1 == null) {
                    String string = c13897h1.toString();
                    StringBuilder sb2 = new StringBuilder(string.length() + 50);
                    sb2.append("Nonexistent connection status for service config: ");
                    sb2.append(string);
                    throw new IllegalStateException(sb2.toString());
                }
                if (!serviceConnectionC13900i1.m49306f(serviceConnection)) {
                    String string2 = c13897h1.toString();
                    StringBuilder sb3 = new StringBuilder(string2.length() + 76);
                    sb3.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                    sb3.append(string2);
                    throw new IllegalStateException(sb3.toString());
                }
                serviceConnectionC13900i1.m49303c(serviceConnection, str);
                if (serviceConnectionC13900i1.m49307g()) {
                    this.f41329i.sendMessageDelayed(this.f41329i.obtainMessage(0, c13897h1), this.f41332l);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: h */
    public final /* synthetic */ HashMap m49317h() {
        return this.f41327g;
    }

    /* renamed from: i */
    public final /* synthetic */ Context m49318i() {
        return this.f41328h;
    }

    /* renamed from: j */
    public final /* synthetic */ Handler m49319j() {
        return this.f41329i;
    }

    /* renamed from: k */
    public final /* synthetic */ C19009a m49320k() {
        return this.f41331k;
    }

    /* renamed from: l */
    public final /* synthetic */ long m49321l() {
        return this.f41333m;
    }
}
