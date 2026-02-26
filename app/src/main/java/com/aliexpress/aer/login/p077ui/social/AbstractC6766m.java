package com.aliexpress.aer.login.p077ui.social;

import com.aliexpress.aer.login.p077ui.social.AbstractC6766m;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import p334ji.AbstractC17521a;

/* renamed from: com.aliexpress.aer.login.ui.social.m */
/* loaded from: classes4.dex */
public abstract class AbstractC6766m {

    /* renamed from: com.aliexpress.aer.login.ui.social.m$a */
    public static final class a implements InterfaceC6764k {

        /* renamed from: a */
        public final Function3 f21571a;

        public a(AbstractC17521a abstractC17521a) {
            this.f21571a = (Function3) abstractC17521a.m69321S(abstractC17521a.m69326X(abstractC17521a.m69320R(new Function1() { // from class: com.aliexpress.aer.login.ui.social.l
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AbstractC6766m.a.m25966e((InterfaceC6764k) obj);
                }
            })));
        }

        /* renamed from: e */
        public static final Function3 m25966e(InterfaceC6764k it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.mo23992K0();
        }

        @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6764k
        /* renamed from: K0 */
        public Function3 mo23992K0() {
            return this.f21571a;
        }
    }

    /* renamed from: a */
    public static final InterfaceC6764k m25964a(AbstractC17521a abstractC17521a) {
        Intrinsics.checkNotNullParameter(abstractC17521a, "<this>");
        return new a(abstractC17521a);
    }
}
