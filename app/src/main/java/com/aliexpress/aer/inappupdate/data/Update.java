package com.aliexpress.aer.inappupdate.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m57991d2 = {"Lcom/aliexpress/aer/inappupdate/data/Update;", "", "<init>", "(Ljava/lang/String;I)V", "FORCE", "SOFT", "module-inapp-update_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public final class Update {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Update[] $VALUES;
    public static final Update FORCE = new Update("FORCE", 0);
    public static final Update SOFT = new Update("SOFT", 1);

    private static final /* synthetic */ Update[] $values() {
        return new Update[]{FORCE, SOFT};
    }

    static {
        Update[] updateArr$values = $values();
        $VALUES = updateArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(updateArr$values);
    }

    private Update(String str, int i11) {
    }

    @NotNull
    public static EnumEntries<Update> getEntries() {
        return $ENTRIES;
    }

    public static Update valueOf(String str) {
        return (Update) Enum.valueOf(Update.class, str);
    }

    public static Update[] values() {
        return (Update[]) $VALUES.clone();
    }
}
