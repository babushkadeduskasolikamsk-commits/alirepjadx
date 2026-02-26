package rc0;

import hc0.AbstractC15097a;
import hc0.AbstractC15098b;
import java.security.cert.Certificate;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: rc0.d */
/* loaded from: classes3.dex */
public final class C20743d implements HostnameVerifier {

    /* renamed from: a */
    public static final C20743d f61321a = new C20743d();

    /* renamed from: a */
    public final List m66428a(X509Certificate certificate) throws CertificateParsingException {
        Intrinsics.checkNotNullParameter(certificate, "certificate");
        return CollectionsKt.plus((Collection) m66429b(certificate, 7), (Iterable) m66429b(certificate, 2));
    }

    /* renamed from: b */
    public final List m66429b(X509Certificate x509Certificate, int i11) throws CertificateParsingException {
        Object obj;
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames == null) {
                return CollectionsKt.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            for (List<?> list : subjectAlternativeNames) {
                if (list != null && list.size() >= 2 && Intrinsics.areEqual(list.get(0), Integer.valueOf(i11)) && (obj = list.get(1)) != null) {
                    arrayList.add((String) obj);
                }
            }
            return arrayList;
        } catch (CertificateParsingException unused) {
            return CollectionsKt.emptyList();
        }
    }

    /* renamed from: c */
    public final boolean m66430c(String host, X509Certificate certificate) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(certificate, "certificate");
        return AbstractC15098b.m52758f(host) ? m66433f(host, certificate) : m66432e(host, certificate);
    }

    /* renamed from: d */
    public final boolean m66431d(String str, String str2) {
        if (str == null || str.length() == 0 || StringsKt.startsWith$default(str, ".", false, 2, (Object) null) || StringsKt.endsWith$default(str, "..", false, 2, (Object) null) || str2 == null || str2.length() == 0 || StringsKt.startsWith$default(str2, ".", false, 2, (Object) null) || StringsKt.endsWith$default(str2, "..", false, 2, (Object) null)) {
            return false;
        }
        if (!StringsKt.endsWith$default(str, ".", false, 2, (Object) null)) {
            str = str + ".";
        }
        String str3 = str;
        if (!StringsKt.endsWith$default(str2, ".", false, 2, (Object) null)) {
            str2 = str2 + ".";
        }
        Locale locale = Locale.US;
        Intrinsics.checkNotNullExpressionValue(locale, "Locale.US");
        if (str2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String lowerCase = str2.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
        if (!StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "*", false, 2, (Object) null)) {
            return Intrinsics.areEqual(str3, lowerCase);
        }
        if (!StringsKt.startsWith$default(lowerCase, "*.", false, 2, (Object) null) || StringsKt.indexOf$default((CharSequence) lowerCase, '*', 1, false, 4, (Object) null) != -1 || str3.length() < lowerCase.length() || Intrinsics.areEqual("*.", lowerCase)) {
            return false;
        }
        String strSubstring = lowerCase.substring(1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.String).substring(startIndex)");
        if (!StringsKt.endsWith$default(str3, strSubstring, false, 2, (Object) null)) {
            return false;
        }
        int length = str3.length() - strSubstring.length();
        return length <= 0 || StringsKt.lastIndexOf$default((CharSequence) str3, '.', length + (-1), false, 4, (Object) null) == -1;
    }

    /* renamed from: e */
    public final boolean m66432e(String str, X509Certificate x509Certificate) throws CertificateParsingException {
        Locale locale = Locale.US;
        Intrinsics.checkNotNullExpressionValue(locale, "Locale.US");
        if (str == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String lowerCase = str.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
        List listM66429b = m66429b(x509Certificate, 2);
        if ((listM66429b instanceof Collection) && listM66429b.isEmpty()) {
            return false;
        }
        Iterator it = listM66429b.iterator();
        while (it.hasNext()) {
            if (f61321a.m66431d(lowerCase, (String) it.next())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public final boolean m66433f(String str, X509Certificate x509Certificate) throws CertificateParsingException {
        String strM52728e = AbstractC15097a.m52728e(str);
        List listM66429b = m66429b(x509Certificate, 7);
        if ((listM66429b instanceof Collection) && listM66429b.isEmpty()) {
            return false;
        }
        Iterator it = listM66429b.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(strM52728e, AbstractC15097a.m52728e((String) it.next()))) {
                return true;
            }
        }
        return false;
    }

    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(String host, SSLSession session) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(session, "session");
        try {
            Certificate certificate = session.getPeerCertificates()[0];
            if (certificate != null) {
                return m66430c(host, (X509Certificate) certificate);
            }
            throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
        } catch (SSLException unused) {
            return false;
        }
    }
}
