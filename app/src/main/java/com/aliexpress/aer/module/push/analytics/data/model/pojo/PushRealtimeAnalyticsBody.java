package com.aliexpress.aer.module.push.analytics.data.model.pojo;

import androidx.annotation.Keep;
import com.aliexpress.aer.module.push.analytics.presentation.model.pojo.MobilePushTrack;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\n\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, m57991d2 = {"Lcom/aliexpress/aer/module/push/analytics/data/model/pojo/PushRealtimeAnalyticsBody;", "", "mobilePushTrack", "", "Lcom/aliexpress/aer/module/push/analytics/presentation/model/pojo/MobilePushTrack;", "<init>", "(Ljava/util/List;)V", "getMobilePushTrack", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "module-push-analytics_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class PushRealtimeAnalyticsBody {

    @Nullable
    private final List<MobilePushTrack> mobilePushTrack;

    public PushRealtimeAnalyticsBody() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PushRealtimeAnalyticsBody copy$default(PushRealtimeAnalyticsBody pushRealtimeAnalyticsBody, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = pushRealtimeAnalyticsBody.mobilePushTrack;
        }
        return pushRealtimeAnalyticsBody.copy(list);
    }

    @Nullable
    public final List<MobilePushTrack> component1() {
        return this.mobilePushTrack;
    }

    @NotNull
    public final PushRealtimeAnalyticsBody copy(@Nullable List<MobilePushTrack> mobilePushTrack) {
        return new PushRealtimeAnalyticsBody(mobilePushTrack);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PushRealtimeAnalyticsBody) && Intrinsics.areEqual(this.mobilePushTrack, ((PushRealtimeAnalyticsBody) other).mobilePushTrack);
    }

    @Nullable
    public final List<MobilePushTrack> getMobilePushTrack() {
        return this.mobilePushTrack;
    }

    public int hashCode() {
        List<MobilePushTrack> list = this.mobilePushTrack;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @NotNull
    public String toString() {
        return "PushRealtimeAnalyticsBody(mobilePushTrack=" + this.mobilePushTrack + ")";
    }

    public PushRealtimeAnalyticsBody(@Nullable List<MobilePushTrack> list) {
        this.mobilePushTrack = list;
    }

    public /* synthetic */ PushRealtimeAnalyticsBody(List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : list);
    }
}
