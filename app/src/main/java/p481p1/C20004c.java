package p481p1;

import android.opengl.EGLSurface;

/* renamed from: p1.c */
/* loaded from: classes3.dex */
public final class C20004c extends AbstractC20007f {

    /* renamed from: a */
    public final EGLSurface f58739a;

    /* renamed from: b */
    public final int f58740b;

    /* renamed from: c */
    public final int f58741c;

    public C20004c(EGLSurface eGLSurface, int i11, int i12) {
        if (eGLSurface == null) {
            throw new NullPointerException("Null eglSurface");
        }
        this.f58739a = eGLSurface;
        this.f58740b = i11;
        this.f58741c = i12;
    }

    @Override // p481p1.AbstractC20007f
    /* renamed from: a */
    public EGLSurface mo64287a() {
        return this.f58739a;
    }

    @Override // p481p1.AbstractC20007f
    /* renamed from: b */
    public int mo64288b() {
        return this.f58741c;
    }

    @Override // p481p1.AbstractC20007f
    /* renamed from: c */
    public int mo64289c() {
        return this.f58740b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC20007f) {
            AbstractC20007f abstractC20007f = (AbstractC20007f) obj;
            if (this.f58739a.equals(abstractC20007f.mo64287a()) && this.f58740b == abstractC20007f.mo64289c() && this.f58741c == abstractC20007f.mo64288b()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f58739a.hashCode() ^ 1000003) * 1000003) ^ this.f58740b) * 1000003) ^ this.f58741c;
    }

    public String toString() {
        return "OutputSurface{eglSurface=" + this.f58739a + ", width=" + this.f58740b + ", height=" + this.f58741c + "}";
    }
}
