package com.aliexpress.aer.adultSettings.localStorage;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes4.dex */
public final class LocalUserAdultInfo {

    /* renamed from: a */
    public final Status f16645a;

    /* renamed from: b */
    public final Long f16646b;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006j\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m57991d2 = {"Lcom/aliexpress/aer/adultSettings/localStorage/LocalUserAdultInfo$Status;", "", "<init>", "(Ljava/lang/String;I)V", "", "toNullableBoolean", "()Ljava/lang/Boolean;", "Companion", "a", "ADULT", "UNDERAGE", "UNKNOWN", "module-adult-settings_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class Status {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Status[] $VALUES;

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE;
        public static final Status ADULT = new Status("ADULT", 0);
        public static final Status UNDERAGE = new Status("UNDERAGE", 1);
        public static final Status UNKNOWN = new Status("UNKNOWN", 2);

        /* renamed from: com.aliexpress.aer.adultSettings.localStorage.LocalUserAdultInfo$Status$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: a */
            public final Status m19172a(Boolean bool) {
                return Intrinsics.areEqual(bool, Boolean.TRUE) ? Status.ADULT : Intrinsics.areEqual(bool, Boolean.FALSE) ? Status.UNDERAGE : Status.UNKNOWN;
            }

            public Companion() {
            }
        }

        /* renamed from: com.aliexpress.aer.adultSettings.localStorage.LocalUserAdultInfo$Status$b */
        public /* synthetic */ class C4576b {

            /* renamed from: a */
            public static final /* synthetic */ int[] f16647a;

            static {
                int[] iArr = new int[Status.values().length];
                try {
                    iArr[Status.ADULT.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Status.UNDERAGE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Status.UNKNOWN.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f16647a = iArr;
            }
        }

        private static final /* synthetic */ Status[] $values() {
            return new Status[]{ADULT, UNDERAGE, UNKNOWN};
        }

        static {
            Status[] statusArr$values = $values();
            $VALUES = statusArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(statusArr$values);
            INSTANCE = new Companion(null);
        }

        private Status(String str, int i11) {
        }

        @NotNull
        public static EnumEntries<Status> getEntries() {
            return $ENTRIES;
        }

        public static Status valueOf(String str) {
            return (Status) Enum.valueOf(Status.class, str);
        }

        public static Status[] values() {
            return (Status[]) $VALUES.clone();
        }

        @Nullable
        public final Boolean toNullableBoolean() {
            int i11 = C4576b.f16647a[ordinal()];
            if (i11 == 1) {
                return Boolean.TRUE;
            }
            if (i11 == 2) {
                return Boolean.FALSE;
            }
            if (i11 == 3) {
                return null;
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    public LocalUserAdultInfo(Status status, Long l11) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.f16645a = status;
        this.f16646b = l11;
    }

    /* renamed from: a */
    public final Long m19170a() {
        return this.f16646b;
    }

    /* renamed from: b */
    public final Status m19171b() {
        return this.f16645a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocalUserAdultInfo)) {
            return false;
        }
        LocalUserAdultInfo localUserAdultInfo = (LocalUserAdultInfo) obj;
        return this.f16645a == localUserAdultInfo.f16645a && Intrinsics.areEqual(this.f16646b, localUserAdultInfo.f16646b);
    }

    public int hashCode() {
        int iHashCode = this.f16645a.hashCode() * 31;
        Long l11 = this.f16646b;
        return iHashCode + (l11 == null ? 0 : l11.hashCode());
    }

    public String toString() {
        return "LocalUserAdultInfo(status=" + this.f16645a + ", lastStatusSetTimeInMillis=" + this.f16646b + ")";
    }
}
