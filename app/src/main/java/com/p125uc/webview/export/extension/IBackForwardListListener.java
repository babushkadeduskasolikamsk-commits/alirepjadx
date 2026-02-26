package com.p125uc.webview.export.extension;

import com.p125uc.webview.export.WebHistoryItem;
import com.p125uc.webview.export.annotations.Api;

@Api
/* loaded from: classes5.dex */
public interface IBackForwardListListener {
    void onIndexChanged(WebHistoryItem webHistoryItem, int i11);

    void onNewHistoryItem(WebHistoryItem webHistoryItem);
}
