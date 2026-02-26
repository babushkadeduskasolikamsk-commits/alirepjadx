package com.yandex.pay.core.widgets.buttons;

import androidx.paging.AbstractC2394o;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes4.dex */
public final class MainButtonStateView {

    /* renamed from: f */
    public static final C13691a f40807f = new C13691a(null);

    /* renamed from: g */
    public static final MainButtonStateView f40808g = new MainButtonStateView(State.ENABLED, Size.FULL, "", null, false, 16, null);

    /* renamed from: a */
    public State f40809a;

    /* renamed from: b */
    public Size f40810b;

    /* renamed from: c */
    public String f40811c;

    /* renamed from: d */
    public String f40812d;

    /* renamed from: e */
    public boolean f40813e;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m57991d2 = {"Lcom/yandex/pay/core/widgets/buttons/MainButtonStateView$Size;", "", "<init>", "(Ljava/lang/String;I)V", "FULL", "SMALL", "core-widgets_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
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
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/yandex/pay/core/widgets/buttons/MainButtonStateView$State;", "", "<init>", "(Ljava/lang/String;I)V", "ENABLED", "DISABLED", "LOADING", "core-widgets_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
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

    /* renamed from: com.yandex.pay.core.widgets.buttons.MainButtonStateView$a */
    public static final class C13691a {
        public /* synthetic */ C13691a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final MainButtonStateView m48687a() {
            return MainButtonStateView.f40808g;
        }

        public C13691a() {
        }
    }

    public MainButtonStateView(State buttonState, Size size, String titleText, String str, boolean z11) {
        Intrinsics.checkNotNullParameter(buttonState, "buttonState");
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(titleText, "titleText");
        this.f40809a = buttonState;
        this.f40810b = size;
        this.f40811c = titleText;
        this.f40812d = str;
        this.f40813e = z11;
    }

    /* renamed from: c */
    public static /* synthetic */ MainButtonStateView m48680c(MainButtonStateView mainButtonStateView, State state, Size size, String str, String str2, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            state = mainButtonStateView.f40809a;
        }
        if ((i11 & 2) != 0) {
            size = mainButtonStateView.f40810b;
        }
        if ((i11 & 4) != 0) {
            str = mainButtonStateView.f40811c;
        }
        if ((i11 & 8) != 0) {
            str2 = mainButtonStateView.f40812d;
        }
        if ((i11 & 16) != 0) {
            z11 = mainButtonStateView.f40813e;
        }
        boolean z12 = z11;
        String str3 = str;
        return mainButtonStateView.m48681b(state, size, str3, str2, z12);
    }

    /* renamed from: b */
    public final MainButtonStateView m48681b(State buttonState, Size size, String titleText, String str, boolean z11) {
        Intrinsics.checkNotNullParameter(buttonState, "buttonState");
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(titleText, "titleText");
        return new MainButtonStateView(buttonState, size, titleText, str, z11);
    }

    /* renamed from: d */
    public final State m48682d() {
        return this.f40809a;
    }

    /* renamed from: e */
    public final Size m48683e() {
        return this.f40810b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MainButtonStateView)) {
            return false;
        }
        MainButtonStateView mainButtonStateView = (MainButtonStateView) obj;
        return this.f40809a == mainButtonStateView.f40809a && this.f40810b == mainButtonStateView.f40810b && Intrinsics.areEqual(this.f40811c, mainButtonStateView.f40811c) && Intrinsics.areEqual(this.f40812d, mainButtonStateView.f40812d) && this.f40813e == mainButtonStateView.f40813e;
    }

    /* renamed from: f */
    public final String m48684f() {
        return this.f40812d;
    }

    /* renamed from: g */
    public final String m48685g() {
        return this.f40811c;
    }

    /* renamed from: h */
    public final boolean m48686h() {
        return this.f40813e;
    }

    public int hashCode() {
        int iHashCode = ((((this.f40809a.hashCode() * 31) + this.f40810b.hashCode()) * 31) + this.f40811c.hashCode()) * 31;
        String str = this.f40812d;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + AbstractC2394o.m11299a(this.f40813e);
    }

    public String toString() {
        return "MainButtonStateView(buttonState=" + this.f40809a + ", size=" + this.f40810b + ", titleText=" + this.f40811c + ", sublineText=" + this.f40812d + ", isInverseColors=" + this.f40813e + ")";
    }

    public /* synthetic */ MainButtonStateView(State state, Size size, String str, String str2, boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(state, size, str, str2, (i11 & 16) != 0 ? false : z11);
    }
}
