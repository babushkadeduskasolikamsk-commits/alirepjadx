package com.p125uc.webview.export.internal.interfaces;

import com.p125uc.webview.export.annotations.Reflection;
import java.util.Map;

@Reflection
/* loaded from: classes5.dex */
public interface IRequestData {
    Map<String, String> getHeaders();

    String getMethod();

    String getUrl();

    void setHeaders(Map<String, String> map);

    void setMethod(String str);

    void setUrl(String str);
}
