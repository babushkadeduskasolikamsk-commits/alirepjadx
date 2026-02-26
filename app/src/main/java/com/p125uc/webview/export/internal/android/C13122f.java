package com.p125uc.webview.export.internal.android;

import android.webkit.MimeTypeMap;
import com.p125uc.webview.export.internal.interfaces.IMimeTypeMap;

/* renamed from: com.uc.webview.export.internal.android.f */
/* loaded from: classes5.dex */
public final class C13122f implements IMimeTypeMap {

    /* renamed from: a */
    private MimeTypeMap f39024a = MimeTypeMap.getSingleton();

    @Override // com.p125uc.webview.export.internal.interfaces.IMimeTypeMap
    public final String getExtensionFromMimeType(String str) {
        return this.f39024a.getExtensionFromMimeType(str);
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IMimeTypeMap
    public final String getFileExtensionFromUrlEx(String str) {
        return MimeTypeMap.getFileExtensionFromUrl(str);
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IMimeTypeMap
    public final String getMimeTypeFromExtension(String str) {
        return this.f39024a.getMimeTypeFromExtension(str);
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IMimeTypeMap
    public final boolean hasExtension(String str) {
        return this.f39024a.hasExtension(str);
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IMimeTypeMap
    public final boolean hasMimeType(String str) {
        return this.f39024a.hasMimeType(str);
    }
}
