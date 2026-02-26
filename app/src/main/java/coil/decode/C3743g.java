package coil.decode;

import android.graphics.drawable.Drawable;
import androidx.paging.AbstractC2394o;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: coil.decode.g */
/* loaded from: classes3.dex */
public final class C3743g {

    /* renamed from: a */
    public final Drawable f12761a;

    /* renamed from: b */
    public final boolean f12762b;

    public C3743g(Drawable drawable, boolean z11) {
        this.f12761a = drawable;
        this.f12762b = z11;
    }

    /* renamed from: a */
    public final Drawable m16150a() {
        return this.f12761a;
    }

    /* renamed from: b */
    public final boolean m16151b() {
        return this.f12762b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3743g)) {
            return false;
        }
        C3743g c3743g = (C3743g) obj;
        return Intrinsics.areEqual(this.f12761a, c3743g.f12761a) && this.f12762b == c3743g.f12762b;
    }

    public int hashCode() {
        return (this.f12761a.hashCode() * 31) + AbstractC2394o.m11299a(this.f12762b);
    }
}
