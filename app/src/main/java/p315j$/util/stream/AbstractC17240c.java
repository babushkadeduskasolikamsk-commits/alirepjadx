package p315j$.util.stream;

/* renamed from: j$.util.stream.c */
/* loaded from: classes2.dex */
public abstract class AbstractC17240c {

    /* renamed from: a */
    public final int f50139a;

    /* renamed from: b */
    public int f50140b;

    /* renamed from: c */
    public int f50141c;

    /* renamed from: d */
    public long[] f50142d;

    public abstract void clear();

    public AbstractC17240c() {
        this.f50139a = 4;
    }

    public AbstractC17240c(int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException("Illegal Capacity: " + i11);
        }
        this.f50139a = Math.max(4, 32 - Integer.numberOfLeadingZeros(i11 - 1));
    }

    public final long count() {
        int i11 = this.f50141c;
        if (i11 == 0) {
            return this.f50140b;
        }
        return this.f50142d[i11] + this.f50140b;
    }
}
