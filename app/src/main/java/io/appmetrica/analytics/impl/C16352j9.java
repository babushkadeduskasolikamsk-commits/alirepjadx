package io.appmetrica.analytics.impl;

import java.util.LinkedList;

/* renamed from: io.appmetrica.analytics.impl.j9 */
/* loaded from: classes6.dex */
public final class C16352j9 extends AbstractC16083Ye {

    /* renamed from: a */
    public final C15846Og f47988a;

    /* renamed from: b */
    public final C15894Qg f47989b;

    /* renamed from: c */
    public final C15551Cg f47990c;

    public C16352j9(C16348j5 c16348j5) {
        this.f47988a = new C15846Og(c16348j5);
        this.f47989b = new C15894Qg(c16348j5);
        this.f47990c = new C15551Cg(c16348j5);
    }

    @Override // io.appmetrica.analytics.impl.AbstractC16083Ye
    /* renamed from: a */
    public final AbstractC15981U8 mo54245a(int i11) {
        LinkedList linkedList = new LinkedList();
        int iOrdinal = EnumC15935Sa.m54226a(i11).ordinal();
        if (iOrdinal == 1) {
            linkedList.add(this.f47988a);
        } else if (iOrdinal == 3) {
            linkedList.add(this.f47990c);
        } else if (iOrdinal == 27) {
            linkedList.add(this.f47989b);
            linkedList.add(this.f47988a);
        }
        return new C15957T8(linkedList);
    }
}
