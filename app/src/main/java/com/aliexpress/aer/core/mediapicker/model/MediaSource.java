package com.aliexpress.aer.core.mediapicker.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/aliexpress/aer/core/mediapicker/model/MediaSource;", "", "<init>", "(Ljava/lang/String;I)V", "GALLERY", "CAMERA", "FILE_EXPLORER", "core-mediapicker_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class MediaSource {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MediaSource[] $VALUES;
    public static final MediaSource GALLERY = new MediaSource("GALLERY", 0);
    public static final MediaSource CAMERA = new MediaSource("CAMERA", 1);
    public static final MediaSource FILE_EXPLORER = new MediaSource("FILE_EXPLORER", 2);

    private static final /* synthetic */ MediaSource[] $values() {
        return new MediaSource[]{GALLERY, CAMERA, FILE_EXPLORER};
    }

    static {
        MediaSource[] mediaSourceArr$values = $values();
        $VALUES = mediaSourceArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(mediaSourceArr$values);
    }

    private MediaSource(String str, int i11) {
    }

    @NotNull
    public static EnumEntries<MediaSource> getEntries() {
        return $ENTRIES;
    }

    public static MediaSource valueOf(String str) {
        return (MediaSource) Enum.valueOf(MediaSource.class, str);
    }

    public static MediaSource[] values() {
        return (MediaSource[]) $VALUES.clone();
    }
}
