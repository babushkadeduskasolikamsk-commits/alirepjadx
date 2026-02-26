package com.yandex.pay.core.widgets.view;

import androidx.paging.AbstractC2394o;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes4.dex */
public final class PlusStateView {

    /* renamed from: d */
    public static final C13705a f40874d = new C13705a(null);

    /* renamed from: e */
    public static final PlusStateView f40875e = new PlusStateView(State.NO_LIMIT, 0, false);

    /* renamed from: f */
    public static final PlusStateView f40876f = new PlusStateView(State.LIMIT_REACHED, 0, false);

    /* renamed from: a */
    public final State f40877a;

    /* renamed from: b */
    public final int f40878b;

    /* renamed from: c */
    public final boolean f40879c;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m57991d2 = {"Lcom/yandex/pay/core/widgets/view/PlusStateView$State;", "", "<init>", "(Ljava/lang/String;I)V", "PLUS_POINTS", "ALMOST_LIMIT", "LIMIT_REACHED", "NO_LIMIT", "PLUS_AFTER_TRIAL", "core-widgets_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class State {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ State[] $VALUES;
        public static final State PLUS_POINTS = new State("PLUS_POINTS", 0);
        public static final State ALMOST_LIMIT = new State("ALMOST_LIMIT", 1);
        public static final State LIMIT_REACHED = new State("LIMIT_REACHED", 2);
        public static final State NO_LIMIT = new State("NO_LIMIT", 3);
        public static final State PLUS_AFTER_TRIAL = new State("PLUS_AFTER_TRIAL", 4);

        private static final /* synthetic */ State[] $values() {
            return new State[]{PLUS_POINTS, ALMOST_LIMIT, LIMIT_REACHED, NO_LIMIT, PLUS_AFTER_TRIAL};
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

    /* renamed from: com.yandex.pay.core.widgets.view.PlusStateView$a */
    public static final class C13705a {
        public /* synthetic */ C13705a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final PlusStateView m48759a() {
            return PlusStateView.f40875e;
        }

        public C13705a() {
        }
    }

    public PlusStateView(State viewState, int i11, boolean z11) {
        Intrinsics.checkNotNullParameter(viewState, "viewState");
        this.f40877a = viewState;
        this.f40878b = i11;
        this.f40879c = z11;
    }

    /* renamed from: b */
    public final int m48757b() {
        return this.f40878b;
    }

    /* renamed from: c */
    public final State m48758c() {
        return this.f40877a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PlusStateView)) {
            return false;
        }
        PlusStateView plusStateView = (PlusStateView) obj;
        return this.f40877a == plusStateView.f40877a && this.f40878b == plusStateView.f40878b && this.f40879c == plusStateView.f40879c;
    }

    public int hashCode() {
        return (((this.f40877a.hashCode() * 31) + this.f40878b) * 31) + AbstractC2394o.m11299a(this.f40879c);
    }

    public String toString() {
        return "PlusStateView(viewState=" + this.f40877a + ", points=" + this.f40878b + ", trialEditable=" + this.f40879c + ")";
    }
}
