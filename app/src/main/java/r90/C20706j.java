package r90;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: r90.j */
/* loaded from: classes4.dex */
public final class C20706j {

    /* renamed from: b */
    public static final a f60955b = new a(null);

    /* renamed from: a */
    public final List f60956a;

    /* renamed from: r90.j$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final C20706j m66266a(Object obj) {
            if (obj instanceof Map) {
                Object obj2 = ((Map) obj).get("points");
                List list = obj2 instanceof List ? (List) obj2 : null;
                if (list != null) {
                    ArrayList arrayList = new ArrayList();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        C20704h c20704hM66261a = C20704h.f60949c.m66261a(it.next());
                        if (c20704hM66261a != null) {
                            arrayList.add(c20704hM66261a);
                        }
                    }
                    return new C20706j(arrayList);
                }
            }
            return null;
        }

        public a() {
        }
    }

    public C20706j(List points) {
        Intrinsics.checkNotNullParameter(points, "points");
        this.f60956a = points;
    }

    /* renamed from: a */
    public final List m66265a() {
        return this.f60956a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C20706j) && Intrinsics.areEqual(this.f60956a, ((C20706j) obj).f60956a);
    }

    public int hashCode() {
        return this.f60956a.hashCode();
    }

    public String toString() {
        return "Polyline(points=" + this.f60956a + ")";
    }
}
