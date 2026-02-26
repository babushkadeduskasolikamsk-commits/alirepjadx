package x80;

import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import o60.AbstractC19579b;
import o60.InterfaceC19582e;

/* renamed from: x80.g */
/* loaded from: classes4.dex */
public abstract class AbstractC22945g extends AbstractC19579b implements InterfaceC19582e {

    /* renamed from: d */
    public static final c f67928d = new c(null);

    /* renamed from: a */
    public final String f67929a;

    /* renamed from: b */
    public final String f67930b;

    /* renamed from: c */
    public final Map f67931c;

    /* renamed from: x80.g$a */
    public static final class a extends AbstractC22945g {

        /* renamed from: e */
        public final String f67932e;

        /* renamed from: f */
        public final List f67933f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String appName, List appsList) {
            super(null, null, MapsKt.mapOf(TuplesKt.m57998to("type", "account_manager"), TuplesKt.m57998to("redirection_app_name", appName), TuplesKt.m57998to("installed_apps_list", CollectionsKt.joinToString$default(appsList, null, null, null, 0, null, null, 63, null))), 3, null);
            Intrinsics.checkNotNullParameter(appName, "appName");
            Intrinsics.checkNotNullParameter(appsList, "appsList");
            this.f67932e = appName;
            this.f67933f = appsList;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.f67932e, aVar.f67932e) && Intrinsics.areEqual(this.f67933f, aVar.f67933f);
        }

        public int hashCode() {
            return (this.f67932e.hashCode() * 31) + this.f67933f.hashCode();
        }

        public String toString() {
            return "AccountManager(appName=" + this.f67932e + ", appsList=" + this.f67933f + ")";
        }
    }

    /* renamed from: x80.g$b */
    public static final class b extends AbstractC22945g {

        /* renamed from: e */
        public final String f67934e;

        /* renamed from: f */
        public final List f67935f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String appName, List appsList) {
            super(null, null, MapsKt.mapOf(TuplesKt.m57998to("type", "web"), TuplesKt.m57998to("redirection_app_name", appName), TuplesKt.m57998to("installed_apps_list", CollectionsKt.joinToString$default(appsList, null, null, null, 0, null, null, 63, null))), 3, null);
            Intrinsics.checkNotNullParameter(appName, "appName");
            Intrinsics.checkNotNullParameter(appsList, "appsList");
            this.f67934e = appName;
            this.f67935f = appsList;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.areEqual(this.f67934e, bVar.f67934e) && Intrinsics.areEqual(this.f67935f, bVar.f67935f);
        }

        public int hashCode() {
            return (this.f67934e.hashCode() * 31) + this.f67935f.hashCode();
        }

        public String toString() {
            return "ChromeTab(appName=" + this.f67934e + ", appsList=" + this.f67935f + ")";
        }
    }

    /* renamed from: x80.g$c */
    public static final class c {
        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public c() {
        }
    }

    /* renamed from: x80.g$d */
    public static final class d extends AbstractC22945g {

        /* renamed from: e */
        public final String f67936e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String appName) {
            super(null, null, MapsKt.mapOf(TuplesKt.m57998to("type", "error"), TuplesKt.m57998to("redirection_app_name", appName)), 3, null);
            Intrinsics.checkNotNullParameter(appName, "appName");
            this.f67936e = appName;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof d) && Intrinsics.areEqual(this.f67936e, ((d) obj).f67936e);
        }

        public int hashCode() {
            return this.f67936e.hashCode();
        }

        public String toString() {
            return "Error(appName=" + this.f67936e + ")";
        }
    }

    /* renamed from: x80.g$e */
    public static final class e extends AbstractC22945g {

        /* renamed from: e */
        public final String f67937e;

        /* renamed from: f */
        public final List f67938f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String appName, List appsList) {
            super(null, null, MapsKt.mapOf(TuplesKt.m57998to("type", "native"), TuplesKt.m57998to("redirection_app_name", appName), TuplesKt.m57998to("installed_apps_list", CollectionsKt.joinToString$default(appsList, null, null, null, 0, null, null, 63, null))), 3, null);
            Intrinsics.checkNotNullParameter(appName, "appName");
            Intrinsics.checkNotNullParameter(appsList, "appsList");
            this.f67937e = appName;
            this.f67938f = appsList;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return Intrinsics.areEqual(this.f67937e, eVar.f67937e) && Intrinsics.areEqual(this.f67938f, eVar.f67938f);
        }

        public int hashCode() {
            return (this.f67937e.hashCode() * 31) + this.f67938f.hashCode();
        }

        public String toString() {
            return "Native(appName=" + this.f67937e + ", appsList=" + this.f67938f + ")";
        }
    }

    public /* synthetic */ AbstractC22945g(String str, String str2, Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, map);
    }

    @Override // o60.AbstractC19579b
    /* renamed from: a */
    public Map mo48054a() {
        return this.f67931c;
    }

    @Override // o60.AbstractC19579b
    /* renamed from: c */
    public String mo48055c() {
        return this.f67929a;
    }

    public /* synthetic */ AbstractC22945g(String str, String str2, Map map, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? "redirect_to_form" : str, (i11 & 2) != 0 ? "Выбрана платежная стратегия" : str2, map, null);
    }

    public AbstractC22945g(String str, String str2, Map map) {
        this.f67929a = str;
        this.f67930b = str2;
        this.f67931c = map;
    }
}
