package androidx.privacysandbox.ads.adservices.topics;

import p005a1.AbstractC0051k;

/* renamed from: androidx.privacysandbox.ads.adservices.topics.i */
/* loaded from: classes3.dex */
public final class C2519i {

    /* renamed from: a */
    public final long f8953a;

    /* renamed from: b */
    public final long f8954b;

    /* renamed from: c */
    public final int f8955c;

    public C2519i(long j11, long j12, int i11) {
        this.f8953a = j11;
        this.f8954b = j12;
        this.f8955c = i11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2519i)) {
            return false;
        }
        C2519i c2519i = (C2519i) obj;
        return this.f8953a == c2519i.f8953a && this.f8954b == c2519i.f8954b && this.f8955c == c2519i.f8955c;
    }

    public int hashCode() {
        return (((AbstractC0051k.m126a(this.f8953a) * 31) + AbstractC0051k.m126a(this.f8954b)) * 31) + this.f8955c;
    }

    public String toString() {
        return "Topic { " + ("TaxonomyVersion=" + this.f8953a + ", ModelVersion=" + this.f8954b + ", TopicCode=" + this.f8955c + " }");
    }
}
