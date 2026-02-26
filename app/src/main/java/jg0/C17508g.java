package jg0;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: jg0.g */
/* loaded from: classes6.dex */
public final class C17508g {

    /* renamed from: a */
    public final int f50583a;

    /* renamed from: b */
    public final String f50584b;

    public C17508g(int i11, String resultMessage) {
        Intrinsics.checkNotNullParameter(resultMessage, "resultMessage");
        this.f50583a = i11;
        this.f50584b = resultMessage;
    }

    /* renamed from: a */
    public final String m57213a() {
        return this.f50584b;
    }

    /* renamed from: b */
    public final int m57214b() {
        return this.f50583a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17508g)) {
            return false;
        }
        C17508g c17508g = (C17508g) obj;
        return this.f50583a == c17508g.f50583a && Intrinsics.areEqual(this.f50584b, c17508g.f50584b);
    }

    public int hashCode() {
        return (this.f50583a * 31) + this.f50584b.hashCode();
    }

    public String toString() {
        return "SmsRetrieverResult(resultStatus=" + this.f50583a + ", resultMessage=" + this.f50584b + ')';
    }
}
