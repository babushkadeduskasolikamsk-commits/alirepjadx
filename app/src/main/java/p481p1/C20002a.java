package p481p1;

import p481p1.AbstractC20005d;

/* renamed from: p1.a */
/* loaded from: classes3.dex */
public final class C20002a extends AbstractC20005d {

    /* renamed from: a */
    public final String f58723a;

    /* renamed from: b */
    public final String f58724b;

    /* renamed from: c */
    public final String f58725c;

    /* renamed from: d */
    public final String f58726d;

    /* renamed from: p1.a$b */
    public static final class b extends AbstractC20005d.a {

        /* renamed from: a */
        public String f58727a;

        /* renamed from: b */
        public String f58728b;

        /* renamed from: c */
        public String f58729c;

        /* renamed from: d */
        public String f58730d;

        @Override // p481p1.AbstractC20005d.a
        /* renamed from: a */
        public AbstractC20005d mo64274a() {
            String str = "";
            if (this.f58727a == null) {
                str = " glVersion";
            }
            if (this.f58728b == null) {
                str = str + " eglVersion";
            }
            if (this.f58729c == null) {
                str = str + " glExtensions";
            }
            if (this.f58730d == null) {
                str = str + " eglExtensions";
            }
            if (str.isEmpty()) {
                return new C20002a(this.f58727a, this.f58728b, this.f58729c, this.f58730d);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // p481p1.AbstractC20005d.a
        /* renamed from: b */
        public AbstractC20005d.a mo64275b(String str) {
            if (str == null) {
                throw new NullPointerException("Null eglExtensions");
            }
            this.f58730d = str;
            return this;
        }

        @Override // p481p1.AbstractC20005d.a
        /* renamed from: c */
        public AbstractC20005d.a mo64276c(String str) {
            if (str == null) {
                throw new NullPointerException("Null eglVersion");
            }
            this.f58728b = str;
            return this;
        }

        @Override // p481p1.AbstractC20005d.a
        /* renamed from: d */
        public AbstractC20005d.a mo64277d(String str) {
            if (str == null) {
                throw new NullPointerException("Null glExtensions");
            }
            this.f58729c = str;
            return this;
        }

        @Override // p481p1.AbstractC20005d.a
        /* renamed from: e */
        public AbstractC20005d.a mo64278e(String str) {
            if (str == null) {
                throw new NullPointerException("Null glVersion");
            }
            this.f58727a = str;
            return this;
        }
    }

    @Override // p481p1.AbstractC20005d
    /* renamed from: b */
    public String mo64270b() {
        return this.f58726d;
    }

    @Override // p481p1.AbstractC20005d
    /* renamed from: c */
    public String mo64271c() {
        return this.f58724b;
    }

    @Override // p481p1.AbstractC20005d
    /* renamed from: d */
    public String mo64272d() {
        return this.f58725c;
    }

    @Override // p481p1.AbstractC20005d
    /* renamed from: e */
    public String mo64273e() {
        return this.f58723a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC20005d) {
            AbstractC20005d abstractC20005d = (AbstractC20005d) obj;
            if (this.f58723a.equals(abstractC20005d.mo64273e()) && this.f58724b.equals(abstractC20005d.mo64271c()) && this.f58725c.equals(abstractC20005d.mo64272d()) && this.f58726d.equals(abstractC20005d.mo64270b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.f58723a.hashCode() ^ 1000003) * 1000003) ^ this.f58724b.hashCode()) * 1000003) ^ this.f58725c.hashCode()) * 1000003) ^ this.f58726d.hashCode();
    }

    public String toString() {
        return "GraphicDeviceInfo{glVersion=" + this.f58723a + ", eglVersion=" + this.f58724b + ", glExtensions=" + this.f58725c + ", eglExtensions=" + this.f58726d + "}";
    }

    public C20002a(String str, String str2, String str3, String str4) {
        this.f58723a = str;
        this.f58724b = str2;
        this.f58725c = str3;
        this.f58726d = str4;
    }
}
