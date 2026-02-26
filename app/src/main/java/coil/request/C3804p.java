package coil.request;

import coil.util.AbstractC3819c;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: coil.request.p */
/* loaded from: classes3.dex */
public final class C3804p {

    /* renamed from: b */
    public static final a f13082b = new a(null);

    /* renamed from: c */
    public static final C3804p f13083c = new C3804p(MapsKt.emptyMap());

    /* renamed from: a */
    public final Map f13084a;

    /* renamed from: coil.request.p$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final C3804p m16474a(Map map) {
            return new C3804p(AbstractC3819c.m16513b(map), null);
        }

        public a() {
        }
    }

    public /* synthetic */ C3804p(Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this(map);
    }

    /* renamed from: a */
    public final Map m16473a() {
        return this.f13084a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3804p) && Intrinsics.areEqual(this.f13084a, ((C3804p) obj).f13084a);
    }

    public int hashCode() {
        return this.f13084a.hashCode();
    }

    public String toString() {
        return "Tags(tags=" + this.f13084a + ')';
    }

    public C3804p(Map map) {
        this.f13084a = map;
    }
}
