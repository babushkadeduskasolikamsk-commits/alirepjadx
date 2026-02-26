package ru.aliexpress.buyer.core.p566ug.affiliate.model;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m57991d2 = {"Lru/aliexpress/buyer/core/ug/affiliate/model/TrafficRedirectResponse;", "", "", "targetUrl", "<init>", "(Ljava/lang/String;)V", "Ljava/lang/String;", "getTargetUrl", "()Ljava/lang/String;", "affiliate_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes6.dex */
public final class TrafficRedirectResponse {

    @SerializedName("target_url")
    @NotNull
    private final String targetUrl;

    public TrafficRedirectResponse(@NotNull String targetUrl) {
        Intrinsics.checkNotNullParameter(targetUrl, "targetUrl");
        this.targetUrl = targetUrl;
    }
}
