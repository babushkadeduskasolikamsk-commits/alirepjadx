package com.aliexpress.aer.core.analytics.network.aer.request;

import androidx.annotation.Keep;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pe.C20168e;

@Keep
@Metadata(m57990d1 = {"\u00002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0081\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\n\u001a\u00020\t2\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\b¨\u0006\u0018"}, m57991d2 = {"com/aliexpress/aer/core/analytics/network/aer/request/AerAnalyticsRequest$Body", "", "", "Lpe/e;", "events", "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "Lcom/aliexpress/aer/core/analytics/network/aer/request/AerAnalyticsRequest$Body;", "copy", "(Ljava/util/List;)Lcom/aliexpress/aer/core/analytics/network/aer/request/AerAnalyticsRequest$Body;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getEvents", "network_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* renamed from: com.aliexpress.aer.core.analytics.network.aer.request.AerAnalyticsRequest$Body, reason: from toString */
/* loaded from: classes4.dex */
public final /* data */ class Body {

    @NotNull
    private final List<C20168e> events;

    public Body(@NotNull List<C20168e> events) {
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
    public final List<C20168e> component1() {
        return this.events;
    }

    @NotNull
    public final Body copy(@NotNull List<C20168e> events) {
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
    public final List<C20168e> getEvents() {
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
