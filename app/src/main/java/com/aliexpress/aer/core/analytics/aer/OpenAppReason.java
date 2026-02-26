package com.aliexpress.aer.core.analytics.aer;

import com.adjust.sdk.Constants;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\u0004\u001a\u00020\u00038\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m57991d2 = {"Lcom/aliexpress/aer/core/analytics/aer/OpenAppReason;", "", "reason", "", "oldReason", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getReason$core_analytics_release", "()Ljava/lang/String;", "getOldReason$core_analytics_release$annotations", "()V", "getOldReason$core_analytics_release", "FromBackground", "FromIcon", "FromUrl", "FromUniversalLink", "FromPush", "core-analytics_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class OpenAppReason {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ OpenAppReason[] $VALUES;

    @NotNull
    private final String oldReason;

    @NotNull
    private final String reason;

    @Deprecated(message = "Remove after open_app_event_before_page_loading removing")
    public static final OpenAppReason FromBackground = new OpenAppReason("FromBackground", 0, "from_background", "from_background");
    public static final OpenAppReason FromIcon = new OpenAppReason("FromIcon", 1, "icon", "from_icon");
    public static final OpenAppReason FromUrl = new OpenAppReason("FromUrl", 2, "url", "from_url");
    public static final OpenAppReason FromUniversalLink = new OpenAppReason("FromUniversalLink", 3, "universal_link", "from_universal_link");
    public static final OpenAppReason FromPush = new OpenAppReason("FromPush", 4, Constants.PUSH, "from_push");

    private static final /* synthetic */ OpenAppReason[] $values() {
        return new OpenAppReason[]{FromBackground, FromIcon, FromUrl, FromUniversalLink, FromPush};
    }

    static {
        OpenAppReason[] openAppReasonArr$values = $values();
        $VALUES = openAppReasonArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(openAppReasonArr$values);
    }

    private OpenAppReason(String str, int i11, String str2, String str3) {
        this.reason = str2;
        this.oldReason = str3;
    }

    @NotNull
    public static EnumEntries<OpenAppReason> getEntries() {
        return $ENTRIES;
    }

    @Deprecated(message = "Remove after open_app_event_before_page_loading removing")
    public static /* synthetic */ void getOldReason$core_analytics_release$annotations() {
    }

    public static OpenAppReason valueOf(String str) {
        return (OpenAppReason) Enum.valueOf(OpenAppReason.class, str);
    }

    public static OpenAppReason[] values() {
        return (OpenAppReason[]) $VALUES.clone();
    }

    @NotNull
    /* renamed from: getOldReason$core_analytics_release, reason: from getter */
    public final String getOldReason() {
        return this.oldReason;
    }

    @NotNull
    /* renamed from: getReason$core_analytics_release, reason: from getter */
    public final String getReason() {
        return this.reason;
    }
}
