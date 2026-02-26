package androidx.core.content;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import p446o2.InterfaceC19557a;
import p446o2.InterfaceC19558b;
import p482p2.C20014f;

/* loaded from: classes3.dex */
public abstract class UnusedAppRestrictionsBackportService extends Service {

    /* renamed from: a */
    public InterfaceC19558b.a f6154a = new BinderC1566a();

    /* renamed from: androidx.core.content.UnusedAppRestrictionsBackportService$a */
    public class BinderC1566a extends InterfaceC19558b.a {
        public BinderC1566a() {
        }

        @Override // p446o2.InterfaceC19558b
        /* renamed from: L0 */
        public void mo6946L0(InterfaceC19557a interfaceC19557a) {
            if (interfaceC19557a == null) {
                return;
            }
            UnusedAppRestrictionsBackportService.this.m6945a(new C20014f(interfaceC19557a));
        }
    }

    /* renamed from: a */
    public abstract void m6945a(C20014f c20014f);

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f6154a;
    }
}
