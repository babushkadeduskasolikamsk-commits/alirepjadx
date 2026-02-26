package com.p125uc.webview.export.internal.interfaces;

import com.p125uc.webview.export.annotations.Interface;

@Interface
/* loaded from: classes5.dex */
public interface IMimeTypeMap {
    String getExtensionFromMimeType(String str);

    String getFileExtensionFromUrlEx(String str);

    String getMimeTypeFromExtension(String str);

    boolean hasExtension(String str);

    boolean hasMimeType(String str);
}
