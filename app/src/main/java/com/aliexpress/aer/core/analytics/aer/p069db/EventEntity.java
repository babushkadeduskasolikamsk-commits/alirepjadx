package com.aliexpress.aer.core.analytics.aer.p069db;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p005a1.AbstractC0051k;
import pe.AbstractC20164a;

/* loaded from: classes.dex */
public final class EventEntity {

    /* renamed from: a */
    public final long f17019a;

    /* renamed from: b */
    public final AbstractC20164a f17020b;

    /* renamed from: c */
    public final State f17021c;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m57991d2 = {"Lcom/aliexpress/aer/core/analytics/aer/db/EventEntity$State;", "", "<init>", "(Ljava/lang/String;I)V", "NEW", "PROCESSING", "core-analytics_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class State {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ State[] $VALUES;
        public static final State NEW = new State("NEW", 0);
        public static final State PROCESSING = new State("PROCESSING", 1);

        private static final /* synthetic */ State[] $values() {
            return new State[]{NEW, PROCESSING};
        }

        static {
            State[] stateArr$values = $values();
            $VALUES = stateArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(stateArr$values);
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

    public EventEntity(long j11, AbstractC20164a event, State state) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(state, "state");
        this.f17019a = j11;
        this.f17020b = event;
        this.f17021c = state;
    }

    /* renamed from: a */
    public final AbstractC20164a m19754a() {
        return this.f17020b;
    }

    /* renamed from: b */
    public final long m19755b() {
        return this.f17019a;
    }

    /* renamed from: c */
    public final State m19756c() {
        return this.f17021c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EventEntity)) {
            return false;
        }
        EventEntity eventEntity = (EventEntity) obj;
        return this.f17019a == eventEntity.f17019a && Intrinsics.areEqual(this.f17020b, eventEntity.f17020b) && this.f17021c == eventEntity.f17021c;
    }

    public int hashCode() {
        return (((AbstractC0051k.m126a(this.f17019a) * 31) + this.f17020b.hashCode()) * 31) + this.f17021c.hashCode();
    }

    public String toString() {
        return "EventEntity(id=" + this.f17019a + ", event=" + this.f17020b + ", state=" + this.f17021c + ")";
    }

    public /* synthetic */ EventEntity(long j11, AbstractC20164a abstractC20164a, State state, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0L : j11, abstractC20164a, (i11 & 4) != 0 ? State.NEW : state);
    }
}
