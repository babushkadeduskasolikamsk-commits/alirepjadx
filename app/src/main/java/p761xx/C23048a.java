package p761xx;

/* renamed from: xx.a */
/* loaded from: classes.dex */
public final class C23048a {

    /* renamed from: a */
    public final byte f68419a;

    public /* synthetic */ C23048a(byte b11) {
        this.f68419a = b11;
    }

    /* renamed from: a */
    public static final /* synthetic */ C23048a m73007a(byte b11) {
        return new C23048a(b11);
    }

    /* renamed from: c */
    public static boolean m73009c(byte b11, Object obj) {
        return (obj instanceof C23048a) && b11 == ((C23048a) obj).m73013g();
    }

    /* renamed from: d */
    public static final boolean m73010d(byte b11, byte b12) {
        return b11 == b12;
    }

    /* renamed from: f */
    public static String m73012f(byte b11) {
        return "NamespaceId(id=" + ((int) b11) + ")";
    }

    public boolean equals(Object obj) {
        return m73009c(this.f68419a, obj);
    }

    /* renamed from: g */
    public final /* synthetic */ byte m73013g() {
        return this.f68419a;
    }

    public int hashCode() {
        return m73011e(this.f68419a);
    }

    public String toString() {
        return m73012f(this.f68419a);
    }

    /* renamed from: b */
    public static byte m73008b(byte b11) {
        return b11;
    }

    /* renamed from: e */
    public static int m73011e(byte b11) {
        return b11;
    }
}
