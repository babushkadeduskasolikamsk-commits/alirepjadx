package p293i9;

import android.text.TextUtils;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;

/* renamed from: i9.l */
/* loaded from: classes4.dex */
public class C15342l implements HostnameVerifier {

    /* renamed from: a */
    public String f45402a;

    public C15342l(String str) {
        this.f45402a = str;
    }

    /* renamed from: a */
    public String m53381a() {
        return this.f45402a;
    }

    public boolean equals(Object obj) {
        if (TextUtils.isEmpty(this.f45402a) || !(obj instanceof C15342l)) {
            return false;
        }
        String str = ((C15342l) obj).f45402a;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return this.f45402a.equals(str);
    }

    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(String str, SSLSession sSLSession) {
        return HttpsURLConnection.getDefaultHostnameVerifier().verify(this.f45402a, sSLSession);
    }
}
