package com.p125uc.webview.export.internal.setup;

import android.webkit.ValueCallback;
import com.p125uc.webview.export.extension.UCCore;

/* renamed from: com.uc.webview.export.internal.setup.ac */
/* loaded from: classes5.dex */
final class C13150ac implements ValueCallback<AbstractC13213l> {

    /* renamed from: a */
    final ValueCallback f39102a;

    /* renamed from: b */
    final /* synthetic */ C13216o f39103b;

    public C13150ac(C13216o c13216o) {
        this.f39103b = c13216o;
        this.f39102a = c13216o.getCallback(UCCore.EVENT_DOWNLOAD_EXCEPTION);
    }

    @Override // android.webkit.ValueCallback
    public final /* synthetic */ void onReceiveValue(AbstractC13213l abstractC13213l) {
        AbstractC13213l abstractC13213l2 = abstractC13213l;
        if (this.f39102a != null) {
            if (abstractC13213l2.getExtraException() != null) {
                this.f39103b.setExtraException(abstractC13213l2.getExtraException());
            }
            this.f39102a.onReceiveValue(this.f39103b);
        }
    }
}
