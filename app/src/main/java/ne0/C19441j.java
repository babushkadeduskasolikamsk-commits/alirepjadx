package ne0;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: ne0.j */
/* loaded from: classes3.dex */
public final class C19441j {

    /* renamed from: a */
    public final String f57052a;

    public /* synthetic */ C19441j(String str) {
        this.f57052a = str;
    }

    /* renamed from: a */
    public static final /* synthetic */ C19441j m62349a(String str) {
        return new C19441j(str);
    }

    /* renamed from: b */
    public static String m62350b(String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        return id2;
    }

    /* renamed from: c */
    public static boolean m62351c(String str, Object obj) {
        return (obj instanceof C19441j) && Intrinsics.areEqual(str, ((C19441j) obj).m62354f());
    }

    /* renamed from: d */
    public static int m62352d(String str) {
        return str.hashCode();
    }

    /* renamed from: e */
    public static String m62353e(String str) {
        return "ScreenId(id=" + str + ")";
    }

    public boolean equals(Object obj) {
        return m62351c(this.f57052a, obj);
    }

    /* renamed from: f */
    public final /* synthetic */ String m62354f() {
        return this.f57052a;
    }

    public int hashCode() {
        return m62352d(this.f57052a);
    }

    public String toString() {
        return m62353e(this.f57052a);
    }
}
