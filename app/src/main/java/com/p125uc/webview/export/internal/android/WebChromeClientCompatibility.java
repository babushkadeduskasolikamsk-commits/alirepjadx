package com.p125uc.webview.export.internal.android;

import android.content.Intent;
import android.net.Uri;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import com.p125uc.webview.export.WebChromeClient;
import com.p125uc.webview.export.WebView;
import com.p125uc.webview.export.annotations.Jni;

/* loaded from: classes5.dex */
public class WebChromeClientCompatibility extends WebChromeClient {

    /* renamed from: a */
    protected WebView f39012a;

    /* renamed from: b */
    protected com.p125uc.webview.export.WebChromeClient f39013b;

    /* renamed from: com.uc.webview.export.internal.android.WebChromeClientCompatibility$a */
    public class C13115a extends WebChromeClient.FileChooserParams {

        /* renamed from: b */
        private WebChromeClient.FileChooserParams f39015b;

        public C13115a(WebChromeClient.FileChooserParams fileChooserParams) {
            this.f39015b = fileChooserParams;
        }

        @Override // com.uc.webview.export.WebChromeClient.FileChooserParams
        public final Intent createIntent() {
            return this.f39015b.createIntent();
        }

        @Override // com.uc.webview.export.WebChromeClient.FileChooserParams
        public final String[] getAcceptTypes() {
            return this.f39015b.getAcceptTypes();
        }

        @Override // com.uc.webview.export.WebChromeClient.FileChooserParams
        public final String getFilenameHint() {
            return this.f39015b.getFilenameHint();
        }

        @Override // com.uc.webview.export.WebChromeClient.FileChooserParams
        public final int getMode() {
            return this.f39015b.getMode();
        }

        @Override // com.uc.webview.export.WebChromeClient.FileChooserParams
        public final CharSequence getTitle() {
            return this.f39015b.getTitle();
        }

        @Override // com.uc.webview.export.WebChromeClient.FileChooserParams
        public final boolean isCaptureEnabled() {
            return this.f39015b.isCaptureEnabled();
        }
    }

    @Override // android.webkit.WebChromeClient
    @Jni
    public boolean onShowFileChooser(android.webkit.WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        return this.f39013b.onShowFileChooser(this.f39012a, valueCallback, fileChooserParams == null ? null : new C13115a(fileChooserParams));
    }
}
