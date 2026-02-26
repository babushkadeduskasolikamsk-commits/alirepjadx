package ad0;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: ad0.b */
/* loaded from: classes6.dex */
public final class C0182b {

    /* renamed from: a */
    public final String f449a;

    /* renamed from: b */
    public final String f450b;

    public C0182b(String path, String title) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(title, "title");
        this.f449a = path;
        this.f450b = title;
    }

    /* renamed from: a */
    public final String m604a() {
        return this.f449a;
    }

    /* renamed from: b */
    public final String m605b() {
        return this.f450b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0182b)) {
            return false;
        }
        C0182b c0182b = (C0182b) obj;
        return Intrinsics.areEqual(this.f449a, c0182b.f449a) && Intrinsics.areEqual(this.f450b, c0182b.f450b);
    }

    public int hashCode() {
        return (this.f449a.hashCode() * 31) + this.f450b.hashCode();
    }

    public String toString() {
        return "ModalParams(path=" + this.f449a + ", title=" + this.f450b + ")";
    }
}
