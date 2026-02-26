package com.aliexpress.aer.core.analytics.network.aer.repository;

import ad.InterfaceC0180a;
import androidx.annotation.Keep;
import com.aliexpress.aer.aernetwork.core.C4603d;
import com.aliexpress.aer.aernetwork.core.CachePolicy;
import com.aliexpress.aer.aernetwork.core.Method;
import com.aliexpress.aer.aernetwork.core.compatibility.C4597c;
import com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat;
import com.aliexpress.aer.core.analytics.aer.C4739m;
import com.aliexpress.aer.core.analytics.aer.InterfaceC4738l;
import com.aliexpress.aer.core.analytics.aer.repository.InterfaceC4754a;
import com.aliexpress.aer.core.network.model.request.Configuration;
import com.aliexpress.aer.core.network.model.request.RequestBuilder;
import com.aliexpress.aer.core.network.model.request.parts.Domain;
import com.aliexpress.aer.core.network.model.request.parts.Options;
import com.aliexpress.aer.core.network.model.request.parts.Task;
import com.aliexpress.aer.core.network.shared.interceptors.old.retry.C5225a;
import gh.AbstractC14848a;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p185ed.InterfaceC14221a;
import p555rh.C20819c;
import pe.C20168e;
import ph.AbstractC20196j;

/* loaded from: classes.dex */
public final class AerTrackerRepository implements InterfaceC4754a {

    /* renamed from: c */
    public static final C4805c f17221c = new C4805c(null);

    /* renamed from: a */
    public final ClientCompat f17222a;

    /* renamed from: b */
    public final InterfaceC4738l f17223b;

    @Keep
    @Metadata(m57990d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0083\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\b¨\u0006\u0017"}, m57991d2 = {"Lcom/aliexpress/aer/core/analytics/network/aer/repository/AerTrackerRepository$AerAnalyticsTrackerRequest;", "", "", "Lpe/e;", "events", "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lcom/aliexpress/aer/core/analytics/network/aer/repository/AerTrackerRepository$AerAnalyticsTrackerRequest;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getEvents", "network_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class AerAnalyticsTrackerRequest {

        @NotNull
        private final List<C20168e> events;

        public AerAnalyticsTrackerRequest(@NotNull List<C20168e> events) {
            Intrinsics.checkNotNullParameter(events, "events");
            this.events = events;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ AerAnalyticsTrackerRequest copy$default(AerAnalyticsTrackerRequest aerAnalyticsTrackerRequest, List list, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                list = aerAnalyticsTrackerRequest.events;
            }
            return aerAnalyticsTrackerRequest.copy(list);
        }

        @NotNull
        public final List<C20168e> component1() {
            return this.events;
        }

        @NotNull
        public final AerAnalyticsTrackerRequest copy(@NotNull List<C20168e> events) {
            Intrinsics.checkNotNullParameter(events, "events");
            return new AerAnalyticsTrackerRequest(events);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AerAnalyticsTrackerRequest) && Intrinsics.areEqual(this.events, ((AerAnalyticsTrackerRequest) other).events);
        }

        @NotNull
        public final List<C20168e> getEvents() {
            return this.events;
        }

        public int hashCode() {
            return this.events.hashCode();
        }

        @NotNull
        public String toString() {
            return "AerAnalyticsTrackerRequest(events=" + this.events + ")";
        }
    }

    /* renamed from: com.aliexpress.aer.core.analytics.network.aer.repository.AerTrackerRepository$a */
    public static final class C4803a implements InterfaceC0180a {

        /* renamed from: a */
        public final AerAnalyticsTrackerRequest f17224a;

        /* renamed from: b */
        public final String f17225b;

        /* renamed from: c */
        public final Method f17226c;

        /* renamed from: d */
        public final String f17227d;

        /* renamed from: e */
        public InterfaceC14221a f17228e;

        /* renamed from: f */
        public final int f17229f;

        /* renamed from: g */
        public final Class f17230g;

        /* renamed from: h */
        public final Map f17231h;

        public C4803a(AerAnalyticsTrackerRequest body) {
            Intrinsics.checkNotNullParameter(body, "body");
            this.f17224a = body;
            this.f17225b = "AnalyticsNetworkRequest";
            this.f17226c = Method.POST;
            this.f17227d = "/v1/collect/aer";
            this.f17229f = 1;
            this.f17230g = Unit.class;
            this.f17231h = MapsKt.emptyMap();
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AerAnalyticsTrackerRequest getBody() {
            return this.f17224a;
        }

        @Override // ad.InterfaceC0180a
        public int getBusinessId() {
            return this.f17229f;
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public CachePolicy getCachePolicy() {
            return InterfaceC0180a.a.m602a(this);
        }

        @Override // ad.InterfaceC0180a
        public InterfaceC14221a getCallback() {
            return this.f17228e;
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public Map getHeaders() {
            return this.f17231h;
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public String getKey() {
            return this.f17225b;
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public Method getMethod() {
            return this.f17226c;
        }

        @Override // ad.InterfaceC0180a
        public Class getResponseClass() {
            return this.f17230g;
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public C5225a getRetryPolicy() {
            return InterfaceC0180a.a.m603b(this);
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public String getUrl() {
            return this.f17227d;
        }

        @Override // ad.InterfaceC0180a
        public void setCallback(InterfaceC14221a interfaceC14221a) {
            this.f17228e = interfaceC14221a;
        }
    }

    /* renamed from: com.aliexpress.aer.core.analytics.network.aer.repository.AerTrackerRepository$b */
    public static final class C4804b extends AbstractC14848a {

        /* renamed from: b */
        public final Task.Post f17232b;

        /* renamed from: c */
        public final Class f17233c;

        /* renamed from: d */
        public final Configuration f17234d;

        /* renamed from: com.aliexpress.aer.core.analytics.network.aer.repository.AerTrackerRepository$b$a */
        public static final class a implements Function1 {

            /* renamed from: com.aliexpress.aer.core.analytics.network.aer.repository.AerTrackerRepository$b$a$a, reason: collision with other inner class name */
            public static final class C23544a implements Function0 {
                @Override // kotlin.jvm.functions.Function0
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Domain invoke() {
                    return Domain.Tracker.INSTANCE;
                }
            }

            /* renamed from: a */
            public final void m20042a(RequestBuilder configure) {
                Intrinsics.checkNotNullParameter(configure, "$this$configure");
                configure.domain(new C23544a());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m20042a((RequestBuilder) obj);
                return Unit.INSTANCE;
            }
        }

        /* renamed from: com.aliexpress.aer.core.analytics.network.aer.repository.AerTrackerRepository$b$b */
        public static final class b implements Function1 {

            /* renamed from: com.aliexpress.aer.core.analytics.network.aer.repository.AerTrackerRepository$b$b$a */
            public static final class a implements Function1 {

                /* renamed from: a */
                public final /* synthetic */ RequestBuilder f17235a;

                public a(RequestBuilder requestBuilder) {
                    this.f17235a = requestBuilder;
                }

                /* renamed from: a */
                public final void m20045a(C20819c options) {
                    Intrinsics.checkNotNullParameter(options, "$this$options");
                    this.f17235a.getOptionsStorage().m66669b(Options.UNIQUE);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m20045a((C20819c) obj);
                    return Unit.INSTANCE;
                }
            }

            /* renamed from: a */
            public final void m20044a(RequestBuilder configure) {
                Intrinsics.checkNotNullParameter(configure, "$this$configure");
                configure.options(new a(configure));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m20044a((RequestBuilder) obj);
                return Unit.INSTANCE;
            }
        }

        /* renamed from: com.aliexpress.aer.core.analytics.network.aer.repository.AerTrackerRepository$b$c */
        public static final class c implements Function1 {

            /* renamed from: com.aliexpress.aer.core.analytics.network.aer.repository.AerTrackerRepository$b$c$a */
            public static final class a implements Function0 {
                @Override // kotlin.jvm.functions.Function0
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke() {
                    return "/v1/collect/aer";
                }
            }

            /* renamed from: a */
            public final void m20046a(RequestBuilder configure) {
                Intrinsics.checkNotNullParameter(configure, "$this$configure");
                configure.path(new a());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m20046a((RequestBuilder) obj);
                return Unit.INSTANCE;
            }
        }

        public C4804b(AerAnalyticsTrackerRequest data) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.f17232b = AbstractC20196j.m64681f(this, data);
            this.f17233c = Unit.class;
            this.f17234d = C4597c.f16697a;
            m52098a(new c());
            m52098a(new a());
            m52098a(new b());
        }

        @Override // com.aliexpress.aer.core.network.model.request.Request
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Task.Post getTask() {
            return this.f17232b;
        }

        @Override // com.aliexpress.aer.core.network.model.request.Request
        public Configuration getConfiguration() {
            return this.f17234d;
        }

        @Override // com.aliexpress.aer.core.network.model.request.Request
        public Class getResponseClass() {
            return this.f17233c;
        }
    }

    /* renamed from: com.aliexpress.aer.core.analytics.network.aer.repository.AerTrackerRepository$c */
    public static final class C4805c {
        public /* synthetic */ C4805c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C4805c() {
        }
    }

    public AerTrackerRepository(ClientCompat networkClient, InterfaceC4738l analyticsLogger) {
        Intrinsics.checkNotNullParameter(networkClient, "networkClient");
        Intrinsics.checkNotNullParameter(analyticsLogger, "analyticsLogger");
        this.f17222a = networkClient;
        this.f17223b = analyticsLogger;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00bb, code lost:
    
        if (mo19880b(r9, r7) == r3) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00d1, code lost:
    
        if (kotlinx.coroutines.DelayKt.m58190b(200, r2) == r3) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00d3, code lost:
    
        return r3;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00d1 -> B:13:0x0039). Please report as a decompilation issue!!! */
    @Override // com.aliexpress.aer.core.analytics.aer.repository.InterfaceC4754a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo19879a(java.util.List r25, int r26, kotlin.coroutines.Continuation r27) {
        /*
            Method dump skipped, instructions count: 215
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.analytics.network.aer.repository.AerTrackerRepository.mo19879a(java.util.List, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0099, code lost:
    
        if (r10.m19693d(r9, r0) != r1) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.core.analytics.aer.repository.InterfaceC4754a
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo19880b(java.util.List r9, kotlin.coroutines.Continuation r10) throws java.lang.Exception {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.aliexpress.aer.core.analytics.network.aer.repository.AerTrackerRepository$send$1
            if (r0 == 0) goto L13
            r0 = r10
            com.aliexpress.aer.core.analytics.network.aer.repository.AerTrackerRepository$send$1 r0 = (com.aliexpress.aer.core.analytics.network.aer.repository.AerTrackerRepository$send$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.core.analytics.network.aer.repository.AerTrackerRepository$send$1 r0 = new com.aliexpress.aer.core.analytics.network.aer.repository.AerTrackerRepository$send$1
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            java.lang.Class<com.aliexpress.aer.core.analytics.network.aer.repository.AerTrackerRepository> r3 = com.aliexpress.aer.core.analytics.network.aer.repository.AerTrackerRepository.class
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L50
            if (r2 == r6) goto L48
            if (r2 == r5) goto L40
            if (r2 != r4) goto L38
            java.lang.Object r9 = r0.L$0
            java.util.List r9 = (java.util.List) r9
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Exception -> L35
            goto L9c
        L35:
            r9 = move-exception
            goto Lb0
        L38:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L40:
            java.lang.Object r9 = r0.L$0
            java.util.List r9 = (java.util.List) r9
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Exception -> L35
            goto L8f
        L48:
            java.lang.Object r9 = r0.L$0
            java.util.List r9 = (java.util.List) r9
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Exception -> L35
            goto L75
        L50:
            kotlin.ResultKt.throwOnFailure(r10)
            com.aliexpress.aer.core.analytics.network.aer.repository.AerTrackerRepository$AerAnalyticsTrackerRequest r10 = new com.aliexpress.aer.core.analytics.network.aer.repository.AerTrackerRepository$AerAnalyticsTrackerRequest     // Catch: java.lang.Exception -> L35
            r10.<init>(r9)     // Catch: java.lang.Exception -> L35
            com.aliexpress.aer.core.analytics.network.aer.repository.AerTrackerRepository$b r2 = new com.aliexpress.aer.core.analytics.network.aer.repository.AerTrackerRepository$b     // Catch: java.lang.Exception -> L35
            com.aliexpress.aer.core.analytics.network.aer.repository.AerTrackerRepository$AerAnalyticsTrackerRequest r7 = new com.aliexpress.aer.core.analytics.network.aer.repository.AerTrackerRepository$AerAnalyticsTrackerRequest     // Catch: java.lang.Exception -> L35
            r7.<init>(r9)     // Catch: java.lang.Exception -> L35
            r2.<init>(r7)     // Catch: java.lang.Exception -> L35
            boolean r7 = p364kf.C17759a.m57835c()     // Catch: java.lang.Exception -> L35
            if (r7 == 0) goto L7d
            com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat r10 = r8.f17222a     // Catch: java.lang.Exception -> L35
            r0.L$0 = r9     // Catch: java.lang.Exception -> L35
            r0.label = r6     // Catch: java.lang.Exception -> L35
            java.lang.Object r10 = r10.m19228g(r2, r0)     // Catch: java.lang.Exception -> L35
            if (r10 != r1) goto L75
            goto L9b
        L75:
            com.aliexpress.aer.core.network.pojo.Response r10 = (com.aliexpress.aer.core.network.pojo.Response) r10     // Catch: java.lang.Exception -> L35
            ye.AbstractC23201a.m73523a(r10)     // Catch: java.lang.Exception -> L35
            kotlin.Unit r10 = kotlin.Unit.INSTANCE     // Catch: java.lang.Exception -> L35
            goto L8f
        L7d:
            com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat r2 = r8.f17222a     // Catch: java.lang.Exception -> L35
            com.aliexpress.aer.core.analytics.network.aer.repository.AerTrackerRepository$a r6 = new com.aliexpress.aer.core.analytics.network.aer.repository.AerTrackerRepository$a     // Catch: java.lang.Exception -> L35
            r6.<init>(r10)     // Catch: java.lang.Exception -> L35
            r0.L$0 = r9     // Catch: java.lang.Exception -> L35
            r0.label = r5     // Catch: java.lang.Exception -> L35
            java.lang.Object r10 = r2.m19231j(r6, r0)     // Catch: java.lang.Exception -> L35
            if (r10 != r1) goto L8f
            goto L9b
        L8f:
            com.aliexpress.aer.core.analytics.aer.AnalyticsCounter r10 = com.aliexpress.aer.core.analytics.aer.AnalyticsCounter.f16998a     // Catch: java.lang.Exception -> L35
            r0.L$0 = r9     // Catch: java.lang.Exception -> L35
            r0.label = r4     // Catch: java.lang.Exception -> L35
            java.lang.Object r10 = r10.m19693d(r9, r0)     // Catch: java.lang.Exception -> L35
            if (r10 != r1) goto L9c
        L9b:
            return r1
        L9c:
            com.aliexpress.aer.core.analytics.aer.l r10 = r8.f17223b     // Catch: java.lang.Exception -> L35
            kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r3)     // Catch: java.lang.Exception -> L35
            java.lang.String r0 = r0.getSimpleName()     // Catch: java.lang.Exception -> L35
            int r9 = r9.size()     // Catch: java.lang.Exception -> L35
            r10.mo19797f(r0, r9)     // Catch: java.lang.Exception -> L35
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        Lb0:
            com.aliexpress.aer.core.analytics.aer.l r10 = r8.f17223b
            kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r3)
            java.lang.String r0 = r0.getSimpleName()
            r10.mo19798g(r0, r9)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.analytics.network.aer.repository.AerTrackerRepository.mo19880b(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public /* synthetic */ AerTrackerRepository(ClientCompat clientCompat, InterfaceC4738l interfaceC4738l, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? C4603d.f16735t.m19288k() : clientCompat, (i11 & 2) != 0 ? C4739m.f17068a : interfaceC4738l);
    }
}
