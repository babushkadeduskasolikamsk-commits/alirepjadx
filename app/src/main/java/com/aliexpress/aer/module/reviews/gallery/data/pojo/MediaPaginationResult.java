package com.aliexpress.aer.module.reviews.gallery.data.pojo;

import androidx.annotation.Keep;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Keep
@Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m57991d2 = {"Lcom/aliexpress/aer/module/reviews/gallery/data/pojo/MediaPaginationResult;", "", "items", "", "Lcom/aliexpress/aer/module/reviews/gallery/data/pojo/MediaWithReview;", "<init>", "(Ljava/util/List;)V", "getItems", "()Ljava/util/List;", "module-reviews-gallery_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class MediaPaginationResult {

    @NotNull
    private final List<MediaWithReview> items;

    public MediaPaginationResult(@NotNull List<MediaWithReview> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.items = items;
    }

    @NotNull
    public final List<MediaWithReview> getItems() {
        return this.items;
    }
}
