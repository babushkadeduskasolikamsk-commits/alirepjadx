package p030b2;

import androidx.camera.core.impl.utils.AbstractC1116o;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.C1610e;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import p254h1.AbstractC15002n;
import p315j$.util.Objects;
import p632u0.InterfaceC21967a;

/* renamed from: b2.l */
/* loaded from: classes3.dex */
public class C3263l {

    /* renamed from: a */
    public C1610e f11666a;

    /* renamed from: a */
    public static /* synthetic */ Object m14905a(C3263l c3263l, Object obj, CallbackToFutureAdapter.C1421a c1421a) {
        C1610e c1610e = c3263l.f11666a;
        if (c1610e != null) {
            CallbackToFutureAdapter.C1421a c1421a2 = (CallbackToFutureAdapter.C1421a) c1610e.f6275a;
            Objects.requireNonNull(c1421a2);
            c1421a2.m5633d();
        }
        c3263l.f11666a = new C1610e(c1421a, obj);
        return "PendingValue " + obj;
    }

    /* renamed from: b */
    public void m14906b(InterfaceC21967a interfaceC21967a) {
        AbstractC1116o.m4401a();
        C1610e c1610e = this.f11666a;
        if (c1610e != null) {
            InterfaceFutureC11769o interfaceFutureC11769o = (InterfaceFutureC11769o) interfaceC21967a.apply(c1610e.f6276b);
            CallbackToFutureAdapter.C1421a c1421a = (CallbackToFutureAdapter.C1421a) this.f11666a.f6275a;
            Objects.requireNonNull(c1421a);
            AbstractC15002n.m52424t(interfaceFutureC11769o, c1421a);
            this.f11666a = null;
        }
    }

    /* renamed from: c */
    public InterfaceFutureC11769o m14907c(final Object obj) {
        AbstractC1116o.m4401a();
        return CallbackToFutureAdapter.m5629a(new CallbackToFutureAdapter.InterfaceC1422b() { // from class: b2.k
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.InterfaceC1422b
            /* renamed from: a */
            public final Object mo2729a(CallbackToFutureAdapter.C1421a c1421a) {
                return C3263l.m14905a(this.f11660a, obj, c1421a);
            }
        });
    }
}
