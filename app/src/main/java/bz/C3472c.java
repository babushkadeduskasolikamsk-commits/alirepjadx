package bz;

import bz.AbstractC3484o;
import p797yy.AbstractC23272d;
import p797yy.C23271c;
import p797yy.InterfaceC23275g;

/* renamed from: bz.c */
/* loaded from: classes.dex */
public final class C3472c extends AbstractC3484o {

    /* renamed from: a */
    public final AbstractC3485p f12107a;

    /* renamed from: b */
    public final String f12108b;

    /* renamed from: c */
    public final AbstractC23272d f12109c;

    /* renamed from: d */
    public final InterfaceC23275g f12110d;

    /* renamed from: e */
    public final C23271c f12111e;

    /* renamed from: bz.c$b */
    public static final class b extends AbstractC3484o.a {

        /* renamed from: a */
        public AbstractC3485p f12112a;

        /* renamed from: b */
        public String f12113b;

        /* renamed from: c */
        public AbstractC23272d f12114c;

        /* renamed from: d */
        public InterfaceC23275g f12115d;

        /* renamed from: e */
        public C23271c f12116e;

        @Override // bz.AbstractC3484o.a
        /* renamed from: a */
        public AbstractC3484o mo15400a() {
            String str = "";
            if (this.f12112a == null) {
                str = " transportContext";
            }
            if (this.f12113b == null) {
                str = str + " transportName";
            }
            if (this.f12114c == null) {
                str = str + " event";
            }
            if (this.f12115d == null) {
                str = str + " transformer";
            }
            if (this.f12116e == null) {
                str = str + " encoding";
            }
            if (str.isEmpty()) {
                return new C3472c(this.f12112a, this.f12113b, this.f12114c, this.f12115d, this.f12116e);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // bz.AbstractC3484o.a
        /* renamed from: b */
        public AbstractC3484o.a mo15401b(C23271c c23271c) {
            if (c23271c == null) {
                throw new NullPointerException("Null encoding");
            }
            this.f12116e = c23271c;
            return this;
        }

        @Override // bz.AbstractC3484o.a
        /* renamed from: c */
        public AbstractC3484o.a mo15402c(AbstractC23272d abstractC23272d) {
            if (abstractC23272d == null) {
                throw new NullPointerException("Null event");
            }
            this.f12114c = abstractC23272d;
            return this;
        }

        @Override // bz.AbstractC3484o.a
        /* renamed from: d */
        public AbstractC3484o.a mo15403d(InterfaceC23275g interfaceC23275g) {
            if (interfaceC23275g == null) {
                throw new NullPointerException("Null transformer");
            }
            this.f12115d = interfaceC23275g;
            return this;
        }

        @Override // bz.AbstractC3484o.a
        /* renamed from: e */
        public AbstractC3484o.a mo15404e(AbstractC3485p abstractC3485p) {
            if (abstractC3485p == null) {
                throw new NullPointerException("Null transportContext");
            }
            this.f12112a = abstractC3485p;
            return this;
        }

        @Override // bz.AbstractC3484o.a
        /* renamed from: f */
        public AbstractC3484o.a mo15405f(String str) {
            if (str == null) {
                throw new NullPointerException("Null transportName");
            }
            this.f12113b = str;
            return this;
        }
    }

    @Override // bz.AbstractC3484o
    /* renamed from: b */
    public C23271c mo15395b() {
        return this.f12111e;
    }

    @Override // bz.AbstractC3484o
    /* renamed from: c */
    public AbstractC23272d mo15396c() {
        return this.f12109c;
    }

    @Override // bz.AbstractC3484o
    /* renamed from: e */
    public InterfaceC23275g mo15397e() {
        return this.f12110d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC3484o) {
            AbstractC3484o abstractC3484o = (AbstractC3484o) obj;
            if (this.f12107a.equals(abstractC3484o.mo15398f()) && this.f12108b.equals(abstractC3484o.mo15399g()) && this.f12109c.equals(abstractC3484o.mo15396c()) && this.f12110d.equals(abstractC3484o.mo15397e()) && this.f12111e.equals(abstractC3484o.mo15395b())) {
                return true;
            }
        }
        return false;
    }

    @Override // bz.AbstractC3484o
    /* renamed from: f */
    public AbstractC3485p mo15398f() {
        return this.f12107a;
    }

    @Override // bz.AbstractC3484o
    /* renamed from: g */
    public String mo15399g() {
        return this.f12108b;
    }

    public int hashCode() {
        return ((((((((this.f12107a.hashCode() ^ 1000003) * 1000003) ^ this.f12108b.hashCode()) * 1000003) ^ this.f12109c.hashCode()) * 1000003) ^ this.f12110d.hashCode()) * 1000003) ^ this.f12111e.hashCode();
    }

    public String toString() {
        return "SendRequest{transportContext=" + this.f12107a + ", transportName=" + this.f12108b + ", event=" + this.f12109c + ", transformer=" + this.f12110d + ", encoding=" + this.f12111e + "}";
    }

    public C3472c(AbstractC3485p abstractC3485p, String str, AbstractC23272d abstractC23272d, InterfaceC23275g interfaceC23275g, C23271c c23271c) {
        this.f12107a = abstractC3485p;
        this.f12108b = str;
        this.f12109c = abstractC23272d;
        this.f12110d = interfaceC23275g;
        this.f12111e = c23271c;
    }
}
