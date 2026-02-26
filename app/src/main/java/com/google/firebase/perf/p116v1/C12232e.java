package com.google.firebase.perf.p116v1;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InterfaceC12562m0;
import com.google.protobuf.InterfaceC12576t0;

/* renamed from: com.google.firebase.perf.v1.e */
/* loaded from: classes5.dex */
public final class C12232e extends GeneratedMessageLite implements InterfaceC12562m0 {
    public static final int CPU_CLOCK_RATE_KHZ_FIELD_NUMBER = 2;
    public static final int CPU_PROCESSOR_COUNT_FIELD_NUMBER = 6;
    private static final C12232e DEFAULT_INSTANCE;
    public static final int DEVICE_RAM_SIZE_KB_FIELD_NUMBER = 3;
    public static final int MAX_APP_JAVA_HEAP_MEMORY_KB_FIELD_NUMBER = 4;
    public static final int MAX_ENCOURAGED_APP_JAVA_HEAP_MEMORY_KB_FIELD_NUMBER = 5;
    private static volatile InterfaceC12576t0 PARSER = null;
    public static final int PROCESS_NAME_FIELD_NUMBER = 1;
    private int bitField0_;
    private int cpuClockRateKhz_;
    private int cpuProcessorCount_;
    private int deviceRamSizeKb_;
    private int maxAppJavaHeapMemoryKb_;
    private int maxEncouragedAppJavaHeapMemoryKb_;
    private String processName_ = "";

    /* renamed from: com.google.firebase.perf.v1.e$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f36732a;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f36732a = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f36732a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f36732a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f36732a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f36732a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f36732a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f36732a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* renamed from: com.google.firebase.perf.v1.e$b */
    public static final class b extends GeneratedMessageLite.AbstractC12504a implements InterfaceC12562m0 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        /* renamed from: C */
        public b m44028C(int i11) {
            m45071v();
            ((C12232e) this.f37507b).m44025Y(i11);
            return this;
        }

        /* renamed from: D */
        public b m44029D(int i11) {
            m45071v();
            ((C12232e) this.f37507b).m44026Z(i11);
            return this;
        }

        /* renamed from: E */
        public b m44030E(int i11) {
            m45071v();
            ((C12232e) this.f37507b).m44027a0(i11);
            return this;
        }

        public b() {
            super(C12232e.DEFAULT_INSTANCE);
        }
    }

    static {
        C12232e c12232e = new C12232e();
        DEFAULT_INSTANCE = c12232e;
        GeneratedMessageLite.m45037O(C12232e.class, c12232e);
    }

    /* renamed from: V */
    public static C12232e m44022V() {
        return DEFAULT_INSTANCE;
    }

    /* renamed from: X */
    public static b m44023X() {
        return (b) DEFAULT_INSTANCE.m45059s();
    }

    /* renamed from: W */
    public boolean m44024W() {
        return (this.bitField0_ & 16) != 0;
    }

    /* renamed from: Y */
    public final void m44025Y(int i11) {
        this.bitField0_ |= 8;
        this.deviceRamSizeKb_ = i11;
    }

    /* renamed from: Z */
    public final void m44026Z(int i11) {
        this.bitField0_ |= 16;
        this.maxAppJavaHeapMemoryKb_ = i11;
    }

    /* renamed from: a0 */
    public final void m44027a0(int i11) {
        this.bitField0_ |= 32;
        this.maxEncouragedAppJavaHeapMemoryKb_ = i11;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    /* renamed from: v */
    public final Object mo43936v(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        InterfaceC12576t0 c12505b;
        a aVar = null;
        switch (a.f36732a[methodToInvoke.ordinal()]) {
            case 1:
                return new C12232e();
            case 2:
                return new b(aVar);
            case 3:
                return GeneratedMessageLite.m45036M(DEFAULT_INSTANCE, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဈ\u0000\u0002င\u0001\u0003င\u0003\u0004င\u0004\u0005င\u0005\u0006င\u0002", new Object[]{"bitField0_", "processName_", "cpuClockRateKhz_", "deviceRamSizeKb_", "maxAppJavaHeapMemoryKb_", "maxEncouragedAppJavaHeapMemoryKb_", "cpuProcessorCount_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC12576t0 interfaceC12576t0 = PARSER;
                if (interfaceC12576t0 != null) {
                    return interfaceC12576t0;
                }
                synchronized (C12232e.class) {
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
