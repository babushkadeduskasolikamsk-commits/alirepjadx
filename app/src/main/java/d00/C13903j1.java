package d00;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import p315j$.util.Objects;

/* renamed from: d00.j1 */
/* loaded from: classes.dex */
public final class C13903j1 implements Handler.Callback {

    /* renamed from: a */
    public final /* synthetic */ C13906k1 f41324a;

    public /* synthetic */ C13903j1(C13906k1 c13906k1, byte[] bArr) {
        Objects.requireNonNull(c13906k1);
        this.f41324a = c13906k1;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i11 = message.what;
        if (i11 == 0) {
            C13906k1 c13906k1 = this.f41324a;
            synchronized (c13906k1.m49317h()) {
                try {
                    C13897h1 c13897h1 = (C13897h1) message.obj;
                    ServiceConnectionC13900i1 serviceConnectionC13900i1 = (ServiceConnectionC13900i1) c13906k1.m49317h().get(c13897h1);
                    if (serviceConnectionC13900i1 != null && serviceConnectionC13900i1.m49307g()) {
                        if (serviceConnectionC13900i1.m49304d()) {
                            serviceConnectionC13900i1.m49301a("GmsClientSupervisor");
                        }
                        c13906k1.m49317h().remove(c13897h1);
                    }
                } finally {
                }
            }
            return true;
        }
        if (i11 != 1) {
            return false;
        }
        C13906k1 c13906k12 = this.f41324a;
        synchronized (c13906k12.m49317h()) {
            try {
                C13897h1 c13897h12 = (C13897h1) message.obj;
                ServiceConnectionC13900i1 serviceConnectionC13900i12 = (ServiceConnectionC13900i1) c13906k12.m49317h().get(c13897h12);
                if (serviceConnectionC13900i12 != null && serviceConnectionC13900i12.m49305e() == 3) {
                    String strValueOf = String.valueOf(c13897h12);
                    StringBuilder sb2 = new StringBuilder(strValueOf.length() + 47);
                    sb2.append("Timeout waiting for ServiceConnection callback ");
                    sb2.append(strValueOf);
                    Log.e("GmsClientSupervisor", sb2.toString(), new Exception());
                    ComponentName componentNameM49309i = serviceConnectionC13900i12.m49309i();
                    if (componentNameM49309i == null) {
                        componentNameM49309i = c13897h12.m49297c();
                    }
                    if (componentNameM49309i == null) {
                        String strM49296b = c13897h12.m49296b();
                        AbstractC13910m.m49335l(strM49296b);
                        componentNameM49309i = new ComponentName(strM49296b, "unknown");
                    }
                    serviceConnectionC13900i12.onServiceDisconnected(componentNameM49309i);
                }
            } finally {
            }
        }
        return true;
    }
}
