package com.p125uc.webview.export.business.setup;

import com.p125uc.webview.export.internal.interfaces.IWaStat;
import java.util.HashMap;

/* renamed from: com.uc.webview.export.business.setup.b */
/* loaded from: classes5.dex */
final class C13084b extends HashMap<String, String> {

    /* renamed from: a */
    final /* synthetic */ C13083a f38927a;

    public C13084b(C13083a c13083a) {
        this.f38927a = c13083a;
        put(IWaStat.BUSINESS_INIT_START, Long.toString(c13083a.f38906b.f38852a));
        put(IWaStat.BUSINESS_CHECK_INPUT_CONDITIONS, Long.toString(c13083a.f38908d.f38852a));
        put(IWaStat.BUSINESS_CHECK_NEW_CORE, Long.toString(c13083a.f38909e.f38852a));
        put(IWaStat.BUSINESS_CHECK_OLD_CORE, Long.toString(c13083a.f38910f.f38852a));
        put(IWaStat.BUSINESS_INIT_PROCESS, Long.toString(c13083a.f38907c.f38852a));
    }
}
