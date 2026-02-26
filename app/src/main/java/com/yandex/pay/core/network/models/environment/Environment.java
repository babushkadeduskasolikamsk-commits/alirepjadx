package com.yandex.pay.core.network.models.environment;

import com.adjust.sdk.AdjustConfig;
import com.taobao.securityjni.SecretUtil;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/environment/Environment;", "", "environmentValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getEnvironmentValue", "()Ljava/lang/String;", SecretUtil.M_DEV, "SANDBOX", "PROD", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class Environment {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Environment[] $VALUES;

    @NotNull
    private final String environmentValue;
    public static final Environment DEV = new Environment(SecretUtil.M_DEV, 0, "testing");
    public static final Environment SANDBOX = new Environment("SANDBOX", 1, AdjustConfig.ENVIRONMENT_SANDBOX);
    public static final Environment PROD = new Environment("PROD", 2, AdjustConfig.ENVIRONMENT_PRODUCTION);

    private static final /* synthetic */ Environment[] $values() {
        return new Environment[]{DEV, SANDBOX, PROD};
    }

    static {
        Environment[] environmentArr$values = $values();
        $VALUES = environmentArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(environmentArr$values);
    }

    private Environment(String str, int i11, String str2) {
        this.environmentValue = str2;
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

    @NotNull
    public final String getEnvironmentValue() {
        return this.environmentValue;
    }
}
