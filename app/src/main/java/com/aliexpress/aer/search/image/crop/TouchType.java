package com.aliexpress.aer.search.image.crop;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m57991d2 = {"Lcom/aliexpress/aer/search/image/crop/TouchType;", "", "<init>", "(Ljava/lang/String;I)V", "TOP_LEFT", "TOP_RIGHT", "BOTTOM_LEFT", "BOTTOM_RIGHT", "LEFT", "TOP", "RIGHT", "BOTTOM", "CENTER", "module-aer-search-image_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class TouchType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TouchType[] $VALUES;
    public static final TouchType TOP_LEFT = new TouchType("TOP_LEFT", 0);
    public static final TouchType TOP_RIGHT = new TouchType("TOP_RIGHT", 1);
    public static final TouchType BOTTOM_LEFT = new TouchType("BOTTOM_LEFT", 2);
    public static final TouchType BOTTOM_RIGHT = new TouchType("BOTTOM_RIGHT", 3);
    public static final TouchType LEFT = new TouchType("LEFT", 4);
    public static final TouchType TOP = new TouchType("TOP", 5);
    public static final TouchType RIGHT = new TouchType("RIGHT", 6);
    public static final TouchType BOTTOM = new TouchType("BOTTOM", 7);
    public static final TouchType CENTER = new TouchType("CENTER", 8);

    private static final /* synthetic */ TouchType[] $values() {
        return new TouchType[]{TOP_LEFT, TOP_RIGHT, BOTTOM_LEFT, BOTTOM_RIGHT, LEFT, TOP, RIGHT, BOTTOM, CENTER};
    }

    static {
        TouchType[] touchTypeArr$values = $values();
        $VALUES = touchTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(touchTypeArr$values);
    }

    private TouchType(String str, int i11) {
    }

    @NotNull
    public static EnumEntries<TouchType> getEntries() {
        return $ENTRIES;
    }

    public static TouchType valueOf(String str) {
        return (TouchType) Enum.valueOf(TouchType.class, str);
    }

    public static TouchType[] values() {
        return (TouchType[]) $VALUES.clone();
    }
}
