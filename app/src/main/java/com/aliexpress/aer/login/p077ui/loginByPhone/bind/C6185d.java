package com.aliexpress.aer.login.p077ui.loginByPhone.bind;

import cf.C3675a;
import com.aliexpress.aer.login.data.models.LoginFlow;
import com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5943b;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import com.taobao.process.interaction.utils.MonitorContants;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import p394ll.AbstractC18943a;
import p522qk.C20491a;
import p645ue.AbstractC22210a;

/* renamed from: com.aliexpress.aer.login.ui.loginByPhone.bind.d */
/* loaded from: classes4.dex */
public final class C6185d extends AbstractC6177b implements InterfaceC6181c, InterfaceC5943b {

    /* renamed from: b */
    public final /* synthetic */ C20491a f20678b = new C20491a();

    /* renamed from: c */
    public final LoginFlow f20679c = LoginFlow.Email.f19316b;

    /* renamed from: d */
    public final String f20680d = "LinkAccounts_With_Email_Click";

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5943b
    /* renamed from: G */
    public void mo23870G(String page, Integer num, String str, Boolean bool, LoginFlow.Email email) {
        Intrinsics.checkNotNullParameter(page, "page");
        mo24612J(page, str);
        m24635W(bool, str, email);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.bind.InterfaceC6173a
    /* renamed from: P */
    public void mo24613P(Boolean bool) {
        m24636X(bool, LoginFlow.Email.f19316b);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.bind.AbstractC6177b
    /* renamed from: R */
    public String mo24622R() {
        return this.f20680d;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.bind.AbstractC6177b
    /* renamed from: S */
    public LoginFlow mo24623S() {
        return this.f20679c;
    }

    /* renamed from: W */
    public final void m24635W(Boolean bool, String str, LoginFlow.Email email) {
        String strM22733b;
        C3675a.a aVar = C3675a.f12542e;
        Pair pairM57998to = TuplesKt.m57998to(DictionaryKeys.V2_PAGENAME, "AccountAccess");
        Pair pairM57998to2 = TuplesKt.m57998to("spmB", "account_access");
        Pair pairM57998to3 = TuplesKt.m57998to("exp_page", "account_access");
        Pair pairM57998to4 = TuplesKt.m57998to("exp_page_area", "login_form");
        Pair pairM57998to5 = TuplesKt.m57998to("exp_type", "account");
        if (email == null || (strM22733b = email.m22733b()) == null) {
            strM22733b = "";
        }
        Pair pairM57998to6 = TuplesKt.m57998to("verification_by", strM22733b);
        Pair pairM57998to7 = TuplesKt.m57998to("status", MonitorContants.IpcPhaseFail);
        if (str == null) {
            str = "";
        }
        C3675a c3675aM15900e = C3675a.a.m15900e(aVar, "LoginStatus", "login_form_modal_window", null, MapsKt.mapOf(pairM57998to, pairM57998to2, pairM57998to3, pairM57998to4, pairM57998to5, TuplesKt.m57998to("exp_attribute", MapsKt.mapOf(pairM57998to6, pairM57998to7, TuplesKt.m57998to("reason", str), TuplesKt.m57998to("signIn_type", "phone_bind_via_email"), TuplesKt.m57998to("is_jv", AbstractC18943a.m60843e(bool))))), 4, null);
        if (c3675aM15900e != null) {
            AbstractC22210a.m70841a(c3675aM15900e);
        }
    }

    /* renamed from: X */
    public final void m24636X(Boolean bool, LoginFlow.Email email) {
        String strM22733b;
        C3675a.a aVar = C3675a.f12542e;
        Pair pairM57998to = TuplesKt.m57998to(DictionaryKeys.V2_PAGENAME, "AccountAccess");
        Pair pairM57998to2 = TuplesKt.m57998to("spmB", "account_access");
        Pair pairM57998to3 = TuplesKt.m57998to("exp_page", "account_access");
        Pair pairM57998to4 = TuplesKt.m57998to("exp_page_area", "login_form");
        Pair pairM57998to5 = TuplesKt.m57998to("exp_type", "account");
        if (email == null || (strM22733b = email.m22733b()) == null) {
            strM22733b = "";
        }
        C3675a c3675aM15900e = C3675a.a.m15900e(aVar, "LoginStatus", "login_form_modal_window", null, MapsKt.mapOf(pairM57998to, pairM57998to2, pairM57998to3, pairM57998to4, pairM57998to5, TuplesKt.m57998to("exp_attribute", MapsKt.mapOf(TuplesKt.m57998to("verification_by", strM22733b), TuplesKt.m57998to("status", "successful"), TuplesKt.m57998to("signIn_type", "phone_bind_via_email"), TuplesKt.m57998to("is_jv", AbstractC18943a.m60843e(bool))))), 4, null);
        if (c3675aM15900e != null) {
            AbstractC22210a.m70841a(c3675aM15900e);
        }
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5943b
    /* renamed from: h */
    public void mo23872h(String page) {
        Intrinsics.checkNotNullParameter(page, "page");
        this.f20678b.mo23872h(page);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.bind.AbstractC6177b, com.aliexpress.aer.login.p077ui.InterfaceC5792a
    /* renamed from: i */
    public void mo23383i(String page, String eventName) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        super.mo23383i(page, eventName);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.bind.InterfaceC6173a
    /* renamed from: s */
    public void mo24617s(Boolean bool, String str) {
        m24635W(bool, str, LoginFlow.Email.f19316b);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5943b
    /* renamed from: u */
    public void mo23873u(String page) {
        Intrinsics.checkNotNullParameter(page, "page");
        this.f20678b.mo23873u(page);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5943b
    /* renamed from: z */
    public void mo23874z(String page, Boolean bool, LoginFlow.Email email) {
        Intrinsics.checkNotNullParameter(page, "page");
    }
}
