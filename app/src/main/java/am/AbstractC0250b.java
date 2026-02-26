package am;

import am.AbstractC0250b;
import ck.AbstractC3706a;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p820zl.InterfaceC23426b;

/* renamed from: am.b */
/* loaded from: classes4.dex */
public abstract class AbstractC0250b extends AbstractC3706a {

    /* renamed from: am.b$a */
    public abstract class a implements InterfaceC23426b {

        /* renamed from: a */
        public final Function1 f608a;

        public a() {
            this.f608a = (Function1) AbstractC0250b.this.m69321S(AbstractC0250b.this.m69324V(AbstractC0250b.this.m69320R(new Function1() { // from class: am.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AbstractC0250b.a.m797b((InterfaceC23426b) obj);
                }
            })));
        }

        /* renamed from: b */
        public static final Function1 m797b(InterfaceC23426b it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getExecuteNavigation();
        }

        @Override // p820zl.InterfaceC23426b
        public Function1 getExecuteNavigation() {
            return this.f608a;
        }
    }
}
