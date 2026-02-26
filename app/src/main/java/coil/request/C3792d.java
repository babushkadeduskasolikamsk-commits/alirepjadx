package coil.request;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: coil.request.d */
/* loaded from: classes3.dex */
public final class C3792d extends AbstractC3796h {

    /* renamed from: a */
    public final Drawable f12966a;

    /* renamed from: b */
    public final C3795g f12967b;

    /* renamed from: c */
    public final Throwable f12968c;

    public C3792d(Drawable drawable, C3795g c3795g, Throwable th2) {
        super(null);
        this.f12966a = drawable;
        this.f12967b = c3795g;
        this.f12968c = th2;
    }

    @Override // coil.request.AbstractC3796h
    /* renamed from: a */
    public Drawable mo16384a() {
        return this.f12966a;
    }

    @Override // coil.request.AbstractC3796h
    /* renamed from: b */
    public C3795g mo16385b() {
        return this.f12967b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3792d)) {
            return false;
        }
        C3792d c3792d = (C3792d) obj;
        return Intrinsics.areEqual(mo16384a(), c3792d.mo16384a()) && Intrinsics.areEqual(mo16385b(), c3792d.mo16385b()) && Intrinsics.areEqual(this.f12968c, c3792d.f12968c);
    }

    public int hashCode() {
        Drawable drawableMo16384a = mo16384a();
        return ((((drawableMo16384a != null ? drawableMo16384a.hashCode() : 0) * 31) + mo16385b().hashCode()) * 31) + this.f12968c.hashCode();
    }
}
