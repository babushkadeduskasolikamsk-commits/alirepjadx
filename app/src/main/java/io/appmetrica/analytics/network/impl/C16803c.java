package io.appmetrica.analytics.network.impl;

import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.network.internal.Call;
import io.appmetrica.analytics.network.internal.NetworkClient;
import io.appmetrica.analytics.network.internal.Request;
import java.net.ProtocolException;
import java.util.Iterator;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;
import org.jetbrains.annotations.NotNull;

/* renamed from: io.appmetrica.analytics.network.impl.c */
/* loaded from: classes6.dex */
public final class C16803c implements Call {

    /* renamed from: a */
    public final NetworkClient f49038a;

    /* renamed from: b */
    public final Request f49039b;

    /* renamed from: c */
    public final C16804d f49040c;

    @VisibleForTesting
    public C16803c(@NotNull NetworkClient networkClient, @NotNull Request request, @NotNull C16804d c16804d) {
        this.f49038a = networkClient;
        this.f49039b = request;
        this.f49040c = c16804d;
    }

    /* renamed from: a */
    public final void m55673a(HttpsURLConnection httpsURLConnection) throws ProtocolException {
        Iterator<T> it = this.f49039b.getHeaders().entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            httpsURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        Integer readTimeout = this.f49038a.getReadTimeout();
        if (readTimeout != null) {
            httpsURLConnection.setReadTimeout(readTimeout.intValue());
        }
        Integer connectTimeout = this.f49038a.getConnectTimeout();
        if (connectTimeout != null) {
            httpsURLConnection.setConnectTimeout(connectTimeout.intValue());
        }
        Boolean useCaches = this.f49038a.getUseCaches();
        if (useCaches != null) {
            httpsURLConnection.setUseCaches(useCaches.booleanValue());
        }
        Boolean instanceFollowRedirects = this.f49038a.getInstanceFollowRedirects();
        if (instanceFollowRedirects != null) {
            httpsURLConnection.setInstanceFollowRedirects(instanceFollowRedirects.booleanValue());
        }
        httpsURLConnection.setRequestMethod(this.f49039b.getMethod());
        SSLSocketFactory sslSocketFactory = this.f49038a.getSslSocketFactory();
        if (sslSocketFactory != null) {
            httpsURLConnection.setSSLSocketFactory(sslSocketFactory);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:11|62|12|13|(3:61|15|(3:49|17|18))|29|59|30|(3:55|31|32)|33|57|42|43|44) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0, types: [java.lang.Throwable] */
    @Override // io.appmetrica.analytics.network.internal.Call
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final io.appmetrica.analytics.network.internal.Response execute() {
        /*
            Method dump skipped, instructions count: 217
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.network.impl.C16803c.execute():io.appmetrica.analytics.network.internal.Response");
    }

    public C16803c(@NotNull NetworkClient networkClient, @NotNull Request request) {
        this(networkClient, request, new C16804d());
    }
}
