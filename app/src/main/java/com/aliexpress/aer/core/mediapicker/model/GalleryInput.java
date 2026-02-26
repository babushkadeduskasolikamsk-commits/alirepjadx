package com.aliexpress.aer.core.mediapicker.model;

import androidx.paging.AbstractC2394o;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, m57991d2 = {"Lcom/aliexpress/aer/core/mediapicker/model/GalleryInput;", "", "multiSelect", "", "shouldUseRealFileNameForPdf", "mediaInputTypes", "", "Lcom/aliexpress/aer/core/mediapicker/model/MediaInputType;", "<init>", "(ZZLjava/util/List;)V", "getMultiSelect", "()Z", "getShouldUseRealFileNameForPdf", "getMediaInputTypes", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "core-mediapicker_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class GalleryInput {

    @NotNull
    private final List<MediaInputType> mediaInputTypes;
    private final boolean multiSelect;
    private final boolean shouldUseRealFileNameForPdf;

    public GalleryInput() {
        this(false, false, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GalleryInput copy$default(GalleryInput galleryInput, boolean z11, boolean z12, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = galleryInput.multiSelect;
        }
        if ((i11 & 2) != 0) {
            z12 = galleryInput.shouldUseRealFileNameForPdf;
        }
        if ((i11 & 4) != 0) {
            list = galleryInput.mediaInputTypes;
        }
        return galleryInput.copy(z11, z12, list);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getMultiSelect() {
        return this.multiSelect;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getShouldUseRealFileNameForPdf() {
        return this.shouldUseRealFileNameForPdf;
    }

    @NotNull
    public final List<MediaInputType> component3() {
        return this.mediaInputTypes;
    }

    @NotNull
    public final GalleryInput copy(boolean multiSelect, boolean shouldUseRealFileNameForPdf, @NotNull List<? extends MediaInputType> mediaInputTypes) {
        Intrinsics.checkNotNullParameter(mediaInputTypes, "mediaInputTypes");
        return new GalleryInput(multiSelect, shouldUseRealFileNameForPdf, mediaInputTypes);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GalleryInput)) {
            return false;
        }
        GalleryInput galleryInput = (GalleryInput) other;
        return this.multiSelect == galleryInput.multiSelect && this.shouldUseRealFileNameForPdf == galleryInput.shouldUseRealFileNameForPdf && Intrinsics.areEqual(this.mediaInputTypes, galleryInput.mediaInputTypes);
    }

    @NotNull
    public final List<MediaInputType> getMediaInputTypes() {
        return this.mediaInputTypes;
    }

    public final boolean getMultiSelect() {
        return this.multiSelect;
    }

    public final boolean getShouldUseRealFileNameForPdf() {
        return this.shouldUseRealFileNameForPdf;
    }

    public int hashCode() {
        return (((AbstractC2394o.m11299a(this.multiSelect) * 31) + AbstractC2394o.m11299a(this.shouldUseRealFileNameForPdf)) * 31) + this.mediaInputTypes.hashCode();
    }

    @NotNull
    public String toString() {
        return "GalleryInput(multiSelect=" + this.multiSelect + ", shouldUseRealFileNameForPdf=" + this.shouldUseRealFileNameForPdf + ", mediaInputTypes=" + this.mediaInputTypes + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GalleryInput(boolean z11, boolean z12, @NotNull List<? extends MediaInputType> mediaInputTypes) {
        Intrinsics.checkNotNullParameter(mediaInputTypes, "mediaInputTypes");
        this.multiSelect = z11;
        this.shouldUseRealFileNameForPdf = z12;
        this.mediaInputTypes = mediaInputTypes;
    }

    public /* synthetic */ GalleryInput(boolean z11, boolean z12, List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? false : z11, (i11 & 2) != 0 ? false : z12, (i11 & 4) != 0 ? CollectionsKt.listOf(MediaInputType.IMAGE) : list);
    }
}
