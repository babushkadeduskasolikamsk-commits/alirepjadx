package p202f;

import android.app.Application;
import android.taobao.windvane.config.EnvEnum;
import android.text.TextUtils;
import p202f.C14321c;

/* renamed from: f.a */
/* loaded from: classes.dex */
public class C14319a {

    /* renamed from: v */
    public static EnvEnum f42264v = EnvEnum.ONLINE;

    /* renamed from: w */
    public static boolean f42265w = false;

    /* renamed from: x */
    public static String f42266x = "2";

    /* renamed from: y */
    public static Application f42267y;

    /* renamed from: z */
    public static C14319a f42268z;

    /* renamed from: a */
    public String f42269a;

    /* renamed from: b */
    public String f42270b;

    /* renamed from: c */
    public String f42271c;

    /* renamed from: d */
    public String f42272d;

    /* renamed from: e */
    public String f42273e;

    /* renamed from: f */
    public String f42274f;

    /* renamed from: g */
    public String f42275g;

    /* renamed from: h */
    public String f42276h;

    /* renamed from: i */
    public String f42277i = null;

    /* renamed from: j */
    public String f42278j = null;

    /* renamed from: k */
    public boolean f42279k = false;

    /* renamed from: l */
    public boolean f42280l = false;

    /* renamed from: m */
    public String[] f42281m = null;

    /* renamed from: n */
    public boolean f42282n = false;

    /* renamed from: o */
    public boolean f42283o = false;

    /* renamed from: p */
    public boolean f42284p = true;

    /* renamed from: q */
    public C14321c f42285q = new C14321c();

    /* renamed from: r */
    public C14321c.a f42286r = new C14321c.a();

    /* renamed from: s */
    public boolean f42287s = true;

    /* renamed from: t */
    public boolean f42288t = true;

    /* renamed from: u */
    public boolean f42289u = false;

    /* renamed from: e */
    public static synchronized C14319a m50505e() {
        try {
            if (f42268z == null) {
                synchronized (C14319a.class) {
                    try {
                        if (f42268z == null) {
                            f42268z = new C14319a();
                        }
                    } finally {
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f42268z;
    }

    /* renamed from: f */
    public static String m50506f() {
        return "http://api." + f42264v.getValue() + ".taobao.com/rest/api3.do";
    }

    /* renamed from: a */
    public String m50507a() {
        return this.f42273e;
    }

    /* renamed from: b */
    public String m50508b() {
        return this.f42275g;
    }

    /* renamed from: c */
    public String m50509c() {
        return this.f42276h;
    }

    /* renamed from: d */
    public C14321c.a m50510d() {
        return this.f42286r;
    }

    /* renamed from: g */
    public String m50511g() {
        return this.f42269a;
    }

    /* renamed from: h */
    public String m50512h() {
        return this.f42278j;
    }

    /* renamed from: i */
    public C14321c m50513i() {
        return this.f42285q;
    }

    /* renamed from: j */
    public String[] m50514j() {
        return this.f42281m;
    }

    /* renamed from: k */
    public boolean m50515k(C14323e c14323e) {
        if (c14323e == null) {
            return false;
        }
        if (TextUtils.isEmpty(c14323e.f42324e)) {
            throw new NullPointerException("initParams error, appKey is empty");
        }
        if (TextUtils.isEmpty(c14323e.f42320a)) {
            this.f42269a = "hybrid@windvane_android_8.5.0";
        } else {
            this.f42269a = c14323e.f42320a;
        }
        this.f42270b = c14323e.f42321b;
        this.f42271c = c14323e.f42322c;
        this.f42272d = c14323e.f42323d;
        this.f42273e = c14323e.f42324e;
        this.f42274f = c14323e.f42325f;
        this.f42275g = c14323e.f42326g;
        this.f42276h = c14323e.f42327h;
        m50521q(c14323e.f42328i);
        if (!TextUtils.isEmpty(c14323e.f42331l)) {
            this.f42277i = c14323e.f42331l;
        }
        if (!TextUtils.isEmpty(c14323e.f42332m)) {
            this.f42278j = c14323e.f42332m;
        }
        this.f42279k = c14323e.f42333n;
        this.f42282n = c14323e.f42334o;
        this.f42283o = c14323e.f42335p;
        this.f42284p = c14323e.f42336q;
        C14321c c14321c = c14323e.f42329j;
        if (c14321c != null) {
            this.f42285q = c14321c;
        }
        this.f42286r = c14323e.f42330k;
        this.f42287s = c14323e.f42337r;
        this.f42288t = c14323e.f42338s;
        this.f42289u = c14323e.f42339t;
        this.f42280l = c14323e.f42340u;
        return true;
    }

    /* renamed from: l */
    public boolean m50516l() {
        return this.f42280l;
    }

    /* renamed from: m */
    public boolean m50517m() {
        return this.f42279k;
    }

    /* renamed from: n */
    public boolean m50518n() {
        return this.f42288t;
    }

    /* renamed from: o */
    public boolean m50519o() {
        return this.f42282n;
    }

    /* renamed from: p */
    public boolean m50520p() {
        return this.f42284p;
    }

    /* renamed from: q */
    public void m50521q(String[] strArr) {
        if (strArr != null) {
            this.f42281m = strArr;
        }
    }

    /* renamed from: r */
    public boolean m50522r() {
        return this.f42287s;
    }
}
