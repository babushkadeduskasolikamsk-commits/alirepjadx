package com.aliexpress.aer.core.toggle.legacy;

import dk.C14059a;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p188ei.InterfaceC14259b;

/* loaded from: classes.dex */
public class ForceFlag implements InterfaceC14259b {

    /* renamed from: a */
    public final String f18262a;

    /* renamed from: b */
    public final String f18263b;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m57991d2 = {"Lcom/aliexpress/aer/core/toggle/legacy/ForceFlag$State;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "DONT_FORCED", "ENABLED", "DISABLED", "core-toggle-legacy_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class State {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ State[] $VALUES;

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE;
        public static final State DONT_FORCED = new State("DONT_FORCED", 0);
        public static final State ENABLED = new State("ENABLED", 1);
        public static final State DISABLED = new State("DISABLED", 2);

        /* renamed from: com.aliexpress.aer.core.toggle.legacy.ForceFlag$State$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: a */
            public final State m21495a(String key, State state) {
                State state2;
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(state, "default");
                State[] stateArrValues = State.values();
                int length = stateArrValues.length;
                int i11 = 0;
                while (true) {
                    if (i11 >= length) {
                        state2 = null;
                        break;
                    }
                    state2 = stateArrValues[i11];
                    if (Intrinsics.areEqual(state2.name(), key)) {
                        break;
                    }
                    i11++;
                }
                return state2 == null ? state : state2;
            }

            public Companion() {
            }
        }

        private static final /* synthetic */ State[] $values() {
            return new State[]{DONT_FORCED, ENABLED, DISABLED};
        }

        static {
            State[] stateArr$values = $values();
            $VALUES = stateArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(stateArr$values);
            INSTANCE = new Companion(null);
        }

        private State(String str, int i11) {
        }

        @NotNull
        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }
    }

    public ForceFlag(String propertyKey) {
        Intrinsics.checkNotNullParameter(propertyKey, "propertyKey");
        this.f18262a = propertyKey;
        this.f18263b = propertyKey;
    }

    @Override // p188ei.InterfaceC14259b
    /* renamed from: a */
    public boolean mo21493a() {
        return mo21494b() == State.ENABLED;
    }

    /* renamed from: b */
    public State mo21494b() {
        String strM49710g = C14059a.m49704b().m49710g(this.f18262a + "_state", "DONT_FORCED");
        State.Companion companion = State.INSTANCE;
        Intrinsics.checkNotNull(strM49710g);
        return companion.m21495a(strM49710g, State.DONT_FORCED);
    }

    @Override // p188ei.InterfaceC14259b
    public String getName() {
        return this.f18263b;
    }

    public String toString() {
        return mo21494b().name();
    }
}
