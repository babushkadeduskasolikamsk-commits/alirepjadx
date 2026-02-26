package androidx.recyclerview.widget;

/* renamed from: androidx.recyclerview.widget.e */
/* loaded from: classes3.dex */
public class C2598e implements InterfaceC2609p {

    /* renamed from: a */
    public final InterfaceC2609p f9357a;

    /* renamed from: b */
    public int f9358b = 0;

    /* renamed from: c */
    public int f9359c = -1;

    /* renamed from: d */
    public int f9360d = -1;

    /* renamed from: e */
    public Object f9361e = null;

    public C2598e(InterfaceC2609p interfaceC2609p) {
        this.f9357a = interfaceC2609p;
    }

    @Override // androidx.recyclerview.widget.InterfaceC2609p
    /* renamed from: a */
    public void mo11350a(int i11, int i12) {
        int i13;
        if (this.f9358b == 1 && i11 >= (i13 = this.f9359c)) {
            int i14 = this.f9360d;
            if (i11 <= i13 + i14) {
                this.f9360d = i14 + i12;
                this.f9359c = Math.min(i11, i13);
                return;
            }
        }
        m12280e();
        this.f9359c = i11;
        this.f9360d = i12;
        this.f9358b = 1;
    }

    @Override // androidx.recyclerview.widget.InterfaceC2609p
    /* renamed from: b */
    public void mo11351b(int i11, int i12) {
        int i13;
        if (this.f9358b == 2 && (i13 = this.f9359c) >= i11 && i13 <= i11 + i12) {
            this.f9360d += i12;
            this.f9359c = i11;
        } else {
            m12280e();
            this.f9359c = i11;
            this.f9360d = i12;
            this.f9358b = 2;
        }
    }

    @Override // androidx.recyclerview.widget.InterfaceC2609p
    /* renamed from: c */
    public void mo11352c(int i11, int i12, Object obj) {
        int i13;
        if (this.f9358b == 3) {
            int i14 = this.f9359c;
            int i15 = this.f9360d;
            if (i11 <= i14 + i15 && (i13 = i11 + i12) >= i14 && this.f9361e == obj) {
                this.f9359c = Math.min(i11, i14);
                this.f9360d = Math.max(i15 + i14, i13) - this.f9359c;
                return;
            }
        }
        m12280e();
        this.f9359c = i11;
        this.f9360d = i12;
        this.f9361e = obj;
        this.f9358b = 3;
    }

    @Override // androidx.recyclerview.widget.InterfaceC2609p
    /* renamed from: d */
    public void mo11353d(int i11, int i12) {
        m12280e();
        this.f9357a.mo11353d(i11, i12);
    }

    /* renamed from: e */
    public void m12280e() {
        int i11 = this.f9358b;
        if (i11 == 0) {
            return;
        }
        if (i11 == 1) {
            this.f9357a.mo11350a(this.f9359c, this.f9360d);
        } else if (i11 == 2) {
            this.f9357a.mo11351b(this.f9359c, this.f9360d);
        } else if (i11 == 3) {
            this.f9357a.mo11352c(this.f9359c, this.f9360d, this.f9361e);
        }
        this.f9361e = null;
        this.f9358b = 0;
    }
}
