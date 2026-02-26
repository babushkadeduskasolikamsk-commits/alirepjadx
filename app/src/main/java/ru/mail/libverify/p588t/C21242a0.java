package ru.mail.libverify.p588t;

import android.util.Log;
import rg0.InterfaceC20816a;
import ru.mail.libverify.p568c.InterfaceC21117b;

/* renamed from: ru.mail.libverify.t.a0 */
/* loaded from: classes6.dex */
public final class C21242a0 {

    /* renamed from: a */
    public InterfaceC20816a f63065a;

    public C21242a0(InterfaceC21117b interfaceC21117b) {
        try {
            this.f63065a = interfaceC21117b.mo67725c();
        } catch (Exception e11) {
            Log.e("PushTokenStorage", "key value storage obtain error", e11);
        }
    }

    /* renamed from: a */
    public final void m68311a() {
        InterfaceC20816a interfaceC20816a = this.f63065a;
        if (interfaceC20816a != null) {
            interfaceC20816a.removeValue("jws_id_storage").commit();
        }
    }

    /* renamed from: b */
    public final String m68312b() {
        InterfaceC20816a interfaceC20816a = this.f63065a;
        if (interfaceC20816a != null) {
            return interfaceC20816a.getValue("jws_id_storage");
        }
        return null;
    }
}
