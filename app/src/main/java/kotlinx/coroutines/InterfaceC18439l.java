package kotlinx.coroutines;

import kotlin.jvm.functions.Function1;

/* renamed from: kotlinx.coroutines.l */
/* loaded from: classes3.dex */
public interface InterfaceC18439l extends InterfaceC18379g2 {

    /* renamed from: kotlinx.coroutines.l$a */
    /* loaded from: classes6.dex */
    public static final class a implements InterfaceC18439l {

        /* renamed from: a */
        public final Function1 f53662a;

        public a(Function1 function1) {
            this.f53662a = function1;
        }

        @Override // kotlinx.coroutines.InterfaceC18439l
        /* renamed from: c */
        public void mo58328c(Throwable th2) {
            this.f53662a.invoke(th2);
        }

        public String toString() {
            return "CancelHandler.UserSupplied[" + AbstractC18456p0.m59194a(this.f53662a) + '@' + AbstractC18456p0.m59195b(this) + ']';
        }
    }

    /* renamed from: c */
    void mo58328c(Throwable th2);
}
