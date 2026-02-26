package com.aliexpress.aer.login.p077ui.loginByEmail.merge;

import cf.C3675a;
import com.aliexpress.aer.login.p077ui.loginByEmail.AbstractC5946c;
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

/* renamed from: com.aliexpress.aer.login.ui.loginByEmail.merge.e */
/* loaded from: classes4.dex */
public final class C5999e extends AbstractC5946c implements InterfaceC5997d {
    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.merge.InterfaceC5997d
    /* renamed from: d */
    public void mo24077d(String page, LoginMethod.Social socialMethod, Boolean bool, String str, LoginMethod loginMethod) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(socialMethod, "socialMethod");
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
        C3675a c3675aM15900e = C3675a.a.m15900e(aVar, "LoginStatus", "login_form_modal_window", null, MapsKt.mapOf(pairM57998to, pairM57998to2, pairM57998to3, pairM57998to4, pairM57998to5, TuplesKt.m57998to("exp_attribute", MapsKt.mapOf(pairM57998to6, pairM57998to7, TuplesKt.m57998to("reason", str), TuplesKt.m57998to("signIn_type", loginMethod != null ? AbstractC18943a.m60842d(loginMethod) : null), TuplesKt.m57998to("snstype", AbstractC5773e.m23273d(socialMethod)), TuplesKt.m57998to("is_jv", AbstractC18943a.m60843e(bool))))), 4, null);
        if (c3675aM15900e != null) {
            AbstractC22210a.m70841a(c3675aM15900e);
        }
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.merge.InterfaceC5997d
    /* renamed from: e */
    public void mo24078e(String page, LoginMethod.Social socialMethod, Boolean bool, LoginMethod loginMethod) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(socialMethod, "socialMethod");
        C3675a c3675aM15900e = C3675a.a.m15900e(C3675a.f12542e, "LoginStatus", "login_form_modal_window", null, MapsKt.mapOf(TuplesKt.m57998to(DictionaryKeys.V2_PAGENAME, "AccountAccess"), TuplesKt.m57998to("spmB", "account_access"), TuplesKt.m57998to("exp_page", "account_access"), TuplesKt.m57998to("exp_page_area", "login_form"), TuplesKt.m57998to("exp_type", "account"), TuplesKt.m57998to("exp_attribute", MapsKt.mapOf(TuplesKt.m57998to("verification_by", "sns_flow"), TuplesKt.m57998to("status", "successful"), TuplesKt.m57998to("signIn_type", loginMethod != null ? AbstractC18943a.m60842d(loginMethod) : null), TuplesKt.m57998to("snstype", AbstractC5773e.m23273d(socialMethod)), TuplesKt.m57998to("is_jv", AbstractC18943a.m60843e(bool))))), 4, null);
        if (c3675aM15900e != null) {
            AbstractC22210a.m70841a(c3675aM15900e);
        }
    }
}
