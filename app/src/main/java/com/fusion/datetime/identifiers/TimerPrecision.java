package com.fusion.datetime.identifiers;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m57991d2 = {"Lcom/fusion/datetime/identifiers/TimerPrecision;", "", "code", "", "(Ljava/lang/String;II)V", "getCode", "()I", "Seconds", "Minutes", "datetime-identifiers_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class TimerPrecision {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TimerPrecision[] $VALUES;
    private final int code;
    public static final TimerPrecision Seconds = new TimerPrecision("Seconds", 0, 0);
    public static final TimerPrecision Minutes = new TimerPrecision("Minutes", 1, 1);

    private static final /* synthetic */ TimerPrecision[] $values() {
        return new TimerPrecision[]{Seconds, Minutes};
    }

    static {
        TimerPrecision[] timerPrecisionArr$values = $values();
        $VALUES = timerPrecisionArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(timerPrecisionArr$values);
    }

    private TimerPrecision(String str, int i11, int i12) {
        this.code = i12;
    }

    @NotNull
    public static EnumEntries<TimerPrecision> getEntries() {
        return $ENTRIES;
    }

    public static TimerPrecision valueOf(String str) {
        return (TimerPrecision) Enum.valueOf(TimerPrecision.class, str);
    }

    public static TimerPrecision[] values() {
        return (TimerPrecision[]) $VALUES.clone();
    }

    public final int getCode() {
        return this.code;
    }
}
