package ru.aliexpress.mixer.experimental.data.models;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m57991d2 = {"Lru/aliexpress/mixer/experimental/data/models/AsyncType;", "", "(Ljava/lang/String;I)V", "Disabled", "Immediately", "Displayed", "mixer_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes3.dex */
public final class AsyncType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AsyncType[] $VALUES;
    public static final AsyncType Disabled = new AsyncType("Disabled", 0);
    public static final AsyncType Immediately = new AsyncType("Immediately", 1);
    public static final AsyncType Displayed = new AsyncType("Displayed", 2);

    private static final /* synthetic */ AsyncType[] $values() {
        return new AsyncType[]{Disabled, Immediately, Displayed};
    }

    static {
        AsyncType[] asyncTypeArr$values = $values();
        $VALUES = asyncTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(asyncTypeArr$values);
    }

    private AsyncType(String str, int i11) {
    }

    @NotNull
    public static EnumEntries<AsyncType> getEntries() {
        return $ENTRIES;
    }

    public static AsyncType valueOf(String str) {
        return (AsyncType) Enum.valueOf(AsyncType.class, str);
    }

    public static AsyncType[] values() {
        return (AsyncType[]) $VALUES.clone();
    }
}
