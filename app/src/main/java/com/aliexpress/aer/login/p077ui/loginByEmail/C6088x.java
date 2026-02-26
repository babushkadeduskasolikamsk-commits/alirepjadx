package com.aliexpress.aer.login.p077ui.loginByEmail;

import cf.C3675a;
import com.aliexpress.aer.core.analytics.aer.AbstractC4737k;
import com.aliexpress.aer.login.p077ui.AbstractC6455n;
import com.aliexpress.aer.login.p077ui.loginByEmail.LoginEnterPasswordFreshViewModel;
import com.taobao.process.interaction.utils.MonitorContants;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p394ll.AbstractC18943a;
import p645ue.AbstractC22210a;
import pe.C20168e;
import pe.C20171h;

/* renamed from: com.aliexpress.aer.login.ui.loginByEmail.x */
/* loaded from: classes4.dex */
public final class C6088x implements LoginEnterPasswordFreshViewModel.InterfaceC5877a {

    /* renamed from: a */
    public final String f20427a = "AccountAccess";

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.LoginEnterPasswordFreshViewModel.InterfaceC5877a
    /* renamed from: a */
    public void mo23687a() {
        C3675a c3675aM15901a = C3675a.f12542e.m15901a("AccountAccess_Password", "password_input", "remember_password", MapsKt.mapOf(TuplesKt.m57998to("spmB", "account_access"), TuplesKt.m57998to("ae_button_type", "click"), TuplesKt.m57998to("ae_page_area", "password_input"), TuplesKt.m57998to("ae_page_type", "account_access"), TuplesKt.m57998to("ae_object_type", "password")));
        if (c3675aM15901a != null) {
            AbstractC22210a.m70841a(c3675aM15901a);
        }
        AbstractC4737k.m19789b(new C20168e("click_forgot_password", (C20171h) null, (Map) null, MapsKt.mutableMapOf(TuplesKt.m57998to("type", "password"), TuplesKt.m57998to("pageArea", "password_input"), TuplesKt.m57998to("spm", "password_input.remember_password")), (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.LoginEnterPasswordFreshViewModel.InterfaceC5877a
    /* renamed from: b */
    public void mo23688b(Boolean bool, String str) {
        C3675a.a aVar = C3675a.f12542e;
        Pair pairM57998to = TuplesKt.m57998to("spmB", "account_access");
        Pair pairM57998to2 = TuplesKt.m57998to("exp_page", "account_access");
        Pair pairM57998to3 = TuplesKt.m57998to("exp_page_area", "login_form");
        Pair pairM57998to4 = TuplesKt.m57998to("exp_type", "account");
        AbstractC6455n.a aVar2 = AbstractC6455n.a.f21074b;
        C3675a c3675aM15900e = C3675a.a.m15900e(aVar, "LoginStatus", "login_form_modal_window", null, MapsKt.mapOf(pairM57998to, pairM57998to2, pairM57998to3, pairM57998to4, TuplesKt.m57998to("exp_attribute", MapsKt.mapOf(TuplesKt.m57998to("verification_by", aVar2.m25207a()), TuplesKt.m57998to("status", MonitorContants.IpcPhaseFail), TuplesKt.m57998to("reason", str == null ? "" : str), TuplesKt.m57998to("signIn_type", "login"), TuplesKt.m57998to("is_jv", AbstractC18943a.m60843e(bool))))), 4, null);
        if (c3675aM15900e != null) {
            AbstractC22210a.m70841a(c3675aM15900e);
        }
        AbstractC4737k.m19789b(new C20168e("view_login_by_email", (C20171h) null, (Map) null, MapsKt.mutableMapOf(TuplesKt.m57998to("type", "login"), TuplesKt.m57998to("signInType", "login"), TuplesKt.m57998to("loginSubflow", aVar2.m25207a()), TuplesKt.m57998to("reason", str != null ? str : ""), TuplesKt.m57998to("status", MonitorContants.IpcPhaseFail), TuplesKt.m57998to("pageArea", "login_form"), TuplesKt.m57998to("spm", "login_form_modal_window")), (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.LoginEnterPasswordFreshViewModel.InterfaceC5877a
    /* renamed from: c */
    public void mo23689c(Boolean bool) {
        C3675a.a aVar = C3675a.f12542e;
        Pair pairM57998to = TuplesKt.m57998to("spmB", "account_access");
        Pair pairM57998to2 = TuplesKt.m57998to("exp_page", "account_access");
        Pair pairM57998to3 = TuplesKt.m57998to("exp_page_area", "login_form");
        Pair pairM57998to4 = TuplesKt.m57998to("exp_type", "account");
        AbstractC6455n.a aVar2 = AbstractC6455n.a.f21074b;
        C3675a c3675aM15900e = C3675a.a.m15900e(aVar, "LoginStatus", "login_form_modal_window", null, MapsKt.mapOf(pairM57998to, pairM57998to2, pairM57998to3, pairM57998to4, TuplesKt.m57998to("exp_attribute", MapsKt.mapOf(TuplesKt.m57998to("verification_by", aVar2.m25207a()), TuplesKt.m57998to("status", "successful"), TuplesKt.m57998to("signIn_type", "login"), TuplesKt.m57998to("is_jv", AbstractC18943a.m60843e(bool))))), 4, null);
        if (c3675aM15900e != null) {
            AbstractC22210a.m70841a(c3675aM15900e);
        }
        AbstractC4737k.m19789b(new C20168e("view_login_by_email", (C20171h) null, (Map) null, MapsKt.mutableMapOf(TuplesKt.m57998to("type", "login"), TuplesKt.m57998to("signInType", "login"), TuplesKt.m57998to("loginSubflow", aVar2.m25207a()), TuplesKt.m57998to("status", "successful"), TuplesKt.m57998to("pageArea", "login_form"), TuplesKt.m57998to("spm", "login_form_modal_window")), (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.LoginEnterPasswordFreshViewModel.InterfaceC5877a
    /* renamed from: d */
    public void mo23690d(Boolean bool) {
        C3675a.a aVar = C3675a.f12542e;
        Pair pairM57998to = TuplesKt.m57998to("spmB", "account_access");
        Pair pairM57998to2 = TuplesKt.m57998to("ae_button_type", "login");
        Pair pairM57998to3 = TuplesKt.m57998to("ae_page_type", "account_access");
        Pair pairM57998to4 = TuplesKt.m57998to("ae_object_type", "button");
        AbstractC6455n.a aVar2 = AbstractC6455n.a.f21074b;
        C3675a c3675aM15899b = C3675a.a.m15899b(aVar, "Login", "login_form_modal_window", null, MapsKt.mapOf(pairM57998to, pairM57998to2, pairM57998to3, pairM57998to4, TuplesKt.m57998to("ae_click_behavior", MapsKt.mapOf(TuplesKt.m57998to("login_flow", aVar2.m25207a()), TuplesKt.m57998to("is_jv", AbstractC18943a.m60843e(bool))))), 4, null);
        if (c3675aM15899b != null) {
            AbstractC22210a.m70841a(c3675aM15899b);
        }
        AbstractC4737k.m19789b(new C20168e("click_login_with_email", (C20171h) null, (Map) null, MapsKt.mutableMapOf(TuplesKt.m57998to("type", "login"), TuplesKt.m57998to("loginFlow", aVar2.m25207a()), TuplesKt.m57998to("pageArea", "login_form_modal_window"), TuplesKt.m57998to("spm", "login_form_modal_window")), (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
    }

    /* renamed from: e */
    public String m24183e() {
        return this.f20427a;
    }
}
