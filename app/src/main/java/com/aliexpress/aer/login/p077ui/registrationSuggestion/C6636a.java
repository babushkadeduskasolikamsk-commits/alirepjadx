package com.aliexpress.aer.login.p077ui.registrationSuggestion;

import cf.C3675a;
import com.aliexpress.aer.core.analytics.aer.AbstractC4737k;
import com.aliexpress.aer.login.p077ui.AbstractC6455n;
import com.aliexpress.aer.login.p077ui.registrationSuggestion.RegistrationSuggestionFreshViewModel;
import com.aliexpress.aer.login.tools.dto.VerificationChannel;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import com.taobao.process.interaction.utils.MonitorContants;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p394ll.AbstractC18943a;
import p645ue.AbstractC22210a;
import p645ue.AbstractC22212c;
import pe.C20168e;
import pe.C20171h;

/* renamed from: com.aliexpress.aer.login.ui.registrationSuggestion.a */
/* loaded from: classes4.dex */
public final class C6636a implements RegistrationSuggestionFreshViewModel.InterfaceC6631a {

    /* renamed from: a */
    public final String f21376a = "AccountAccess";

    @Override // com.aliexpress.aer.login.p077ui.registrationSuggestion.RegistrationSuggestionFreshViewModel.InterfaceC6631a
    /* renamed from: a */
    public void mo25698a(VerificationChannel verificationChannel, String str) {
        C3675a c3675aM15900e = C3675a.a.m15900e(C3675a.f12542e, "LoginStatus", "code_entry_window", null, MapsKt.mapOf(TuplesKt.m57998to(DictionaryKeys.V2_PAGENAME, m25738d()), TuplesKt.m57998to("spmB", "account_access"), TuplesKt.m57998to("exp_page", "account_access"), TuplesKt.m57998to("exp_page_area", "code_entry_window"), TuplesKt.m57998to("exp_type", "verifying_code"), TuplesKt.m57998to("exp_attribute", MapsKt.mapOf(TuplesKt.m57998to("verification_by", AbstractC18943a.m60841c(verificationChannel)), TuplesKt.m57998to("status", MonitorContants.IpcPhaseFail), TuplesKt.m57998to("reason", str == null ? "" : str), TuplesKt.m57998to("signIn_type", "registration")))), 4, null);
        if (c3675aM15900e != null) {
            AbstractC22210a.m70841a(c3675aM15900e);
        }
        AbstractC4737k.m19789b(new C20168e("view_registration_by_number", (C20171h) null, (Map) null, MapsKt.mutableMapOf(TuplesKt.m57998to("type", "registration"), TuplesKt.m57998to("loginSubflow", AbstractC18943a.m60841c(verificationChannel)), TuplesKt.m57998to("signInType", "registration"), TuplesKt.m57998to("status", MonitorContants.IpcPhaseFail), TuplesKt.m57998to("reason", str != null ? str : ""), TuplesKt.m57998to("pageArea", "code_entry_window"), TuplesKt.m57998to("spm", "code_entry_window")), (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
    }

    @Override // com.aliexpress.aer.login.p077ui.registrationSuggestion.RegistrationSuggestionFreshViewModel.InterfaceC6631a
    /* renamed from: b */
    public void mo25699b(VerificationChannel verificationChannel) {
        AbstractC22212c.m70850c(null, 1, null);
        C3675a c3675aM15900e = C3675a.a.m15900e(C3675a.f12542e, "LoginStatus", "code_entry_window", null, MapsKt.mapOf(TuplesKt.m57998to(DictionaryKeys.V2_PAGENAME, m25738d()), TuplesKt.m57998to("spmB", "account_access"), TuplesKt.m57998to("exp_page", "account_access"), TuplesKt.m57998to("exp_page_area", "code_entry_window"), TuplesKt.m57998to("exp_type", "verifying_code"), TuplesKt.m57998to("exp_attribute", MapsKt.mapOf(TuplesKt.m57998to("verification_by", AbstractC18943a.m60841c(verificationChannel)), TuplesKt.m57998to("status", "successful"), TuplesKt.m57998to("signIn_type", "registration")))), 4, null);
        if (c3675aM15900e != null) {
            AbstractC22210a.m70841a(c3675aM15900e);
        }
        AbstractC4737k.m19789b(new C20168e("view_registration_by_number", (C20171h) null, (Map) null, MapsKt.mutableMapOf(TuplesKt.m57998to("type", "registration"), TuplesKt.m57998to("loginSubflow", AbstractC18943a.m60841c(verificationChannel)), TuplesKt.m57998to("signInType", "registration"), TuplesKt.m57998to("status", "successful"), TuplesKt.m57998to("pageArea", "code_entry_window"), TuplesKt.m57998to("spm", "code_entry_window")), (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
    }

    @Override // com.aliexpress.aer.login.p077ui.registrationSuggestion.RegistrationSuggestionFreshViewModel.InterfaceC6631a
    /* renamed from: c */
    public void mo25700c(VerificationChannel verificationChannel) {
        C3675a.a aVar = C3675a.f12542e;
        C3675a c3675aM15899b = C3675a.a.m15899b(aVar, "Registration", "registration", null, MapsKt.mapOf(TuplesKt.m57998to(DictionaryKeys.V2_PAGENAME, m25738d()), TuplesKt.m57998to("spmB", "account_access"), TuplesKt.m57998to("ae_button_type", "registration"), TuplesKt.m57998to("ae_page_type", "account_access"), TuplesKt.m57998to("ae_object_type", "account")), 4, null);
        if (c3675aM15899b != null) {
            AbstractC22210a.m70841a(c3675aM15899b);
        }
        C3675a c3675aM15899b2 = C3675a.a.m15899b(aVar, "RegisterInputLine", "register_form_modal_window", null, MapsKt.mapOf(TuplesKt.m57998to(DictionaryKeys.V2_PAGENAME, m25738d()), TuplesKt.m57998to("spmB", "account_access"), TuplesKt.m57998to("ae_button_type", "continue_registration"), TuplesKt.m57998to("ae_page_type", "account_access"), TuplesKt.m57998to("ae_object_type", "button"), TuplesKt.m57998to("ae_click_behavior", MapsKt.mapOf(TuplesKt.m57998to("login_flow", AbstractC6455n.b.f21075b.m25207a()), TuplesKt.m57998to("signIn_type", "registration_no_account_login"), TuplesKt.m57998to("verification_by", AbstractC18943a.m60841c(verificationChannel))))), 4, null);
        if (c3675aM15899b2 != null) {
            AbstractC22210a.m70841a(c3675aM15899b2);
        }
    }

    /* renamed from: d */
    public String m25738d() {
        return this.f21376a;
    }
}
