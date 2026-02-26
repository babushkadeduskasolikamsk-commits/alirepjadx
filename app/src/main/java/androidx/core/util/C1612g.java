package androidx.core.util;

/* renamed from: androidx.core.util.g */
/* loaded from: classes.dex */
public class C1612g implements InterfaceC1611f {

    /* renamed from: a */
    public final Object[] f6277a;

    /* renamed from: b */
    public int f6278b;

    public C1612g(int i11) {
        if (i11 <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.f6277a = new Object[i11];
    }

    @Override // androidx.core.util.InterfaceC1611f
    /* renamed from: a */
    public boolean mo7159a(Object obj) {
        if (m7161c(obj)) {
            throw new IllegalStateException("Already in the pool!");
        }
        int i11 = this.f6278b;
        Object[] objArr = this.f6277a;
        if (i11 >= objArr.length) {
            return false;
        }
        objArr[i11] = obj;
        this.f6278b = i11 + 1;
        return true;
    }

    @Override // androidx.core.util.InterfaceC1611f
    /* renamed from: b */
    public Object mo7160b() {
        int i11 = this.f6278b;
        if (i11 <= 0) {
            return null;
        }
        int i12 = i11 - 1;
        Object[] objArr = this.f6277a;
        Object obj = objArr[i12];
        objArr[i12] = null;
        this.f6278b = i11 - 1;
        return obj;
    }

    /* renamed from: c */
    public final boolean m7161c(Object obj) {
        for (int i11 = 0; i11 < this.f6278b; i11++) {
            if (this.f6277a[i11] == obj) {
                return true;
            }
        }
        return false;
    }
}
