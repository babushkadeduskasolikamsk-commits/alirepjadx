package io.appmetrica.analytics.impl;

import java.util.ArrayList;

/* renamed from: io.appmetrica.analytics.impl.T4 */
/* loaded from: classes6.dex */
public final class C15953T4 extends AbstractC16083Ye {

    /* renamed from: a */
    public final C15929S4 f46866a;

    public C15953T4(C15834O4 c15834o4) {
        this.f46866a = new C15929S4(c15834o4);
    }

    @Override // io.appmetrica.analytics.impl.AbstractC16083Ye
    /* renamed from: a */
    public final AbstractC15981U8 mo54245a(int i11) {
        ArrayList arrayList = new ArrayList();
        int iOrdinal = EnumC15935Sa.m54226a(i11).ordinal();
        if (iOrdinal == 12) {
            arrayList.add(this.f46866a.f46795a);
        } else if (iOrdinal == 14) {
            arrayList.add(this.f46866a.f46796b);
        } else if (iOrdinal == 34) {
            arrayList.add(this.f46866a.f46797c);
        }
        return new C15957T8(arrayList);
    }
}
