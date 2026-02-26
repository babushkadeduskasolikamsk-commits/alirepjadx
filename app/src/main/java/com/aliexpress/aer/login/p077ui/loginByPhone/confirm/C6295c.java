package com.aliexpress.aer.login.p077ui.loginByPhone.confirm;

import cf.C3675a;
import com.alibaba.aliexpress.masonry.track.InterfaceC4085d;
import com.aliexpress.aer.core.analytics.aer.AbstractC4737k;
import com.aliexpress.aer.login.data.models.LoginFlow;
import com.aliexpress.aer.login.data.models.SignInType;
import com.aliexpress.aer.login.tools.dto.LoginVerificationChannel;
import com.aliexpress.module.share.service.ShareConstants;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import com.taobao.process.interaction.utils.MonitorContants;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p394ll.AbstractC18943a;
import p645ue.AbstractC22210a;
import p645ue.AbstractC22212c;
import pe.C20168e;
import pe.C20171h;

/* renamed from: com.aliexpress.aer.login.ui.loginByPhone.confirm.c */
/* loaded from: classes4.dex */
public final class C6295c implements InterfaceC6292b {

    /* renamed from: a */
    public LoginFlow f20839a = LoginFlow.Call.f19314b;

    /* renamed from: b */
    public InterfaceC4085d f20840b;

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.confirm.InterfaceC6292b
    /* renamed from: B */
    public void mo24892B(SignInType signInType, String str) {
        C3675a c3675aM15900e = C3675a.a.m15900e(C3675a.f12542e, "LoginStatus", "code_entry_window", null, MapsKt.mapOf(TuplesKt.m57998to(DictionaryKeys.V2_PAGENAME, "AccountAccess"), TuplesKt.m57998to("spmB", "account_access"), TuplesKt.m57998to("exp_page", "account_access"), TuplesKt.m57998to("exp_page_area", "code_entry_window"), TuplesKt.m57998to("exp_type", "verifying_code"), TuplesKt.m57998to("exp_attribute", MapsKt.mapOf(TuplesKt.m57998to("verification_by", m24903b().m22732a()), TuplesKt.m57998to("reason", str), TuplesKt.m57998to("status", MonitorContants.IpcPhaseFail), TuplesKt.m57998to("signIn_type", AbstractC18943a.m60839a(signInType))))), 4, null);
        if (c3675aM15900e != null) {
            AbstractC22210a.m70841a(c3675aM15900e);
        }
        AbstractC4737k.m19789b(new C20168e("view_login_by_number", (C20171h) null, (Map) null, MapsKt.mutableMapOf(TuplesKt.m57998to("type", "login"), TuplesKt.m57998to("signInType", AbstractC18943a.m60839a(signInType)), TuplesKt.m57998to("loginSubflow", m24903b().m22732a()), TuplesKt.m57998to("reason", str), TuplesKt.m57998to("status", MonitorContants.IpcPhaseFail), TuplesKt.m57998to("pageArea", "code_entry_window"), TuplesKt.m57998to("spm", "code_entry_window")), (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.confirm.InterfaceC6292b
    /* renamed from: D */
    public void mo24893D(InterfaceC4085d interfaceC4085d) {
        Intrinsics.checkNotNullParameter(interfaceC4085d, "<set-?>");
        this.f20840b = interfaceC4085d;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.confirm.InterfaceC6292b
    /* renamed from: E */
    public void mo24894E(SignInType signInType, LoginVerificationChannel buttonVerificationChannel, String buttonTitle, int i11) {
        Intrinsics.checkNotNullParameter(signInType, "signInType");
        Intrinsics.checkNotNullParameter(buttonVerificationChannel, "buttonVerificationChannel");
        Intrinsics.checkNotNullParameter(buttonTitle, "buttonTitle");
        C3675a c3675aM15899b = C3675a.a.m15899b(C3675a.f12542e, "RetryOptions", "login_form", null, MapsKt.mapOf(TuplesKt.m57998to(DictionaryKeys.V2_PAGENAME, "AccountAccess"), TuplesKt.m57998to("spmB", "account_access"), TuplesKt.m57998to("ae_page_type", "account_access"), TuplesKt.m57998to("ae_page_area", "login_form"), TuplesKt.m57998to("ae_button_type", "click"), TuplesKt.m57998to("ae_object_type", "retry_options"), TuplesKt.m57998to("ae_click_behavior", MapsKt.mapOf(TuplesKt.m57998to("verification_by", m24903b().m22732a()), TuplesKt.m57998to(ShareConstants.SHARE_TITLE, AbstractC18943a.m60840b(buttonVerificationChannel)), TuplesKt.m57998to("signIn_type", AbstractC18943a.m60839a(signInType))))), 4, null);
        if (c3675aM15899b != null) {
            AbstractC22210a.m70841a(c3675aM15899b);
        }
        AbstractC4737k.m19789b(new C20168e("click_retry_options", (C20171h) null, (Map) null, MapsKt.mutableMapOf(TuplesKt.m57998to("type", AbstractC18943a.m60839a(signInType)), TuplesKt.m57998to("signInType", AbstractC18943a.m60839a(signInType)), TuplesKt.m57998to(ShareConstants.SHARE_TITLE, AbstractC18943a.m60840b(buttonVerificationChannel)), TuplesKt.m57998to("loginSubflow", m24903b().m22732a()), TuplesKt.m57998to("pageArea", "login_form"), TuplesKt.m57998to("spm", "login_form")), (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.confirm.InterfaceC6292b
    /* renamed from: I */
    public void mo24895I(SignInType signInType, LoginVerificationChannel buttonVerificationChannel, String buttonTitle, int i11) {
        Intrinsics.checkNotNullParameter(signInType, "signInType");
        Intrinsics.checkNotNullParameter(buttonVerificationChannel, "buttonVerificationChannel");
        Intrinsics.checkNotNullParameter(buttonTitle, "buttonTitle");
        C3675a c3675aM15900e = C3675a.a.m15900e(C3675a.f12542e, "RetryOptions", "login_form", null, MapsKt.mapOf(TuplesKt.m57998to(DictionaryKeys.V2_PAGENAME, "AccountAccess"), TuplesKt.m57998to("spmB", "account_access"), TuplesKt.m57998to("exp_page", "account_access"), TuplesKt.m57998to("exp_page_area", "login_form"), TuplesKt.m57998to("exp_type", "retry_options"), TuplesKt.m57998to("exp_attribute", MapsKt.mapOf(TuplesKt.m57998to("verification_by", m24903b().m22732a()), TuplesKt.m57998to(ShareConstants.SHARE_TITLE, AbstractC18943a.m60840b(buttonVerificationChannel)), TuplesKt.m57998to("signIn_type", AbstractC18943a.m60839a(signInType))))), 4, null);
        if (c3675aM15900e != null) {
            AbstractC22210a.m70841a(c3675aM15900e);
        }
        AbstractC4737k.m19789b(new C20168e("view_buttons_phone_flow", (C20171h) null, (Map) null, MapsKt.mutableMapOf(TuplesKt.m57998to("type", AbstractC18943a.m60839a(signInType)), TuplesKt.m57998to("signInType", AbstractC18943a.m60839a(signInType)), TuplesKt.m57998to(ShareConstants.SHARE_TITLE, AbstractC18943a.m60840b(buttonVerificationChannel)), TuplesKt.m57998to("loginSubflow", m24903b().m22732a()), TuplesKt.m57998to("pageArea", "login_form"), TuplesKt.m57998to("spm", "login_form")), (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.confirm.InterfaceC6292b
    /* renamed from: K */
    public void mo24896K(SignInType signInType, String str) {
        if (signInType == SignInType.REGISTER && str != null) {
            AbstractC22212c.m70849b(str);
        }
        C3675a c3675aM15900e = C3675a.a.m15900e(C3675a.f12542e, "LoginStatus", "code_entry_window", null, MapsKt.mapOf(TuplesKt.m57998to(DictionaryKeys.V2_PAGENAME, "AccountAccess"), TuplesKt.m57998to("spmB", "account_access"), TuplesKt.m57998to("exp_page", "account_access"), TuplesKt.m57998to("exp_page_area", "code_entry_window"), TuplesKt.m57998to("exp_type", "verifying_code"), TuplesKt.m57998to("exp_attribute", MapsKt.mapOf(TuplesKt.m57998to("verification_by", m24903b().m22732a()), TuplesKt.m57998to("status", "successful"), TuplesKt.m57998to("signIn_type", AbstractC18943a.m60839a(signInType))))), 4, null);
        if (c3675aM15900e != null) {
            AbstractC22210a.m70841a(c3675aM15900e);
        }
        AbstractC4737k.m19789b(new C20168e("view_login_by_number", (C20171h) null, (Map) null, MapsKt.mutableMapOf(TuplesKt.m57998to("type", "login"), TuplesKt.m57998to("signInType", AbstractC18943a.m60839a(signInType)), TuplesKt.m57998to("loginSubflow", m24903b().m22732a()), TuplesKt.m57998to("status", "successful"), TuplesKt.m57998to("pageArea", "code_entry_window"), TuplesKt.m57998to("spm", "code_entry_window")), (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.confirm.InterfaceC6292b
    /* renamed from: L */
    public void mo24897L(Integer num, String str) {
        mo24892B(SignInType.REGISTER, str);
    }

    /* renamed from: b */
    public LoginFlow m24903b() {
        return this.f20839a;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.confirm.InterfaceC6292b
    /* renamed from: f */
    public void mo24898f() {
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.confirm.InterfaceC6292b
    /* renamed from: j */
    public void mo24899j(LoginFlow loginFlow) {
        Intrinsics.checkNotNullParameter(loginFlow, "<set-?>");
        this.f20839a = loginFlow;
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.confirm.InterfaceC6292b
    /* renamed from: m */
    public void mo24900m(int i11) {
    }

    @Override // com.aliexpress.aer.login.p077ui.loginByPhone.confirm.InterfaceC6292b
    /* renamed from: y */
    public void mo24901y(String phoneNumber) {
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        mo24896K(SignInType.REGISTER, phoneNumber);
    }
}
