package okhttp3.tls.internal.der;

import java.math.BigInteger;
import java.net.ProtocolException;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import okhttp3.tls.internal.der.InterfaceC19757g;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes6.dex */
public final class CertificateAdapters {

    /* renamed from: a */
    public static final InterfaceC19757g f58220a;

    /* renamed from: b */
    public static final BasicDerAdapter f58221b;

    /* renamed from: c */
    public static final InterfaceC19757g f58222c;

    /* renamed from: d */
    public static final BasicDerAdapter f58223d;

    /* renamed from: e */
    public static final BasicDerAdapter f58224e;

    /* renamed from: f */
    public static final BasicDerAdapter f58225f;

    /* renamed from: g */
    public static final BasicDerAdapter f58226g;

    /* renamed from: h */
    public static final InterfaceC19757g f58227h;

    /* renamed from: i */
    public static final BasicDerAdapter f58228i;

    /* renamed from: j */
    public static final BasicDerAdapter f58229j;

    /* renamed from: k */
    public static final BasicDerAdapter f58230k;

    /* renamed from: l */
    public static final BasicDerAdapter f58231l;

    /* renamed from: m */
    public static final BasicDerAdapter f58232m;

    /* renamed from: n */
    public static final InterfaceC19757g f58233n;

    /* renamed from: o */
    public static final BasicDerAdapter f58234o;

    /* renamed from: p */
    public static final BasicDerAdapter f58235p;

    /* renamed from: q */
    public static final BasicDerAdapter f58236q;

    /* renamed from: r */
    public static final BasicDerAdapter f58237r;

    /* renamed from: s */
    public static final CertificateAdapters f58238s = new CertificateAdapters();

    /* renamed from: okhttp3.tls.internal.der.CertificateAdapters$a */
    public static final class C19750a implements InterfaceC19757g {
        @Override // okhttp3.tls.internal.der.InterfaceC19757g
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo63395a(C19760j c19760j, Object obj) {
            m63452g(c19760j, ((Number) obj).longValue());
        }

        @Override // okhttp3.tls.internal.der.InterfaceC19757g
        /* renamed from: b */
        public boolean mo63396b(C19758h header) {
            Intrinsics.checkNotNullParameter(header, "header");
            Adapters adapters = Adapters.f58204o;
            return adapters.m63389q().mo63396b(header) || adapters.m63381i().mo63396b(header);
        }

        @Override // okhttp3.tls.internal.der.InterfaceC19757g
        /* renamed from: d */
        public BasicDerAdapter mo63398d(int i11, long j11, Boolean bool) {
            return InterfaceC19757g.a.m63474f(this, i11, j11, bool);
        }

        @Override // okhttp3.tls.internal.der.InterfaceC19757g
        /* renamed from: e */
        public BasicDerAdapter mo63399e(String name, int i11, long j11) {
            Intrinsics.checkNotNullParameter(name, "name");
            return InterfaceC19757g.a.m63469a(this, name, i11, j11);
        }

        @Override // okhttp3.tls.internal.der.InterfaceC19757g
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public Long mo63397c(C19759i reader) throws ProtocolException {
            long jLongValue;
            Intrinsics.checkNotNullParameter(reader, "reader");
            C19758h c19758hM63495m = reader.m63495m();
            if (c19758hM63495m == null) {
                throw new ProtocolException("expected time but was exhausted at " + reader);
            }
            int iM63481d = c19758hM63495m.m63481d();
            Adapters adapters = Adapters.f58204o;
            if (iM63481d == adapters.m63389q().m63439m() && c19758hM63495m.m63480c() == adapters.m63389q().m63438l()) {
                jLongValue = ((Number) adapters.m63389q().mo63397c(reader)).longValue();
            } else {
                if (c19758hM63495m.m63481d() != adapters.m63381i().m63439m() || c19758hM63495m.m63480c() != adapters.m63381i().m63438l()) {
                    throw new ProtocolException("expected time but was " + c19758hM63495m + " at " + reader);
                }
                jLongValue = ((Number) adapters.m63381i().mo63397c(reader)).longValue();
            }
            return Long.valueOf(jLongValue);
        }

        /* renamed from: g */
        public void m63452g(C19760j writer, long j11) {
            Intrinsics.checkNotNullParameter(writer, "writer");
            if (-631152000000L <= j11 && 2524608000000L > j11) {
                Adapters.f58204o.m63389q().mo63395a(writer, Long.valueOf(j11));
            } else {
                Adapters.f58204o.m63381i().mo63395a(writer, Long.valueOf(j11));
            }
        }
    }

    static {
        C19750a c19750a = new C19750a();
        f58220a = c19750a;
        Adapters adapters = Adapters.f58204o;
        BasicDerAdapter basicDerAdapterM63393u = adapters.m63393u("Validity", new InterfaceC19757g[]{c19750a, c19750a}, new Function1<C19765o, List<?>>() { // from class: okhttp3.tls.internal.der.CertificateAdapters$validity$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final List<?> invoke(@NotNull C19765o it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return CollectionsKt.listOf((Object[]) new Long[]{Long.valueOf(it.m63543b()), Long.valueOf(it.m63542a())});
            }
        }, new Function1<List<?>, C19765o>() { // from class: okhttp3.tls.internal.der.CertificateAdapters$validity$2
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final C19765o invoke(@NotNull List<?> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = it.get(0);
                if (obj == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                }
                long jLongValue = ((Long) obj).longValue();
                Object obj2 = it.get(1);
                if (obj2 != null) {
                    return new C19765o(jLongValue, ((Long) obj2).longValue());
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
            }
        });
        f58221b = basicDerAdapterM63393u;
        InterfaceC19757g interfaceC19757gM63394v = adapters.m63394v(new Function1<Object, InterfaceC19757g>() { // from class: okhttp3.tls.internal.der.CertificateAdapters$algorithmParameters$1
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final InterfaceC19757g invoke(@Nullable Object obj) {
                if (!Intrinsics.areEqual(obj, "1.2.840.113549.1.1.11") && !Intrinsics.areEqual(obj, "1.2.840.113549.1.1.1")) {
                    if (Intrinsics.areEqual(obj, "1.2.840.10045.2.1")) {
                        return Adapters.f58204o.m63386n();
                    }
                    return null;
                }
                return Adapters.f58204o.m63385m();
            }
        });
        f58222c = interfaceC19757gM63394v;
        BasicDerAdapter basicDerAdapterM63393u2 = adapters.m63393u("AlgorithmIdentifier", new InterfaceC19757g[]{adapters.m63386n().m63435h(), interfaceC19757gM63394v}, new Function1<C19751a, List<?>>() { // from class: okhttp3.tls.internal.der.CertificateAdapters$algorithmIdentifier$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final List<?> invoke(@NotNull C19751a it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return CollectionsKt.listOf(it.m63453a(), it.m63454b());
            }
        }, new Function1<List<?>, C19751a>() { // from class: okhttp3.tls.internal.der.CertificateAdapters$algorithmIdentifier$2
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final C19751a invoke(@NotNull List<?> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = it.get(0);
                if (obj != null) {
                    return new C19751a((String) obj, it.get(1));
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
        });
        f58223d = basicDerAdapterM63393u2;
        BasicDerAdapter basicDerAdapterM63380h = adapters.m63380h();
        Boolean bool = Boolean.FALSE;
        f58224e = adapters.m63393u("BasicConstraints", new InterfaceC19757g[]{basicDerAdapterM63380h.m63440n(bool), BasicDerAdapter.m63432o(adapters.m63384l(), null, 1, null)}, new Function1<C19754d, List<?>>() { // from class: okhttp3.tls.internal.der.CertificateAdapters$basicConstraints$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final List<?> invoke(@NotNull C19754d it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return CollectionsKt.listOf(Boolean.valueOf(it.m63461a()), it.m63462b());
            }
        }, new Function1<List<?>, C19754d>() { // from class: okhttp3.tls.internal.der.CertificateAdapters$basicConstraints$2
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final C19754d invoke(@NotNull List<?> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = it.get(0);
                if (obj != null) {
                    return new C19754d(((Boolean) obj).booleanValue(), (Long) it.get(1));
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
        BasicDerAdapter basicDerAdapterM63433r = BasicDerAdapter.m63433r(adapters.m63382j(), 0, 2L, 1, null);
        f58225f = basicDerAdapterM63433r;
        BasicDerAdapter basicDerAdapterM63433r2 = BasicDerAdapter.m63433r(adapters.m63387o(), 0, 7L, 1, null);
        f58226g = basicDerAdapterM63433r2;
        InterfaceC19757g interfaceC19757gM63375c = adapters.m63375c(basicDerAdapterM63433r, basicDerAdapterM63433r2, adapters.m63378f());
        f58227h = interfaceC19757gM63375c;
        f58228i = InterfaceC19757g.a.m63470b(interfaceC19757gM63375c, null, 0, 0L, 7, null);
        BasicDerAdapter basicDerAdapterMo63398d = adapters.m63394v(new Function1<Object, InterfaceC19757g>() { // from class: okhttp3.tls.internal.der.CertificateAdapters$extensionValue$1
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final InterfaceC19757g invoke(@Nullable Object obj) {
                if (Intrinsics.areEqual(obj, "2.5.29.17")) {
                    CertificateAdapters certificateAdapters = CertificateAdapters.f58238s;
                    return CertificateAdapters.f58228i;
                }
                if (!Intrinsics.areEqual(obj, "2.5.29.19")) {
                    return null;
                }
                CertificateAdapters certificateAdapters2 = CertificateAdapters.f58238s;
                return CertificateAdapters.f58224e;
            }
        }).mo63398d(adapters.m63387o().m63439m(), adapters.m63387o().m63438l(), bool);
        f58229j = basicDerAdapterMo63398d;
        BasicDerAdapter basicDerAdapterM63393u3 = adapters.m63393u("Extension", new InterfaceC19757g[]{adapters.m63386n().m63435h(), adapters.m63380h().m63440n(bool), basicDerAdapterMo63398d}, new Function1<C19761k, List<?>>() { // from class: okhttp3.tls.internal.der.CertificateAdapters$extension$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final List<?> invoke(@NotNull C19761k it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return CollectionsKt.listOf(it.m63524b(), Boolean.valueOf(it.m63523a()), it.m63525c());
            }
        }, new Function1<List<?>, C19761k>() { // from class: okhttp3.tls.internal.der.CertificateAdapters$extension$2
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final C19761k invoke(@NotNull List<?> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = it.get(0);
                if (obj == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
                String str = (String) obj;
                Object obj2 = it.get(1);
                if (obj2 != null) {
                    return new C19761k(str, ((Boolean) obj2).booleanValue(), it.get(2));
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
        f58230k = basicDerAdapterM63393u3;
        BasicDerAdapter basicDerAdapterM63393u4 = adapters.m63393u("AttributeTypeAndValue", new InterfaceC19757g[]{adapters.m63386n(), Adapters.m63373b(adapters, new Pair[]{TuplesKt.m57998to(Reflection.getOrCreateKotlinClass(String.class), adapters.m63390r()), TuplesKt.m57998to(Reflection.getOrCreateKotlinClass(Void.class), adapters.m63388p()), TuplesKt.m57998to(Reflection.getOrCreateKotlinClass(C19752b.class), adapters.m63378f())}, false, null, 6, null)}, new Function1<C19753c, List<?>>() { // from class: okhttp3.tls.internal.der.CertificateAdapters$attributeTypeAndValue$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final List<?> invoke(@NotNull C19753c it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return CollectionsKt.listOf(it.m63459a(), it.m63460b());
            }
        }, new Function1<List<?>, C19753c>() { // from class: okhttp3.tls.internal.der.CertificateAdapters$attributeTypeAndValue$2
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final C19753c invoke(@NotNull List<?> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = it.get(0);
                if (obj != null) {
                    return new C19753c((String) obj, it.get(1));
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
        });
        f58231l = basicDerAdapterM63393u4;
        BasicDerAdapter basicDerAdapterM63470b = InterfaceC19757g.a.m63470b(basicDerAdapterM63393u4.m63434g(), null, 0, 0L, 7, null);
        f58232m = basicDerAdapterM63470b;
        InterfaceC19757g interfaceC19757gM63375c2 = adapters.m63375c(basicDerAdapterM63470b);
        f58233n = interfaceC19757gM63375c2;
        BasicDerAdapter basicDerAdapterM63393u5 = adapters.m63393u("SubjectPublicKeyInfo", new InterfaceC19757g[]{basicDerAdapterM63393u2, adapters.m63379g()}, new Function1<C19763m, List<?>>() { // from class: okhttp3.tls.internal.der.CertificateAdapters$subjectPublicKeyInfo$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final List<?> invoke(@NotNull C19763m it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return CollectionsKt.listOf(it.m63529a(), it.m63530b());
            }
        }, new Function1<List<?>, C19763m>() { // from class: okhttp3.tls.internal.der.CertificateAdapters$subjectPublicKeyInfo$2
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final C19763m invoke(@NotNull List<?> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = it.get(0);
                if (obj == null) {
                    throw new NullPointerException("null cannot be cast to non-null type okhttp3.tls.internal.der.AlgorithmIdentifier");
                }
                C19751a c19751a = (C19751a) obj;
                Object obj2 = it.get(1);
                if (obj2 != null) {
                    return new C19763m(c19751a, (C19755e) obj2);
                }
                throw new NullPointerException("null cannot be cast to non-null type okhttp3.tls.internal.der.BitString");
            }
        });
        f58234o = basicDerAdapterM63393u5;
        BasicDerAdapter basicDerAdapterM63393u6 = adapters.m63393u("TBSCertificate", new InterfaceC19757g[]{InterfaceC19757g.a.m63475g(adapters.m63384l(), 0, 0L, null, 5, null).m63440n(0L), adapters.m63383k(), basicDerAdapterM63393u2, interfaceC19757gM63375c2, basicDerAdapterM63393u, interfaceC19757gM63375c2, basicDerAdapterM63393u5, BasicDerAdapter.m63432o(BasicDerAdapter.m63433r(adapters.m63379g(), 0, 1L, 1, null), null, 1, null), BasicDerAdapter.m63432o(BasicDerAdapter.m63433r(adapters.m63379g(), 0, 2L, 1, null), null, 1, null), InterfaceC19757g.a.m63475g(InterfaceC19757g.a.m63470b(basicDerAdapterM63393u3, null, 0, 0L, 7, null), 0, 3L, null, 5, null).m63440n(CollectionsKt.emptyList())}, new Function1<C19764n, List<?>>() { // from class: okhttp3.tls.internal.der.CertificateAdapters$tbsCertificate$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final List<?> invoke(@NotNull C19764n it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Long lValueOf = Long.valueOf(it.m63541k());
                BigInteger bigIntegerM63534d = it.m63534d();
                C19751a c19751aM63535e = it.m63535e();
                CertificateAdapters certificateAdapters = CertificateAdapters.f58238s;
                return CollectionsKt.listOf(lValueOf, bigIntegerM63534d, c19751aM63535e, TuplesKt.m57998to(certificateAdapters.m63448f(), it.m63532b()), it.m63540j(), TuplesKt.m57998to(certificateAdapters.m63448f(), it.m63537g()), it.m63538h(), it.m63533c(), it.m63539i(), it.m63531a());
            }
        }, new Function1<List<?>, C19764n>() { // from class: okhttp3.tls.internal.der.CertificateAdapters$tbsCertificate$2
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final C19764n invoke(@NotNull List<?> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = it.get(0);
                if (obj == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                }
                long jLongValue = ((Long) obj).longValue();
                Object obj2 = it.get(1);
                if (obj2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.math.BigInteger");
                }
                BigInteger bigInteger = (BigInteger) obj2;
                Object obj3 = it.get(2);
                if (obj3 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type okhttp3.tls.internal.der.AlgorithmIdentifier");
                }
                C19751a c19751a = (C19751a) obj3;
                Object obj4 = it.get(3);
                if (obj4 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Pair<*, *>");
                }
                Object second = ((Pair) obj4).getSecond();
                if (second == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<kotlin.collections.List<okhttp3.tls.internal.der.AttributeTypeAndValue>>");
                }
                List list = (List) second;
                Object obj5 = it.get(4);
                if (obj5 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type okhttp3.tls.internal.der.Validity");
                }
                C19765o c19765o = (C19765o) obj5;
                Object obj6 = it.get(5);
                if (obj6 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Pair<*, *>");
                }
                Object second2 = ((Pair) obj6).getSecond();
                if (second2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<kotlin.collections.List<okhttp3.tls.internal.der.AttributeTypeAndValue>>");
                }
                List list2 = (List) second2;
                Object obj7 = it.get(6);
                if (obj7 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type okhttp3.tls.internal.der.SubjectPublicKeyInfo");
                }
                C19763m c19763m = (C19763m) obj7;
                C19755e c19755e = (C19755e) it.get(7);
                C19755e c19755e2 = (C19755e) it.get(8);
                Object obj8 = it.get(9);
                if (obj8 != null) {
                    return new C19764n(jLongValue, bigInteger, c19751a, list, c19765o, list2, c19763m, c19755e, c19755e2, (List) obj8);
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<okhttp3.tls.internal.der.Extension>");
            }
        });
        f58235p = basicDerAdapterM63393u6;
        f58236q = adapters.m63393u("Certificate", new InterfaceC19757g[]{basicDerAdapterM63393u6, basicDerAdapterM63393u2, adapters.m63379g()}, new Function1<C19756f, List<?>>() { // from class: okhttp3.tls.internal.der.CertificateAdapters$certificate$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final List<?> invoke(@NotNull C19756f it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return CollectionsKt.listOf(it.m63467c(), it.m63465a(), it.m63466b());
            }
        }, new Function1<List<?>, C19756f>() { // from class: okhttp3.tls.internal.der.CertificateAdapters$certificate$2
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final C19756f invoke(@NotNull List<?> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = it.get(0);
                if (obj == null) {
                    throw new NullPointerException("null cannot be cast to non-null type okhttp3.tls.internal.der.TbsCertificate");
                }
                C19764n c19764n = (C19764n) obj;
                Object obj2 = it.get(1);
                if (obj2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type okhttp3.tls.internal.der.AlgorithmIdentifier");
                }
                C19751a c19751a = (C19751a) obj2;
                Object obj3 = it.get(2);
                if (obj3 != null) {
                    return new C19756f(c19764n, c19751a, (C19755e) obj3);
                }
                throw new NullPointerException("null cannot be cast to non-null type okhttp3.tls.internal.der.BitString");
            }
        });
        f58237r = adapters.m63393u("PrivateKeyInfo", new InterfaceC19757g[]{adapters.m63384l(), basicDerAdapterM63393u2, adapters.m63387o()}, new Function1<C19762l, List<?>>() { // from class: okhttp3.tls.internal.der.CertificateAdapters$privateKeyInfo$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final List<?> invoke(@NotNull C19762l it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return CollectionsKt.listOf(Long.valueOf(it.m63528c()), it.m63526a(), it.m63527b());
            }
        }, new Function1<List<?>, C19762l>() { // from class: okhttp3.tls.internal.der.CertificateAdapters$privateKeyInfo$2
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final C19762l invoke(@NotNull List<?> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Object obj = it.get(0);
                if (obj == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                }
                long jLongValue = ((Long) obj).longValue();
                Object obj2 = it.get(1);
                if (obj2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type okhttp3.tls.internal.der.AlgorithmIdentifier");
                }
                C19751a c19751a = (C19751a) obj2;
                Object obj3 = it.get(2);
                if (obj3 != null) {
                    return new C19762l(jLongValue, c19751a, (ByteString) obj3);
                }
                throw new NullPointerException("null cannot be cast to non-null type okio.ByteString");
            }
        });
    }

    /* renamed from: c */
    public final BasicDerAdapter m63445c() {
        return f58236q;
    }

    /* renamed from: d */
    public final BasicDerAdapter m63446d() {
        return f58225f;
    }

    /* renamed from: e */
    public final BasicDerAdapter m63447e() {
        return f58226g;
    }

    /* renamed from: f */
    public final BasicDerAdapter m63448f() {
        return f58232m;
    }

    /* renamed from: g */
    public final BasicDerAdapter m63449g() {
        return f58234o;
    }

    /* renamed from: h */
    public final BasicDerAdapter m63450h() {
        return f58235p;
    }
}
