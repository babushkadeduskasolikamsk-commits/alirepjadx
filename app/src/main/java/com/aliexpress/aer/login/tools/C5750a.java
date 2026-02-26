package com.aliexpress.aer.login.tools;

import cf.C3675a;
import com.aliexpress.aer.core.analytics.aer.AbstractC4737k;
import com.aliexpress.aer.tokenInfo.memory.InterfaceC7476b;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import com.taobao.process.interaction.utils.MonitorContants;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p645ue.AbstractC22210a;
import pe.C20168e;
import pe.C20171h;

/* renamed from: com.aliexpress.aer.login.tools.a */
/* loaded from: classes.dex */
public final class C5750a implements InterfaceC7476b {
    @Override // com.aliexpress.aer.tokenInfo.memory.InterfaceC7476b
    /* renamed from: a */
    public void mo23189a(boolean z11) {
        C3675a c3675aM15902c = C3675a.f12542e.m15902c("Refresh_Local_Tokens_Save", MapsKt.mapOf(TuplesKt.m57998to(DictionaryKeys.V2_PAGENAME, "System"), TuplesKt.m57998to(IWaStat.KEY_VERIFY_RESULT, m23196h(z11))));
        if (c3675aM15902c != null) {
            AbstractC22210a.m70841a(c3675aM15902c);
        }
        AbstractC4737k.m19789b(new C20168e("refresh_local_tokens_save", (C20171h) null, (Map) null, MapsKt.mutableMapOf(TuplesKt.m57998to("type", "logout"), TuplesKt.m57998to("status", m23196h(z11))), (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
    }

    @Override // com.aliexpress.aer.tokenInfo.memory.InterfaceC7476b
    /* renamed from: b */
    public void mo23190b(String str) {
        C3675a c3675aM15902c = C3675a.f12542e.m15902c("Technical_Logout", MapsKt.mapOf(TuplesKt.m57998to(DictionaryKeys.V2_PAGENAME, "System"), TuplesKt.m57998to("reason", str == null ? "UNKNOWN" : str)));
        if (c3675aM15902c != null) {
            AbstractC22210a.m70841a(c3675aM15902c);
        }
        AbstractC4737k.m19789b(new C20168e("technical_logout", (C20171h) null, (Map) null, MapsKt.mutableMapOf(TuplesKt.m57998to("type", "logout"), TuplesKt.m57998to("reason", str != null ? str : "UNKNOWN")), (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
    }

    @Override // com.aliexpress.aer.tokenInfo.memory.InterfaceC7476b
    /* renamed from: c */
    public void mo23191c(boolean z11, String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        C3675a c3675aM15902c = C3675a.f12542e.m15902c("Refresh_Local_Tokens_Init", MapsKt.mapOf(TuplesKt.m57998to(DictionaryKeys.V2_PAGENAME, "System"), TuplesKt.m57998to(IWaStat.KEY_VERIFY_RESULT, m23196h(z11)), TuplesKt.m57998to("reason", reason)));
        if (c3675aM15902c != null) {
            AbstractC22210a.m70841a(c3675aM15902c);
        }
        AbstractC4737k.m19789b(new C20168e("refresh_local_tokens_init", (C20171h) null, (Map) null, MapsKt.mutableMapOf(TuplesKt.m57998to("type", "logout"), TuplesKt.m57998to("status", m23196h(z11)), TuplesKt.m57998to("reason", reason)), (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
    }

    @Override // com.aliexpress.aer.tokenInfo.memory.InterfaceC7476b
    /* renamed from: d */
    public void mo23192d(boolean z11, String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        C3675a c3675aM15902c = C3675a.f12542e.m15902c("Refresh_Local_Tokens_Result", MapsKt.mapOf(TuplesKt.m57998to(DictionaryKeys.V2_PAGENAME, "System"), TuplesKt.m57998to(IWaStat.KEY_VERIFY_RESULT, m23196h(z11)), TuplesKt.m57998to("reason", reason)));
        if (c3675aM15902c != null) {
            AbstractC22210a.m70841a(c3675aM15902c);
        }
        AbstractC4737k.m19789b(new C20168e("refresh_local_tokens_result", (C20171h) null, (Map) null, MapsKt.mutableMapOf(TuplesKt.m57998to("type", "logout"), TuplesKt.m57998to("status", m23196h(z11)), TuplesKt.m57998to("reason", reason)), (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
    }

    @Override // com.aliexpress.aer.tokenInfo.memory.InterfaceC7476b
    /* renamed from: e */
    public void mo23193e() {
        C3675a c3675aM15902c = C3675a.f12542e.m15902c("Refresh_Local_Tokens", MapsKt.mapOf(TuplesKt.m57998to(DictionaryKeys.V2_PAGENAME, "System")));
        if (c3675aM15902c != null) {
            AbstractC22210a.m70841a(c3675aM15902c);
        }
        AbstractC4737k.m19789b(new C20168e("refresh_local_tokens", (C20171h) null, (Map) null, MapsKt.mutableMapOf(TuplesKt.m57998to("type", "logout")), (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
    }

    @Override // com.aliexpress.aer.tokenInfo.memory.InterfaceC7476b
    /* renamed from: f */
    public void mo23194f(boolean z11, String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        C3675a c3675aM15902c = C3675a.f12542e.m15902c("Refresh_Local_Tokens_Confirm", MapsKt.mapOf(TuplesKt.m57998to(DictionaryKeys.V2_PAGENAME, "System"), TuplesKt.m57998to(IWaStat.KEY_VERIFY_RESULT, m23196h(z11)), TuplesKt.m57998to("reason", reason)));
        if (c3675aM15902c != null) {
            AbstractC22210a.m70841a(c3675aM15902c);
        }
        AbstractC4737k.m19789b(new C20168e("refresh_local_tokens_confirm", (C20171h) null, (Map) null, MapsKt.mutableMapOf(TuplesKt.m57998to("type", "logout"), TuplesKt.m57998to("status", m23196h(z11)), TuplesKt.m57998to("reason", reason)), (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
    }

    @Override // com.aliexpress.aer.tokenInfo.memory.InterfaceC7476b
    /* renamed from: g */
    public void mo23195g(boolean z11) {
        C3675a c3675aM15902c = C3675a.f12542e.m15902c("Refresh_Local_Tokens_Save_Confirm", MapsKt.mapOf(TuplesKt.m57998to(DictionaryKeys.V2_PAGENAME, "System"), TuplesKt.m57998to(IWaStat.KEY_VERIFY_RESULT, m23196h(z11))));
        if (c3675aM15902c != null) {
            AbstractC22210a.m70841a(c3675aM15902c);
        }
        AbstractC4737k.m19789b(new C20168e("refresh_local_tokens_save_confirm", (C20171h) null, (Map) null, MapsKt.mutableMapOf(TuplesKt.m57998to("type", "logout"), TuplesKt.m57998to("status", m23196h(z11))), (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
    }

    /* renamed from: h */
    public final String m23196h(boolean z11) {
        return z11 ? "success" : MonitorContants.IpcPhaseFail;
    }
}
