package com.aliexpress.aer.core.network.model.request.parts;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p005a1.AbstractC0051k;
import p780yg.AbstractC23211a;

@Metadata(m57990d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010 \n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \"2\u00020\u0001:\u0001\"B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\nHÆ\u0003JA\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006#"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/model/request/parts/RetryPolicy;", "", "count", "", "minDelay", "", "maxDelay", "delayRaiseFactor", "", "ignoredHttpCodes", "", "<init>", "(IJJDLjava/util/List;)V", "getCount", "()I", "getMinDelay", "()J", "getMaxDelay", "getDelayRaiseFactor", "()D", "getIgnoredHttpCodes", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "Companion", "core-network_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public final /* data */ class RetryPolicy {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int DEFAULT_RETRY_COUNT = 3;
    private static final double DEFAULT_RETRY_DELAY_RAISE_FACTOR = 2.0d;

    @NotNull
    private static final List<Integer> DEFAULT_RETRY_IGNORED_HTTP_CODES;
    private static final long DEFAULT_RETRY_MAX_DELAY = 3000;
    private static final long DEFAULT_RETRY_MIN_DELAY = 1000;

    @NotNull
    private static final RetryPolicy Default;
    private final int count;
    private final double delayRaiseFactor;

    @NotNull
    private final List<Integer> ignoredHttpCodes;
    private final long maxDelay;
    private final long minDelay;

    @Metadata(m57990d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/model/request/parts/RetryPolicy$Companion;", "", "<init>", "()V", "DEFAULT_RETRY_COUNT", "", "DEFAULT_RETRY_MIN_DELAY", "", "DEFAULT_RETRY_MAX_DELAY", "DEFAULT_RETRY_DELAY_RAISE_FACTOR", "", "DEFAULT_RETRY_IGNORED_HTTP_CODES", "", "Default", "Lcom/aliexpress/aer/core/network/model/request/parts/RetryPolicy;", "getDefault", "()Lcom/aliexpress/aer/core/network/model/request/parts/RetryPolicy;", "core-network_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final RetryPolicy getDefault() {
            return RetryPolicy.Default;
        }

        private Companion() {
        }
    }

    static {
        List<Integer> listListOf = CollectionsKt.listOf((Object[]) new Integer[]{400, 401, 429});
        DEFAULT_RETRY_IGNORED_HTTP_CODES = listListOf;
        Default = new RetryPolicy(3, DEFAULT_RETRY_MIN_DELAY, 3000L, DEFAULT_RETRY_DELAY_RAISE_FACTOR, listListOf);
    }

    public RetryPolicy(int i11, long j11, long j12, double d11, @NotNull List<Integer> ignoredHttpCodes) {
        Intrinsics.checkNotNullParameter(ignoredHttpCodes, "ignoredHttpCodes");
        this.count = i11;
        this.minDelay = j11;
        this.maxDelay = j12;
        this.delayRaiseFactor = d11;
        this.ignoredHttpCodes = ignoredHttpCodes;
    }

    public static /* synthetic */ RetryPolicy copy$default(RetryPolicy retryPolicy, int i11, long j11, long j12, double d11, List list, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = retryPolicy.count;
        }
        if ((i12 & 2) != 0) {
            j11 = retryPolicy.minDelay;
        }
        if ((i12 & 4) != 0) {
            j12 = retryPolicy.maxDelay;
        }
        if ((i12 & 8) != 0) {
            d11 = retryPolicy.delayRaiseFactor;
        }
        if ((i12 & 16) != 0) {
            list = retryPolicy.ignoredHttpCodes;
        }
        List list2 = list;
        double d12 = d11;
        return retryPolicy.copy(i11, j11, j12, d12, list2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    /* renamed from: component2, reason: from getter */
    public final long getMinDelay() {
        return this.minDelay;
    }

    /* renamed from: component3, reason: from getter */
    public final long getMaxDelay() {
        return this.maxDelay;
    }

    /* renamed from: component4, reason: from getter */
    public final double getDelayRaiseFactor() {
        return this.delayRaiseFactor;
    }

    @NotNull
    public final List<Integer> component5() {
        return this.ignoredHttpCodes;
    }

    @NotNull
    public final RetryPolicy copy(int count, long minDelay, long maxDelay, double delayRaiseFactor, @NotNull List<Integer> ignoredHttpCodes) {
        Intrinsics.checkNotNullParameter(ignoredHttpCodes, "ignoredHttpCodes");
        return new RetryPolicy(count, minDelay, maxDelay, delayRaiseFactor, ignoredHttpCodes);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RetryPolicy)) {
            return false;
        }
        RetryPolicy retryPolicy = (RetryPolicy) other;
        return this.count == retryPolicy.count && this.minDelay == retryPolicy.minDelay && this.maxDelay == retryPolicy.maxDelay && Double.compare(this.delayRaiseFactor, retryPolicy.delayRaiseFactor) == 0 && Intrinsics.areEqual(this.ignoredHttpCodes, retryPolicy.ignoredHttpCodes);
    }

    public final int getCount() {
        return this.count;
    }

    public final double getDelayRaiseFactor() {
        return this.delayRaiseFactor;
    }

    @NotNull
    public final List<Integer> getIgnoredHttpCodes() {
        return this.ignoredHttpCodes;
    }

    public final long getMaxDelay() {
        return this.maxDelay;
    }

    public final long getMinDelay() {
        return this.minDelay;
    }

    public int hashCode() {
        return (((((((this.count * 31) + AbstractC0051k.m126a(this.minDelay)) * 31) + AbstractC0051k.m126a(this.maxDelay)) * 31) + AbstractC23211a.m73543a(this.delayRaiseFactor)) * 31) + this.ignoredHttpCodes.hashCode();
    }

    @NotNull
    public String toString() {
        return "RetryPolicy(count=" + this.count + ", minDelay=" + this.minDelay + ", maxDelay=" + this.maxDelay + ", delayRaiseFactor=" + this.delayRaiseFactor + ", ignoredHttpCodes=" + this.ignoredHttpCodes + ")";
    }
}
