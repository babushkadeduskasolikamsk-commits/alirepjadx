package androidx.view;

import androidx.view.Lifecycle;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.InterfaceC18512v1;

/* renamed from: androidx.lifecycle.q */
/* loaded from: classes.dex */
public final class C2168q {

    /* renamed from: a */
    public final Lifecycle f7858a;

    /* renamed from: b */
    public final Lifecycle.State f7859b;

    /* renamed from: c */
    public final C2156k f7860c;

    /* renamed from: d */
    public final InterfaceC2172s f7861d;

    public C2168q(Lifecycle lifecycle, Lifecycle.State minState, C2156k dispatchQueue, final InterfaceC18512v1 parentJob) {
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(minState, "minState");
        Intrinsics.checkNotNullParameter(dispatchQueue, "dispatchQueue");
        Intrinsics.checkNotNullParameter(parentJob, "parentJob");
        this.f7858a = lifecycle;
        this.f7859b = minState;
        this.f7860c = dispatchQueue;
        InterfaceC2172s interfaceC2172s = new InterfaceC2172s() { // from class: androidx.lifecycle.p
            @Override // androidx.view.InterfaceC2172s
            /* renamed from: g */
            public final void mo1155g(InterfaceC2178v interfaceC2178v, Lifecycle.Event event) {
                C2168q.m10403c(this.f7856a, parentJob, interfaceC2178v, event);
            }
        };
        this.f7861d = interfaceC2172s;
        if (lifecycle.mo10258b() != Lifecycle.State.DESTROYED) {
            lifecycle.mo10257a(interfaceC2172s);
        } else {
            InterfaceC18512v1.a.m59396a(parentJob, null, 1, null);
            m10404b();
        }
    }

    /* renamed from: c */
    public static final void m10403c(C2168q this$0, InterfaceC18512v1 parentJob, InterfaceC2178v source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(parentJob, "$parentJob");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "<anonymous parameter 1>");
        if (source.mo1133U1().mo10258b() == Lifecycle.State.DESTROYED) {
            InterfaceC18512v1.a.m59396a(parentJob, null, 1, null);
            this$0.m10404b();
        } else if (source.mo1133U1().mo10258b().compareTo(this$0.f7859b) < 0) {
            this$0.f7860c.m10383h();
        } else {
            this$0.f7860c.m10384i();
        }
    }

    /* renamed from: b */
    public final void m10404b() {
        this.f7858a.mo10260d(this.f7861d);
        this.f7860c.m10382g();
    }
}
