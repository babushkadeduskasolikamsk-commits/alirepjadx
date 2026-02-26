package com.aliexpress.aer.reviews.product.data.plain.request;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Keep
@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0081\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/aliexpress/aer/reviews/product/data/plain/request/Recommendation;", "", "<init>", "(Ljava/lang/String;I)V", "UNDEFINED", "AGREE", "DISAGREE", "module-reviews_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class Recommendation {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Recommendation[] $VALUES;
    public static final Recommendation UNDEFINED = new Recommendation("UNDEFINED", 0);
    public static final Recommendation AGREE = new Recommendation("AGREE", 1);
    public static final Recommendation DISAGREE = new Recommendation("DISAGREE", 2);

    private static final /* synthetic */ Recommendation[] $values() {
        return new Recommendation[]{UNDEFINED, AGREE, DISAGREE};
    }

    static {
        Recommendation[] recommendationArr$values = $values();
        $VALUES = recommendationArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(recommendationArr$values);
    }

    private Recommendation(String str, int i11) {
    }

    @NotNull
    public static EnumEntries<Recommendation> getEntries() {
        return $ENTRIES;
    }

    public static Recommendation valueOf(String str) {
        return (Recommendation) Enum.valueOf(Recommendation.class, str);
    }

    public static Recommendation[] values() {
        return (Recommendation[]) $VALUES.clone();
    }
}
