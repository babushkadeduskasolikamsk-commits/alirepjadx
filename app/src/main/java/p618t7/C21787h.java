package p618t7;

import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;

/* renamed from: t7.h */
/* loaded from: classes4.dex */
public class C21787h {

    /* renamed from: c */
    public static final C21787h f64223c = new C21787h();

    /* renamed from: a */
    public SSLContext f64224a;

    /* renamed from: b */
    public SSLSocketFactory f64225b;

    public C21787h() throws NoSuchAlgorithmException, KeyManagementException {
        TrustManager[] trustManagerArr = {new C21784e()};
        try {
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            this.f64224a = sSLContext;
            sSLContext.init(null, trustManagerArr, new SecureRandom());
            this.f64225b = this.f64224a.getSocketFactory();
        } catch (KeyManagementException | NoSuchAlgorithmException unused) {
        }
    }

    /* renamed from: b */
    public static C21787h m69660b() {
        return f64223c;
    }

    /* renamed from: a */
    public SSLSocketFactory m69661a() {
        return this.f64225b;
    }
}
