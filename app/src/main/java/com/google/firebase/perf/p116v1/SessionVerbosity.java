package com.google.firebase.perf.p116v1;

import com.google.protobuf.AbstractC12579v;

/* loaded from: classes.dex */
public enum SessionVerbosity implements AbstractC12579v.a {
    SESSION_VERBOSITY_NONE(0),
    GAUGES_AND_SYSTEM_EVENTS(1);

    public static final int GAUGES_AND_SYSTEM_EVENTS_VALUE = 1;
    public static final int SESSION_VERBOSITY_NONE_VALUE = 0;
    private static final AbstractC12579v.b internalValueMap = new AbstractC12579v.b() { // from class: com.google.firebase.perf.v1.SessionVerbosity.a
    };
    private final int value;

    /* renamed from: com.google.firebase.perf.v1.SessionVerbosity$b */
    public static final class C12223b implements AbstractC12579v.c {

        /* renamed from: a */
        public static final AbstractC12579v.c f36724a = new C12223b();

        @Override // com.google.protobuf.AbstractC12579v.c
        /* renamed from: a */
        public boolean mo40530a(int i11) {
            return SessionVerbosity.forNumber(i11) != null;
        }
    }

    SessionVerbosity(int i11) {
        this.value = i11;
    }

    public static SessionVerbosity forNumber(int i11) {
        if (i11 == 0) {
            return SESSION_VERBOSITY_NONE;
        }
        if (i11 != 1) {
            return null;
        }
        return GAUGES_AND_SYSTEM_EVENTS;
    }

    public static AbstractC12579v.b internalGetValueMap() {
        return internalValueMap;
    }

    public static AbstractC12579v.c internalGetVerifier() {
        return C12223b.f36724a;
    }

    @Override // com.google.protobuf.AbstractC12579v.a
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static SessionVerbosity valueOf(int i11) {
        return forNumber(i11);
    }
}
