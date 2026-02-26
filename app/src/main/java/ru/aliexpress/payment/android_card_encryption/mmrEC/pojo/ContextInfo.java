package ru.aliexpress.payment.android_card_encryption.mmrEC.pojo;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\t"}, m57991d2 = {"Lru/aliexpress/payment/android_card_encryption/mmrEC/pojo/ContextInfo;", "Ljava/io/Serializable;", "puid", "", "userId", "(Ljava/lang/String;Ljava/lang/String;)V", "getPuid", "()Ljava/lang/String;", "getUserId", "encryption_release"}, m57992k = 1, m57993mv = {1, 8, 0}, m57995xi = 48)
/* loaded from: classes6.dex */
public final class ContextInfo implements Serializable {
    private final String puid;
    private final String userId;

    public ContextInfo(String puid, String userId) {
        Intrinsics.checkNotNullParameter(puid, "puid");
        Intrinsics.checkNotNullParameter(userId, "userId");
        this.puid = puid;
        this.userId = userId;
    }

    public final String getPuid() {
        return this.puid;
    }

    public final String getUserId() {
        return this.userId;
    }
}
