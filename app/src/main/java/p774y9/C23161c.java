package p774y9;

import android.graphics.Paint;
import com.p125uc.webview.export.extension.UCExtension;

/* renamed from: y9.c */
/* loaded from: classes4.dex */
public class C23161c {

    /* renamed from: b */
    public Paint f68717b;

    /* renamed from: c */
    public Paint f68718c;

    /* renamed from: a */
    public boolean f68716a = false;

    /* renamed from: d */
    public int f68719d = 0;

    /* renamed from: e */
    public int f68720e = 0;

    /* renamed from: f */
    public int f68721f = UCExtension.EXTEND_INPUT_TYPE_MASK;

    /* renamed from: g */
    public int f68722g = UCExtension.EXTEND_INPUT_TYPE_MASK;

    /* renamed from: h */
    public int f68723h = 0;

    /* renamed from: i */
    public int f68724i = -1;

    /* renamed from: j */
    public int f68725j = 0;

    public C23161c(Paint paint, Paint paint2) {
        this.f68717b = paint2;
        this.f68718c = paint;
    }

    /* renamed from: a */
    public static C23161c m73417a(Paint paint, Paint paint2) {
        return new C23161c(paint, paint2);
    }

    /* renamed from: b */
    public InterfaceC23160b m73418b() {
        int i11 = this.f68725j;
        AbstractC23159a c23163e = i11 == 1 ? new C23163e(this.f68718c, this.f68717b) : i11 == 2 ? new C23165g(this.f68718c, this.f68717b) : i11 == 4 ? new C23162d(this.f68718c, this.f68717b) : i11 == 3 ? new C23164f(this.f68718c, this.f68717b) : new C23166h(this.f68718c, this.f68717b);
        c23163e.mo73408k(this.f68720e);
        c23163e.mo73412o(this.f68719d);
        c23163e.mo73409l(this.f68723h);
        c23163e.mo73413p(this.f68716a);
        c23163e.mo73414q(this.f68722g);
        c23163e.mo73410m(this.f68721f);
        c23163e.mo73411n(this.f68724i);
        c23163e.mo73406i();
        return c23163e;
    }

    /* renamed from: c */
    public C23161c m73419c(int i11) {
        this.f68720e = i11;
        return this;
    }

    /* renamed from: d */
    public C23161c m73420d(int i11) {
        this.f68723h = i11;
        return this;
    }

    /* renamed from: e */
    public C23161c m73421e(int i11) {
        this.f68721f = i11;
        return this;
    }

    /* renamed from: f */
    public C23161c m73422f(int i11) {
        this.f68724i = i11;
        return this;
    }

    /* renamed from: g */
    public C23161c m73423g(int i11) {
        this.f68719d = i11;
        return this;
    }

    /* renamed from: h */
    public C23161c m73424h(boolean z11) {
        this.f68716a = z11;
        return this;
    }

    /* renamed from: i */
    public C23161c m73425i(int i11) {
        this.f68722g = i11;
        return this;
    }

    /* renamed from: j */
    public C23161c m73426j(int i11) {
        this.f68725j = i11;
        return this;
    }
}
