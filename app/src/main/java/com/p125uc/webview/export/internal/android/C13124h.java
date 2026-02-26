package com.p125uc.webview.export.internal.android;

import com.p125uc.webview.export.WebBackForwardList;
import com.p125uc.webview.export.WebHistoryItem;

/* renamed from: com.uc.webview.export.internal.android.h */
/* loaded from: classes5.dex */
final class C13124h extends WebBackForwardList {

    /* renamed from: com.uc.webview.export.internal.android.h$a */
    public class a extends WebHistoryItem {
        public a(android.webkit.WebHistoryItem webHistoryItem) {
            this.mItem = webHistoryItem;
        }
    }

    public C13124h(android.webkit.WebBackForwardList webBackForwardList) {
        this.mList = webBackForwardList;
    }

    @Override // com.p125uc.webview.export.WebBackForwardList
    public final WebHistoryItem createItem(android.webkit.WebHistoryItem webHistoryItem) {
        return new a(webHistoryItem);
    }
}
