package com.p125uc.webview.export.extension;

import android.webkit.ValueCallback;
import com.p125uc.webview.export.extension.ExtImageDecoder;

/* renamed from: com.uc.webview.export.extension.a */
/* loaded from: classes5.dex */
final class C13109a implements ValueCallback<Integer> {

    /* renamed from: a */
    final /* synthetic */ ExtImageDecoder.ImageDecoderListener f38967a;

    public C13109a(ExtImageDecoder.ImageDecoderListener imageDecoderListener) {
        this.f38967a = imageDecoderListener;
    }

    @Override // android.webkit.ValueCallback
    public final /* synthetic */ void onReceiveValue(Integer num) {
        this.f38967a.onInit(num.intValue());
    }
}
