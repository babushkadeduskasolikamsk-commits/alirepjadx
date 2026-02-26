package kd0;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: kd0.a */
/* loaded from: classes6.dex */
public final class C17742a {

    /* renamed from: a */
    public final String f52618a;

    /* renamed from: b */
    public final String f52619b;

    public C17742a(String name, String value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        this.f52618a = name;
        this.f52619b = value;
    }

    /* renamed from: a */
    public final String m57752a() {
        return this.f52618a;
    }

    /* renamed from: b */
    public final String m57753b() {
        return this.f52619b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17742a)) {
            return false;
        }
        C17742a c17742a = (C17742a) obj;
        return Intrinsics.areEqual(this.f52618a, c17742a.f52618a) && Intrinsics.areEqual(this.f52619b, c17742a.f52619b);
    }

    public int hashCode() {
        return (this.f52618a.hashCode() * 31) + this.f52619b.hashCode();
    }

    public String toString() {
        return "Label(name=" + this.f52618a + ", value=" + this.f52619b + ")";
    }
}
