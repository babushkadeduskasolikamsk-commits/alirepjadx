package com.aliexpress.aer.kernel.design.recyclerview.adapters;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m57991d2 = {"com/aliexpress/aer/kernel/design/recyclerview/adapters/FooterRowViewHolder$State", "", "Lcom/aliexpress/aer/kernel/design/recyclerview/adapters/FooterRowViewHolder$State;", "<init>", "(Ljava/lang/String;I)V", "NONE", "LOADING", "ERROR", "DEFAULT", "core-design_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class FooterRowViewHolder$State {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FooterRowViewHolder$State[] $VALUES;
    public static final FooterRowViewHolder$State NONE = new FooterRowViewHolder$State("NONE", 0);
    public static final FooterRowViewHolder$State LOADING = new FooterRowViewHolder$State("LOADING", 1);
    public static final FooterRowViewHolder$State ERROR = new FooterRowViewHolder$State("ERROR", 2);
    public static final FooterRowViewHolder$State DEFAULT = new FooterRowViewHolder$State("DEFAULT", 3);

    private static final /* synthetic */ FooterRowViewHolder$State[] $values() {
        return new FooterRowViewHolder$State[]{NONE, LOADING, ERROR, DEFAULT};
    }

    static {
        FooterRowViewHolder$State[] footerRowViewHolder$StateArr$values = $values();
        $VALUES = footerRowViewHolder$StateArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(footerRowViewHolder$StateArr$values);
    }

    private FooterRowViewHolder$State(String str, int i11) {
    }

    @NotNull
    public static EnumEntries<FooterRowViewHolder$State> getEntries() {
        return $ENTRIES;
    }

    public static FooterRowViewHolder$State valueOf(String str) {
        return (FooterRowViewHolder$State) Enum.valueOf(FooterRowViewHolder$State.class, str);
    }

    public static FooterRowViewHolder$State[] values() {
        return (FooterRowViewHolder$State[]) $VALUES.clone();
    }
}
