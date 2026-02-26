package com.yandex.pay.core.models;

import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m57991d2 = {"Lcom/yandex/pay/core/models/IntegrationRegion;", "", ExperimentGroupDO.COLUMN_KEY, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "RU", "UZ", "core-models_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class IntegrationRegion {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ IntegrationRegion[] $VALUES;

    /* renamed from: RU */
    public static final IntegrationRegion f40166RU = new IntegrationRegion("RU", 0, "ru");

    /* renamed from: UZ */
    public static final IntegrationRegion f40167UZ = new IntegrationRegion("UZ", 1, "uz");

    @NotNull
    private final String key;

    private static final /* synthetic */ IntegrationRegion[] $values() {
        return new IntegrationRegion[]{f40166RU, f40167UZ};
    }

    static {
        IntegrationRegion[] integrationRegionArr$values = $values();
        $VALUES = integrationRegionArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(integrationRegionArr$values);
    }

    private IntegrationRegion(String str, int i11, String str2) {
        this.key = str2;
    }

    @NotNull
    public static EnumEntries<IntegrationRegion> getEntries() {
        return $ENTRIES;
    }

    public static IntegrationRegion valueOf(String str) {
        return (IntegrationRegion) Enum.valueOf(IntegrationRegion.class, str);
    }

    public static IntegrationRegion[] values() {
        return (IntegrationRegion[]) $VALUES.clone();
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }
}
