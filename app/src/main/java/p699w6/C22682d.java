package p699w6;

/* renamed from: w6.d */
/* loaded from: classes3.dex */
public class C22682d {

    /* renamed from: a */
    public float f67445a;

    /* renamed from: b */
    public float f67446b;

    public C22682d(float f11, float f12) {
        this.f67445a = f11;
        this.f67446b = f12;
    }

    /* renamed from: a */
    public boolean m72256a(float f11, float f12) {
        return this.f67445a == f11 && this.f67446b == f12;
    }

    /* renamed from: b */
    public float m72257b() {
        return this.f67445a;
    }

    /* renamed from: c */
    public float m72258c() {
        return this.f67446b;
    }

    /* renamed from: d */
    public void m72259d(float f11, float f12) {
        this.f67445a = f11;
        this.f67446b = f12;
    }

    public String toString() {
        return m72257b() + "x" + m72258c();
    }

    public C22682d() {
        this(1.0f, 1.0f);
    }
}
