package tc0;

import hc0.AbstractC15098b;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.security.InvalidKeyException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.X509Certificate;
import java.security.interfaces.RSAPrivateKey;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import javax.security.auth.x500.X500Principal;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import okhttp3.tls.internal.der.BasicDerAdapter;
import okhttp3.tls.internal.der.C19751a;
import okhttp3.tls.internal.der.C19753c;
import okhttp3.tls.internal.der.C19754d;
import okhttp3.tls.internal.der.C19755e;
import okhttp3.tls.internal.der.C19756f;
import okhttp3.tls.internal.der.C19761k;
import okhttp3.tls.internal.der.C19763m;
import okhttp3.tls.internal.der.C19764n;
import okhttp3.tls.internal.der.C19765o;
import okhttp3.tls.internal.der.CertificateAdapters;
import okio.ByteString;

/* renamed from: tc0.c */
/* loaded from: classes6.dex */
public final class C21842c {

    /* renamed from: a */
    public final KeyPair f64883a;

    /* renamed from: b */
    public final X509Certificate f64884b;

    /* renamed from: d */
    public static final b f64882d = new b(null);

    /* renamed from: c */
    public static final Regex f64881c = new Regex("-----BEGIN ([!-,.-~ ]*)-----([^-]*)-----END \\1-----");

    /* renamed from: tc0.c$a */
    public static final class a {

        /* renamed from: l */
        public static final C23830a f64885l = new C23830a(null);

        /* renamed from: c */
        public String f64888c;

        /* renamed from: d */
        public String f64889d;

        /* renamed from: f */
        public BigInteger f64891f;

        /* renamed from: g */
        public KeyPair f64892g;

        /* renamed from: h */
        public C21842c f64893h;

        /* renamed from: j */
        public String f64895j;

        /* renamed from: k */
        public int f64896k;

        /* renamed from: a */
        public long f64886a = -1;

        /* renamed from: b */
        public long f64887b = -1;

        /* renamed from: e */
        public final List f64890e = new ArrayList();

        /* renamed from: i */
        public int f64894i = -1;

        /* renamed from: tc0.c$a$a, reason: collision with other inner class name */
        public static final class C23830a {
            public C23830a() {
            }

            public /* synthetic */ C23830a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public a() {
            m69810d();
        }

        /* renamed from: a */
        public final a m69807a(String altName) {
            Intrinsics.checkNotNullParameter(altName, "altName");
            this.f64890e.add(altName);
            return this;
        }

        /* renamed from: b */
        public final C21842c m69808b() throws NoSuchAlgorithmException, SignatureException, InvalidKeyException {
            KeyPair keyPairM69806b;
            List list;
            KeyPair keyPairM69812f = this.f64892g;
            if (keyPairM69812f == null) {
                keyPairM69812f = m69812f();
            }
            CertificateAdapters certificateAdapters = CertificateAdapters.f58238s;
            BasicDerAdapter basicDerAdapterM63449g = certificateAdapters.m63449g();
            ByteString.Companion companion = ByteString.INSTANCE;
            PublicKey publicKey = keyPairM69812f.getPublic();
            Intrinsics.checkNotNullExpressionValue(publicKey, "subjectKeyPair.public");
            byte[] encoded = publicKey.getEncoded();
            Intrinsics.checkNotNullExpressionValue(encoded, "subjectKeyPair.public.encoded");
            C19763m c19763m = (C19763m) basicDerAdapterM63449g.m63437k(ByteString.Companion.m63694h(companion, encoded, 0, 0, 3, null));
            List listM69814h = m69814h();
            C21842c c21842c = this.f64893h;
            if (c21842c != null) {
                Intrinsics.checkNotNull(c21842c);
                keyPairM69806b = c21842c.m69806b();
                BasicDerAdapter basicDerAdapterM63448f = certificateAdapters.m63448f();
                C21842c c21842c2 = this.f64893h;
                Intrinsics.checkNotNull(c21842c2);
                X500Principal subjectX500Principal = c21842c2.m69805a().getSubjectX500Principal();
                Intrinsics.checkNotNullExpressionValue(subjectX500Principal, "signedBy!!.certificate.subjectX500Principal");
                byte[] encoded2 = subjectX500Principal.getEncoded();
                Intrinsics.checkNotNullExpressionValue(encoded2, "signedBy!!.certificate.s…jectX500Principal.encoded");
                list = (List) basicDerAdapterM63448f.m63437k(ByteString.Companion.m63694h(companion, encoded2, 0, 0, 3, null));
            } else {
                keyPairM69806b = keyPairM69812f;
                list = listM69814h;
            }
            C19751a c19751aM69813g = m69813g(keyPairM69806b);
            BigInteger bigInteger = this.f64891f;
            if (bigInteger == null) {
                bigInteger = BigInteger.ONE;
            }
            BigInteger bigInteger2 = bigInteger;
            Intrinsics.checkNotNullExpressionValue(bigInteger2, "serialNumber ?: BigInteger.ONE");
            C19764n c19764n = new C19764n(2L, bigInteger2, c19751aM69813g, list, m69815i(), listM69814h, c19763m, null, null, m69811e());
            Signature signature = Signature.getInstance(c19764n.m63536f());
            signature.initSign(keyPairM69806b.getPrivate());
            signature.update(certificateAdapters.m63450h().m63441p(c19764n).toByteArray());
            byte[] bArrSign = signature.sign();
            Intrinsics.checkNotNullExpressionValue(bArrSign, "sign()");
            return new C21842c(keyPairM69812f, new C19756f(c19764n, c19751aM69813g, new C19755e(ByteString.Companion.m63694h(companion, bArrSign, 0, 0, 3, null), 0)).m63468d());
        }

        /* renamed from: c */
        public final a m69809c(String cn2) {
            Intrinsics.checkNotNullParameter(cn2, "cn");
            this.f64888c = cn2;
            return this;
        }

        /* renamed from: d */
        public final a m69810d() {
            this.f64895j = "EC";
            this.f64896k = 256;
            return this;
        }

        /* renamed from: e */
        public final List m69811e() throws UnknownHostException {
            Pair pairM57998to;
            ArrayList arrayList = new ArrayList();
            int i11 = this.f64894i;
            if (i11 != -1) {
                arrayList.add(new C19761k("2.5.29.19", true, new C19754d(true, Long.valueOf(i11))));
            }
            if (!this.f64890e.isEmpty()) {
                List<String> list = this.f64890e;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                for (String str : list) {
                    if (AbstractC15098b.m52758f(str)) {
                        BasicDerAdapter basicDerAdapterM63447e = CertificateAdapters.f58238s.m63447e();
                        ByteString.Companion companion = ByteString.INSTANCE;
                        InetAddress byName = InetAddress.getByName(str);
                        Intrinsics.checkNotNullExpressionValue(byName, "InetAddress.getByName(it)");
                        byte[] address = byName.getAddress();
                        Intrinsics.checkNotNullExpressionValue(address, "InetAddress.getByName(it).address");
                        pairM57998to = TuplesKt.m57998to(basicDerAdapterM63447e, ByteString.Companion.m63694h(companion, address, 0, 0, 3, null));
                    } else {
                        pairM57998to = TuplesKt.m57998to(CertificateAdapters.f58238s.m63446d(), str);
                    }
                    arrayList2.add(pairM57998to);
                }
                arrayList.add(new C19761k("2.5.29.17", true, arrayList2));
            }
            return arrayList;
        }

        /* renamed from: f */
        public final KeyPair m69812f() throws NoSuchAlgorithmException {
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(this.f64895j);
            keyPairGenerator.initialize(this.f64896k, new SecureRandom());
            KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
            Intrinsics.checkNotNullExpressionValue(keyPairGenerateKeyPair, "KeyPairGenerator.getInst…generateKeyPair()\n      }");
            return keyPairGenerateKeyPair;
        }

        /* renamed from: g */
        public final C19751a m69813g(KeyPair keyPair) {
            return keyPair.getPrivate() instanceof RSAPrivateKey ? new C19751a("1.2.840.113549.1.1.11", null) : new C19751a("1.2.840.10045.4.3.2", ByteString.EMPTY);
        }

        /* renamed from: h */
        public final List m69814h() {
            ArrayList arrayList = new ArrayList();
            String str = this.f64889d;
            if (str != null) {
                arrayList.add(CollectionsKt.listOf(new C19753c("2.5.4.11", str)));
            }
            String string = this.f64888c;
            if (string == null) {
                string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "UUID.randomUUID().toString()");
            }
            arrayList.add(CollectionsKt.listOf(new C19753c("2.5.4.3", string)));
            return arrayList;
        }

        /* renamed from: i */
        public final C19765o m69815i() {
            long jCurrentTimeMillis = this.f64886a;
            if (jCurrentTimeMillis == -1) {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            long j11 = this.f64887b;
            if (j11 == -1) {
                j11 = jCurrentTimeMillis + 86400000;
            }
            return new C19765o(jCurrentTimeMillis, j11);
        }
    }

    /* renamed from: tc0.c$b */
    public static final class b {
        public b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public C21842c(KeyPair keyPair, X509Certificate certificate) {
        Intrinsics.checkNotNullParameter(keyPair, "keyPair");
        Intrinsics.checkNotNullParameter(certificate, "certificate");
        this.f64883a = keyPair;
        this.f64884b = certificate;
    }

    /* renamed from: a */
    public final X509Certificate m69805a() {
        return this.f64884b;
    }

    /* renamed from: b */
    public final KeyPair m69806b() {
        return this.f64883a;
    }
}
