package p667v4;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: v4.i */
/* loaded from: classes.dex */
public final class C22375i {

    /* renamed from: a */
    public final String f66449a;

    /* renamed from: b */
    public final int f66450b;

    /* renamed from: c */
    public final int f66451c;

    public C22375i(String workSpecId, int i11, int i12) {
        Intrinsics.checkNotNullParameter(workSpecId, "workSpecId");
        this.f66449a = workSpecId;
        this.f66450b = i11;
        this.f66451c = i12;
    }

    /* renamed from: a */
    public final int m71310a() {
        return this.f66450b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22375i)) {
            return false;
        }
        C22375i c22375i = (C22375i) obj;
        return Intrinsics.areEqual(this.f66449a, c22375i.f66449a) && this.f66450b == c22375i.f66450b && this.f66451c == c22375i.f66451c;
    }

    public int hashCode() {
        return (((this.f66449a.hashCode() * 31) + this.f66450b) * 31) + this.f66451c;
    }

    public String toString() {
        return "SystemIdInfo(workSpecId=" + this.f66449a + ", generation=" + this.f66450b + ", systemId=" + this.f66451c + ')';
    }
}
