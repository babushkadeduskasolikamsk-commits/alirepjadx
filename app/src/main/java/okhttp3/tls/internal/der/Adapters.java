package okhttp3.tls.internal.der;

import com.alibaba.wireless.security.SecExceptionCode;
import java.math.BigInteger;
import java.net.ProtocolException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.TimeZone;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import okhttp3.tls.internal.der.BasicDerAdapter;
import okhttp3.tls.internal.der.InterfaceC19757g;
import okio.ByteString;
import okio.InterfaceC19783f;
import org.jetbrains.annotations.NotNull;
import p315j$.util.DesugarTimeZone;

/* loaded from: classes6.dex */
public final class Adapters {

    /* renamed from: a */
    public static final BasicDerAdapter f58190a;

    /* renamed from: b */
    public static final BasicDerAdapter f58191b;

    /* renamed from: c */
    public static final BasicDerAdapter f58192c;

    /* renamed from: d */
    public static final BasicDerAdapter f58193d;

    /* renamed from: e */
    public static final BasicDerAdapter f58194e;

    /* renamed from: f */
    public static final BasicDerAdapter f58195f;

    /* renamed from: g */
    public static final BasicDerAdapter f58196g;

    /* renamed from: h */
    public static final BasicDerAdapter f58197h;

    /* renamed from: i */
    public static final BasicDerAdapter f58198i;

    /* renamed from: j */
    public static final BasicDerAdapter f58199j;

    /* renamed from: k */
    public static final BasicDerAdapter f58200k;

    /* renamed from: l */
    public static final BasicDerAdapter f58201l;

    /* renamed from: m */
    public static final InterfaceC19757g f58202m;

    /* renamed from: n */
    public static final List f58203n;

    /* renamed from: o */
    public static final Adapters f58204o = new Adapters();

    /* renamed from: okhttp3.tls.internal.der.Adapters$a */
    public static final class C19734a implements BasicDerAdapter.InterfaceC19749a {
        @Override // okhttp3.tls.internal.der.BasicDerAdapter.InterfaceC19749a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public C19755e mo63402a(C19759i reader) {
            Intrinsics.checkNotNullParameter(reader, "reader");
            return reader.m63497o();
        }

        @Override // okhttp3.tls.internal.der.BasicDerAdapter.InterfaceC19749a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo63403b(C19760j writer, C19755e value) {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.m63516h(value);
        }
    }

    /* renamed from: okhttp3.tls.internal.der.Adapters$b */
    public static final class C19735b implements BasicDerAdapter.InterfaceC19749a {
        @Override // okhttp3.tls.internal.der.BasicDerAdapter.InterfaceC19749a
        /* renamed from: b */
        public /* bridge */ /* synthetic */ void mo63403b(C19760j c19760j, Object obj) {
            m63407d(c19760j, ((Boolean) obj).booleanValue());
        }

        @Override // okhttp3.tls.internal.der.BasicDerAdapter.InterfaceC19749a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Boolean mo63402a(C19759i reader) {
            Intrinsics.checkNotNullParameter(reader, "reader");
            return Boolean.valueOf(reader.m63498p());
        }

        /* renamed from: d */
        public void m63407d(C19760j writer, boolean z11) {
            Intrinsics.checkNotNullParameter(writer, "writer");
            writer.m63517i(z11);
        }
    }

    /* renamed from: okhttp3.tls.internal.der.Adapters$c */
    public static final class C19736c implements BasicDerAdapter.InterfaceC19749a {
        @Override // okhttp3.tls.internal.der.BasicDerAdapter.InterfaceC19749a
        /* renamed from: b */
        public /* bridge */ /* synthetic */ void mo63403b(C19760j c19760j, Object obj) {
            m63409d(c19760j, ((Number) obj).longValue());
        }

        @Override // okhttp3.tls.internal.der.BasicDerAdapter.InterfaceC19749a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Long mo63402a(C19759i reader) throws ProtocolException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            return Long.valueOf(Adapters.f58204o.m63391s(reader.m63504v()));
        }

        /* renamed from: d */
        public void m63409d(C19760j writer, long j11) {
            Intrinsics.checkNotNullParameter(writer, "writer");
            writer.m63521m(Adapters.f58204o.m63376d(j11));
        }
    }

    /* renamed from: okhttp3.tls.internal.der.Adapters$d */
    public static final class C19737d implements BasicDerAdapter.InterfaceC19749a {
        @Override // okhttp3.tls.internal.der.BasicDerAdapter.InterfaceC19749a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public String mo63402a(C19759i reader) {
            Intrinsics.checkNotNullParameter(reader, "reader");
            return reader.m63504v();
        }

        @Override // okhttp3.tls.internal.der.BasicDerAdapter.InterfaceC19749a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo63403b(C19760j writer, String value) {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.m63521m(value);
        }
    }

    /* renamed from: okhttp3.tls.internal.der.Adapters$e */
    public static final class C19738e implements BasicDerAdapter.InterfaceC19749a {
        @Override // okhttp3.tls.internal.der.BasicDerAdapter.InterfaceC19749a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public BigInteger mo63402a(C19759i reader) {
            Intrinsics.checkNotNullParameter(reader, "reader");
            return reader.m63496n();
        }

        @Override // okhttp3.tls.internal.der.BasicDerAdapter.InterfaceC19749a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo63403b(C19760j writer, BigInteger value) {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.m63515g(value);
        }
    }

    /* renamed from: okhttp3.tls.internal.der.Adapters$f */
    public static final class C19739f implements BasicDerAdapter.InterfaceC19749a {
        @Override // okhttp3.tls.internal.der.BasicDerAdapter.InterfaceC19749a
        /* renamed from: b */
        public /* bridge */ /* synthetic */ void mo63403b(C19760j c19760j, Object obj) {
            m63415d(c19760j, ((Number) obj).longValue());
        }

        @Override // okhttp3.tls.internal.der.BasicDerAdapter.InterfaceC19749a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Long mo63402a(C19759i reader) {
            Intrinsics.checkNotNullParameter(reader, "reader");
            return Long.valueOf(reader.m63500r());
        }

        /* renamed from: d */
        public void m63415d(C19760j writer, long j11) {
            Intrinsics.checkNotNullParameter(writer, "writer");
            writer.m63518j(j11);
        }
    }

    /* renamed from: okhttp3.tls.internal.der.Adapters$g */
    public static final class C19740g implements BasicDerAdapter.InterfaceC19749a {
        @Override // okhttp3.tls.internal.der.BasicDerAdapter.InterfaceC19749a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Void mo63402a(C19759i reader) {
            Intrinsics.checkNotNullParameter(reader, "reader");
            return null;
        }

        @Override // okhttp3.tls.internal.der.BasicDerAdapter.InterfaceC19749a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo63403b(C19760j writer, Unit unit) {
            Intrinsics.checkNotNullParameter(writer, "writer");
        }
    }

    /* renamed from: okhttp3.tls.internal.der.Adapters$h */
    public static final class C19741h implements BasicDerAdapter.InterfaceC19749a {
        @Override // okhttp3.tls.internal.der.BasicDerAdapter.InterfaceC19749a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public String mo63402a(C19759i reader) {
            Intrinsics.checkNotNullParameter(reader, "reader");
            return reader.m63501s();
        }

        @Override // okhttp3.tls.internal.der.BasicDerAdapter.InterfaceC19749a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo63403b(C19760j writer, String value) {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.m63519k(value);
        }
    }

    /* renamed from: okhttp3.tls.internal.der.Adapters$i */
    public static final class C19742i implements BasicDerAdapter.InterfaceC19749a {
        @Override // okhttp3.tls.internal.der.BasicDerAdapter.InterfaceC19749a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public ByteString mo63402a(C19759i reader) {
            Intrinsics.checkNotNullParameter(reader, "reader");
            return reader.m63502t();
        }

        @Override // okhttp3.tls.internal.der.BasicDerAdapter.InterfaceC19749a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo63403b(C19760j writer, ByteString value) {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.m63520l(value);
        }
    }

    /* renamed from: okhttp3.tls.internal.der.Adapters$j */
    public static final class C19743j implements BasicDerAdapter.InterfaceC19749a {
        @Override // okhttp3.tls.internal.der.BasicDerAdapter.InterfaceC19749a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public String mo63402a(C19759i reader) {
            Intrinsics.checkNotNullParameter(reader, "reader");
            return reader.m63504v();
        }

        @Override // okhttp3.tls.internal.der.BasicDerAdapter.InterfaceC19749a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo63403b(C19760j writer, String value) {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.m63521m(value);
        }
    }

    /* renamed from: okhttp3.tls.internal.der.Adapters$k */
    public static final class C19744k implements BasicDerAdapter.InterfaceC19749a {
        @Override // okhttp3.tls.internal.der.BasicDerAdapter.InterfaceC19749a
        /* renamed from: b */
        public /* bridge */ /* synthetic */ void mo63403b(C19760j c19760j, Object obj) {
            m63425d(c19760j, ((Number) obj).longValue());
        }

        @Override // okhttp3.tls.internal.der.BasicDerAdapter.InterfaceC19749a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Long mo63402a(C19759i reader) throws ProtocolException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            return Long.valueOf(Adapters.f58204o.m63392t(reader.m63504v()));
        }

        /* renamed from: d */
        public void m63425d(C19760j writer, long j11) {
            Intrinsics.checkNotNullParameter(writer, "writer");
            writer.m63521m(Adapters.f58204o.m63377e(j11));
        }
    }

    /* renamed from: okhttp3.tls.internal.der.Adapters$l */
    public static final class C19745l implements BasicDerAdapter.InterfaceC19749a {
        @Override // okhttp3.tls.internal.der.BasicDerAdapter.InterfaceC19749a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public String mo63402a(C19759i reader) {
            Intrinsics.checkNotNullParameter(reader, "reader");
            return reader.m63504v();
        }

        @Override // okhttp3.tls.internal.der.BasicDerAdapter.InterfaceC19749a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo63403b(C19760j writer, String value) {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.m63521m(value);
        }
    }

    /* renamed from: okhttp3.tls.internal.der.Adapters$m */
    public static final class C19746m implements InterfaceC19757g {

        /* renamed from: a */
        public final /* synthetic */ boolean f58205a;

        /* renamed from: b */
        public final /* synthetic */ Object f58206b;

        /* renamed from: c */
        public final /* synthetic */ Pair[] f58207c;

        public C19746m(boolean z11, Object obj, Pair[] pairArr) {
            this.f58205a = z11;
            this.f58206b = obj;
            this.f58207c = pairArr;
        }

        @Override // okhttp3.tls.internal.der.InterfaceC19757g
        /* renamed from: a */
        public void mo63395a(C19760j writer, Object obj) {
            Intrinsics.checkNotNullParameter(writer, "writer");
            if (this.f58205a && Intrinsics.areEqual(obj, this.f58206b)) {
                return;
            }
            for (Pair pair : this.f58207c) {
                KClass kClass = (KClass) pair.component1();
                InterfaceC19757g interfaceC19757g = (InterfaceC19757g) pair.component2();
                if (kClass.isInstance(obj) || (obj == null && Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(Unit.class)))) {
                    if (interfaceC19757g == null) {
                        throw new NullPointerException("null cannot be cast to non-null type okhttp3.tls.internal.der.DerAdapter<kotlin.Any?>");
                    }
                    interfaceC19757g.mo63395a(writer, obj);
                    return;
                }
            }
        }

        @Override // okhttp3.tls.internal.der.InterfaceC19757g
        /* renamed from: b */
        public boolean mo63396b(C19758h header) {
            Intrinsics.checkNotNullParameter(header, "header");
            return true;
        }

        @Override // okhttp3.tls.internal.der.InterfaceC19757g
        /* renamed from: c */
        public Object mo63397c(C19759i reader) throws ProtocolException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            if (this.f58205a && !reader.m63494l()) {
                return this.f58206b;
            }
            C19758h c19758hM63495m = reader.m63495m();
            if (c19758hM63495m == null) {
                throw new ProtocolException("expected a value at " + reader);
            }
            for (Pair pair : this.f58207c) {
                InterfaceC19757g interfaceC19757g = (InterfaceC19757g) pair.component2();
                if (interfaceC19757g.mo63396b(c19758hM63495m)) {
                    return interfaceC19757g.mo63397c(reader);
                }
            }
            throw new ProtocolException("expected any but was " + c19758hM63495m + " at " + reader);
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
    }

    /* renamed from: okhttp3.tls.internal.der.Adapters$n */
    public static final class C19747n implements InterfaceC19757g {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC19757g[] f58208a;

        public C19747n(InterfaceC19757g[] interfaceC19757gArr) {
            this.f58208a = interfaceC19757gArr;
        }

        @Override // okhttp3.tls.internal.der.InterfaceC19757g
        /* renamed from: b */
        public boolean mo63396b(C19758h header) {
            Intrinsics.checkNotNullParameter(header, "header");
            return true;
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
        public Pair mo63397c(C19759i reader) throws ProtocolException {
            InterfaceC19757g interfaceC19757g;
            Intrinsics.checkNotNullParameter(reader, "reader");
            C19758h c19758hM63495m = reader.m63495m();
            if (c19758hM63495m == null) {
                throw new ProtocolException("expected a value at " + reader);
            }
            InterfaceC19757g[] interfaceC19757gArr = this.f58208a;
            int length = interfaceC19757gArr.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    interfaceC19757g = null;
                    break;
                }
                interfaceC19757g = interfaceC19757gArr[i11];
                if (interfaceC19757g.mo63396b(c19758hM63495m)) {
                    break;
                }
                i11++;
            }
            if (interfaceC19757g != null) {
                return TuplesKt.m57998to(interfaceC19757g, interfaceC19757g.mo63397c(reader));
            }
            throw new ProtocolException("expected a matching choice but was " + c19758hM63495m + " at " + reader);
        }

        @Override // okhttp3.tls.internal.der.InterfaceC19757g
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public void mo63395a(C19760j writer, Pair value) {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC19757g interfaceC19757g = (InterfaceC19757g) value.component1();
            Object objComponent2 = value.component2();
            if (interfaceC19757g == null) {
                throw new NullPointerException("null cannot be cast to non-null type okhttp3.tls.internal.der.DerAdapter<kotlin.Any?>");
            }
            interfaceC19757g.mo63395a(writer, objComponent2);
        }

        public String toString() {
            return ArraysKt.joinToString$default(this.f58208a, " OR ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        }
    }

    /* renamed from: okhttp3.tls.internal.der.Adapters$o */
    public static final class C19748o implements InterfaceC19757g {

        /* renamed from: a */
        public final /* synthetic */ Function1 f58209a;

        public C19748o(Function1 function1) {
            this.f58209a = function1;
        }

        @Override // okhttp3.tls.internal.der.InterfaceC19757g
        /* renamed from: a */
        public void mo63395a(C19760j writer, Object obj) {
            Intrinsics.checkNotNullParameter(writer, "writer");
            InterfaceC19757g interfaceC19757g = (InterfaceC19757g) this.f58209a.invoke(writer.m63509a());
            if (interfaceC19757g != null) {
                interfaceC19757g.mo63395a(writer, obj);
            } else {
                if (obj == null) {
                    throw new NullPointerException("null cannot be cast to non-null type okio.ByteString");
                }
                writer.m63520l((ByteString) obj);
            }
        }

        @Override // okhttp3.tls.internal.der.InterfaceC19757g
        /* renamed from: b */
        public boolean mo63396b(C19758h header) {
            Intrinsics.checkNotNullParameter(header, "header");
            return true;
        }

        @Override // okhttp3.tls.internal.der.InterfaceC19757g
        /* renamed from: c */
        public Object mo63397c(C19759i reader) {
            Intrinsics.checkNotNullParameter(reader, "reader");
            InterfaceC19757g interfaceC19757g = (InterfaceC19757g) this.f58209a.invoke(reader.m63493k());
            return interfaceC19757g != null ? interfaceC19757g.mo63397c(reader) : reader.m63503u();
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
    }

    static {
        BasicDerAdapter basicDerAdapter = new BasicDerAdapter("BOOLEAN", 0, 1L, new C19735b(), false, null, false, SecExceptionCode.SEC_ERROR_INIT_LOAD_INTERFACE_NOT_EXISTED, null);
        f58190a = basicDerAdapter;
        f58191b = new BasicDerAdapter("INTEGER", 0, 2L, new C19739f(), false, null, false, SecExceptionCode.SEC_ERROR_INIT_LOAD_INTERFACE_NOT_EXISTED, null);
        BasicDerAdapter basicDerAdapter2 = new BasicDerAdapter("INTEGER", 0, 2L, new C19738e(), false, null, false, SecExceptionCode.SEC_ERROR_INIT_LOAD_INTERFACE_NOT_EXISTED, null);
        f58192c = basicDerAdapter2;
        BasicDerAdapter basicDerAdapter3 = new BasicDerAdapter("BIT STRING", 0, 3L, new C19734a(), false, null, false, SecExceptionCode.SEC_ERROR_INIT_LOAD_INTERFACE_NOT_EXISTED, null);
        f58193d = basicDerAdapter3;
        BasicDerAdapter basicDerAdapter4 = new BasicDerAdapter("OCTET STRING", 0, 4L, new C19742i(), false, null, false, SecExceptionCode.SEC_ERROR_INIT_LOAD_INTERFACE_NOT_EXISTED, null);
        f58194e = basicDerAdapter4;
        BasicDerAdapter basicDerAdapter5 = new BasicDerAdapter("NULL", 0, 5L, new C19740g(), false, null, false, SecExceptionCode.SEC_ERROR_INIT_LOAD_INTERFACE_NOT_EXISTED, null);
        f58195f = basicDerAdapter5;
        BasicDerAdapter basicDerAdapter6 = new BasicDerAdapter("OBJECT IDENTIFIER", 0, 6L, new C19741h(), false, null, false, SecExceptionCode.SEC_ERROR_INIT_LOAD_INTERFACE_NOT_EXISTED, null);
        f58196g = basicDerAdapter6;
        BasicDerAdapter basicDerAdapter7 = new BasicDerAdapter("UTF8", 0, 12L, new C19745l(), false, null, false, SecExceptionCode.SEC_ERROR_INIT_LOAD_INTERFACE_NOT_EXISTED, null);
        f58197h = basicDerAdapter7;
        BasicDerAdapter basicDerAdapter8 = new BasicDerAdapter("PRINTABLE STRING", 0, 19L, new C19743j(), false, null, false, SecExceptionCode.SEC_ERROR_INIT_LOAD_INTERFACE_NOT_EXISTED, null);
        f58198i = basicDerAdapter8;
        BasicDerAdapter basicDerAdapter9 = new BasicDerAdapter("IA5 STRING", 0, 22L, new C19737d(), false, null, false, SecExceptionCode.SEC_ERROR_INIT_LOAD_INTERFACE_NOT_EXISTED, null);
        f58199j = basicDerAdapter9;
        BasicDerAdapter basicDerAdapter10 = new BasicDerAdapter("UTC TIME", 0, 23L, new C19744k(), false, null, false, SecExceptionCode.SEC_ERROR_INIT_LOAD_INTERFACE_NOT_EXISTED, null);
        f58200k = basicDerAdapter10;
        BasicDerAdapter basicDerAdapter11 = new BasicDerAdapter("GENERALIZED TIME", 0, 24L, new C19736c(), false, null, false, SecExceptionCode.SEC_ERROR_INIT_LOAD_INTERFACE_NOT_EXISTED, null);
        f58201l = basicDerAdapter11;
        InterfaceC19757g interfaceC19757g = new InterfaceC19757g() { // from class: okhttp3.tls.internal.der.Adapters$ANY_VALUE$1
            @Override // okhttp3.tls.internal.der.InterfaceC19757g
            /* renamed from: b */
            public boolean mo63396b(C19758h header) {
                Intrinsics.checkNotNullParameter(header, "header");
                return true;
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
            public C19752b mo63397c(C19759i reader) throws ProtocolException {
                Intrinsics.checkNotNullParameter(reader, "reader");
                if (!reader.m63494l()) {
                    throw new ProtocolException("expected a value");
                }
                C19758h c19758h = reader.f58271g;
                Intrinsics.checkNotNull(c19758h);
                reader.f58271g = null;
                long j11 = reader.f58267c;
                boolean z11 = reader.f58270f;
                long jM63491i = c19758h.m63479b() != -1 ? reader.m63491i() + c19758h.m63479b() : -1L;
                if (j11 != -1 && jM63491i > j11) {
                    throw new ProtocolException("enclosed object too large");
                }
                reader.f58267c = jM63491i;
                reader.f58270f = c19758h.m63478a();
                reader.f58269e.add("ANY");
                try {
                    return new C19752b(c19758h.m63481d(), c19758h.m63480c(), c19758h.m63478a(), c19758h.m63479b(), reader.m63503u());
                } finally {
                    reader.f58271g = null;
                    reader.f58267c = j11;
                    reader.f58270f = z11;
                    reader.f58269e.remove(reader.f58269e.size() - 1);
                }
            }

            @Override // okhttp3.tls.internal.der.InterfaceC19757g
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public void mo63395a(final C19760j writer, final C19752b value) {
                Intrinsics.checkNotNullParameter(writer, "writer");
                Intrinsics.checkNotNullParameter(value, "value");
                writer.m63514f("ANY", value.m63458d(), value.m63457c(), new Function1<InterfaceC19783f, Unit>() { // from class: okhttp3.tls.internal.der.Adapters$ANY_VALUE$1$toDer$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC19783f interfaceC19783f) {
                        invoke2(interfaceC19783f);
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull InterfaceC19783f it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        writer.m63520l(value.m63455a());
                        writer.m63510b(value.m63456b());
                    }
                });
            }
        };
        f58202m = interfaceC19757g;
        f58203n = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.m57998to(Reflection.getOrCreateKotlinClass(Boolean.TYPE), basicDerAdapter), TuplesKt.m57998to(Reflection.getOrCreateKotlinClass(BigInteger.class), basicDerAdapter2), TuplesKt.m57998to(Reflection.getOrCreateKotlinClass(C19755e.class), basicDerAdapter3), TuplesKt.m57998to(Reflection.getOrCreateKotlinClass(ByteString.class), basicDerAdapter4), TuplesKt.m57998to(Reflection.getOrCreateKotlinClass(Unit.class), basicDerAdapter5), TuplesKt.m57998to(Reflection.getOrCreateKotlinClass(Void.class), basicDerAdapter6), TuplesKt.m57998to(Reflection.getOrCreateKotlinClass(Void.class), basicDerAdapter7), TuplesKt.m57998to(Reflection.getOrCreateKotlinClass(String.class), basicDerAdapter8), TuplesKt.m57998to(Reflection.getOrCreateKotlinClass(Void.class), basicDerAdapter9), TuplesKt.m57998to(Reflection.getOrCreateKotlinClass(Void.class), basicDerAdapter10), TuplesKt.m57998to(Reflection.getOrCreateKotlinClass(Long.TYPE), basicDerAdapter11), TuplesKt.m57998to(Reflection.getOrCreateKotlinClass(C19752b.class), interfaceC19757g)});
    }

    /* renamed from: b */
    public static /* synthetic */ InterfaceC19757g m63373b(Adapters adapters, Pair[] pairArr, boolean z11, Object obj, int i11, Object obj2) {
        if ((i11 & 1) != 0) {
            Object[] array = f58203n.toArray(new Pair[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            pairArr = (Pair[]) array;
        }
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        if ((i11 & 4) != 0) {
            obj = null;
        }
        return adapters.m63374a(pairArr, z11, obj);
    }

    /* renamed from: a */
    public final InterfaceC19757g m63374a(Pair[] choices, boolean z11, Object obj) {
        Intrinsics.checkNotNullParameter(choices, "choices");
        return new C19746m(z11, obj, choices);
    }

    /* renamed from: c */
    public final InterfaceC19757g m63375c(InterfaceC19757g... choices) {
        Intrinsics.checkNotNullParameter(choices, "choices");
        return new C19747n(choices);
    }

    /* renamed from: d */
    public final String m63376d(long j11) {
        TimeZone timeZone = DesugarTimeZone.getTimeZone("GMT");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmss'Z'");
        simpleDateFormat.setTimeZone(timeZone);
        String str = simpleDateFormat.format(Long.valueOf(j11));
        Intrinsics.checkNotNullExpressionValue(str, "dateFormat.format(date)");
        return str;
    }

    /* renamed from: e */
    public final String m63377e(long j11) {
        TimeZone timeZone = DesugarTimeZone.getTimeZone("GMT");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyMMddHHmmss'Z'");
        simpleDateFormat.setTimeZone(timeZone);
        simpleDateFormat.set2DigitYearStart(new Date(-631152000000L));
        String str = simpleDateFormat.format(Long.valueOf(j11));
        Intrinsics.checkNotNullExpressionValue(str, "dateFormat.format(date)");
        return str;
    }

    /* renamed from: f */
    public final InterfaceC19757g m63378f() {
        return f58202m;
    }

    /* renamed from: g */
    public final BasicDerAdapter m63379g() {
        return f58193d;
    }

    /* renamed from: h */
    public final BasicDerAdapter m63380h() {
        return f58190a;
    }

    /* renamed from: i */
    public final BasicDerAdapter m63381i() {
        return f58201l;
    }

    /* renamed from: j */
    public final BasicDerAdapter m63382j() {
        return f58199j;
    }

    /* renamed from: k */
    public final BasicDerAdapter m63383k() {
        return f58192c;
    }

    /* renamed from: l */
    public final BasicDerAdapter m63384l() {
        return f58191b;
    }

    /* renamed from: m */
    public final BasicDerAdapter m63385m() {
        return f58195f;
    }

    /* renamed from: n */
    public final BasicDerAdapter m63386n() {
        return f58196g;
    }

    /* renamed from: o */
    public final BasicDerAdapter m63387o() {
        return f58194e;
    }

    /* renamed from: p */
    public final BasicDerAdapter m63388p() {
        return f58198i;
    }

    /* renamed from: q */
    public final BasicDerAdapter m63389q() {
        return f58200k;
    }

    /* renamed from: r */
    public final BasicDerAdapter m63390r() {
        return f58197h;
    }

    /* renamed from: s */
    public final long m63391s(String string) throws ProtocolException, ParseException {
        Intrinsics.checkNotNullParameter(string, "string");
        TimeZone timeZone = DesugarTimeZone.getTimeZone("GMT");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmss'Z'");
        simpleDateFormat.setTimeZone(timeZone);
        try {
            Date parsed = simpleDateFormat.parse(string);
            Intrinsics.checkNotNullExpressionValue(parsed, "parsed");
            return parsed.getTime();
        } catch (ParseException unused) {
            throw new ProtocolException("Failed to parse GeneralizedTime " + string);
        }
    }

    /* renamed from: t */
    public final long m63392t(String string) throws ProtocolException, ParseException {
        Intrinsics.checkNotNullParameter(string, "string");
        TimeZone timeZone = DesugarTimeZone.getTimeZone("GMT");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyMMddHHmmss'Z'");
        simpleDateFormat.setTimeZone(timeZone);
        simpleDateFormat.set2DigitYearStart(new Date(-631152000000L));
        try {
            Date parsed = simpleDateFormat.parse(string);
            Intrinsics.checkNotNullExpressionValue(parsed, "parsed");
            return parsed.getTime();
        } catch (ParseException unused) {
            throw new ProtocolException("Failed to parse UTCTime " + string);
        }
    }

    /* renamed from: u */
    public final BasicDerAdapter m63393u(String name, InterfaceC19757g[] members, Function1 decompose, Function1 construct) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(members, "members");
        Intrinsics.checkNotNullParameter(decompose, "decompose");
        Intrinsics.checkNotNullParameter(construct, "construct");
        return new BasicDerAdapter(name, 0, 16L, new Adapters$sequence$codec$1(members, construct, decompose), false, null, false, SecExceptionCode.SEC_ERROR_INIT_LOAD_INTERFACE_NOT_EXISTED, null);
    }

    /* renamed from: v */
    public final InterfaceC19757g m63394v(Function1 chooser) {
        Intrinsics.checkNotNullParameter(chooser, "chooser");
        return new C19748o(chooser);
    }
}
