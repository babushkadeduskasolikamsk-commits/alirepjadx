package p409m5;

/* renamed from: m5.e */
/* loaded from: classes.dex */
public abstract class AbstractC19039e {

    /* renamed from: a */
    public static volatile InterfaceC19036b f55487a;

    /* renamed from: m5.e$a */
    public static class a implements InterfaceC19036b {
        @Override // p409m5.InterfaceC19036b
        /* renamed from: a */
        public InterfaceC19035a mo61042a(String str) {
            return new C19037c(str);
        }

        @Override // p409m5.InterfaceC19036b
        /* renamed from: b */
        public InterfaceC19035a mo61043b(String str) {
            return new C19038d(str);
        }
    }

    /* renamed from: a */
    public static InterfaceC19036b m61044a() {
        if (f55487a == null) {
            f55487a = new a();
        }
        return f55487a;
    }
}
