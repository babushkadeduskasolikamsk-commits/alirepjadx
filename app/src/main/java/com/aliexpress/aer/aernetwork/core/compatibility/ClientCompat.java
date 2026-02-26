package com.aliexpress.aer.aernetwork.core.compatibility;

import ad.InterfaceC0180a;
import android.os.Handler;
import android.os.Looper;
import b40.AbstractC3287a;
import com.aliexpress.aer.aernetwork.businessresult.AERBusinessResult;
import com.aliexpress.aer.aernetwork.core.AERNetworkClient;
import com.aliexpress.aer.aernetwork.core.InterfaceC4604e;
import com.aliexpress.aer.core.firebase.utils.AbstractC4882b;
import com.aliexpress.aer.core.network.model.request.Request;
import com.aliexpress.aer.core.network.pojo.Response;
import com.aliexpress.aer.core.network.pojo.ResponseFactory;
import com.aliexpress.common.p085io.net.akita.exception.AkInvokeException;
import java.io.IOException;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import okhttp3.AbstractC19771z;
import okhttp3.C19687a0;
import okhttp3.InterfaceC19693e;
import okhttp3.InterfaceC19694f;
import org.jetbrains.annotations.NotNull;
import p185ed.InterfaceC14221a;
import p519qh.AbstractC20479b;
import p815zg.InterfaceC23407a;
import q40.C20364a;

/* loaded from: classes.dex */
public final class ClientCompat {

    /* renamed from: c */
    public static final C4592a f16679c = new C4592a(null);

    /* renamed from: d */
    public static final long f16680d;

    /* renamed from: a */
    public final InterfaceC23407a f16681a;

    /* renamed from: b */
    public final AERNetworkClient f16682b;

    @Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/aliexpress/aer/aernetwork/core/compatibility/ClientCompat$ClientCompatRequestTimeOutException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "<init>", "(Ljava/lang/String;)V", "aernetwork_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public static final class ClientCompatRequestTimeOutException extends Exception {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ClientCompatRequestTimeOutException(@NotNull String message) {
            super(message);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    @Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/aliexpress/aer/aernetwork/core/compatibility/ClientCompat$ResumedFromFinalizerException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "<init>", "(Ljava/lang/String;)V", "aernetwork_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public static final class ResumedFromFinalizerException extends Exception {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ResumedFromFinalizerException(@NotNull String message) {
            super(message);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    /* renamed from: com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat$a */
    public static final class C4592a {
        public /* synthetic */ C4592a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C4592a() {
        }
    }

    /* renamed from: com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat$b */
    /* loaded from: classes4.dex */
    public static final class C4593b implements InterfaceC14221a {

        /* renamed from: a */
        public final Continuation f16683a;

        /* renamed from: b */
        public final Class f16684b;

        public C4593b(Continuation continuation, Class responseClass) {
            Intrinsics.checkNotNullParameter(continuation, "continuation");
            Intrinsics.checkNotNullParameter(responseClass, "responseClass");
            this.f16683a = continuation;
            this.f16684b = responseClass;
        }

        @Override // p185ed.InterfaceC14221a
        /* renamed from: a */
        public void mo17466a(AERBusinessResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            Continuation continuation = this.f16683a;
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m74317constructorimpl(m19233b(result)));
        }

        /* renamed from: b */
        public final Response m19233b(AERBusinessResult aERBusinessResult) {
            int responseCode = aERBusinessResult.getResponseCode();
            Map<String, String> responseHeaders = aERBusinessResult.getResponseHeaders();
            if (responseHeaders == null) {
                responseHeaders = MapsKt.emptyMap();
            }
            Map<String, String> map = responseHeaders;
            int i11 = aERBusinessResult.mResultCode;
            if (i11 != 0) {
                if (i11 != 1) {
                    return i11 != 2 ? ResponseFactory.INSTANCE.unexpectedResult(responseCode, (String) null) : ResponseFactory.INSTANCE.cancelled();
                }
                Object data = aERBusinessResult.getData();
                return data instanceof AkInvokeException ? ((AkInvokeException) data).code == 1004 ? ResponseFactory.INSTANCE.deserializationError(responseCode, map, aERBusinessResult.getRawData(), aERBusinessResult.getOkResponse()) : ResponseFactory.INSTANCE.somethingWentWrong((Throwable) data) : ResponseFactory.INSTANCE.notSuccessful(responseCode, map, aERBusinessResult.getRawData(), aERBusinessResult.getOkResponse());
            }
            Object data2 = aERBusinessResult.getData();
            if (data2 == null) {
                return ResponseFactory.INSTANCE.successNoData(responseCode, map, aERBusinessResult.getRawData(), aERBusinessResult.getOkResponse());
            }
            if (this.f16684b.isAssignableFrom(data2.getClass())) {
                return ResponseFactory.INSTANCE.successWithData(responseCode, map, data2, aERBusinessResult.getRawData(), aERBusinessResult.getOkResponse());
            }
            return ResponseFactory.INSTANCE.somethingWentWrong(new IllegalStateException("expected " + this.f16684b.getName() + ", got " + data2.getClass().getName()));
        }
    }

    /* renamed from: com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat$c */
    /* loaded from: classes4.dex */
    public final class C4594c implements InterfaceC19694f {

        /* renamed from: a */
        public final Continuation f16685a;

        /* renamed from: b */
        public final /* synthetic */ ClientCompat f16686b;

        /* renamed from: com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat$c$a */
        public static final class a implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ ClientCompat f16687a;

            /* renamed from: c */
            public final /* synthetic */ InterfaceC19693e f16689c;

            /* renamed from: d */
            public final /* synthetic */ C4594c f16690d;

            /* renamed from: e */
            public final /* synthetic */ IOException f16691e;

            public a(InterfaceC19693e interfaceC19693e, ClientCompat clientCompat, C4594c c4594c, IOException iOException) {
                this.f16689c = interfaceC19693e;
                this.f16690d = c4594c;
                this.f16691e = iOException;
                this.f16687a = clientCompat;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Object objM74317constructorimpl;
                C4594c c4594c = C4594c.this;
                InterfaceC19693e interfaceC19693e = this.f16689c;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    if (interfaceC19693e.mo62954t()) {
                        c4594c.f16685a.resumeWith(Result.m74317constructorimpl(ResponseFactory.INSTANCE.cancelled()));
                    } else {
                        this.f16690d.f16685a.resumeWith(Result.m74317constructorimpl(ResponseFactory.INSTANCE.somethingWentWrong(this.f16691e)));
                    }
                    objM74317constructorimpl = Result.m74317constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
                }
                InterfaceC19693e interfaceC19693e2 = this.f16689c;
                ClientCompat clientCompat = this.f16687a;
                if (Result.m74324isSuccessimpl(objM74317constructorimpl)) {
                    clientCompat.m19226e(new ResumedFromFinalizerException("Called resumed from finalizer for " + interfaceC19693e2.mo62953b().m63666l() + " (cancelled = " + interfaceC19693e2.mo62954t() + ")"));
                }
            }
        }

        /* renamed from: com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat$c$b */
        public static final class b implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ ClientCompat f16692a;

            /* renamed from: c */
            public final /* synthetic */ InterfaceC19693e f16694c;

            /* renamed from: d */
            public final /* synthetic */ C4594c f16695d;

            /* renamed from: e */
            public final /* synthetic */ C19687a0 f16696e;

            public b(InterfaceC19693e interfaceC19693e, ClientCompat clientCompat, C4594c c4594c, C19687a0 c19687a0) {
                this.f16694c = interfaceC19693e;
                this.f16695d = c4594c;
                this.f16696e = c19687a0;
                this.f16692a = clientCompat;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Object objM74317constructorimpl;
                C4594c c4594c = C4594c.this;
                InterfaceC19693e interfaceC19693e = this.f16694c;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    if (interfaceC19693e.mo62954t()) {
                        c4594c.f16685a.resumeWith(Result.m74317constructorimpl(ResponseFactory.INSTANCE.cancelled()));
                    } else {
                        this.f16695d.f16685a.resumeWith(Result.m74317constructorimpl(ResponseFactory.INSTANCE.successNoData(this.f16696e, null)));
                    }
                    objM74317constructorimpl = Result.m74317constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
                }
                InterfaceC19693e interfaceC19693e2 = this.f16694c;
                ClientCompat clientCompat = this.f16692a;
                if (Result.m74324isSuccessimpl(objM74317constructorimpl)) {
                    clientCompat.m19226e(new ResumedFromFinalizerException("Called resumed from finalizer for " + interfaceC19693e2.mo62953b().m63666l() + " (cancelled = " + interfaceC19693e2.mo62954t() + ")"));
                }
            }
        }

        public C4594c(ClientCompat clientCompat, Continuation continuation) {
            Intrinsics.checkNotNullParameter(continuation, "continuation");
            this.f16686b = clientCompat;
            this.f16685a = continuation;
        }

        @Override // okhttp3.InterfaceC19694f
        /* renamed from: a */
        public void mo15947a(InterfaceC19693e call, IOException e11) {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(e11, "e");
            new Handler(Looper.getMainLooper()).post(new a(call, this.f16686b, this, e11));
        }

        @Override // okhttp3.InterfaceC19694f
        /* renamed from: b */
        public void mo15948b(InterfaceC19693e call, C19687a0 response) {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(response, "response");
            new Handler(Looper.getMainLooper()).post(new b(call, this.f16686b, this, response));
        }
    }

    static {
        Duration.Companion companion = Duration.INSTANCE;
        f16680d = DurationKt.toDuration(2.5d, DurationUnit.MINUTES);
    }

    public ClientCompat(InterfaceC23407a newClient, AERNetworkClient oldClient) {
        Intrinsics.checkNotNullParameter(newClient, "newClient");
        Intrinsics.checkNotNullParameter(oldClient, "oldClient");
        this.f16681a = newClient;
        this.f16682b = oldClient;
    }

    /* renamed from: e */
    public final void m19226e(Exception exc) {
        exc.getMessage();
        AbstractC4882b.m20318f(AbstractC3287a.m14929a(C20364a.f59966a), exc, null, 2, null);
    }

    /* renamed from: f */
    public final Object m19227f(AERNetworkClient aERNetworkClient, Request request, Continuation continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        aERNetworkClient.m19213q(new C4598d(request, new C4593b(safeContinuation, request.getResponseClass())), AbstractC20479b.m65478f(this.f16681a, request.getTask()), new C4594c(this, safeContinuation));
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m19228g(com.aliexpress.aer.core.network.model.request.Request r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat$request$1
            if (r0 == 0) goto L13
            r0 = r8
            com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat$request$1 r0 = (com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat$request$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat$request$1 r0 = new com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat$request$1
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r7 = r0.L$0
            com.aliexpress.aer.core.network.model.request.Request r7 = (com.aliexpress.aer.core.network.model.request.Request) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L4b
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L35:
            kotlin.ResultKt.throwOnFailure(r8)
            long r4 = com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat.f16680d
            com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat$request$2 r8 = new com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat$request$2
            r2 = 0
            r8.<init>(r6, r7, r2)
            r0.L$0 = r7
            r0.label = r3
            java.lang.Object r8 = kotlinx.coroutines.TimeoutKt.m58311f(r4, r8, r0)
            if (r8 != r1) goto L4b
            return r1
        L4b:
            com.aliexpress.aer.core.network.pojo.Response r8 = (com.aliexpress.aer.core.network.pojo.Response) r8
            if (r8 != 0) goto L78
            com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat$ClientCompatRequestTimeOutException r8 = new com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat$ClientCompatRequestTimeOutException
            java.lang.String r7 = p519qh.AbstractC20482e.m65485b(r7)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Request to "
            r0.append(r1)
            r0.append(r7)
            java.lang.String r7 = " timed out"
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            r8.<init>(r7)
            r6.m19226e(r8)
            com.aliexpress.aer.core.network.pojo.ResponseFactory r7 = com.aliexpress.aer.core.network.pojo.ResponseFactory.INSTANCE
            com.aliexpress.aer.core.network.pojo.Response r7 = r7.somethingWentWrong(r8)
            return r7
        L78:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat.m19228g(com.aliexpress.aer.core.network.model.request.Request, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: h */
    public final void m19229h(InterfaceC4604e request) {
        Intrinsics.checkNotNullParameter(request, "request");
        this.f16682b.m19212o(request, false);
    }

    /* renamed from: i */
    public final void m19230i(InterfaceC4604e request, AbstractC19771z abstractC19771z) {
        Intrinsics.checkNotNullParameter(request, "request");
        this.f16682b.m19211n(request, abstractC19771z, false);
    }

    /* renamed from: j */
    public final Object m19231j(InterfaceC0180a interfaceC0180a, Continuation continuation) {
        return this.f16682b.m19201B(interfaceC0180a, false, continuation);
    }

    /* renamed from: k */
    public final Object m19232k(InterfaceC0180a interfaceC0180a, AbstractC19771z abstractC19771z, Continuation continuation) {
        return this.f16682b.m19200A(interfaceC0180a, abstractC19771z, false, continuation);
    }
}
