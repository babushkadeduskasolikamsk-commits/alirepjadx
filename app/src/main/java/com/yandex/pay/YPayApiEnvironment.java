package com.yandex.pay;

import com.yandex.pay.core.utils.annotation.PublicApi;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@PublicApi
@kotlin.Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m57991d2 = {"Lcom/yandex/pay/YPayApiEnvironment;", "", "<init>", "(Ljava/lang/String;I)V", "PROD", "SANDBOX", "public-api-pay_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class YPayApiEnvironment {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ YPayApiEnvironment[] $VALUES;
    public static final YPayApiEnvironment PROD = new YPayApiEnvironment("PROD", 0);
    public static final YPayApiEnvironment SANDBOX = new YPayApiEnvironment("SANDBOX", 1);

    private static final /* synthetic */ YPayApiEnvironment[] $values() {
        return new YPayApiEnvironment[]{PROD, SANDBOX};
    }

    static {
        YPayApiEnvironment[] yPayApiEnvironmentArr$values = $values();
        $VALUES = yPayApiEnvironmentArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(yPayApiEnvironmentArr$values);
    }

    private YPayApiEnvironment(String str, int i11) {
    }

    @NotNull
    public static EnumEntries<YPayApiEnvironment> getEntries() {
        return $ENTRIES;
    }

    public static YPayApiEnvironment valueOf(String str) {
        return (YPayApiEnvironment) Enum.valueOf(YPayApiEnvironment.class, str);
    }

    public static YPayApiEnvironment[] values() {
        return (YPayApiEnvironment[]) $VALUES.clone();
    }
}
