package com.p125uc.webview.export.extension;

import com.p125uc.webview.export.WebView;
import com.p125uc.webview.export.annotations.Api;
import com.p125uc.webview.export.internal.SDKFactory;
import com.p125uc.webview.export.internal.interfaces.InvokeObject;
import com.p125uc.webview.export.internal.interfaces.UCMobileWebKit;

@Api
/* loaded from: classes5.dex */
public class ExtImageDecoder {

    @Api
    public static class ExtImageDecoderParam {
        public String format = "";
        public String version = "";
        public String decoderPath = "";
        public String[] dependedPath = null;
        public String filenameExtension = "";
        public int headerLength = 0;
        public boolean progressiveDecode = true;
    }

    @Api
    public interface ImageDecoderListener extends InvokeObject {
        void onDecode(String str, String str2, int i11);

        void onInit(int i11);
    }

    public static void requestExtImageDecoderResult() {
        UCMobileWebKit uCMobileWebKit;
        if (WebView.getCoreType() != 3 || (uCMobileWebKit = SDKFactory.f38980d) == null) {
            return;
        }
        try {
            uCMobileWebKit.invoke(106, null);
        } catch (AbstractMethodError unused) {
        }
    }

    public static void setExtImageDecoder(ExtImageDecoderParam extImageDecoderParam, ImageDecoderListener imageDecoderListener) {
        if (imageDecoderListener == null) {
            return;
        }
        if (WebView.getCoreType() != 3 || SDKFactory.f38980d == null) {
            imageDecoderListener.onInit(3);
        } else {
            try {
                SDKFactory.f38980d.invoke(105, new Object[]{extImageDecoderParam, new C13109a(imageDecoderListener), new C13110b(imageDecoderListener)});
            } catch (AbstractMethodError unused) {
            }
        }
    }
}
