package com.aliexpress.aer.core.mediapicker.model;

import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\n\u000b¨\u0006\f"}, m57991d2 = {"Lcom/aliexpress/aer/core/mediapicker/model/MediaResult;", "", "source", "Lcom/aliexpress/aer/core/mediapicker/model/MediaSource;", "<init>", "(Lcom/aliexpress/aer/core/mediapicker/model/MediaSource;)V", "getSource", "()Lcom/aliexpress/aer/core/mediapicker/model/MediaSource;", "Success", "Failed", "Lcom/aliexpress/aer/core/mediapicker/model/MediaResult$Failed;", "Lcom/aliexpress/aer/core/mediapicker/model/MediaResult$Success;", "core-mediapicker_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public abstract class MediaResult {

    @NotNull
    private final MediaSource source;

    @Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m57991d2 = {"Lcom/aliexpress/aer/core/mediapicker/model/MediaResult$Failed;", "Lcom/aliexpress/aer/core/mediapicker/model/MediaResult;", "source", "Lcom/aliexpress/aer/core/mediapicker/model/MediaSource;", "<init>", "(Lcom/aliexpress/aer/core/mediapicker/model/MediaSource;)V", "core-mediapicker_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class Failed extends MediaResult {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Failed(@NotNull MediaSource source) {
            super(source, null);
            Intrinsics.checkNotNullParameter(source, "source");
        }
    }

    @Metadata(m57990d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m57991d2 = {"Lcom/aliexpress/aer/core/mediapicker/model/MediaResult$Success;", "Lcom/aliexpress/aer/core/mediapicker/model/MediaResult;", AVFSCacheConstants.AVFS_FIlE_PATH_NAME, "", "Lcom/aliexpress/aer/core/mediapicker/model/MediaFile;", "source", "Lcom/aliexpress/aer/core/mediapicker/model/MediaSource;", "<init>", "(Ljava/util/List;Lcom/aliexpress/aer/core/mediapicker/model/MediaSource;)V", "getFiles", "()Ljava/util/List;", "core-mediapicker_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class Success extends MediaResult {

        @NotNull
        private final List<MediaFile> files;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(@NotNull List<MediaFile> files, @NotNull MediaSource source) {
            super(source, null);
            Intrinsics.checkNotNullParameter(files, "files");
            Intrinsics.checkNotNullParameter(source, "source");
            this.files = files;
        }

        @NotNull
        public final List<MediaFile> getFiles() {
            return this.files;
        }
    }

    public /* synthetic */ MediaResult(MediaSource mediaSource, DefaultConstructorMarker defaultConstructorMarker) {
        this(mediaSource);
    }

    @NotNull
    public final MediaSource getSource() {
        return this.source;
    }

    private MediaResult(MediaSource mediaSource) {
        this.source = mediaSource;
    }
}
