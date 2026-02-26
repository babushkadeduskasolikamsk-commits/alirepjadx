package com.p125uc.webview.export.internal.interfaces;

import android.net.http.SslCertificate;
import android.net.http.SslError;
import com.p125uc.webview.export.annotations.Reflection;
import java.util.List;
import java.util.Map;

@Reflection
/* loaded from: classes5.dex */
public interface EventHandler {
    void certificate(SslCertificate sslCertificate);

    void data(byte[] bArr, int i11);

    void endData();

    void error(int i11, String str);

    int getNetworkEngin();

    int getResourceType();

    boolean handleSslErrorRequest(SslError sslError);

    void headers(Object obj);

    void headers(Map<String, List<String>> map);

    boolean isSynchronous();

    void setNetworkEngin(int i11);

    void setRequest(IRequest iRequest);

    void setResourceType(int i11);

    void status(int i11, int i12, int i13, String str);
}
