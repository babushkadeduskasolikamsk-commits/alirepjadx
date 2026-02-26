package mc;

import android.content.Context;
import android.text.TextUtils;
import com.alibaba.p065ut.abtest.UTABEnvironment;
import com.alibaba.p065ut.abtest.UTABMethod;
import p265hc.C15096d;
import p265hc.InterfaceC15095c;
import p296ic.C15360g;
import p296ic.InterfaceC15359f;
import p329jc.C17484b;
import p329jc.InterfaceC17483a;
import p362kc.C17728d;
import p362kc.InterfaceC17727c;
import p514qc.C20445c;
import p514qc.InterfaceC20444b;
import p551rc.AbstractC20728d;
import p551rc.AbstractC20734j;
import p551rc.AbstractC20739o;
import p551rc.C20731g;
import p705wc.C22725b;
import p705wc.C22727d;
import p705wc.InterfaceC22724a;
import p740xc.C22964d;
import p740xc.InterfaceC22963c;
import sc.C21506b;
import sc.InterfaceC21505a;
import tc.C21837b;
import tc.InterfaceC21836a;

/* renamed from: mc.b */
/* loaded from: classes4.dex */
public final class C19089b {

    /* renamed from: q */
    public static C19089b f55572q;

    /* renamed from: a */
    public Context f55573a;

    /* renamed from: b */
    public UTABEnvironment f55574b;

    /* renamed from: c */
    public boolean f55575c;

    /* renamed from: d */
    public volatile UTABMethod f55576d;

    /* renamed from: e */
    public boolean f55577e;

    /* renamed from: f */
    public InterfaceC15359f f55578f;

    /* renamed from: g */
    public InterfaceC15095c f55579g;

    /* renamed from: h */
    public InterfaceC17483a f55580h;

    /* renamed from: i */
    public InterfaceC22963c f55581i;

    /* renamed from: j */
    public InterfaceC21836a f55582j;

    /* renamed from: k */
    public InterfaceC22724a f55583k;

    /* renamed from: l */
    public InterfaceC20444b f55584l;

    /* renamed from: m */
    public InterfaceC17727c f55585m;

    /* renamed from: n */
    public InterfaceC21505a f55586n;

    /* renamed from: o */
    public String f55587o;

    /* renamed from: p */
    public String f55588p;

    /* renamed from: i */
    public static synchronized C19089b m61191i() {
        try {
            if (f55572q == null) {
                f55572q = new C19089b();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f55572q;
    }

    /* renamed from: a */
    public InterfaceC17483a m61192a() {
        if (this.f55580h == null) {
            synchronized (this) {
                try {
                    if (this.f55580h == null) {
                        this.f55580h = new C17484b();
                    }
                } finally {
                }
            }
        }
        return this.f55580h;
    }

    /* renamed from: b */
    public Context m61193b() {
        Context context = this.f55573a;
        return context == null ? AbstractC20739o.m66413a() : context;
    }

    /* renamed from: c */
    public UTABMethod m61194c() {
        return this.f55576d;
    }

    /* renamed from: d */
    public InterfaceC20444b m61195d() {
        if (this.f55584l == null) {
            synchronized (this) {
                try {
                    if (this.f55584l == null) {
                        this.f55584l = new C20445c();
                    }
                } finally {
                }
            }
        }
        return this.f55584l;
    }

    /* renamed from: e */
    public InterfaceC15095c m61196e() {
        if (this.f55579g == null) {
            synchronized (this) {
                try {
                    if (this.f55579g == null) {
                        this.f55579g = new C15096d();
                    }
                } finally {
                }
            }
        }
        return this.f55579g;
    }

    /* renamed from: f */
    public UTABEnvironment m61197f() {
        return this.f55574b;
    }

    /* renamed from: g */
    public InterfaceC17727c m61198g() {
        if (this.f55585m == null) {
            synchronized (this) {
                try {
                    if (this.f55585m == null) {
                        this.f55585m = new C17728d();
                    }
                } finally {
                }
            }
        }
        return this.f55585m;
    }

    /* renamed from: h */
    public InterfaceC15359f m61199h() {
        if (this.f55578f == null) {
            synchronized (this) {
                try {
                    if (this.f55578f == null) {
                        this.f55578f = new C15360g();
                    }
                } finally {
                }
            }
        }
        return this.f55578f;
    }

    /* renamed from: j */
    public InterfaceC21505a m61200j() {
        if (this.f55586n == null) {
            synchronized (this) {
                try {
                    if (this.f55586n == null) {
                        this.f55586n = new C21506b();
                    }
                } finally {
                }
            }
        }
        return this.f55586n;
    }

    /* renamed from: k */
    public InterfaceC21836a m61201k() {
        if (this.f55582j == null) {
            synchronized (this) {
                try {
                    if (this.f55582j == null) {
                        this.f55582j = new C21837b();
                    }
                } finally {
                }
            }
        }
        return this.f55582j;
    }

    /* renamed from: l */
    public InterfaceC22724a m61202l() {
        if (this.f55583k == null) {
            synchronized (this) {
                try {
                    if (this.f55583k == null) {
                        this.f55583k = new C22725b();
                    }
                } finally {
                }
            }
        }
        return this.f55583k;
    }

    /* renamed from: m */
    public InterfaceC22963c m61203m() {
        if (this.f55581i == null) {
            synchronized (this) {
                try {
                    if (this.f55581i == null) {
                        this.f55581i = new C22964d();
                    }
                } finally {
                }
            }
        }
        return this.f55581i;
    }

    /* renamed from: n */
    public String m61204n() {
        return this.f55587o;
    }

    /* renamed from: o */
    public String m61205o() {
        return this.f55588p;
    }

    /* renamed from: p */
    public void m61206p(Context context) {
        this.f55573a = context;
        this.f55587o = C20731g.m66380a().m66383d("uid", null);
        this.f55588p = C20731g.m66380a().m66383d("un", null);
    }

    /* renamed from: q */
    public boolean m61207q() {
        return this.f55575c;
    }

    /* renamed from: r */
    public boolean m61208r() {
        return this.f55577e;
    }

    /* renamed from: s */
    public void m61209s(UTABMethod uTABMethod) {
        AbstractC20728d.m66348f("ABContext", "setCurrentApiMethod, apiMethod=" + uTABMethod + ", currentApiMethod=" + this.f55576d);
        if (this.f55576d == null || this.f55576d != uTABMethod) {
            UTABMethod uTABMethod2 = UTABMethod.Push;
            if (uTABMethod == uTABMethod2) {
                this.f55576d = uTABMethod2;
                if (!m61202l().mo72337a(new C22727d.a().m72343a())) {
                    this.f55576d = UTABMethod.Pull;
                }
            } else {
                this.f55576d = UTABMethod.Pull;
            }
            if (this.f55576d == UTABMethod.Pull) {
                m61202l().mo72341e();
            }
        }
    }

    /* renamed from: t */
    public void m61210t(boolean z11) {
        this.f55575c = z11;
    }

    /* renamed from: u */
    public void m61211u(UTABEnvironment uTABEnvironment) {
        this.f55574b = uTABEnvironment;
    }

    /* renamed from: v */
    public void m61212v(boolean z11) {
        this.f55577e = z11;
    }

    /* renamed from: w */
    public void m61213w(String str) {
        this.f55587o = AbstractC20734j.m66395d(str);
        C20731g.m66380a().m66386g("uid", this.f55587o);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C20731g.m66380a().m66386g("luid", this.f55587o);
    }

    /* renamed from: x */
    public void m61214x(String str) {
        this.f55588p = str;
        C20731g.m66380a().m66386g("un", this.f55588p);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C20731g.m66380a().m66386g("lun", this.f55588p);
    }
}
