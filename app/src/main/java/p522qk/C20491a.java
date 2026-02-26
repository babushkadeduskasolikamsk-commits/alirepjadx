package p522qk;

import cf.C3675a;
import com.aliexpress.aer.login.data.models.LoginFlow;
import com.aliexpress.aer.login.p077ui.loginByEmail.AbstractC5946c;
import com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5943b;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import com.taobao.process.interaction.utils.MonitorContants;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import p394ll.AbstractC18943a;
import p645ue.AbstractC22210a;

/* renamed from: qk.a */
/* loaded from: classes4.dex */
public final class C20491a extends AbstractC5946c implements InterfaceC5943b {

    /* renamed from: b */
    public final LoginFlow.Email f60250b = LoginFlow.Email.f19316b;

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.AbstractC5946c, com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5943b
    /* renamed from: G */
    public void mo23870G(String page, Integer num, String str, Boolean bool, LoginFlow.Email email) {
        String strM22733b;
        Intrinsics.checkNotNullParameter(page, "page");
        super.mo23870G(page, num, str, bool, email);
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
        C3675a c3675aM15900e = C3675a.a.m15900e(aVar, "LoginStatus", "login_form_modal_window", null, MapsKt.mapOf(pairM57998to, pairM57998to2, pairM57998to3, pairM57998to4, pairM57998to5, TuplesKt.m57998to("exp_attribute", MapsKt.mapOf(pairM57998to6, pairM57998to7, TuplesKt.m57998to("reason", str), TuplesKt.m57998to("signIn_type", "login"), TuplesKt.m57998to("is_jv", AbstractC18943a.m60843e(bool))))), 4, null);
        if (c3675aM15900e != null) {
            AbstractC22210a.m70841a(c3675aM15900e);
        }
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByEmail.AbstractC5946c, com.aliexpress.aer.login.p077ui.loginByEmail.InterfaceC5943b
    /* renamed from: z */
    public void mo23874z(String page, Boolean bool, LoginFlow.Email email) {
        String strM22733b;
        Intrinsics.checkNotNullParameter(page, "page");
        super.mo23874z(page, bool, email);
        C3675a.a aVar = C3675a.f12542e;
        Pair pairM57998to = TuplesKt.m57998to(DictionaryKeys.V2_PAGENAME, "AccountAccess");
        Pair pairM57998to2 = TuplesKt.m57998to("spmB", "account_access");
        Pair pairM57998to3 = TuplesKt.m57998to("exp_page", "account_access");
        Pair pairM57998to4 = TuplesKt.m57998to("exp_page_area", "login_form");
        Pair pairM57998to5 = TuplesKt.m57998to("exp_type", "account");
        if (email == null || (strM22733b = email.m22733b()) == null) {
            strM22733b = "";
        }
        C3675a c3675aM15900e = C3675a.a.m15900e(aVar, "LoginStatus", "login_form_modal_window", null, MapsKt.mapOf(pairM57998to, pairM57998to2, pairM57998to3, pairM57998to4, pairM57998to5, TuplesKt.m57998to("exp_attribute", MapsKt.mapOf(TuplesKt.m57998to("verification_by", strM22733b), TuplesKt.m57998to("status", "successful"), TuplesKt.m57998to("signIn_type", "login"), TuplesKt.m57998to("is_jv", AbstractC18943a.m60843e(bool))))), 4, null);
        if (c3675aM15900e != null) {
            AbstractC22210a.m70841a(c3675aM15900e);
        }
    }
}
