package com.aliexpress.aer.login.p077ui.loginByPhone.bind;

import cf.C3675a;
import com.aliexpress.aer.login.data.models.LoginFlow;
import com.aliexpress.aer.login.tools.AbstractC5773e;
import com.aliexpress.aer.login.tools.LoginMethod;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import com.taobao.process.interaction.utils.MonitorContants;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import p394ll.AbstractC18943a;
import p645ue.AbstractC22210a;

/* renamed from: com.aliexpress.aer.login.ui.loginByPhone.bind.b1 */
/* loaded from: classes4.dex */
public final class C6179b1 extends AbstractC6177b implements InterfaceC6175a1 {

    /* renamed from: b */
    public final LoginFlow f20670b = LoginFlow.Social.f19320b;

    /* renamed from: c */
    public final String f20671c = "LinkAccounts_With_Sns_Click";

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.bind.InterfaceC6175a1
    /* renamed from: A */
    public void mo24618A(String str) {
        m24626V(str);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.bind.InterfaceC6173a
    /* renamed from: P */
    public void mo24613P(Boolean bool) {
        String strM24624T = m24624T();
        if (strM24624T == null) {
            strM24624T = "Unknown type";
        }
        m24628X(bool, strM24624T);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.bind.AbstractC6177b
    /* renamed from: R */
    public String mo24622R() {
        return this.f20671c;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.bind.AbstractC6177b
    /* renamed from: S */
    public LoginFlow mo24623S() {
        return this.f20670b;
    }

    /* renamed from: W */
    public final void m24627W(Boolean bool, String str, String str2) {
        C3675a.a aVar = C3675a.f12542e;
        Pair pairM57998to = TuplesKt.m57998to(DictionaryKeys.V2_PAGENAME, "AccountAccess");
        Pair pairM57998to2 = TuplesKt.m57998to("spmB", "account_access");
        Pair pairM57998to3 = TuplesKt.m57998to("exp_page", "account_access");
        Pair pairM57998to4 = TuplesKt.m57998to("exp_page_area", "login_form");
        Pair pairM57998to5 = TuplesKt.m57998to("exp_type", "account");
        Pair pairM57998to6 = TuplesKt.m57998to("verification_by", "sns_flow");
        Pair pairM57998to7 = TuplesKt.m57998to("status", MonitorContants.IpcPhaseFail);
        if (str2 == null) {
            str2 = "";
        }
        C3675a c3675aM15900e = C3675a.a.m15900e(aVar, "LoginStatus", "login_form_modal_window", null, MapsKt.mapOf(pairM57998to, pairM57998to2, pairM57998to3, pairM57998to4, pairM57998to5, TuplesKt.m57998to("exp_attribute", MapsKt.mapOf(pairM57998to6, pairM57998to7, TuplesKt.m57998to("reason", str2), TuplesKt.m57998to("signIn_type", "phone_bind_via_sns"), TuplesKt.m57998to("snstype", str), TuplesKt.m57998to("is_jv", AbstractC18943a.m60843e(bool))))), 4, null);
        if (c3675aM15900e != null) {
            AbstractC22210a.m70841a(c3675aM15900e);
        }
    }

    /* renamed from: X */
    public final void m24628X(Boolean bool, String str) {
        C3675a c3675aM15900e = C3675a.a.m15900e(C3675a.f12542e, "LoginStatus", "login_form_modal_window", null, MapsKt.mapOf(TuplesKt.m57998to(DictionaryKeys.V2_PAGENAME, "AccountAccess"), TuplesKt.m57998to("spmB", "account_access"), TuplesKt.m57998to("exp_page", "account_access"), TuplesKt.m57998to("exp_page_area", "login_form"), TuplesKt.m57998to("exp_type", "account"), TuplesKt.m57998to("exp_attribute", MapsKt.mapOf(TuplesKt.m57998to("verification_by", "sns_flow"), TuplesKt.m57998to("status", "successful"), TuplesKt.m57998to("signIn_type", "phone_bind_via_sns"), TuplesKt.m57998to("snstype", str), TuplesKt.m57998to("is_jv", AbstractC18943a.m60843e(bool))))), 4, null);
        if (c3675aM15900e != null) {
            AbstractC22210a.m70841a(c3675aM15900e);
        }
    }

    @Override // com.aliexpress.aer.login.p077ui.social.InterfaceC6763j
    /* renamed from: l */
    public void mo24629l(String page, LoginMethod.Social method, Boolean bool, String str) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(method, "method");
        m24627W(bool, AbstractC5773e.m23273d(method), str);
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.bind.InterfaceC6173a
    /* renamed from: s */
    public void mo24617s(Boolean bool, String str) {
        String strM24624T = m24624T();
        if (strM24624T == null) {
            strM24624T = "Unknown type";
        }
        m24627W(bool, strM24624T, str);
    }
}
