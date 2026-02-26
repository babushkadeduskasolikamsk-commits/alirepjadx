package x80;

import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import o60.AbstractC19579b;
import o60.InterfaceC19582e;

/* renamed from: x80.e */
/* loaded from: classes4.dex */
public abstract class AbstractC22943e extends AbstractC19579b implements InterfaceC19582e {

    /* renamed from: d */
    public static final b f67917d = new b(null);

    /* renamed from: a */
    public final String f67918a;

    /* renamed from: b */
    public final String f67919b;

    /* renamed from: c */
    public final Map f67920c;

    /* renamed from: x80.e$a */
    public static final class a extends AbstractC22943e {

        /* renamed from: e */
        public static final a f67921e = new a();

        public a() {
            super(null, null, MapsKt.mapOf(TuplesKt.m57998to("type", "Cancelled")), 3, null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof a);
        }

        public int hashCode() {
            return 1888644327;
        }

        public String toString() {
            return "Cancelled";
        }
    }

    /* renamed from: x80.e$b */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public b() {
        }
    }

    /* renamed from: x80.e$c */
    public static final class c extends AbstractC22943e {

        /* renamed from: e */
        public static final c f67922e = new c();

        public c() {
            super(null, null, MapsKt.mapOf(TuplesKt.m57998to("type", "Error")), 3, null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof c);
        }

        public int hashCode() {
            return 631001246;
        }

        public String toString() {
            return "Error";
        }
    }

    /* renamed from: x80.e$d */
    public static final class d extends AbstractC22943e {

        /* renamed from: e */
        public static final d f67923e = new d();

        public d() {
            super(null, null, MapsKt.mapOf(TuplesKt.m57998to("type", "Success")), 3, null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof d);
        }

        public int hashCode() {
            return 413626649;
        }

        public String toString() {
            return "Success";
        }
    }

    public /* synthetic */ AbstractC22943e(String str, String str2, Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, map);
    }

    @Override // o60.AbstractC19579b
    /* renamed from: a */
    public Map mo48054a() {
        return this.f67920c;
    }

    @Override // o60.AbstractC19579b
    /* renamed from: c */
    public String mo48055c() {
        return this.f67918a;
    }

    public /* synthetic */ AbstractC22943e(String str, String str2, Map map, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? "redirection_result" : str, (i11 & 2) != 0 ? "" : str2, map, null);
    }

    public AbstractC22943e(String str, String str2, Map map) {
        this.f67918a = str;
        this.f67919b = str2;
        this.f67920c = map;
    }
}
