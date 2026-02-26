package st;

import cf.C3675a;
import com.aliexpress.module.share.service.pojo.AerSystemSharingAnalyticsInfo;
import com.aliexpress.module.share.service.systemSharing.SharingChooserAnalytics;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import mt.C19207a;
import p645ue.AbstractC22210a;

/* renamed from: st.c */
/* loaded from: classes4.dex */
public abstract class AbstractC21595c {

    /* renamed from: a */
    public static final Map f63956a = MapsKt.mapOf(TuplesKt.m57998to("sns_Copy", SharingChooserAnalytics.SHARE_VIA_COPY_LINK_WAY), TuplesKt.m57998to("sns_Telegram", "telegram"), TuplesKt.m57998to("sns_Viber", "viber"), TuplesKt.m57998to("sns_WhatsApp", "whatsapp"), TuplesKt.m57998to("sns_VK", "vk"), TuplesKt.m57998to("sns_OK", "ok"), TuplesKt.m57998to("sns_Twitter", "twitter"));

    /* renamed from: a */
    public static final String m69266a(String str) {
        return (String) f63956a.get(str);
    }

    /* renamed from: b */
    public static final void m69267b(C19207a params) {
        C3675a c3675aM15899b;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.f56015k == null && (c3675aM15899b = C3675a.a.m15899b(C3675a.f12542e, "UI", "share_banner", null, MapsKt.mapOf(TuplesKt.m57998to("ae_object_type", "ui"), TuplesKt.m57998to("ae_button_type", "click"), TuplesKt.m57998to("ae_click_behavior", MapsKt.emptyMap())), 4, null)) != null) {
            AbstractC22210a.m70841a(c3675aM15899b);
        }
    }

    /* renamed from: c */
    public static final void m69268c(String sns) {
        C3675a c3675aM15899b;
        Intrinsics.checkNotNullParameter(sns, "sns");
        String strM69266a = m69266a(sns);
        if (strM69266a == null || (c3675aM15899b = C3675a.a.m15899b(C3675a.f12542e, "UI", "share_menu", null, MapsKt.mapOf(TuplesKt.m57998to("ae_object_type", "ui"), TuplesKt.m57998to("ae_button_type", "share"), TuplesKt.m57998to("ae_click_behavior", MapsKt.mapOf(TuplesKt.m57998to(AerSystemSharingAnalyticsInfo.SHARE_TYPE_PARAM_KEY, strM69266a)))), 4, null)) == null) {
            return;
        }
        AbstractC22210a.m70841a(c3675aM15899b);
    }
}
