package p268hf;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: hf.b */
/* loaded from: classes4.dex */
public final class C15114b implements Comparable {

    /* renamed from: a */
    public final String f44735a;

    /* renamed from: b */
    public final InterfaceC15115c f44736b;

    /* renamed from: c */
    public final float f44737c;

    /* renamed from: d */
    public final float f44738d;

    /* renamed from: e */
    public final float f44739e;

    /* renamed from: f */
    public final int f44740f;

    public C15114b(String screenId, InterfaceC15115c screenStatus, float f11, float f12, float f13, int i11) {
        Intrinsics.checkNotNullParameter(screenId, "screenId");
        Intrinsics.checkNotNullParameter(screenStatus, "screenStatus");
        this.f44735a = screenId;
        this.f44736b = screenStatus;
        this.f44737c = f11;
        this.f44738d = f12;
        this.f44739e = f13;
        this.f44740f = i11;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C15114b other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return (int) ((this.f44739e * 100.0f) - (other.f44739e * 100.0f));
    }

    /* renamed from: b */
    public final String m52837b(C15114b other) {
        Intrinsics.checkNotNullParameter(other, "other");
        float f11 = this.f44739e - other.f44739e;
        String strM52838c = m52838c(this.f44740f - other.f44740f);
        return "History|" + this.f44735a + " consumed " + f11 + " mb during its operation (" + strM52838c + " device RAM)";
    }

    /* renamed from: c */
    public final String m52838c(int i11) {
        if (i11 == 0) {
            return "< 1%";
        }
        return "~ " + i11 + "%";
    }

    public String toString() {
        return this.f44735a + " - " + this.f44736b.getTitle() + ": heapFreeSize = " + this.f44738d + ", max = " + this.f44737c + " (" + this.f44740f + "%)";
    }
}
