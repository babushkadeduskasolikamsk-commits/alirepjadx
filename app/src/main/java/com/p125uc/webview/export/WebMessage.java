package com.p125uc.webview.export;

import com.p125uc.webview.export.annotations.Api;

@Api
/* loaded from: classes5.dex */
public class WebMessage {

    /* renamed from: a */
    private String f38797a;

    /* renamed from: b */
    private WebMessagePort[] f38798b;

    public WebMessage(String str) {
        this.f38797a = str;
    }

    public String getData() {
        return this.f38797a;
    }

    public WebMessagePort[] getPorts() {
        return this.f38798b;
    }

    public WebMessage(String str, WebMessagePort[] webMessagePortArr) {
        this.f38797a = str;
        this.f38798b = webMessagePortArr;
    }
}
