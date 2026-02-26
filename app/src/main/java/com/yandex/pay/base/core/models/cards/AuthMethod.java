package com.yandex.pay.base.core.models.cards;

import com.yandex.pay.base.api.annotation.BaseApi;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@BaseApi
@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m57991d2 = {"Lcom/yandex/pay/base/core/models/cards/AuthMethod;", "", "<init>", "(Ljava/lang/String;I)V", "PanOnly", "CloudToken", "core-models_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class AuthMethod {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AuthMethod[] $VALUES;
    public static final AuthMethod PanOnly = new AuthMethod("PanOnly", 0);
    public static final AuthMethod CloudToken = new AuthMethod("CloudToken", 1);

    private static final /* synthetic */ AuthMethod[] $values() {
        return new AuthMethod[]{PanOnly, CloudToken};
    }

    static {
        AuthMethod[] authMethodArr$values = $values();
        $VALUES = authMethodArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(authMethodArr$values);
    }

    private AuthMethod(String str, int i11) {
    }

    @NotNull
    public static EnumEntries<AuthMethod> getEntries() {
        return $ENTRIES;
    }

    public static AuthMethod valueOf(String str) {
        return (AuthMethod) Enum.valueOf(AuthMethod.class, str);
    }

    public static AuthMethod[] values() {
        return (AuthMethod[]) $VALUES.clone();
    }
}
