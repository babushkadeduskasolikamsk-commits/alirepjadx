package p669v6;

/* renamed from: v6.h */
/* loaded from: classes3.dex */
public class C22415h {

    /* renamed from: a */
    public float f66610a;

    /* renamed from: b */
    public int f66611b;

    /* renamed from: a */
    public void m71507a(float f11) {
        float f12 = this.f66610a + f11;
        this.f66610a = f12;
        int i11 = this.f66611b + 1;
        this.f66611b = i11;
        if (i11 == Integer.MAX_VALUE) {
            this.f66610a = f12 / 2.0f;
            this.f66611b = i11 / 2;
        }
    }
}
