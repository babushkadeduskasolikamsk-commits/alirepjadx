package p142d0;

import p317j0.C17378k;
import p317j0.InterfaceC17370c;

/* renamed from: d0.f */
/* loaded from: classes3.dex */
public abstract class AbstractC13873f implements InterfaceC13869b {
    /* renamed from: d */
    public C17378k mo49187d(InterfaceC17370c interfaceC17370c, String str) {
        return null;
    }

    /* renamed from: e */
    public boolean m49188e(InterfaceC17370c interfaceC17370c, String str) {
        return false;
    }

    @Override // p142d0.InterfaceC13869b
    public C13870c onEvent(int i11, C13868a c13868a, Object... objArr) {
        C13870c c13870c = new C13870c(false);
        if (i11 != 1008) {
            switch (i11) {
                case 1001:
                    m49185b(c13868a.f41215a, c13868a.f41216b);
                    break;
                case 1002:
                    mo49184a(c13868a.f41215a, c13868a.f41216b);
                    break;
                case 1003:
                    c13870c.f41218a = m49188e(c13868a.f41215a, c13868a.f41216b);
                    break;
                case 1005:
                    m49186c(c13868a.f41215a, ((Integer) objArr[0]).intValue(), (String) objArr[1], (String) objArr[2]);
                    break;
            }
            return c13870c;
        }
        C17378k c17378kMo49187d = mo49187d(c13868a.f41215a, c13868a.f41216b);
        if (c17378kMo49187d != null) {
            c13870c.f41218a = true;
            c13870c.f41219b = c17378kMo49187d;
        }
        return c13870c;
    }

    /* renamed from: a */
    public void mo49184a(InterfaceC17370c interfaceC17370c, String str) {
    }

    /* renamed from: b */
    public void m49185b(InterfaceC17370c interfaceC17370c, String str) {
    }

    /* renamed from: c */
    public void m49186c(InterfaceC17370c interfaceC17370c, int i11, String str, String str2) {
    }
}
