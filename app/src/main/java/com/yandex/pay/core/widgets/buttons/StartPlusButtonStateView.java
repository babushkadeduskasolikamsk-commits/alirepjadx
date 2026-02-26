package com.yandex.pay.core.widgets.buttons;

import androidx.paging.AbstractC2394o;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes4.dex */
public final class StartPlusButtonStateView {

    /* renamed from: f */
    public static final C13694a f40820f = new C13694a(null);

    /* renamed from: g */
    public static final StartPlusButtonStateView f40821g = new StartPlusButtonStateView(State.ENABLED, Size.FULL, "", null, false, 16, null);

    /* renamed from: a */
    public State f40822a;

    /* renamed from: b */
    public Size f40823b;

    /* renamed from: c */
    public String f40824c;

    /* renamed from: d */
    public String f40825d;

    /* renamed from: e */
    public boolean f40826e;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m57991d2 = {"Lcom/yandex/pay/core/widgets/buttons/StartPlusButtonStateView$Size;", "", "<init>", "(Ljava/lang/String;I)V", "FULL", "SMALL", "core-widgets_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Size {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Size[] $VALUES;
        public static final Size FULL = new Size("FULL", 0);
        public static final Size SMALL = new Size("SMALL", 1);

        private static final /* synthetic */ Size[] $values() {
            return new Size[]{FULL, SMALL};
        }

        static {
            Size[] sizeArr$values = $values();
            $VALUES = sizeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(sizeArr$values);
        }

        private Size(String str, int i11) {
        }

        @NotNull
        public static EnumEntries<Size> getEntries() {
            return $ENTRIES;
        }

        public static Size valueOf(String str) {
            return (Size) Enum.valueOf(Size.class, str);
        }

        public static Size[] values() {
            return (Size[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/yandex/pay/core/widgets/buttons/StartPlusButtonStateView$State;", "", "<init>", "(Ljava/lang/String;I)V", "ENABLED", "DISABLED", "LOADING", "core-widgets_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class State {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ State[] $VALUES;
        public static final State ENABLED = new State("ENABLED", 0);
        public static final State DISABLED = new State("DISABLED", 1);
        public static final State LOADING = new State("LOADING", 2);

        private static final /* synthetic */ State[] $values() {
            return new State[]{ENABLED, DISABLED, LOADING};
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

    /* renamed from: com.yandex.pay.core.widgets.buttons.StartPlusButtonStateView$a */
    public static final class C13694a {
        public /* synthetic */ C13694a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final StartPlusButtonStateView m48701a() {
            return StartPlusButtonStateView.f40821g;
        }

        public C13694a() {
        }
    }

    public StartPlusButtonStateView(State buttonState, Size size, String titleText, String str, boolean z11) {
        Intrinsics.checkNotNullParameter(buttonState, "buttonState");
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(titleText, "titleText");
        this.f40822a = buttonState;
        this.f40823b = size;
        this.f40824c = titleText;
        this.f40825d = str;
        this.f40826e = z11;
    }

    /* renamed from: c */
    public static /* synthetic */ StartPlusButtonStateView m48695c(StartPlusButtonStateView startPlusButtonStateView, State state, Size size, String str, String str2, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            state = startPlusButtonStateView.f40822a;
        }
        if ((i11 & 2) != 0) {
            size = startPlusButtonStateView.f40823b;
        }
        if ((i11 & 4) != 0) {
            str = startPlusButtonStateView.f40824c;
        }
        if ((i11 & 8) != 0) {
            str2 = startPlusButtonStateView.f40825d;
        }
        if ((i11 & 16) != 0) {
            z11 = startPlusButtonStateView.f40826e;
        }
        boolean z12 = z11;
        String str3 = str;
        return startPlusButtonStateView.m48696b(state, size, str3, str2, z12);
    }

    /* renamed from: b */
    public final StartPlusButtonStateView m48696b(State buttonState, Size size, String titleText, String str, boolean z11) {
        Intrinsics.checkNotNullParameter(buttonState, "buttonState");
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(titleText, "titleText");
        return new StartPlusButtonStateView(buttonState, size, titleText, str, z11);
    }

    /* renamed from: d */
    public final State m48697d() {
        return this.f40822a;
    }

    /* renamed from: e */
    public final Size m48698e() {
        return this.f40823b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StartPlusButtonStateView)) {
            return false;
        }
        StartPlusButtonStateView startPlusButtonStateView = (StartPlusButtonStateView) obj;
        return this.f40822a == startPlusButtonStateView.f40822a && this.f40823b == startPlusButtonStateView.f40823b && Intrinsics.areEqual(this.f40824c, startPlusButtonStateView.f40824c) && Intrinsics.areEqual(this.f40825d, startPlusButtonStateView.f40825d) && this.f40826e == startPlusButtonStateView.f40826e;
    }

    /* renamed from: f */
    public final String m48699f() {
        return this.f40824c;
    }

    /* renamed from: g */
    public final boolean m48700g() {
        return this.f40826e;
    }

    public int hashCode() {
        int iHashCode = ((((this.f40822a.hashCode() * 31) + this.f40823b.hashCode()) * 31) + this.f40824c.hashCode()) * 31;
        String str = this.f40825d;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + AbstractC2394o.m11299a(this.f40826e);
    }

    public String toString() {
        return "StartPlusButtonStateView(buttonState=" + this.f40822a + ", size=" + this.f40823b + ", titleText=" + this.f40824c + ", sublineText=" + this.f40825d + ", isInverseColors=" + this.f40826e + ")";
    }

    public /* synthetic */ StartPlusButtonStateView(State state, Size size, String str, String str2, boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(state, size, str, str2, (i11 & 16) != 0 ? false : z11);
    }
}
