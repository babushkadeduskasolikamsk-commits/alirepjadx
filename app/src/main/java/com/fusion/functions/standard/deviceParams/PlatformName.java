package com.fusion.functions.standard.deviceParams;

import io.appmetrica.analytics.coreutils.internal.system.ConstantDeviceInfo;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m57991d2 = {"Lcom/fusion/functions/standard/deviceParams/PlatformName;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "ANDROID", "IOS", "JVM", "fusion-engine_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public final class PlatformName {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PlatformName[] $VALUES;
    public static final PlatformName ANDROID = new PlatformName("ANDROID", 0, ConstantDeviceInfo.APP_PLATFORM);
    public static final PlatformName IOS = new PlatformName("IOS", 1, "ios");
    public static final PlatformName JVM = new PlatformName("JVM", 2, "jvm");

    @NotNull
    private final String value;

    private static final /* synthetic */ PlatformName[] $values() {
        return new PlatformName[]{ANDROID, IOS, JVM};
    }

    static {
        PlatformName[] platformNameArr$values = $values();
        $VALUES = platformNameArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(platformNameArr$values);
    }

    private PlatformName(String str, int i11, String str2) {
        this.value = str2;
    }

    @NotNull
    public static EnumEntries<PlatformName> getEntries() {
        return $ENTRIES;
    }

    public static PlatformName valueOf(String str) {
        return (PlatformName) Enum.valueOf(PlatformName.class, str);
    }

    public static PlatformName[] values() {
        return (PlatformName[]) $VALUES.clone();
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
