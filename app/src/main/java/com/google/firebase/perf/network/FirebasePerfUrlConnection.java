package com.google.firebase.perf.network;

import androidx.annotation.Keep;
import c50.C3613k;
import com.google.firebase.perf.util.C12207j;
import com.google.firebase.perf.util.Timer;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import javax.net.ssl.HttpsURLConnection;
import x40.C22913g;
import z40.AbstractC23333h;
import z40.C23328c;
import z40.C23329d;

/* loaded from: classes.dex */
public class FirebasePerfUrlConnection {
    /* renamed from: a */
    public static Object m43837a(C12207j c12207j, C3613k c3613k, Timer timer) throws IOException {
        timer.m43864g();
        long jM43863e = timer.m43863e();
        C22913g c22913gM72571c = C22913g.m72571c(c3613k);
        try {
            URLConnection uRLConnectionM43886a = c12207j.m43886a();
            return uRLConnectionM43886a instanceof HttpsURLConnection ? new C23329d((HttpsURLConnection) uRLConnectionM43886a, timer, c22913gM72571c).getContent() : uRLConnectionM43886a instanceof HttpURLConnection ? new C23328c((HttpURLConnection) uRLConnectionM43886a, timer, c22913gM72571c).getContent() : uRLConnectionM43886a.getContent();
        } catch (IOException e11) {
            c22913gM72571c.m72583n(jM43863e);
            c22913gM72571c.m72587u(timer.m43861c());
            c22913gM72571c.m72589w(c12207j.toString());
            AbstractC23333h.m73855d(c22913gM72571c);
            throw e11;
        }
    }

    /* renamed from: b */
    public static Object m43838b(C12207j c12207j, Class[] clsArr, C3613k c3613k, Timer timer) throws IOException {
        timer.m43864g();
        long jM43863e = timer.m43863e();
        C22913g c22913gM72571c = C22913g.m72571c(c3613k);
        try {
            URLConnection uRLConnectionM43886a = c12207j.m43886a();
            return uRLConnectionM43886a instanceof HttpsURLConnection ? new C23329d((HttpsURLConnection) uRLConnectionM43886a, timer, c22913gM72571c).getContent(clsArr) : uRLConnectionM43886a instanceof HttpURLConnection ? new C23328c((HttpURLConnection) uRLConnectionM43886a, timer, c22913gM72571c).getContent(clsArr) : uRLConnectionM43886a.getContent(clsArr);
        } catch (IOException e11) {
            c22913gM72571c.m72583n(jM43863e);
            c22913gM72571c.m72587u(timer.m43861c());
            c22913gM72571c.m72589w(c12207j.toString());
            AbstractC23333h.m73855d(c22913gM72571c);
            throw e11;
        }
    }

    /* renamed from: c */
    public static InputStream m43839c(C12207j c12207j, C3613k c3613k, Timer timer) throws IOException {
        if (!C3613k.m15724k().m15741u()) {
            return c12207j.m43886a().getInputStream();
        }
        timer.m43864g();
        long jM43863e = timer.m43863e();
        C22913g c22913gM72571c = C22913g.m72571c(c3613k);
        try {
            URLConnection uRLConnectionM43886a = c12207j.m43886a();
            return uRLConnectionM43886a instanceof HttpsURLConnection ? new C23329d((HttpsURLConnection) uRLConnectionM43886a, timer, c22913gM72571c).getInputStream() : uRLConnectionM43886a instanceof HttpURLConnection ? new C23328c((HttpURLConnection) uRLConnectionM43886a, timer, c22913gM72571c).getInputStream() : uRLConnectionM43886a.getInputStream();
        } catch (IOException e11) {
            c22913gM72571c.m72583n(jM43863e);
            c22913gM72571c.m72587u(timer.m43861c());
            c22913gM72571c.m72589w(c12207j.toString());
            AbstractC23333h.m73855d(c22913gM72571c);
            throw e11;
        }
    }

    @Keep
    public static Object getContent(URL url) throws IOException {
        return m43837a(new C12207j(url), C3613k.m15724k(), new Timer());
    }

    @Keep
    public static Object instrument(Object obj) throws IOException {
        return obj instanceof HttpsURLConnection ? new C23329d((HttpsURLConnection) obj, new Timer(), C22913g.m72571c(C3613k.m15724k())) : obj instanceof HttpURLConnection ? new C23328c((HttpURLConnection) obj, new Timer(), C22913g.m72571c(C3613k.m15724k())) : obj;
    }

    @Keep
    public static InputStream openStream(URL url) throws IOException {
        return m43839c(new C12207j(url), C3613k.m15724k(), new Timer());
    }

    @Keep
    public static Object getContent(URL url, Class[] clsArr) throws IOException {
        return m43838b(new C12207j(url), clsArr, C3613k.m15724k(), new Timer());
    }
}
