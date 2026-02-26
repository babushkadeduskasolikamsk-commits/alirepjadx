package ru.mail.libverify.p588t;

import ru.mail.libverify.p576k.AbstractC21146a;
import ru.mail.libverify.p582o0.AbstractC21222f;
import ru.mail.libverify.storage.C21240m;
import ru.mail.libverify.storage.InstanceConfig;

/* renamed from: ru.mail.libverify.t.z */
/* loaded from: classes6.dex */
public final class C21268z {

    /* renamed from: b */
    public final AbstractC21146a f63093b;

    /* renamed from: c */
    public final InstanceConfig f63094c;

    /* renamed from: a */
    public boolean f63092a = false;

    /* renamed from: d */
    public final C21240m f63095d = new C21240m();

    public C21268z(AbstractC21146a abstractC21146a, InstanceConfig instanceConfig) {
        this.f63093b = abstractC21146a;
        this.f63094c = instanceConfig;
    }

    /* renamed from: a */
    public final String m68346a() {
        String strM68310a = null;
        if (this.f63092a) {
            return null;
        }
        this.f63092a = true;
        try {
            strM68310a = this.f63095d.m68310a(this.f63093b, this.f63094c);
        } catch (IllegalStateException e11) {
            AbstractC21222f.m68250c("Runner", "Failed to execute request: ", e11);
        } catch (Exception unused) {
        }
        return strM68310a == null ? "" : strM68310a;
    }
}
