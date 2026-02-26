package com.google.firebase.perf.p116v1;

import com.google.protobuf.AbstractC12579v;

/* loaded from: classes.dex */
public enum ApplicationProcessState implements AbstractC12579v.a {
    APPLICATION_PROCESS_STATE_UNKNOWN(0),
    FOREGROUND(1),
    BACKGROUND(2),
    FOREGROUND_BACKGROUND(3);

    public static final int APPLICATION_PROCESS_STATE_UNKNOWN_VALUE = 0;
    public static final int BACKGROUND_VALUE = 2;
    public static final int FOREGROUND_BACKGROUND_VALUE = 3;
    public static final int FOREGROUND_VALUE = 1;
    private static final AbstractC12579v.b internalValueMap = new AbstractC12579v.b() { // from class: com.google.firebase.perf.v1.ApplicationProcessState.a
    };
    private final int value;

    /* renamed from: com.google.firebase.perf.v1.ApplicationProcessState$b */
    public static final class C12210b implements AbstractC12579v.c {

        /* renamed from: a */
        public static final AbstractC12579v.c f36717a = new C12210b();

        @Override // com.google.protobuf.AbstractC12579v.c
        /* renamed from: a */
        public boolean mo40530a(int i11) {
            return ApplicationProcessState.forNumber(i11) != null;
        }
    }

    ApplicationProcessState(int i11) {
        this.value = i11;
    }

    public static ApplicationProcessState forNumber(int i11) {
        if (i11 == 0) {
            return APPLICATION_PROCESS_STATE_UNKNOWN;
        }
        if (i11 == 1) {
            return FOREGROUND;
        }
        if (i11 == 2) {
            return BACKGROUND;
        }
        if (i11 != 3) {
            return null;
        }
        return FOREGROUND_BACKGROUND;
    }

    public static AbstractC12579v.b internalGetValueMap() {
        return internalValueMap;
    }

    public static AbstractC12579v.c internalGetVerifier() {
        return C12210b.f36717a;
    }

    @Override // com.google.protobuf.AbstractC12579v.a
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static ApplicationProcessState valueOf(int i11) {
        return forNumber(i11);
    }
}
