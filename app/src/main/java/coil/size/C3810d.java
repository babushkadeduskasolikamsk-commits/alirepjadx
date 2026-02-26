package coil.size;

import android.content.Context;
import android.util.DisplayMetrics;
import coil.size.AbstractC3809c;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: coil.size.d */
/* loaded from: classes3.dex */
public final class C3810d implements InterfaceC3814h {

    /* renamed from: a */
    public final Context f13093a;

    public C3810d(Context context) {
        this.f13093a = context;
    }

    @Override // coil.size.InterfaceC3814h
    /* renamed from: b */
    public Object mo16487b(Continuation continuation) {
        DisplayMetrics displayMetrics = this.f13093a.getResources().getDisplayMetrics();
        AbstractC3809c.a aVarM16485a = AbstractC3807a.m16485a(Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels));
        return new C3813g(aVarM16485a, aVarM16485a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3810d) && Intrinsics.areEqual(this.f13093a, ((C3810d) obj).f13093a);
    }

    public int hashCode() {
        return this.f13093a.hashCode();
    }
}
