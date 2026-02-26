package bm;

import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.aliexpress.aer.core.localization.tools.C4886a;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import com.taobao.tao.log.TLogConstant;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: bm.e */
/* loaded from: classes4.dex */
public final class C3431e implements InterfaceC3430d {

    /* renamed from: a */
    public final String f11992a;

    /* renamed from: b */
    public final String f11993b;

    /* renamed from: c */
    public final String f11994c;

    public C3431e(String pageId) {
        String language;
        Intrinsics.checkNotNullParameter(pageId, "pageId");
        this.f11992a = pageId;
        this.f11993b = "Notification";
        try {
            language = C4886a.m20336i(C4886a.m20334a()).getLanguage();
        } catch (Exception unused) {
            language = "en";
        }
        this.f11994c = language;
    }

    @Override // bm.InterfaceC3430d
    /* renamed from: a */
    public void mo15292a(boolean z11) {
        m15296e("Page_" + this.f11993b, "Page_Notification_Button-Сontinue_Click", this.f11992a, MapsKt.mutableMapOf(TuplesKt.m57998to("spm-cnt", "2g2l.notification.screen.1"), TuplesKt.m57998to("ae_page_type", "notification"), TuplesKt.m57998to("ae_object_type", "button"), TuplesKt.m57998to("ae_page_area", "screen"), TuplesKt.m57998to("ae_button_type", "click"), TuplesKt.m57998to("ae_click_behavior", m15294c(TuplesKt.m57998to("language", this.f11994c), TuplesKt.m57998to("status", (z11 ? "on" : TLogConstant.TLOG_MODULE_OFF).toString())))));
    }

    @Override // bm.InterfaceC3430d
    /* renamed from: b */
    public void mo15293b() {
        m15297f("Page_" + this.f11993b, "Page_Notification_Continue_Exposure", this.f11992a, MapsKt.mutableMapOf(TuplesKt.m57998to("spm-cnt", "2g2l.notification.screen.1"), TuplesKt.m57998to("exp_page", "notification"), TuplesKt.m57998to("exp_page_area", "screen"), TuplesKt.m57998to("exp_type", "button"), TuplesKt.m57998to("exp_attribute", m15294c(TuplesKt.m57998to("language", this.f11994c), TuplesKt.m57998to("status", TLogConstant.TLOG_MODULE_OFF)))));
    }

    /* renamed from: c */
    public final String m15294c(Pair... pairArr) {
        if (pairArr.length == 0) {
            String string = new JSONObject().toString();
            Intrinsics.checkNotNull(string);
            return string;
        }
        String string2 = new JSONObject(MapsKt.toMap(pairArr)).toString();
        Intrinsics.checkNotNull(string2);
        return string2;
    }

    /* renamed from: d */
    public final Map m15295d() {
        return MapsKt.mapOf(TuplesKt.m57998to(DictionaryKeys.V2_PAGENAME, this.f11993b), TuplesKt.m57998to("deviceId", AbstractC3429c.m15289d()), TuplesKt.m57998to("memberSeq", AbstractC3429c.m15290e()));
    }

    /* renamed from: e */
    public final void m15296e(String str, String str2, String str3, Map map) {
        map.putAll(m15295d());
        TrackUtil.commitClickEvent(str, str2, str3, map);
    }

    /* renamed from: f */
    public final void m15297f(String str, String str2, String str3, Map map) {
        map.putAll(m15295d());
        TrackUtil.commitExposureEvent(str, str2, str3, map);
    }
}
