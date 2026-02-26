package com.p125uc.webview.export.internal.update;

import android.webkit.ValueCallback;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.internal.setup.AbstractC13213l;
import java.util.Map;

/* renamed from: com.uc.webview.export.internal.update.f */
/* loaded from: classes5.dex */
final class C13245f implements ValueCallback<AbstractC13213l> {

    /* renamed from: a */
    final /* synthetic */ Map f39448a;

    public C13245f(Map map) {
        this.f39448a = map;
    }

    @Override // android.webkit.ValueCallback
    public final /* synthetic */ void onReceiveValue(AbstractC13213l abstractC13213l) {
        C13241b.m47227a(this.f39448a, UCCore.EVENT_EXCEPTION, abstractC13213l.getException());
    }
}
