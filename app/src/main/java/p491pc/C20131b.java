package p491pc;

import mc.C19089b;

/* renamed from: pc.b */
/* loaded from: classes4.dex */
public class C20131b extends AbstractC20134e {

    /* renamed from: b */
    public static C20131b f59069b;

    public C20131b() {
        super(new C20132c(C19089b.m61191i().m61193b()));
    }

    /* renamed from: k */
    public static synchronized C20131b m64526k() {
        try {
            if (f59069b == null) {
                f59069b = new C20131b();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f59069b;
    }
}
