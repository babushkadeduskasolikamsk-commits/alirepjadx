package com.yandex.pay.core.network.common;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/yandex/pay/core/network/common/NetworkName;", "", "<init>", "(Ljava/lang/String;I)V", "Pay", "Trust", "MobPayment", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class NetworkName {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ NetworkName[] $VALUES;
    public static final NetworkName Pay = new NetworkName("Pay", 0);
    public static final NetworkName Trust = new NetworkName("Trust", 1);
    public static final NetworkName MobPayment = new NetworkName("MobPayment", 2);

    private static final /* synthetic */ NetworkName[] $values() {
        return new NetworkName[]{Pay, Trust, MobPayment};
    }

    static {
        NetworkName[] networkNameArr$values = $values();
        $VALUES = networkNameArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(networkNameArr$values);
    }

    private NetworkName(String str, int i11) {
    }

    @NotNull
    public static EnumEntries<NetworkName> getEntries() {
        return $ENTRIES;
    }

    public static NetworkName valueOf(String str) {
        return (NetworkName) Enum.valueOf(NetworkName.class, str);
    }

    public static NetworkName[] values() {
        return (NetworkName[]) $VALUES.clone();
    }
}
