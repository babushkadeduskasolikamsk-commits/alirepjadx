package com.bumptech.glide.load.data;

import android.text.TextUtils;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.HttpException;
import com.bumptech.glide.load.data.InterfaceC8316d;
import com.bumptech.glide.load.model.GlideUrl;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLConnection;
import java.util.Map;
import tv.AbstractC21941g;
import tv.C21937c;

/* renamed from: com.bumptech.glide.load.data.j */
/* loaded from: classes.dex */
public class C8322j implements InterfaceC8316d {

    /* renamed from: g */
    public static final b f25624g = new a();

    /* renamed from: a */
    public final GlideUrl f25625a;

    /* renamed from: b */
    public final int f25626b;

    /* renamed from: c */
    public final b f25627c;

    /* renamed from: d */
    public HttpURLConnection f25628d;

    /* renamed from: e */
    public InputStream f25629e;

    /* renamed from: f */
    public volatile boolean f25630f;

    /* renamed from: com.bumptech.glide.load.data.j$a */
    public static class a implements b {
        @Override // com.bumptech.glide.load.data.C8322j.b
        /* renamed from: a */
        public HttpURLConnection mo31381a(URL url) {
            return (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection()));
        }
    }

    /* renamed from: com.bumptech.glide.load.data.j$b */
    public interface b {
        /* renamed from: a */
        HttpURLConnection mo31381a(URL url);
    }

    public C8322j(GlideUrl glideUrl, int i11) {
        this(glideUrl, i11, f25624g);
    }

    /* renamed from: b */
    public static int m31375b(HttpURLConnection httpURLConnection) {
        try {
            return httpURLConnection.getResponseCode();
        } catch (IOException unused) {
            Log.isLoggable("HttpUrlFetcher", 3);
            return -1;
        }
    }

    /* renamed from: d */
    public static boolean m31376d(int i11) {
        return i11 / 100 == 2;
    }

    /* renamed from: e */
    public static boolean m31377e(int i11) {
        return i11 / 100 == 3;
    }

    /* renamed from: a */
    public final HttpURLConnection m31378a(URL url, Map map) throws HttpException {
        try {
            HttpURLConnection httpURLConnectionMo31381a = this.f25627c.mo31381a(url);
            for (Map.Entry entry : map.entrySet()) {
                httpURLConnectionMo31381a.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
            }
            httpURLConnectionMo31381a.setConnectTimeout(this.f25626b);
            httpURLConnectionMo31381a.setReadTimeout(this.f25626b);
            httpURLConnectionMo31381a.setUseCaches(false);
            httpURLConnectionMo31381a.setDoInput(true);
            httpURLConnectionMo31381a.setInstanceFollowRedirects(false);
            return httpURLConnectionMo31381a;
        } catch (IOException e11) {
            throw new HttpException("URL.openConnection threw", 0, e11);
        }
    }

    /* renamed from: c */
    public final InputStream m31379c(HttpURLConnection httpURLConnection) throws HttpException {
        try {
            if (TextUtils.isEmpty(httpURLConnection.getContentEncoding())) {
                this.f25629e = C21937c.m70035b(httpURLConnection.getInputStream(), httpURLConnection.getContentLength());
            } else {
                if (Log.isLoggable("HttpUrlFetcher", 3)) {
                    httpURLConnection.getContentEncoding();
                }
                this.f25629e = httpURLConnection.getInputStream();
            }
            return this.f25629e;
        } catch (IOException e11) {
            throw new HttpException("Failed to obtain InputStream", m31375b(httpURLConnection), e11);
        }
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8316d
    public void cancel() {
        this.f25630f = true;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8316d
    public void cleanup() throws IOException {
        InputStream inputStream = this.f25629e;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.f25628d;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.f25628d = null;
    }

    /* renamed from: f */
    public final InputStream m31380f(URL url, int i11, URL url2, Map map) throws IOException {
        if (i11 >= 5) {
            throw new HttpException("Too many (> 5) redirects!", -1);
        }
        if (url2 != null) {
            try {
                if (url.toURI().equals(url2.toURI())) {
                    throw new HttpException("In re-direct loop", -1);
                }
            } catch (URISyntaxException unused) {
            }
        }
        HttpURLConnection httpURLConnectionM31378a = m31378a(url, map);
        this.f25628d = httpURLConnectionM31378a;
        try {
            httpURLConnectionM31378a.connect();
            this.f25629e = this.f25628d.getInputStream();
            if (this.f25630f) {
                return null;
            }
            int iM31375b = m31375b(this.f25628d);
            if (m31376d(iM31375b)) {
                return m31379c(this.f25628d);
            }
            if (!m31377e(iM31375b)) {
                if (iM31375b == -1) {
                    throw new HttpException(iM31375b);
                }
                try {
                    throw new HttpException(this.f25628d.getResponseMessage(), iM31375b);
                } catch (IOException e11) {
                    throw new HttpException("Failed to get a response message", iM31375b, e11);
                }
            }
            String headerField = this.f25628d.getHeaderField("Location");
            if (TextUtils.isEmpty(headerField)) {
                throw new HttpException("Received empty or null redirect url", iM31375b);
            }
            try {
                URL url3 = new URL(url, headerField);
                cleanup();
                return m31380f(url3, i11 + 1, url, map);
            } catch (MalformedURLException e12) {
                throw new HttpException("Bad redirect url: " + headerField, iM31375b, e12);
            }
        } catch (IOException e13) {
            throw new HttpException("Failed to connect or obtain data", m31375b(this.f25628d), e13);
        }
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8316d
    public Class getDataClass() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8316d
    public DataSource getDataSource() {
        return DataSource.REMOTE;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8316d
    public void loadData(Priority priority, InterfaceC8316d.a aVar) {
        long jM70045b = AbstractC21941g.m70045b();
        try {
            try {
                aVar.onDataReady(m31380f(this.f25625a.toURL(), 0, null, this.f25625a.getHeaders()));
                if (Log.isLoggable("HttpUrlFetcher", 2)) {
                    AbstractC21941g.m70044a(jM70045b);
                }
            } catch (IOException e11) {
                Log.isLoggable("HttpUrlFetcher", 3);
                aVar.onLoadFailed(e11);
                if (Log.isLoggable("HttpUrlFetcher", 2)) {
                    AbstractC21941g.m70044a(jM70045b);
                }
            }
        } catch (Throwable th2) {
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                AbstractC21941g.m70044a(jM70045b);
            }
            throw th2;
        }
    }

    public C8322j(GlideUrl glideUrl, int i11, b bVar) {
        this.f25625a = glideUrl;
        this.f25626b = i11;
        this.f25627c = bVar;
    }
}
