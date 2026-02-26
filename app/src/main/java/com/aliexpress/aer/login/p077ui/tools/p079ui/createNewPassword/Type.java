package com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/tools/ui/createNewPassword/Type;", "", "<init>", "(Ljava/lang/String;I)V", "RECOVERY_PASSWORD", "CHANGE_PASSWORD", "module-login-ui-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class Type {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Type[] $VALUES;
    public static final Type RECOVERY_PASSWORD = new Type("RECOVERY_PASSWORD", 0);
    public static final Type CHANGE_PASSWORD = new Type("CHANGE_PASSWORD", 1);

    private static final /* synthetic */ Type[] $values() {
        return new Type[]{RECOVERY_PASSWORD, CHANGE_PASSWORD};
    }

    static {
        Type[] typeArr$values = $values();
        $VALUES = typeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(typeArr$values);
    }

    private Type(String str, int i11) {
    }

    @NotNull
    public static EnumEntries<Type> getEntries() {
        return $ENTRIES;
    }

    public static Type valueOf(String str) {
        return (Type) Enum.valueOf(Type.class, str);
    }

    public static Type[] values() {
        return (Type[]) $VALUES.clone();
    }
}
