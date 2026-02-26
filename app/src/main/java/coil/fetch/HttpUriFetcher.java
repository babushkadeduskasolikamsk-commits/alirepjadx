package coil.fetch;

import android.net.Uri;
import android.webkit.MimeTypeMap;
import coil.ImageLoader;
import coil.decode.AbstractC3751o;
import coil.decode.AbstractC3752p;
import coil.decode.DataSource;
import coil.disk.InterfaceC3761a;
import coil.fetch.InterfaceC3773h;
import coil.network.C3784a;
import coil.network.CacheResponse;
import coil.request.C3799k;
import coil.util.AbstractC3826j;
import com.aliexpress.aer.core.network.model.request.parts.MimeType;
import com.taobao.orange.OConstant;
import java.io.IOException;
import java.util.Map;
import kotlin.ExceptionsKt;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.AbstractC19689b0;
import okhttp3.C19687a0;
import okhttp3.C19692d;
import okhttp3.C19767v;
import okhttp3.C19770y;
import okio.AbstractC19801k;
import okio.AbstractC19818x;
import okio.InterfaceC19783f;
import okio.InterfaceC19785g;

/* loaded from: classes3.dex */
public final class HttpUriFetcher implements InterfaceC3773h {

    /* renamed from: f */
    public static final C3764a f12844f = new C3764a(null);

    /* renamed from: g */
    public static final C19692d f12845g = new C19692d.a().m62947e().m62948f().m62943a();

    /* renamed from: h */
    public static final C19692d f12846h = new C19692d.a().m62947e().m62949g().m62943a();

    /* renamed from: a */
    public final String f12847a;

    /* renamed from: b */
    public final C3799k f12848b;

    /* renamed from: c */
    public final Lazy f12849c;

    /* renamed from: d */
    public final Lazy f12850d;

    /* renamed from: e */
    public final boolean f12851e;

    /* renamed from: coil.fetch.HttpUriFetcher$a */
    public static final class C3764a {
        public /* synthetic */ C3764a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C3764a() {
        }
    }

    /* renamed from: coil.fetch.HttpUriFetcher$b */
    public static final class C3765b implements InterfaceC3773h.a {

        /* renamed from: a */
        public final Lazy f12852a;

        /* renamed from: b */
        public final Lazy f12853b;

        /* renamed from: c */
        public final boolean f12854c;

        public C3765b(Lazy lazy, Lazy lazy2, boolean z11) {
            this.f12852a = lazy;
            this.f12853b = lazy2;
            this.f12854c = z11;
        }

        /* renamed from: c */
        private final boolean m16263c(Uri uri) {
            return Intrinsics.areEqual(uri.getScheme(), OConstant.HTTP) || Intrinsics.areEqual(uri.getScheme(), "https");
        }

        @Override // coil.fetch.InterfaceC3773h.a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC3773h mo16264a(Uri uri, C3799k c3799k, ImageLoader imageLoader) {
            if (m16263c(uri)) {
                return new HttpUriFetcher(uri.toString(), c3799k, this.f12852a, this.f12853b, this.f12854c);
            }
            return null;
        }
    }

    public HttpUriFetcher(String str, C3799k c3799k, Lazy lazy, Lazy lazy2, boolean z11) {
        this.f12847a = str;
        this.f12848b = c3799k;
        this.f12849c = lazy;
        this.f12850d = lazy2;
        this.f12851e = z11;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x012d A[Catch: Exception -> 0x0140, TryCatch #0 {Exception -> 0x0140, blocks: (B:72:0x0189, B:54:0x011f, B:56:0x012d, B:58:0x013b, B:61:0x0144, B:63:0x014e, B:65:0x0156, B:67:0x016e), top: B:81:0x011f }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x014e A[Catch: Exception -> 0x0140, TryCatch #0 {Exception -> 0x0140, blocks: (B:72:0x0189, B:54:0x011f, B:56:0x012d, B:58:0x013b, B:61:0x0144, B:63:0x014e, B:65:0x0156, B:67:0x016e), top: B:81:0x011f }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // coil.fetch.InterfaceC3773h
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo16249a(kotlin.coroutines.Continuation r13) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 433
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: coil.fetch.HttpUriFetcher.mo16249a(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m16250c(okhttp3.C19770y r5, kotlin.coroutines.Continuation r6) throws java.io.IOException {
        /*
            r4 = this;
            boolean r0 = r6 instanceof coil.fetch.HttpUriFetcher$executeNetworkRequest$1
            if (r0 == 0) goto L13
            r0 = r6
            coil.fetch.HttpUriFetcher$executeNetworkRequest$1 r0 = (coil.fetch.HttpUriFetcher$executeNetworkRequest$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            coil.fetch.HttpUriFetcher$executeNetworkRequest$1 r0 = new coil.fetch.HttpUriFetcher$executeNetworkRequest$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)
            goto L72
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            boolean r6 = coil.util.AbstractC3826j.m16546q()
            if (r6 == 0) goto L5d
            coil.request.k r6 = r4.f12848b
            coil.request.CachePolicy r6 = r6.m16453k()
            boolean r6 = r6.getReadEnabled()
            if (r6 != 0) goto L57
            kotlin.Lazy r6 = r4.f12849c
            java.lang.Object r6 = r6.getValue()
            okhttp3.e$a r6 = (okhttp3.InterfaceC19693e.a) r6
            okhttp3.e r5 = r6.mo62955a(r5)
            okhttp3.a0 r5 = com.google.firebase.perf.network.FirebasePerfOkHttpClient.execute(r5)
            goto L75
        L57:
            android.os.NetworkOnMainThreadException r5 = new android.os.NetworkOnMainThreadException
            r5.<init>()
            throw r5
        L5d:
            kotlin.Lazy r6 = r4.f12849c
            java.lang.Object r6 = r6.getValue()
            okhttp3.e$a r6 = (okhttp3.InterfaceC19693e.a) r6
            okhttp3.e r5 = r6.mo62955a(r5)
            r0.label = r3
            java.lang.Object r6 = coil.util.AbstractC3818b.m16511a(r5, r0)
            if (r6 != r1) goto L72
            return r1
        L72:
            r5 = r6
            okhttp3.a0 r5 = (okhttp3.C19687a0) r5
        L75:
            boolean r6 = r5.m62851B0()
            if (r6 != 0) goto L92
            int r6 = r5.m62863g()
            r0 = 304(0x130, float:4.26E-43)
            if (r6 == r0) goto L92
            okhttp3.b0 r6 = r5.m62859a()
            if (r6 == 0) goto L8c
            coil.util.AbstractC3826j.m16532c(r6)
        L8c:
            coil.network.HttpException r6 = new coil.network.HttpException
            r6.<init>(r5)
            throw r6
        L92:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: coil.fetch.HttpUriFetcher.m16250c(okhttp3.y, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: d */
    public final String m16251d() {
        String strM16450h = this.f12848b.m16450h();
        return strM16450h == null ? this.f12847a : strM16450h;
    }

    /* renamed from: e */
    public final AbstractC19801k m16252e() {
        Object value = this.f12850d.getValue();
        Intrinsics.checkNotNull(value);
        return ((InterfaceC3761a) value).getFileSystem();
    }

    /* renamed from: f */
    public final String m16253f(String str, C19767v c19767v) {
        String strM16538i;
        String string = c19767v != null ? c19767v.toString() : null;
        if ((string == null || StringsKt.startsWith$default(string, MimeType.TEXT, false, 2, (Object) null)) && (strM16538i = AbstractC3826j.m16538i(MimeTypeMap.getSingleton(), str)) != null) {
            return strM16538i;
        }
        if (string != null) {
            return StringsKt.substringBefore$default(string, ';', (String) null, 2, (Object) null);
        }
        return null;
    }

    /* renamed from: g */
    public final boolean m16254g(C19770y c19770y, C19687a0 c19687a0) {
        if (this.f12848b.m16451i().getWriteEnabled()) {
            return !this.f12851e || C3784a.f12906c.m16331c(c19770y, c19687a0);
        }
        return false;
    }

    /* renamed from: h */
    public final C19770y m16255h() {
        C19770y.a aVarM63672f = new C19770y.a().m63678l(this.f12847a).m63672f(this.f12848b.m16452j());
        for (Map.Entry entry : this.f12848b.m16458p().m16473a().entrySet()) {
            Object key = entry.getKey();
            Intrinsics.checkNotNull(key, "null cannot be cast to non-null type java.lang.Class<kotlin.Any>");
            aVarM63672f.m63676j((Class) key, entry.getValue());
        }
        boolean readEnabled = this.f12848b.m16451i().getReadEnabled();
        boolean readEnabled2 = this.f12848b.m16453k().getReadEnabled();
        if (!readEnabled2 && readEnabled) {
            aVarM63672f.m63669c(C19692d.f57767o);
        } else if (!readEnabled2 || readEnabled) {
            if (!readEnabled2 && !readEnabled) {
                aVarM63672f.m63669c(f12846h);
            }
        } else if (this.f12848b.m16451i().getWriteEnabled()) {
            aVarM63672f.m63669c(C19692d.f57766n);
        } else {
            aVarM63672f.m63669c(f12845g);
        }
        return aVarM63672f.m63668b();
    }

    /* renamed from: i */
    public final InterfaceC3761a.c m16256i() {
        InterfaceC3761a interfaceC3761a;
        if (!this.f12848b.m16451i().getReadEnabled() || (interfaceC3761a = (InterfaceC3761a) this.f12850d.getValue()) == null) {
            return null;
        }
        return interfaceC3761a.get(m16251d());
    }

    /* renamed from: j */
    public final AbstractC19689b0 m16257j(C19687a0 c19687a0) {
        AbstractC19689b0 abstractC19689b0M62859a = c19687a0.m62859a();
        if (abstractC19689b0M62859a != null) {
            return abstractC19689b0M62859a;
        }
        throw new IllegalStateException("response body == null");
    }

    /* renamed from: k */
    public final CacheResponse m16258k(InterfaceC3761a.c cVar) throws Throwable {
        CacheResponse cacheResponse;
        try {
            InterfaceC19785g interfaceC19785gM64009d = AbstractC19818x.m64009d(m16252e().mo63892t(cVar.mo16240p()));
            try {
                cacheResponse = new CacheResponse(interfaceC19785gM64009d);
                th = null;
            } catch (Throwable th2) {
                th = th2;
                cacheResponse = null;
            }
            if (interfaceC19785gM64009d != null) {
                try {
                    interfaceC19785gM64009d.close();
                } catch (Throwable th3) {
                    if (th == null) {
                        th = th3;
                    } else {
                        ExceptionsKt.addSuppressed(th, th3);
                    }
                }
            }
            if (th != null) {
                throw th;
            }
            Intrinsics.checkNotNull(cacheResponse);
            return cacheResponse;
        } catch (IOException unused) {
            return null;
        }
    }

    /* renamed from: l */
    public final DataSource m16259l(C19687a0 c19687a0) {
        return c19687a0.m62870t() != null ? DataSource.NETWORK : DataSource.DISK;
    }

    /* renamed from: m */
    public final AbstractC3751o m16260m(InterfaceC3761a.c cVar) {
        return AbstractC3752p.m16171c(cVar.getData(), m16252e(), m16251d(), cVar);
    }

    /* renamed from: n */
    public final AbstractC3751o m16261n(AbstractC19689b0 abstractC19689b0) {
        return AbstractC3752p.m16169a(abstractC19689b0.mo29881j(), this.f12848b.m16449g());
    }

    /* renamed from: o */
    public final InterfaceC3761a.c m16262o(InterfaceC3761a.c cVar, C19770y c19770y, C19687a0 c19687a0, CacheResponse cacheResponse) throws IOException {
        InterfaceC3761a.b bVarMo16234a;
        Unit unit;
        Long lValueOf;
        Unit unit2;
        Throwable th2 = null;
        if (!m16254g(c19770y, c19687a0)) {
            if (cVar != null) {
                AbstractC3826j.m16532c(cVar);
            }
            return null;
        }
        if (cVar != null) {
            bVarMo16234a = cVar.mo16241v1();
        } else {
            InterfaceC3761a interfaceC3761a = (InterfaceC3761a) this.f12850d.getValue();
            bVarMo16234a = interfaceC3761a != null ? interfaceC3761a.mo16234a(m16251d()) : null;
        }
        try {
            if (bVarMo16234a == null) {
                return null;
            }
            try {
                if (c19687a0.m62863g() != 304 || cacheResponse == null) {
                    InterfaceC19783f interfaceC19783fM64008c = AbstractC19818x.m64008c(m16252e().mo16233s(bVarMo16234a.mo16238p(), false));
                    try {
                        new CacheResponse(c19687a0).m16326g(interfaceC19783fM64008c);
                        unit = Unit.INSTANCE;
                        th = null;
                    } catch (Throwable th3) {
                        th = th3;
                        unit = null;
                    }
                    if (interfaceC19783fM64008c != null) {
                        try {
                            interfaceC19783fM64008c.close();
                        } catch (Throwable th4) {
                            if (th == null) {
                                th = th4;
                            } else {
                                ExceptionsKt.addSuppressed(th, th4);
                            }
                        }
                    }
                    if (th != null) {
                        throw th;
                    }
                    Intrinsics.checkNotNull(unit);
                    InterfaceC19783f interfaceC19783fM64008c2 = AbstractC19818x.m64008c(m16252e().mo16233s(bVarMo16234a.getData(), false));
                    try {
                        AbstractC19689b0 abstractC19689b0M62859a = c19687a0.m62859a();
                        Intrinsics.checkNotNull(abstractC19689b0M62859a);
                        lValueOf = Long.valueOf(abstractC19689b0M62859a.mo29881j().mo63800T1(interfaceC19783fM64008c2));
                    } catch (Throwable th5) {
                        th2 = th5;
                        lValueOf = null;
                    }
                    if (interfaceC19783fM64008c2 != null) {
                        try {
                            interfaceC19783fM64008c2.close();
                        } catch (Throwable th6) {
                            if (th2 == null) {
                                th2 = th6;
                            } else {
                                ExceptionsKt.addSuppressed(th2, th6);
                            }
                        }
                    }
                    if (th2 != null) {
                        throw th2;
                    }
                    Intrinsics.checkNotNull(lValueOf);
                } else {
                    C19687a0 c19687a0M62873c = c19687a0.m62852E().m62881k(C3784a.f12906c.m16329a(cacheResponse.m16323d(), c19687a0.m62868n())).m62873c();
                    InterfaceC19783f interfaceC19783fM64008c3 = AbstractC19818x.m64008c(m16252e().mo16233s(bVarMo16234a.mo16238p(), false));
                    try {
                        new CacheResponse(c19687a0M62873c).m16326g(interfaceC19783fM64008c3);
                        unit2 = Unit.INSTANCE;
                    } catch (Throwable th7) {
                        th2 = th7;
                        unit2 = null;
                    }
                    if (interfaceC19783fM64008c3 != null) {
                        try {
                            interfaceC19783fM64008c3.close();
                        } catch (Throwable th8) {
                            if (th2 == null) {
                                th2 = th8;
                            } else {
                                ExceptionsKt.addSuppressed(th2, th8);
                            }
                        }
                    }
                    if (th2 != null) {
                        throw th2;
                    }
                    Intrinsics.checkNotNull(unit2);
                }
                InterfaceC3761a.c cVarMo16239q = bVarMo16234a.mo16239q();
                AbstractC3826j.m16532c(c19687a0);
                return cVarMo16239q;
            } catch (Exception e11) {
                AbstractC3826j.m16530a(bVarMo16234a);
                throw e11;
            }
        } catch (Throwable th9) {
            AbstractC3826j.m16532c(c19687a0);
            throw th9;
        }
    }
}
