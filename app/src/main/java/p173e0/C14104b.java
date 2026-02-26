package p173e0;

/* renamed from: e0.b */
/* loaded from: classes3.dex */
public class C14104b {

    /* renamed from: b */
    public static C14104b f41682b = null;

    /* renamed from: c */
    public static int f41683c = 4096;

    /* renamed from: a */
    public a f41684a = null;

    /* renamed from: e0.b$a */
    public static class a {

        /* renamed from: a */
        public byte[] f41685a;

        /* renamed from: b */
        public boolean f41686b = false;

        public a() {
            this.f41685a = null;
            this.f41685a = new byte[C14104b.f41683c];
        }

        /* renamed from: c */
        public void m49822c(boolean z11) {
            this.f41686b = z11;
        }
    }

    /* renamed from: a */
    public static C14104b m49817a() {
        if (f41682b == null) {
            f41682b = new C14104b();
        }
        return f41682b;
    }

    /* renamed from: b */
    public a m49818b() {
        if (this.f41684a == null) {
            this.f41684a = new a();
        }
        return this.f41684a;
    }

    /* renamed from: c */
    public void m49819c() {
        a aVar = this.f41684a;
        if (aVar != null || aVar.f41686b) {
            a aVar2 = this.f41684a;
            aVar2.f41685a = null;
            aVar2.f41686b = false;
            this.f41684a = null;
        }
    }
}
