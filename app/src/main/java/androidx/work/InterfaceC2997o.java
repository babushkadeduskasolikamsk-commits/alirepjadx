package androidx.work;

import com.google.common.util.concurrent.InterfaceFutureC11769o;

/* renamed from: androidx.work.o */
/* loaded from: classes.dex */
public interface InterfaceC2997o {

    /* renamed from: a */
    public static final b.c f10881a;

    /* renamed from: b */
    public static final b.C23517b f10882b;

    /* renamed from: androidx.work.o$b */
    public static abstract class b {

        /* renamed from: androidx.work.o$b$a */
        public static final class a extends b {

            /* renamed from: a */
            public final Throwable f10883a;

            public a(Throwable th2) {
                this.f10883a = th2;
            }

            /* renamed from: a */
            public Throwable m14065a() {
                return this.f10883a;
            }

            public String toString() {
                return "FAILURE (" + this.f10883a.getMessage() + ")";
            }
        }

        /* renamed from: androidx.work.o$b$b, reason: collision with other inner class name */
        public static final class C23517b extends b {
            public String toString() {
                return "IN_PROGRESS";
            }

            public C23517b() {
            }
        }

        /* renamed from: androidx.work.o$b$c */
        public static final class c extends b {
            public String toString() {
                return "SUCCESS";
            }

            public c() {
            }
        }
    }

    static {
        f10881a = new b.c();
        f10882b = new b.C23517b();
    }

    InterfaceFutureC11769o getResult();
}
