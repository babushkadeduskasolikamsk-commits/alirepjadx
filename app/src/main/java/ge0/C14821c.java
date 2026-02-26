package ge0;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: ge0.c */
/* loaded from: classes6.dex */
public final class C14821c extends AbstractC14822d {

    /* renamed from: a */
    public final Integer f43804a;

    /* renamed from: b */
    public final String f43805b;

    public C14821c(Integer num, String str) {
        super(null);
        this.f43804a = num;
        this.f43805b = str;
    }

    /* renamed from: a */
    public final String m52021a() {
        return this.f43805b;
    }

    /* renamed from: b */
    public final Integer m52022b() {
        return this.f43804a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14821c)) {
            return false;
        }
        C14821c c14821c = (C14821c) obj;
        return Intrinsics.areEqual(this.f43804a, c14821c.f43804a) && Intrinsics.areEqual(this.f43805b, c14821c.f43805b);
    }

    public int hashCode() {
        Integer num = this.f43804a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.f43805b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "TemplateLoadingError(responseCode=" + this.f43804a + ", errorMessage=" + this.f43805b + ")";
    }
}
