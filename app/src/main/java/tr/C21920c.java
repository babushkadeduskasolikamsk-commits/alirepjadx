package tr;

import com.aliexpress.imagestrategy.util.AEImageUrlStrategy;

/* renamed from: tr.c */
/* loaded from: classes4.dex */
public class C21920c {

    /* renamed from: a */
    public boolean f65255a;

    /* renamed from: b */
    public String f65256b;

    /* renamed from: c */
    public int f65257c;

    /* renamed from: d */
    public int f65258d;

    /* renamed from: e */
    public int f65259e;

    /* renamed from: f */
    public AEImageUrlStrategy.CutType f65260f;

    /* renamed from: g */
    public Boolean f65261g;

    /* renamed from: h */
    public Boolean f65262h;

    /* renamed from: i */
    public Boolean f65263i;

    /* renamed from: j */
    public Boolean f65264j;

    /* renamed from: k */
    public Boolean f65265k;

    /* renamed from: l */
    public Boolean f65266l;

    /* renamed from: m */
    public AEImageUrlStrategy.ImageQuality f65267m;

    /* renamed from: tr.c$a */
    public static class a {

        /* renamed from: a */
        public boolean f65268a;

        /* renamed from: b */
        public String f65269b;

        /* renamed from: c */
        public int f65270c;

        /* renamed from: d */
        public int f65271d = -1;

        /* renamed from: e */
        public int f65272e = -1;

        /* renamed from: f */
        public AEImageUrlStrategy.CutType f65273f = AEImageUrlStrategy.CutType.non;

        /* renamed from: g */
        public Boolean f65274g;

        /* renamed from: h */
        public Boolean f65275h;

        /* renamed from: i */
        public Boolean f65276i;

        /* renamed from: j */
        public Boolean f65277j;

        /* renamed from: k */
        public Boolean f65278k;

        /* renamed from: l */
        public AEImageUrlStrategy.ImageQuality f65279l;

        /* renamed from: m */
        public Boolean f65280m;

        public a(String str, int i11) {
            this.f65269b = str;
            this.f65270c = i11;
        }

        /* renamed from: a */
        public C21920c m70000a() {
            return new C21920c(this);
        }

        /* renamed from: b */
        public a m70001b(boolean z11) {
            this.f65280m = Boolean.valueOf(z11);
            return this;
        }
    }

    /* renamed from: l */
    public static a m69988l(String str) {
        return new a(str, 0);
    }

    /* renamed from: a */
    public AEImageUrlStrategy.CutType m69989a() {
        return this.f65260f;
    }

    /* renamed from: b */
    public int m69990b() {
        return this.f65259e;
    }

    /* renamed from: c */
    public AEImageUrlStrategy.ImageQuality m69991c() {
        return this.f65267m;
    }

    /* renamed from: d */
    public int m69992d() {
        return this.f65258d;
    }

    /* renamed from: e */
    public String m69993e() {
        return this.f65256b;
    }

    /* renamed from: f */
    public Boolean m69994f() {
        return this.f65265k;
    }

    /* renamed from: g */
    public Boolean m69995g() {
        return this.f65264j;
    }

    /* renamed from: h */
    public Boolean m69996h() {
        return this.f65262h;
    }

    /* renamed from: i */
    public Boolean m69997i() {
        return this.f65263i;
    }

    /* renamed from: j */
    public Boolean m69998j() {
        return this.f65261g;
    }

    /* renamed from: k */
    public boolean m69999k() {
        return this.f65255a;
    }

    public final String toString() {
        return String.valueOf(this.f65257c);
    }

    public C21920c(a aVar) {
        this.f65256b = aVar.f65269b;
        this.f65257c = aVar.f65270c;
        this.f65255a = aVar.f65268a;
        this.f65258d = aVar.f65271d;
        this.f65259e = aVar.f65272e;
        this.f65260f = aVar.f65273f;
        this.f65261g = aVar.f65274g;
        this.f65262h = aVar.f65275h;
        this.f65263i = aVar.f65276i;
        this.f65264j = aVar.f65277j;
        this.f65265k = aVar.f65278k;
        this.f65267m = aVar.f65279l;
        this.f65266l = aVar.f65280m;
    }
}
