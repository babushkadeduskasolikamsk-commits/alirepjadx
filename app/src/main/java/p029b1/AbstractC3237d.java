package p029b1;

import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.impl.C1022d2;
import androidx.camera.core.impl.C1026e2;
import androidx.camera.core.impl.C1034g2;
import androidx.camera.core.impl.InterfaceC1018c2;
import androidx.camera.core.impl.utils.executor.AbstractC1101a;
import androidx.core.util.InterfaceC1607b;

/* renamed from: b1.d */
/* loaded from: classes3.dex */
public abstract class AbstractC3237d {

    /* renamed from: a */
    public static volatile C1034g2 f11635a;

    static {
        C1026e2.m4078b().m4080c(AbstractC1101a.m4330a(), new InterfaceC1607b() { // from class: b1.c
            @Override // androidx.core.util.InterfaceC1607b
            public final void accept(Object obj) {
                AbstractC3237d.m14897a((C1022d2) obj);
            }
        });
    }

    /* renamed from: a */
    public static /* synthetic */ void m14897a(C1022d2 c1022d2) {
        f11635a = new C1034g2(AbstractC3238e.m14900a(c1022d2));
        AbstractC0967c1.m3806a("DeviceQuirks", "camera2 DeviceQuirks = " + C1034g2.m4098d(f11635a));
    }

    /* renamed from: b */
    public static InterfaceC1018c2 m14898b(Class cls) {
        return f11635a.m4100b(cls);
    }

    /* renamed from: c */
    public static C1034g2 m14899c() {
        return f11635a;
    }
}
