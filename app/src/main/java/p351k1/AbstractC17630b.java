package p351k1;

import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.impl.C1022d2;
import androidx.camera.core.impl.C1026e2;
import androidx.camera.core.impl.C1034g2;
import androidx.camera.core.impl.InterfaceC1018c2;
import androidx.camera.core.impl.utils.executor.AbstractC1101a;
import androidx.core.util.InterfaceC1607b;

/* renamed from: k1.b */
/* loaded from: classes3.dex */
public abstract class AbstractC17630b {

    /* renamed from: a */
    public static volatile C1034g2 f50819a;

    static {
        C1026e2.m4078b().m4080c(AbstractC1101a.m4330a(), new InterfaceC1607b() { // from class: k1.a
            @Override // androidx.core.util.InterfaceC1607b
            public final void accept(Object obj) {
                AbstractC17630b.m57507a((C1022d2) obj);
            }
        });
    }

    /* renamed from: a */
    public static /* synthetic */ void m57507a(C1022d2 c1022d2) {
        f50819a = new C1034g2(AbstractC17631c.m57510a(c1022d2));
        AbstractC0967c1.m3806a("DeviceQuirks", "core DeviceQuirks = " + C1034g2.m4098d(f50819a));
    }

    /* renamed from: b */
    public static InterfaceC1018c2 m57508b(Class cls) {
        return f50819a.m4100b(cls);
    }

    /* renamed from: c */
    public static C1034g2 m57509c() {
        return f50819a;
    }
}
