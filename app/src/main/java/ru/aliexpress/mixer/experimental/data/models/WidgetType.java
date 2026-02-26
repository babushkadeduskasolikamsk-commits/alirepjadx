package ru.aliexpress.mixer.experimental.data.models;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m57991d2 = {"Lru/aliexpress/mixer/experimental/data/models/WidgetType;", "", "(Ljava/lang/String;I)V", "FUSION", "ERROR", "UNKNOWN", "mixer_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes6.dex */
public final class WidgetType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ WidgetType[] $VALUES;
    public static final WidgetType FUSION = new WidgetType("FUSION", 0);
    public static final WidgetType ERROR = new WidgetType("ERROR", 1);
    public static final WidgetType UNKNOWN = new WidgetType("UNKNOWN", 2);

    private static final /* synthetic */ WidgetType[] $values() {
        return new WidgetType[]{FUSION, ERROR, UNKNOWN};
    }

    static {
        WidgetType[] widgetTypeArr$values = $values();
        $VALUES = widgetTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(widgetTypeArr$values);
    }

    private WidgetType(String str, int i11) {
    }

    @NotNull
    public static EnumEntries<WidgetType> getEntries() {
        return $ENTRIES;
    }

    public static WidgetType valueOf(String str) {
        return (WidgetType) Enum.valueOf(WidgetType.class, str);
    }

    public static WidgetType[] values() {
        return (WidgetType[]) $VALUES.clone();
    }
}
