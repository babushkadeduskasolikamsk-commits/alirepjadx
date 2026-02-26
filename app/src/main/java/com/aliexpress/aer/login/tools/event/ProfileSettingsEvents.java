package com.aliexpress.aer.login.tools.event;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m57991d2 = {"Lcom/aliexpress/aer/login/tools/event/ProfileSettingsEvents;", "", "<init>", "(Ljava/lang/String;I)V", "", "eventId", "I", "getEventId", "()I", "Companion", "a", "CHANGE_EMAIL", "CHANGE_PHONE", "BIND_EMAIL", "BIND_PHONE", "module-login-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class ProfileSettingsEvents {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ProfileSettingsEvents[] $VALUES;

    @NotNull
    public static final String NAME = "ProfileSettingsEvent";
    private final int eventId = ordinal() + 1;
    public static final ProfileSettingsEvents CHANGE_EMAIL = new ProfileSettingsEvents("CHANGE_EMAIL", 0);
    public static final ProfileSettingsEvents CHANGE_PHONE = new ProfileSettingsEvents("CHANGE_PHONE", 1);
    public static final ProfileSettingsEvents BIND_EMAIL = new ProfileSettingsEvents("BIND_EMAIL", 2);
    public static final ProfileSettingsEvents BIND_PHONE = new ProfileSettingsEvents("BIND_PHONE", 3);

    private static final /* synthetic */ ProfileSettingsEvents[] $values() {
        return new ProfileSettingsEvents[]{CHANGE_EMAIL, CHANGE_PHONE, BIND_EMAIL, BIND_PHONE};
    }

    static {
        ProfileSettingsEvents[] profileSettingsEventsArr$values = $values();
        $VALUES = profileSettingsEventsArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(profileSettingsEventsArr$values);
        INSTANCE = new Companion(null);
    }

    private ProfileSettingsEvents(String str, int i11) {
    }

    @NotNull
    public static EnumEntries<ProfileSettingsEvents> getEntries() {
        return $ENTRIES;
    }

    public static ProfileSettingsEvents valueOf(String str) {
        return (ProfileSettingsEvents) Enum.valueOf(ProfileSettingsEvents.class, str);
    }

    public static ProfileSettingsEvents[] values() {
        return (ProfileSettingsEvents[]) $VALUES.clone();
    }

    public final int getEventId() {
        return this.eventId;
    }
}
