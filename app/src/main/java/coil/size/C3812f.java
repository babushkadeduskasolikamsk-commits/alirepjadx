package coil.size;

import android.view.View;
import androidx.paging.AbstractC2394o;
import coil.size.ViewSizeResolver;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: coil.size.f */
/* loaded from: classes3.dex */
public final class C3812f implements ViewSizeResolver {

    /* renamed from: a */
    public final View f13095a;

    /* renamed from: b */
    public final boolean f13096b;

    public C3812f(View view, boolean z11) {
        this.f13095a = view;
        this.f13096b = z11;
    }

    @Override // coil.size.ViewSizeResolver
    /* renamed from: a */
    public boolean mo16476a() {
        return this.f13096b;
    }

    @Override // coil.size.InterfaceC3814h
    /* renamed from: b */
    public Object mo16487b(Continuation continuation) {
        return ViewSizeResolver.DefaultImpls.m16484h(this, continuation);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3812f)) {
            return false;
        }
        C3812f c3812f = (C3812f) obj;
        return Intrinsics.areEqual(getView(), c3812f.getView()) && mo16476a() == c3812f.mo16476a();
    }

    @Override // coil.size.ViewSizeResolver
    public View getView() {
        return this.f13095a;
    }

    public int hashCode() {
        return (getView().hashCode() * 31) + AbstractC2394o.m11299a(mo16476a());
    }
}
