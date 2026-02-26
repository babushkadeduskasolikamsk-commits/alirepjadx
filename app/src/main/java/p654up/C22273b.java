package p654up;

/* renamed from: up.b */
/* loaded from: classes.dex */
public class C22273b implements InterfaceC22272a {

    /* renamed from: b */
    public static C22273b f66112b;

    /* renamed from: a */
    public InterfaceC22272a f66113a;

    /* renamed from: b */
    public static C22273b m70954b() {
        if (f66112b == null) {
            synchronized (C22273b.class) {
                try {
                    if (f66112b == null) {
                        f66112b = new C22273b();
                    }
                } finally {
                }
            }
        }
        return f66112b;
    }

    @Override // p654up.InterfaceC22272a
    /* renamed from: a */
    public void mo53001a(String str) {
        InterfaceC22272a interfaceC22272a = this.f66113a;
        if (interfaceC22272a != null) {
            interfaceC22272a.mo53001a(str);
        }
    }

    /* renamed from: c */
    public void m70955c(InterfaceC22272a interfaceC22272a) {
        this.f66113a = interfaceC22272a;
    }
}
