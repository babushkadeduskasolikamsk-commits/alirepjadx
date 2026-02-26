package p736x8;

import com.aliexpress.aer.login.user.data.C7039f;
import com.aliexpress.service.app.AbstractC8160a;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import p261h8.AbstractC15061f;
import p546r7.AbstractC20679a;

/* renamed from: x8.e */
/* loaded from: classes4.dex */
public final class C22935e {

    /* renamed from: a */
    public static final C22935e f67902a = new C22935e();

    /* renamed from: a */
    public final Map m72739a(String str, String str2, String str3, String str4) {
        Map mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.m57998to("ae_page_area", "footer"), TuplesKt.m57998to("deviceId", AbstractC20679a.m66169c(AbstractC8160a.m30717b())), TuplesKt.m57998to(DictionaryKeys.V2_PAGENAME, str), TuplesKt.m57998to("ae_button_type", str2), TuplesKt.m57998to("spm-cnt", "a2g2l." + str3 + ".footer." + str4));
        try {
            mapMutableMapOf.put("memberSeq", String.valueOf(C7039f.f22165a.m26850i().memberSeq));
            return mapMutableMapOf;
        } catch (Throwable unused) {
            AbstractC15061f.m52608a("FooterAnalytics", "error when get memSeq", new Object[0]);
            return mapMutableMapOf;
        }
    }

    /* renamed from: b */
    public final Map m72740b(String page, String spmB) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(spmB, "spmB");
        return m72739a(page, "account_tab", spmB, "account_tab");
    }

    /* renamed from: c */
    public final Map m72741c(String page, String spmB) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(spmB, "spmB");
        return m72739a(page, "big_save_tab", spmB, "big_save_tab");
    }

    /* renamed from: d */
    public final Map m72742d(String page, String spmB) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(spmB, "spmB");
        return m72739a(page, "cart_tab", spmB, "cart_tab");
    }

    /* renamed from: e */
    public final Map m72743e(String page, String spmB) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(spmB, "spmB");
        return m72739a(page, "category_tab", spmB, "category_tab");
    }

    /* renamed from: f */
    public final Map m72744f(String page, String spmB) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(spmB, "spmB");
        return m72739a(page, "choice_tab", spmB, "choice_tab");
    }

    /* renamed from: g */
    public final Map m72745g(String page, String spmB) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(spmB, "spmB");
        return m72739a(page, "disneyland_tab", spmB, "disneyland_tab");
    }

    /* renamed from: h */
    public final Map m72746h(String page, String spmB) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(spmB, "spmB");
        return m72739a(page, "home_tab", spmB, "home_tab");
    }

    /* renamed from: i */
    public final Map m72747i(String page, String spmB) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(spmB, "spmB");
        return m72739a(page, "main_venue_tab", spmB, "main_venue_tab");
    }
}
