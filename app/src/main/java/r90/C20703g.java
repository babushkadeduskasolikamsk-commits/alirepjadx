package r90;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: r90.g */
/* loaded from: classes4.dex */
public final class C20703g {

    /* renamed from: b */
    public static final a f60947b = new a(null);

    /* renamed from: a */
    public final List f60948a;

    /* renamed from: r90.g$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final C20703g m66257a(Object obj) {
            if (obj instanceof Map) {
                Object obj2 = ((Map) obj).get("polygons");
                List list = obj2 instanceof List ? (List) obj2 : null;
                if (list != null) {
                    ArrayList arrayList = new ArrayList();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        C20705i c20705iM66264a = C20705i.f60952c.m66264a(it.next());
                        if (c20705iM66264a != null) {
                            arrayList.add(c20705iM66264a);
                        }
                    }
                    return new C20703g(arrayList);
                }
            }
            return null;
        }

        public a() {
        }
    }

    public C20703g(List polygons) {
        Intrinsics.checkNotNullParameter(polygons, "polygons");
        this.f60948a = polygons;
    }

    /* renamed from: a */
    public final List m66256a() {
        return this.f60948a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C20703g) && Intrinsics.areEqual(this.f60948a, ((C20703g) obj).f60948a);
    }

    public int hashCode() {
        return this.f60948a.hashCode();
    }

    public String toString() {
        return "MultiPolygon(polygons=" + this.f60948a + ")";
    }
}
