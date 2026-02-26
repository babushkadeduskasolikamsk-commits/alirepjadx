package com.p125uc.webview.export.internal.update;

import android.webkit.ValueCallback;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.internal.setup.AbstractC13213l;
import java.util.Map;

/* renamed from: com.uc.webview.export.internal.update.e */
/* loaded from: classes5.dex */
final class C13244e implements ValueCallback<AbstractC13213l> {

    /* renamed from: a */
    final /* synthetic */ Map f39447a;

    public C13244e(Map map) {
        this.f39447a = map;
    }

    @Override // android.webkit.ValueCallback
    public final /* synthetic */ void onReceiveValue(AbstractC13213l abstractC13213l) {
        C13241b.m47227a(this.f39447a, UCCore.EVENT_PROGRESS, Integer.valueOf(abstractC13213l.getPercent()));
    }
}
