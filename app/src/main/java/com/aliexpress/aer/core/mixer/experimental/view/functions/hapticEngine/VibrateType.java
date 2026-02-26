package com.aliexpress.aer.core.mixer.experimental.view.functions.hapticEngine;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m57991d2 = {"Lcom/aliexpress/aer/core/mixer/experimental/view/functions/hapticEngine/VibrateType;", "", "<init>", "(Ljava/lang/String;I)V", "SUCCESS", "WARNING", "ERROR", "IMPACT", "core-mixer_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class VibrateType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ VibrateType[] $VALUES;
    public static final VibrateType SUCCESS = new VibrateType("SUCCESS", 0);
    public static final VibrateType WARNING = new VibrateType("WARNING", 1);
    public static final VibrateType ERROR = new VibrateType("ERROR", 2);
    public static final VibrateType IMPACT = new VibrateType("IMPACT", 3);

    private static final /* synthetic */ VibrateType[] $values() {
        return new VibrateType[]{SUCCESS, WARNING, ERROR, IMPACT};
    }

    static {
        VibrateType[] vibrateTypeArr$values = $values();
        $VALUES = vibrateTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(vibrateTypeArr$values);
    }

    private VibrateType(String str, int i11) {
    }

    @NotNull
    public static EnumEntries<VibrateType> getEntries() {
        return $ENTRIES;
    }

    public static VibrateType valueOf(String str) {
        return (VibrateType) Enum.valueOf(VibrateType.class, str);
    }

    public static VibrateType[] values() {
        return (VibrateType[]) $VALUES.clone();
    }
}
