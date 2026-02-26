package com.alibaba.aliexpress.masonry.webview;

import android.content.Context;
import android.util.AttributeSet;
import android.webkit.WebView;
import java.util.HashMap;
import p603s7.AbstractC21454c;
import p603s7.C21452a;
import p603s7.C21453b;
import p603s7.InterfaceC21455d;
import p603s7.InterfaceC21456e;

/* loaded from: classes3.dex */
public class CustomWebView extends WebView {
    public CustomWebView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }

    public void setChromeClient(InterfaceC21455d interfaceC21455d) {
        setWebChromeClient(new C21452a(interfaceC21455d));
    }

    public void setClientSettings(InterfaceC21456e interfaceC21456e) {
        setWebViewClient(new C21453b(interfaceC21456e));
    }

    public void setSettings(HashMap<String, String> map) {
        AbstractC21454c.m68880a(this, map);
    }
}
