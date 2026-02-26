package com.aliexpress.framework.manager.shipTo;

import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0080\u0081\u0002\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0010B!\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\fj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001b¨\u0006\u001c"}, m57991d2 = {"Lcom/aliexpress/framework/manager/shipTo/JvCountry;", "", "", "isoCode", "ruName", "enName", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Ljava/util/Locale;", CommonUrlParts.LOCALE, "getNameForLocale", "(Ljava/util/Locale;)Ljava/lang/String;", "Ljava/lang/String;", "getIsoCode", "()Ljava/lang/String;", "Companion", "a", "ARMENIA", "AZERBAIJAN", "BELARUS", "GEORGIA", "KYRGYZSTAN", "KAZAKHSTAN", "MOLDOVA", "RUSSIA", "TURKMENISTAN", "TAJIKISTAN", "UZBEKISTAN", "shipto_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public final class JvCountry {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ JvCountry[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    @NotNull
    private final String enName;

    @NotNull
    private final String isoCode;

    @NotNull
    private final String ruName;
    public static final JvCountry ARMENIA = new JvCountry("ARMENIA", 0, "AM", "Армения", "Armenia");
    public static final JvCountry AZERBAIJAN = new JvCountry("AZERBAIJAN", 1, "AZ", "Азербайджан", "Azerbaijan");
    public static final JvCountry BELARUS = new JvCountry("BELARUS", 2, "BY", "Беларусь", "Belarus");
    public static final JvCountry GEORGIA = new JvCountry("GEORGIA", 3, "GE", "Грузия", "Georgia");
    public static final JvCountry KYRGYZSTAN = new JvCountry("KYRGYZSTAN", 4, "KG", "Кыргызстан", "Kyrgyzstan");
    public static final JvCountry KAZAKHSTAN = new JvCountry("KAZAKHSTAN", 5, "KZ", "Казахстан", "Kazakhstan");
    public static final JvCountry MOLDOVA = new JvCountry("MOLDOVA", 6, "MD", "Молдова", "Moldova");
    public static final JvCountry RUSSIA = new JvCountry("RUSSIA", 7, "RU", "Россия", "Russian Federation");
    public static final JvCountry TURKMENISTAN = new JvCountry("TURKMENISTAN", 8, "TM", "Туркменистан", "Turkmenistan");
    public static final JvCountry TAJIKISTAN = new JvCountry("TAJIKISTAN", 9, "TJ", "Таджикистан", "Tajikistan");
    public static final JvCountry UZBEKISTAN = new JvCountry("UZBEKISTAN", 10, "UZ", "Узбекистан", "Uzbekistan");

    /* renamed from: com.aliexpress.framework.manager.shipTo.JvCountry$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final JvCountry m29899a(String isoCode) {
            JvCountry next;
            Intrinsics.checkNotNullParameter(isoCode, "isoCode");
            Iterator<JvCountry> it = JvCountry.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.areEqual(next.getIsoCode(), isoCode)) {
                    break;
                }
            }
            return next;
        }

        public Companion() {
        }
    }

    private static final /* synthetic */ JvCountry[] $values() {
        return new JvCountry[]{ARMENIA, AZERBAIJAN, BELARUS, GEORGIA, KYRGYZSTAN, KAZAKHSTAN, MOLDOVA, RUSSIA, TURKMENISTAN, TAJIKISTAN, UZBEKISTAN};
    }

    static {
        JvCountry[] jvCountryArr$values = $values();
        $VALUES = jvCountryArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(jvCountryArr$values);
        INSTANCE = new Companion(null);
    }

    private JvCountry(String str, int i11, String str2, String str3, String str4) {
        this.isoCode = str2;
        this.ruName = str3;
        this.enName = str4;
    }

    @NotNull
    public static EnumEntries<JvCountry> getEntries() {
        return $ENTRIES;
    }

    public static JvCountry valueOf(String str) {
        return (JvCountry) Enum.valueOf(JvCountry.class, str);
    }

    public static JvCountry[] values() {
        return (JvCountry[]) $VALUES.clone();
    }

    @NotNull
    public final String getIsoCode() {
        return this.isoCode;
    }

    @NotNull
    public final String getNameForLocale(@NotNull Locale locale) {
        Intrinsics.checkNotNullParameter(locale, "locale");
        return (Intrinsics.areEqual(locale.getLanguage(), "ru") || Intrinsics.areEqual(locale.getLanguage(), "uz")) ? this.ruName : this.enName;
    }
}
