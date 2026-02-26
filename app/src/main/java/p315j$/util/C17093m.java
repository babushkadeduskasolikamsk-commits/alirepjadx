package p315j$.util;

/* renamed from: j$.util.m */
/* loaded from: classes2.dex */
public final class C17093m {

    /* renamed from: c */
    public static final C17093m f49880c = new C17093m();

    /* renamed from: a */
    public final boolean f49881a;

    /* renamed from: b */
    public final int f49882b;

    public C17093m() {
        this.f49881a = false;
        this.f49882b = 0;
    }

    public C17093m(int i11) {
        this.f49881a = true;
        this.f49882b = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17093m)) {
            return false;
        }
        C17093m c17093m = (C17093m) obj;
        boolean z11 = c17093m.f49881a;
        boolean z12 = this.f49881a;
        return (z12 && z11) ? this.f49882b == c17093m.f49882b : z12 == z11;
    }

    public final int hashCode() {
        if (this.f49881a) {
            return this.f49882b;
        }
        return 0;
    }

    public final String toString() {
        if (this.f49881a) {
            return "OptionalInt[" + this.f49882b + "]";
        }
        return "OptionalInt.empty";
    }
}
