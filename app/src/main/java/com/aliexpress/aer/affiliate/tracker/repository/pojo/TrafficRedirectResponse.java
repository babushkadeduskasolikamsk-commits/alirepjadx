package com.aliexpress.aer.affiliate.tracker.repository.pojo;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, m57991d2 = {"Lcom/aliexpress/aer/affiliate/tracker/repository/pojo/TrafficRedirectResponse;", "", "targetUrl", "", "<init>", "(Ljava/lang/String;)V", "getTargetUrl", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "module-affiliate-tracker_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class TrafficRedirectResponse {

    @SerializedName("target_url")
    @NotNull
    private final String targetUrl;

    public TrafficRedirectResponse(@NotNull String targetUrl) {
        Intrinsics.checkNotNullParameter(targetUrl, "targetUrl");
        this.targetUrl = targetUrl;
    }

    public static /* synthetic */ TrafficRedirectResponse copy$default(TrafficRedirectResponse trafficRedirectResponse, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = trafficRedirectResponse.targetUrl;
        }
        return trafficRedirectResponse.copy(str);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getTargetUrl() {
        return this.targetUrl;
    }

    @NotNull
    public final TrafficRedirectResponse copy(@NotNull String targetUrl) {
        Intrinsics.checkNotNullParameter(targetUrl, "targetUrl");
        return new TrafficRedirectResponse(targetUrl);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TrafficRedirectResponse) && Intrinsics.areEqual(this.targetUrl, ((TrafficRedirectResponse) other).targetUrl);
    }

    @NotNull
    public final String getTargetUrl() {
        return this.targetUrl;
    }

    public int hashCode() {
        return this.targetUrl.hashCode();
    }

    @NotNull
    public String toString() {
        return "TrafficRedirectResponse(targetUrl=" + this.targetUrl + ")";
    }
}
