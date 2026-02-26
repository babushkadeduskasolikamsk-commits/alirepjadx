package com.aliexpress.aer.login.p077ui;

import com.aliexpress.aer.login.p077ui.AbstractC6527r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p334ji.AbstractC17521a;

/* renamed from: com.aliexpress.aer.login.ui.r */
/* loaded from: classes4.dex */
public abstract class AbstractC6527r {

    /* renamed from: com.aliexpress.aer.login.ui.r$a */
    public static final class a implements InterfaceC6457p {

        /* renamed from: a */
        public final Function1 f21185a;

        public a(AbstractC17521a abstractC17521a) {
            this.f21185a = (Function1) abstractC17521a.m69321S(abstractC17521a.m69324V(abstractC17521a.m69320R(new Function1() { // from class: com.aliexpress.aer.login.ui.q
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AbstractC6527r.a.m25382h((InterfaceC6457p) obj);
                }
            })));
        }

        /* renamed from: h */
        public static final Function1 m25382h(InterfaceC6457p it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getExecuteNavigation();
        }

        @Override // com.aliexpress.aer.login.p077ui.InterfaceC6457p
        public Function1 getExecuteNavigation() {
            return this.f21185a;
        }
    }

    /* renamed from: a */
    public static final InterfaceC6457p m25380a(AbstractC17521a abstractC17521a) {
        Intrinsics.checkNotNullParameter(abstractC17521a, "<this>");
        return new a(abstractC17521a);
    }
}
