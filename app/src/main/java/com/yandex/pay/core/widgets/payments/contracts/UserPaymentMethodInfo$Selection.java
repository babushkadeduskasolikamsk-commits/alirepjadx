package com.yandex.pay.core.widgets.payments.contracts;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m57991d2 = {"com/yandex/pay/core/widgets/payments/contracts/UserPaymentMethodInfo$Selection", "", "Lcom/yandex/pay/core/widgets/payments/contracts/UserPaymentMethodInfo$Selection;", "<init>", "(Ljava/lang/String;I)V", "SELECTED", "UNSELECTED", "LOCKED", "core-widgets_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class UserPaymentMethodInfo$Selection {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ UserPaymentMethodInfo$Selection[] $VALUES;
    public static final UserPaymentMethodInfo$Selection SELECTED = new UserPaymentMethodInfo$Selection("SELECTED", 0);
    public static final UserPaymentMethodInfo$Selection UNSELECTED = new UserPaymentMethodInfo$Selection("UNSELECTED", 1);
    public static final UserPaymentMethodInfo$Selection LOCKED = new UserPaymentMethodInfo$Selection("LOCKED", 2);

    private static final /* synthetic */ UserPaymentMethodInfo$Selection[] $values() {
        return new UserPaymentMethodInfo$Selection[]{SELECTED, UNSELECTED, LOCKED};
    }

    static {
        UserPaymentMethodInfo$Selection[] userPaymentMethodInfo$SelectionArr$values = $values();
        $VALUES = userPaymentMethodInfo$SelectionArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(userPaymentMethodInfo$SelectionArr$values);
    }

    private UserPaymentMethodInfo$Selection(String str, int i11) {
    }

    @NotNull
    public static EnumEntries<UserPaymentMethodInfo$Selection> getEntries() {
        return $ENTRIES;
    }

    public static UserPaymentMethodInfo$Selection valueOf(String str) {
        return (UserPaymentMethodInfo$Selection) Enum.valueOf(UserPaymentMethodInfo$Selection.class, str);
    }

    public static UserPaymentMethodInfo$Selection[] values() {
        return (UserPaymentMethodInfo$Selection[]) $VALUES.clone();
    }
}
