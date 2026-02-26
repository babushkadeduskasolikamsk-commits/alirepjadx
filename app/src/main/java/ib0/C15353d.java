package ib0;

/* renamed from: ib0.d */
/* loaded from: classes6.dex */
public class C15353d {

    /* renamed from: a */
    public String f45422a;

    /* renamed from: b */
    public long f45423b;

    /* renamed from: c */
    public long f45424c;

    public C15353d(String str, long j11, long j12) {
        this.f45422a = str;
        this.f45423b = j11;
        this.f45424c = j12;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(64);
        sb2.append("LockedEntity [key=");
        sb2.append(this.f45422a);
        sb2.append(", lockStartTime=");
        sb2.append(this.f45423b);
        sb2.append(", lockInterval=");
        sb2.append(this.f45424c);
        sb2.append("]");
        return sb2.toString();
    }
}
