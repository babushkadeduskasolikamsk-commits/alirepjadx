package p312iy;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: iy.b */
/* loaded from: classes4.dex */
public interface InterfaceC16882b {

    /* renamed from: iy.b$a */
    public static final class a implements InterfaceC16882b {

        /* renamed from: a */
        public final String f49322a;

        public /* synthetic */ a(String str) {
            this.f49322a = str;
        }

        /* renamed from: a */
        public static final /* synthetic */ a m55877a(String str) {
            return new a(str);
        }

        /* renamed from: b */
        public static String m55878b(String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return name;
        }

        /* renamed from: c */
        public static boolean m55879c(String str, Object obj) {
            return (obj instanceof a) && Intrinsics.areEqual(str, ((a) obj).m55882f());
        }

        /* renamed from: d */
        public static int m55880d(String str) {
            return str.hashCode();
        }

        /* renamed from: e */
        public static String m55881e(String str) {
            return "Asset(name=" + str + ")";
        }

        public boolean equals(Object obj) {
            return m55879c(this.f49322a, obj);
        }

        /* renamed from: f */
        public final /* synthetic */ String m55882f() {
            return this.f49322a;
        }

        public int hashCode() {
            return m55880d(this.f49322a);
        }

        public String toString() {
            return m55881e(this.f49322a);
        }
    }

    /* renamed from: iy.b$b */
    public static final class b implements InterfaceC16882b {

        /* renamed from: a */
        public final String f49323a;

        public /* synthetic */ b(String str) {
            this.f49323a = str;
        }

        /* renamed from: a */
        public static final /* synthetic */ b m55883a(String str) {
            return new b(str);
        }

        /* renamed from: b */
        public static String m55884b(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            return url;
        }

        /* renamed from: c */
        public static boolean m55885c(String str, Object obj) {
            return (obj instanceof b) && Intrinsics.areEqual(str, ((b) obj).m55888f());
        }

        /* renamed from: d */
        public static int m55886d(String str) {
            return str.hashCode();
        }

        /* renamed from: e */
        public static String m55887e(String str) {
            return "Url(url=" + str + ")";
        }

        public boolean equals(Object obj) {
            return m55885c(this.f49323a, obj);
        }

        /* renamed from: f */
        public final /* synthetic */ String m55888f() {
            return this.f49323a;
        }

        public int hashCode() {
            return m55886d(this.f49323a);
        }

        public String toString() {
            return m55887e(this.f49323a);
        }
    }
}
