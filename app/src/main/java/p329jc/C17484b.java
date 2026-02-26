package p329jc;

import com.alibaba.p065ut.abtest.UTABMethod;
import java.util.HashSet;
import java.util.Set;
import p456oc.C19626a;
import p551rc.AbstractC20728d;

/* renamed from: jc.b */
/* loaded from: classes4.dex */
public class C17484b implements InterfaceC17483a {

    /* renamed from: a */
    public boolean f50536a = false;

    /* renamed from: b */
    public UTABMethod f50537b = UTABMethod.Pull;

    /* renamed from: c */
    public Set f50538c = m57154m();

    /* renamed from: d */
    public final Object f50539d = new Object();

    /* renamed from: e */
    public int f50540e = 120000;

    @Override // p329jc.InterfaceC17483a
    /* renamed from: a */
    public void mo57142a() {
        try {
            C19626a.m62650e().m62656g();
        } catch (Throwable unused) {
            AbstractC20728d.m66355m("ConfigServiceImpl", "初始化Orange配置错误。");
        }
    }

    @Override // p329jc.InterfaceC17483a
    /* renamed from: b */
    public boolean mo57143b() {
        try {
            if (mo57146e()) {
                return C19626a.m62650e().m62657h();
            }
            return false;
        } catch (Throwable unused) {
            AbstractC20728d.m66355m("ConfigServiceImpl", "Orange配置读取错误。");
            return true;
        }
    }

    @Override // p329jc.InterfaceC17483a
    /* renamed from: c */
    public boolean mo57144c(Long l11) {
        if (l11 == null) {
            return false;
        }
        try {
            return C19626a.m62650e().m62663n(l11);
        } catch (Throwable unused) {
            AbstractC20728d.m66355m("ConfigServiceImpl", "Orange配置读取错误。");
            return false;
        }
    }

    @Override // p329jc.InterfaceC17483a
    /* renamed from: d */
    public void mo57145d(boolean z11) {
        this.f50536a = z11;
    }

    @Override // p329jc.InterfaceC17483a
    /* renamed from: e */
    public boolean mo57146e() {
        if (m57155n()) {
            return false;
        }
        try {
            return C19626a.m62650e().m62658i();
        } catch (Throwable unused) {
            AbstractC20728d.m66355m("ConfigServiceImpl", "Orange配置读取错误。");
            return true;
        }
    }

    @Override // p329jc.InterfaceC17483a
    /* renamed from: f */
    public boolean mo57147f() {
        try {
            if (mo57146e()) {
                return C19626a.m62650e().m62660k();
            }
            return false;
        } catch (Throwable unused) {
            AbstractC20728d.m66355m("ConfigServiceImpl", "Orange配置读取错误。");
            return true;
        }
    }

    @Override // p329jc.InterfaceC17483a
    /* renamed from: g */
    public long mo57148g() {
        try {
            return C19626a.m62650e().m62655f();
        } catch (Throwable unused) {
            AbstractC20728d.m66355m("ConfigServiceImpl", "Orange配置读取错误。");
            return 60000L;
        }
    }

    @Override // p329jc.InterfaceC17483a
    public UTABMethod getMethod() {
        return this.f50537b;
    }

    @Override // p329jc.InterfaceC17483a
    /* renamed from: h */
    public void mo57149h(UTABMethod uTABMethod) {
        this.f50537b = uTABMethod;
    }

    @Override // p329jc.InterfaceC17483a
    /* renamed from: i */
    public boolean mo57150i(Long l11) {
        if (l11 == null) {
            return false;
        }
        try {
            return C19626a.m62650e().m62662m(l11);
        } catch (Throwable unused) {
            AbstractC20728d.m66355m("ConfigServiceImpl", "Orange配置读取错误。");
            return false;
        }
    }

    @Override // p329jc.InterfaceC17483a
    /* renamed from: j */
    public long mo57151j() {
        try {
            return C19626a.m62650e().m62654d();
        } catch (Throwable unused) {
            AbstractC20728d.m66355m("ConfigServiceImpl", "Orange配置读取错误。");
            return 60000L;
        }
    }

    @Override // p329jc.InterfaceC17483a
    /* renamed from: k */
    public boolean mo57152k() {
        try {
            if (mo57146e()) {
                return C19626a.m62650e().m62664o();
            }
            return false;
        } catch (Throwable unused) {
            AbstractC20728d.m66355m("ConfigServiceImpl", "Orange配置读取错误。");
            return true;
        }
    }

    @Override // p329jc.InterfaceC17483a
    /* renamed from: l */
    public boolean mo57153l(String str) {
        synchronized (this.f50539d) {
            try {
                if (this.f50538c.contains(str)) {
                    return true;
                }
                try {
                    return C19626a.m62650e().m62661l(str);
                } catch (Throwable unused) {
                    AbstractC20728d.m66355m("ConfigServiceImpl", "Orange配置读取错误。");
                    return false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: m */
    public final Set m57154m() {
        HashSet hashSet = new HashSet();
        hashSet.add("http://m.taobao.com/channel/act/other/taobao_android");
        hashSet.add("http://m.taobao.com/index.htm");
        hashSet.add("taobao://message/root");
        hashSet.add("http://h5.m.taobao.com/we/index.htm");
        hashSet.add("http://h5.m.taobao.com/awp/base/newcart.htm");
        hashSet.add("http://h5.m.taobao.com/awp/mtb/mtb.htm");
        return hashSet;
    }

    /* renamed from: n */
    public boolean m57155n() {
        return this.f50536a;
    }
}
