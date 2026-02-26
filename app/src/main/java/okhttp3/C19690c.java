package okhttp3;

import hc0.AbstractC15098b;
import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import jc0.C17489e;
import kc0.C17735f;
import kc0.C17740k;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.p369io.CloseableKt;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import nc0.InterfaceC19427a;
import oc0.C19634h;
import okhttp3.C19687a0;
import okhttp3.C19729s;
import okhttp3.C19770y;
import okhttp3.internal.cache.C19704c;
import okhttp3.internal.cache.DiskLruCache;
import okhttp3.internal.cache.InterfaceC19703b;
import okio.AbstractC19805m;
import okio.AbstractC19807n;
import okio.AbstractC19818x;
import okio.ByteString;
import okio.C19781e;
import okio.InterfaceC19783f;
import okio.InterfaceC19785g;
import okio.InterfaceC19790i0;
import okio.InterfaceC19802k0;
import p252h.AbstractC14982b;

/* renamed from: okhttp3.c */
/* loaded from: classes3.dex */
public final class C19690c implements Closeable, Flushable {

    /* renamed from: g */
    public static final b f57731g = new b(null);

    /* renamed from: a */
    public final DiskLruCache f57732a;

    /* renamed from: b */
    public int f57733b;

    /* renamed from: c */
    public int f57734c;

    /* renamed from: d */
    public int f57735d;

    /* renamed from: e */
    public int f57736e;

    /* renamed from: f */
    public int f57737f;

    /* renamed from: okhttp3.c$a */
    public static final class a extends AbstractC19689b0 {

        /* renamed from: c */
        public final InterfaceC19785g f57738c;

        /* renamed from: d */
        public final DiskLruCache.C19700c f57739d;

        /* renamed from: e */
        public final String f57740e;

        /* renamed from: f */
        public final String f57741f;

        /* renamed from: okhttp3.c$a$a, reason: collision with other inner class name */
        public static final class C23798a extends AbstractC19807n {

            /* renamed from: c */
            public final /* synthetic */ InterfaceC19802k0 f57743c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C23798a(InterfaceC19802k0 interfaceC19802k0, InterfaceC19802k0 interfaceC19802k02) {
                super(interfaceC19802k02);
                this.f57743c = interfaceC19802k0;
            }

            @Override // okio.AbstractC19807n, okio.InterfaceC19802k0, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                a.this.m62912m().close();
                super.close();
            }
        }

        public a(DiskLruCache.C19700c snapshot, String str, String str2) {
            Intrinsics.checkNotNullParameter(snapshot, "snapshot");
            this.f57739d = snapshot;
            this.f57740e = str;
            this.f57741f = str2;
            InterfaceC19802k0 interfaceC19802k0M63026b = snapshot.m63026b(1);
            this.f57738c = AbstractC19818x.m64009d(new C23798a(interfaceC19802k0M63026b, interfaceC19802k0M63026b));
        }

        @Override // okhttp3.AbstractC19689b0
        /* renamed from: g */
        public long mo29879g() {
            String str = this.f57741f;
            if (str != null) {
                return AbstractC15098b.m52747S(str, -1L);
            }
            return -1L;
        }

        @Override // okhttp3.AbstractC19689b0
        /* renamed from: h */
        public C19767v mo29880h() {
            String str = this.f57740e;
            if (str != null) {
                return C19767v.f58299g.m63553b(str);
            }
            return null;
        }

        @Override // okhttp3.AbstractC19689b0
        /* renamed from: j */
        public InterfaceC19785g mo29881j() {
            return this.f57738c;
        }

        /* renamed from: m */
        public final DiskLruCache.C19700c m62912m() {
            return this.f57739d;
        }
    }

    /* renamed from: okhttp3.c$b */
    public static final class b {
        public b() {
        }

        /* renamed from: a */
        public final boolean m62913a(C19687a0 hasVaryAll) {
            Intrinsics.checkNotNullParameter(hasVaryAll, "$this$hasVaryAll");
            return m62916d(hasVaryAll.m62868n()).contains("*");
        }

        /* renamed from: b */
        public final String m62914b(C19730t url) {
            Intrinsics.checkNotNullParameter(url, "url");
            return ByteString.INSTANCE.m63698d(url.toString()).md5().hex();
        }

        /* renamed from: c */
        public final int m62915c(InterfaceC19785g source) throws IOException {
            Intrinsics.checkNotNullParameter(source, "source");
            try {
                long jMo63818g1 = source.mo63818g1();
                String strMo63839y0 = source.mo63839y0();
                if (jMo63818g1 >= 0 && jMo63818g1 <= Integer.MAX_VALUE && strMo63839y0.length() <= 0) {
                    return (int) jMo63818g1;
                }
                throw new IOException("expected an int but was \"" + jMo63818g1 + strMo63839y0 + Typography.quote);
            } catch (NumberFormatException e11) {
                throw new IOException(e11.getMessage());
            }
        }

        /* renamed from: d */
        public final Set m62916d(C19729s c19729s) {
            int size = c19729s.size();
            TreeSet treeSet = null;
            for (int i11 = 0; i11 < size; i11++) {
                if (StringsKt.equals("Vary", c19729s.m63264f(i11), true)) {
                    String strM63268p = c19729s.m63268p(i11);
                    if (treeSet == null) {
                        treeSet = new TreeSet(StringsKt.getCASE_INSENSITIVE_ORDER(StringCompanionObject.INSTANCE));
                    }
                    for (String str : StringsKt.split$default((CharSequence) strM63268p, new char[]{','}, false, 0, 6, (Object) null)) {
                        if (str == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
                        }
                        treeSet.add(StringsKt.trim((CharSequence) str).toString());
                    }
                }
            }
            return treeSet != null ? treeSet : SetsKt.emptySet();
        }

        /* renamed from: e */
        public final C19729s m62917e(C19729s c19729s, C19729s c19729s2) {
            Set setM62916d = m62916d(c19729s2);
            if (setM62916d.isEmpty()) {
                return AbstractC15098b.f44676b;
            }
            C19729s.a aVar = new C19729s.a();
            int size = c19729s.size();
            for (int i11 = 0; i11 < size; i11++) {
                String strM63264f = c19729s.m63264f(i11);
                if (setM62916d.contains(strM63264f)) {
                    aVar.m63271b(strM63264f, c19729s.m63268p(i11));
                }
            }
            return aVar.m63276g();
        }

        /* renamed from: f */
        public final C19729s m62918f(C19687a0 varyHeaders) {
            Intrinsics.checkNotNullParameter(varyHeaders, "$this$varyHeaders");
            C19687a0 c19687a0M62870t = varyHeaders.m62870t();
            Intrinsics.checkNotNull(c19687a0M62870t);
            return m62917e(c19687a0M62870t.m62857S().m63660f(), varyHeaders.m62868n());
        }

        /* renamed from: g */
        public final boolean m62919g(C19687a0 cachedResponse, C19729s cachedRequest, C19770y newRequest) {
            Intrinsics.checkNotNullParameter(cachedResponse, "cachedResponse");
            Intrinsics.checkNotNullParameter(cachedRequest, "cachedRequest");
            Intrinsics.checkNotNullParameter(newRequest, "newRequest");
            Set<String> setM62916d = m62916d(cachedResponse.m62868n());
            if (AbstractC14982b.m52392a(setM62916d) && setM62916d.isEmpty()) {
                return true;
            }
            for (String str : setM62916d) {
                if (!Intrinsics.areEqual(cachedRequest.m63269q(str), newRequest.m63659e(str))) {
                    return false;
                }
            }
            return true;
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: okhttp3.c$d */
    public final class d implements InterfaceC19703b {

        /* renamed from: a */
        public final InterfaceC19790i0 f57757a;

        /* renamed from: b */
        public final InterfaceC19790i0 f57758b;

        /* renamed from: c */
        public boolean f57759c;

        /* renamed from: d */
        public final DiskLruCache.Editor f57760d;

        /* renamed from: e */
        public final /* synthetic */ C19690c f57761e;

        /* renamed from: okhttp3.c$d$a */
        public static final class a extends AbstractC19805m {
            public a(InterfaceC19790i0 interfaceC19790i0) {
                super(interfaceC19790i0);
            }

            @Override // okio.AbstractC19805m, okio.InterfaceC19790i0, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                synchronized (d.this.f57761e) {
                    if (d.this.m62928c()) {
                        return;
                    }
                    d.this.m62929d(true);
                    C19690c c19690c = d.this.f57761e;
                    c19690c.m62908j(c19690c.m62904e() + 1);
                    super.close();
                    d.this.f57760d.m63001b();
                }
            }
        }

        public d(C19690c c19690c, DiskLruCache.Editor editor) {
            Intrinsics.checkNotNullParameter(editor, "editor");
            this.f57761e = c19690c;
            this.f57760d = editor;
            InterfaceC19790i0 interfaceC19790i0M63005f = editor.m63005f(1);
            this.f57757a = interfaceC19790i0M63005f;
            this.f57758b = new a(interfaceC19790i0M63005f);
        }

        @Override // okhttp3.internal.cache.InterfaceC19703b
        /* renamed from: a */
        public InterfaceC19790i0 mo62927a() {
            return this.f57758b;
        }

        @Override // okhttp3.internal.cache.InterfaceC19703b
        public void abort() throws IOException {
            synchronized (this.f57761e) {
                if (this.f57759c) {
                    return;
                }
                this.f57759c = true;
                C19690c c19690c = this.f57761e;
                c19690c.m62907i(c19690c.m62903c() + 1);
                AbstractC15098b.m52762j(this.f57757a);
                try {
                    this.f57760d.m63000a();
                } catch (IOException unused) {
                }
            }
        }

        /* renamed from: c */
        public final boolean m62928c() {
            return this.f57759c;
        }

        /* renamed from: d */
        public final void m62929d(boolean z11) {
            this.f57759c = z11;
        }
    }

    public C19690c(File directory, long j11, InterfaceC19427a fileSystem) {
        Intrinsics.checkNotNullParameter(directory, "directory");
        Intrinsics.checkNotNullParameter(fileSystem, "fileSystem");
        this.f57732a = new DiskLruCache(fileSystem, directory, 201105, 2, j11, C17489e.f50554h);
    }

    /* renamed from: a */
    public final void m62901a(DiskLruCache.Editor editor) {
        if (editor != null) {
            try {
                editor.m63000a();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: b */
    public final C19687a0 m62902b(C19770y request) throws IOException {
        Intrinsics.checkNotNullParameter(request, "request");
        try {
            DiskLruCache.C19700c c19700cM62979E = this.f57732a.m62979E(f57731g.m62914b(request.m63666l()));
            if (c19700cM62979E != null) {
                try {
                    c cVar = new c(c19700cM62979E.m63026b(0));
                    C19687a0 c19687a0M62923d = cVar.m62923d(c19700cM62979E);
                    if (cVar.m62921b(request, c19687a0M62923d)) {
                        return c19687a0M62923d;
                    }
                    AbstractC19689b0 abstractC19689b0M62859a = c19687a0M62923d.m62859a();
                    if (abstractC19689b0M62859a != null) {
                        AbstractC15098b.m52762j(abstractC19689b0M62859a);
                    }
                    return null;
                } catch (IOException unused) {
                    AbstractC15098b.m52762j(c19700cM62979E);
                }
            }
        } catch (IOException unused2) {
        }
        return null;
    }

    /* renamed from: c */
    public final int m62903c() {
        return this.f57734c;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f57732a.close();
    }

    /* renamed from: e */
    public final int m62904e() {
        return this.f57733b;
    }

    @Override // java.io.Flushable
    public void flush() {
        this.f57732a.flush();
    }

    /* renamed from: g */
    public final InterfaceC19703b m62905g(C19687a0 response) {
        DiskLruCache.Editor editorM62978t;
        Intrinsics.checkNotNullParameter(response, "response");
        String strM63662h = response.m62857S().m63662h();
        if (C17735f.f52598a.m57726a(response.m62857S().m63662h())) {
            try {
                m62906h(response.m62857S());
            } catch (IOException unused) {
            }
            return null;
        }
        if (!Intrinsics.areEqual(strM63662h, "GET")) {
            return null;
        }
        b bVar = f57731g;
        if (bVar.m62913a(response)) {
            return null;
        }
        c cVar = new c(response);
        try {
            editorM62978t = DiskLruCache.m62978t(this.f57732a, bVar.m62914b(response.m62857S().m63666l()), 0L, 2, null);
            if (editorM62978t == null) {
                return null;
            }
            try {
                cVar.m62925f(editorM62978t);
                return new d(this, editorM62978t);
            } catch (IOException unused2) {
                m62901a(editorM62978t);
                return null;
            }
        } catch (IOException unused3) {
            editorM62978t = null;
        }
    }

    /* renamed from: h */
    public final void m62906h(C19770y request) {
        Intrinsics.checkNotNullParameter(request, "request");
        this.f57732a.m62995s0(f57731g.m62914b(request.m63666l()));
    }

    /* renamed from: i */
    public final void m62907i(int i11) {
        this.f57734c = i11;
    }

    /* renamed from: j */
    public final void m62908j(int i11) {
        this.f57733b = i11;
    }

    /* renamed from: k */
    public final synchronized void m62909k() {
        this.f57736e++;
    }

    /* renamed from: m */
    public final synchronized void m62910m(C19704c cacheStrategy) {
        try {
            Intrinsics.checkNotNullParameter(cacheStrategy, "cacheStrategy");
            this.f57737f++;
            if (cacheStrategy.m63035b() != null) {
                this.f57735d++;
            } else if (cacheStrategy.m63034a() != null) {
                this.f57736e++;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: n */
    public final void m62911n(C19687a0 cached, C19687a0 network) {
        DiskLruCache.Editor editorM63025a;
        Intrinsics.checkNotNullParameter(cached, "cached");
        Intrinsics.checkNotNullParameter(network, "network");
        c cVar = new c(network);
        AbstractC19689b0 abstractC19689b0M62859a = cached.m62859a();
        if (abstractC19689b0M62859a == null) {
            throw new NullPointerException("null cannot be cast to non-null type okhttp3.Cache.CacheResponseBody");
        }
        try {
            editorM63025a = ((a) abstractC19689b0M62859a).m62912m().m63025a();
            if (editorM63025a != null) {
                try {
                    cVar.m62925f(editorM63025a);
                    editorM63025a.m63001b();
                } catch (IOException unused) {
                    m62901a(editorM63025a);
                }
            }
        } catch (IOException unused2) {
            editorM63025a = null;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C19690c(File directory, long j11) {
        this(directory, j11, InterfaceC19427a.f57041a);
        Intrinsics.checkNotNullParameter(directory, "directory");
    }

    /* renamed from: okhttp3.c$c */
    public static final class c {

        /* renamed from: k */
        public static final String f57744k;

        /* renamed from: l */
        public static final String f57745l;

        /* renamed from: m */
        public static final a f57746m = new a(null);

        /* renamed from: a */
        public final String f57747a;

        /* renamed from: b */
        public final C19729s f57748b;

        /* renamed from: c */
        public final String f57749c;

        /* renamed from: d */
        public final Protocol f57750d;

        /* renamed from: e */
        public final int f57751e;

        /* renamed from: f */
        public final String f57752f;

        /* renamed from: g */
        public final C19729s f57753g;

        /* renamed from: h */
        public final Handshake f57754h;

        /* renamed from: i */
        public final long f57755i;

        /* renamed from: j */
        public final long f57756j;

        /* renamed from: okhttp3.c$c$a */
        public static final class a {
            public a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        static {
            StringBuilder sb2 = new StringBuilder();
            C19634h.a aVar = C19634h.f57590c;
            sb2.append(aVar.m62712g().m62704g());
            sb2.append("-Sent-Millis");
            f57744k = sb2.toString();
            f57745l = aVar.m62712g().m62704g() + "-Received-Millis";
        }

        public c(InterfaceC19802k0 rawSource) {
            Intrinsics.checkNotNullParameter(rawSource, "rawSource");
            try {
                InterfaceC19785g interfaceC19785gM64009d = AbstractC19818x.m64009d(rawSource);
                this.f57747a = interfaceC19785gM64009d.mo63839y0();
                this.f57749c = interfaceC19785gM64009d.mo63839y0();
                C19729s.a aVar = new C19729s.a();
                int iM62915c = C19690c.f57731g.m62915c(interfaceC19785gM64009d);
                for (int i11 = 0; i11 < iM62915c; i11++) {
                    aVar.m63273d(interfaceC19785gM64009d.mo63839y0());
                }
                this.f57748b = aVar.m63276g();
                C17740k c17740kM57750a = C17740k.f52614d.m57750a(interfaceC19785gM64009d.mo63839y0());
                this.f57750d = c17740kM57750a.f52615a;
                this.f57751e = c17740kM57750a.f52616b;
                this.f57752f = c17740kM57750a.f52617c;
                C19729s.a aVar2 = new C19729s.a();
                int iM62915c2 = C19690c.f57731g.m62915c(interfaceC19785gM64009d);
                for (int i12 = 0; i12 < iM62915c2; i12++) {
                    aVar2.m63273d(interfaceC19785gM64009d.mo63839y0());
                }
                String str = f57744k;
                String strM63277h = aVar2.m63277h(str);
                String str2 = f57745l;
                String strM63277h2 = aVar2.m63277h(str2);
                aVar2.m63279j(str);
                aVar2.m63279j(str2);
                this.f57755i = strM63277h != null ? Long.parseLong(strM63277h) : 0L;
                this.f57756j = strM63277h2 != null ? Long.parseLong(strM63277h2) : 0L;
                this.f57753g = aVar2.m63276g();
                if (m62920a()) {
                    String strMo63839y0 = interfaceC19785gM64009d.mo63839y0();
                    if (strMo63839y0.length() > 0) {
                        throw new IOException("expected \"\" but was \"" + strMo63839y0 + Typography.quote);
                    }
                    this.f57754h = Handshake.f57676e.m62834b(!interfaceC19785gM64009d.mo63811c1() ? TlsVersion.INSTANCE.m62837a(interfaceC19785gM64009d.mo63839y0()) : TlsVersion.SSL_3_0, C19696h.f57899s1.m62964b(interfaceC19785gM64009d.mo63839y0()), m62922c(interfaceC19785gM64009d), m62922c(interfaceC19785gM64009d));
                } else {
                    this.f57754h = null;
                }
                rawSource.close();
            } catch (Throwable th2) {
                rawSource.close();
                throw th2;
            }
        }

        /* renamed from: a */
        public final boolean m62920a() {
            return StringsKt.startsWith$default(this.f57747a, "https://", false, 2, (Object) null);
        }

        /* renamed from: b */
        public final boolean m62921b(C19770y request, C19687a0 response) {
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(response, "response");
            return Intrinsics.areEqual(this.f57747a, request.m63666l().toString()) && Intrinsics.areEqual(this.f57749c, request.m63662h()) && C19690c.f57731g.m62919g(response, this.f57748b, request);
        }

        /* renamed from: c */
        public final List m62922c(InterfaceC19785g interfaceC19785g) throws IOException, CertificateException {
            int iM62915c = C19690c.f57731g.m62915c(interfaceC19785g);
            if (iM62915c == -1) {
                return CollectionsKt.emptyList();
            }
            try {
                CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                ArrayList arrayList = new ArrayList(iM62915c);
                for (int i11 = 0; i11 < iM62915c; i11++) {
                    String strMo63839y0 = interfaceC19785g.mo63839y0();
                    C19781e c19781e = new C19781e();
                    ByteString byteStringM63695a = ByteString.INSTANCE.m63695a(strMo63839y0);
                    Intrinsics.checkNotNull(byteStringM63695a);
                    c19781e.mo63792M1(byteStringM63695a);
                    arrayList.add(certificateFactory.generateCertificate(c19781e.mo63812c2()));
                }
                return arrayList;
            } catch (CertificateException e11) {
                throw new IOException(e11.getMessage());
            }
        }

        /* renamed from: d */
        public final C19687a0 m62923d(DiskLruCache.C19700c snapshot) {
            Intrinsics.checkNotNullParameter(snapshot, "snapshot");
            String strM63262b = this.f57753g.m63262b("Content-Type");
            String strM63262b2 = this.f57753g.m63262b("Content-Length");
            return new C19687a0.a().m62888r(new C19770y.a().m63678l(this.f57747a).m63673g(this.f57749c, null).m63672f(this.f57748b).m63668b()).m62886p(this.f57750d).m62877g(this.f57751e).m62883m(this.f57752f).m62881k(this.f57753g).m62872b(new a(snapshot, strM63262b, strM63262b2)).m62879i(this.f57754h).m62889s(this.f57755i).m62887q(this.f57756j).m62873c();
        }

        /* renamed from: e */
        public final void m62924e(InterfaceC19783f interfaceC19783f, List list) throws IOException, CertificateEncodingException {
            try {
                interfaceC19783f.mo63788J0(list.size()).writeByte(10);
                int size = list.size();
                for (int i11 = 0; i11 < size; i11++) {
                    byte[] bytes = ((Certificate) list.get(i11)).getEncoded();
                    ByteString.Companion companion = ByteString.INSTANCE;
                    Intrinsics.checkNotNullExpressionValue(bytes, "bytes");
                    interfaceC19783f.mo63816f0(ByteString.Companion.m63694h(companion, bytes, 0, 0, 3, null).base64()).writeByte(10);
                }
            } catch (CertificateEncodingException e11) {
                throw new IOException(e11.getMessage());
            }
        }

        /* renamed from: f */
        public final void m62925f(DiskLruCache.Editor editor) {
            Intrinsics.checkNotNullParameter(editor, "editor");
            InterfaceC19783f interfaceC19783fM64008c = AbstractC19818x.m64008c(editor.m63005f(0));
            try {
                interfaceC19783fM64008c.mo63816f0(this.f57747a).writeByte(10);
                interfaceC19783fM64008c.mo63816f0(this.f57749c).writeByte(10);
                interfaceC19783fM64008c.mo63788J0(this.f57748b.size()).writeByte(10);
                int size = this.f57748b.size();
                for (int i11 = 0; i11 < size; i11++) {
                    interfaceC19783fM64008c.mo63816f0(this.f57748b.m63264f(i11)).mo63816f0(": ").mo63816f0(this.f57748b.m63268p(i11)).writeByte(10);
                }
                interfaceC19783fM64008c.mo63816f0(new C17740k(this.f57750d, this.f57751e, this.f57752f).toString()).writeByte(10);
                interfaceC19783fM64008c.mo63788J0(this.f57753g.size() + 2).writeByte(10);
                int size2 = this.f57753g.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    interfaceC19783fM64008c.mo63816f0(this.f57753g.m63264f(i12)).mo63816f0(": ").mo63816f0(this.f57753g.m63268p(i12)).writeByte(10);
                }
                interfaceC19783fM64008c.mo63816f0(f57744k).mo63816f0(": ").mo63788J0(this.f57755i).writeByte(10);
                interfaceC19783fM64008c.mo63816f0(f57745l).mo63816f0(": ").mo63788J0(this.f57756j).writeByte(10);
                if (m62920a()) {
                    interfaceC19783fM64008c.writeByte(10);
                    Handshake handshake = this.f57754h;
                    Intrinsics.checkNotNull(handshake);
                    interfaceC19783fM64008c.mo63816f0(handshake.m62828a().m62961c()).writeByte(10);
                    m62924e(interfaceC19783fM64008c, this.f57754h.m62831d());
                    m62924e(interfaceC19783fM64008c, this.f57754h.m62830c());
                    interfaceC19783fM64008c.mo63816f0(this.f57754h.m62832e().javaName()).writeByte(10);
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(interfaceC19783fM64008c, null);
            } finally {
            }
        }

        public c(C19687a0 response) {
            Intrinsics.checkNotNullParameter(response, "response");
            this.f57747a = response.m62857S().m63666l().toString();
            this.f57748b = C19690c.f57731g.m62918f(response);
            this.f57749c = response.m62857S().m63662h();
            this.f57750d = response.m62855K();
            this.f57751e = response.m62863g();
            this.f57752f = response.m62869s();
            this.f57753g = response.m62868n();
            this.f57754h = response.m62865i();
            this.f57755i = response.m62858U();
            this.f57756j = response.m62856N();
        }
    }
}
