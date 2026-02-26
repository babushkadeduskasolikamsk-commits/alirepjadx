package p201ez;

import bz.AbstractC3482m;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: ez.a */
/* loaded from: classes.dex */
public final class C14314a {

    /* renamed from: e */
    public static final C14314a f42237e = new a().m50479b();

    /* renamed from: a */
    public final C14318e f42238a;

    /* renamed from: b */
    public final List f42239b;

    /* renamed from: c */
    public final C14315b f42240c;

    /* renamed from: d */
    public final String f42241d;

    /* renamed from: ez.a$a */
    public static final class a {

        /* renamed from: a */
        public C14318e f42242a = null;

        /* renamed from: b */
        public List f42243b = new ArrayList();

        /* renamed from: c */
        public C14315b f42244c = null;

        /* renamed from: d */
        public String f42245d = "";

        /* renamed from: a */
        public a m50478a(C14316c c14316c) {
            this.f42243b.add(c14316c);
            return this;
        }

        /* renamed from: b */
        public C14314a m50479b() {
            return new C14314a(this.f42242a, Collections.unmodifiableList(this.f42243b), this.f42244c, this.f42245d);
        }

        /* renamed from: c */
        public a m50480c(String str) {
            this.f42245d = str;
            return this;
        }

        /* renamed from: d */
        public a m50481d(C14315b c14315b) {
            this.f42244c = c14315b;
            return this;
        }

        /* renamed from: e */
        public a m50482e(C14318e c14318e) {
            this.f42242a = c14318e;
            return this;
        }
    }

    public C14314a(C14318e c14318e, List list, C14315b c14315b, String str) {
        this.f42238a = c14318e;
        this.f42239b = list;
        this.f42240c = c14315b;
        this.f42241d = str;
    }

    /* renamed from: e */
    public static a m50472e() {
        return new a();
    }

    /* renamed from: a */
    public String m50473a() {
        return this.f42241d;
    }

    /* renamed from: b */
    public C14315b m50474b() {
        return this.f42240c;
    }

    /* renamed from: c */
    public List m50475c() {
        return this.f42239b;
    }

    /* renamed from: d */
    public C14318e m50476d() {
        return this.f42238a;
    }

    /* renamed from: f */
    public byte[] m50477f() {
        return AbstractC3482m.m15437a(this);
    }
}
