package com.alipay.p087a.p088a.p089a.p090a;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.CookieManager;
import com.aliexpress.service.utils.concurrent.FixedSizeBlockingDeque;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URI;
import java.net.URL;
import java.util.HashMap;
import java.util.concurrent.Callable;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpHost;
import org.apache.http.HttpResponse;
import org.apache.http.client.CookieStore;
import org.apache.http.client.HttpRequestRetryHandler;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.entity.AbstractHttpEntity;
import org.apache.http.entity.ByteArrayEntity;
import org.apache.http.impl.client.BasicCookieStore;
import org.apache.http.protocol.BasicHttpContext;
import org.apache.http.protocol.HttpContext;

/* renamed from: com.alipay.a.a.a.a.l */
/* loaded from: classes4.dex */
public final class CallableC8206l implements Callable {

    /* renamed from: q */
    public static final HttpRequestRetryHandler f25283q = new C8220z();

    /* renamed from: a */
    public C8202h f25284a;

    /* renamed from: b */
    public Context f25285b;

    /* renamed from: c */
    public C8204j f25286c;

    /* renamed from: d */
    public HttpUriRequest f25287d;

    /* renamed from: g */
    public CookieManager f25290g;

    /* renamed from: h */
    public AbstractHttpEntity f25291h;

    /* renamed from: i */
    public HttpHost f25292i;

    /* renamed from: j */
    public URL f25293j;

    /* renamed from: k */
    public String f25294k;

    /* renamed from: p */
    public String f25299p;

    /* renamed from: e */
    public HttpContext f25288e = new BasicHttpContext();

    /* renamed from: f */
    public CookieStore f25289f = new BasicCookieStore();

    /* renamed from: l */
    public int f25295l = 0;

    /* renamed from: m */
    public boolean f25296m = false;

    /* renamed from: n */
    public boolean f25297n = false;

    /* renamed from: o */
    public String f25298o = null;

    public CallableC8206l(C8202h c8202h, C8204j c8204j) {
        this.f25284a = c8202h;
        this.f25285b = c8202h.f25260a;
        this.f25286c = c8204j;
    }

    /* renamed from: a */
    public static long m30914a(String[] strArr) {
        String str;
        for (int i11 = 0; i11 < strArr.length; i11++) {
            if ("max-age".equalsIgnoreCase(strArr[i11]) && (str = strArr[i11 + 1]) != null) {
                try {
                    return Long.parseLong(str);
                } catch (Exception unused) {
                    continue;
                }
            }
        }
        return 0L;
    }

    /* renamed from: b */
    public static C8203i m30915b(HttpResponse httpResponse) {
        C8203i c8203i = new C8203i();
        for (Header header : httpResponse.getAllHeaders()) {
            c8203i.f25270a.put(header.getName(), header.getValue());
        }
        return c8203i;
    }

    /* renamed from: e */
    public static HashMap m30916e(String str) {
        HashMap map = new HashMap();
        for (String str2 : str.split(FixedSizeBlockingDeque.SEPERATOR_1)) {
            String[] strArrSplit = str2.indexOf(61) == -1 ? new String[]{"Content-Type", str2} : str2.split("=");
            map.put(strArrSplit[0], strArrSplit[1]);
        }
        return map;
    }

    /* renamed from: g */
    public static long m30917g(HttpResponse httpResponse) {
        Header firstHeader = httpResponse.getFirstHeader("Cache-Control");
        if (firstHeader != null) {
            String[] strArrSplit = firstHeader.getValue().split("=");
            if (strArrSplit.length >= 2) {
                try {
                    return m30914a(strArrSplit);
                } catch (NumberFormatException unused) {
                }
            }
        }
        Header firstHeader2 = httpResponse.getFirstHeader("Expires");
        if (firstHeader2 != null) {
            return C8196b.m30895g(firstHeader2.getValue()) - System.currentTimeMillis();
        }
        return 0L;
    }

    /* renamed from: c */
    public final C8204j m30918c() {
        return this.f25286c;
    }

    /* renamed from: d */
    public final AbstractC8210p m30919d(HttpResponse httpResponse, int i11, String str) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        String str2;
        Thread.currentThread().getId();
        HttpEntity entity = httpResponse.getEntity();
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        String str3 = null;
        if (entity == null || httpResponse.getStatusLine().getStatusCode() != 200) {
            if (entity == null) {
                httpResponse.getStatusLine().getStatusCode();
            }
            return null;
        }
        Thread.currentThread().getId();
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            m30920f(entity, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            this.f25297n = false;
            this.f25284a.f25265f += System.currentTimeMillis() - jCurrentTimeMillis;
            this.f25284a.f25263d += byteArray.length;
            C8205k c8205k = new C8205k(m30915b(httpResponse), i11, str, byteArray);
            long jM30917g = m30917g(httpResponse);
            Header contentType = httpResponse.getEntity().getContentType();
            if (contentType != null) {
                HashMap mapM30916e = m30916e(contentType.getValue());
                String str4 = (String) mapM30916e.get("charset");
                str3 = (String) mapM30916e.get("Content-Type");
                str2 = str4;
            } else {
                str2 = null;
            }
            c8205k.m30932a(str3);
            c8205k.f25281g = str2;
            c8205k.f25279e = System.currentTimeMillis();
            c8205k.f25280f = jM30917g;
            try {
                byteArrayOutputStream.close();
                return c8205k;
            } catch (IOException e11) {
                throw new RuntimeException("ArrayOutputStream close error!", e11.getCause());
            }
        } catch (Throwable th3) {
            th = th3;
            byteArrayOutputStream2 = byteArrayOutputStream;
            if (byteArrayOutputStream2 != null) {
                try {
                    byteArrayOutputStream2.close();
                } catch (IOException e12) {
                    throw new RuntimeException("ArrayOutputStream close error!", e12.getCause());
                }
            }
            throw th;
        }
    }

    /* renamed from: f */
    public final void m30920f(HttpEntity httpEntity, OutputStream outputStream) throws IllegalStateException, IOException {
        InputStream inputStreamM30891c = C8196b.m30891c(httpEntity);
        httpEntity.getContentLength();
        try {
            try {
                byte[] bArr = new byte[2048];
                while (true) {
                    int i11 = inputStreamM30891c.read(bArr);
                    if (i11 == -1 || this.f25286c.f25301a) {
                        break;
                    }
                    outputStream.write(bArr, 0, i11);
                    this.f25286c.m30931a();
                }
                outputStream.flush();
                AbstractC8207m.m30929a(inputStreamM30891c);
            } catch (Exception e11) {
                e11.getCause();
                throw new IOException("HttpWorker Request Error!" + e11.getLocalizedMessage());
            }
        } catch (Throwable th2) {
            AbstractC8207m.m30929a(inputStreamM30891c);
            throw th2;
        }
    }

    /* renamed from: h */
    public final URI m30921h() {
        String str = this.f25286c.f25271b;
        String str2 = this.f25294k;
        if (str2 != null) {
            str = str2;
        }
        if (str != null) {
            return new URI(str);
        }
        throw new RuntimeException("url should not be null");
    }

    /* renamed from: i */
    public final HttpUriRequest m30922i() {
        HttpUriRequest httpUriRequest = this.f25287d;
        if (httpUriRequest != null) {
            return httpUriRequest;
        }
        if (this.f25291h == null) {
            C8204j c8204j = this.f25286c;
            byte[] bArr = c8204j.f25272c;
            String strM30911b = c8204j.m30911b("gzip");
            if (bArr != null) {
                if (TextUtils.equals(strM30911b, MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES)) {
                    this.f25291h = C8196b.m30893e(bArr);
                } else {
                    this.f25291h = new ByteArrayEntity(bArr);
                }
                this.f25291h.setContentType(this.f25286c.f25273d);
            }
        }
        AbstractHttpEntity abstractHttpEntity = this.f25291h;
        if (abstractHttpEntity != null) {
            HttpPost httpPost = new HttpPost(m30921h());
            httpPost.setEntity(abstractHttpEntity);
            this.f25287d = httpPost;
        } else {
            this.f25287d = new HttpGet(m30921h());
        }
        return this.f25287d;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0106  */
    @Override // java.util.concurrent.Callable
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.alipay.p087a.p088a.p089a.p090a.AbstractC8210p call() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 982
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.p087a.p088a.p089a.p090a.CallableC8206l.call():com.alipay.a.a.a.a.p");
    }

    /* renamed from: k */
    public final void m30924k() throws UnsupportedOperationException {
        HttpUriRequest httpUriRequest = this.f25287d;
        if (httpUriRequest != null) {
            httpUriRequest.abort();
        }
    }

    /* renamed from: l */
    public final String m30925l() {
        if (!TextUtils.isEmpty(this.f25299p)) {
            return this.f25299p;
        }
        String strM30911b = this.f25286c.m30911b("operationType");
        this.f25299p = strM30911b;
        return strM30911b;
    }

    /* renamed from: m */
    public final int m30926m() {
        URL urlM30927n = m30927n();
        return urlM30927n.getPort() == -1 ? urlM30927n.getDefaultPort() : urlM30927n.getPort();
    }

    /* renamed from: n */
    public final URL m30927n() {
        URL url = this.f25293j;
        if (url != null) {
            return url;
        }
        URL url2 = new URL(this.f25286c.f25271b);
        this.f25293j = url2;
        return url2;
    }

    /* renamed from: o */
    public final CookieManager m30928o() {
        CookieManager cookieManager = this.f25290g;
        if (cookieManager != null) {
            return cookieManager;
        }
        CookieManager cookieManager2 = CookieManager.getInstance();
        this.f25290g = cookieManager2;
        return cookieManager2;
    }
}
