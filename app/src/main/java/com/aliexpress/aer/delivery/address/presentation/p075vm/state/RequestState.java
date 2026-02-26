package com.aliexpress.aer.delivery.address.presentation.p075vm.state;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m57991d2 = {"Lcom/aliexpress/aer/delivery/address/presentation/vm/state/RequestState;", "", "<init>", "(Ljava/lang/String;I)V", "IDLE", "IN_PROGRESS", "module-delivery-address_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class RequestState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RequestState[] $VALUES;
    public static final RequestState IDLE = new RequestState("IDLE", 0);
    public static final RequestState IN_PROGRESS = new RequestState("IN_PROGRESS", 1);

    private static final /* synthetic */ RequestState[] $values() {
        return new RequestState[]{IDLE, IN_PROGRESS};
    }

    static {
        RequestState[] requestStateArr$values = $values();
        $VALUES = requestStateArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(requestStateArr$values);
    }

    private RequestState(String str, int i11) {
    }

    @NotNull
    public static EnumEntries<RequestState> getEntries() {
        return $ENTRIES;
    }

    public static RequestState valueOf(String str) {
        return (RequestState) Enum.valueOf(RequestState.class, str);
    }

    public static RequestState[] values() {
        return (RequestState[]) $VALUES.clone();
    }
}
