package com.yandex.pay.data.network.pay;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m57991d2 = {"Lcom/yandex/pay/data/network/pay/BaseUrl;", "", "url", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "PAY_DEV_URL", "PAY_SANDBOX_URL", "PAY_PROD_URL", "pay_prodRelease"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class BaseUrl {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ BaseUrl[] $VALUES;

    @NotNull
    private final String url;
    public static final BaseUrl PAY_DEV_URL = new BaseUrl("PAY_DEV_URL", 0, "https://test.pay.yandex.ru/");
    public static final BaseUrl PAY_SANDBOX_URL = new BaseUrl("PAY_SANDBOX_URL", 1, "https://sandbox.pay.yandex.ru/");
    public static final BaseUrl PAY_PROD_URL = new BaseUrl("PAY_PROD_URL", 2, "https://pay.yandex.ru/");

    private static final /* synthetic */ BaseUrl[] $values() {
        return new BaseUrl[]{PAY_DEV_URL, PAY_SANDBOX_URL, PAY_PROD_URL};
    }

    static {
        BaseUrl[] baseUrlArr$values = $values();
        $VALUES = baseUrlArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(baseUrlArr$values);
    }

    private BaseUrl(String str, int i11, String str2) {
        this.url = str2;
    }

    @NotNull
    public static EnumEntries<BaseUrl> getEntries() {
        return $ENTRIES;
    }

    public static BaseUrl valueOf(String str) {
        return (BaseUrl) Enum.valueOf(BaseUrl.class, str);
    }

    public static BaseUrl[] values() {
        return (BaseUrl[]) $VALUES.clone();
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }
}
