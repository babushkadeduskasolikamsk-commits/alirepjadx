package com.p125uc.webview.export.business.setup;

import android.webkit.ValueCallback;
import com.p125uc.webview.export.internal.setup.AbstractC13213l;
import com.p125uc.webview.export.utility.SetupTask;
import java.util.Map;

/* renamed from: com.uc.webview.export.business.setup.q */
/* loaded from: classes5.dex */
final class C13099q implements ValueCallback<AbstractC13213l> {

    /* renamed from: a */
    final ValueCallback<SetupTask> f38945a;

    /* renamed from: b */
    final /* synthetic */ Map.Entry f38946b;

    /* renamed from: c */
    final /* synthetic */ C13098p f38947c;

    public C13099q(C13098p c13098p, Map.Entry entry) {
        this.f38947c = c13098p;
        this.f38946b = entry;
        this.f38945a = (ValueCallback) entry.getValue();
    }

    @Override // android.webkit.ValueCallback
    public final /* bridge */ /* synthetic */ void onReceiveValue(AbstractC13213l abstractC13213l) {
        this.f38945a.onReceiveValue(this.f38947c);
    }
}
