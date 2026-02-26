package p662v;

/* renamed from: v.e */
/* loaded from: classes3.dex */
public class C22313e implements Comparable {

    /* renamed from: a */
    public String f66357a;

    /* renamed from: b */
    public int f66358b;

    public C22313e(String str, int i11) {
        this.f66357a = str;
        this.f66358b = i11;
    }

    public String getAppName() {
        return this.f66357a;
    }

    @Override // java.lang.Comparable
    public int compareTo(C22313e c22313e) {
        return c22313e.f66358b - this.f66358b;
    }
}
