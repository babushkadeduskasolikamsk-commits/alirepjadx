package androidx.room;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m57991d2 = {"androidx/room/FtsOptions$Order", "", "Landroidx/room/FtsOptions$Order;", "<init>", "(Ljava/lang/String;I)V", "ASC", "DESC", "room-common"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
/* loaded from: classes3.dex */
public final class FtsOptions$Order {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FtsOptions$Order[] $VALUES;
    public static final FtsOptions$Order ASC = new FtsOptions$Order("ASC", 0);
    public static final FtsOptions$Order DESC = new FtsOptions$Order("DESC", 1);

    private static final /* synthetic */ FtsOptions$Order[] $values() {
        return new FtsOptions$Order[]{ASC, DESC};
    }

    static {
        FtsOptions$Order[] ftsOptions$OrderArr$values = $values();
        $VALUES = ftsOptions$OrderArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(ftsOptions$OrderArr$values);
    }

    private FtsOptions$Order(String str, int i11) {
    }

    @NotNull
    public static EnumEntries<FtsOptions$Order> getEntries() {
        return $ENTRIES;
    }

    public static FtsOptions$Order valueOf(String str) {
        return (FtsOptions$Order) Enum.valueOf(FtsOptions$Order.class, str);
    }

    public static FtsOptions$Order[] values() {
        return (FtsOptions$Order[]) $VALUES.clone();
    }
}
