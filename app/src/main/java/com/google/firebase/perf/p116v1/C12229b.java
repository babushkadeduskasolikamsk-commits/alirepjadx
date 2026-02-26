package com.google.firebase.perf.p116v1;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InterfaceC12562m0;
import com.google.protobuf.InterfaceC12576t0;

/* renamed from: com.google.firebase.perf.v1.b */
/* loaded from: classes5.dex */
public final class C12229b extends GeneratedMessageLite implements InterfaceC12562m0 {
    public static final int CLIENT_TIME_US_FIELD_NUMBER = 1;
    private static final C12229b DEFAULT_INSTANCE;
    private static volatile InterfaceC12576t0 PARSER = null;
    public static final int USED_APP_JAVA_HEAP_MEMORY_KB_FIELD_NUMBER = 2;
    private int bitField0_;
    private long clientTimeUs_;
    private int usedAppJavaHeapMemoryKb_;

    /* renamed from: com.google.firebase.perf.v1.b$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f36728a;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f36728a = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f36728a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f36728a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f36728a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f36728a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f36728a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f36728a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* renamed from: com.google.firebase.perf.v1.b$b */
    public static final class b extends GeneratedMessageLite.AbstractC12504a implements InterfaceC12562m0 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        /* renamed from: C */
        public b m43980C(long j11) {
            m45071v();
            ((C12229b) this.f37507b).m43978V(j11);
            return this;
        }

        /* renamed from: D */
        public b m43981D(int i11) {
            m45071v();
            ((C12229b) this.f37507b).m43979W(i11);
            return this;
        }

        public b() {
            super(C12229b.DEFAULT_INSTANCE);
        }
    }

    static {
        C12229b c12229b = new C12229b();
        DEFAULT_INSTANCE = c12229b;
        GeneratedMessageLite.m45037O(C12229b.class, c12229b);
    }

    /* renamed from: U */
    public static b m43977U() {
        return (b) DEFAULT_INSTANCE.m45059s();
    }

    /* renamed from: V */
    public final void m43978V(long j11) {
        this.bitField0_ |= 1;
        this.clientTimeUs_ = j11;
    }

    /* renamed from: W */
    public final void m43979W(int i11) {
        this.bitField0_ |= 2;
        this.usedAppJavaHeapMemoryKb_ = i11;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    /* renamed from: v */
    public final Object mo43936v(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        InterfaceC12576t0 c12505b;
        a aVar = null;
        switch (a.f36728a[methodToInvoke.ordinal()]) {
            case 1:
                return new C12229b();
            case 2:
                return new b(aVar);
            case 3:
                return GeneratedMessageLite.m45036M(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002င\u0001", new Object[]{"bitField0_", "clientTimeUs_", "usedAppJavaHeapMemoryKb_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC12576t0 interfaceC12576t0 = PARSER;
                if (interfaceC12576t0 != null) {
                    return interfaceC12576t0;
                }
                synchronized (C12229b.class) {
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
