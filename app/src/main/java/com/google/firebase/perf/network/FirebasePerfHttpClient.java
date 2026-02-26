package com.google.firebase.perf.network;

import androidx.annotation.Keep;
import c50.C3613k;
import com.google.firebase.perf.util.Timer;
import java.io.IOException;
import org.apache.http.HttpHost;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.ResponseHandler;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.protocol.HttpContext;
import x40.C22913g;
import z40.AbstractC23333h;
import z40.C23331f;

/* loaded from: classes5.dex */
public class FirebasePerfHttpClient {
    /* renamed from: a */
    public static Object m43828a(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, ResponseHandler responseHandler, Timer timer, C3613k c3613k) throws IOException {
        C22913g c22913gM72571c = C22913g.m72571c(c3613k);
        try {
            c22913gM72571c.m72589w(httpHost.toURI() + httpRequest.getRequestLine().getUri()).m72579j(httpRequest.getRequestLine().getMethod());
            Long lM73852a = AbstractC23333h.m73852a(httpRequest);
            if (lM73852a != null) {
                c22913gM72571c.m72582m(lM73852a.longValue());
            }
            timer.m43864g();
            c22913gM72571c.m72583n(timer.m43863e());
            return httpClient.execute(httpHost, httpRequest, new C23331f(responseHandler, timer, c22913gM72571c));
        } catch (IOException e11) {
            c22913gM72571c.m72587u(timer.m43861c());
            AbstractC23333h.m73855d(c22913gM72571c);
            throw e11;
        }
    }

    /* renamed from: b */
    public static Object m43829b(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, ResponseHandler responseHandler, HttpContext httpContext, Timer timer, C3613k c3613k) throws IOException {
        C22913g c22913gM72571c = C22913g.m72571c(c3613k);
        try {
            c22913gM72571c.m72589w(httpHost.toURI() + httpRequest.getRequestLine().getUri()).m72579j(httpRequest.getRequestLine().getMethod());
            Long lM73852a = AbstractC23333h.m73852a(httpRequest);
            if (lM73852a != null) {
                c22913gM72571c.m72582m(lM73852a.longValue());
            }
            timer.m43864g();
            c22913gM72571c.m72583n(timer.m43863e());
            return httpClient.execute(httpHost, httpRequest, new C23331f(responseHandler, timer, c22913gM72571c), httpContext);
        } catch (IOException e11) {
            c22913gM72571c.m72587u(timer.m43861c());
            AbstractC23333h.m73855d(c22913gM72571c);
            throw e11;
        }
    }

    /* renamed from: c */
    public static Object m43830c(HttpClient httpClient, HttpUriRequest httpUriRequest, ResponseHandler responseHandler, Timer timer, C3613k c3613k) throws IOException {
        C22913g c22913gM72571c = C22913g.m72571c(c3613k);
        try {
            c22913gM72571c.m72589w(httpUriRequest.getURI().toString()).m72579j(httpUriRequest.getMethod());
            Long lM73852a = AbstractC23333h.m73852a(httpUriRequest);
            if (lM73852a != null) {
                c22913gM72571c.m72582m(lM73852a.longValue());
            }
            timer.m43864g();
            c22913gM72571c.m72583n(timer.m43863e());
            return httpClient.execute(httpUriRequest, new C23331f(responseHandler, timer, c22913gM72571c));
        } catch (IOException e11) {
            c22913gM72571c.m72587u(timer.m43861c());
            AbstractC23333h.m73855d(c22913gM72571c);
            throw e11;
        }
    }

    /* renamed from: d */
    public static Object m43831d(HttpClient httpClient, HttpUriRequest httpUriRequest, ResponseHandler responseHandler, HttpContext httpContext, Timer timer, C3613k c3613k) throws IOException {
        C22913g c22913gM72571c = C22913g.m72571c(c3613k);
        try {
            c22913gM72571c.m72589w(httpUriRequest.getURI().toString()).m72579j(httpUriRequest.getMethod());
            Long lM73852a = AbstractC23333h.m73852a(httpUriRequest);
            if (lM73852a != null) {
                c22913gM72571c.m72582m(lM73852a.longValue());
            }
            timer.m43864g();
            c22913gM72571c.m72583n(timer.m43863e());
            return httpClient.execute(httpUriRequest, new C23331f(responseHandler, timer, c22913gM72571c), httpContext);
        } catch (IOException e11) {
            c22913gM72571c.m72587u(timer.m43861c());
            AbstractC23333h.m73855d(c22913gM72571c);
            throw e11;
        }
    }

    /* renamed from: e */
    public static HttpResponse m43832e(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, Timer timer, C3613k c3613k) throws IOException {
        C22913g c22913gM72571c = C22913g.m72571c(c3613k);
        try {
            c22913gM72571c.m72589w(httpHost.toURI() + httpRequest.getRequestLine().getUri()).m72579j(httpRequest.getRequestLine().getMethod());
            Long lM73852a = AbstractC23333h.m73852a(httpRequest);
            if (lM73852a != null) {
                c22913gM72571c.m72582m(lM73852a.longValue());
            }
            timer.m43864g();
            c22913gM72571c.m72583n(timer.m43863e());
            HttpResponse httpResponseExecute = httpClient.execute(httpHost, httpRequest);
            c22913gM72571c.m72587u(timer.m43861c());
            c22913gM72571c.m72580k(httpResponseExecute.getStatusLine().getStatusCode());
            Long lM73852a2 = AbstractC23333h.m73852a(httpResponseExecute);
            if (lM73852a2 != null) {
                c22913gM72571c.m72585p(lM73852a2.longValue());
            }
            String strM73853b = AbstractC23333h.m73853b(httpResponseExecute);
            if (strM73853b != null) {
                c22913gM72571c.m72584o(strM73853b);
            }
            c22913gM72571c.m72575b();
            return httpResponseExecute;
        } catch (IOException e11) {
            c22913gM72571c.m72587u(timer.m43861c());
            AbstractC23333h.m73855d(c22913gM72571c);
            throw e11;
        }
    }

    @Keep
    public static HttpResponse execute(HttpClient httpClient, HttpUriRequest httpUriRequest) throws IOException {
        return m43834g(httpClient, httpUriRequest, new Timer(), C3613k.m15724k());
    }

    /* renamed from: f */
    public static HttpResponse m43833f(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, HttpContext httpContext, Timer timer, C3613k c3613k) throws IOException {
        C22913g c22913gM72571c = C22913g.m72571c(c3613k);
        try {
            c22913gM72571c.m72589w(httpHost.toURI() + httpRequest.getRequestLine().getUri()).m72579j(httpRequest.getRequestLine().getMethod());
            Long lM73852a = AbstractC23333h.m73852a(httpRequest);
            if (lM73852a != null) {
                c22913gM72571c.m72582m(lM73852a.longValue());
            }
            timer.m43864g();
            c22913gM72571c.m72583n(timer.m43863e());
            HttpResponse httpResponseExecute = httpClient.execute(httpHost, httpRequest, httpContext);
            c22913gM72571c.m72587u(timer.m43861c());
            c22913gM72571c.m72580k(httpResponseExecute.getStatusLine().getStatusCode());
            Long lM73852a2 = AbstractC23333h.m73852a(httpResponseExecute);
            if (lM73852a2 != null) {
                c22913gM72571c.m72585p(lM73852a2.longValue());
            }
            String strM73853b = AbstractC23333h.m73853b(httpResponseExecute);
            if (strM73853b != null) {
                c22913gM72571c.m72584o(strM73853b);
            }
            c22913gM72571c.m72575b();
            return httpResponseExecute;
        } catch (IOException e11) {
            c22913gM72571c.m72587u(timer.m43861c());
            AbstractC23333h.m73855d(c22913gM72571c);
            throw e11;
        }
    }

    /* renamed from: g */
    public static HttpResponse m43834g(HttpClient httpClient, HttpUriRequest httpUriRequest, Timer timer, C3613k c3613k) throws IOException {
        C22913g c22913gM72571c = C22913g.m72571c(c3613k);
        try {
            c22913gM72571c.m72589w(httpUriRequest.getURI().toString()).m72579j(httpUriRequest.getMethod());
            Long lM73852a = AbstractC23333h.m73852a(httpUriRequest);
            if (lM73852a != null) {
                c22913gM72571c.m72582m(lM73852a.longValue());
            }
            timer.m43864g();
            c22913gM72571c.m72583n(timer.m43863e());
            HttpResponse httpResponseExecute = httpClient.execute(httpUriRequest);
            c22913gM72571c.m72587u(timer.m43861c());
            c22913gM72571c.m72580k(httpResponseExecute.getStatusLine().getStatusCode());
            Long lM73852a2 = AbstractC23333h.m73852a(httpResponseExecute);
            if (lM73852a2 != null) {
                c22913gM72571c.m72585p(lM73852a2.longValue());
            }
            String strM73853b = AbstractC23333h.m73853b(httpResponseExecute);
            if (strM73853b != null) {
                c22913gM72571c.m72584o(strM73853b);
            }
            c22913gM72571c.m72575b();
            return httpResponseExecute;
        } catch (IOException e11) {
            c22913gM72571c.m72587u(timer.m43861c());
            AbstractC23333h.m73855d(c22913gM72571c);
            throw e11;
        }
    }

    /* renamed from: h */
    public static HttpResponse m43835h(HttpClient httpClient, HttpUriRequest httpUriRequest, HttpContext httpContext, Timer timer, C3613k c3613k) throws IOException {
        C22913g c22913gM72571c = C22913g.m72571c(c3613k);
        try {
            c22913gM72571c.m72589w(httpUriRequest.getURI().toString()).m72579j(httpUriRequest.getMethod());
            Long lM73852a = AbstractC23333h.m73852a(httpUriRequest);
            if (lM73852a != null) {
                c22913gM72571c.m72582m(lM73852a.longValue());
            }
            timer.m43864g();
            c22913gM72571c.m72583n(timer.m43863e());
            HttpResponse httpResponseExecute = httpClient.execute(httpUriRequest, httpContext);
            c22913gM72571c.m72587u(timer.m43861c());
            c22913gM72571c.m72580k(httpResponseExecute.getStatusLine().getStatusCode());
            Long lM73852a2 = AbstractC23333h.m73852a(httpResponseExecute);
            if (lM73852a2 != null) {
                c22913gM72571c.m72585p(lM73852a2.longValue());
            }
            String strM73853b = AbstractC23333h.m73853b(httpResponseExecute);
            if (strM73853b != null) {
                c22913gM72571c.m72584o(strM73853b);
            }
            c22913gM72571c.m72575b();
            return httpResponseExecute;
        } catch (IOException e11) {
            c22913gM72571c.m72587u(timer.m43861c());
            AbstractC23333h.m73855d(c22913gM72571c);
            throw e11;
        }
    }

    @Keep
    public static HttpResponse execute(HttpClient httpClient, HttpUriRequest httpUriRequest, HttpContext httpContext) throws IOException {
        return m43835h(httpClient, httpUriRequest, httpContext, new Timer(), C3613k.m15724k());
    }

    @Keep
    public static <T> T execute(HttpClient httpClient, HttpUriRequest httpUriRequest, ResponseHandler<T> responseHandler) throws IOException {
        return (T) m43830c(httpClient, httpUriRequest, responseHandler, new Timer(), C3613k.m15724k());
    }

    @Keep
    public static <T> T execute(HttpClient httpClient, HttpUriRequest httpUriRequest, ResponseHandler<T> responseHandler, HttpContext httpContext) throws IOException {
        return (T) m43831d(httpClient, httpUriRequest, responseHandler, httpContext, new Timer(), C3613k.m15724k());
    }

    @Keep
    public static HttpResponse execute(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest) throws IOException {
        return m43832e(httpClient, httpHost, httpRequest, new Timer(), C3613k.m15724k());
    }

    @Keep
    public static HttpResponse execute(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, HttpContext httpContext) throws IOException {
        return m43833f(httpClient, httpHost, httpRequest, httpContext, new Timer(), C3613k.m15724k());
    }

    @Keep
    public static <T> T execute(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, ResponseHandler<? extends T> responseHandler) throws IOException {
        return (T) m43828a(httpClient, httpHost, httpRequest, responseHandler, new Timer(), C3613k.m15724k());
    }

    @Keep
    public static <T> T execute(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, ResponseHandler<? extends T> responseHandler, HttpContext httpContext) throws IOException {
        return (T) m43829b(httpClient, httpHost, httpRequest, responseHandler, httpContext, new Timer(), C3613k.m15724k());
    }
}
