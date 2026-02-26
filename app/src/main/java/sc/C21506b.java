package sc;

import android.os.Bundle;
import android.util.Log;
import com.alibaba.p065ut.abtest.VariationSet;
import com.alibaba.p065ut.abtest.internal.debug.Debug;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import p551rc.AbstractC20725a;
import p551rc.AbstractC20728d;

/* renamed from: sc.b */
/* loaded from: classes4.dex */
public class C21506b implements InterfaceC21505a {

    /* renamed from: a */
    public InterfaceC21507c f63764a;

    /* renamed from: b */
    public InterfaceC21507c f63765b;

    /* renamed from: c */
    public AtomicBoolean f63766c = new AtomicBoolean(false);

    @Override // sc.InterfaceC21505a
    /* renamed from: a */
    public synchronized boolean mo69021a() {
        AbstractC20728d.m66348f("MultiProcessServiceImpl", "initialize. initialized=" + this.f63766c.get());
        if (this.f63766c.get()) {
            return true;
        }
        try {
            m69028h();
            AbstractC20728d.m66348f("MultiProcessServiceImpl", "multiProcessClient=" + this.f63764a);
            InterfaceC21507c interfaceC21507c = this.f63764a;
            if (interfaceC21507c != null) {
                interfaceC21507c.mo69029a();
                return true;
            }
            if (interfaceC21507c == null) {
                try {
                    C21508d c21508d = new C21508d();
                    this.f63764a = c21508d;
                    c21508d.mo69029a();
                } catch (Throwable unused) {
                }
            }
            this.f63766c.set(true);
            return false;
        } catch (Throwable th2) {
            try {
                AbstractC20728d.m66351i("MultiProcessServiceImpl", th2.getMessage(), th2);
                AbstractC20725a.m66328c("ServiceAlarm", "MultiProcessServiceImpl.initialize", th2.getMessage(), Log.getStackTraceString(th2));
                if (this.f63764a == null) {
                    try {
                        C21508d c21508d2 = new C21508d();
                        this.f63764a = c21508d2;
                        c21508d2.mo69029a();
                    } catch (Throwable unused2) {
                    }
                }
                this.f63766c.set(true);
                return false;
            } finally {
                if (this.f63764a == null) {
                    try {
                        C21508d c21508d3 = new C21508d();
                        this.f63764a = c21508d3;
                        c21508d3.mo69029a();
                    } catch (Throwable unused3) {
                    }
                }
                this.f63766c.set(true);
            }
        }
    }

    @Override // sc.InterfaceC21505a
    /* renamed from: b */
    public VariationSet mo69022b(String str, String str2, Map map, boolean z11, Object obj) {
        if (!this.f63766c.get()) {
            AbstractC20728d.m66357o("MultiProcessServiceImpl", "请先调用 initialize() 方法初始化MultiProcessServiceImpl。");
            return null;
        }
        InterfaceC21507c interfaceC21507c = this.f63764a;
        if (interfaceC21507c != null) {
            return interfaceC21507c.mo69030b(str, str2, map, z11, obj);
        }
        return null;
    }

    @Override // sc.InterfaceC21505a
    /* renamed from: c */
    public void mo69023c(Debug debug) {
        if (!this.f63766c.get()) {
            AbstractC20728d.m66355m("MultiProcessServiceImpl", "请先调用 initialize() 方法初始化MultiProcessServiceImpl。");
            return;
        }
        InterfaceC21507c interfaceC21507c = this.f63764a;
        if (interfaceC21507c != null) {
            interfaceC21507c.mo69031c(debug);
        }
    }

    @Override // sc.InterfaceC21505a
    /* renamed from: d */
    public boolean mo69024d(String str, Object obj) {
        if (!this.f63766c.get()) {
            AbstractC20728d.m66357o("MultiProcessServiceImpl", "请先调用 initialize() 方法初始化MultiProcessServiceImpl。");
            return false;
        }
        InterfaceC21507c interfaceC21507c = this.f63764a;
        if (interfaceC21507c != null) {
            return interfaceC21507c.mo69032d(str, obj);
        }
        return false;
    }

    @Override // sc.InterfaceC21505a
    /* renamed from: e */
    public String mo69025e() {
        if (!this.f63766c.get()) {
            AbstractC20728d.m66357o("MultiProcessServiceImpl", "请先调用 initialize() 方法初始化MultiProcessServiceImpl。");
            return null;
        }
        InterfaceC21507c interfaceC21507c = this.f63764a;
        if (interfaceC21507c != null) {
            return interfaceC21507c.mo69033e();
        }
        return null;
    }

    @Override // sc.InterfaceC21505a
    /* renamed from: f */
    public void mo69026f(String str, String str2, String str3, String str4) {
        if (!this.f63766c.get()) {
            AbstractC20728d.m66355m("MultiProcessServiceImpl", "请先调用 initialize() 方法初始化MultiProcessServiceImpl。");
            return;
        }
        InterfaceC21507c interfaceC21507c = this.f63764a;
        if (interfaceC21507c != null) {
            interfaceC21507c.mo69034f(str, str2, str3, str4);
        }
    }

    @Override // sc.InterfaceC21505a
    /* renamed from: g */
    public void mo69027g(int i11, Bundle bundle) {
        if (!this.f63766c.get()) {
            AbstractC20728d.m66355m("MultiProcessServiceImpl", "请先调用 initialize() 方法初始化MultiProcessServiceImpl。");
            return;
        }
        InterfaceC21507c interfaceC21507c = this.f63765b;
        if (interfaceC21507c != null) {
            interfaceC21507c.mo69035g(i11, bundle);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007d  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final sc.InterfaceC21507c m69028h() {
        /*
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "createMultiProcessClientIfNotExist. multiProcessClient="
            r0.append(r1)
            sc.c r1 = r4.f63764a
            r0.append(r1)
            java.lang.String r1 = ",isMultiProcessEnable="
            r0.append(r1)
            mc.b r1 = mc.C19089b.m61191i()
            boolean r1 = r1.m61208r()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "MultiProcessServiceImpl"
            p551rc.AbstractC20728d.m66348f(r1, r0)
            sc.c r0 = r4.f63764a
            if (r0 == 0) goto L2d
            return r0
        L2d:
            mc.b r0 = mc.C19089b.m61191i()
            boolean r0 = r0.m61208r()
            if (r0 == 0) goto L9a
            java.lang.Class<sc.b> r0 = sc.C21506b.class
            java.lang.ClassLoader r0 = r0.getClassLoader()
            java.lang.String r2 = "com.alibaba.ut.abtest.multiprocess.UTABMultiProcessClientImpl"
            java.lang.Class r0 = com.alibaba.p065ut.abtest.internal.util.ClassUtils.m18938b(r2, r0)
            if (r0 == 0) goto L54
            java.lang.Object r0 = r0.newInstance()     // Catch: java.lang.Throwable -> L4c
            sc.c r0 = (sc.InterfaceC21507c) r0     // Catch: java.lang.Throwable -> L4c
            goto L55
        L4c:
            r0 = move-exception
            java.lang.String r2 = r0.getMessage()
            p551rc.AbstractC20728d.m66356n(r1, r2, r0)
        L54:
            r0 = 0
        L55:
            mc.b r2 = mc.C19089b.m61191i()
            android.content.Context r2 = r2.m61193b()
            boolean r2 = p551rc.AbstractC20732h.m66390d(r2)
            if (r2 == 0) goto L7d
            sc.d r2 = new sc.d
            r2.<init>()
            r4.f63764a = r2
            if (r0 == 0) goto L77
            java.lang.String r2 = "主进程注册多进程通信成功"
            p551rc.AbstractC20728d.m66348f(r1, r2)
            r4.f63765b = r0
            r0.mo69029a()
            goto L9a
        L77:
            java.lang.String r0 = "主进程注册多进程通信失败"
            p551rc.AbstractC20728d.m66355m(r1, r0)
            goto L9a
        L7d:
            r4.f63764a = r0
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "子进程注册多进程通信"
            r2.append(r3)
            if (r0 != 0) goto L8e
            java.lang.String r0 = "失败"
            goto L90
        L8e:
            java.lang.String r0 = "成功"
        L90:
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            p551rc.AbstractC20728d.m66348f(r1, r0)
        L9a:
            sc.c r0 = r4.f63764a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: sc.C21506b.m69028h():sc.c");
    }
}
