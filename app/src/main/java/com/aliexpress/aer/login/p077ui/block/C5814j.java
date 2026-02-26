package com.aliexpress.aer.login.p077ui.block;

import com.aliexpress.aer.login.p077ui.AbstractC6527r;
import com.aliexpress.aer.login.p077ui.AbstractC7033u;
import com.aliexpress.aer.login.p077ui.InterfaceC6457p;
import com.aliexpress.aer.login.p077ui.InterfaceC6673s;
import com.aliexpress.aer.login.p077ui.block.C5814j;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p301ik.InterfaceC15406a;
import p334ji.AbstractC17521a;

/* renamed from: com.aliexpress.aer.login.ui.block.j */
/* loaded from: classes4.dex */
public final class C5814j extends AbstractC17521a {

    /* renamed from: i */
    public final InterfaceC5811g f19885i = new a(this);

    /* renamed from: j */
    public String f19886j;

    /* renamed from: com.aliexpress.aer.login.ui.block.j$a */
    public static final class a implements InterfaceC5811g, InterfaceC6673s, InterfaceC6457p {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6673s f19887a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC6457p f19888b;

        /* renamed from: c */
        public final Function0 f19889c;

        public a(C5814j c5814j) {
            this.f19887a = AbstractC7033u.m26835a(c5814j);
            this.f19888b = AbstractC6527r.m25380a(c5814j);
            this.f19889c = (Function0) c5814j.m69321S(c5814j.m69323U(c5814j.m69320R(new Function1() { // from class: com.aliexpress.aer.login.ui.block.i
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C5814j.a.m23411h((InterfaceC5811g) obj);
                }
            })));
        }

        /* renamed from: h */
        public static final Function0 m23411h(InterfaceC5811g it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.mo23391H1();
        }

        @Override // com.aliexpress.aer.login.p077ui.InterfaceC6673s
        /* renamed from: A0 */
        public Function0 mo23412A0() {
            return this.f19887a.mo23412A0();
        }

        @Override // com.aliexpress.aer.login.p077ui.block.InterfaceC5811g
        /* renamed from: H1 */
        public Function0 mo23391H1() {
            return this.f19889c;
        }

        @Override // com.aliexpress.aer.login.p077ui.InterfaceC6457p
        public Function1 getExecuteNavigation() {
            return this.f19888b.getExecuteNavigation();
        }
    }

    /* renamed from: f0 */
    public static final Unit m23406f0(C5814j c5814j, InterfaceC15406a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String str = c5814j.f19886j;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("restoreUrl");
            str = null;
        }
        it.mo53493k(str);
        return Unit.INSTANCE;
    }

    @Override // summer.InterfaceC21632g
    /* renamed from: c0, reason: merged with bridge method [inline-methods] */
    public InterfaceC5811g mo19562h() {
        return this.f19885i;
    }

    /* renamed from: d0 */
    public final void m23408d0(String restoreUrl) {
        Intrinsics.checkNotNullParameter(restoreUrl, "restoreUrl");
        this.f19886j = restoreUrl;
    }

    /* renamed from: e0 */
    public final void m23409e0() {
        mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.block.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C5814j.m23406f0(this.f19884a, (InterfaceC15406a) obj);
            }
        });
        mo19562h().mo23412A0().invoke();
    }
}
