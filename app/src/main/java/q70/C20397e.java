package q70;

import android.util.Log;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18450n2;
import kotlinx.coroutines.AbstractC18452o0;
import kotlinx.coroutines.InterfaceC18432j0;
import kotlinx.coroutines.InterfaceC18448n0;

/* renamed from: q70.e */
/* loaded from: classes4.dex */
public final class C20397e implements InterfaceC20394b {

    /* renamed from: a */
    public final InterfaceC20393a f60055a;

    /* renamed from: q70.e$a */
    public static final class a extends AbstractCoroutineContextElement implements InterfaceC18432j0 {
        public a(InterfaceC18432j0.a aVar) {
            super(aVar);
        }

        @Override // kotlinx.coroutines.InterfaceC18432j0
        /* renamed from: N */
        public void mo16075N(CoroutineContext coroutineContext, Throwable th2) {
            Log.e("appScope", "exception: " + th2);
        }
    }

    public C20397e(InterfaceC20393a dispatchers) {
        Intrinsics.checkNotNullParameter(dispatchers, "dispatchers");
        this.f60055a = dispatchers;
    }

    @Override // q70.InterfaceC20394b
    /* renamed from: a */
    public InterfaceC18448n0 mo65289a() {
        return AbstractC18452o0.m59180a(this.f60055a.getDefault().plus(AbstractC18450n2.m59144b(null, 1, null)).plus(new a(InterfaceC18432j0.f53654l0)));
    }
}
