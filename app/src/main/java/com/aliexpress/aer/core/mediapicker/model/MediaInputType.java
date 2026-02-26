package com.aliexpress.aer.core.mediapicker.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m57991d2 = {"Lcom/aliexpress/aer/core/mediapicker/model/MediaInputType;", "", "type", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getType", "()Ljava/lang/String;", "UNSPECIFIED", "IMAGE", "VIDEO", "PDF", "core-mediapicker_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class MediaInputType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MediaInputType[] $VALUES;

    @NotNull
    private final String type;
    public static final MediaInputType UNSPECIFIED = new MediaInputType("UNSPECIFIED", 0, "*/*");
    public static final MediaInputType IMAGE = new MediaInputType("IMAGE", 1, "image/*");
    public static final MediaInputType VIDEO = new MediaInputType("VIDEO", 2, "video/*");
    public static final MediaInputType PDF = new MediaInputType("PDF", 3, "application/pdf");

    private static final /* synthetic */ MediaInputType[] $values() {
        return new MediaInputType[]{UNSPECIFIED, IMAGE, VIDEO, PDF};
    }

    static {
        MediaInputType[] mediaInputTypeArr$values = $values();
        $VALUES = mediaInputTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(mediaInputTypeArr$values);
    }

    private MediaInputType(String str, int i11, String str2) {
        this.type = str2;
    }

    @NotNull
    public static EnumEntries<MediaInputType> getEntries() {
        return $ENTRIES;
    }

    public static MediaInputType valueOf(String str) {
        return (MediaInputType) Enum.valueOf(MediaInputType.class, str);
    }

    public static MediaInputType[] values() {
        return (MediaInputType[]) $VALUES.clone();
    }

    @NotNull
    public final String getType() {
        return this.type;
    }
}
