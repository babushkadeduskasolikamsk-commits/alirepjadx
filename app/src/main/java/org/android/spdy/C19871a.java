package org.android.spdy;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.security.cert.CertPathValidator;
import java.security.cert.CertificateFactory;
import java.security.cert.PKIXParameters;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import java.util.HashSet;
import java.util.Set;

/* renamed from: org.android.spdy.a */
/* loaded from: classes6.dex */
public class C19871a {

    /* renamed from: e */
    public static final String[] f58624e = {"-----BEGIN CERTIFICATE-----\nMIIDdTCCAl2gAwIBAgILBAAAAAABFUtaw5QwDQYJKoZIhvcNAQEFBQAwVzELMAkG\nA1UEBhMCQkUxGTAXBgNVBAoTEEdsb2JhbFNpZ24gbnYtc2ExEDAOBgNVBAsTB1Jv\nb3QgQ0ExGzAZBgNVBAMTEkdsb2JhbFNpZ24gUm9vdCBDQTAeFw05ODA5MDExMjAw\nMDBaFw0yODAxMjgxMjAwMDBaMFcxCzAJBgNVBAYTAkJFMRkwFwYDVQQKExBHbG9i\nYWxTaWduIG52LXNhMRAwDgYDVQQLEwdSb290IENBMRswGQYDVQQDExJHbG9iYWxT\naWduIFJvb3QgQ0EwggEiMA0GCSqGSIb3DQEBAQUAA4IBDwAwggEKAoIBAQDaDuaZ\njc6j40+Kfvvxi4Mla+pIH/EqsLmVEQS98GPR4mdmzxzdzxtIK+6NiY6arymAZavp\nxy0Sy6scTHAHoT0KMM0VjU/43dSMUBUc71DuxC73/OlS8pF94G3VNTCOXkNz8kHp\n1Wrjsok6Vjk4bwY8iGlbKk3Fp1S4bInMm/k8yuX9ifUSPJJ4ltbcdG6TRGHRjcdG\nsnUOhugZitVtbNV4FpWi6cgKOOvyJBNPc1STE4U6G7weNLWLBYy5d4ux2x8gkasJ\nU26Qzns3dLlwR5EiUWMWea6xrkEmCMgZK9FGqkjWZCrXgzT/LCrBbBlDSgeF59N8\n9iFo7+ryUp9/k5DPAgMBAAGjQjBAMA4GA1UdDwEB/wQEAwIBBjAPBgNVHRMBAf8E\nBTADAQH/MB0GA1UdDgQWBBRge2YaRQ2XyolQL30EzTSo//z9SzANBgkqhkiG9w0B\nAQUFAAOCAQEA1nPnfE920I2/7LqivjTFKDK1fPxsnCwrvQmeU79rXqoRSLblCKOz\nyj1hTdNGCbM+w6DjY1Ub8rrvrTnhQ7k4o+YviiY776BQVvnGCv04zcQLcFGUl5gE\n38NflNUVyRRBnMRddWQVDf9VMOyGj/8N7yy5Y0b2qvzfvGn9LhJIZJrglfCm7ymP\nAbEVtQwdpf5pLGkkeB6zpxxxYu7KyJesF12KwvhHhm4qxFYxldBniYUr+WymXUad\nDKqC5JlR3XC321Y9YeRq4VzW9v493kHMB65jUr9TU/Qr6cf9tveCX4XSQRjbgbME\nHMUfpIBvFSDJ3gyICh3WZlXi/EjJKSZp4A==\n-----END CERTIFICATE-----\n", "-----BEGIN CERTIFICATE-----\nMIIDXzCCAkegAwIBAgILBAAAAAABIVhTCKIwDQYJKoZIhvcNAQELBQAwTDEgMB4G\nA1UECxMXR2xvYmFsU2lnbiBSb290IENBIC0gUjMxEzARBgNVBAoTCkdsb2JhbFNp\nZ24xEzARBgNVBAMTCkdsb2JhbFNpZ24wHhcNMDkwMzE4MTAwMDAwWhcNMjkwMzE4\nMTAwMDAwWjBMMSAwHgYDVQQLExdHbG9iYWxTaWduIFJvb3QgQ0EgLSBSMzETMBEG\nA1UEChMKR2xvYmFsU2lnbjETMBEGA1UEAxMKR2xvYmFsU2lnbjCCASIwDQYJKoZI\nhvcNAQEBBQADggEPADCCAQoCggEBAMwldpB5BngiFvXAg7aEyiie/QV2EcWtiHL8\nRgJDx7KKnQRfJMsuS+FggkbhUqsMgUdwbN1k0ev1LKMPgj0MK66X17YUhhB5uzsT\ngHeMCOFJ0mpiLx9e+pZo34knlTifBtc+ycsmWQ1z3rDI6SYOgxXG71uL0gRgykmm\nKPZpO/bLyCiR5Z2KYVc3rHQU3HTgOu5yLy6c+9C7v/U9AOEGM+iCK65TpjoWc4zd\nQQ4gOsC0p6Hpsk+QLjJg6VfLuQSSaGjlOCZgdbKfd/+RFO+uIEn8rUAVSNECMWEZ\nXriX7613t2Saer9fwRPvm2L7DWzgVGkWqQPabumDk3F2xmmFghcCAwEAAaNCMEAw\nDgYDVR0PAQH/BAQDAgEGMA8GA1UdEwEB/wQFMAMBAf8wHQYDVR0OBBYEFI/wS3+o\nLkUkrk1Q+mOai97i3Ru8MA0GCSqGSIb3DQEBCwUAA4IBAQBLQNvAUKr+yAzv95ZU\nRUm7lgAJQayzE4aGKAczymvmdLm6AC2upArT9fHxD4q/c2dKg8dEe3jgr25sbwMp\njjM5RcOO5LlXbKr8EpbsU8Yt5CRsuZRj+9xTaGdWPoO4zzUhw8lo/s7awlOqzJCK\n6fBdRoyV3XpYKBovHd7NADdBj+1EbddTKJd+82cEHhXXipa0095MJ6RMG3NzdvQX\nmcIfeg7jLQitChws/zyrVQ4PkX4268NXSb7hLi18YIvDQVETI53O9zJrlAGomecs\nMx86OyXShkDOOyyGeMlhLxS67ttVb9+E7gUJTb0o2HLO02JQZR7rkpeDMdmztcpH\nWD9f\n-----END CERTIFICATE-----"};

    /* renamed from: f */
    public static volatile boolean f58625f = false;

    /* renamed from: g */
    public static final Object f58626g = new Object();

    /* renamed from: h */
    public static C19871a f58627h = new C19871a();

    /* renamed from: a */
    public Set f58628a;

    /* renamed from: b */
    public volatile PKIXParameters f58629b = null;

    /* renamed from: c */
    public volatile CertPathValidator f58630c = null;

    /* renamed from: d */
    public volatile CertificateFactory f58631d = null;

    public C19871a() {
        this.f58628a = null;
        this.f58628a = new HashSet();
    }

    /* renamed from: d */
    public static C19871a m64104d() {
        return f58627h;
    }

    /* renamed from: a */
    public synchronized void m64105a() {
        if (f58625f) {
            return;
        }
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
            CertPathValidator certPathValidator = CertPathValidator.getInstance("PKIX");
            synchronized (f58626g) {
                try {
                    this.f58631d = certificateFactory;
                    this.f58630c = certPathValidator;
                    X509Certificate[] x509CertificateArr = new X509Certificate[f58624e.length];
                    int i11 = 0;
                    while (true) {
                        String[] strArr = f58624e;
                        if (i11 >= strArr.length) {
                            break;
                        }
                        x509CertificateArr[i11] = (X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(strArr[i11].getBytes(StandardCharsets.ISO_8859_1)));
                        this.f58628a.add(new TrustAnchor(x509CertificateArr[i11], null));
                        i11++;
                    }
                    m64110g(this.f58628a);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            f58625f = true;
        } catch (Throwable th3) {
            th3.printStackTrace();
        }
    }

    /* renamed from: b */
    public CertPathValidator m64106b() {
        CertPathValidator certPathValidator;
        synchronized (f58626g) {
            certPathValidator = this.f58630c;
        }
        return certPathValidator;
    }

    /* renamed from: c */
    public CertificateFactory m64107c() {
        CertificateFactory certificateFactory;
        synchronized (f58626g) {
            if (this.f58631d == null) {
                try {
                    this.f58631d = CertificateFactory.getInstance("X.509");
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
                certificateFactory = this.f58631d;
            } else {
                certificateFactory = this.f58631d;
            }
        }
        return certificateFactory;
    }

    /* renamed from: e */
    public PKIXParameters m64108e() {
        PKIXParameters pKIXParameters;
        synchronized (f58626g) {
            pKIXParameters = this.f58629b;
        }
        return pKIXParameters;
    }

    /* renamed from: f */
    public Set m64109f() {
        Set set;
        synchronized (f58626g) {
            set = this.f58628a;
        }
        return set;
    }

    /* renamed from: g */
    public PKIXParameters m64110g(Set set) {
        PKIXParameters pKIXParameters = null;
        if (set != null) {
            try {
                if (!set.isEmpty()) {
                    PKIXParameters pKIXParameters2 = new PKIXParameters((Set<TrustAnchor>) set);
                    try {
                        pKIXParameters2.setRevocationEnabled(false);
                        this.f58629b = pKIXParameters2;
                        return pKIXParameters2;
                    } catch (Exception e11) {
                        e = e11;
                        pKIXParameters = pKIXParameters2;
                        e.printStackTrace();
                        return pKIXParameters;
                    }
                }
            } catch (Exception e12) {
                e = e12;
            }
        }
        return pKIXParameters;
    }
}
