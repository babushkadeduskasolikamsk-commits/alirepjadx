package com.aliexpress.aer.core.analytics.aer.event.adjust;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, m57991d2 = {"Lcom/aliexpress/aer/core/analytics/aer/event/adjust/AdjustThirdPartyEvent;", "", "eventName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getEventName", "()Ljava/lang/String;", "ADD_TO_CART", "PURCHASE", "CONTENT_VIEW", "NEW_BUYER", "REGISTRATION", "OPEN_APP", "core-analytics_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public final class AdjustThirdPartyEvent {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AdjustThirdPartyEvent[] $VALUES;

    @NotNull
    private final String eventName;
    public static final AdjustThirdPartyEvent ADD_TO_CART = new AdjustThirdPartyEvent("ADD_TO_CART", 0, "add_to_cart");
    public static final AdjustThirdPartyEvent PURCHASE = new AdjustThirdPartyEvent("PURCHASE", 1, "purchase");
    public static final AdjustThirdPartyEvent CONTENT_VIEW = new AdjustThirdPartyEvent("CONTENT_VIEW", 2, "content_view");
    public static final AdjustThirdPartyEvent NEW_BUYER = new AdjustThirdPartyEvent("NEW_BUYER", 3, "new_buyer");
    public static final AdjustThirdPartyEvent REGISTRATION = new AdjustThirdPartyEvent("REGISTRATION", 4, "registration");
    public static final AdjustThirdPartyEvent OPEN_APP = new AdjustThirdPartyEvent("OPEN_APP", 5, "open_app");

    private static final /* synthetic */ AdjustThirdPartyEvent[] $values() {
        return new AdjustThirdPartyEvent[]{ADD_TO_CART, PURCHASE, CONTENT_VIEW, NEW_BUYER, REGISTRATION, OPEN_APP};
    }

    static {
        AdjustThirdPartyEvent[] adjustThirdPartyEventArr$values = $values();
        $VALUES = adjustThirdPartyEventArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(adjustThirdPartyEventArr$values);
    }

    private AdjustThirdPartyEvent(String str, int i11, String str2) {
        this.eventName = str2;
    }

    @NotNull
    public static EnumEntries<AdjustThirdPartyEvent> getEntries() {
        return $ENTRIES;
    }

    public static AdjustThirdPartyEvent valueOf(String str) {
        return (AdjustThirdPartyEvent) Enum.valueOf(AdjustThirdPartyEvent.class, str);
    }

    public static AdjustThirdPartyEvent[] values() {
        return (AdjustThirdPartyEvent[]) $VALUES.clone();
    }

    @NotNull
    public final String getEventName() {
        return this.eventName;
    }
}
