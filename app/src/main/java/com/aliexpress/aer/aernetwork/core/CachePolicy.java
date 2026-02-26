package com.aliexpress.aer.aernetwork.core;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m57991d2 = {"Lcom/aliexpress/aer/aernetwork/core/CachePolicy;", "", "<init>", "(Ljava/lang/String;I)V", "DEFAULT", "IGNORE_CACHE", "CACHE_OR_LOAD", "CACHE_OR_FAIL", "aernetwork_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public final class CachePolicy {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CachePolicy[] $VALUES;
    public static final CachePolicy DEFAULT = new CachePolicy("DEFAULT", 0);
    public static final CachePolicy IGNORE_CACHE = new CachePolicy("IGNORE_CACHE", 1);
    public static final CachePolicy CACHE_OR_LOAD = new CachePolicy("CACHE_OR_LOAD", 2);
    public static final CachePolicy CACHE_OR_FAIL = new CachePolicy("CACHE_OR_FAIL", 3);

    private static final /* synthetic */ CachePolicy[] $values() {
        return new CachePolicy[]{DEFAULT, IGNORE_CACHE, CACHE_OR_LOAD, CACHE_OR_FAIL};
    }

    static {
        CachePolicy[] cachePolicyArr$values = $values();
        $VALUES = cachePolicyArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(cachePolicyArr$values);
    }

    private CachePolicy(String str, int i11) {
    }

    @NotNull
    public static EnumEntries<CachePolicy> getEntries() {
        return $ENTRIES;
    }

    public static CachePolicy valueOf(String str) {
        return (CachePolicy) Enum.valueOf(CachePolicy.class, str);
    }

    public static CachePolicy[] values() {
        return (CachePolicy[]) $VALUES.clone();
    }
}
