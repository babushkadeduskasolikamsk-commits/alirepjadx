package ru.mail.libverify.platform.core;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, m57991d2 = {"Lru/mail/libverify/platform/core/ServiceType;", "", "(Ljava/lang/String;I)V", "Huawei", "Firebase", "platform-core_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes3.dex */
public final class ServiceType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ServiceType[] $VALUES;
    public static final ServiceType Huawei = new ServiceType("Huawei", 0);
    public static final ServiceType Firebase = new ServiceType("Firebase", 1);

    private static final /* synthetic */ ServiceType[] $values() {
        return new ServiceType[]{Huawei, Firebase};
    }

    static {
        ServiceType[] serviceTypeArr$values = $values();
        $VALUES = serviceTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(serviceTypeArr$values);
    }

    private ServiceType(String str, int i11) {
    }

    @NotNull
    public static EnumEntries<ServiceType> getEntries() {
        return $ENTRIES;
    }

    public static ServiceType valueOf(String str) {
        return (ServiceType) Enum.valueOf(ServiceType.class, str);
    }

    public static ServiceType[] values() {
        return (ServiceType[]) $VALUES.clone();
    }
}
