package p822zo;

import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.alibaba.aliexpresshd.C4145R;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.aliexpress.aer.core.analytics.aer.AbstractC4737k;
import com.aliexpress.aer.login.user.data.C7039f;
import com.aliexpress.service.app.AbstractC8160a;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p546r7.AbstractC20679a;
import pe.C20168e;
import pe.C20171h;

/* renamed from: zo.b */
/* loaded from: classes4.dex */
public final class C23431b {

    /* renamed from: a */
    public static final C23431b f69820a = new C23431b();

    /* renamed from: a */
    public final Map m74149a(String str, String str2, String str3, String str4) {
        Map mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.m57998to("ae_page_area", "footer"), TuplesKt.m57998to("deviceId", AbstractC20679a.m66169c(AbstractC8160a.m30717b())), TuplesKt.m57998to(DictionaryKeys.V2_PAGENAME, str), TuplesKt.m57998to("ae_button_type", str2), TuplesKt.m57998to("spm-cnt", "a2g2l." + str3 + ".footer." + str4));
        LoginInfo loginInfoM26851j = C7039f.f22165a.m26851j();
        if (loginInfoM26851j != null) {
            mapMutableMapOf.put("memberSeq", String.valueOf(Long.valueOf(loginInfoM26851j.memberSeq).longValue()));
        }
        return mapMutableMapOf;
    }

    /* renamed from: b */
    public final a m74150b(int i11) {
        if (i11 == C4145R.c.f14133l) {
            return new a("Category", "category_tab", null, 4, null);
        }
        if (i11 == C4145R.c.f14132k) {
            return new a("Cart", "cart_tab", null, 4, null);
        }
        if (i11 == C4145R.c.f14138q) {
            return new a("Account", "account_tab", null, 4, null);
        }
        if (i11 == C4145R.c.f14136o) {
            return new a("Home", "home_tab", null, 4, null);
        }
        if (i11 == C4145R.c.f14135n) {
            return new a("Disneyland", "disneyland_tab", null, 4, null);
        }
        if (i11 == C4145R.c.f14137p) {
            return new a("MainVenue", "main_venue_tab", null, 4, null);
        }
        if (i11 == C4145R.c.f14131j) {
            return new a("MainVenue", "main_big_save", null, 4, null);
        }
        if (i11 == C4145R.c.f14134m) {
            return new a("Choice", "choice_tab", null, 4, null);
        }
        throw new IllegalArgumentException("Unknown id " + i11);
    }

    /* renamed from: c */
    public final void m74151c(a aVar, int i11, Map map) {
        AbstractC4737k.m19789b(new C20168e("click_tab", (C20171h) null, (Map) null, MapsKt.mutableMapOf(TuplesKt.m57998to("type", "tab"), TuplesKt.m57998to("pageArea", "footer"), TuplesKt.m57998to("spm", "footer." + aVar.m74156c()), TuplesKt.m57998to("tab", aVar.m74154a()), TuplesKt.m57998to("index", Integer.valueOf(i11))), map, (String) null, 38, (DefaultConstructorMarker) null));
    }

    /* renamed from: d */
    public final void m74152d(a aVar, String str) {
        String str2 = TrackUtil.curPage;
        if (str2 == null) {
            str2 = "Unknown";
        }
        TrackUtil.onUserClick(null, null, aVar.m74155b() + "Tab_Click", m74149a(str2, aVar.m74154a(), str, aVar.m74156c()));
    }

    /* renamed from: e */
    public final void m74153e(int i11, int i12, String spmB, Map map) {
        Intrinsics.checkNotNullParameter(spmB, "spmB");
        a aVarM74150b = m74150b(i11);
        m74151c(aVarM74150b, i12, map);
        m74152d(aVarM74150b, spmB);
    }

    /* renamed from: zo.b$a */
    public static final class a {

        /* renamed from: a */
        public final String f69821a;

        /* renamed from: b */
        public final String f69822b;

        /* renamed from: c */
        public final String f69823c;

        public a(String controlName, String buttonType, String spmD) {
            Intrinsics.checkNotNullParameter(controlName, "controlName");
            Intrinsics.checkNotNullParameter(buttonType, "buttonType");
            Intrinsics.checkNotNullParameter(spmD, "spmD");
            this.f69821a = controlName;
            this.f69822b = buttonType;
            this.f69823c = spmD;
        }

        /* renamed from: a */
        public final String m74154a() {
            return this.f69822b;
        }

        /* renamed from: b */
        public final String m74155b() {
            return this.f69821a;
        }

        /* renamed from: c */
        public final String m74156c() {
            return this.f69823c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.f69821a, aVar.f69821a) && Intrinsics.areEqual(this.f69822b, aVar.f69822b) && Intrinsics.areEqual(this.f69823c, aVar.f69823c);
        }

        public int hashCode() {
            return (((this.f69821a.hashCode() * 31) + this.f69822b.hashCode()) * 31) + this.f69823c.hashCode();
        }

        public String toString() {
            return "TabAnalyticsData(controlName=" + this.f69821a + ", buttonType=" + this.f69822b + ", spmD=" + this.f69823c + ")";
        }

        public /* synthetic */ a(String str, String str2, String str3, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i11 & 4) != 0 ? str2 : str3);
        }
    }
}
