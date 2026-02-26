package com.p125uc.webview.export;

import com.p125uc.webview.export.annotations.Api;
import java.io.InputStream;
import java.util.Map;

@Api
/* loaded from: classes5.dex */
public class WebResourceResponse {

    /* renamed from: a */
    private String f38805a;

    /* renamed from: b */
    private String f38806b;

    /* renamed from: c */
    private InputStream f38807c;

    /* renamed from: d */
    private String f38808d = "OK";

    /* renamed from: e */
    private int f38809e = 200;

    /* renamed from: f */
    private Map<String, String> f38810f;

    public WebResourceResponse(String str, String str2, InputStream inputStream) {
        this.f38805a = str;
        this.f38806b = str2;
        this.f38807c = inputStream;
    }

    public InputStream getData() {
        return this.f38807c;
    }

    public String getEncoding() {
        return this.f38806b;
    }

    public String getMimeType() {
        return this.f38805a;
    }

    public String getReasonPhrase() {
        return this.f38808d;
    }

    public Map<String, String> getResponseHeaders() {
        return this.f38810f;
    }

    public int getStatusCode() {
        return this.f38809e;
    }

    public void setData(InputStream inputStream) {
        this.f38807c = inputStream;
    }

    public void setEncoding(String str) {
        this.f38806b = str;
    }

    public void setMimeType(String str) {
        this.f38805a = str;
    }

    public void setResponseHeaders(Map<String, String> map) {
        this.f38810f = map;
    }

    public void setStatusCodeAndReasonPhrase(int i11, String str) {
        this.f38808d = str;
        this.f38809e = i11;
    }
}
