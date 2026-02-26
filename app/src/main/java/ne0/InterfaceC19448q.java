package ne0;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: ne0.q */
/* loaded from: classes6.dex */
public interface InterfaceC19448q {

    /* renamed from: ne0.q$a */
    public static final class a implements InterfaceC19448q {

        /* renamed from: a */
        public final String f57061a;

        public /* synthetic */ a(String str) {
            this.f57061a = str;
        }

        /* renamed from: a */
        public static final /* synthetic */ a m62374a(String str) {
            return new a(str);
        }

        /* renamed from: b */
        public static String m62375b(String id2) {
            Intrinsics.checkNotNullParameter(id2, "id");
            return id2;
        }

        /* renamed from: c */
        public static boolean m62376c(String str, Object obj) {
            return (obj instanceof a) && Intrinsics.areEqual(str, ((a) obj).m62379f());
        }

        /* renamed from: d */
        public static int m62377d(String str) {
            return str.hashCode();
        }

        /* renamed from: e */
        public static String m62378e(String str) {
            return "Id(id=" + str + ")";
        }

        public boolean equals(Object obj) {
            return m62376c(this.f57061a, obj);
        }

        /* renamed from: f */
        public final /* synthetic */ String m62379f() {
            return this.f57061a;
        }

        public int hashCode() {
            return m62377d(this.f57061a);
        }

        public String toString() {
            return m62378e(this.f57061a);
        }
    }

    /* renamed from: ne0.q$b */
    public static final class b implements InterfaceC19448q {

        /* renamed from: a */
        public final String f57062a;

        public /* synthetic */ b(String str) {
            this.f57062a = str;
        }

        /* renamed from: a */
        public static final /* synthetic */ b m62380a(String str) {
            return new b(str);
        }

        /* renamed from: b */
        public static String m62381b(String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return name;
        }

        /* renamed from: c */
        public static boolean m62382c(String str, Object obj) {
            return (obj instanceof b) && Intrinsics.areEqual(str, ((b) obj).m62385f());
        }

        /* renamed from: d */
        public static int m62383d(String str) {
            return str.hashCode();
        }

        /* renamed from: e */
        public static String m62384e(String str) {
            return "Name(name=" + str + ")";
        }

        public boolean equals(Object obj) {
            return m62382c(this.f57062a, obj);
        }

        /* renamed from: f */
        public final /* synthetic */ String m62385f() {
            return this.f57062a;
        }

        public int hashCode() {
            return m62383d(this.f57062a);
        }

        public String toString() {
            return m62384e(this.f57062a);
        }
    }

    /* renamed from: ne0.q$c */
    public static final class c implements InterfaceC19448q {

        /* renamed from: a */
        public static final c f57063a = new c();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof c);
        }

        public int hashCode() {
            return 1562072529;
        }

        public String toString() {
            return "Self";
        }
    }
}
