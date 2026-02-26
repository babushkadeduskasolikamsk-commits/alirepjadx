package p667v4;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: v4.m */
/* loaded from: classes.dex */
public final class C22379m {

    /* renamed from: a */
    public final String f66459a;

    /* renamed from: b */
    public final int f66460b;

    public C22379m(String workSpecId, int i11) {
        Intrinsics.checkNotNullParameter(workSpecId, "workSpecId");
        this.f66459a = workSpecId;
        this.f66460b = i11;
    }

    /* renamed from: a */
    public final int m71323a() {
        return this.f66460b;
    }

    /* renamed from: b */
    public final String m71324b() {
        return this.f66459a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22379m)) {
            return false;
        }
        C22379m c22379m = (C22379m) obj;
        return Intrinsics.areEqual(this.f66459a, c22379m.f66459a) && this.f66460b == c22379m.f66460b;
    }

    public int hashCode() {
        return (this.f66459a.hashCode() * 31) + this.f66460b;
    }

    public String toString() {
        return "WorkGenerationalId(workSpecId=" + this.f66459a + ", generation=" + this.f66460b + ')';
    }
}
