package com.aliexpress.aer.core.analytics.network.aer.request;

import ad.InterfaceC0180a;
import androidx.annotation.Keep;
import com.aliexpress.aer.aernetwork.core.CachePolicy;
import com.aliexpress.aer.aernetwork.core.Method;
import com.aliexpress.aer.core.network.shared.interceptors.old.retry.C5225a;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p185ed.InterfaceC14221a;

/* loaded from: classes4.dex */
public final class MonetizationRequest implements InterfaceC0180a {

    /* renamed from: a */
    public final Body f17249a;

    /* renamed from: b */
    public final String f17250b;

    /* renamed from: c */
    public final Method f17251c;

    /* renamed from: d */
    public final String f17252d;

    /* renamed from: e */
    public InterfaceC14221a f17253e;

    /* renamed from: f */
    public final int f17254f;

    /* renamed from: g */
    public final Class f17255g;

    /* renamed from: h */
    public final Map f17256h;

    @Keep
    @Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u001a\u0010\u0002\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\n\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00040\u0003HÆ\u0003J'\u0010\u000b\u001a\u00020\u00002\u001c\b\u0002\u0010\u0002\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00040\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0005HÖ\u0001R%\u0010\u0002\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m57991d2 = {"Lcom/aliexpress/aer/core/analytics/network/aer/request/MonetizationRequest$Body;", "", "events", "", "", "", "<init>", "(Ljava/util/List;)V", "getEvents", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "network_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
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

    public MonetizationRequest(Body body) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.f17249a = body;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.f17250b = string;
        this.f17251c = Method.POST;
        this.f17252d = "bx/warden-api/observe";
        this.f17254f = 1;
        this.f17255g = Unit.class;
        this.f17256h = MapsKt.emptyMap();
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Body getBody() {
        return this.f17249a;
    }

    @Override // ad.InterfaceC0180a
    public int getBusinessId() {
        return this.f17254f;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public CachePolicy getCachePolicy() {
        return InterfaceC0180a.a.m602a(this);
    }

    @Override // ad.InterfaceC0180a
    public InterfaceC14221a getCallback() {
        return this.f17253e;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public Map getHeaders() {
        return this.f17256h;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public String getKey() {
        return this.f17250b;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public Method getMethod() {
        return this.f17251c;
    }

    @Override // ad.InterfaceC0180a
    public Class getResponseClass() {
        return this.f17255g;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public C5225a getRetryPolicy() {
        return InterfaceC0180a.a.m603b(this);
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public String getUrl() {
        return this.f17252d;
    }

    @Override // ad.InterfaceC0180a
    public void setCallback(InterfaceC14221a interfaceC14221a) {
        this.f17253e = interfaceC14221a;
    }
}
