package p400lw;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: lw.e */
/* loaded from: classes.dex */
public final class C18991e {

    /* renamed from: a */
    public final List f55352a;

    public /* synthetic */ C18991e(List list) {
        this.f55352a = list;
    }

    /* renamed from: a */
    public static final /* synthetic */ C18991e m60936a(List list) {
        return new C18991e(list);
    }

    /* renamed from: b */
    public static List m60937b(List segments) {
        Intrinsics.checkNotNullParameter(segments, "segments");
        return segments;
    }

    /* renamed from: c */
    public static boolean m60938c(List list, Object obj) {
        return (obj instanceof C18991e) && Intrinsics.areEqual(list, ((C18991e) obj).m60942g());
    }

    /* renamed from: d */
    public static final boolean m60939d(List list, List list2) {
        return Intrinsics.areEqual(list, list2);
    }

    /* renamed from: e */
    public static int m60940e(List list) {
        return list.hashCode();
    }

    /* renamed from: f */
    public static String m60941f(List list) {
        return "Path(segments=" + list + ")";
    }

    public boolean equals(Object obj) {
        return m60938c(this.f55352a, obj);
    }

    /* renamed from: g */
    public final /* synthetic */ List m60942g() {
        return this.f55352a;
    }

    public int hashCode() {
        return m60940e(this.f55352a);
    }

    public String toString() {
        return m60941f(this.f55352a);
    }
}
