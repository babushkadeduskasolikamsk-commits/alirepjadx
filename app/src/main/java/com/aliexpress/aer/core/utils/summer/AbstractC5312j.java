package com.aliexpress.aer.core.utils.summer;

import ck.AbstractC3706a;
import com.aliexpress.aer.core.utils.summer.AbstractC5312j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.core.utils.summer.j */
/* loaded from: classes4.dex */
public abstract class AbstractC5312j {

    /* renamed from: com.aliexpress.aer.core.utils.summer.j$a */
    public static final class a implements InterfaceC5310h {

        /* renamed from: a */
        public final Function1 f18376a;

        public a(AbstractC3706a abstractC3706a) {
            this.f18376a = (Function1) abstractC3706a.m69321S(abstractC3706a.m69324V(abstractC3706a.m69320R(new Function1() { // from class: com.aliexpress.aer.core.utils.summer.i
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AbstractC5312j.a.m21606e((InterfaceC5310h) obj);
                }
            })));
        }

        /* renamed from: e */
        public static final Function1 m21606e(InterfaceC5310h it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getExecuteNavigation();
        }

        @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5310h
        public Function1 getExecuteNavigation() {
            return this.f18376a;
        }
    }

    /* renamed from: a */
    public static final InterfaceC5310h m21604a(AbstractC3706a abstractC3706a) {
        Intrinsics.checkNotNullParameter(abstractC3706a, "<this>");
        return new a(abstractC3706a);
    }
}
