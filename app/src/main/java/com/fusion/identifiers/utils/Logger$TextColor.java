package com.fusion.identifiers.utils;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0018\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001a¨\u0006\u001b"}, m57991d2 = {"com/fusion/identifiers/utils/Logger$TextColor", "", "Lcom/fusion/identifiers/utils/Logger$TextColor;", "", "colorCode", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getColorCode", "()Ljava/lang/String;", "BLACK", "RED", "GREEN", "YELLOW", "BLUE", "MAGENTA", "CYAN", "WHITE", "RESET", "BRIGHT_BLACK", "BRIGHT_RED", "BRIGHT_GREEN", "BRIGHT_YELLOW", "BRIGHT_BLUE", "BRIGHT_MAGENTA", "BRIGHT_CYAN", "BRIGHT_WHITE", "fusion-identifiers"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class Logger$TextColor {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Logger$TextColor[] $VALUES;

    @NotNull
    private final String colorCode;
    public static final Logger$TextColor BLACK = new Logger$TextColor("BLACK", 0, "\u001b[30m");
    public static final Logger$TextColor RED = new Logger$TextColor("RED", 1, "\u001b[31m");
    public static final Logger$TextColor GREEN = new Logger$TextColor("GREEN", 2, "\u001b[32m");
    public static final Logger$TextColor YELLOW = new Logger$TextColor("YELLOW", 3, "\u001b[33m");
    public static final Logger$TextColor BLUE = new Logger$TextColor("BLUE", 4, "\u001b[34m");
    public static final Logger$TextColor MAGENTA = new Logger$TextColor("MAGENTA", 5, "\u001b[35m");
    public static final Logger$TextColor CYAN = new Logger$TextColor("CYAN", 6, "\u001b[36m");
    public static final Logger$TextColor WHITE = new Logger$TextColor("WHITE", 7, "\u001b[37m");
    public static final Logger$TextColor RESET = new Logger$TextColor("RESET", 8, "\u001b[39m");
    public static final Logger$TextColor BRIGHT_BLACK = new Logger$TextColor("BRIGHT_BLACK", 9, "\u001b[90m");
    public static final Logger$TextColor BRIGHT_RED = new Logger$TextColor("BRIGHT_RED", 10, "\u001b[91m");
    public static final Logger$TextColor BRIGHT_GREEN = new Logger$TextColor("BRIGHT_GREEN", 11, "\u001b[92m");
    public static final Logger$TextColor BRIGHT_YELLOW = new Logger$TextColor("BRIGHT_YELLOW", 12, "\u001b[93m");
    public static final Logger$TextColor BRIGHT_BLUE = new Logger$TextColor("BRIGHT_BLUE", 13, "\u001b[94m");
    public static final Logger$TextColor BRIGHT_MAGENTA = new Logger$TextColor("BRIGHT_MAGENTA", 14, "\u001b[95m");
    public static final Logger$TextColor BRIGHT_CYAN = new Logger$TextColor("BRIGHT_CYAN", 15, "\u001b[96m");
    public static final Logger$TextColor BRIGHT_WHITE = new Logger$TextColor("BRIGHT_WHITE", 16, "\u001b[97m");

    private static final /* synthetic */ Logger$TextColor[] $values() {
        return new Logger$TextColor[]{BLACK, RED, GREEN, YELLOW, BLUE, MAGENTA, CYAN, WHITE, RESET, BRIGHT_BLACK, BRIGHT_RED, BRIGHT_GREEN, BRIGHT_YELLOW, BRIGHT_BLUE, BRIGHT_MAGENTA, BRIGHT_CYAN, BRIGHT_WHITE};
    }

    static {
        Logger$TextColor[] logger$TextColorArr$values = $values();
        $VALUES = logger$TextColorArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(logger$TextColorArr$values);
    }

    private Logger$TextColor(String str, int i11, String str2) {
        this.colorCode = str2;
    }

    @NotNull
    public static EnumEntries<Logger$TextColor> getEntries() {
        return $ENTRIES;
    }

    public static Logger$TextColor valueOf(String str) {
        return (Logger$TextColor) Enum.valueOf(Logger$TextColor.class, str);
    }

    public static Logger$TextColor[] values() {
        return (Logger$TextColor[]) $VALUES.clone();
    }

    @NotNull
    public final String getColorCode() {
        return this.colorCode;
    }
}
