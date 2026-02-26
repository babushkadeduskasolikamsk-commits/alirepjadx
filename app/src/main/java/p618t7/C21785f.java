package p618t7;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: t7.f */
/* loaded from: classes4.dex */
public class C21785f extends BufferedInputStream {

    /* renamed from: a */
    public int f64221a;

    /* renamed from: b */
    public C21780a f64222b;

    public C21785f(InputStream inputStream, int i11) throws IOException {
        super(inputStream, i11);
        m69657b();
    }

    /* renamed from: a */
    public C21780a m69656a() {
        return this.f64222b;
    }

    /* renamed from: b */
    public final void m69657b() throws IOException {
        try {
            mark(1);
            this.f64222b = C21780a.m69648a(this);
            this.f64221a = ((BufferedInputStream) this).pos;
        } catch (IOException e11) {
            this.f64221a = 0;
            try {
                reset();
            } catch (IOException e12) {
                e12.printStackTrace();
            }
            e11.printStackTrace();
        }
    }

    /* renamed from: c */
    public boolean m69658c() {
        return this.f64222b != null;
    }

    /* renamed from: e */
    public boolean m69659e() {
        C21780a c21780a = this.f64222b;
        if (c21780a != null) {
            return c21780a.f64218c.f14021c;
        }
        return false;
    }
}
