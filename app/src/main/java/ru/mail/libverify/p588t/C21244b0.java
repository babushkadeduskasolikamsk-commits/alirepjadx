package ru.mail.libverify.p588t;

import android.util.Log;
import rg0.InterfaceC20816a;
import ru.mail.libverify.storage.InstanceConfig;

/* renamed from: ru.mail.libverify.t.b0 */
/* loaded from: classes6.dex */
public final class C21244b0 {

    /* renamed from: a */
    public InterfaceC20816a f63067a;

    public C21244b0(InstanceConfig instanceConfig) {
        try {
            this.f63067a = ((InterfaceC21267y) instanceConfig).mo68331c();
        } catch (Exception e11) {
            Log.e("PushTokenStorage", "key value storage obtain error", e11);
        }
    }

    /* renamed from: a */
    public final void m68313a() {
        InterfaceC20816a interfaceC20816a = this.f63067a;
        if (interfaceC20816a != null) {
            interfaceC20816a.removeValue("push_token_id_storage").commit();
        }
    }

    /* renamed from: b */
    public final void m68314b(String str) {
        InterfaceC20816a interfaceC20816a = this.f63067a;
        if (interfaceC20816a != null) {
            interfaceC20816a.mo50320d("push_token_id_storage", str).commit();
        }
    }

    /* renamed from: c */
    public final String m68315c() {
        InterfaceC20816a interfaceC20816a = this.f63067a;
        if (interfaceC20816a != null) {
            return interfaceC20816a.getValue("push_token_id_storage");
        }
        return null;
    }
}
