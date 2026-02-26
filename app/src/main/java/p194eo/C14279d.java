package p194eo;

import androidx.paging.AbstractC2394o;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: eo.d */
/* loaded from: classes4.dex */
public final class C14279d {

    /* renamed from: a */
    public final boolean f42189a;

    public C14279d(boolean z11) {
        this.f42189a = z11;
    }

    /* renamed from: a */
    public final boolean m50414a() {
        return this.f42189a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C14279d) && this.f42189a == ((C14279d) obj).f42189a;
    }

    public int hashCode() {
        return AbstractC2394o.m11299a(this.f42189a);
    }

    public String toString() {
        return "LoadingIndicatorState(isVisible=" + this.f42189a + ")";
    }

    public /* synthetic */ C14279d(boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? false : z11);
    }
}
