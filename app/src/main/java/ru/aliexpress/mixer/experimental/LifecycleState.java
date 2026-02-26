package ru.aliexpress.mixer.experimental;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0011B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0000H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\fJ1\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00002\u0018\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\rH&¢\u0006\u0004\b\u000f\u0010\u0010j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, m57991d2 = {"Lru/aliexpress/mixer/experimental/LifecycleState;", "", "<init>", "(Ljava/lang/String;I)V", "target", "", "isAtLeast", "(Lru/aliexpress/mixer/experimental/LifecycleState;)Z", "Lru/aliexpress/mixer/experimental/LifecycleState$a;", "events", "", "moveToState", "(Lru/aliexpress/mixer/experimental/LifecycleState;Lru/aliexpress/mixer/experimental/LifecycleState$a;)V", "Lkotlin/Function2;", "action", "moveThrough", "(Lru/aliexpress/mixer/experimental/LifecycleState;Lkotlin/jvm/functions/Function2;)V", "a", "Initial", "Created", "Started", "Destroyed", "mixer_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes3.dex */
public abstract class LifecycleState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LifecycleState[] $VALUES;
    public static final LifecycleState Initial = new LifecycleState("Initial", 0) { // from class: ru.aliexpress.mixer.experimental.LifecycleState.Initial

        /* renamed from: ru.aliexpress.mixer.experimental.LifecycleState$Initial$a */
        public /* synthetic */ class C20903a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f61978a;

            static {
                int[] iArr = new int[LifecycleState.values().length];
                try {
                    iArr[LifecycleState.Initial.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[LifecycleState.Created.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[LifecycleState.Started.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[LifecycleState.Destroyed.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f61978a = iArr;
            }
        }

        {
            DefaultConstructorMarker defaultConstructorMarker = null;
        }

        @Override // ru.aliexpress.mixer.experimental.LifecycleState
        public boolean isAtLeast(@NotNull LifecycleState target) {
            Intrinsics.checkNotNullParameter(target, "target");
            int i11 = C20903a.f61978a[target.ordinal()];
            if (i11 == 1) {
                return true;
            }
            if (i11 == 2 || i11 == 3) {
                return false;
            }
            if (i11 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            throw new IllegalStateException("Destroyed state is terminal");
        }

        @Override // ru.aliexpress.mixer.experimental.LifecycleState
        public void moveThrough(@NotNull LifecycleState target, @NotNull Function2<? super LifecycleState, ? super Boolean, Unit> action) {
            Intrinsics.checkNotNullParameter(target, "target");
            Intrinsics.checkNotNullParameter(action, "action");
            int i11 = C20903a.f61978a[target.ordinal()];
            if (i11 == 2) {
                action.invoke(LifecycleState.Created, Boolean.TRUE);
            } else {
                if (i11 != 3) {
                    return;
                }
                LifecycleState lifecycleState = LifecycleState.Created;
                Boolean bool = Boolean.TRUE;
                action.invoke(lifecycleState, bool);
                action.invoke(LifecycleState.Started, bool);
            }
        }

        @Override // ru.aliexpress.mixer.experimental.LifecycleState
        public void moveToState(@NotNull LifecycleState target, @NotNull InterfaceC20905a events) {
            Intrinsics.checkNotNullParameter(target, "target");
            Intrinsics.checkNotNullParameter(events, "events");
            int i11 = C20903a.f61978a[target.ordinal()];
            if (i11 == 2) {
                events.onCreate();
            } else {
                if (i11 != 3) {
                    return;
                }
                events.onCreate();
                events.onStart();
            }
        }
    };
    public static final LifecycleState Created = new LifecycleState("Created", 1) { // from class: ru.aliexpress.mixer.experimental.LifecycleState.Created

        /* renamed from: ru.aliexpress.mixer.experimental.LifecycleState$Created$a */
        public /* synthetic */ class C20902a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f61977a;

            static {
                int[] iArr = new int[LifecycleState.values().length];
                try {
                    iArr[LifecycleState.Initial.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[LifecycleState.Created.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[LifecycleState.Started.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[LifecycleState.Destroyed.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f61977a = iArr;
            }
        }

        {
            DefaultConstructorMarker defaultConstructorMarker = null;
        }

        @Override // ru.aliexpress.mixer.experimental.LifecycleState
        public boolean isAtLeast(@NotNull LifecycleState target) {
            Intrinsics.checkNotNullParameter(target, "target");
            int i11 = C20902a.f61977a[target.ordinal()];
            if (i11 == 1 || i11 == 2) {
                return true;
            }
            if (i11 == 3) {
                return false;
            }
            if (i11 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            throw new IllegalStateException("Destroyed state is terminal");
        }

        @Override // ru.aliexpress.mixer.experimental.LifecycleState
        public void moveThrough(@NotNull LifecycleState target, @NotNull Function2<? super LifecycleState, ? super Boolean, Unit> action) {
            Intrinsics.checkNotNullParameter(target, "target");
            Intrinsics.checkNotNullParameter(action, "action");
            int i11 = C20902a.f61977a[target.ordinal()];
            if (i11 == 1) {
                throw new IllegalStateException("Initial state is unreachable");
            }
            if (i11 == 3) {
                action.invoke(LifecycleState.Started, Boolean.TRUE);
            } else {
                if (i11 != 4) {
                    return;
                }
                action.invoke(LifecycleState.Destroyed, Boolean.FALSE);
            }
        }

        @Override // ru.aliexpress.mixer.experimental.LifecycleState
        public void moveToState(@NotNull LifecycleState target, @NotNull InterfaceC20905a events) {
            Intrinsics.checkNotNullParameter(target, "target");
            Intrinsics.checkNotNullParameter(events, "events");
            int i11 = C20902a.f61977a[target.ordinal()];
            if (i11 == 1) {
                throw new IllegalStateException("Initial state is unreachable");
            }
            if (i11 == 3) {
                events.onStart();
            } else {
                if (i11 != 4) {
                    return;
                }
                events.onDestroy();
            }
        }
    };
    public static final LifecycleState Started = new LifecycleState("Started", 2) { // from class: ru.aliexpress.mixer.experimental.LifecycleState.Started

        /* renamed from: ru.aliexpress.mixer.experimental.LifecycleState$Started$a */
        public /* synthetic */ class C20904a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f61979a;

            static {
                int[] iArr = new int[LifecycleState.values().length];
                try {
                    iArr[LifecycleState.Initial.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[LifecycleState.Created.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[LifecycleState.Started.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[LifecycleState.Destroyed.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f61979a = iArr;
            }
        }

        {
            DefaultConstructorMarker defaultConstructorMarker = null;
        }

        @Override // ru.aliexpress.mixer.experimental.LifecycleState
        public boolean isAtLeast(@NotNull LifecycleState target) {
            Intrinsics.checkNotNullParameter(target, "target");
            int i11 = C20904a.f61979a[target.ordinal()];
            if (i11 == 1 || i11 == 2 || i11 == 3) {
                return true;
            }
            if (i11 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            throw new IllegalStateException("Destroyed state is terminal");
        }

        @Override // ru.aliexpress.mixer.experimental.LifecycleState
        public void moveThrough(@NotNull LifecycleState target, @NotNull Function2<? super LifecycleState, ? super Boolean, Unit> action) {
            Intrinsics.checkNotNullParameter(target, "target");
            Intrinsics.checkNotNullParameter(action, "action");
            int i11 = C20904a.f61979a[target.ordinal()];
            if (i11 == 1) {
                throw new IllegalStateException("Initial state is unreachable");
            }
            if (i11 == 2) {
                action.invoke(LifecycleState.Created, Boolean.FALSE);
            } else {
                if (i11 != 4) {
                    return;
                }
                LifecycleState lifecycleState = LifecycleState.Created;
                Boolean bool = Boolean.FALSE;
                action.invoke(lifecycleState, bool);
                action.invoke(LifecycleState.Destroyed, bool);
            }
        }

        @Override // ru.aliexpress.mixer.experimental.LifecycleState
        public void moveToState(@NotNull LifecycleState target, @NotNull InterfaceC20905a events) {
            Intrinsics.checkNotNullParameter(target, "target");
            Intrinsics.checkNotNullParameter(events, "events");
            int i11 = C20904a.f61979a[target.ordinal()];
            if (i11 == 1) {
                throw new IllegalStateException("Initial state is unreachable");
            }
            if (i11 == 2) {
                events.onStop();
            } else {
                if (i11 != 4) {
                    return;
                }
                events.onStop();
                events.onDestroy();
            }
        }
    };
    public static final LifecycleState Destroyed = new LifecycleState("Destroyed", 3) { // from class: ru.aliexpress.mixer.experimental.LifecycleState.Destroyed
        {
            DefaultConstructorMarker defaultConstructorMarker = null;
        }

        @Override // ru.aliexpress.mixer.experimental.LifecycleState
        public boolean isAtLeast(@NotNull LifecycleState target) {
            Intrinsics.checkNotNullParameter(target, "target");
            throw new IllegalStateException("Destroyed state is terminal");
        }

        @Override // ru.aliexpress.mixer.experimental.LifecycleState
        public void moveThrough(@NotNull LifecycleState target, @NotNull Function2<? super LifecycleState, ? super Boolean, Unit> action) {
            Intrinsics.checkNotNullParameter(target, "target");
            Intrinsics.checkNotNullParameter(action, "action");
            if (target != this) {
                throw new IllegalStateException("Destroyed state is terminal");
            }
        }

        @Override // ru.aliexpress.mixer.experimental.LifecycleState
        public void moveToState(@NotNull LifecycleState target, @NotNull InterfaceC20905a events) {
            Intrinsics.checkNotNullParameter(target, "target");
            Intrinsics.checkNotNullParameter(events, "events");
            if (target != this) {
                throw new IllegalStateException("Destroyed state is terminal");
            }
        }
    };

    /* renamed from: ru.aliexpress.mixer.experimental.LifecycleState$a */
    public interface InterfaceC20905a {
        void onCreate();

        void onDestroy();

        void onStart();

        void onStop();
    }

    private static final /* synthetic */ LifecycleState[] $values() {
        return new LifecycleState[]{Initial, Created, Started, Destroyed};
    }

    static {
        LifecycleState[] lifecycleStateArr$values = $values();
        $VALUES = lifecycleStateArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(lifecycleStateArr$values);
    }

    public /* synthetic */ LifecycleState(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i11);
    }

    @NotNull
    public static EnumEntries<LifecycleState> getEntries() {
        return $ENTRIES;
    }

    public static LifecycleState valueOf(String str) {
        return (LifecycleState) Enum.valueOf(LifecycleState.class, str);
    }

    public static LifecycleState[] values() {
        return (LifecycleState[]) $VALUES.clone();
    }

    public abstract boolean isAtLeast(@NotNull LifecycleState target);

    public abstract void moveThrough(@NotNull LifecycleState target, @NotNull Function2<? super LifecycleState, ? super Boolean, Unit> action);

    public abstract void moveToState(@NotNull LifecycleState target, @NotNull InterfaceC20905a events);

    private LifecycleState(String str, int i11) {
    }
}
