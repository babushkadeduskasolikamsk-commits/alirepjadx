package com.aliexpress.aer.login.p077ui.loginByPhone.bind;

import cf.C3675a;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.aliexpress.aer.login.data.models.LoginFlow;
import com.aliexpress.aer.login.p077ui.InterfaceC5792a;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import p645ue.AbstractC22210a;

/* renamed from: com.aliexpress.aer.login.ui.loginByPhone.bind.b */
/* loaded from: classes4.dex */
public abstract class AbstractC6177b implements InterfaceC6173a, InterfaceC5792a {

    /* renamed from: a */
    public String f20668a;

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.bind.InterfaceC6173a
    /* renamed from: J */
    public void mo24612J(String page, String str) {
        Intrinsics.checkNotNullParameter(page, "page");
        TrackUtil.onUserClick(page, "LinkAccounts_Result_Fail", MapsKt.toMap(CollectionsKt.listOfNotNull((Object[]) new Pair[]{TuplesKt.m57998to("ae_button_type", "link_accounts_failure"), str != null ? TuplesKt.m57998to("ae_object_value", str) : null, TuplesKt.m57998to("ae_click_behavior", mo24623S().m22733b()), m24625U()})));
    }

    /* renamed from: R */
    public abstract String mo24622R();

    /* renamed from: S */
    public abstract LoginFlow mo24623S();

    /* renamed from: T */
    public final String m24624T() {
        return this.f20668a;
    }

    /* renamed from: U */
    public final Pair m24625U() {
        String str = this.f20668a;
        if (str == null) {
            return null;
        }
        Intrinsics.checkNotNull(str);
        return TuplesKt.m57998to("SnsType", str);
    }

    /* renamed from: V */
    public final void m24626V(String str) {
        this.f20668a = str;
    }

    @Override // com.aliexpress.aer.login.p077ui.InterfaceC5792a
    /* renamed from: i */
    public void mo23383i(String page, String eventName) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        TrackUtil.commitExposureEvent(page, eventName, MapsKt.toMap(CollectionsKt.listOfNotNull((Object[]) new Pair[]{TuplesKt.m57998to("exp_type", "link_accounts_ux"), TuplesKt.m57998to("exp_condition", mo24623S().m22733b()), m24625U()})));
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.bind.InterfaceC6173a
    /* renamed from: n */
    public void mo24614n(String page) {
        Intrinsics.checkNotNullParameter(page, "page");
        TrackUtil.onUserClick(page, "LinkAccounts_Result_Sussess", MapsKt.toMap(CollectionsKt.listOfNotNull((Object[]) new Pair[]{TuplesKt.m57998to("ae_button_type", "link_accounts_success"), TuplesKt.m57998to("ae_click_behavior", mo24623S().m22733b()), m24625U()})));
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.bind.InterfaceC6173a
    /* renamed from: q */
    public void mo24615q(String page) {
        Intrinsics.checkNotNullParameter(page, "page");
        TrackUtil.onUserClick(page, mo24622R(), MapsKt.toMap(CollectionsKt.listOfNotNull((Object[]) new Pair[]{TuplesKt.m57998to("ae_button_type", "link_accounts_click"), TuplesKt.m57998to("ae_click_behavior", mo24623S().m22733b()), m24625U()})));
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.bind.InterfaceC6173a
    /* renamed from: r */
    public void mo24616r(String page) {
        Intrinsics.checkNotNullParameter(page, "page");
        TrackUtil.onUserClick(page, "LinkAccounts_Skip_Click", MapsKt.toMap(CollectionsKt.listOfNotNull((Object[]) new Pair[]{TuplesKt.m57998to("ae_button_type", "link_accounts_skip"), TuplesKt.m57998to("ae_click_behavior", mo24623S().m22733b()), m24625U()})));
        C3675a c3675aM15899b = C3675a.a.m15899b(C3675a.f12542e, "RegisterInputLine", "register_form_modal_window", null, MapsKt.mapOf(TuplesKt.m57998to(DictionaryKeys.V2_PAGENAME, "AccountAccess"), TuplesKt.m57998to("spmB", "account_access"), TuplesKt.m57998to("ae_button_type", "continue_registration"), TuplesKt.m57998to("ae_page_type", "account_access"), TuplesKt.m57998to("ae_object_type", "button"), TuplesKt.m57998to("ae_click_behavior", MapsKt.mapOf(TuplesKt.m57998to("login_flow", mo24623S().m22733b()), TuplesKt.m57998to("signIn_type", "registration_no_binging")))), 4, null);
        if (c3675aM15899b != null) {
            AbstractC22210a.m70841a(c3675aM15899b);
        }
    }
}
