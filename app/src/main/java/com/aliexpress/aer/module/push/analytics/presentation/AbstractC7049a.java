package com.aliexpress.aer.module.push.analytics.presentation;

import com.adjust.sdk.Constants;
import com.aliexpress.aer.core.analytics.aer.AbstractC4737k;
import com.aliexpress.aer.core.analytics.aer.OpenAppReason;
import com.aliexpress.aer.core.analytics.aer.page.AbstractC4750c;
import com.aliexpress.aer.core.analytics.aer.page.LocalPageTracker;
import com.aliexpress.aer.module.push.analytics.presentation.C7054f;
import com.aliexpress.module.share.service.ShareConstants;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import pe.C20168e;
import pe.C20169f;
import pe.C20171h;
import pl.AbstractC20250a;

/* renamed from: com.aliexpress.aer.module.push.analytics.presentation.a */
/* loaded from: classes.dex */
public abstract class AbstractC7049a {
    /* renamed from: a */
    public final Map m26895a(C7054f c7054f, String str, String str2, String str3) {
        Pair pairM57998to = TuplesKt.m57998to("type", Constants.PUSH);
        Pair pairM57998to2 = TuplesKt.m57998to("id", str2);
        Pair pairM57998to3 = TuplesKt.m57998to("delivery_type", str);
        C7054f.b bVarM26909g = c7054f.m26909g();
        Pair pairM57998to4 = TuplesKt.m57998to("text", bVarM26909g != null ? bVarM26909g.m26913b() : null);
        C7054f.b bVarM26909g2 = c7054f.m26909g();
        Pair pairM57998to5 = TuplesKt.m57998to(ShareConstants.SHARE_TITLE, bVarM26909g2 != null ? bVarM26909g2.m26914c() : null);
        C7054f.b bVarM26909g3 = c7054f.m26909g();
        return AbstractC20250a.m64810a(pairM57998to, pairM57998to2, pairM57998to3, pairM57998to4, pairM57998to5, TuplesKt.m57998to("link", bVarM26909g3 != null ? bVarM26909g3.m26916e() : null), TuplesKt.m57998to("bizCode", c7054f.m26906d()), TuplesKt.m57998to(ShareConstants.SHARE_BIZTYPE, c7054f.m26908f()), TuplesKt.m57998to("value", str3), TuplesKt.m57998to("source", c7054f.m26910h()));
    }

    /* renamed from: b */
    public final void m26896b() {
        LocalPageTracker.m19808o(AbstractC4750c.m19865a(), OpenAppReason.FromPush, null, 2, null);
    }

    /* renamed from: c */
    public final void m26897c(String pushPayload) {
        Intrinsics.checkNotNullParameter(pushPayload, "pushPayload");
        C7054f c7054f = new C7054f(pushPayload);
        String strM26907e = c7054f.m26907e();
        C7054f.b bVarM26909g = c7054f.m26909g();
        AbstractC4737k.m19789b(new C20168e("push_click", (C20171h) null, (Map) null, m26895a(c7054f, "app_active", strM26907e, bVarM26909g != null ? bVarM26909g.m26912a() : null), (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
        C7054f.b bVarM26909g2 = c7054f.m26909g();
        AbstractC4737k.m19789b(new C20168e("click_push_v2", (C20171h) null, (Map) null, m26895a(c7054f, "app_active", bVarM26909g2 != null ? bVarM26909g2.m26915d() : null, pushPayload), (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
    }

    /* renamed from: d */
    public final void m26898d(String pushPayload, boolean z11) {
        Intrinsics.checkNotNullParameter(pushPayload, "pushPayload");
        C7054f c7054f = new C7054f(pushPayload);
        String str = z11 ? "app_active" : "app_inactive";
        String strM26907e = c7054f.m26907e();
        C7054f.b bVarM26909g = c7054f.m26909g();
        AbstractC4737k.m19789b(new C20168e("push_delivery", (C20171h) null, (Map) null, m26895a(c7054f, str, strM26907e, bVarM26909g != null ? bVarM26909g.m26912a() : null), (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
        C7054f.b bVarM26909g2 = c7054f.m26909g();
        AbstractC4737k.m19790c(new C20168e("push_delivery_v2", (C20171h) null, (Map) null, m26895a(c7054f, "app_inactive", bVarM26909g2 != null ? bVarM26909g2.m26915d() : null, pushPayload), (Map) null, (String) null, 54, (DefaultConstructorMarker) null), true);
        AbstractC4737k.m19791d(new C20169f("ReceivePushNoti_v2", pushPayload));
    }
}
