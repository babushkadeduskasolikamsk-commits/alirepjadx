package com.aliexpress.aer.webview.data;

import android.content.Context;
import android.net.Uri;
import com.aliexpress.aer.aernetwork.core.C4603d;
import com.aliexpress.aer.core.network.model.request.Configuration;
import com.aliexpress.aer.core.network.model.request.RequestBuilder;
import com.aliexpress.aer.core.network.model.request.parts.Domain;
import com.aliexpress.aer.core.network.model.request.parts.Task;
import com.aliexpress.aer.core.network.shared.interceptors.common.C5206e;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.google.gson.Gson;
import gh.AbstractC14848a;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p369io.ByteStreamsKt;
import kotlin.p369io.CloseableKt;
import kotlinx.coroutines.C18451o;
import kotlinx.coroutines.InterfaceC18443m;
import okhttp3.AbstractC19689b0;
import okhttp3.C19687a0;
import okhttp3.C19690c;
import okhttp3.C19769x;
import okhttp3.C19770y;
import okhttp3.InterfaceC19693e;
import okhttp3.InterfaceC19694f;
import okhttp3.InterfaceC19766u;
import p187eh.C14251a;
import p248go.C14936a;
import ph.AbstractC20196j;

/* loaded from: classes4.dex */
public final class HttpClient {

    /* renamed from: f */
    public static final C7498a f23270f = new C7498a(null);

    /* renamed from: a */
    public final Context f23271a;

    /* renamed from: b */
    public final Gson f23272b;

    /* renamed from: c */
    public final C14936a f23273c;

    /* renamed from: d */
    public final Lazy f23274d;

    /* renamed from: e */
    public final String f23275e;

    /* renamed from: com.aliexpress.aer.webview.data.HttpClient$a */
    public static final class C7498a {
        public /* synthetic */ C7498a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C7498a() {
        }
    }

    /* renamed from: com.aliexpress.aer.webview.data.HttpClient$b */
    public static final class C7499b implements InterfaceC19694f {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC18443m f23276a;

        public C7499b(InterfaceC18443m interfaceC18443m) {
            this.f23276a = interfaceC18443m;
        }

        @Override // okhttp3.InterfaceC19694f
        /* renamed from: a */
        public void mo15947a(InterfaceC19693e call, IOException e11) {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(e11, "e");
            InterfaceC18443m interfaceC18443m = this.f23276a;
            Result.Companion companion = Result.INSTANCE;
            interfaceC18443m.resumeWith(Result.m74317constructorimpl(ResultKt.createFailure(e11)));
        }

        @Override // okhttp3.InterfaceC19694f
        /* renamed from: b */
        public void mo15948b(InterfaceC19693e call, C19687a0 response) {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(response, "response");
            InterfaceC18443m interfaceC18443m = this.f23276a;
            AbstractC19689b0 abstractC19689b0M62859a = response.m62859a();
            interfaceC18443m.resumeWith(Result.m74317constructorimpl(abstractC19689b0M62859a != null ? abstractC19689b0M62859a.m62891a() : null));
        }
    }

    /* renamed from: com.aliexpress.aer.webview.data.HttpClient$c */
    public static final class C7500c extends AbstractC14848a {

        /* renamed from: b */
        public final Task f23277b = AbstractC20196j.m64677b(this);

        /* renamed from: c */
        public final Class f23278c = Unit.class;

        /* renamed from: d */
        public final Configuration f23279d = new C14251a();

        /* renamed from: com.aliexpress.aer.webview.data.HttpClient$c$a */
        public static final class a implements Function1 {

            /* renamed from: a */
            public final /* synthetic */ Uri f23280a;

            /* renamed from: com.aliexpress.aer.webview.data.HttpClient$c$a$a, reason: collision with other inner class name */
            public static final class C23673a implements Function0 {

                /* renamed from: a */
                public final /* synthetic */ Uri f23281a;

                public C23673a(Uri uri) {
                    this.f23281a = uri;
                }

                @Override // kotlin.jvm.functions.Function0
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Domain invoke() {
                    String host = this.f23281a.getHost();
                    if (host == null) {
                        host = "";
                    }
                    return new Domain.Unknown(host);
                }
            }

            public a(Uri uri) {
                this.f23280a = uri;
            }

            /* renamed from: a */
            public final void m28486a(RequestBuilder configure) {
                Intrinsics.checkNotNullParameter(configure, "$this$configure");
                configure.domain(new C23673a(this.f23280a));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m28486a((RequestBuilder) obj);
                return Unit.INSTANCE;
            }
        }

        /* renamed from: com.aliexpress.aer.webview.data.HttpClient$c$b */
        public static final class b implements Function1 {

            /* renamed from: a */
            public final /* synthetic */ Uri f23282a;

            /* renamed from: com.aliexpress.aer.webview.data.HttpClient$c$b$a */
            public static final class a implements Function0 {

                /* renamed from: a */
                public final /* synthetic */ Uri f23283a;

                public a(Uri uri) {
                    this.f23283a = uri;
                }

                @Override // kotlin.jvm.functions.Function0
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke() {
                    String path = this.f23283a.getPath();
                    return path == null ? "" : path;
                }
            }

            public b(Uri uri) {
                this.f23282a = uri;
            }

            /* renamed from: a */
            public final void m28488a(RequestBuilder configure) {
                Intrinsics.checkNotNullParameter(configure, "$this$configure");
                configure.path(new a(this.f23282a));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m28488a((RequestBuilder) obj);
                return Unit.INSTANCE;
            }
        }

        public C7500c(String str) {
            Uri uri = Uri.parse(str);
            m52098a(new a(uri));
            m52098a(new b(uri));
        }

        @Override // com.aliexpress.aer.core.network.model.request.Request
        public Configuration getConfiguration() {
            return this.f23279d;
        }

        @Override // com.aliexpress.aer.core.network.model.request.Request
        public Class getResponseClass() {
            return this.f23278c;
        }

        @Override // com.aliexpress.aer.core.network.model.request.Request
        public Task getTask() {
            return this.f23277b;
        }
    }

    public HttpClient(Context context, Gson gson, C14936a analyticsService) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        this.f23271a = context;
        this.f23272b = gson;
        this.f23273c = analyticsService;
        this.f23274d = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.webview.data.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HttpClient.m28477f(this.f23287a);
            }
        });
        this.f23275e = C5206e.f18077a.m21244d().getSecond() + "-wv";
    }

    /* renamed from: f */
    public static final C19769x m28477f(HttpClient httpClient) {
        C19769x.a aVar = new C19769x.a();
        C4603d.a aVar2 = C4603d.f16735t;
        httpClient.m28478e(aVar, aVar2.m19285h());
        aVar.m63631e(new C19690c(new File(httpClient.f23271a.getCacheDir(), "web_container_cache"), 52428800L));
        aVar.m63635i(aVar2.m19280c());
        return aVar.m63630d();
    }

    /* renamed from: e */
    public final void m28478e(C19769x.a aVar, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            aVar.m63627a((InterfaceC19766u) it.next());
        }
    }

    /* renamed from: g */
    public final void m28479g(File file, InputStream inputStream) {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            ByteStreamsKt.copyTo$default(inputStream, fileOutputStream, 0, 2, null);
            CloseableKt.closeFinally(fileOutputStream, null);
        } finally {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0065, code lost:
    
        if (r10 == r1) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0075, code lost:
    
        if (r10 == r1) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0090, code lost:
    
        if (kotlinx.coroutines.AbstractC18380h.m58946g(r10, r2, r0) == r1) goto L36;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.aliexpress.aer.webview.data.HttpClient] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.io.File, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v7, types: [java.io.Closeable] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m28480h(java.io.File r8, java.lang.String r9, kotlin.coroutines.Continuation r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof com.aliexpress.aer.webview.data.HttpClient$downloadFile$1
            if (r0 == 0) goto L13
            r0 = r10
            com.aliexpress.aer.webview.data.HttpClient$downloadFile$1 r0 = (com.aliexpress.aer.webview.data.HttpClient$downloadFile$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.webview.data.HttpClient$downloadFile$1 r0 = new com.aliexpress.aer.webview.data.HttpClient$downloadFile$1
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L52
            if (r2 == r5) goto L4a
            if (r2 == r4) goto L42
            if (r2 != r3) goto L3a
            java.lang.Object r8 = r0.L$1
            java.io.Closeable r8 = (java.io.Closeable) r8
            java.lang.Object r9 = r0.L$0
            java.io.File r9 = (java.io.File) r9
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L38
            goto L93
        L38:
            r9 = move-exception
            goto L99
        L3a:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L42:
            java.lang.Object r8 = r0.L$0
            java.io.File r8 = (java.io.File) r8
            kotlin.ResultKt.throwOnFailure(r10)
            goto L78
        L4a:
            java.lang.Object r8 = r0.L$0
            java.io.File r8 = (java.io.File) r8
            kotlin.ResultKt.throwOnFailure(r10)
            goto L68
        L52:
            kotlin.ResultKt.throwOnFailure(r10)
            kf.a r10 = p364kf.C17759a.f52695a
            boolean r10 = r10.m57882y0()
            if (r10 != 0) goto L6d
            r0.L$0 = r8
            r0.label = r5
            java.lang.Object r10 = r7.m28481i(r9, r0)
            if (r10 != r1) goto L68
            goto L92
        L68:
            java.io.InputStream r10 = (java.io.InputStream) r10
        L6a:
            r9 = r8
            r8 = r10
            goto L7b
        L6d:
            r0.L$0 = r8
            r0.label = r4
            java.lang.Object r10 = r7.m28482j(r9, r0)
            if (r10 != r1) goto L78
            goto L92
        L78:
            java.io.InputStream r10 = (java.io.InputStream) r10
            goto L6a
        L7b:
            if (r8 == 0) goto L9f
            kotlinx.coroutines.i0 r10 = kotlinx.coroutines.C18527z0.m59437b()     // Catch: java.lang.Throwable -> L38
            com.aliexpress.aer.webview.data.HttpClient$downloadFile$2$1 r2 = new com.aliexpress.aer.webview.data.HttpClient$downloadFile$2$1     // Catch: java.lang.Throwable -> L38
            r2.<init>(r7, r9, r8, r6)     // Catch: java.lang.Throwable -> L38
            r0.L$0 = r9     // Catch: java.lang.Throwable -> L38
            r0.L$1 = r8     // Catch: java.lang.Throwable -> L38
            r0.label = r3     // Catch: java.lang.Throwable -> L38
            java.lang.Object r10 = kotlinx.coroutines.AbstractC18380h.m58946g(r10, r2, r0)     // Catch: java.lang.Throwable -> L38
            if (r10 != r1) goto L93
        L92:
            return r1
        L93:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L38
            kotlin.p369io.CloseableKt.closeFinally(r8, r6)
            return r9
        L99:
            throw r9     // Catch: java.lang.Throwable -> L9a
        L9a:
            r10 = move-exception
            kotlin.p369io.CloseableKt.closeFinally(r8, r9)
            throw r10
        L9f:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r9 = "Required value was null."
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.webview.data.HttpClient.m28480h(java.io.File, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: i */
    public final Object m28481i(String str, Continuation continuation) {
        C18451o c18451o = new C18451o(IntrinsicsKt.intercepted(continuation), 1);
        c18451o.m59156I();
        FirebasePerfOkHttpClient.enqueue(m28483k().mo62955a(new C19770y.a().m63678l(str).m63670d().m63668b()), new C7499b(c18451o));
        Object objM59153B = c18451o.m59153B();
        if (objM59153B == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objM59153B;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m28482j(java.lang.String r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.aliexpress.aer.webview.data.HttpClient$getByteStream2$1
            if (r0 == 0) goto L13
            r0 = r6
            com.aliexpress.aer.webview.data.HttpClient$getByteStream2$1 r0 = (com.aliexpress.aer.webview.data.HttpClient$getByteStream2$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.webview.data.HttpClient$getByteStream2$1 r0 = new com.aliexpress.aer.webview.data.HttpClient$getByteStream2$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)
            goto L48
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            com.aliexpress.aer.webview.data.HttpClient$c r6 = new com.aliexpress.aer.webview.data.HttpClient$c
            r6.<init>(r5)
            oh.d r5 = p461oh.C19668d.f57656a
            zg.a r5 = r5.m62792c()
            r0.label = r3
            java.lang.Object r6 = r5.mo15941b(r6, r0)
            if (r6 != r1) goto L48
            return r1
        L48:
            com.aliexpress.aer.core.network.pojo.Response r6 = (com.aliexpress.aer.core.network.pojo.Response) r6
            com.aliexpress.aer.core.network.pojo.Raw r5 = r6.getRaw()
            okhttp3.a0 r5 = r5.getOkResponse()
            if (r5 == 0) goto L5f
            okhttp3.b0 r5 = r5.m62859a()
            if (r5 == 0) goto L5f
            java.io.InputStream r5 = r5.m62891a()
            return r5
        L5f:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.webview.data.HttpClient.m28482j(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: k */
    public final C19769x m28483k() {
        return (C19769x) this.f23274d.getValue();
    }

    /* renamed from: l */
    public final String m28484l() {
        return this.f23275e;
    }

    /* renamed from: m */
    public final C19687a0 m28485m(C19770y request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return FirebasePerfOkHttpClient.execute(m28483k().mo62955a(request));
    }
}
