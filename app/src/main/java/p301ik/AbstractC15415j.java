package p301ik;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p301ik.AbstractC15415j;
import p334ji.AbstractC17521a;

/* renamed from: ik.j */
/* loaded from: classes4.dex */
public abstract class AbstractC15415j {

    /* renamed from: ik.j$a */
    public static final class a implements InterfaceC15413h {

        /* renamed from: a */
        public final Function1 f45497a;

        public a(AbstractC17521a abstractC17521a) {
            this.f45497a = (Function1) abstractC17521a.m69321S(abstractC17521a.m69324V(abstractC17521a.m69320R(new Function1() { // from class: ik.i
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AbstractC15415j.a.m53520d((InterfaceC15413h) obj);
                }
            })));
        }

        /* renamed from: d */
        public static final Function1 m53520d(InterfaceC15413h it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.mo25267x1();
        }

        @Override // p301ik.InterfaceC15413h
        /* renamed from: x1 */
        public Function1 mo25267x1() {
            return this.f45497a;
        }
    }

    /* renamed from: a */
    public static final InterfaceC15413h m53518a(AbstractC17521a abstractC17521a) {
        Intrinsics.checkNotNullParameter(abstractC17521a, "<this>");
        return new a(abstractC17521a);
    }
}
