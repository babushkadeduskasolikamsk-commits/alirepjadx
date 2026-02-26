package com.aliexpress.aer.core.network.shared.environment.data;

import com.taobao.securityjni.SecretUtil;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/shared/environment/data/Environment;", "", "<init>", "(Ljava/lang/String;I)V", "PROD", "STG", SecretUtil.M_DEV, "core-network-shared_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public final class Environment {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Environment[] $VALUES;
    public static final Environment PROD = new Environment("PROD", 0);
    public static final Environment STG = new Environment("STG", 1);
    public static final Environment DEV = new Environment(SecretUtil.M_DEV, 2);

    private static final /* synthetic */ Environment[] $values() {
        return new Environment[]{PROD, STG, DEV};
    }

    static {
        Environment[] environmentArr$values = $values();
        $VALUES = environmentArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(environmentArr$values);
    }

    private Environment(String str, int i11) {
    }

    @NotNull
    public static EnumEntries<Environment> getEntries() {
        return $ENTRIES;
    }

    public static Environment valueOf(String str) {
        return (Environment) Enum.valueOf(Environment.class, str);
    }

    public static Environment[] values() {
        return (Environment[]) $VALUES.clone();
    }
}
