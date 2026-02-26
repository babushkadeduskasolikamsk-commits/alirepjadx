package coil.request;

import android.support.v4.media.AbstractC0272a;
import coil.util.AbstractC3819c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: coil.request.l */
/* loaded from: classes3.dex */
public final class C3800l implements Iterable, KMappedMarker {

    /* renamed from: b */
    public static final b f13068b = new b(null);

    /* renamed from: c */
    public static final C3800l f13069c = new C3800l();

    /* renamed from: a */
    public final Map f13070a;

    /* renamed from: coil.request.l$a */
    public static final class a {

        /* renamed from: a */
        public final Map f13071a;

        public a(C3800l c3800l) {
            this.f13071a = MapsKt.toMutableMap(c3800l.f13070a);
        }

        /* renamed from: a */
        public final C3800l m16463a() {
            return new C3800l(AbstractC3819c.m16513b(this.f13071a), null);
        }
    }

    /* renamed from: coil.request.l$b */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public b() {
        }
    }

    public /* synthetic */ C3800l(Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this(map);
    }

    /* renamed from: d */
    public final Map m16460d() {
        if (isEmpty()) {
            return MapsKt.emptyMap();
        }
        Map map = this.f13070a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = map.entrySet().iterator();
        if (!it.hasNext()) {
            return linkedHashMap;
        }
        AbstractC0272a.m854a(((Map.Entry) it.next()).getValue());
        throw null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3800l) && Intrinsics.areEqual(this.f13070a, ((C3800l) obj).f13070a);
    }

    /* renamed from: f */
    public final a m16461f() {
        return new a(this);
    }

    public int hashCode() {
        return this.f13070a.hashCode();
    }

    /* renamed from: i */
    public final Object m16462i(String str) {
        AbstractC0272a.m854a(this.f13070a.get(str));
        return null;
    }

    public final boolean isEmpty() {
        return this.f13070a.isEmpty();
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        Map map = this.f13070a;
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            AbstractC0272a.m854a(entry.getValue());
            arrayList.add(TuplesKt.m57998to(str, null));
        }
        return arrayList.iterator();
    }

    public String toString() {
        return "Parameters(entries=" + this.f13070a + ')';
    }

    public C3800l(Map map) {
        this.f13070a = map;
    }

    public C3800l() {
        this(MapsKt.emptyMap());
    }
}
