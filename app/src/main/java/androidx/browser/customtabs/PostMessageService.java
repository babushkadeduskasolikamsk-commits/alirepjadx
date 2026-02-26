package androidx.browser.customtabs;

import android.app.Service;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import p045c.InterfaceC3493a;
import p045c.InterfaceC3495c;

/* loaded from: classes3.dex */
public class PostMessageService extends Service {

    /* renamed from: a */
    public InterfaceC3495c.a f2545a = new BinderC0688a();

    /* renamed from: androidx.browser.customtabs.PostMessageService$a */
    public class BinderC0688a extends InterfaceC3495c.a {
        public BinderC0688a() {
        }

        @Override // p045c.InterfaceC3495c
        /* renamed from: S1 */
        public void mo2540S1(InterfaceC3493a interfaceC3493a, String str, Bundle bundle) {
            interfaceC3493a.mo15459n2(str, bundle);
        }

        @Override // p045c.InterfaceC3495c
        /* renamed from: w */
        public void mo2541w(InterfaceC3493a interfaceC3493a, Bundle bundle) {
            interfaceC3493a.mo15460s2(bundle);
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f2545a;
    }
}
