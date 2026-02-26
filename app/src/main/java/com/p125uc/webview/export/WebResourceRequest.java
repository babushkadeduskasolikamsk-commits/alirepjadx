package com.p125uc.webview.export;

import android.net.Uri;
import com.p125uc.webview.export.annotations.Api;
import java.util.Map;

@Api
/* loaded from: classes5.dex */
public class WebResourceRequest {

    /* renamed from: a */
    String f38799a;

    /* renamed from: b */
    Map<String, String> f38800b;

    /* renamed from: c */
    Uri f38801c;

    /* renamed from: d */
    boolean f38802d;

    /* renamed from: e */
    boolean f38803e;

    /* renamed from: f */
    boolean f38804f;

    public WebResourceRequest(String str, Map<String, String> map, String str2, boolean z11, boolean z12) {
        this.f38799a = str;
        this.f38800b = map;
        this.f38801c = Uri.parse(str2);
        this.f38802d = z11;
        this.f38803e = z12;
    }

    public String getMethod() {
        return this.f38799a;
    }

    public Map<String, String> getRequestHeaders() {
        return this.f38800b;
    }

    public Uri getUrl() {
        return this.f38801c;
    }

    public boolean hasGesture() {
        return this.f38802d;
    }

    public boolean isForMainFrame() {
        return this.f38803e;
    }

    public boolean isRedirect() {
        return this.f38804f;
    }

    public void setMethod(String str) {
        this.f38799a = str;
    }

    public void setRequestHeaders(Map<String, String> map) {
        this.f38800b = map;
    }

    public void setUrl(String str) {
        this.f38801c = Uri.parse(str);
    }

    public String toString() {
        return "method=" + this.f38799a + ",header=" + this.f38800b + ",uri=" + this.f38801c + ",hasGesture=" + this.f38802d + ",isForMainFrame=" + this.f38803e;
    }

    public void setUrl(Uri uri) {
        this.f38801c = uri;
    }

    public WebResourceRequest(String str, Map<String, String> map, String str2, boolean z11, boolean z12, boolean z13) {
        this.f38804f = z13;
        this.f38799a = str;
        this.f38800b = map;
        this.f38801c = Uri.parse(str2);
        this.f38802d = z11;
        this.f38803e = z12;
    }

    public WebResourceRequest(String str, Map<String, String> map, Uri uri, boolean z11, boolean z12) {
        this.f38799a = str;
        this.f38800b = map;
        this.f38801c = uri;
        this.f38802d = z11;
        this.f38803e = z12;
    }

    public WebResourceRequest(String str, String str2, Map<String, String> map) {
        this.f38799a = str;
        this.f38800b = map;
        this.f38801c = Uri.parse(str2);
    }

    public WebResourceRequest(String str, Map<String, String> map) {
        this("Get", str, map);
    }
}
