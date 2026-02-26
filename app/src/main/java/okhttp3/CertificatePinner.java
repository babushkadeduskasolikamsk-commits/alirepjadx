package okhttp3;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.security.Principal;
import java.security.PublicKey;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import rc0.AbstractC20742c;

/* loaded from: classes3.dex */
public final class CertificatePinner {

    /* renamed from: a */
    public final Set f57670a;

    /* renamed from: b */
    public final AbstractC20742c f57671b;

    /* renamed from: d */
    public static final C19682b f57669d = new C19682b(null);

    /* renamed from: c */
    public static final CertificatePinner f57668c = new C19681a().m62821b();

    /* renamed from: okhttp3.CertificatePinner$a */
    public static final class C19681a {

        /* renamed from: a */
        public final List f57672a = new ArrayList();

        /* renamed from: a */
        public final C19681a m62820a(String pattern, String... pins) {
            Intrinsics.checkNotNullParameter(pattern, "pattern");
            Intrinsics.checkNotNullParameter(pins, "pins");
            for (String str : pins) {
                this.f57672a.add(new C19683c(pattern, str));
            }
            return this;
        }

        /* renamed from: b */
        public final CertificatePinner m62821b() {
            return new CertificatePinner(CollectionsKt.toSet(this.f57672a), null, 2, 0 == true ? 1 : 0);
        }
    }

    /* renamed from: okhttp3.CertificatePinner$b */
    public static final class C19682b {
        public C19682b() {
        }

        /* renamed from: a */
        public final String m62822a(Certificate certificate) {
            Intrinsics.checkNotNullParameter(certificate, "certificate");
            if (!(certificate instanceof X509Certificate)) {
                throw new IllegalArgumentException("Certificate pinning requires X509 certificates");
            }
            return "sha256/" + m62824c((X509Certificate) certificate).base64();
        }

        /* renamed from: b */
        public final ByteString m62823b(X509Certificate sha1Hash) {
            Intrinsics.checkNotNullParameter(sha1Hash, "$this$sha1Hash");
            ByteString.Companion companion = ByteString.INSTANCE;
            PublicKey publicKey = sha1Hash.getPublicKey();
            Intrinsics.checkNotNullExpressionValue(publicKey, "publicKey");
            byte[] encoded = publicKey.getEncoded();
            Intrinsics.checkNotNullExpressionValue(encoded, "publicKey.encoded");
            return ByteString.Companion.m63694h(companion, encoded, 0, 0, 3, null).sha1();
        }

        /* renamed from: c */
        public final ByteString m62824c(X509Certificate sha256Hash) {
            Intrinsics.checkNotNullParameter(sha256Hash, "$this$sha256Hash");
            ByteString.Companion companion = ByteString.INSTANCE;
            PublicKey publicKey = sha256Hash.getPublicKey();
            Intrinsics.checkNotNullExpressionValue(publicKey, "publicKey");
            byte[] encoded = publicKey.getEncoded();
            Intrinsics.checkNotNullExpressionValue(encoded, "publicKey.encoded");
            return ByteString.Companion.m63694h(companion, encoded, 0, 0, 3, null).sha256();
        }

        public /* synthetic */ C19682b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: okhttp3.CertificatePinner$c */
    /* loaded from: classes6.dex */
    public static final class C19683c {

        /* renamed from: a */
        public final String f57673a;

        /* renamed from: b */
        public final String f57674b;

        /* renamed from: c */
        public final ByteString f57675c;

        /* JADX WARN: Removed duplicated region for block: B:14:0x0048 A[PHI: r5
  0x0048: PHI (r5v3 java.lang.String) = (r5v1 java.lang.String), (r5v1 java.lang.String), (r5v4 java.lang.String) binds: [B:13:0x0046, B:11:0x003a, B:5:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:17:0x004d  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x00ef  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public C19683c(java.lang.String r12, java.lang.String r13) {
            /*
                Method dump skipped, instructions count: 266
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.CertificatePinner.C19683c.<init>(java.lang.String, java.lang.String):void");
        }

        /* renamed from: a */
        public final ByteString m62825a() {
            return this.f57675c;
        }

        /* renamed from: b */
        public final String m62826b() {
            return this.f57674b;
        }

        /* renamed from: c */
        public final boolean m62827c(String hostname) {
            Intrinsics.checkNotNullParameter(hostname, "hostname");
            if (StringsKt.startsWith$default(this.f57673a, "**.", false, 2, (Object) null)) {
                int length = this.f57673a.length() - 3;
                int length2 = hostname.length() - length;
                return StringsKt__StringsJVMKt.regionMatches(hostname, hostname.length() - length, this.f57673a, 3, length, (16 & 16) != 0 ? false : false) && (length2 == 0 || hostname.charAt(length2 - 1) == '.');
            }
            if (!StringsKt.startsWith$default(this.f57673a, "*.", false, 2, (Object) null)) {
                return Intrinsics.areEqual(hostname, this.f57673a);
            }
            int length3 = this.f57673a.length() - 1;
            return StringsKt__StringsJVMKt.regionMatches(hostname, hostname.length() - length3, this.f57673a, 1, length3, (16 & 16) != 0 ? false : false) && StringsKt.lastIndexOf$default((CharSequence) hostname, '.', (hostname.length() - length3) + (-1), false, 4, (Object) null) == -1;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C19683c)) {
                return false;
            }
            C19683c c19683c = (C19683c) obj;
            return Intrinsics.areEqual(this.f57673a, c19683c.f57673a) && Intrinsics.areEqual(this.f57674b, c19683c.f57674b) && Intrinsics.areEqual(this.f57675c, c19683c.f57675c);
        }

        public int hashCode() {
            return (((this.f57673a.hashCode() * 31) + this.f57674b.hashCode()) * 31) + this.f57675c.hashCode();
        }

        public String toString() {
            return this.f57674b + '/' + this.f57675c.base64();
        }
    }

    public CertificatePinner(Set pins, AbstractC20742c abstractC20742c) {
        Intrinsics.checkNotNullParameter(pins, "pins");
        this.f57670a = pins;
        this.f57671b = abstractC20742c;
    }

    /* renamed from: a */
    public final void m62815a(final String hostname, final List peerCertificates) {
        Intrinsics.checkNotNullParameter(hostname, "hostname");
        Intrinsics.checkNotNullParameter(peerCertificates, "peerCertificates");
        m62816b(hostname, new Function0<List<? extends X509Certificate>>() { // from class: okhttp3.CertificatePinner$check$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final List<? extends X509Certificate> invoke() {
                List listMo64557a;
                AbstractC20742c abstractC20742cM62818d = this.this$0.m62818d();
                if (abstractC20742cM62818d == null || (listMo64557a = abstractC20742cM62818d.mo64557a(peerCertificates, hostname)) == null) {
                    listMo64557a = peerCertificates;
                }
                List<Certificate> list = listMo64557a;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                for (Certificate certificate : list) {
                    if (certificate == null) {
                        throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
                    }
                    arrayList.add((X509Certificate) certificate);
                }
                return arrayList;
            }
        });
    }

    /* renamed from: b */
    public final void m62816b(String hostname, Function0 cleanedPeerCertificatesFn) throws SSLPeerUnverifiedException {
        Intrinsics.checkNotNullParameter(hostname, "hostname");
        Intrinsics.checkNotNullParameter(cleanedPeerCertificatesFn, "cleanedPeerCertificatesFn");
        List<C19683c> listM62817c = m62817c(hostname);
        if (listM62817c.isEmpty()) {
            return;
        }
        List<X509Certificate> list = (List) cleanedPeerCertificatesFn.invoke();
        for (X509Certificate x509Certificate : list) {
            ByteString byteStringM62824c = null;
            ByteString byteStringM62823b = null;
            for (C19683c c19683c : listM62817c) {
                String strM62826b = c19683c.m62826b();
                int iHashCode = strM62826b.hashCode();
                if (iHashCode != -903629273) {
                    if (iHashCode != 3528965 || !strM62826b.equals("sha1")) {
                        throw new AssertionError("unsupported hashAlgorithm: " + c19683c.m62826b());
                    }
                    if (byteStringM62823b == null) {
                        byteStringM62823b = f57669d.m62823b(x509Certificate);
                    }
                    if (Intrinsics.areEqual(c19683c.m62825a(), byteStringM62823b)) {
                        return;
                    }
                } else {
                    if (!strM62826b.equals("sha256")) {
                        throw new AssertionError("unsupported hashAlgorithm: " + c19683c.m62826b());
                    }
                    if (byteStringM62824c == null) {
                        byteStringM62824c = f57669d.m62824c(x509Certificate);
                    }
                    if (Intrinsics.areEqual(c19683c.m62825a(), byteStringM62824c)) {
                        return;
                    }
                }
            }
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Certificate pinning failure!");
        sb2.append("\n  Peer certificate chain:");
        for (X509Certificate x509Certificate2 : list) {
            sb2.append("\n    ");
            sb2.append(f57669d.m62822a(x509Certificate2));
            sb2.append(": ");
            Principal subjectDN = x509Certificate2.getSubjectDN();
            Intrinsics.checkNotNullExpressionValue(subjectDN, "element.subjectDN");
            sb2.append(subjectDN.getName());
        }
        sb2.append("\n  Pinned certificates for ");
        sb2.append(hostname);
        sb2.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
        for (C19683c c19683c2 : listM62817c) {
            sb2.append("\n    ");
            sb2.append(c19683c2);
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        throw new SSLPeerUnverifiedException(string);
    }

    /* renamed from: c */
    public final List m62817c(String hostname) {
        Intrinsics.checkNotNullParameter(hostname, "hostname");
        Set set = this.f57670a;
        List listEmptyList = CollectionsKt.emptyList();
        for (Object obj : set) {
            if (((C19683c) obj).m62827c(hostname)) {
                if (listEmptyList.isEmpty()) {
                    listEmptyList = new ArrayList();
                }
                TypeIntrinsics.asMutableList(listEmptyList).add(obj);
            }
        }
        return listEmptyList;
    }

    /* renamed from: d */
    public final AbstractC20742c m62818d() {
        return this.f57671b;
    }

    /* renamed from: e */
    public final CertificatePinner m62819e(AbstractC20742c certificateChainCleaner) {
        Intrinsics.checkNotNullParameter(certificateChainCleaner, "certificateChainCleaner");
        return Intrinsics.areEqual(this.f57671b, certificateChainCleaner) ? this : new CertificatePinner(this.f57670a, certificateChainCleaner);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof CertificatePinner)) {
            return false;
        }
        CertificatePinner certificatePinner = (CertificatePinner) obj;
        return Intrinsics.areEqual(certificatePinner.f57670a, this.f57670a) && Intrinsics.areEqual(certificatePinner.f57671b, this.f57671b);
    }

    public int hashCode() {
        int iHashCode = (1517 + this.f57670a.hashCode()) * 41;
        AbstractC20742c abstractC20742c = this.f57671b;
        return iHashCode + (abstractC20742c != null ? abstractC20742c.hashCode() : 0);
    }

    public /* synthetic */ CertificatePinner(Set set, AbstractC20742c abstractC20742c, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(set, (i11 & 2) != 0 ? null : abstractC20742c);
    }
}
