package com.p125uc.webview.export.extension;

import android.os.Bundle;
import android.webkit.ValueCallback;
import com.p125uc.webview.export.extension.ExtImageDecoder;
import com.p125uc.webview.export.internal.interfaces.IWaStat;

/* renamed from: com.uc.webview.export.extension.b */
/* loaded from: classes5.dex */
final class C13110b implements ValueCallback<Bundle> {

    /* renamed from: a */
    final /* synthetic */ ExtImageDecoder.ImageDecoderListener f38968a;

    public C13110b(ExtImageDecoder.ImageDecoderListener imageDecoderListener) {
        this.f38968a = imageDecoderListener;
    }

    @Override // android.webkit.ValueCallback
    public final /* synthetic */ void onReceiveValue(Bundle bundle) {
        Bundle bundle2 = bundle;
        this.f38968a.onDecode(bundle2.getString("url"), bundle2.getString("format"), bundle2.getInt(IWaStat.KEY_VERIFY_RESULT));
    }
}
