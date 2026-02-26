package com.aliexpress.aer.reviews.product.viewmodel.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/aliexpress/aer/reviews/product/viewmodel/model/PrepareProblem;", "", "<init>", "(Ljava/lang/String;I)V", "LOW_RESOLUTION", "UNSUPPORTED_ASPECT_RATE", "COUNT_LIMIT", "module-reviews_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class PrepareProblem {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PrepareProblem[] $VALUES;
    public static final PrepareProblem LOW_RESOLUTION = new PrepareProblem("LOW_RESOLUTION", 0);
    public static final PrepareProblem UNSUPPORTED_ASPECT_RATE = new PrepareProblem("UNSUPPORTED_ASPECT_RATE", 1);
    public static final PrepareProblem COUNT_LIMIT = new PrepareProblem("COUNT_LIMIT", 2);

    private static final /* synthetic */ PrepareProblem[] $values() {
        return new PrepareProblem[]{LOW_RESOLUTION, UNSUPPORTED_ASPECT_RATE, COUNT_LIMIT};
    }

    static {
        PrepareProblem[] prepareProblemArr$values = $values();
        $VALUES = prepareProblemArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(prepareProblemArr$values);
    }

    private PrepareProblem(String str, int i11) {
    }

    @NotNull
    public static EnumEntries<PrepareProblem> getEntries() {
        return $ENTRIES;
    }

    public static PrepareProblem valueOf(String str) {
        return (PrepareProblem) Enum.valueOf(PrepareProblem.class, str);
    }

    public static PrepareProblem[] values() {
        return (PrepareProblem[]) $VALUES.clone();
    }
}
