package r90;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: r90.i */
/* loaded from: classes4.dex */
public final class C20705i {

    /* renamed from: c */
    public static final a f60952c = new a(null);

    /* renamed from: a */
    public final C20706j f60953a;

    /* renamed from: b */
    public final List f60954b;

    /* renamed from: r90.i$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final C20705i m66264a(Object obj) {
            List listEmptyList;
            if (!(obj instanceof Map)) {
                return null;
            }
            Map map = (Map) obj;
            Object obj2 = map.get("innerRings");
            List list = obj2 instanceof List ? (List) obj2 : null;
            if (list != null) {
                listEmptyList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    C20706j c20706jM66266a = C20706j.f60955b.m66266a(it.next());
                    if (c20706jM66266a != null) {
                        listEmptyList.add(c20706jM66266a);
                    }
                }
            } else {
                listEmptyList = CollectionsKt.emptyList();
            }
            C20706j c20706jM66266a2 = C20706j.f60955b.m66266a(map.get("outerRing"));
            if (c20706jM66266a2 == null) {
                return null;
            }
            return new C20705i(c20706jM66266a2, listEmptyList);
        }

        public a() {
        }
    }

    public C20705i(C20706j outerRing, List innerRings) {
        Intrinsics.checkNotNullParameter(outerRing, "outerRing");
        Intrinsics.checkNotNullParameter(innerRings, "innerRings");
        this.f60953a = outerRing;
        this.f60954b = innerRings;
    }

    /* renamed from: a */
    public final List m66262a() {
        return this.f60954b;
    }

    /* renamed from: b */
    public final C20706j m66263b() {
        return this.f60953a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20705i)) {
            return false;
        }
        C20705i c20705i = (C20705i) obj;
        return Intrinsics.areEqual(this.f60953a, c20705i.f60953a) && Intrinsics.areEqual(this.f60954b, c20705i.f60954b);
    }

    public int hashCode() {
        return (this.f60953a.hashCode() * 31) + this.f60954b.hashCode();
    }

    public String toString() {
        return "Polygon(outerRing=" + this.f60953a + ", innerRings=" + this.f60954b + ")";
    }
}
