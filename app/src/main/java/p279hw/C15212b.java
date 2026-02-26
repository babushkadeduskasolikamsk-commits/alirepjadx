package p279hw;

import androidx.paging.AbstractC2394o;

/* renamed from: hw.b */
/* loaded from: classes4.dex */
public final class C15212b {

    /* renamed from: a */
    public final int f45043a;

    /* renamed from: b */
    public final int f45044b;

    /* renamed from: c */
    public final boolean f45045c;

    public C15212b(int i11, int i12, boolean z11) {
        this.f45043a = i11;
        this.f45044b = i12;
        this.f45045c = z11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C15212b)) {
            return false;
        }
        C15212b c15212b = (C15212b) obj;
        return this.f45043a == c15212b.f45043a && this.f45044b == c15212b.f45044b && this.f45045c == c15212b.f45045c;
    }

    public int hashCode() {
        return (((this.f45043a * 31) + this.f45044b) * 31) + AbstractC2394o.m11299a(this.f45045c);
    }

    public String toString() {
        return "ImageDownloadPerformanceMetrics(downloadedHeight=" + this.f45043a + ", downloadedWidth=" + this.f45044b + ", isFromCache=" + this.f45045c + ")";
    }
}
