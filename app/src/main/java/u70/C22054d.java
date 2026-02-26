package u70;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: u70.d */
/* loaded from: classes4.dex */
public final class C22054d {

    /* renamed from: a */
    public final String f65540a;

    public /* synthetic */ C22054d(String str) {
        this.f65540a = str;
    }

    /* renamed from: a */
    public static final /* synthetic */ C22054d m70306a(String str) {
        return new C22054d(str);
    }

    /* renamed from: b */
    public static boolean m70307b(String str, Object obj) {
        return (obj instanceof C22054d) && Intrinsics.areEqual(str, ((C22054d) obj).m70310e());
    }

    /* renamed from: c */
    public static int m70308c(String str) {
        return str.hashCode();
    }

    /* renamed from: d */
    public static String m70309d(String str) {
        return "Id(value=" + str + ")";
    }

    /* renamed from: e */
    public final /* synthetic */ String m70310e() {
        return this.f65540a;
    }

    public boolean equals(Object obj) {
        return m70307b(this.f65540a, obj);
    }

    public int hashCode() {
        return m70308c(this.f65540a);
    }

    public String toString() {
        return m70309d(this.f65540a);
    }
}
