package com.aliexpress.aer.reviews.product.viewmodel.model;

import com.aliexpress.aer.core.mediapicker.model.MediaSource;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B3\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, m57991d2 = {"Lcom/aliexpress/aer/reviews/product/viewmodel/model/PhotoState;", "Ljava/io/Serializable;", "uploadedFilename", "", "uploadedUrl", "localFile", "mimeType", "mediaSource", "Lcom/aliexpress/aer/core/mediapicker/model/MediaSource;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/aliexpress/aer/core/mediapicker/model/MediaSource;)V", "getUploadedFilename", "()Ljava/lang/String;", "getUploadedUrl", "getLocalFile", "getMimeType", "getMediaSource", "()Lcom/aliexpress/aer/core/mediapicker/model/MediaSource;", "isNotUploaded", "", "()Z", "module-reviews_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class PhotoState implements Serializable {

    @NotNull
    private final String localFile;

    @NotNull
    private final MediaSource mediaSource;

    @NotNull
    private final String mimeType;

    @Nullable
    private final String uploadedFilename;

    @Nullable
    private final String uploadedUrl;

    public PhotoState(@Nullable String str, @Nullable String str2, @NotNull String localFile, @NotNull String mimeType, @NotNull MediaSource mediaSource) {
        Intrinsics.checkNotNullParameter(localFile, "localFile");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        Intrinsics.checkNotNullParameter(mediaSource, "mediaSource");
        this.uploadedFilename = str;
        this.uploadedUrl = str2;
        this.localFile = localFile;
        this.mimeType = mimeType;
        this.mediaSource = mediaSource;
    }

    @NotNull
    public final String getLocalFile() {
        return this.localFile;
    }

    @NotNull
    public final MediaSource getMediaSource() {
        return this.mediaSource;
    }

    @NotNull
    public final String getMimeType() {
        return this.mimeType;
    }

    @Nullable
    public final String getUploadedFilename() {
        return this.uploadedFilename;
    }

    @Nullable
    public final String getUploadedUrl() {
        return this.uploadedUrl;
    }

    public final boolean isNotUploaded() {
        return this.uploadedFilename == null || this.uploadedUrl == null;
    }
}
