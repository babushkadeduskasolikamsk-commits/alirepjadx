package om;

import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import com.p125uc.webview.export.extension.UCCore;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: om.e */
/* loaded from: classes4.dex */
public final class C19835e implements InterfaceC19834d {

    /* renamed from: a */
    public final String f58565a;

    /* renamed from: b */
    public final String f58566b;

    public C19835e(String pageId) {
        Intrinsics.checkNotNullParameter(pageId, "pageId");
        this.f58565a = pageId;
        this.f58566b = "NotificationSettings";
    }

    @Override // om.InterfaceC19834d
    /* renamed from: a */
    public void mo64056a() {
        m64061f("Page_" + this.f58566b, "Page_NotificationSettings_Alert_SwitchOff_Exposure", this.f58565a, MapsKt.mutableMapOf(TuplesKt.m57998to("spm-cnt", "a2g2l.notificationsettings.alert.1"), TuplesKt.m57998to("exp-type", "ui"), TuplesKt.m57998to("exp_page_area", "alert"), TuplesKt.m57998to("exp_page", "notificationsettings"), TuplesKt.m57998to("exp_attribute", m64058c(TuplesKt.m57998to("is_redesigned", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES)))));
    }

    @Override // om.InterfaceC19834d
    /* renamed from: b */
    public void mo64057b(boolean z11, String notificationType) {
        Intrinsics.checkNotNullParameter(notificationType, "notificationType");
        m64060e("Page_" + this.f58566b, "Page_NotificationSettings_Button-Switch_" + (z11 ? "UnMute" : "Mute") + "_Click", this.f58565a, MapsKt.mutableMapOf(TuplesKt.m57998to("spm-cnt", "a2g2l.notificationsettings.ui.1"), TuplesKt.m57998to("ae_object_type", "ui"), TuplesKt.m57998to("ae_page_area", UCCore.LEGACY_EVENT_SWITCH), TuplesKt.m57998to("ae_page_type", "notificationsettings"), TuplesKt.m57998to("ae_button_type", z11 ? "unmute" : "mute"), TuplesKt.m57998to("ae_click_behavior", m64058c(TuplesKt.m57998to("is_redesigned", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES), TuplesKt.m57998to("status", z11 ? "Y" : "M"), TuplesKt.m57998to("type_notification", notificationType)))));
    }

    /* renamed from: c */
    public final String m64058c(Pair... pairArr) {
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
    public final Map m64059d() {
        return MapsKt.mapOf(TuplesKt.m57998to(DictionaryKeys.V2_PAGENAME, this.f58566b), TuplesKt.m57998to("deviceId", AbstractC19833c.m64053d()), TuplesKt.m57998to("memberSeq", AbstractC19833c.m64054e()));
    }

    /* renamed from: e */
    public final void m64060e(String str, String str2, String str3, Map map) {
        map.putAll(m64059d());
        TrackUtil.commitClickEvent(str, str2, str3, map);
    }

    /* renamed from: f */
    public final void m64061f(String str, String str2, String str3, Map map) {
        map.putAll(m64059d());
        TrackUtil.commitExposureEvent(str, str2, str3, map);
    }
}
