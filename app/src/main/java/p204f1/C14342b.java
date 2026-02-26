package p204f1;

import android.util.Size;
import androidx.camera.core.InterfaceC1200y0;
import p204f1.C14384u;
import p420n1.C19328t;

/* renamed from: f1.b */
/* loaded from: classes3.dex */
public final class C14342b extends C14384u.c {

    /* renamed from: d */
    public final Size f42449d;

    /* renamed from: e */
    public final int f42450e;

    /* renamed from: f */
    public final int f42451f;

    /* renamed from: g */
    public final boolean f42452g;

    /* renamed from: h */
    public final Size f42453h;

    /* renamed from: i */
    public final int f42454i;

    /* renamed from: j */
    public final C19328t f42455j;

    /* renamed from: k */
    public final C19328t f42456k;

    public C14342b(Size size, int i11, int i12, boolean z11, InterfaceC1200y0 interfaceC1200y0, Size size2, int i13, C19328t c19328t, C19328t c19328t2) {
        if (size == null) {
            throw new NullPointerException("Null size");
        }
        this.f42449d = size;
        this.f42450e = i11;
        this.f42451f = i12;
        this.f42452g = z11;
        this.f42453h = size2;
        this.f42454i = i13;
        if (c19328t == null) {
            throw new NullPointerException("Null requestEdge");
        }
        this.f42455j = c19328t;
        if (c19328t2 == null) {
            throw new NullPointerException("Null errorEdge");
        }
        this.f42456k = c19328t2;
    }

    @Override // p204f1.C14384u.c
    /* renamed from: b */
    public C19328t mo50590b() {
        return this.f42456k;
    }

    @Override // p204f1.C14384u.c
    /* renamed from: c */
    public InterfaceC1200y0 mo50591c() {
        return null;
    }

    @Override // p204f1.C14384u.c
    /* renamed from: d */
    public int mo50592d() {
        return this.f42450e;
    }

    @Override // p204f1.C14384u.c
    /* renamed from: e */
    public int mo50593e() {
        return this.f42451f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C14384u.c) {
            C14384u.c cVar = (C14384u.c) obj;
            if (this.f42449d.equals(cVar.mo50597j()) && this.f42450e == cVar.mo50592d() && this.f42451f == cVar.mo50593e() && this.f42452g == cVar.mo50598l()) {
                cVar.mo50591c();
                Size size = this.f42453h;
                if (size != null ? size.equals(cVar.mo50595g()) : cVar.mo50595g() == null) {
                    if (this.f42454i == cVar.mo50594f() && this.f42455j.equals(cVar.mo50596i()) && this.f42456k.equals(cVar.mo50590b())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // p204f1.C14384u.c
    /* renamed from: f */
    public int mo50594f() {
        return this.f42454i;
    }

    @Override // p204f1.C14384u.c
    /* renamed from: g */
    public Size mo50595g() {
        return this.f42453h;
    }

    public int hashCode() {
        int iHashCode = (((((((this.f42449d.hashCode() ^ 1000003) * 1000003) ^ this.f42450e) * 1000003) ^ this.f42451f) * 1000003) ^ (this.f42452g ? 1231 : 1237)) * (-721379959);
        Size size = this.f42453h;
        return ((((((iHashCode ^ (size == null ? 0 : size.hashCode())) * 1000003) ^ this.f42454i) * 1000003) ^ this.f42455j.hashCode()) * 1000003) ^ this.f42456k.hashCode();
    }

    @Override // p204f1.C14384u.c
    /* renamed from: i */
    public C19328t mo50596i() {
        return this.f42455j;
    }

    @Override // p204f1.C14384u.c
    /* renamed from: j */
    public Size mo50597j() {
        return this.f42449d;
    }

    @Override // p204f1.C14384u.c
    /* renamed from: l */
    public boolean mo50598l() {
        return this.f42452g;
    }

    public String toString() {
        return "In{size=" + this.f42449d + ", inputFormat=" + this.f42450e + ", outputFormat=" + this.f42451f + ", virtualCamera=" + this.f42452g + ", imageReaderProxyProvider=" + ((Object) null) + ", postviewSize=" + this.f42453h + ", postviewImageFormat=" + this.f42454i + ", requestEdge=" + this.f42455j + ", errorEdge=" + this.f42456k + "}";
    }
}
