package androidx.view;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.AbstractC18452o0;
import kotlinx.coroutines.C18527z0;
import kotlinx.coroutines.InterfaceC18193b1;

/* loaded from: classes3.dex */
public final class EmittedSource implements InterfaceC18193b1 {

    /* renamed from: a */
    public final LiveData f7723a;

    /* renamed from: b */
    public final AbstractC2137a0 f7724b;

    /* renamed from: c */
    public boolean f7725c;

    public EmittedSource(LiveData source, AbstractC2137a0 mediator) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(mediator, "mediator");
        this.f7723a = source;
        this.f7724b = mediator;
    }

    @Override // kotlinx.coroutines.InterfaceC18193b1
    /* renamed from: a */
    public void mo8036a() {
        AbstractC18431j.m59116d(AbstractC18452o0.m59180a(C18527z0.m59438c().mo57683w0()), null, null, new EmittedSource$dispose$1(this, null), 3, null);
    }

    /* renamed from: d */
    public final void m10250d() {
        if (this.f7725c) {
            return;
        }
        this.f7724b.m10317q(this.f7723a);
        this.f7725c = true;
    }
}
