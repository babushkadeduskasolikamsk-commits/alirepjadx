package p286i2;

/* renamed from: i2.d */
/* loaded from: classes.dex */
public class C15294d implements InterfaceC15293c {

    /* renamed from: a */
    public final Object[] f45235a;

    /* renamed from: b */
    public int f45236b;

    public C15294d(int i11) {
        if (i11 <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.f45235a = new Object[i11];
    }

    @Override // p286i2.InterfaceC15293c
    /* renamed from: a */
    public boolean mo53206a(Object obj) {
        int i11 = this.f45236b;
        Object[] objArr = this.f45235a;
        if (i11 >= objArr.length) {
            return false;
        }
        objArr[i11] = obj;
        this.f45236b = i11 + 1;
        return true;
    }

    @Override // p286i2.InterfaceC15293c
    /* renamed from: b */
    public Object mo53207b() {
        int i11 = this.f45236b;
        if (i11 <= 0) {
            return null;
        }
        int i12 = i11 - 1;
        Object[] objArr = this.f45235a;
        Object obj = objArr[i12];
        objArr[i12] = null;
        this.f45236b = i11 - 1;
        return obj;
    }

    @Override // p286i2.InterfaceC15293c
    /* renamed from: c */
    public void mo53208c(Object[] objArr, int i11) {
        if (i11 > objArr.length) {
            i11 = objArr.length;
        }
        for (int i12 = 0; i12 < i11; i12++) {
            Object obj = objArr[i12];
            int i13 = this.f45236b;
            Object[] objArr2 = this.f45235a;
            if (i13 < objArr2.length) {
                objArr2[i13] = obj;
                this.f45236b = i13 + 1;
            }
        }
    }
}
