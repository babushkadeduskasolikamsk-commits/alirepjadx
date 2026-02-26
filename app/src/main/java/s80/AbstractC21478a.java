package s80;

import androidx.paging.AbstractC2394o;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import o60.AbstractC19579b;
import o60.InterfaceC19582e;

/* renamed from: s80.a */
/* loaded from: classes4.dex */
public abstract class AbstractC21478a extends AbstractC19579b {

    /* renamed from: a */
    public final String f63673a;

    /* renamed from: b */
    public final Map f63674b;

    /* renamed from: c */
    public final String f63675c;

    /* renamed from: s80.a$a */
    public static final class a extends AbstractC21478a implements InterfaceC19582e {

        /* renamed from: d */
        public final String f63676d;

        public a(String str) {
            super("got_redirect_id", MapsKt.mapOf(TuplesKt.m57998to("redirect_id", String.valueOf(str))), "Получили redirect_id с бэкенда");
            this.f63676d = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.areEqual(this.f63676d, ((a) obj).f63676d);
        }

        public int hashCode() {
            String str = this.f63676d;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return "GotRedirectId(redirectId=" + this.f63676d + ")";
        }
    }

    /* renamed from: s80.a$b */
    public static final class b extends AbstractC21478a implements InterfaceC19582e {

        /* renamed from: d */
        public static final b f63677d = new b();

        public b() {
            super("open_account_manager", null, "Ушли в account manager на оплату", 2, null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof b);
        }

        public int hashCode() {
            return -792982420;
        }

        public String toString() {
            return "OpenAccountManager";
        }
    }

    /* renamed from: s80.a$c */
    public static final class c extends AbstractC21478a implements InterfaceC19582e {

        /* renamed from: d */
        public static final c f63678d = new c();

        public c() {
            super("open_chrome_tab", null, "Ушли в хромтабу на оплату", 2, null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof c);
        }

        public int hashCode() {
            return -801455217;
        }

        public String toString() {
            return "OpenChromeTab";
        }
    }

    /* renamed from: s80.a$d */
    public static final class d extends AbstractC21478a implements InterfaceC19582e {

        /* renamed from: d */
        public final boolean f63679d;

        public d(boolean z11) {
            super("return_from_web", MapsKt.mapOf(TuplesKt.m57998to("by_deep_link", String.valueOf(z11))), "Вернулись в апп мерча");
            this.f63679d = z11;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof d) && this.f63679d == ((d) obj).f63679d;
        }

        public int hashCode() {
            return AbstractC2394o.m11299a(this.f63679d);
        }

        public String toString() {
            return "ReturnFromWeb(byDeeplink=" + this.f63679d + ")";
        }
    }

    public /* synthetic */ AbstractC21478a(String str, Map map, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i11 & 2) != 0 ? MapsKt.emptyMap() : map, str2);
    }

    @Override // o60.AbstractC19579b
    /* renamed from: a */
    public Map mo48054a() {
        return this.f63674b;
    }

    @Override // o60.AbstractC19579b
    /* renamed from: c */
    public String mo48055c() {
        return this.f63673a;
    }

    public AbstractC21478a(String name, Map additionalParams, String description) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(additionalParams, "additionalParams");
        Intrinsics.checkNotNullParameter(description, "description");
        this.f63673a = name;
        this.f63674b = additionalParams;
        this.f63675c = description;
    }
}
