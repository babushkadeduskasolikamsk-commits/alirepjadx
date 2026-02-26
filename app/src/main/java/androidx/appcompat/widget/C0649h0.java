package androidx.appcompat.widget;

/* renamed from: androidx.appcompat.widget.h0 */
/* loaded from: classes3.dex */
public class C0649h0 {

    /* renamed from: a */
    public int f2367a = 0;

    /* renamed from: b */
    public int f2368b = 0;

    /* renamed from: c */
    public int f2369c = Integer.MIN_VALUE;

    /* renamed from: d */
    public int f2370d = Integer.MIN_VALUE;

    /* renamed from: e */
    public int f2371e = 0;

    /* renamed from: f */
    public int f2372f = 0;

    /* renamed from: g */
    public boolean f2373g = false;

    /* renamed from: h */
    public boolean f2374h = false;

    /* renamed from: a */
    public int m2270a() {
        return this.f2373g ? this.f2367a : this.f2368b;
    }

    /* renamed from: b */
    public int m2271b() {
        return this.f2367a;
    }

    /* renamed from: c */
    public int m2272c() {
        return this.f2368b;
    }

    /* renamed from: d */
    public int m2273d() {
        return this.f2373g ? this.f2368b : this.f2367a;
    }

    /* renamed from: e */
    public void m2274e(int i11, int i12) {
        this.f2374h = false;
        if (i11 != Integer.MIN_VALUE) {
            this.f2371e = i11;
            this.f2367a = i11;
        }
        if (i12 != Integer.MIN_VALUE) {
            this.f2372f = i12;
            this.f2368b = i12;
        }
    }

    /* renamed from: f */
    public void m2275f(boolean z11) {
        if (z11 == this.f2373g) {
            return;
        }
        this.f2373g = z11;
        if (!this.f2374h) {
            this.f2367a = this.f2371e;
            this.f2368b = this.f2372f;
            return;
        }
        if (z11) {
            int i11 = this.f2370d;
            if (i11 == Integer.MIN_VALUE) {
                i11 = this.f2371e;
            }
            this.f2367a = i11;
            int i12 = this.f2369c;
            if (i12 == Integer.MIN_VALUE) {
                i12 = this.f2372f;
            }
            this.f2368b = i12;
            return;
        }
        int i13 = this.f2369c;
        if (i13 == Integer.MIN_VALUE) {
            i13 = this.f2371e;
        }
        this.f2367a = i13;
        int i14 = this.f2370d;
        if (i14 == Integer.MIN_VALUE) {
            i14 = this.f2372f;
        }
        this.f2368b = i14;
    }

    /* renamed from: g */
    public void m2276g(int i11, int i12) {
        this.f2369c = i11;
        this.f2370d = i12;
        this.f2374h = true;
        if (this.f2373g) {
            if (i12 != Integer.MIN_VALUE) {
                this.f2367a = i12;
            }
            if (i11 != Integer.MIN_VALUE) {
                this.f2368b = i11;
                return;
            }
            return;
        }
        if (i11 != Integer.MIN_VALUE) {
            this.f2367a = i11;
        }
        if (i12 != Integer.MIN_VALUE) {
            this.f2368b = i12;
        }
    }
}
