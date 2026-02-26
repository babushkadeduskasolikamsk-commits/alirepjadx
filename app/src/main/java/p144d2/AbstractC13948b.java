package p144d2;

import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.impl.C1022d2;
import androidx.camera.core.impl.C1026e2;
import androidx.camera.core.impl.C1034g2;
import androidx.camera.core.impl.InterfaceC1018c2;
import androidx.camera.core.impl.utils.executor.AbstractC1101a;
import androidx.core.util.InterfaceC1607b;

/* renamed from: d2.b */
/* loaded from: classes3.dex */
public abstract class AbstractC13948b {

    /* renamed from: a */
    public static volatile C1034g2 f41380a;

    static {
        C1026e2.m4078b().m4080c(AbstractC1101a.m4330a(), new InterfaceC1607b() { // from class: d2.a
            @Override // androidx.core.util.InterfaceC1607b
            public final void accept(Object obj) {
                AbstractC13948b.m49386a((C1022d2) obj);
            }
        });
    }

    /* renamed from: a */
    public static /* synthetic */ void m49386a(C1022d2 c1022d2) {
        f41380a = new C1034g2(AbstractC13949c.m49388a(c1022d2));
        AbstractC0967c1.m3806a("DeviceQuirks", "view DeviceQuirks = " + C1034g2.m4098d(f41380a));
    }

    /* renamed from: b */
    public static InterfaceC1018c2 m49387b(Class cls) {
        return f41380a.m4100b(cls);
    }
}
