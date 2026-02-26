package a00;

import java.lang.ref.WeakReference;

/* renamed from: a00.x */
/* loaded from: classes.dex */
public abstract class AbstractBinderC0038x extends AbstractBinderC0035u {

    /* renamed from: h */
    public static final WeakReference f51h = new WeakReference(null);

    /* renamed from: g */
    public WeakReference f52g;

    public AbstractBinderC0038x(byte[] bArr) {
        super(bArr);
        this.f52g = f51h;
    }

    @Override // a00.AbstractBinderC0035u
    /* renamed from: C2 */
    public final byte[] mo79C2() {
        byte[] bArrMo77E2;
        synchronized (this) {
            try {
                bArrMo77E2 = (byte[]) this.f52g.get();
                if (bArrMo77E2 == null) {
                    bArrMo77E2 = mo77E2();
                    this.f52g = new WeakReference(bArrMo77E2);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return bArrMo77E2;
    }

    /* renamed from: E2 */
    public abstract byte[] mo77E2();
}
