package com.aliexpress.aer.login.p077ui.loginByEmail.again;

import cf.C3675a;
import com.aliexpress.aer.core.analytics.aer.AbstractC4737k;
import com.aliexpress.aer.login.data.models.LoginFlow;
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

/* renamed from: com.aliexpress.aer.login.ui.loginByEmail.again.b */
/* loaded from: classes4.dex */
public final class C5899b implements InterfaceC5897a {
    @Override // com.aliexpress.aer.login.p077ui.InterfaceC5822j
    /* renamed from: C */
    public void mo23425C(String page, LoginFlow flow) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(flow, "flow");
        C3675a c3675aM15901a = C3675a.f12542e.m15901a("Relogin", "relogin_form", "use_another_flow", MapsKt.mapOf(TuplesKt.m57998to(DictionaryKeys.V2_PAGENAME, "AccountAccess"), TuplesKt.m57998to("spmB", "account_access"), TuplesKt.m57998to("ae_page_area", "relogin_form"), TuplesKt.m57998to("ae_page_type", "account_access"), TuplesKt.m57998to("ae_object_type", "relogin"), TuplesKt.m57998to("ae_button_type", "click")));
        if (c3675aM15901a != null) {
            AbstractC22210a.m70841a(c3675aM15901a);
        }
        AbstractC4737k.m19789b(new C20168e("click_relogin", (C20171h) null, (Map) null, MapsKt.mutableMapOf(TuplesKt.m57998to("type", "login"), TuplesKt.m57998to("loginFlow", flow.m22732a()), TuplesKt.m57998to("pageArea", "relogin_form"), TuplesKt.m57998to("spm", "relogin_form")), (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5943b
    /* renamed from: G */
    public void mo23870G(String page, Integer num, String str, Boolean bool, LoginFlow.Email email) {
        Intrinsics.checkNotNullParameter(page, "page");
        C3675a.a aVar = C3675a.f12542e;
        Pair pairM57998to = TuplesKt.m57998to(DictionaryKeys.V2_PAGENAME, "AccountAccess");
        Pair pairM57998to2 = TuplesKt.m57998to("spmB", "account_access");
        Pair pairM57998to3 = TuplesKt.m57998to("exp_page", "account_access");
        Pair pairM57998to4 = TuplesKt.m57998to("exp_page_area", "login_form");
        Pair pairM57998to5 = TuplesKt.m57998to("exp_type", "account");
        Object obj = email;
        if (email == null) {
            obj = "";
        }
        Pair pairM57998to6 = TuplesKt.m57998to("verification_by", obj);
        Pair pairM57998to7 = TuplesKt.m57998to("status", MonitorContants.IpcPhaseFail);
        if (str == null) {
            str = "";
        }
        C3675a c3675aM15900e = C3675a.a.m15900e(aVar, "LoginStatus", "login_form_modal_window", null, MapsKt.mapOf(pairM57998to, pairM57998to2, pairM57998to3, pairM57998to4, pairM57998to5, TuplesKt.m57998to("exp_attribute", MapsKt.mapOf(pairM57998to6, pairM57998to7, TuplesKt.m57998to("reason", str), TuplesKt.m57998to("signIn_type", "login"), TuplesKt.m57998to("is_jv", AbstractC18943a.m60843e(bool))))), 4, null);
        if (c3675aM15900e != null) {
            AbstractC22210a.m70841a(c3675aM15900e);
        }
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5943b
    /* renamed from: N */
    public void mo23871N(String page) {
        Intrinsics.checkNotNullParameter(page, "page");
        C3675a c3675aM15901a = C3675a.f12542e.m15901a("Relogin", "relogin_form", "continue", MapsKt.mapOf(TuplesKt.m57998to(DictionaryKeys.V2_PAGENAME, "AccountAccess"), TuplesKt.m57998to("spmB", "account_access"), TuplesKt.m57998to("ae_page_area", "relogin_form"), TuplesKt.m57998to("ae_page_type", "account_access"), TuplesKt.m57998to("ae_object_type", "relogin"), TuplesKt.m57998to("ae_button_type", "click"), TuplesKt.m57998to("ae_click_behavior", MapsKt.mapOf(TuplesKt.m57998to("login_flow", "email_flow"), TuplesKt.m57998to("signIn_type", "relogin"), TuplesKt.m57998to("verification_by", "password"), TuplesKt.m57998to("is_jv", AbstractC18943a.m60843e(null))))));
        if (c3675aM15901a != null) {
            AbstractC22210a.m70841a(c3675aM15901a);
        }
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.again.InterfaceC5897a
    /* renamed from: a */
    public void mo23869a() {
        C3675a c3675aM15899b = C3675a.a.m15899b(C3675a.f12542e, "Registration", "registration", null, MapsKt.mapOf(TuplesKt.m57998to(DictionaryKeys.V2_PAGENAME, "AccountAccess"), TuplesKt.m57998to("spmB", "account_access"), TuplesKt.m57998to("ae_button_type", "registration"), TuplesKt.m57998to("ae_page_type", "account_access"), TuplesKt.m57998to("ae_object_type", "account")), 4, null);
        if (c3675aM15899b != null) {
            AbstractC22210a.m70841a(c3675aM15899b);
        }
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5943b
    /* renamed from: h */
    public void mo23872h(String page) {
        Intrinsics.checkNotNullParameter(page, "page");
    }

    @Override // com.aliexpress.aer.login.p077ui.InterfaceC5792a
    /* renamed from: i */
    public void mo23383i(String page, String eventName) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        C3675a c3675aM15900e = C3675a.a.m15900e(C3675a.f12542e, "Relogin", "relogin_form", null, MapsKt.mapOf(TuplesKt.m57998to(DictionaryKeys.V2_PAGENAME, "AccountAccess"), TuplesKt.m57998to("spmB", "account_access"), TuplesKt.m57998to("exp_page", "account_access"), TuplesKt.m57998to("exp_page_area", "relogin_form"), TuplesKt.m57998to("exp_type", "relogin")), 4, null);
        if (c3675aM15900e != null) {
            AbstractC22210a.m70841a(c3675aM15900e);
        }
        AbstractC4737k.m19789b(new C20168e("view_relogin", (C20171h) null, (Map) null, MapsKt.mutableMapOf(TuplesKt.m57998to("type", "login"), TuplesKt.m57998to("pageArea", "relogin_form"), TuplesKt.m57998to("spm", "relogin_form")), (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5943b
    /* renamed from: u */
    public void mo23873u(String page) {
        Intrinsics.checkNotNullParameter(page, "page");
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5943b
    /* renamed from: z */
    public void mo23874z(String page, Boolean bool, LoginFlow.Email email) {
        Intrinsics.checkNotNullParameter(page, "page");
        C3675a.a aVar = C3675a.f12542e;
        Pair pairM57998to = TuplesKt.m57998to(DictionaryKeys.V2_PAGENAME, "AccountAccess");
        Pair pairM57998to2 = TuplesKt.m57998to("spmB", "account_access");
        Pair pairM57998to3 = TuplesKt.m57998to("exp_page", "account_access");
        Pair pairM57998to4 = TuplesKt.m57998to("exp_page_area", "login_form");
        Pair pairM57998to5 = TuplesKt.m57998to("exp_type", "account");
        Object obj = email;
        if (email == null) {
            obj = "";
        }
        C3675a c3675aM15900e = C3675a.a.m15900e(aVar, "LoginStatus", "login_form_modal_window", null, MapsKt.mapOf(pairM57998to, pairM57998to2, pairM57998to3, pairM57998to4, pairM57998to5, TuplesKt.m57998to("exp_attribute", MapsKt.mapOf(TuplesKt.m57998to("verification_by", obj), TuplesKt.m57998to("status", "successful"), TuplesKt.m57998to("signIn_type", "login"), TuplesKt.m57998to("is_jv", AbstractC18943a.m60843e(bool))))), 4, null);
        if (c3675aM15900e != null) {
            AbstractC22210a.m70841a(c3675aM15900e);
        }
    }
}
