package com.aliexpress.aer.login.p077ui.snsList;

import cf.C3675a;
import com.aliexpress.aer.core.analytics.aer.AbstractC4737k;
import com.aliexpress.aer.login.tools.AbstractC5773e;
import com.aliexpress.aer.login.tools.LoginMethod;
import com.aliexpress.module.share.service.ShareConstants;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p645ue.AbstractC22210a;
import pe.C20168e;
import pe.C20171h;

/* renamed from: com.aliexpress.aer.login.ui.snsList.d */
/* loaded from: classes4.dex */
public final class C6679d implements InterfaceC6678c {
    @Override // com.aliexpress.aer.login.p077ui.snsList.InterfaceC6678c
    /* renamed from: a */
    public void mo25780a(LoginMethod.Social method) {
        Intrinsics.checkNotNullParameter(method, "method");
        String strM23273d = AbstractC5773e.m23273d(method);
        C3675a c3675aM15901a = C3675a.f12542e.m15901a("Login", "login_form_modal_window", strM23273d, MapsKt.mapOf(TuplesKt.m57998to("spmB", "account_access"), TuplesKt.m57998to("ae_button_type", "click"), TuplesKt.m57998to("ae_page_type", "account_access"), TuplesKt.m57998to("ae_object_type", "button"), TuplesKt.m57998to("ae_click_behavior", MapsKt.mapOf(TuplesKt.m57998to("verification_by", "sns_flow"), TuplesKt.m57998to(ShareConstants.SHARE_TITLE, strM23273d)))));
        if (c3675aM15901a != null) {
            AbstractC22210a.m70841a(c3675aM15901a);
        }
        AbstractC4737k.m19789b(new C20168e("click_login_other", (C20171h) null, (Map) null, MapsKt.mutableMapOf(TuplesKt.m57998to("type", "login"), TuplesKt.m57998to(ShareConstants.SHARE_TITLE, strM23273d), TuplesKt.m57998to("loginSubflow", "sns_flow"), TuplesKt.m57998to("pageArea", "login_form"), TuplesKt.m57998to("spm", "login_form_modal_window." + strM23273d)), (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
    }
}
