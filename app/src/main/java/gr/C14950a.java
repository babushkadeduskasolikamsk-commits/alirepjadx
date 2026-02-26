package gr;

/* renamed from: gr.a */
/* loaded from: classes.dex */
public class C14950a implements InterfaceC14951b {

    /* renamed from: b */
    public static C14950a f44186b;

    /* renamed from: c */
    public static final Object f44187c = new Object();

    /* renamed from: d */
    public static boolean f44188d;

    /* renamed from: a */
    public InterfaceC14951b f44189a;

    /* renamed from: a */
    public static C14950a m52328a() {
        if (f44186b == null) {
            synchronized (C14950a.class) {
                try {
                    if (f44186b == null) {
                        f44186b = new C14950a();
                    }
                } finally {
                }
            }
        }
        return f44186b;
    }

    /* renamed from: b */
    public void m52329b(InterfaceC14951b interfaceC14951b) {
        if (f44188d) {
            return;
        }
        synchronized (f44187c) {
            try {
                if (!f44188d) {
                    if (interfaceC14951b == null) {
                        throw new ExceptionInInitializerError("IAbTestConfig can not be null");
                    }
                    this.f44189a = interfaceC14951b;
                    f44188d = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
