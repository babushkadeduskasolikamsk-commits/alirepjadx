package com.yandex.pay.base.core.models.cards;

import androidx.annotation.DrawableRes;
import com.yandex.pay.base.api.annotation.BaseApi;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;
import s60.AbstractC21450d;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@BaseApi
@Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0019\b\u0087\u0081\u0002\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0011B#\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\r\u001a\u0004\b\u000e\u0010\u000fj\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001d¨\u0006\u001e"}, m57991d2 = {"Lcom/yandex/pay/base/core/models/cards/CardNetwork;", "", "", "stringCode", "lowercaseName", "", "logoImageRes", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;I)V", "Ljava/lang/String;", "getStringCode", "()Ljava/lang/String;", "getLowercaseName", "I", "getLogoImageRes", "()I", "Companion", "a", "AMEX", "DISCOVER", "HUMOCARD", "JCB", "MAESTRO", "MASTERCARD", "MIR", "UNIONPAY", "UNKNOWN", "UZCARD", "VISA", "VISAELECTRON", "core-models_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class CardNetwork {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CardNetwork[] $VALUES;
    private final int logoImageRes;

    @NotNull
    private final String lowercaseName;

    @NotNull
    private final String stringCode;
    public static final CardNetwork AMEX = new CardNetwork("AMEX", 0, "AMEX", "Amex", AbstractC21450d.f63541n);
    public static final CardNetwork DISCOVER = new CardNetwork("DISCOVER", 1, "DISCOVER", "Discover", AbstractC21450d.f63542o);
    public static final CardNetwork HUMOCARD = new CardNetwork("HUMOCARD", 2, "HUMOCARD", "Humocard", AbstractC21450d.f63543p);
    public static final CardNetwork JCB = new CardNetwork("JCB", 3, "JCB", "JCB", AbstractC21450d.f63544q);
    public static final CardNetwork MAESTRO = new CardNetwork("MAESTRO", 4, "MAESTRO", "Maestro", AbstractC21450d.f63545r);
    public static final CardNetwork MASTERCARD = new CardNetwork("MASTERCARD", 5, "MASTERCARD", "Mastercard", AbstractC21450d.f63546s);
    public static final CardNetwork MIR = new CardNetwork("MIR", 6, "MIR", "", AbstractC21450d.f63548u);
    public static final CardNetwork UNIONPAY = new CardNetwork("UNIONPAY", 7, "UNIONPAY", "UnionPay", AbstractC21450d.f63547t);
    public static final CardNetwork UNKNOWN = new CardNetwork("UNKNOWN", 8, "UNKNOWN", "Unknown", AbstractC21450d.f63548u);
    public static final CardNetwork UZCARD = new CardNetwork("UZCARD", 9, "UZCARD", "Uzcard", AbstractC21450d.f63549v);
    public static final CardNetwork VISA = new CardNetwork("VISA", 10, "VISAELECTRON", "Visa", AbstractC21450d.f63550w);
    public static final CardNetwork VISAELECTRON = new CardNetwork("VISAELECTRON", 11, "VISAELECTRON", "Visa Electron", AbstractC21450d.f63551x);

    private static final /* synthetic */ CardNetwork[] $values() {
        return new CardNetwork[]{AMEX, DISCOVER, HUMOCARD, JCB, MAESTRO, MASTERCARD, MIR, UNIONPAY, UNKNOWN, UZCARD, VISA, VISAELECTRON};
    }

    static {
        CardNetwork[] cardNetworkArr$values = $values();
        $VALUES = cardNetworkArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(cardNetworkArr$values);
        INSTANCE = new Companion(null);
    }

    private CardNetwork(String str, int i11, @DrawableRes String str2, String str3, int i12) {
        this.stringCode = str2;
        this.lowercaseName = str3;
        this.logoImageRes = i12;
    }

    @NotNull
    public static EnumEntries<CardNetwork> getEntries() {
        return $ENTRIES;
    }

    public static CardNetwork valueOf(String str) {
        return (CardNetwork) Enum.valueOf(CardNetwork.class, str);
    }

    public static CardNetwork[] values() {
        return (CardNetwork[]) $VALUES.clone();
    }

    public final int getLogoImageRes() {
        return this.logoImageRes;
    }

    @NotNull
    public final String getLowercaseName() {
        return this.lowercaseName;
    }

    @NotNull
    public final String getStringCode() {
        return this.stringCode;
    }
}
