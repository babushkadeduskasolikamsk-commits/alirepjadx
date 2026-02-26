package com.p125uc.webview.export.business.setup;

import com.p125uc.webview.export.internal.interfaces.IWaStat;
import java.util.HashMap;

/* renamed from: com.uc.webview.export.business.setup.h */
/* loaded from: classes5.dex */
final class C13090h extends HashMap<String, String> {

    /* renamed from: a */
    final /* synthetic */ String f38933a;

    /* renamed from: b */
    final /* synthetic */ C13083a f38934b;

    public C13090h(C13083a c13083a, String str) {
        this.f38934b = c13083a;
        this.f38933a = str;
        put(IWaStat.BUSINESS_ELAPSE_INIT_TYPE, str);
        put(IWaStat.BUSINESS_ELAPSE_INIT_CHECK, c13083a.f38911g.f38920b);
        put(IWaStat.BUSINESS_ELAPSE_INIT_CHECK_CPU, c13083a.f38911g.f38921c);
        put(IWaStat.BUSINESS_ELAPSE_SETUP_CALLBACK, c13083a.f38911g.f38922d);
        put(IWaStat.BUSINESS_ELAPSE_SETUP_CALLBACK_CPU, c13083a.f38911g.f38923e);
        put(IWaStat.BUSINESS_ELAPSE_SUCCESS_CALLBACK, c13083a.f38911g.f38924f);
        put(IWaStat.BUSINESS_ELAPSE_SUCCESS_CALLBACK_CPU, c13083a.f38911g.f38925g);
    }
}
