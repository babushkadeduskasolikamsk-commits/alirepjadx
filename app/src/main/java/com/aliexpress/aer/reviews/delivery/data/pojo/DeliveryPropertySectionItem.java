package com.aliexpress.aer.reviews.delivery.data.pojo;

import com.aliexpress.module.share.service.ShareConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, m57991d2 = {"Lcom/aliexpress/aer/reviews/delivery/data/pojo/DeliveryPropertySectionItem;", "", ShareConstants.SHARE_TITLE, "", "reasons", "", "Lcom/aliexpress/aer/reviews/delivery/data/pojo/DeliveryPropertySectionPoint;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getTitle", "()Ljava/lang/String;", "getReasons", "()Ljava/util/List;", "module-reviews_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class DeliveryPropertySectionItem {

    @NotNull
    private final List<DeliveryPropertySectionPoint> reasons;

    @Nullable
    private final String title;

    public DeliveryPropertySectionItem(@Nullable String str, @NotNull List<DeliveryPropertySectionPoint> reasons) {
        Intrinsics.checkNotNullParameter(reasons, "reasons");
        this.title = str;
        this.reasons = reasons;
    }

    @NotNull
    public final List<DeliveryPropertySectionPoint> getReasons() {
        return this.reasons;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }
}
