package com.fusion.engine.image.drawable;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import kotlin.KotlinVersion;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p795yw.AbstractC23264a;

/* loaded from: classes.dex */
public final class CrossFadeTransitionDrawable extends AbstractC23264a {

    /* renamed from: d */
    public final int f26796d;

    /* renamed from: e */
    public Function1 f26797e;

    /* renamed from: f */
    public State f26798f;

    /* renamed from: g */
    public long f26799g;

    /* renamed from: h */
    public float f26800h;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/fusion/engine/image/drawable/CrossFadeTransitionDrawable$State;", "", "(Ljava/lang/String;I)V", "IDLE", "STARTING", "RUNNING", "DONE", "fusion-engine_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
    public static final class State {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ State[] $VALUES;
        public static final State IDLE = new State("IDLE", 0);
        public static final State STARTING = new State("STARTING", 1);
        public static final State RUNNING = new State("RUNNING", 2);
        public static final State DONE = new State("DONE", 3);

        private static final /* synthetic */ State[] $values() {
            return new State[]{IDLE, STARTING, RUNNING, DONE};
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

    /* renamed from: com.fusion.engine.image.drawable.CrossFadeTransitionDrawable$a */
    public /* synthetic */ class C8641a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f26801a;

        static {
            int[] iArr = new int[State.values().length];
            try {
                iArr[State.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[State.STARTING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[State.RUNNING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[State.DONE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f26801a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CrossFadeTransitionDrawable(Drawable from, Drawable to2) {
        super(from, to2);
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to2, "to");
        this.f26796d = 200;
        this.f26798f = State.IDLE;
    }

    private final void setState(State state) {
        if (this.f26798f != state) {
            this.f26798f = state;
            Function1 function1 = this.f26797e;
            if (function1 != null) {
                function1.invoke(state);
            }
        }
    }

    /* renamed from: a */
    public final long m32744a() {
        return SystemClock.uptimeMillis();
    }

    /* renamed from: b */
    public final void m32745b() {
        getFromDrawable().setAlpha(KotlinVersion.MAX_COMPONENT_VALUE);
        getToDrawable().setAlpha(0);
        this.f26800h = 0.0f;
        setState(State.STARTING);
        invalidateSelf();
    }

    /* renamed from: c */
    public final void m32746c() {
        int i11 = C8641a.f26801a[this.f26798f.ordinal()];
        if (i11 == 2) {
            this.f26799g = m32744a();
            setState(State.RUNNING);
        } else {
            if (i11 != 3) {
                return;
            }
            long jM32744a = m32744a() - this.f26799g;
            int i12 = this.f26796d;
            if (jM32744a < i12) {
                this.f26800h = jM32744a / i12;
            } else {
                setState(State.DONE);
                this.f26800h = 1.0f;
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        m32746c();
        int i11 = C8641a.f26801a[this.f26798f.ordinal()];
        if (i11 == 1) {
            getFromDrawable().draw(canvas);
            return;
        }
        if (i11 != 2 && i11 != 3) {
            if (i11 != 4) {
                return;
            }
            getToDrawable().setAlpha(KotlinVersion.MAX_COMPONENT_VALUE);
            getToDrawable().draw(canvas);
            return;
        }
        int i12 = (int) (KotlinVersion.MAX_COMPONENT_VALUE * this.f26800h);
        getFromDrawable().setAlpha(255 - i12);
        getToDrawable().setAlpha(i12);
        getFromDrawable().draw(canvas);
        getToDrawable().draw(canvas);
        invalidateSelf();
    }

    public final void setStateChangedListener(@Nullable Function1<? super State, Unit> function1) {
        this.f26797e = function1;
    }
}
