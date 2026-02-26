package com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.utils;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/tools/ui/createNewPassword/utils/RuleStata;", "", "<init>", "(Ljava/lang/String;I)V", "DEFAULT", "ERROR", "VALID", "module-login-ui-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class RuleStata {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RuleStata[] $VALUES;
    public static final RuleStata DEFAULT = new RuleStata("DEFAULT", 0);
    public static final RuleStata ERROR = new RuleStata("ERROR", 1);
    public static final RuleStata VALID = new RuleStata("VALID", 2);

    private static final /* synthetic */ RuleStata[] $values() {
        return new RuleStata[]{DEFAULT, ERROR, VALID};
    }

    static {
        RuleStata[] ruleStataArr$values = $values();
        $VALUES = ruleStataArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(ruleStataArr$values);
    }

    private RuleStata(String str, int i11) {
    }

    @NotNull
    public static EnumEntries<RuleStata> getEntries() {
        return $ENTRIES;
    }

    public static RuleStata valueOf(String str) {
        return (RuleStata) Enum.valueOf(RuleStata.class, str);
    }

    public static RuleStata[] values() {
        return (RuleStata[]) $VALUES.clone();
    }
}
