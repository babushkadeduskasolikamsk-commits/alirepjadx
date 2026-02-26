package com.fusion.identifiers.utils;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0018\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001a¨\u0006\u001b"}, m57991d2 = {"com/fusion/identifiers/utils/Logger$BackgroundColor", "", "Lcom/fusion/identifiers/utils/Logger$BackgroundColor;", "", "colorCode", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getColorCode", "()Ljava/lang/String;", "BLACK", "RED", "GREEN", "YELLOW", "BLUE", "MAGENTA", "CYAN", "WHITE", "RESET", "BRIGHT_BLACK", "BRIGHT_RED", "BRIGHT_GREEN", "BRIGHT_YELLOW", "BRIGHT_BLUE", "BRIGHT_MAGENTA", "BRIGHT_CYAN", "BRIGHT_WHITE", "fusion-identifiers"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class Logger$BackgroundColor {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Logger$BackgroundColor[] $VALUES;

    @NotNull
    private final String colorCode;
    public static final Logger$BackgroundColor BLACK = new Logger$BackgroundColor("BLACK", 0, "\u001b[40m");
    public static final Logger$BackgroundColor RED = new Logger$BackgroundColor("RED", 1, "\u001b[41m");
    public static final Logger$BackgroundColor GREEN = new Logger$BackgroundColor("GREEN", 2, "\u001b[42m");
    public static final Logger$BackgroundColor YELLOW = new Logger$BackgroundColor("YELLOW", 3, "\u001b[43m");
    public static final Logger$BackgroundColor BLUE = new Logger$BackgroundColor("BLUE", 4, "\u001b[44m");
    public static final Logger$BackgroundColor MAGENTA = new Logger$BackgroundColor("MAGENTA", 5, "\u001b[45m");
    public static final Logger$BackgroundColor CYAN = new Logger$BackgroundColor("CYAN", 6, "\u001b[46m");
    public static final Logger$BackgroundColor WHITE = new Logger$BackgroundColor("WHITE", 7, "\u001b[47m");
    public static final Logger$BackgroundColor RESET = new Logger$BackgroundColor("RESET", 8, "\u001b[49m");
    public static final Logger$BackgroundColor BRIGHT_BLACK = new Logger$BackgroundColor("BRIGHT_BLACK", 9, "\u001b[100m");
    public static final Logger$BackgroundColor BRIGHT_RED = new Logger$BackgroundColor("BRIGHT_RED", 10, "\u001b[101m");
    public static final Logger$BackgroundColor BRIGHT_GREEN = new Logger$BackgroundColor("BRIGHT_GREEN", 11, "\u001b[102m");
    public static final Logger$BackgroundColor BRIGHT_YELLOW = new Logger$BackgroundColor("BRIGHT_YELLOW", 12, "\u001b[103m");
    public static final Logger$BackgroundColor BRIGHT_BLUE = new Logger$BackgroundColor("BRIGHT_BLUE", 13, "\u001b[104m");
    public static final Logger$BackgroundColor BRIGHT_MAGENTA = new Logger$BackgroundColor("BRIGHT_MAGENTA", 14, "\u001b[105m");
    public static final Logger$BackgroundColor BRIGHT_CYAN = new Logger$BackgroundColor("BRIGHT_CYAN", 15, "\u001b[106m");
    public static final Logger$BackgroundColor BRIGHT_WHITE = new Logger$BackgroundColor("BRIGHT_WHITE", 16, "\u001b[107m");

    private static final /* synthetic */ Logger$BackgroundColor[] $values() {
        return new Logger$BackgroundColor[]{BLACK, RED, GREEN, YELLOW, BLUE, MAGENTA, CYAN, WHITE, RESET, BRIGHT_BLACK, BRIGHT_RED, BRIGHT_GREEN, BRIGHT_YELLOW, BRIGHT_BLUE, BRIGHT_MAGENTA, BRIGHT_CYAN, BRIGHT_WHITE};
    }

    static {
        Logger$BackgroundColor[] logger$BackgroundColorArr$values = $values();
        $VALUES = logger$BackgroundColorArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(logger$BackgroundColorArr$values);
    }

    private Logger$BackgroundColor(String str, int i11, String str2) {
        this.colorCode = str2;
    }

    @NotNull
    public static EnumEntries<Logger$BackgroundColor> getEntries() {
        return $ENTRIES;
    }

    public static Logger$BackgroundColor valueOf(String str) {
        return (Logger$BackgroundColor) Enum.valueOf(Logger$BackgroundColor.class, str);
    }

    public static Logger$BackgroundColor[] values() {
        return (Logger$BackgroundColor[]) $VALUES.clone();
    }

    @NotNull
    public final String getColorCode() {
        return this.colorCode;
    }
}
