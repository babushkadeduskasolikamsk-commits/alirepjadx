package com.aliexpress.aer.reviews.product.data.pojo;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Keep
@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0081\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m57991d2 = {"Lcom/aliexpress/aer/reviews/product/data/pojo/DetailizationState;", "", "<init>", "(Ljava/lang/String;I)V", "UNDEFINED", "DEFAULT", "CURRENT_SCREEN", "NEW_SCREEN", "module-reviews_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class DetailizationState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DetailizationState[] $VALUES;
    public static final DetailizationState UNDEFINED = new DetailizationState("UNDEFINED", 0);
    public static final DetailizationState DEFAULT = new DetailizationState("DEFAULT", 1);
    public static final DetailizationState CURRENT_SCREEN = new DetailizationState("CURRENT_SCREEN", 2);
    public static final DetailizationState NEW_SCREEN = new DetailizationState("NEW_SCREEN", 3);

    private static final /* synthetic */ DetailizationState[] $values() {
        return new DetailizationState[]{UNDEFINED, DEFAULT, CURRENT_SCREEN, NEW_SCREEN};
    }

    static {
        DetailizationState[] detailizationStateArr$values = $values();
        $VALUES = detailizationStateArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(detailizationStateArr$values);
    }

    private DetailizationState(String str, int i11) {
    }

    @NotNull
    public static EnumEntries<DetailizationState> getEntries() {
        return $ENTRIES;
    }

    public static DetailizationState valueOf(String str) {
        return (DetailizationState) Enum.valueOf(DetailizationState.class, str);
    }

    public static DetailizationState[] values() {
        return (DetailizationState[]) $VALUES.clone();
    }
}
