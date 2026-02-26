package androidx.window.layout;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: androidx.window.layout.j */
/* loaded from: classes3.dex */
public interface InterfaceC2900j extends InterfaceC2895e {

    /* renamed from: androidx.window.layout.j$a */
    public static final class a {

        /* renamed from: b */
        public static final C23515a f10503b = new C23515a(null);

        /* renamed from: c */
        public static final a f10504c = new a("VERTICAL");

        /* renamed from: d */
        public static final a f10505d = new a("HORIZONTAL");

        /* renamed from: a */
        public final String f10506a;

        /* renamed from: androidx.window.layout.j$a$a, reason: collision with other inner class name */
        public static final class C23515a {
            public /* synthetic */ C23515a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public C23515a() {
            }
        }

        public a(String str) {
            this.f10506a = str;
        }

        public String toString() {
            return this.f10506a;
        }
    }

    /* renamed from: androidx.window.layout.j$b */
    public static final class b {

        /* renamed from: b */
        public static final a f10507b = new a(null);

        /* renamed from: c */
        public static final b f10508c = new b("FLAT");

        /* renamed from: d */
        public static final b f10509d = new b("HALF_OPENED");

        /* renamed from: a */
        public final String f10510a;

        /* renamed from: androidx.window.layout.j$b$a */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public a() {
            }
        }

        public b(String str) {
            this.f10510a = str;
        }

        public String toString() {
            return this.f10510a;
        }
    }

    /* renamed from: a */
    boolean mo13661a();

    /* renamed from: b */
    a mo13662b();
}
