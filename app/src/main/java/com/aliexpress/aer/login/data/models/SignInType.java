package com.aliexpress.aer.login.data.models;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m57991d2 = {"Lcom/aliexpress/aer/login/data/models/SignInType;", "", "<init>", "(Ljava/lang/String;I)V", "LOGIN", "REGISTER", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class SignInType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SignInType[] $VALUES;

    @SerializedName("LOGIN")
    public static final SignInType LOGIN = new SignInType("LOGIN", 0);

    @SerializedName("REGISTRATION")
    public static final SignInType REGISTER = new SignInType("REGISTER", 1);

    private static final /* synthetic */ SignInType[] $values() {
        return new SignInType[]{LOGIN, REGISTER};
    }

    static {
        SignInType[] signInTypeArr$values = $values();
        $VALUES = signInTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(signInTypeArr$values);
    }

    private SignInType(String str, int i11) {
    }

    @NotNull
    public static EnumEntries<SignInType> getEntries() {
        return $ENTRIES;
    }

    public static SignInType valueOf(String str) {
        return (SignInType) Enum.valueOf(SignInType.class, str);
    }

    public static SignInType[] values() {
        return (SignInType[]) $VALUES.clone();
    }
}
