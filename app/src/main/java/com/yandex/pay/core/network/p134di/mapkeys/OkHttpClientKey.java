package com.yandex.pay.core.network.p134di.mapkeys;

import dagger.MapKey;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@MapKey
@Retention(RetentionPolicy.RUNTIME)
@Metadata(m57990d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\u0002\u0018\u00002\u00020\u0001:\u0001\u0006B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, m57991d2 = {"Lcom/yandex/pay/core/network/di/mapkeys/OkHttpClientKey;", "", "Lcom/yandex/pay/core/network/di/mapkeys/OkHttpClientKey$Authorization;", "withAuth", "<init>", "(Lcom/yandex/pay/core/network/di/mapkeys/OkHttpClientKey$Authorization;)V", "Authorization", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public @interface OkHttpClientKey {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m57991d2 = {"Lcom/yandex/pay/core/network/di/mapkeys/OkHttpClientKey$Authorization;", "", "<init>", "(Ljava/lang/String;I)V", "YES", "NO", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Authorization {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Authorization[] $VALUES;
        public static final Authorization YES = new Authorization("YES", 0);

        /* renamed from: NO */
        public static final Authorization f40185NO = new Authorization("NO", 1);

        private static final /* synthetic */ Authorization[] $values() {
            return new Authorization[]{YES, f40185NO};
        }

        static {
            Authorization[] authorizationArr$values = $values();
            $VALUES = authorizationArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(authorizationArr$values);
        }

        private Authorization(String str, int i11) {
        }

        @NotNull
        public static EnumEntries<Authorization> getEntries() {
            return $ENTRIES;
        }

        public static Authorization valueOf(String str) {
            return (Authorization) Enum.valueOf(Authorization.class, str);
        }

        public static Authorization[] values() {
            return (Authorization[]) $VALUES.clone();
        }
    }
}
