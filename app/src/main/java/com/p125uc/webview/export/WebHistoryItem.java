package com.p125uc.webview.export;

import android.graphics.Bitmap;
import com.p125uc.webview.export.annotations.Api;

@Api
/* loaded from: classes5.dex */
public class WebHistoryItem {
    public android.webkit.WebHistoryItem mItem = null;

    public Bitmap getFavicon() {
        return this.mItem.getFavicon();
    }

    public String getOriginalUrl() {
        return this.mItem.getOriginalUrl();
    }

    public String getTitle() {
        return this.mItem.getTitle();
    }

    public String getUrl() {
        return this.mItem.getUrl();
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public synchronized WebHistoryItem m74286clone() {
        return null;
    }
}
