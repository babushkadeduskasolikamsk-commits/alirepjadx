package okhttp3;

import hc0.AbstractC15098b;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes3.dex */
public final class Handshake {

    /* renamed from: e */
    public static final Companion f57676e = new Companion(null);

    /* renamed from: a */
    public final Lazy f57677a;

    /* renamed from: b */
    public final TlsVersion f57678b;

    /* renamed from: c */
    public final C19696h f57679c;

    /* renamed from: d */
    public final List f57680d;

    public static final class Companion {
        public Companion() {
        }

        /* renamed from: a */
        public final Handshake m62833a(SSLSession handshake) throws IOException {
            final List listEmptyList;
            Intrinsics.checkNotNullParameter(handshake, "$this$handshake");
            String cipherSuite = handshake.getCipherSuite();
            if (cipherSuite == null) {
                throw new IllegalStateException("cipherSuite == null");
            }
            int iHashCode = cipherSuite.hashCode();
            if (iHashCode == 1019404634 ? cipherSuite.equals("TLS_NULL_WITH_NULL_NULL") : iHashCode == 1208658923 && cipherSuite.equals("SSL_NULL_WITH_NULL_NULL")) {
                throw new IOException("cipherSuite == " + cipherSuite);
            }
            C19696h c19696hM62964b = C19696h.f57899s1.m62964b(cipherSuite);
            String protocol = handshake.getProtocol();
            if (protocol == null) {
                throw new IllegalStateException("tlsVersion == null");
            }
            if (Intrinsics.areEqual("NONE", protocol)) {
                throw new IOException("tlsVersion == NONE");
            }
            TlsVersion tlsVersionM62837a = TlsVersion.INSTANCE.m62837a(protocol);
            try {
                listEmptyList = m62835c(handshake.getPeerCertificates());
            } catch (SSLPeerUnverifiedException unused) {
                listEmptyList = CollectionsKt.emptyList();
            }
            return new Handshake(tlsVersionM62837a, c19696hM62964b, m62835c(handshake.getLocalCertificates()), new Function0<List<? extends Certificate>>() { // from class: okhttp3.Handshake$Companion$handshake$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final List<? extends Certificate> invoke() {
                    return listEmptyList;
                }
            });
        }

        /* renamed from: b */
        public final Handshake m62834b(TlsVersion tlsVersion, C19696h cipherSuite, List peerCertificates, List localCertificates) {
            Intrinsics.checkNotNullParameter(tlsVersion, "tlsVersion");
            Intrinsics.checkNotNullParameter(cipherSuite, "cipherSuite");
            Intrinsics.checkNotNullParameter(peerCertificates, "peerCertificates");
            Intrinsics.checkNotNullParameter(localCertificates, "localCertificates");
            final List listM52745Q = AbstractC15098b.m52745Q(peerCertificates);
            return new Handshake(tlsVersion, cipherSuite, AbstractC15098b.m52745Q(localCertificates), new Function0<List<? extends Certificate>>() { // from class: okhttp3.Handshake$Companion$get$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final List<? extends Certificate> invoke() {
                    return listM52745Q;
                }
            });
        }

        /* renamed from: c */
        public final List m62835c(Certificate[] certificateArr) {
            return certificateArr != null ? AbstractC15098b.m52772t((Certificate[]) Arrays.copyOf(certificateArr, certificateArr.length)) : CollectionsKt.emptyList();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public Handshake(TlsVersion tlsVersion, C19696h cipherSuite, List localCertificates, final Function0 peerCertificatesFn) {
        Intrinsics.checkNotNullParameter(tlsVersion, "tlsVersion");
        Intrinsics.checkNotNullParameter(cipherSuite, "cipherSuite");
        Intrinsics.checkNotNullParameter(localCertificates, "localCertificates");
        Intrinsics.checkNotNullParameter(peerCertificatesFn, "peerCertificatesFn");
        this.f57678b = tlsVersion;
        this.f57679c = cipherSuite;
        this.f57680d = localCertificates;
        this.f57677a = LazyKt.lazy(new Function0<List<? extends Certificate>>() { // from class: okhttp3.Handshake$peerCertificates$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final List<? extends Certificate> invoke() {
                try {
                    return (List) peerCertificatesFn.invoke();
                } catch (SSLPeerUnverifiedException unused) {
                    return CollectionsKt.emptyList();
                }
            }
        });
    }

    /* renamed from: a */
    public final C19696h m62828a() {
        return this.f57679c;
    }

    /* renamed from: b */
    public final String m62829b(Certificate certificate) {
        if (certificate instanceof X509Certificate) {
            return ((X509Certificate) certificate).getSubjectDN().toString();
        }
        String type = certificate.getType();
        Intrinsics.checkNotNullExpressionValue(type, "type");
        return type;
    }

    /* renamed from: c */
    public final List m62830c() {
        return this.f57680d;
    }

    /* renamed from: d */
    public final List m62831d() {
        return (List) this.f57677a.getValue();
    }

    /* renamed from: e */
    public final TlsVersion m62832e() {
        return this.f57678b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Handshake)) {
            return false;
        }
        Handshake handshake = (Handshake) obj;
        return handshake.f57678b == this.f57678b && Intrinsics.areEqual(handshake.f57679c, this.f57679c) && Intrinsics.areEqual(handshake.m62831d(), m62831d()) && Intrinsics.areEqual(handshake.f57680d, this.f57680d);
    }

    public int hashCode() {
        return ((((((527 + this.f57678b.hashCode()) * 31) + this.f57679c.hashCode()) * 31) + m62831d().hashCode()) * 31) + this.f57680d.hashCode();
    }

    public String toString() {
        List listM62831d = m62831d();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listM62831d, 10));
        Iterator it = listM62831d.iterator();
        while (it.hasNext()) {
            arrayList.add(m62829b((Certificate) it.next()));
        }
        String string = arrayList.toString();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Handshake{");
        sb2.append("tlsVersion=");
        sb2.append(this.f57678b);
        sb2.append(' ');
        sb2.append("cipherSuite=");
        sb2.append(this.f57679c);
        sb2.append(' ');
        sb2.append("peerCertificates=");
        sb2.append(string);
        sb2.append(' ');
        sb2.append("localCertificates=");
        List list = this.f57680d;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList2.add(m62829b((Certificate) it2.next()));
        }
        sb2.append(arrayList2);
        sb2.append('}');
        return sb2.toString();
    }
}
