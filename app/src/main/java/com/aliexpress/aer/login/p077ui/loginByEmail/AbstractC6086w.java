package com.aliexpress.aer.login.p077ui.loginByEmail;

import com.aliexpress.aer.login.p077ui.AbstractC6527r;
import com.aliexpress.aer.login.p077ui.InterfaceC6457p;
import com.aliexpress.aer.login.p077ui.loginByEmail.AbstractC6086w;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p334ji.AbstractC17521a;

/* renamed from: com.aliexpress.aer.login.ui.loginByEmail.w */
/* loaded from: classes4.dex */
public abstract class AbstractC6086w {

    /* renamed from: com.aliexpress.aer.login.ui.loginByEmail.w$a */
    public static final class a implements InterfaceC6077s, InterfaceC6457p {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6457p f20422a;

        /* renamed from: b */
        public final Function0 f20423b;

        /* renamed from: c */
        public final Function0 f20424c;

        /* renamed from: d */
        public final Function0 f20425d;

        public a(AbstractC17521a abstractC17521a) {
            this.f20422a = AbstractC6527r.m25380a(abstractC17521a);
            this.f20423b = (Function0) abstractC17521a.m69321S(abstractC17521a.m69323U(abstractC17521a.m69320R(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.t
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AbstractC6086w.a.m24182p((InterfaceC6077s) obj);
                }
            })));
            this.f20424c = (Function0) abstractC17521a.m69321S(abstractC17521a.m69323U(abstractC17521a.m69320R(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.u
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AbstractC6086w.a.m24180l((InterfaceC6077s) obj);
                }
            })));
            this.f20425d = (Function0) abstractC17521a.m69321S(abstractC17521a.m69323U(abstractC17521a.m69320R(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.v
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AbstractC6086w.a.m24181n((InterfaceC6077s) obj);
                }
            })));
        }

        /* renamed from: l */
        public static final Function0 m24180l(InterfaceC6077s it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.mo23561F();
        }

        /* renamed from: n */
        public static final Function0 m24181n(InterfaceC6077s it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.mo23566o();
        }

        /* renamed from: p */
        public static final Function0 m24182p(InterfaceC6077s it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.mo23564j();
        }

        @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC6077s
        /* renamed from: F */
        public Function0 mo23561F() {
            return this.f20424c;
        }

        @Override // com.aliexpress.aer.login.p077ui.InterfaceC6457p
        public Function1 getExecuteNavigation() {
            return this.f20422a.getExecuteNavigation();
        }

        @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC6077s
        /* renamed from: j */
        public Function0 mo23564j() {
            return this.f20423b;
        }

        @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC6077s
        /* renamed from: o */
        public Function0 mo23566o() {
            return this.f20425d;
        }
    }

    /* renamed from: a */
    public static final InterfaceC6077s m24176a(AbstractC17521a abstractC17521a) {
        Intrinsics.checkNotNullParameter(abstractC17521a, "<this>");
        return new a(abstractC17521a);
    }
}
