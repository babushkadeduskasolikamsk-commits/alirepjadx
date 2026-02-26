package com.aliexpress.aer.login.p077ui.loginUnified;

import cf.C3675a;
import com.aliexpress.aer.core.analytics.aer.AbstractC4737k;
import com.aliexpress.aer.login.p077ui.AbstractC6455n;
import com.aliexpress.aer.login.p077ui.loginUnified.LoginUnifiedViewModel;
import com.aliexpress.aer.login.tools.AbstractC5773e;
import com.aliexpress.aer.login.tools.LoginMethod;
import com.aliexpress.aer.login.tools.dto.VerificationChannel;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import com.taobao.process.interaction.utils.MonitorContants;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p394ll.AbstractC18943a;
import p645ue.AbstractC22210a;
import pe.C20168e;
import pe.C20171h;

/* renamed from: com.aliexpress.aer.login.ui.loginUnified.a */
/* loaded from: classes4.dex */
public final class C6368a implements LoginUnifiedViewModel.InterfaceC6366a {

    /* renamed from: a */
    public final String f20961a = "AccountAccess";

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6763j
    /* renamed from: F */
    public void mo25081F(String page, LoginMethod.Social method, Boolean bool) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(method, "method");
        C3675a c3675aM15900e = C3675a.a.m15900e(C3675a.f12542e, "LoginStatus", "login_form_modal_window", null, MapsKt.mapOf(TuplesKt.m57998to(DictionaryKeys.V2_PAGENAME, m25082c()), TuplesKt.m57998to("spmB", "account_access"), TuplesKt.m57998to("exp_page", "account_access"), TuplesKt.m57998to("exp_page_area", "login_form"), TuplesKt.m57998to("exp_type", "account"), TuplesKt.m57998to("exp_attribute", MapsKt.mapOf(TuplesKt.m57998to("verification_by", "sns_flow"), TuplesKt.m57998to("status", "successful"), TuplesKt.m57998to("signIn_type", "login"), TuplesKt.m57998to("snstype", AbstractC5773e.m23273d(method)), TuplesKt.m57998to("is_jv", AbstractC18943a.m60843e(bool))))), 4, null);
        if (c3675aM15900e != null) {
            AbstractC22210a.m70841a(c3675aM15900e);
        }
        AbstractC4737k.m19789b(new C20168e("view_login_sns", (C20171h) null, (Map) null, MapsKt.mutableMapOf(TuplesKt.m57998to("type", "login"), TuplesKt.m57998to("signInType", "login"), TuplesKt.m57998to("loginSubflow", AbstractC5773e.m23273d(method)), TuplesKt.m57998to("status", "successful"), TuplesKt.m57998to("pageArea", "login_form"), TuplesKt.m57998to("spm", "login_form_modal_window")), (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
    }

    @Override // com.aliexpress.aer.login.p077ui.loginUnified.LoginUnifiedViewModel.InterfaceC6366a
    /* renamed from: H */
    public void mo25056H(AbstractC6455n loginFlow, VerificationChannel verificationChannel, Boolean bool) {
        Intrinsics.checkNotNullParameter(loginFlow, "loginFlow");
        C3675a c3675aM15899b = C3675a.a.m15899b(C3675a.f12542e, "Login", "login_form_modal_window", null, MapsKt.mapOf(TuplesKt.m57998to(DictionaryKeys.V2_PAGENAME, m25082c()), TuplesKt.m57998to("spmB", "account_access"), TuplesKt.m57998to("ae_button_type", "continue"), TuplesKt.m57998to("ae_page_type", "account_access"), TuplesKt.m57998to("ae_object_type", "button"), TuplesKt.m57998to("ae_click_behavior", MapsKt.mapOf(TuplesKt.m57998to("login_flow", loginFlow.m25207a()), TuplesKt.m57998to("signIn_type", "login"), TuplesKt.m57998to("verification_by", AbstractC18943a.m60841c(verificationChannel)), TuplesKt.m57998to("is_jv", AbstractC18943a.m60843e(bool))))), 4, null);
        if (c3675aM15899b != null) {
            AbstractC22210a.m70841a(c3675aM15899b);
        }
        AbstractC4737k.m19789b(new C20168e("click_continue", (C20171h) null, (Map) null, MapsKt.mutableMapOf(TuplesKt.m57998to("type", "login"), TuplesKt.m57998to("loginFlow", loginFlow.m25207a()), TuplesKt.m57998to("signInType", "login"), TuplesKt.m57998to("loginSubflow", AbstractC18943a.m60841c(verificationChannel)), TuplesKt.m57998to("pageArea", "login_form"), TuplesKt.m57998to("spm", "login_form_modal_window")), (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
    }

    @Override // com.aliexpress.aer.login.p077ui.loginUnified.LoginUnifiedViewModel.InterfaceC6366a
    /* renamed from: O */
    public void mo25057O() {
        C3675a c3675aM15899b = C3675a.a.m15899b(C3675a.f12542e, "Registration", "registration", null, MapsKt.mapOf(TuplesKt.m57998to(DictionaryKeys.V2_PAGENAME, m25082c()), TuplesKt.m57998to("spmB", "account_access"), TuplesKt.m57998to("ae_button_type", "registration"), TuplesKt.m57998to("ae_page_type", "account_access"), TuplesKt.m57998to("ae_object_type", "account")), 4, null);
        if (c3675aM15899b != null) {
            AbstractC22210a.m70841a(c3675aM15899b);
        }
        AbstractC4737k.m19789b(new C20168e("click_create_account", (C20171h) null, (Map) null, MapsKt.mutableMapOf(TuplesKt.m57998to("type", "registration"), TuplesKt.m57998to("spm", "registration")), (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
    }

    @Override // com.aliexpress.aer.login.p077ui.loginUnified.LoginUnifiedViewModel.InterfaceC6366a
    /* renamed from: b */
    public void mo25058b() {
        C3675a c3675aM15899b = C3675a.a.m15899b(C3675a.f12542e, "NeedHelp", null, null, MapsKt.mapOf(TuplesKt.m57998to(DictionaryKeys.V2_PAGENAME, m25082c()), TuplesKt.m57998to("spmB", "account_access"), TuplesKt.m57998to("ae_button_type", "need_help"), TuplesKt.m57998to("ae_page_type", "account_access"), TuplesKt.m57998to("ae_object_type", "button")), 6, null);
        if (c3675aM15899b != null) {
            AbstractC22210a.m70841a(c3675aM15899b);
        }
    }

    /* renamed from: c */
    public String m25082c() {
        return this.f20961a;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginUnified.LoginUnifiedViewModel.InterfaceC6366a
    /* renamed from: g */
    public void mo25059g() {
        C3675a c3675aM15900e = C3675a.a.m15900e(C3675a.f12542e, "Login", "login_form", null, MapsKt.mapOf(TuplesKt.m57998to(DictionaryKeys.V2_PAGENAME, m25082c()), TuplesKt.m57998to("spmB", "account_access"), TuplesKt.m57998to("exp_page", "account_access"), TuplesKt.m57998to("exp_page_area", "login_form"), TuplesKt.m57998to("exp_type", "login")), 4, null);
        if (c3675aM15900e != null) {
            AbstractC22210a.m70841a(c3675aM15900e);
        }
        AbstractC4737k.m19789b(new C20168e("view_login", (C20171h) null, (Map) null, MapsKt.mutableMapOf(TuplesKt.m57998to("type", "login"), TuplesKt.m57998to("pageArea", "login_form"), TuplesKt.m57998to("spm", "login_form")), (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6763j
    /* renamed from: l */
    public void mo24629l(String page, LoginMethod.Social method, Boolean bool, String str) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(method, "method");
        C3675a c3675aM15900e = C3675a.a.m15900e(C3675a.f12542e, "LoginStatus", "login_form_modal_window", null, MapsKt.mapOf(TuplesKt.m57998to(DictionaryKeys.V2_PAGENAME, m25082c()), TuplesKt.m57998to("spmB", "account_access"), TuplesKt.m57998to("exp_page", "account_access"), TuplesKt.m57998to("exp_page_area", "login_form"), TuplesKt.m57998to("exp_type", "account"), TuplesKt.m57998to("exp_attribute", MapsKt.mapOf(TuplesKt.m57998to("verification_by", "sns_flow"), TuplesKt.m57998to("status", MonitorContants.IpcPhaseFail), TuplesKt.m57998to("reason", str == null ? "" : str), TuplesKt.m57998to("signIn_type", "login"), TuplesKt.m57998to("snstype", AbstractC5773e.m23273d(method)), TuplesKt.m57998to("is_jv", AbstractC18943a.m60843e(bool))))), 4, null);
        if (c3675aM15900e != null) {
            AbstractC22210a.m70841a(c3675aM15900e);
        }
        AbstractC4737k.m19789b(new C20168e("view_login_sns", (C20171h) null, (Map) null, MapsKt.mutableMapOf(TuplesKt.m57998to("type", "login"), TuplesKt.m57998to("signInType", "login"), TuplesKt.m57998to("loginSubflow", AbstractC5773e.m23273d(method)), TuplesKt.m57998to("reason", str != null ? str : ""), TuplesKt.m57998to("status", MonitorContants.IpcPhaseFail), TuplesKt.m57998to("pageArea", "login_form"), TuplesKt.m57998to("spm", "login_form_modal_window")), (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
    }

    @Override // com.aliexpress.aer.login.p077ui.loginUnified.LoginUnifiedViewModel.InterfaceC6366a
    /* renamed from: p */
    public void mo25060p() {
        C3675a c3675aM15899b = C3675a.a.m15899b(C3675a.f12542e, "LoginInputLine", "login_form_modal_window", null, MapsKt.mapOf(TuplesKt.m57998to(DictionaryKeys.V2_PAGENAME, m25082c()), TuplesKt.m57998to("spmB", "account_access"), TuplesKt.m57998to("ae_button_type", "click"), TuplesKt.m57998to("ae_page_area", "login_input_line"), TuplesKt.m57998to("ae_page_type", "account_access"), TuplesKt.m57998to("ae_object_type", "account")), 4, null);
        if (c3675aM15899b != null) {
            AbstractC22210a.m70841a(c3675aM15899b);
        }
        AbstractC4737k.m19789b(new C20168e("click_login_input_line", (C20171h) null, (Map) null, MapsKt.mutableMapOf(TuplesKt.m57998to("type", "login"), TuplesKt.m57998to("pageArea", "login_input_line"), TuplesKt.m57998to("spm", "login_form_modal_window")), (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
    }

    @Override // com.aliexpress.aer.login.p077ui.loginUnified.LoginUnifiedViewModel.InterfaceC6366a
    /* renamed from: t */
    public void mo25061t() {
        C3675a c3675aM15899b = C3675a.a.m15899b(C3675a.f12542e, "PopupClose", "modal_window", null, MapsKt.mapOf(TuplesKt.m57998to(DictionaryKeys.V2_PAGENAME, m25082c()), TuplesKt.m57998to("spmB", "account_access"), TuplesKt.m57998to("ae_button_type", "close"), TuplesKt.m57998to("ae_page_type", "account_access"), TuplesKt.m57998to("ae_object_type", "modal_window")), 4, null);
        if (c3675aM15899b != null) {
            AbstractC22210a.m70841a(c3675aM15899b);
        }
        AbstractC4737k.m19789b(new C20168e("close_modal", (C20171h) null, (Map) null, MapsKt.mutableMapOf(TuplesKt.m57998to("type", "login"), TuplesKt.m57998to("pageArea", "modal_window"), TuplesKt.m57998to("spm", "modal_window")), (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
    }

    @Override // com.aliexpress.aer.login.p077ui.loginUnified.LoginUnifiedViewModel.InterfaceC6366a
    /* renamed from: x */
    public void mo25062x() {
        C3675a c3675aM15899b = C3675a.a.m15899b(C3675a.f12542e, "PopupClose", "modal_window", null, MapsKt.mapOf(TuplesKt.m57998to(DictionaryKeys.V2_PAGENAME, m25082c()), TuplesKt.m57998to("spmB", "account_access"), TuplesKt.m57998to("ae_button_type", "back"), TuplesKt.m57998to("ae_page_type", "account_access"), TuplesKt.m57998to("ae_object_type", "modal_window")), 4, null);
        if (c3675aM15899b != null) {
            AbstractC22210a.m70841a(c3675aM15899b);
        }
        AbstractC4737k.m19789b(new C20168e("back_from_modal", (C20171h) null, (Map) null, MapsKt.mutableMapOf(TuplesKt.m57998to("type", "login"), TuplesKt.m57998to("pageArea", "modal_window"), TuplesKt.m57998to("spm", "modal_window")), (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
    }
}
