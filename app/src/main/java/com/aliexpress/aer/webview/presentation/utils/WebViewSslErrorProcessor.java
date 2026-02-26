package com.aliexpress.aer.webview.presentation.utils;

import android.content.Context;
import android.content.res.Resources;
import android.net.http.SslCertificate;
import android.net.http.SslError;
import android.util.Base64;
import com.aliexpress.aer.core.firebase.utils.AbstractC4882b;
import com.aliexpress.service.utils.AbstractC8190i;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p369io.CloseableKt;
import kotlin.p369io.TextStreamsKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import p715wn.AbstractC22790d;
import s30.C21415i;

/* loaded from: classes4.dex */
public final class WebViewSslErrorProcessor {

    /* renamed from: b */
    public static final C7608a f23580b = new C7608a(null);

    /* renamed from: c */
    public static final List f23581c = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(AbstractC22790d.f67679c), Integer.valueOf(AbstractC22790d.f67680d), Integer.valueOf(AbstractC22790d.f67677a), Integer.valueOf(AbstractC22790d.f67678b)});

    /* renamed from: d */
    public static final String f23582d = WebViewSslErrorProcessor.class.getSimpleName();

    /* renamed from: a */
    public final TrustManagerFactory f23583a;

    @Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/aliexpress/aer/webview/presentation/utils/WebViewSslErrorProcessor$UnhandledSslUntrustedErrorException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "<init>", "(Ljava/lang/String;)V", "module-aer-webview_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class UnhandledSslUntrustedErrorException extends Exception {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UnhandledSslUntrustedErrorException(@NotNull String message) {
            super(message);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    @Metadata(m57990d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m57991d2 = {"Lcom/aliexpress/aer/webview/presentation/utils/WebViewSslErrorProcessor$WebViewSslProcessorException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "cause", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "module-aer-webview_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class WebViewSslProcessorException extends Exception {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WebViewSslProcessorException(@NotNull String message, @NotNull Throwable cause) {
            super(message, cause);
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(cause, "cause");
        }
    }

    /* renamed from: com.aliexpress.aer.webview.presentation.utils.WebViewSslErrorProcessor$a */
    public static final class C7608a {
        public /* synthetic */ C7608a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final WebViewSslErrorProcessor m28912a(Context context) throws Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(context, "context");
            List list = WebViewSslErrorProcessor.f23581c;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                InputStream inputStreamOpenRawResource = context.getResources().openRawResource(((Number) it.next()).intValue());
                Intrinsics.checkNotNullExpressionValue(inputStreamOpenRawResource, "openRawResource(...)");
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpenRawResource, Charsets.UTF_8), 8192);
                try {
                    String text = TextStreamsKt.readText(bufferedReader);
                    CloseableKt.closeFinally(bufferedReader, null);
                    arrayList.add(text);
                } finally {
                }
            }
            return new WebViewSslErrorProcessor(arrayList);
        }

        public C7608a() {
        }
    }

    public WebViewSslErrorProcessor(List certStringList) throws NoSuchAlgorithmException, IOException, CertificateException, KeyStoreException {
        Intrinsics.checkNotNullParameter(certStringList, "certStringList");
        CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
        KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
        keyStore.load(null, null);
        int i11 = 0;
        for (Object obj : certStringList) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(m28909b(m28910c(StringsKt.trimIndent((String) obj))));
            try {
                Certificate certificateGenerateCertificate = certificateFactory.generateCertificate(byteArrayInputStream);
                CloseableKt.closeFinally(byteArrayInputStream, null);
                keyStore.setCertificateEntry("ca_" + i11, certificateGenerateCertificate);
                i11 = i12;
            } finally {
            }
        }
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        Intrinsics.checkNotNullExpressionValue(trustManagerFactory, "getInstance(...)");
        this.f23583a = trustManagerFactory;
        trustManagerFactory.init(keyStore);
    }

    /* renamed from: b */
    public final byte[] m28909b(String str) {
        byte[] bArrDecode = Base64.decode(str, 2);
        Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
        return bArrDecode;
    }

    /* renamed from: c */
    public final String m28910c(String str) {
        return StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(str, "\\s+", "", false, 4, (Object) null), "\n", "", false, 4, (Object) null), "-----BEGIN PUBLIC KEY-----", "", false, 4, (Object) null), "-----END PUBLIC KEY-----", "", false, 4, (Object) null), "-----BEGIN CERTIFICATE-----", "", false, 4, (Object) null), "-----END CERTIFICATE-----", "", false, 4, (Object) null);
    }

    /* renamed from: d */
    public final boolean m28911d(SslError error) throws IllegalAccessException, NoSuchFieldException, SecurityException, CertificateException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(error, "error");
        boolean z11 = false;
        if (error.getPrimaryError() == 3) {
            SslCertificate certificate = error.getCertificate();
            try {
                Field declaredField = certificate.getClass().getDeclaredField("mX509Certificate");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(certificate);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                X509Certificate[] x509CertificateArr = {(X509Certificate) obj};
                Iterator it = ArrayIteratorKt.iterator(this.f23583a.getTrustManagers());
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    TrustManager trustManager = (TrustManager) it.next();
                    if (trustManager instanceof X509TrustManager) {
                        try {
                            ((X509TrustManager) trustManager).checkServerTrusted(x509CertificateArr, "generic");
                            z11 = true;
                            break;
                        } catch (Exception e11) {
                            WebViewSslProcessorException webViewSslProcessorException = new WebViewSslProcessorException("verify trustManager failed", e11);
                            AbstractC8190i.m30866d(f23582d, webViewSslProcessorException, new Object[0]);
                            C21415i.m68740b().m68743e(webViewSslProcessorException);
                        }
                    }
                }
            } catch (Exception e12) {
                WebViewSslProcessorException webViewSslProcessorException2 = new WebViewSslProcessorException("verify cert fail", e12);
                AbstractC8190i.m30864b(f23582d, "verify cert fail", webViewSslProcessorException2, new Object[0]);
                C21415i c21415iM68740b = C21415i.m68740b();
                Intrinsics.checkNotNullExpressionValue(c21415iM68740b, "getInstance(...)");
                AbstractC4882b.m20318f(c21415iM68740b, webViewSslProcessorException2, null, 2, null);
            }
            if (!z11) {
                C21415i c21415iM68740b2 = C21415i.m68740b();
                Intrinsics.checkNotNullExpressionValue(c21415iM68740b2, "getInstance(...)");
                AbstractC4882b.m20318f(c21415iM68740b2, new UnhandledSslUntrustedErrorException("Unhandled SSL_UNTRUSTED error: " + error), null, 2, null);
            }
        }
        return z11;
    }
}
