package bz;

import java.util.Set;
import p797yy.C23271c;
import p797yy.InterfaceC23275g;
import p797yy.InterfaceC23276h;
import p797yy.InterfaceC23277i;

/* renamed from: bz.q */
/* loaded from: classes.dex */
public final class C3486q implements InterfaceC23277i {

    /* renamed from: a */
    public final Set f12144a;

    /* renamed from: b */
    public final AbstractC3485p f12145b;

    /* renamed from: c */
    public final InterfaceC3489t f12146c;

    public C3486q(Set set, AbstractC3485p abstractC3485p, InterfaceC3489t interfaceC3489t) {
        this.f12144a = set;
        this.f12145b = abstractC3485p;
        this.f12146c = interfaceC3489t;
    }

    @Override // p797yy.InterfaceC23277i
    /* renamed from: a */
    public InterfaceC23276h mo15443a(String str, Class cls, C23271c c23271c, InterfaceC23275g interfaceC23275g) {
        if (this.f12144a.contains(c23271c)) {
            return new C3488s(this.f12145b, str, c23271c, interfaceC23275g, this.f12146c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", c23271c, this.f12144a));
    }
}
