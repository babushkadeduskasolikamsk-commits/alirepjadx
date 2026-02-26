package p729x1;

import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.impl.C1022d2;
import androidx.camera.core.impl.C1026e2;
import androidx.camera.core.impl.C1034g2;
import androidx.camera.core.impl.InterfaceC1018c2;
import androidx.camera.core.impl.utils.executor.AbstractC1101a;
import androidx.core.util.InterfaceC1607b;

/* renamed from: x1.c */
/* loaded from: classes3.dex */
public abstract class AbstractC22873c {

    /* renamed from: a */
    public static volatile C1034g2 f67789a;

    static {
        C1026e2.m4078b().m4080c(AbstractC1101a.m4330a(), new InterfaceC1607b() { // from class: x1.b
            @Override // androidx.core.util.InterfaceC1607b
            public final void accept(Object obj) {
                AbstractC22873c.m72508a((C1022d2) obj);
            }
        });
    }

    /* renamed from: a */
    public static /* synthetic */ void m72508a(C1022d2 c1022d2) {
        f67789a = new C1034g2(AbstractC22874d.m72511a(c1022d2));
        AbstractC0967c1.m3806a("DeviceQuirks", "video DeviceQuirks = " + C1034g2.m4098d(f67789a));
    }

    /* renamed from: b */
    public static InterfaceC1018c2 m72509b(Class cls) {
        return f67789a.m4100b(cls);
    }

    /* renamed from: c */
    public static C1034g2 m72510c() {
        return f67789a;
    }
}
