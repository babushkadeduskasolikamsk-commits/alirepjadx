package com.google.android.gms.internal.measurement;

import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.nf */
/* loaded from: classes5.dex */
public final class C9446nf extends AbstractC9379k {

    /* renamed from: c */
    public final InterfaceC9628ye f29210c;

    public C9446nf(InterfaceC9628ye interfaceC9628ye) {
        super("internal.logger");
        this.f29210c = interfaceC9628ye;
        this.f29137b.put("log", new C9429mf(this, false, true));
        this.f29137b.put("silent", new C9594wc(this, "silent"));
        ((AbstractC9379k) this.f29137b.get("silent")).mo34918i("log", new C9429mf(this, true, true));
        this.f29137b.put("unmonitored", new C9611xd(this, "unmonitored"));
        ((AbstractC9379k) this.f29137b.get("unmonitored")).mo34918i("log", new C9429mf(this, false, false));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9379k
    /* renamed from: a */
    public final InterfaceC9498r mo34726a(C9486q4 c9486q4, List list) {
        return InterfaceC9498r.f29284U;
    }

    /* renamed from: h */
    public final /* synthetic */ InterfaceC9628ye m35268h() {
        return this.f29210c;
    }
}
