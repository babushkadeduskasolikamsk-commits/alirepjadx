package com.fusion.nodes.standard;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m57991d2 = {"Lcom/fusion/nodes/standard/FontStyle;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "Regular", "Bold", "BoldItalic", "ExtraBoldItalic", "SemiBold", "Medium", "AliBold", "AliRegular", "AliLight", "fusion-engine_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public final class FontStyle {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FontStyle[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;
    public static final FontStyle Regular = new FontStyle("Regular", 0);
    public static final FontStyle Bold = new FontStyle("Bold", 1);
    public static final FontStyle BoldItalic = new FontStyle("BoldItalic", 2);
    public static final FontStyle ExtraBoldItalic = new FontStyle("ExtraBoldItalic", 3);
    public static final FontStyle SemiBold = new FontStyle("SemiBold", 4);
    public static final FontStyle Medium = new FontStyle("Medium", 5);
    public static final FontStyle AliBold = new FontStyle("AliBold", 6);
    public static final FontStyle AliRegular = new FontStyle("AliRegular", 7);
    public static final FontStyle AliLight = new FontStyle("AliLight", 8);

    /* renamed from: com.fusion.nodes.standard.FontStyle$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final FontStyle m33196a(Integer num) {
            return (num != null && num.intValue() == 0) ? FontStyle.Regular : (num != null && num.intValue() == 1) ? FontStyle.Bold : (num != null && num.intValue() == 2) ? FontStyle.ExtraBoldItalic : (num != null && num.intValue() == 3) ? FontStyle.BoldItalic : (num != null && num.intValue() == 4) ? FontStyle.SemiBold : (num != null && num.intValue() == 5) ? FontStyle.Medium : (num != null && num.intValue() == 6) ? FontStyle.AliBold : (num != null && num.intValue() == 7) ? FontStyle.AliRegular : (num != null && num.intValue() == 8) ? FontStyle.AliLight : FontStyle.Regular;
        }

        public Companion() {
        }
    }

    private static final /* synthetic */ FontStyle[] $values() {
        return new FontStyle[]{Regular, Bold, BoldItalic, ExtraBoldItalic, SemiBold, Medium, AliBold, AliRegular, AliLight};
    }

    static {
        FontStyle[] fontStyleArr$values = $values();
        $VALUES = fontStyleArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(fontStyleArr$values);
        INSTANCE = new Companion(null);
    }

    private FontStyle(String str, int i11) {
    }

    @NotNull
    public static EnumEntries<FontStyle> getEntries() {
        return $ENTRIES;
    }

    public static FontStyle valueOf(String str) {
        return (FontStyle) Enum.valueOf(FontStyle.class, str);
    }

    public static FontStyle[] values() {
        return (FontStyle[]) $VALUES.clone();
    }
}
