package p374ku;

import com.aliexpress.service.config.IAppConfig;

/* renamed from: ku.e */
/* loaded from: classes.dex */
public class C18780e {

    /* renamed from: c */
    public static C18780e f54409c = new C18780e();

    /* renamed from: a */
    public InterfaceC18781f f54410a;

    /* renamed from: b */
    public IAppConfig f54411b;

    /* renamed from: b */
    public static C18780e m60429b() {
        return f54409c;
    }

    /* renamed from: a */
    public IAppConfig m60430a() {
        return this.f54411b;
    }

    /* renamed from: c */
    public InterfaceC18781f m60431c() {
        return this.f54410a;
    }

    /* renamed from: d */
    public synchronized void m60432d(InterfaceC18781f interfaceC18781f, IAppConfig iAppConfig) {
        this.f54410a = interfaceC18781f;
        this.f54411b = iAppConfig;
    }
}
