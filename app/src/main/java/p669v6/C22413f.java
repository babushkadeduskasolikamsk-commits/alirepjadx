package p669v6;

import androidx.core.os.AbstractC1597o;

/* renamed from: v6.f */
/* loaded from: classes3.dex */
public class C22413f {

    /* renamed from: a */
    public final String[] f66595a = new String[5];

    /* renamed from: b */
    public final long[] f66596b = new long[5];

    /* renamed from: c */
    public int f66597c = 0;

    /* renamed from: d */
    public int f66598d = 0;

    /* renamed from: a */
    public void m71480a(String str) {
        int i11 = this.f66597c;
        if (i11 == 5) {
            this.f66598d++;
            return;
        }
        this.f66595a[i11] = str;
        this.f66596b[i11] = System.nanoTime();
        AbstractC1597o.m7098a(str);
        this.f66597c++;
    }

    /* renamed from: b */
    public float m71481b(String str) {
        int i11 = this.f66598d;
        if (i11 > 0) {
            this.f66598d = i11 - 1;
            return 0.0f;
        }
        int i12 = this.f66597c - 1;
        this.f66597c = i12;
        if (i12 == -1) {
            throw new IllegalStateException("Can't end trace section. There are none.");
        }
        if (str.equals(this.f66595a[i12])) {
            AbstractC1597o.m7099b();
            return (System.nanoTime() - this.f66596b[this.f66597c]) / 1000000.0f;
        }
        throw new IllegalStateException("Unbalanced trace call " + str + ". Expected " + this.f66595a[this.f66597c] + ".");
    }
}
