package com.aliexpress.aer.aernetwork.core;

import android.content.res.Resources;
import com.aliexpress.aer.core.network.model.request.Configuration;
import com.aliexpress.service.app.AbstractC8160a;
import gd.InterfaceC14814c;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableKeyException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.X509TrustManager;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p369io.TextStreamsKt;
import kotlin.text.Charsets;
import oc0.C19634h;
import okhttp3.C19690c;
import okhttp3.C19769x;
import okhttp3.InterfaceC19766u;
import p187eh.C14253c;
import rc0.C20743d;
import tc0.AbstractC21840a;
import tc0.C21841b;

/* renamed from: com.aliexpress.aer.aernetwork.core.g */
/* loaded from: classes.dex */
public final class C4606g {

    /* renamed from: a */
    public final String f16758a;

    /* renamed from: b */
    public final InterfaceC14814c f16759b;

    /* renamed from: c */
    public final String f16760c;

    /* renamed from: d */
    public final String f16761d;

    /* renamed from: e */
    public final String f16762e;

    /* renamed from: f */
    public final Function1 f16763f;

    /* renamed from: g */
    public final Long f16764g;

    /* renamed from: h */
    public final Protocol f16765h;

    /* renamed from: i */
    public final List f16766i;

    /* renamed from: j */
    public final List f16767j;

    /* renamed from: k */
    public boolean f16768k;

    /* renamed from: l */
    public boolean f16769l;

    /* renamed from: m */
    public boolean f16770m;

    /* renamed from: n */
    public Configuration f16771n;

    /* renamed from: com.aliexpress.aer.aernetwork.core.g$a */
    public static final class a {

        /* renamed from: a */
        public long f16772a = 52428800;

        /* renamed from: b */
        public File f16773b;

        /* renamed from: a */
        public final File m19304a() {
            return this.f16773b;
        }

        /* renamed from: b */
        public final long m19305b() {
            return this.f16772a;
        }

        /* renamed from: c */
        public final void m19306c(File file) {
            this.f16773b = file;
        }
    }

    public C4606g(String baseUrl, InterfaceC14814c resultProcessor, String devBaseUrl, String preBaseUrl, String stgBaseUrl, Function1 function1, Long l11, Protocol defaultProtocol) {
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(resultProcessor, "resultProcessor");
        Intrinsics.checkNotNullParameter(devBaseUrl, "devBaseUrl");
        Intrinsics.checkNotNullParameter(preBaseUrl, "preBaseUrl");
        Intrinsics.checkNotNullParameter(stgBaseUrl, "stgBaseUrl");
        Intrinsics.checkNotNullParameter(defaultProtocol, "defaultProtocol");
        this.f16758a = baseUrl;
        this.f16759b = resultProcessor;
        this.f16760c = devBaseUrl;
        this.f16761d = preBaseUrl;
        this.f16762e = stgBaseUrl;
        this.f16763f = function1;
        this.f16764g = l11;
        this.f16765h = defaultProtocol;
        this.f16766i = new ArrayList();
        this.f16767j = new ArrayList();
        this.f16769l = true;
        this.f16770m = true;
        this.f16771n = C14253c.f42083a;
    }

    /* renamed from: e */
    public static final boolean m19298e(C20743d c20743d, X509TrustManager x509TrustManager, String str, SSLSession sSLSession) throws SSLPeerUnverifiedException {
        Intrinsics.checkNotNull(str);
        Intrinsics.checkNotNull(sSLSession);
        if (c20743d.verify(str, sSLSession)) {
            return true;
        }
        Certificate[] peerCertificates = sSLSession.getPeerCertificates();
        Intrinsics.checkNotNullExpressionValue(peerCertificates, "getPeerCertificates(...)");
        for (Certificate certificate : peerCertificates) {
            X509Certificate[] acceptedIssuers = x509TrustManager.getAcceptedIssuers();
            Intrinsics.checkNotNullExpressionValue(acceptedIssuers, "getAcceptedIssuers(...)");
            if (!ArraysKt.contains(acceptedIssuers, certificate)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    public final C4606g m19299b(InterfaceC19766u interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        this.f16766i.add(interceptor);
        return this;
    }

    /* renamed from: c */
    public final C4606g m19300c(List list) {
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                m19299b((InterfaceC19766u) it.next());
            }
        }
        return this;
    }

    /* renamed from: d */
    public final AERNetworkClient m19301d() throws Resources.NotFoundException, NoSuchAlgorithmException, UnrecoverableKeyException, IOException, KeyStoreException, CertificateException {
        a aVar;
        AERNetworkClient aERNetworkClient = new AERNetworkClient();
        Function1 function1 = this.f16763f;
        final X509TrustManager x509TrustManagerMo62684p = null;
        if (function1 != null) {
            aVar = new a();
            function1.invoke(aVar);
        } else {
            aVar = null;
        }
        C19769x.a aVar2 = new C19769x.a();
        aVar2.m63635i(C4603d.f16735t.m19280c());
        Iterator it = this.f16766i.iterator();
        while (it.hasNext()) {
            aVar2.m63627a((InterfaceC19766u) it.next());
        }
        if (aVar != null) {
            File fileM19304a = aVar.m19304a();
            if (fileM19304a == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            aVar2.m63631e(new C19690c(fileM19304a, aVar.m19305b()));
        }
        if (this.f16764g != null) {
            long jLongValue = this.f16764g.longValue();
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            aVar2.m63633g(jLongValue, timeUnit);
            aVar2.m63626X(this.f16764g.longValue(), timeUnit);
            aVar2.m63622T(this.f16764g.longValue(), timeUnit);
        }
        if (!this.f16767j.isEmpty()) {
            C21841b.a aVar3 = new C21841b.a();
            Iterator it2 = this.f16767j.iterator();
            while (it2.hasNext()) {
                InputStream inputStreamOpenRawResource = AbstractC8160a.m30717b().getResources().openRawResource(((Number) it2.next()).intValue());
                Intrinsics.checkNotNullExpressionValue(inputStreamOpenRawResource, "openRawResource(...)");
                aVar3.m69802b(AbstractC21840a.m69797a(TextStreamsKt.readText(new BufferedReader(new InputStreamReader(inputStreamOpenRawResource, Charsets.UTF_8), 8192))));
            }
            C21841b c21841bM69803c = aVar3.m69801a().m69803c();
            X509TrustManager x509TrustManagerM69800c = c21841bM69803c.m69800c();
            aVar2.m63625W(c21841bM69803c.m69799b(), c21841bM69803c.m69800c());
            x509TrustManagerMo62684p = x509TrustManagerM69800c;
        }
        if (!this.f16769l) {
            if (x509TrustManagerMo62684p == null) {
                x509TrustManagerMo62684p = C19634h.f57590c.m62712g().mo62684p();
            }
            final C20743d c20743d = C20743d.f61321a;
            aVar2.m63620R(new HostnameVerifier() { // from class: com.aliexpress.aer.aernetwork.core.f
                @Override // javax.net.ssl.HostnameVerifier
                public final boolean verify(String str, SSLSession sSLSession) {
                    return C4606g.m19298e(c20743d, x509TrustManagerMo62684p, str, sSLSession);
                }
            });
        }
        aERNetworkClient.m19217v(aVar2.m63623U(this.f16768k).m63638l(this.f16770m).m63630d());
        aERNetworkClient.m19220y(this.f16759b);
        aERNetworkClient.m19214s(this.f16758a);
        aERNetworkClient.m19216u(this.f16760c);
        aERNetworkClient.m19218w(this.f16761d);
        aERNetworkClient.m19221z(this.f16762e);
        aERNetworkClient.m19219x(this.f16765h);
        aERNetworkClient.m19215t(this.f16771n);
        return aERNetworkClient;
    }

    /* renamed from: f */
    public final C4606g m19302f(Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        this.f16771n = configuration;
        return this;
    }

    /* renamed from: g */
    public final C4606g m19303g(boolean z11) {
        this.f16770m = z11;
        return this;
    }

    public /* synthetic */ C4606g(String str, InterfaceC14814c interfaceC14814c, String str2, String str3, String str4, Function1 function1, Long l11, Protocol protocol, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, interfaceC14814c, str2, str3, str4, (i11 & 32) != 0 ? null : function1, (i11 & 64) != 0 ? null : l11, (i11 & 128) != 0 ? Protocol.HTTPS : protocol);
    }
}
