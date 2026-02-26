package com.aliexpress.aer.core.network.model.request.parts;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/model/request/parts/Options;", "", "<init>", "(Ljava/lang/String;I)V", "NO_REDIRECT", "SKIP_AUTHORIZATION", "SKIP_RETRY", "UNIQUE", "core-network_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public final class Options {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Options[] $VALUES;
    public static final Options NO_REDIRECT = new Options("NO_REDIRECT", 0);
    public static final Options SKIP_AUTHORIZATION = new Options("SKIP_AUTHORIZATION", 1);
    public static final Options SKIP_RETRY = new Options("SKIP_RETRY", 2);
    public static final Options UNIQUE = new Options("UNIQUE", 3);

    private static final /* synthetic */ Options[] $values() {
        return new Options[]{NO_REDIRECT, SKIP_AUTHORIZATION, SKIP_RETRY, UNIQUE};
    }

    static {
        Options[] optionsArr$values = $values();
        $VALUES = optionsArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(optionsArr$values);
    }

    private Options(String str, int i11) {
    }

    @NotNull
    public static EnumEntries<Options> getEntries() {
        return $ENTRIES;
    }

    public static Options valueOf(String str) {
        return (Options) Enum.valueOf(Options.class, str);
    }

    public static Options[] values() {
        return (Options[]) $VALUES.clone();
    }
}
