package com.aliexpress.aer.core.analytics.network.aer.request;

import androidx.annotation.Keep;
import com.aliexpress.aer.core.network.model.request.RequestBuilder;
import com.aliexpress.aer.core.network.model.request.parts.Options;
import com.aliexpress.aer.core.network.model.request.parts.Task;
import gh.AbstractC14850c;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p555rh.C20819c;
import ph.AbstractC20196j;

/* loaded from: classes.dex */
public final class MonetizationNewRequest extends AbstractC14850c {

    /* renamed from: d */
    public final Task.Post f17246d;

    /* renamed from: e */
    public final Class f17247e;

    @Keep
    @Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u001a\u0010\u0002\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\n\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00040\u0003HÆ\u0003J'\u0010\u000b\u001a\u00020\u00002\u001c\b\u0002\u0010\u0002\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00040\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0005HÖ\u0001R%\u0010\u0002\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m57991d2 = {"Lcom/aliexpress/aer/core/analytics/network/aer/request/MonetizationNewRequest$Body;", "", "events", "", "", "", "<init>", "(Ljava/util/List;)V", "getEvents", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "network_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class Body {

        @NotNull
        private final List<Map<String, String>> events;

        /* JADX WARN: Multi-variable type inference failed */
        public Body(@NotNull List<? extends Map<String, String>> events) {
            Intrinsics.checkNotNullParameter(events, "events");
            this.events = events;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Body copy$default(Body body, List list, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                list = body.events;
            }
            return body.copy(list);
        }

        @NotNull
        public final List<Map<String, String>> component1() {
            return this.events;
        }

        @NotNull
        public final Body copy(@NotNull List<? extends Map<String, String>> events) {
            Intrinsics.checkNotNullParameter(events, "events");
            return new Body(events);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Body) && Intrinsics.areEqual(this.events, ((Body) other).events);
        }

        @NotNull
        public final List<Map<String, String>> getEvents() {
            return this.events;
        }

        public int hashCode() {
            return this.events.hashCode();
        }

        @NotNull
        public String toString() {
            return "Body(events=" + this.events + ")";
        }
    }

    /* renamed from: com.aliexpress.aer.core.analytics.network.aer.request.MonetizationNewRequest$a */
    public static final class C4809a implements Function1 {

        /* renamed from: com.aliexpress.aer.core.analytics.network.aer.request.MonetizationNewRequest$a$a */
        public static final class a implements Function1 {

            /* renamed from: a */
            public final /* synthetic */ RequestBuilder f17248a;

            public a(RequestBuilder requestBuilder) {
                this.f17248a = requestBuilder;
            }

            /* renamed from: a */
            public final void m20057a(C20819c options) {
                Intrinsics.checkNotNullParameter(options, "$this$options");
                this.f17248a.getOptionsStorage().m66669b(Options.UNIQUE);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m20057a((C20819c) obj);
                return Unit.INSTANCE;
            }
        }

        /* renamed from: a */
        public final void m20056a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.options(new a(configure));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m20056a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.aliexpress.aer.core.analytics.network.aer.request.MonetizationNewRequest$b */
    public static final class C4810b implements Function1 {

        /* renamed from: com.aliexpress.aer.core.analytics.network.aer.request.MonetizationNewRequest$b$a */
        public static final class a implements Function0 {
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "bx/warden-api/observe";
            }
        }

        /* renamed from: a */
        public final void m20058a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.segment(new a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m20058a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    public MonetizationNewRequest(Body data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.f17246d = AbstractC20196j.m64681f(this, data);
        this.f17247e = Unit.class;
        m52098a(new C4810b());
        m52098a(new C4809a());
    }

    @Override // gh.AbstractC14850c, com.aliexpress.aer.core.network.model.request.Request
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Task.Post getTask() {
        return this.f17246d;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public Class getResponseClass() {
        return this.f17247e;
    }
}
