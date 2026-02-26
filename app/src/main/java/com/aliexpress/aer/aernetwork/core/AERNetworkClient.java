package com.aliexpress.aer.aernetwork.core;

import ad.InterfaceC0180a;
import android.util.Log;
import b40.AbstractC3287a;
import com.aliexpress.aer.aernetwork.businessresult.AERBusinessResult;
import com.aliexpress.aer.aernetwork.core.compatibility.C4600f;
import com.aliexpress.aer.core.firebase.utils.AbstractC4882b;
import com.aliexpress.aer.core.network.model.request.Configuration;
import com.aliexpress.aer.core.network.model.request.parts.MimeType;
import com.aliexpress.aer.core.network.shared.environment.data.Environment;
import com.aliexpress.aer.core.network.shared.interceptors.old.retry.C5225a;
import com.aliexpress.common.p085io.net.akita.exception.AkException;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.taobao.orange.OConstant;
import gd.InterfaceC14814c;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.C18457p1;
import okhttp3.AbstractC19771z;
import okhttp3.C19687a0;
import okhttp3.C19692d;
import okhttp3.C19729s;
import okhttp3.C19767v;
import okhttp3.C19769x;
import okhttp3.C19770y;
import okhttp3.InterfaceC19693e;
import okhttp3.InterfaceC19694f;
import org.jetbrains.annotations.NotNull;
import p016ah.C0234b;
import p185ed.InterfaceC14221a;
import p216fd.C14468a;
import p364kf.C17759a;
import q40.C20364a;

/* loaded from: classes.dex */
public final class AERNetworkClient {

    /* renamed from: j */
    public static final C4584a f16662j = new C4584a(null);

    /* renamed from: b */
    public InterfaceC14814c f16664b;

    /* renamed from: c */
    public C19769x f16665c;

    /* renamed from: h */
    public Configuration f16670h;

    /* renamed from: a */
    public final Map f16663a = new LinkedHashMap();

    /* renamed from: d */
    public String f16666d = "";

    /* renamed from: e */
    public String f16667e = "";

    /* renamed from: f */
    public String f16668f = "";

    /* renamed from: g */
    public String f16669g = "";

    /* renamed from: i */
    public Protocol f16671i = Protocol.HTTPS;

    @Metadata(m57990d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m57991d2 = {"Lcom/aliexpress/aer/aernetwork/core/AERNetworkClient$AERNetworkClientException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "cause", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "aernetwork_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public static final class AERNetworkClientException extends Exception {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AERNetworkClientException(@NotNull String message, @NotNull Throwable cause) {
            super(message, cause);
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(cause, "cause");
        }
    }

    /* renamed from: com.aliexpress.aer.aernetwork.core.AERNetworkClient$a */
    public static final class C4584a {
        public /* synthetic */ C4584a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C4584a() {
        }
    }

    /* renamed from: com.aliexpress.aer.aernetwork.core.AERNetworkClient$b */
    public /* synthetic */ class C4585b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f16672a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f16673b;

        static {
            int[] iArr = new int[CachePolicy.values().length];
            try {
                iArr[CachePolicy.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CachePolicy.CACHE_OR_LOAD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CachePolicy.CACHE_OR_FAIL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CachePolicy.IGNORE_CACHE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f16672a = iArr;
            int[] iArr2 = new int[Environment.values().length];
            try {
                iArr2[Environment.PROD.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[Environment.DEV.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[Environment.STG.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            f16673b = iArr2;
        }
    }

    /* renamed from: com.aliexpress.aer.aernetwork.core.AERNetworkClient$c */
    public static final class C4586c implements InterfaceC19694f {

        /* renamed from: b */
        public final /* synthetic */ InterfaceC4604e f16675b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC19694f f16676c;

        public C4586c(InterfaceC4604e interfaceC4604e, InterfaceC19694f interfaceC19694f) {
            this.f16675b = interfaceC4604e;
            this.f16676c = interfaceC19694f;
        }

        @Override // okhttp3.InterfaceC19694f
        /* renamed from: a */
        public void mo15947a(InterfaceC19693e call, IOException e11) {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(e11, "e");
            try {
                AERNetworkClient.this.f16663a.remove(this.f16675b.getKey());
                if (!call.mo62954t()) {
                    AERNetworkClient.this.m19208k("Request to " + call.mo62953b().m63666l() + " failed", e11);
                    AERNetworkClient.this.m19207j().mo15857b(this.f16675b, e11);
                }
            } catch (Throwable th2) {
                try {
                    throw th2;
                } finally {
                    InterfaceC19694f interfaceC19694f = this.f16676c;
                    if (interfaceC19694f != null) {
                        interfaceC19694f.mo15947a(call, e11);
                    }
                }
            }
        }

        @Override // okhttp3.InterfaceC19694f
        /* renamed from: b */
        public void mo15948b(InterfaceC19693e call, C19687a0 response) {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(response, "response");
            try {
                AERNetworkClient.this.f16663a.remove(this.f16675b.getKey());
                if (!call.mo62954t()) {
                    AERNetworkClient.this.m19207j().mo15856a(this.f16675b, response);
                }
            } catch (Throwable th2) {
                try {
                    throw th2;
                } finally {
                    InterfaceC19694f interfaceC19694f = this.f16676c;
                    if (interfaceC19694f != null) {
                        interfaceC19694f.mo15948b(call, response);
                    }
                }
            }
        }
    }

    /* renamed from: com.aliexpress.aer.aernetwork.core.AERNetworkClient$d */
    public static final class C4587d implements InterfaceC14221a {

        /* renamed from: a */
        public final /* synthetic */ Continuation f16677a;

        public C4587d(Continuation continuation) {
            this.f16677a = continuation;
        }

        @Override // p185ed.InterfaceC14221a
        /* renamed from: a */
        public void mo17466a(AERBusinessResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            if (result.isSuccessful()) {
                this.f16677a.resumeWith(Result.m74317constructorimpl(result));
                return;
            }
            if (result.getException() != null) {
                Continuation continuation = this.f16677a;
                Exception exception = result.getException();
                Intrinsics.checkNotNullExpressionValue(exception, "getException(...)");
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m74317constructorimpl(ResultKt.createFailure(exception)));
                return;
            }
            if (result.getData() != null && (result.getData() instanceof AkException)) {
                Continuation continuation2 = this.f16677a;
                Object data = result.getData();
                Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.aliexpress.common.io.net.akita.exception.AkException");
                Result.Companion companion2 = Result.INSTANCE;
                continuation2.resumeWith(Result.m74317constructorimpl(ResultKt.createFailure((AkException) data)));
                return;
            }
            Continuation continuation3 = this.f16677a;
            Result.Companion companion3 = Result.INSTANCE;
            continuation3.resumeWith(Result.m74317constructorimpl(ResultKt.createFailure(new NullPointerException(this + " isSuccessful=" + result.isSuccessful() + ", exception=" + result.getException()))));
        }
    }

    /* renamed from: com.aliexpress.aer.aernetwork.core.AERNetworkClient$e */
    /* loaded from: classes4.dex */
    public static final class C4588e implements InterfaceC14221a {

        /* renamed from: a */
        public final /* synthetic */ Continuation f16678a;

        public C4588e(Continuation continuation) {
            this.f16678a = continuation;
        }

        @Override // p185ed.InterfaceC14221a
        /* renamed from: a */
        public void mo17466a(AERBusinessResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            if (result.isSuccessful()) {
                this.f16678a.resumeWith(Result.m74317constructorimpl(result));
                return;
            }
            if (result.getException() != null) {
                Continuation continuation = this.f16678a;
                Exception exception = result.getException();
                Intrinsics.checkNotNullExpressionValue(exception, "getException(...)");
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m74317constructorimpl(ResultKt.createFailure(exception)));
                return;
            }
            if (result.getData() != null && (result.getData() instanceof AkException)) {
                Continuation continuation2 = this.f16678a;
                Object data = result.getData();
                Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.aliexpress.common.io.net.akita.exception.AkException");
                Result.Companion companion2 = Result.INSTANCE;
                continuation2.resumeWith(Result.m74317constructorimpl(ResultKt.createFailure((AkException) data)));
                return;
            }
            Continuation continuation3 = this.f16678a;
            Result.Companion companion3 = Result.INSTANCE;
            continuation3.resumeWith(Result.m74317constructorimpl(ResultKt.createFailure(new NullPointerException(this + " isSuccessful=" + result.isSuccessful() + ", exception=" + result.getException()))));
        }
    }

    /* renamed from: C */
    public static /* synthetic */ Object m19192C(AERNetworkClient aERNetworkClient, InterfaceC0180a interfaceC0180a, AbstractC19771z abstractC19771z, boolean z11, Continuation continuation, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z11 = true;
        }
        return aERNetworkClient.m19200A(interfaceC0180a, abstractC19771z, z11, continuation);
    }

    /* renamed from: D */
    public static /* synthetic */ Object m19193D(AERNetworkClient aERNetworkClient, InterfaceC0180a interfaceC0180a, boolean z11, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = true;
        }
        return aERNetworkClient.m19201B(interfaceC0180a, z11, continuation);
    }

    /* renamed from: e */
    public static /* synthetic */ InterfaceC19694f m19196e(AERNetworkClient aERNetworkClient, InterfaceC4604e interfaceC4604e, InterfaceC19694f interfaceC19694f, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            interfaceC19694f = null;
        }
        return aERNetworkClient.m19203d(interfaceC4604e, interfaceC19694f);
    }

    /* renamed from: h */
    public static /* synthetic */ String m19197h(AERNetworkClient aERNetworkClient, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        return aERNetworkClient.m19205g(z11);
    }

    /* renamed from: p */
    public static /* synthetic */ void m19198p(AERNetworkClient aERNetworkClient, InterfaceC4604e interfaceC4604e, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = true;
        }
        aERNetworkClient.m19212o(interfaceC4604e, z11);
    }

    /* renamed from: r */
    public static /* synthetic */ void m19199r(AERNetworkClient aERNetworkClient, InterfaceC4604e interfaceC4604e, AbstractC19771z abstractC19771z, InterfaceC19694f interfaceC19694f, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            interfaceC19694f = null;
        }
        aERNetworkClient.m19213q(interfaceC4604e, abstractC19771z, interfaceC19694f);
    }

    /* renamed from: A */
    public final Object m19200A(InterfaceC0180a interfaceC0180a, AbstractC19771z abstractC19771z, boolean z11, Continuation continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        interfaceC0180a.setCallback(new C4588e(safeContinuation));
        m19211n(interfaceC0180a, abstractC19771z, z11);
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    /* renamed from: B */
    public final Object m19201B(InterfaceC0180a interfaceC0180a, boolean z11, Continuation continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        interfaceC0180a.setCallback(new C4587d(safeContinuation));
        m19212o(interfaceC0180a, z11);
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    /* renamed from: c */
    public final void m19202c(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        InterfaceC19693e interfaceC19693e = (InterfaceC19693e) this.f16663a.remove(key);
        if (interfaceC19693e != null) {
            interfaceC19693e.cancel();
        }
    }

    /* renamed from: d */
    public final InterfaceC19694f m19203d(InterfaceC4604e interfaceC4604e, InterfaceC19694f interfaceC19694f) {
        return new C4586c(interfaceC4604e, interfaceC19694f);
    }

    /* renamed from: f */
    public final Configuration m19204f() {
        Configuration configuration = this.f16670h;
        if (configuration != null) {
            return configuration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("compatibilityConfiguration");
        return null;
    }

    /* renamed from: g */
    public final String m19205g(boolean z11) {
        Environment environmentM769b = C0234b.f584a.m769b();
        if (z11 && environmentM769b == Environment.PROD) {
            environmentM769b = Environment.DEV;
        }
        int i11 = C4585b.f16673b[environmentM769b.ordinal()];
        if (i11 == 1) {
            return this.f16666d;
        }
        if (i11 == 2) {
            return this.f16667e;
        }
        if (i11 == 3) {
            return this.f16669g;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: i */
    public final C19769x m19206i() {
        C19769x c19769x = this.f16665c;
        if (c19769x != null) {
            return c19769x;
        }
        Intrinsics.throwUninitializedPropertyAccessException("httpClient");
        return null;
    }

    /* renamed from: j */
    public final InterfaceC14814c m19207j() {
        InterfaceC14814c interfaceC14814c = this.f16664b;
        if (interfaceC14814c != null) {
            return interfaceC14814c;
        }
        Intrinsics.throwUninitializedPropertyAccessException("resultProcessor");
        return null;
    }

    /* renamed from: k */
    public final void m19208k(String str, Throwable th2) {
        Log.e("AERNetworkClient", str, th2);
        AbstractC4882b.m20318f(AbstractC3287a.m14929a(C20364a.f59966a), new AERNetworkClientException(str, th2), null, 2, null);
    }

    /* renamed from: l */
    public final void m19209l(InterfaceC4604e interfaceC4604e, AbstractC19771z abstractC19771z) {
        m19202c(interfaceC4604e.getKey());
        this.f16663a.put(interfaceC4604e.getKey(), C4603d.f16735t.m19293p().mo15940a(new C4600f(m19204f(), m19206i().m63602z(), m19206i().m63598v(), m19206i().m63584N(), m19210m(interfaceC4604e.getUrl()), interfaceC4604e, abstractC19771z, interfaceC4604e instanceof InterfaceC0180a ? ((InterfaceC0180a) interfaceC4604e).getResponseClass() : Unit.class), m19196e(this, interfaceC4604e, null, 2, null)));
    }

    /* renamed from: m */
    public final String m19210m(String str) {
        String strM19197h = m19197h(this, false, 1, null);
        if (StringsKt.startsWith$default(str, OConstant.HTTP, false, 2, (Object) null)) {
            return str;
        }
        if (StringsKt.startsWith$default(strM19197h, OConstant.HTTP, false, 2, (Object) null)) {
            return strM19197h + str;
        }
        return this.f16671i.getProtocolName() + "://" + strM19197h + str;
    }

    /* renamed from: n */
    public final void m19211n(InterfaceC4604e request, AbstractC19771z abstractC19771z, boolean z11) {
        Intrinsics.checkNotNullParameter(request, "request");
        if (C17759a.m57858o0() && z11) {
            m19209l(request, abstractC19771z);
        } else {
            m19199r(this, request, abstractC19771z, null, 4, null);
        }
    }

    /* renamed from: o */
    public final void m19212o(InterfaceC4604e request, boolean z11) {
        String strM50933a;
        Intrinsics.checkNotNullParameter(request, "request");
        AbstractC19771z abstractC19771zM63684b = null;
        if (C17759a.m57858o0() && z11) {
            m19209l(request, null);
            return;
        }
        Object body = request.getBody();
        if (body != null && (strM50933a = C14468a.f42813a.m50933a(body)) != null) {
            abstractC19771zM63684b = AbstractC19771z.Companion.m63684b(strM50933a, C19767v.f58299g.m63553b(MimeType.JSON));
        }
        m19199r(this, request, abstractC19771zM63684b, null, 4, null);
    }

    /* renamed from: q */
    public final void m19213q(InterfaceC4604e request, AbstractC19771z abstractC19771z, InterfaceC19694f interfaceC19694f) {
        Intrinsics.checkNotNullParameter(request, "request");
        m19202c(request.getKey());
        String strM19210m = m19210m(request.getUrl());
        if (request.getHeaders().containsKey("x-aer-abid-force")) {
            AbstractC18431j.m59116d(C18457p1.f53675a, null, null, new AERNetworkClient$requestImpl$1(request, null), 3, null);
        }
        C19770y.a aVarM63672f = new C19770y.a().m63678l(strM19210m).m63673g(request.getMethod().name(), abstractC19771z).m63672f(C19729s.f58158b.m63287g(request.getHeaders()));
        int i11 = C4585b.f16672a[request.getCachePolicy().ordinal()];
        if (i11 == 1) {
            Unit unit = Unit.INSTANCE;
        } else if (i11 == 2) {
            aVarM63672f.m63669c(new C19692d.a().m62945c(12, TimeUnit.HOURS).m62943a());
        } else if (i11 == 3) {
            aVarM63672f.m63669c(C19692d.f57767o);
        } else {
            if (i11 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            aVarM63672f.m63669c(C19692d.f57766n);
        }
        this.f16663a.put(request.getKey(), m19206i().mo62955a(aVarM63672f.m63676j(C5225a.class, request.getRetryPolicy()).m63668b()));
        try {
            InterfaceC19693e interfaceC19693e = (InterfaceC19693e) this.f16663a.get(request.getKey());
            if (interfaceC19693e != null) {
                FirebasePerfOkHttpClient.enqueue(interfaceC19693e, m19203d(request, interfaceC19694f));
            }
        } catch (Exception e11) {
            String message = e11.getMessage();
            if (message == null) {
                message = "";
            }
            m19208k(message, e11);
        }
    }

    /* renamed from: s */
    public final void m19214s(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f16666d = str;
    }

    /* renamed from: t */
    public final void m19215t(Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "<set-?>");
        this.f16670h = configuration;
    }

    /* renamed from: u */
    public final void m19216u(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f16667e = str;
    }

    /* renamed from: v */
    public final void m19217v(C19769x c19769x) {
        Intrinsics.checkNotNullParameter(c19769x, "<set-?>");
        this.f16665c = c19769x;
    }

    /* renamed from: w */
    public final void m19218w(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f16668f = str;
    }

    /* renamed from: x */
    public final void m19219x(Protocol protocol) {
        Intrinsics.checkNotNullParameter(protocol, "<set-?>");
        this.f16671i = protocol;
    }

    /* renamed from: y */
    public final void m19220y(InterfaceC14814c interfaceC14814c) {
        Intrinsics.checkNotNullParameter(interfaceC14814c, "<set-?>");
        this.f16664b = interfaceC14814c;
    }

    /* renamed from: z */
    public final void m19221z(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f16669g = str;
    }
}
