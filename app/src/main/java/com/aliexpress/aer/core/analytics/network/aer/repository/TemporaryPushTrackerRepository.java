package com.aliexpress.aer.core.analytics.network.aer.repository;

import androidx.annotation.Keep;
import com.aliexpress.aer.aernetwork.core.compatibility.C4597c;
import com.aliexpress.aer.core.analytics.aer.InterfaceC4738l;
import com.aliexpress.aer.core.analytics.aer.repository.InterfaceC4754a;
import com.aliexpress.aer.core.network.model.request.Configuration;
import com.aliexpress.aer.core.network.model.request.RequestBuilder;
import com.aliexpress.aer.core.network.model.request.parts.Domain;
import com.aliexpress.aer.core.network.model.request.parts.Options;
import com.aliexpress.aer.core.network.model.request.parts.Task;
import gh.AbstractC14848a;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p555rh.C20819c;
import p815zg.InterfaceC23407a;
import pe.C20169f;
import ph.AbstractC20196j;

/* loaded from: classes4.dex */
public final class TemporaryPushTrackerRepository implements InterfaceC4754a {

    /* renamed from: c */
    public static final C4807a f17239c = new C4807a(null);

    /* renamed from: a */
    public final InterfaceC23407a f17240a;

    /* renamed from: b */
    public final InterfaceC4738l f17241b;

    @Keep
    @Metadata(m57990d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0083\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\b¨\u0006\u0017"}, m57991d2 = {"Lcom/aliexpress/aer/core/analytics/network/aer/repository/TemporaryPushTrackerRepository$TemporaryTrackerRequestBody;", "", "", "Lpe/f;", "events", "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lcom/aliexpress/aer/core/analytics/network/aer/repository/TemporaryPushTrackerRepository$TemporaryTrackerRequestBody;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getEvents", "network_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class TemporaryTrackerRequestBody {

        @NotNull
        private final List<C20169f> events;

        public TemporaryTrackerRequestBody(@NotNull List<C20169f> events) {
            Intrinsics.checkNotNullParameter(events, "events");
            this.events = events;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ TemporaryTrackerRequestBody copy$default(TemporaryTrackerRequestBody temporaryTrackerRequestBody, List list, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                list = temporaryTrackerRequestBody.events;
            }
            return temporaryTrackerRequestBody.copy(list);
        }

        @NotNull
        public final List<C20169f> component1() {
            return this.events;
        }

        @NotNull
        public final TemporaryTrackerRequestBody copy(@NotNull List<C20169f> events) {
            Intrinsics.checkNotNullParameter(events, "events");
            return new TemporaryTrackerRequestBody(events);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TemporaryTrackerRequestBody) && Intrinsics.areEqual(this.events, ((TemporaryTrackerRequestBody) other).events);
        }

        @NotNull
        public final List<C20169f> getEvents() {
            return this.events;
        }

        public int hashCode() {
            return this.events.hashCode();
        }

        @NotNull
        public String toString() {
            return "TemporaryTrackerRequestBody(events=" + this.events + ")";
        }
    }

    /* renamed from: com.aliexpress.aer.core.analytics.network.aer.repository.TemporaryPushTrackerRepository$a */
    public static final class C4807a {
        public /* synthetic */ C4807a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C4807a() {
        }
    }

    /* renamed from: com.aliexpress.aer.core.analytics.network.aer.repository.TemporaryPushTrackerRepository$b */
    public static final class C4808b extends AbstractC14848a {

        /* renamed from: b */
        public final Task.Post f17242b;

        /* renamed from: c */
        public final Class f17243c;

        /* renamed from: d */
        public final Configuration f17244d;

        /* renamed from: com.aliexpress.aer.core.analytics.network.aer.repository.TemporaryPushTrackerRepository$b$a */
        public static final class a implements Function1 {

            /* renamed from: com.aliexpress.aer.core.analytics.network.aer.repository.TemporaryPushTrackerRepository$b$a$a, reason: collision with other inner class name */
            public static final class C23545a implements Function0 {
                @Override // kotlin.jvm.functions.Function0
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Domain invoke() {
                    return Domain.Tracker.INSTANCE;
                }
            }

            /* renamed from: a */
            public final void m20049a(RequestBuilder configure) {
                Intrinsics.checkNotNullParameter(configure, "$this$configure");
                configure.domain(new C23545a());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m20049a((RequestBuilder) obj);
                return Unit.INSTANCE;
            }
        }

        /* renamed from: com.aliexpress.aer.core.analytics.network.aer.repository.TemporaryPushTrackerRepository$b$b */
        public static final class b implements Function1 {

            /* renamed from: com.aliexpress.aer.core.analytics.network.aer.repository.TemporaryPushTrackerRepository$b$b$a */
            public static final class a implements Function1 {

                /* renamed from: a */
                public final /* synthetic */ RequestBuilder f17245a;

                public a(RequestBuilder requestBuilder) {
                    this.f17245a = requestBuilder;
                }

                /* renamed from: a */
                public final void m20052a(C20819c options) {
                    Intrinsics.checkNotNullParameter(options, "$this$options");
                    this.f17245a.getOptionsStorage().m66669b(Options.UNIQUE);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m20052a((C20819c) obj);
                    return Unit.INSTANCE;
                }
            }

            /* renamed from: a */
            public final void m20051a(RequestBuilder configure) {
                Intrinsics.checkNotNullParameter(configure, "$this$configure");
                configure.options(new a(configure));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m20051a((RequestBuilder) obj);
                return Unit.INSTANCE;
            }
        }

        /* renamed from: com.aliexpress.aer.core.analytics.network.aer.repository.TemporaryPushTrackerRepository$b$c */
        public static final class c implements Function1 {

            /* renamed from: com.aliexpress.aer.core.analytics.network.aer.repository.TemporaryPushTrackerRepository$b$c$a */
            public static final class a implements Function0 {
                @Override // kotlin.jvm.functions.Function0
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke() {
                    return "/v2/collect/mobile/push";
                }
            }

            /* renamed from: a */
            public final void m20053a(RequestBuilder configure) {
                Intrinsics.checkNotNullParameter(configure, "$this$configure");
                configure.path(new a());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m20053a((RequestBuilder) obj);
                return Unit.INSTANCE;
            }
        }

        public C4808b(TemporaryTrackerRequestBody data) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.f17242b = AbstractC20196j.m64681f(this, data);
            this.f17243c = Unit.class;
            this.f17244d = C4597c.f16697a;
            m52098a(new c());
            m52098a(new a());
            m52098a(new b());
        }

        @Override // com.aliexpress.aer.core.network.model.request.Request
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Task.Post getTask() {
            return this.f17242b;
        }

        @Override // com.aliexpress.aer.core.network.model.request.Request
        public Configuration getConfiguration() {
            return this.f17244d;
        }

        @Override // com.aliexpress.aer.core.network.model.request.Request
        public Class getResponseClass() {
            return this.f17243c;
        }
    }

    public TemporaryPushTrackerRepository(InterfaceC23407a client, InterfaceC4738l logger) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.f17240a = client;
        this.f17241b = logger;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0061, code lost:
    
        if (mo19880b(r13, r0) == r1) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x008b, code lost:
    
        if (kotlinx.coroutines.DelayKt.m58190b(r5, r0) == r1) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x008d, code lost:
    
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0055 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x008b -> B:13:0x0033). Please report as a decompilation issue!!! */
    @Override // com.aliexpress.aer.core.analytics.aer.repository.InterfaceC4754a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo19879a(java.util.List r12, int r13, kotlin.coroutines.Continuation r14) {
        /*
            r11 = this;
            boolean r0 = r14 instanceof com.aliexpress.aer.core.analytics.network.aer.repository.TemporaryPushTrackerRepository$sendWithRetry$1
            if (r0 == 0) goto L13
            r0 = r14
            com.aliexpress.aer.core.analytics.network.aer.repository.TemporaryPushTrackerRepository$sendWithRetry$1 r0 = (com.aliexpress.aer.core.analytics.network.aer.repository.TemporaryPushTrackerRepository$sendWithRetry$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.core.analytics.network.aer.repository.TemporaryPushTrackerRepository$sendWithRetry$1 r0 = new com.aliexpress.aer.core.analytics.network.aer.repository.TemporaryPushTrackerRepository$sendWithRetry$1
            r0.<init>(r11, r14)
        L18:
            java.lang.Object r14 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L4c
            if (r2 == r4) goto L3e
            if (r2 != r3) goto L36
            int r12 = r0.I$1
            int r13 = r0.I$0
            java.lang.Object r2 = r0.L$0
            java.util.List r2 = (java.util.List) r2
            kotlin.ResultKt.throwOnFailure(r14)
        L33:
            r14 = r13
            r13 = r2
            goto L53
        L36:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L3e:
            int r12 = r0.I$1
            int r13 = r0.I$0
            java.lang.Object r2 = r0.L$0
            java.util.List r2 = (java.util.List) r2
            kotlin.ResultKt.throwOnFailure(r14)     // Catch: java.lang.Exception -> L4a
            goto L8e
        L4a:
            goto L67
        L4c:
            kotlin.ResultKt.throwOnFailure(r14)
            r14 = 0
            r14 = r13
            r13 = r12
            r12 = 0
        L53:
            if (r12 > r14) goto L8e
            r0.L$0 = r13     // Catch: java.lang.Exception -> L64
            r0.I$0 = r14     // Catch: java.lang.Exception -> L64
            r0.I$1 = r12     // Catch: java.lang.Exception -> L64
            r0.label = r4     // Catch: java.lang.Exception -> L64
            java.lang.Object r12 = r11.mo19880b(r13, r0)     // Catch: java.lang.Exception -> L64
            if (r12 != r1) goto L8e
            goto L8d
        L64:
            r2 = r13
            r13 = r14
        L67:
            r5 = 200(0xc8, double:9.9E-322)
            double r5 = (double) r5
            r7 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r9 = (double) r12
            double r7 = java.lang.Math.pow(r7, r9)
            double r5 = r5 * r7
            double r5 = java.lang.Math.abs(r5)
            long r5 = (long) r5
            r7 = 3000(0xbb8, double:1.482E-320)
            long r5 = java.lang.Math.min(r5, r7)
            int r12 = r12 + r4
            r0.L$0 = r2
            r0.I$0 = r13
            r0.I$1 = r12
            r0.label = r3
            java.lang.Object r14 = kotlinx.coroutines.DelayKt.m58190b(r5, r0)
            if (r14 != r1) goto L33
        L8d:
            return r1
        L8e:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.analytics.network.aer.repository.TemporaryPushTrackerRepository.mo19879a(java.util.List, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.core.analytics.aer.repository.InterfaceC4754a
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo19880b(java.util.List r6, kotlin.coroutines.Continuation r7) throws java.lang.Exception {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.aliexpress.aer.core.analytics.network.aer.repository.TemporaryPushTrackerRepository$send$1
            if (r0 == 0) goto L13
            r0 = r7
            com.aliexpress.aer.core.analytics.network.aer.repository.TemporaryPushTrackerRepository$send$1 r0 = (com.aliexpress.aer.core.analytics.network.aer.repository.TemporaryPushTrackerRepository$send$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.core.analytics.network.aer.repository.TemporaryPushTrackerRepository$send$1 r0 = new com.aliexpress.aer.core.analytics.network.aer.repository.TemporaryPushTrackerRepository$send$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            java.lang.Class<com.aliexpress.aer.core.analytics.network.aer.repository.TemporaryPushTrackerRepository> r3 = com.aliexpress.aer.core.analytics.network.aer.repository.TemporaryPushTrackerRepository.class
            r4 = 1
            if (r2 == 0) goto L39
            if (r2 != r4) goto L31
            java.lang.Object r6 = r0.L$0
            java.util.List r6 = (java.util.List) r6
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L2f
            goto L53
        L2f:
            r6 = move-exception
            goto L6c
        L31:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L39:
            kotlin.ResultKt.throwOnFailure(r7)
            com.aliexpress.aer.core.analytics.network.aer.repository.TemporaryPushTrackerRepository$TemporaryTrackerRequestBody r7 = new com.aliexpress.aer.core.analytics.network.aer.repository.TemporaryPushTrackerRepository$TemporaryTrackerRequestBody     // Catch: java.lang.Exception -> L2f
            r7.<init>(r6)     // Catch: java.lang.Exception -> L2f
            com.aliexpress.aer.core.analytics.network.aer.repository.TemporaryPushTrackerRepository$b r2 = new com.aliexpress.aer.core.analytics.network.aer.repository.TemporaryPushTrackerRepository$b     // Catch: java.lang.Exception -> L2f
            r2.<init>(r7)     // Catch: java.lang.Exception -> L2f
            zg.a r7 = r5.f17240a     // Catch: java.lang.Exception -> L2f
            r0.L$0 = r6     // Catch: java.lang.Exception -> L2f
            r0.label = r4     // Catch: java.lang.Exception -> L2f
            java.lang.Object r7 = r7.mo15941b(r2, r0)     // Catch: java.lang.Exception -> L2f
            if (r7 != r1) goto L53
            return r1
        L53:
            com.aliexpress.aer.core.network.pojo.Response r7 = (com.aliexpress.aer.core.network.pojo.Response) r7     // Catch: java.lang.Exception -> L2f
            ye.AbstractC23201a.m73523a(r7)     // Catch: java.lang.Exception -> L2f
            com.aliexpress.aer.core.analytics.aer.l r7 = r5.f17241b     // Catch: java.lang.Exception -> L2f
            kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r3)     // Catch: java.lang.Exception -> L2f
            java.lang.String r0 = r0.getSimpleName()     // Catch: java.lang.Exception -> L2f
            int r6 = r6.size()     // Catch: java.lang.Exception -> L2f
            r7.mo19797f(r0, r6)     // Catch: java.lang.Exception -> L2f
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L6c:
            com.aliexpress.aer.core.analytics.aer.l r7 = r5.f17241b
            kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r3)
            java.lang.String r0 = r0.getSimpleName()
            r7.mo19798g(r0, r6)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.analytics.network.aer.repository.TemporaryPushTrackerRepository.mo19880b(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
