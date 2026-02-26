package com.aliexpress.aer.login.tools;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m57991d2 = {"Lcom/aliexpress/aer/login/tools/EntrySource;", "", "<init>", "(Ljava/lang/String;I)V", "LOGIN", "REGISTRATION", "module-login-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class EntrySource {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EntrySource[] $VALUES;
    public static final EntrySource LOGIN = new EntrySource("LOGIN", 0);
    public static final EntrySource REGISTRATION = new EntrySource("REGISTRATION", 1);

    private static final /* synthetic */ EntrySource[] $values() {
        return new EntrySource[]{LOGIN, REGISTRATION};
    }

    static {
        EntrySource[] entrySourceArr$values = $values();
        $VALUES = entrySourceArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(entrySourceArr$values);
    }

    private EntrySource(String str, int i11) {
    }

    @NotNull
    public static EnumEntries<EntrySource> getEntries() {
        return $ENTRIES;
    }

    public static EntrySource valueOf(String str) {
        return (EntrySource) Enum.valueOf(EntrySource.class, str);
    }

    public static EntrySource[] values() {
        return (EntrySource[]) $VALUES.clone();
    }
}
