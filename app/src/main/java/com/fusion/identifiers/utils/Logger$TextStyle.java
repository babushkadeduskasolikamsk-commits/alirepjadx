package com.fusion.identifiers.utils;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, m57991d2 = {"com/fusion/identifiers/utils/Logger$TextStyle", "", "Lcom/fusion/identifiers/utils/Logger$TextStyle;", "", "styleCode", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getStyleCode", "()Ljava/lang/String;", "Companion", "a", "RESET", "BOLD", "ITALIC", "UNDERLINE", "BLINK", "INVERSE", "HIDDEN", "fusion-identifiers"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class Logger$TextStyle {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Logger$TextStyle[] $VALUES;

    @NotNull
    private final String styleCode;
    public static final Logger$TextStyle RESET = new Logger$TextStyle("RESET", 0, "\u001b[m");
    public static final Logger$TextStyle BOLD = new Logger$TextStyle("BOLD", 1, "\u001b[1m");
    public static final Logger$TextStyle ITALIC = new Logger$TextStyle("ITALIC", 2, "\u001b[3m");
    public static final Logger$TextStyle UNDERLINE = new Logger$TextStyle("UNDERLINE", 3, "\u001b[4m");
    public static final Logger$TextStyle BLINK = new Logger$TextStyle("BLINK", 4, "\u001b[5m");
    public static final Logger$TextStyle INVERSE = new Logger$TextStyle("INVERSE", 5, "\u001b[7m");
    public static final Logger$TextStyle HIDDEN = new Logger$TextStyle("HIDDEN", 6, "\u001b[8m");

    private static final /* synthetic */ Logger$TextStyle[] $values() {
        return new Logger$TextStyle[]{RESET, BOLD, ITALIC, UNDERLINE, BLINK, INVERSE, HIDDEN};
    }

    static {
        Logger$TextStyle[] logger$TextStyleArr$values = $values();
        $VALUES = logger$TextStyleArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(logger$TextStyleArr$values);
        INSTANCE = new Companion(null);
    }

    private Logger$TextStyle(String str, int i11, String str2) {
        this.styleCode = str2;
    }

    @NotNull
    public static EnumEntries<Logger$TextStyle> getEntries() {
        return $ENTRIES;
    }

    public static Logger$TextStyle valueOf(String str) {
        return (Logger$TextStyle) Enum.valueOf(Logger$TextStyle.class, str);
    }

    public static Logger$TextStyle[] values() {
        return (Logger$TextStyle[]) $VALUES.clone();
    }

    @NotNull
    public final String getStyleCode() {
        return this.styleCode;
    }
}
