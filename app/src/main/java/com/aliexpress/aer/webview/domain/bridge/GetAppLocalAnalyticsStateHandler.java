package com.aliexpress.aer.webview.domain.bridge;

import com.aliexpress.aer.core.analytics.aer.page.AbstractC4750c;
import com.aliexpress.aer.core.analytics.network.aer.debug.C4791a;
import com.aliexpress.aer.core.analytics.network.aer.debug.InterfaceC4795e;
import com.aliexpress.aer.webview.data.pojo.AppLocalAnalyticsState;
import com.aliexpress.aer.webview.data.pojo.Event;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.Map;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import p516qe.C20467d;
import p516qe.C20468e;

/* loaded from: classes4.dex */
public final class GetAppLocalAnalyticsStateHandler implements InterfaceC7519d {

    /* renamed from: a */
    public final String f23299a = "GET_APP_LOCAL_ANALYTICS_STATE";

    /* renamed from: b */
    public final Gson f23300b = new Gson();

    /* renamed from: c */
    public final Type f23301c = new TypeToken<Map<String, ? extends Object>>() { // from class: com.aliexpress.aer.webview.domain.bridge.GetAppLocalAnalyticsStateHandler$typeToken$1
    }.m44864e();

    @Override // com.aliexpress.aer.webview.domain.bridge.InterfaceC7519d
    /* renamed from: a */
    public Object mo28497a(Event event, Continuation continuation) {
        String str;
        InterfaceC4795e interfaceC4795eM20037a = C4791a.f17209a.m20037a();
        if (interfaceC4795eM20037a.isEnabled()) {
            str = interfaceC4795eM20037a.mo19989b() + "&" + interfaceC4795eM20037a.mo19988a();
        } else {
            str = null;
        }
        Object objM44586o = this.f23300b.m44586o(this.f23300b.m44593w(new AppLocalAnalyticsState(C20467d.f60189a.m65456e(), C20468e.f60192a.m65461b(), AbstractC4750c.m19865a().m19817g(), str, null)), this.f23301c);
        Intrinsics.checkNotNullExpressionValue(objM44586o, "fromJson(...)");
        return event.makeSuccess((Map) objM44586o);
    }
}
