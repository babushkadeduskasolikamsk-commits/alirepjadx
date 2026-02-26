package p597s1;

import androidx.camera.core.AbstractC0967c1;
import androidx.camera.extensions.impl.ExtensionVersionImpl;

/* renamed from: s1.c */
/* loaded from: classes3.dex */
public abstract class AbstractC21368c {

    /* renamed from: a */
    public static volatile AbstractC21368c f63301a;

    /* renamed from: s1.c$a */
    public static class a extends AbstractC21368c {
        @Override // p597s1.AbstractC21368c
        /* renamed from: c */
        public AbstractC21370e mo68565c() {
            return null;
        }
    }

    /* renamed from: s1.c$b */
    public static class b extends AbstractC21368c {

        /* renamed from: c */
        public static ExtensionVersionImpl f63302c;

        /* renamed from: b */
        public AbstractC21370e f63303b;

        public b() {
            if (f63302c == null) {
                f63302c = new ExtensionVersionImpl();
            }
            AbstractC21370e abstractC21370eM68571m = AbstractC21370e.m68571m(f63302c.checkApiVersion(C21367b.m68558a().m68561d()));
            if (abstractC21370eM68571m != null && C21367b.m68558a().m68560b().mo68555j() == abstractC21370eM68571m.mo68555j()) {
                this.f63303b = abstractC21370eM68571m;
            }
            AbstractC0967c1.m3806a("ExtenderVersion", "Selected vendor runtime: " + this.f63303b);
        }

        @Override // p597s1.AbstractC21368c
        /* renamed from: c */
        public AbstractC21370e mo68565c() {
            return this.f63303b;
        }
    }

    /* renamed from: a */
    public static AbstractC21368c m68562a() {
        if (f63301a != null) {
            return f63301a;
        }
        synchronized (AbstractC21368c.class) {
            if (f63301a == null) {
                try {
                    f63301a = new b();
                } catch (NoClassDefFoundError unused) {
                    AbstractC0967c1.m3806a("ExtenderVersion", "No versioning extender found. Falling back to default.");
                    f63301a = new a();
                }
            }
        }
        return f63301a;
    }

    /* renamed from: b */
    public static AbstractC21370e m68563b() {
        return m68562a().mo68565c();
    }

    /* renamed from: d */
    public static boolean m68564d(AbstractC21370e abstractC21370e) {
        return m68563b().m68572a(abstractC21370e.mo68555j(), abstractC21370e.mo68556k()) >= 0;
    }

    /* renamed from: c */
    public abstract AbstractC21370e mo68565c();
}
