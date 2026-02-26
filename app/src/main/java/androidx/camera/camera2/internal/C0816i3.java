package androidx.camera.camera2.internal;

import androidx.camera.camera2.internal.compat.C0776z;

/* renamed from: androidx.camera.camera2.internal.i3 */
/* loaded from: classes3.dex */
public class C0816i3 {

    /* renamed from: a */
    public final Object f2956a = new Object();

    /* renamed from: b */
    public final C0776z f2957b;

    /* renamed from: c */
    public int f2958c;

    public C0816i3(C0776z c0776z, int i11) {
        this.f2957b = c0776z;
        this.f2958c = i11;
    }

    /* renamed from: a */
    public int m3193a() {
        int i11;
        synchronized (this.f2956a) {
            i11 = this.f2958c;
        }
        return i11;
    }

    /* renamed from: b */
    public void m3194b(int i11) {
        synchronized (this.f2956a) {
            this.f2958c = i11;
        }
    }
}
