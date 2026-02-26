package com.google.firebase.perf.p116v1;

import com.google.protobuf.AbstractC12579v;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InterfaceC12562m0;
import com.google.protobuf.InterfaceC12576t0;
import com.google.protobuf.InterfaceC12581w;

/* renamed from: com.google.firebase.perf.v1.h */
/* loaded from: classes.dex */
public final class C12235h extends GeneratedMessageLite implements InterfaceC12562m0 {
    private static final C12235h DEFAULT_INSTANCE;
    private static volatile InterfaceC12576t0 PARSER = null;
    public static final int SESSION_ID_FIELD_NUMBER = 1;
    public static final int SESSION_VERBOSITY_FIELD_NUMBER = 2;
    private static final InterfaceC12581w sessionVerbosity_converter_ = new a();
    private int bitField0_;
    private String sessionId_ = "";
    private AbstractC12579v.d sessionVerbosity_ = GeneratedMessageLite.m45038w();

    /* renamed from: com.google.firebase.perf.v1.h$a */
    public class a implements InterfaceC12581w {
    }

    /* renamed from: com.google.firebase.perf.v1.h$b */
    public static /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f36735a;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f36735a = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f36735a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f36735a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f36735a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f36735a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f36735a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f36735a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* renamed from: com.google.firebase.perf.v1.h$c */
    public static final class c extends GeneratedMessageLite.AbstractC12504a implements InterfaceC12562m0 {
        public /* synthetic */ c(a aVar) {
            this();
        }

        /* renamed from: C */
        public c m44084C(SessionVerbosity sessionVerbosity) {
            m45071v();
            ((C12235h) this.f37507b).m44080U(sessionVerbosity);
            return this;
        }

        /* renamed from: D */
        public c m44085D(String str) {
            m45071v();
            ((C12235h) this.f37507b).m44079Z(str);
            return this;
        }

        public c() {
            super(C12235h.DEFAULT_INSTANCE);
        }
    }

    static {
        C12235h c12235h = new C12235h();
        DEFAULT_INSTANCE = c12235h;
        GeneratedMessageLite.m45037O(C12235h.class, c12235h);
    }

    /* renamed from: Y */
    public static c m44078Y() {
        return (c) DEFAULT_INSTANCE.m45059s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Z */
    public void m44079Z(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.sessionId_ = str;
    }

    /* renamed from: U */
    public final void m44080U(SessionVerbosity sessionVerbosity) {
        sessionVerbosity.getClass();
        m44081V();
        this.sessionVerbosity_.mo45699Z0(sessionVerbosity.getNumber());
    }

    /* renamed from: V */
    public final void m44081V() {
        AbstractC12579v.d dVar = this.sessionVerbosity_;
        if (dVar.mo45207j()) {
            return;
        }
        this.sessionVerbosity_ = GeneratedMessageLite.m45034J(dVar);
    }

    /* renamed from: W */
    public SessionVerbosity m44082W(int i11) {
        SessionVerbosity sessionVerbosityForNumber = SessionVerbosity.forNumber(this.sessionVerbosity_.getInt(i11));
        return sessionVerbosityForNumber == null ? SessionVerbosity.SESSION_VERBOSITY_NONE : sessionVerbosityForNumber;
    }

    /* renamed from: X */
    public int m44083X() {
        return this.sessionVerbosity_.size();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    /* renamed from: v */
    public final Object mo43936v(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        InterfaceC12576t0 c12505b;
        a aVar = null;
        switch (b.f36735a[methodToInvoke.ordinal()]) {
            case 1:
                return new C12235h();
            case 2:
                return new c(aVar);
            case 3:
                return GeneratedMessageLite.m45036M(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဈ\u0000\u0002ࠞ", new Object[]{"bitField0_", "sessionId_", "sessionVerbosity_", SessionVerbosity.internalGetVerifier()});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC12576t0 interfaceC12576t0 = PARSER;
                if (interfaceC12576t0 != null) {
                    return interfaceC12576t0;
                }
                synchronized (C12235h.class) {
                    try {
                        c12505b = PARSER;
                        if (c12505b == null) {
                            c12505b = new GeneratedMessageLite.C12505b(DEFAULT_INSTANCE);
                            PARSER = c12505b;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return c12505b;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }
}
