package n80;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: n80.b */
/* loaded from: classes4.dex */
public final class C19402b {

    /* renamed from: a */
    public final String f56905a;

    public /* synthetic */ C19402b(String str) {
        this.f56905a = str;
    }

    /* renamed from: a */
    public static final /* synthetic */ C19402b m62163a(String str) {
        return new C19402b(str);
    }

    /* renamed from: b */
    public static String m62164b(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return value;
    }

    /* renamed from: c */
    public static boolean m62165c(String str, Object obj) {
        return (obj instanceof C19402b) && Intrinsics.areEqual(str, ((C19402b) obj).m62168f());
    }

    /* renamed from: d */
    public static int m62166d(String str) {
        return str.hashCode();
    }

    /* renamed from: e */
    public static String m62167e(String str) {
        return "RedirectId(value=" + str + ")";
    }

    public boolean equals(Object obj) {
        return m62165c(this.f56905a, obj);
    }

    /* renamed from: f */
    public final /* synthetic */ String m62168f() {
        return this.f56905a;
    }

    public int hashCode() {
        return m62166d(this.f56905a);
    }

    public String toString() {
        return m62167e(this.f56905a);
    }
}
