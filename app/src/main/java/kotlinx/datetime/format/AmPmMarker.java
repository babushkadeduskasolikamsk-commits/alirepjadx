package kotlinx.datetime.format;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, m57991d2 = {"Lkotlinx/datetime/format/AmPmMarker;", "", "(Ljava/lang/String;I)V", "AM", "PM", "kotlinx-datetime"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes6.dex */
public final class AmPmMarker {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AmPmMarker[] $VALUES;

    /* renamed from: AM */
    public static final AmPmMarker f53856AM = new AmPmMarker("AM", 0);

    /* renamed from: PM */
    public static final AmPmMarker f53857PM = new AmPmMarker("PM", 1);

    private static final /* synthetic */ AmPmMarker[] $values() {
        return new AmPmMarker[]{f53856AM, f53857PM};
    }

    static {
        AmPmMarker[] amPmMarkerArr$values = $values();
        $VALUES = amPmMarkerArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(amPmMarkerArr$values);
    }

    private AmPmMarker(String str, int i11) {
    }

    @NotNull
    public static EnumEntries<AmPmMarker> getEntries() {
        return $ENTRIES;
    }

    public static AmPmMarker valueOf(String str) {
        return (AmPmMarker) Enum.valueOf(AmPmMarker.class, str);
    }

    public static AmPmMarker[] values() {
        return (AmPmMarker[]) $VALUES.clone();
    }
}
