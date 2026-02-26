package com.aliexpress.aer.login.p077ui.registration;

import cf.C3675a;
import com.aliexpress.aer.core.analytics.aer.AbstractC4737k;
import com.aliexpress.aer.login.p077ui.AbstractC6455n;
import com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneViewModel;
import com.aliexpress.aer.login.tools.AbstractC5773e;
import com.aliexpress.aer.login.tools.LoginMethod;
import com.aliexpress.aer.login.tools.dto.VerificationChannel;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import com.taobao.process.interaction.utils.MonitorContants;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p394ll.AbstractC18943a;
import p645ue.AbstractC22210a;
import pe.C20168e;
import pe.C20171h;

/* renamed from: com.aliexpress.aer.login.ui.registration.a */
/* loaded from: classes4.dex */
public final class C6549a implements RegistrationByPhoneViewModel.InterfaceC6547a {

    /* renamed from: a */
    public final String f21264a = "AccountAccess";

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6763j
    /* renamed from: F */
    public void mo25081F(String page, LoginMethod.Social method, Boolean bool) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(method, "method");
        C3675a c3675aM15900e = C3675a.a.m15900e(C3675a.f12542e, "LoginStatus", "login_form_modal_window", null, MapsKt.mapOf(TuplesKt.m57998to(DictionaryKeys.V2_PAGENAME, "AccountAccess"), TuplesKt.m57998to("spmB", "account_access"), TuplesKt.m57998to("exp_page", "account_access"), TuplesKt.m57998to("exp_page_area", "login_form"), TuplesKt.m57998to("exp_type", "account"), TuplesKt.m57998to("exp_attribute", MapsKt.mapOf(TuplesKt.m57998to("verification_by", "sns_flow"), TuplesKt.m57998to("status", "successful"), TuplesKt.m57998to("signIn_type", "login"), TuplesKt.m57998to("snstype", AbstractC5773e.m23273d(method)), TuplesKt.m57998to("is_jv", AbstractC18943a.m60843e(bool))))), 4, null);
        if (c3675aM15900e != null) {
            AbstractC22210a.m70841a(c3675aM15900e);
        }
    }

    @Override // com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneViewModel.InterfaceC6547a
    /* renamed from: b */
    public void mo25595b() {
        C3675a c3675aM15899b = C3675a.a.m15899b(C3675a.f12542e, "NeedHelp", null, null, MapsKt.mapOf(TuplesKt.m57998to("spmB", "account_access"), TuplesKt.m57998to("ae_button_type", "need_help"), TuplesKt.m57998to("ae_page_type", "account_access"), TuplesKt.m57998to("ae_object_type", "button")), 6, null);
        if (c3675aM15899b != null) {
            AbstractC22210a.m70841a(c3675aM15899b);
        }
    }

    /* renamed from: c */
    public String m25614c() {
        return this.f21264a;
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6763j
    /* renamed from: l */
    public void mo24629l(String page, LoginMethod.Social method, Boolean bool, String str) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(method, "method");
        C3675a.a aVar = C3675a.f12542e;
        Pair pairM57998to = TuplesKt.m57998to(DictionaryKeys.V2_PAGENAME, "AccountAccess");
        Pair pairM57998to2 = TuplesKt.m57998to("spmB", "account_access");
        Pair pairM57998to3 = TuplesKt.m57998to("exp_page", "account_access");
        Pair pairM57998to4 = TuplesKt.m57998to("exp_page_area", "login_form");
        Pair pairM57998to5 = TuplesKt.m57998to("exp_type", "account");
        Pair pairM57998to6 = TuplesKt.m57998to("verification_by", "sns_flow");
        Pair pairM57998to7 = TuplesKt.m57998to("status", MonitorContants.IpcPhaseFail);
        if (str == null) {
            str = "";
        }
        C3675a c3675aM15900e = C3675a.a.m15900e(aVar, "LoginStatus", "login_form_modal_window", null, MapsKt.mapOf(pairM57998to, pairM57998to2, pairM57998to3, pairM57998to4, pairM57998to5, TuplesKt.m57998to("exp_attribute", MapsKt.mapOf(pairM57998to6, pairM57998to7, TuplesKt.m57998to("reason", str), TuplesKt.m57998to("signIn_type", "login"), TuplesKt.m57998to("snstype", AbstractC5773e.m23273d(method)), TuplesKt.m57998to("is_jv", AbstractC18943a.m60843e(bool))))), 4, null);
        if (c3675aM15900e != null) {
            AbstractC22210a.m70841a(c3675aM15900e);
        }
    }

    @Override // com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneViewModel.InterfaceC6547a
    /* renamed from: o */
    public void mo25596o(VerificationChannel verificationChannel) {
        C3675a.a aVar = C3675a.f12542e;
        Pair pairM57998to = TuplesKt.m57998to(DictionaryKeys.V2_PAGENAME, "AccountAccess");
        Pair pairM57998to2 = TuplesKt.m57998to("spmB", "account_access");
        Pair pairM57998to3 = TuplesKt.m57998to("ae_button_type", "continue_registration");
        Pair pairM57998to4 = TuplesKt.m57998to("ae_page_type", "account_access");
        Pair pairM57998to5 = TuplesKt.m57998to("ae_object_type", "button");
        AbstractC6455n.b bVar = AbstractC6455n.b.f21075b;
        C3675a c3675aM15899b = C3675a.a.m15899b(aVar, "RegisterInputLine", "register_form_modal_window", null, MapsKt.mapOf(pairM57998to, pairM57998to2, pairM57998to3, pairM57998to4, pairM57998to5, TuplesKt.m57998to("ae_click_behavior", MapsKt.mapOf(TuplesKt.m57998to("login_flow", bVar.m25207a()), TuplesKt.m57998to("signIn_type", "registration"), TuplesKt.m57998to("verification_by", AbstractC18943a.m60841c(verificationChannel))))), 4, null);
        if (c3675aM15899b != null) {
            AbstractC22210a.m70841a(c3675aM15899b);
        }
        AbstractC4737k.m19789b(new C20168e("click_continue", (C20171h) null, (Map) null, MapsKt.mutableMapOf(TuplesKt.m57998to("type", "registration"), TuplesKt.m57998to("loginFlow", bVar.m25207a()), TuplesKt.m57998to("loginSubflow", AbstractC18943a.m60841c(verificationChannel)), TuplesKt.m57998to("signInType", "registration"), TuplesKt.m57998to("spm", "register_form_modal_window")), (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
    }

    @Override // com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneViewModel.InterfaceC6547a
    /* renamed from: w */
    public void mo25597w() {
        C3675a c3675aM15899b = C3675a.a.m15899b(C3675a.f12542e, "RegisterInputLine", "register_form_modal_window", null, MapsKt.mapOf(TuplesKt.m57998to("spmB", "account_access"), TuplesKt.m57998to("ae_button_type", "click"), TuplesKt.m57998to("ae_page_area", "register_input_line"), TuplesKt.m57998to("ae_page_type", "account_access"), TuplesKt.m57998to("ae_object_type", "account")), 4, null);
        if (c3675aM15899b != null) {
            AbstractC22210a.m70841a(c3675aM15899b);
        }
        AbstractC4737k.m19789b(new C20168e("enter_phone_number", (C20171h) null, (Map) null, MapsKt.mutableMapOf(TuplesKt.m57998to("type", "registration"), TuplesKt.m57998to("pageArea", "register_input_line"), TuplesKt.m57998to("spm", "register_form_modal_window")), (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
    }
}
