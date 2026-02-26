package p149d7;

import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;

/* renamed from: d7.a */
/* loaded from: classes3.dex */
public class C13977a {

    /* renamed from: c */
    public static final C13977a f41471c = new C13977a();

    /* renamed from: a */
    public SSLContext f41472a;

    /* renamed from: b */
    public SSLSocketFactory f41473b;

    public C13977a() throws NoSuchAlgorithmException, KeyManagementException {
        TrustManager[] trustManagerArr = {new C13978b()};
        try {
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            this.f41472a = sSLContext;
            sSLContext.init(null, trustManagerArr, new SecureRandom());
            this.f41473b = this.f41472a.getSocketFactory();
        } catch (KeyManagementException | NoSuchAlgorithmException unused) {
        }
    }

    /* renamed from: b */
    public static C13977a m49505b() {
        return f41471c;
    }

    /* renamed from: a */
    public SSLSocketFactory m49506a() {
        return this.f41473b;
    }
}
