package com.yandex.pay.data.redirection.models;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m57991d2 = {"Lcom/yandex/pay/data/redirection/models/RedirectionStrategy;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "NATIVE", "AM", "UNKNOWN", "pay_prodRelease"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class RedirectionStrategy {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RedirectionStrategy[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;
    public static final RedirectionStrategy NATIVE = new RedirectionStrategy("NATIVE", 0);

    /* renamed from: AM */
    public static final RedirectionStrategy f40967AM = new RedirectionStrategy("AM", 1);
    public static final RedirectionStrategy UNKNOWN = new RedirectionStrategy("UNKNOWN", 2);

    /* renamed from: com.yandex.pay.data.redirection.models.RedirectionStrategy$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final RedirectionStrategy m48836a(String rawStrategy) {
            RedirectionStrategy next;
            Intrinsics.checkNotNullParameter(rawStrategy, "rawStrategy");
            Iterator<RedirectionStrategy> it = RedirectionStrategy.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.areEqual(next.name(), rawStrategy)) {
                    break;
                }
            }
            RedirectionStrategy redirectionStrategy = next;
            return redirectionStrategy == null ? RedirectionStrategy.UNKNOWN : redirectionStrategy;
        }

        public Companion() {
        }
    }

    private static final /* synthetic */ RedirectionStrategy[] $values() {
        return new RedirectionStrategy[]{NATIVE, f40967AM, UNKNOWN};
    }

    static {
        RedirectionStrategy[] redirectionStrategyArr$values = $values();
        $VALUES = redirectionStrategyArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(redirectionStrategyArr$values);
        INSTANCE = new Companion(null);
    }

    private RedirectionStrategy(String str, int i11) {
    }

    @NotNull
    public static EnumEntries<RedirectionStrategy> getEntries() {
        return $ENTRIES;
    }

    public static RedirectionStrategy valueOf(String str) {
        return (RedirectionStrategy) Enum.valueOf(RedirectionStrategy.class, str);
    }

    public static RedirectionStrategy[] values() {
        return (RedirectionStrategy[]) $VALUES.clone();
    }
}
