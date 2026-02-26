package p822zo;

import cf.C3675a;
import com.aliexpress.aer.core.analytics.aer.AbstractC4737k;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import com.taobao.process.interaction.utils.MonitorContants;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p015ab.InterfaceC0165a;
import p645ue.AbstractC22210a;
import pe.C20168e;
import pe.C20171h;

/* renamed from: zo.a */
/* loaded from: classes.dex */
public final class C23430a implements InterfaceC0165a {
    @Override // p015ab.InterfaceC0165a
    /* renamed from: a */
    public void mo547a(boolean z11) {
        C3675a c3675aM15902c = C3675a.f12542e.m15902c("Refresh_MTOP_Tokens_Save", MapsKt.mapOf(TuplesKt.m57998to(DictionaryKeys.V2_PAGENAME, "System"), TuplesKt.m57998to(IWaStat.KEY_VERIFY_RESULT, m74148e(z11))));
        if (c3675aM15902c != null) {
            AbstractC22210a.m70841a(c3675aM15902c);
        }
        AbstractC4737k.m19789b(new C20168e("refresh_MTOP_tokens_save", (C20171h) null, (Map) null, MapsKt.mutableMapOf(TuplesKt.m57998to("type", "logout"), TuplesKt.m57998to("status", m74148e(z11))), (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
    }

    @Override // p015ab.InterfaceC0165a
    /* renamed from: b */
    public void mo548b(String str) {
        C3675a c3675aM15902c = C3675a.f12542e.m15902c("MTOP_Technical_Logout", MapsKt.mapOf(TuplesKt.m57998to(DictionaryKeys.V2_PAGENAME, "System"), TuplesKt.m57998to("reason", str == null ? "UNKNOWN" : str)));
        if (c3675aM15902c != null) {
            AbstractC22210a.m70841a(c3675aM15902c);
        }
        AbstractC4737k.m19789b(new C20168e("MTOP_technical_logout", (C20171h) null, (Map) null, MapsKt.mutableMapOf(TuplesKt.m57998to("type", "logout"), TuplesKt.m57998to("reason", str != null ? str : "UNKNOWN")), (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
    }

    @Override // p015ab.InterfaceC0165a
    /* renamed from: c */
    public void mo549c(boolean z11, String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        mo550d(z11, reason, null);
    }

    @Override // p015ab.InterfaceC0165a
    /* renamed from: d */
    public void mo550d(boolean z11, String reason, String str) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        C3675a c3675aM15902c = C3675a.f12542e.m15902c("Refresh_MTOP_Tokens", MapsKt.mapOf(TuplesKt.m57998to(DictionaryKeys.V2_PAGENAME, "System"), TuplesKt.m57998to(IWaStat.KEY_VERIFY_RESULT, m74148e(z11)), TuplesKt.m57998to("reason", reason), TuplesKt.m57998to(MonitorContants.IpcErrorMessage, str)));
        if (c3675aM15902c != null) {
            AbstractC22210a.m70841a(c3675aM15902c);
        }
        AbstractC4737k.m19789b(new C20168e("refresh_MTOP_tokens", (C20171h) null, (Map) null, MapsKt.mutableMapOf(TuplesKt.m57998to("type", "logout"), TuplesKt.m57998to("status", m74148e(z11)), TuplesKt.m57998to("reason", reason)), (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
    }

    /* renamed from: e */
    public final String m74148e(boolean z11) {
        return z11 ? "success" : MonitorContants.IpcPhaseFail;
    }
}
