package p208f5;

/* renamed from: f5.c */
/* loaded from: classes3.dex */
public abstract class AbstractC14427c {

    /* renamed from: a */
    public static volatile InterfaceC14426b f42686a = new a(null);

    /* renamed from: f5.c$a */
    public static class a implements InterfaceC14426b {

        /* renamed from: a */
        public InterfaceC14426b f42687a;

        public a(InterfaceC14426b interfaceC14426b) {
            this.f42687a = interfaceC14426b;
        }

        @Override // p208f5.InterfaceC14426b
        /* renamed from: a */
        public void mo50826a(C14425a c14425a) {
            InterfaceC14426b interfaceC14426b = this.f42687a;
            if (interfaceC14426b != null) {
                interfaceC14426b.mo50826a(c14425a);
            }
        }
    }

    /* renamed from: a */
    public static InterfaceC14426b m50827a() {
        return f42686a;
    }

    /* renamed from: b */
    public static void m50828b(InterfaceC14426b interfaceC14426b) {
        f42686a = new a(interfaceC14426b);
    }
}
