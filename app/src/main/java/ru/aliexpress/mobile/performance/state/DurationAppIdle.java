package ru.aliexpress.mobile.performance.state;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000b\b\u0080\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m57991d2 = {"Lru/aliexpress/mobile/performance/state/DurationAppIdle;", "", "", "minDays", "<init>", "(Ljava/lang/String;II)V", "I", "getMinDays", "()I", "Companion", "a", "DAYS_30", "DAYS_14", "client_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes3.dex */
public final class DurationAppIdle {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DurationAppIdle[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;
    private final int minDays;
    public static final DurationAppIdle DAYS_30 = new DurationAppIdle("DAYS_30", 0, 30);
    public static final DurationAppIdle DAYS_14 = new DurationAppIdle("DAYS_14", 1, 14);

    /* renamed from: ru.aliexpress.mobile.performance.state.DurationAppIdle$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final DurationAppIdle m67329a(int i11) {
            DurationAppIdle next;
            Iterator<DurationAppIdle> it = DurationAppIdle.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (i11 >= next.getMinDays()) {
                    break;
                }
            }
            return next;
        }

        public Companion() {
        }
    }

    private static final /* synthetic */ DurationAppIdle[] $values() {
        return new DurationAppIdle[]{DAYS_30, DAYS_14};
    }

    static {
        DurationAppIdle[] durationAppIdleArr$values = $values();
        $VALUES = durationAppIdleArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(durationAppIdleArr$values);
        INSTANCE = new Companion(null);
    }

    private DurationAppIdle(String str, int i11, int i12) {
        this.minDays = i12;
    }

    @NotNull
    public static EnumEntries<DurationAppIdle> getEntries() {
        return $ENTRIES;
    }

    public static DurationAppIdle valueOf(String str) {
        return (DurationAppIdle) Enum.valueOf(DurationAppIdle.class, str);
    }

    public static DurationAppIdle[] values() {
        return (DurationAppIdle[]) $VALUES.clone();
    }

    public final int getMinDays() {
        return this.minDays;
    }
}
