package com.aliexpress.aer.login.p077ui;

import com.aliexpress.aer.login.p077ui.AbstractC7033u;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p334ji.AbstractC17521a;

/* renamed from: com.aliexpress.aer.login.ui.u */
/* loaded from: classes4.dex */
public abstract class AbstractC7033u {

    /* renamed from: com.aliexpress.aer.login.ui.u$a */
    public static final class a implements InterfaceC6673s {

        /* renamed from: a */
        public final Function0 f22164a;

        public a(AbstractC17521a abstractC17521a) {
            this.f22164a = (Function0) abstractC17521a.m69321S(abstractC17521a.m69323U(abstractC17521a.m69320R(new Function1() { // from class: com.aliexpress.aer.login.ui.t
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AbstractC7033u.a.m26837b((InterfaceC6673s) obj);
                }
            })));
        }

        /* renamed from: b */
        public static final Function0 m26837b(InterfaceC6673s it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.mo23412A0();
        }

        @Override // com.aliexpress.aer.login.p077ui.InterfaceC6673s
        /* renamed from: A0 */
        public Function0 mo23412A0() {
            return this.f22164a;
        }
    }

    /* renamed from: a */
    public static final InterfaceC6673s m26835a(AbstractC17521a abstractC17521a) {
        Intrinsics.checkNotNullParameter(abstractC17521a, "<this>");
        return new a(abstractC17521a);
    }
}
