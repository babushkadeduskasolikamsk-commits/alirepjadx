package com.google.firebase.perf.p116v1;

import com.google.protobuf.AbstractC12579v;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InterfaceC12562m0;
import com.google.protobuf.InterfaceC12576t0;

/* renamed from: com.google.firebase.perf.v1.f */
/* loaded from: classes.dex */
public final class C12233f extends GeneratedMessageLite implements InterfaceC12562m0 {
    public static final int ANDROID_MEMORY_READINGS_FIELD_NUMBER = 4;
    public static final int CPU_METRIC_READINGS_FIELD_NUMBER = 2;
    private static final C12233f DEFAULT_INSTANCE;
    public static final int GAUGE_METADATA_FIELD_NUMBER = 3;
    private static volatile InterfaceC12576t0 PARSER = null;
    public static final int SESSION_ID_FIELD_NUMBER = 1;
    private int bitField0_;
    private C12232e gaugeMetadata_;
    private String sessionId_ = "";
    private AbstractC12579v.e cpuMetricReadings_ = GeneratedMessageLite.m45039x();
    private AbstractC12579v.e androidMemoryReadings_ = GeneratedMessageLite.m45039x();

    /* renamed from: com.google.firebase.perf.v1.f$a */
    /* loaded from: classes5.dex */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f36733a;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f36733a = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f36733a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f36733a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f36733a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f36733a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f36733a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f36733a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* renamed from: com.google.firebase.perf.v1.f$b */
    /* loaded from: classes5.dex */
    public static final class b extends GeneratedMessageLite.AbstractC12504a implements InterfaceC12562m0 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        /* renamed from: C */
        public b m44049C(C12229b c12229b) {
            m45071v();
            ((C12233f) this.f37507b).m44038W(c12229b);
            return this;
        }

        /* renamed from: D */
        public b m44050D(C12231d c12231d) {
            m45071v();
            ((C12233f) this.f37507b).m44039X(c12231d);
            return this;
        }

        /* renamed from: E */
        public b m44051E(C12232e c12232e) {
            m45071v();
            ((C12233f) this.f37507b).m44047h0(c12232e);
            return this;
        }

        /* renamed from: F */
        public b m44052F(String str) {
            m45071v();
            ((C12233f) this.f37507b).m44048i0(str);
            return this;
        }

        public b() {
            super(C12233f.DEFAULT_INSTANCE);
        }
    }

    static {
        C12233f c12233f = new C12233f();
        DEFAULT_INSTANCE = c12233f;
        GeneratedMessageLite.m45037O(C12233f.class, c12233f);
    }

    /* renamed from: c0 */
    public static C12233f m44036c0() {
        return DEFAULT_INSTANCE;
    }

    /* renamed from: g0 */
    public static b m44037g0() {
        return (b) DEFAULT_INSTANCE.m45059s();
    }

    /* renamed from: W */
    public final void m44038W(C12229b c12229b) {
        c12229b.getClass();
        m44040Y();
        this.androidMemoryReadings_.add(c12229b);
    }

    /* renamed from: X */
    public final void m44039X(C12231d c12231d) {
        c12231d.getClass();
        m44041Z();
        this.cpuMetricReadings_.add(c12231d);
    }

    /* renamed from: Y */
    public final void m44040Y() {
        AbstractC12579v.e eVar = this.androidMemoryReadings_;
        if (eVar.mo45207j()) {
            return;
        }
        this.androidMemoryReadings_ = GeneratedMessageLite.m45035K(eVar);
    }

    /* renamed from: Z */
    public final void m44041Z() {
        AbstractC12579v.e eVar = this.cpuMetricReadings_;
        if (eVar.mo45207j()) {
            return;
        }
        this.cpuMetricReadings_ = GeneratedMessageLite.m45035K(eVar);
    }

    /* renamed from: a0 */
    public int m44042a0() {
        return this.androidMemoryReadings_.size();
    }

    /* renamed from: b0 */
    public int m44043b0() {
        return this.cpuMetricReadings_.size();
    }

    /* renamed from: d0 */
    public C12232e m44044d0() {
        C12232e c12232e = this.gaugeMetadata_;
        return c12232e == null ? C12232e.m44022V() : c12232e;
    }

    /* renamed from: e0 */
    public boolean m44045e0() {
        return (this.bitField0_ & 2) != 0;
    }

    /* renamed from: f0 */
    public boolean m44046f0() {
        return (this.bitField0_ & 1) != 0;
    }

    /* renamed from: h0 */
    public final void m44047h0(C12232e c12232e) {
        c12232e.getClass();
        this.gaugeMetadata_ = c12232e;
        this.bitField0_ |= 2;
    }

    /* renamed from: i0 */
    public final void m44048i0(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.sessionId_ = str;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    /* renamed from: v */
    public final Object mo43936v(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        InterfaceC12576t0 c12505b;
        a aVar = null;
        switch (a.f36733a[methodToInvoke.ordinal()]) {
            case 1:
                return new C12233f();
            case 2:
                return new b(aVar);
            case 3:
                return GeneratedMessageLite.m45036M(DEFAULT_INSTANCE, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဈ\u0000\u0002\u001b\u0003ဉ\u0001\u0004\u001b", new Object[]{"bitField0_", "sessionId_", "cpuMetricReadings_", C12231d.class, "gaugeMetadata_", "androidMemoryReadings_", C12229b.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC12576t0 interfaceC12576t0 = PARSER;
                if (interfaceC12576t0 != null) {
                    return interfaceC12576t0;
                }
                synchronized (C12233f.class) {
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
