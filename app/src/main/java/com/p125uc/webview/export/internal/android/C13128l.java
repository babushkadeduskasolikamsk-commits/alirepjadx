package com.p125uc.webview.export.internal.android;

import android.content.Intent;
import com.p125uc.webview.export.WebChromeClient;
import com.p125uc.webview.export.internal.utility.C13264p;

/* renamed from: com.uc.webview.export.internal.android.l */
/* loaded from: classes5.dex */
final class C13128l extends WebChromeClient.FileChooserParams {

    /* renamed from: a */
    final /* synthetic */ String f39033a;

    /* renamed from: b */
    final /* synthetic */ String f39034b;

    /* renamed from: c */
    final /* synthetic */ C13125i f39035c;

    public C13128l(C13125i c13125i, String str, String str2) {
        this.f39035c = c13125i;
        this.f39033a = str;
        this.f39034b = str2;
    }

    @Override // com.uc.webview.export.WebChromeClient.FileChooserParams
    public final Intent createIntent() {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setTypeAndNormalize(getAcceptTypes()[0]);
        return intent;
    }

    @Override // com.uc.webview.export.WebChromeClient.FileChooserParams
    public final String[] getAcceptTypes() {
        return new String[]{C13264p.m47395a(this.f39033a) ? "*/*" : this.f39033a};
    }

    @Override // com.uc.webview.export.WebChromeClient.FileChooserParams
    public final String getFilenameHint() {
        return "";
    }

    @Override // com.uc.webview.export.WebChromeClient.FileChooserParams
    public final int getMode() {
        return 0;
    }

    @Override // com.uc.webview.export.WebChromeClient.FileChooserParams
    public final CharSequence getTitle() {
        return "";
    }

    @Override // com.uc.webview.export.WebChromeClient.FileChooserParams
    public final boolean isCaptureEnabled() {
        return !C13264p.m47395a(this.f39034b);
    }
}
