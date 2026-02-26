package com.google.firebase.perf.p116v1;

import com.google.firebase.perf.p116v1.C12230c;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InterfaceC12576t0;
import d50.InterfaceC13969a;

/* renamed from: com.google.firebase.perf.v1.g */
/* loaded from: classes.dex */
public final class C12234g extends GeneratedMessageLite implements InterfaceC13969a {
    public static final int APPLICATION_INFO_FIELD_NUMBER = 1;
    private static final C12234g DEFAULT_INSTANCE;
    public static final int GAUGE_METRIC_FIELD_NUMBER = 4;
    public static final int NETWORK_REQUEST_METRIC_FIELD_NUMBER = 3;
    private static volatile InterfaceC12576t0 PARSER = null;
    public static final int TRACE_METRIC_FIELD_NUMBER = 2;
    public static final int TRANSPORT_INFO_FIELD_NUMBER = 5;
    private C12230c applicationInfo_;
    private int bitField0_;
    private C12233f gaugeMetric_;
    private NetworkRequestMetric networkRequestMetric_;
    private C12236i traceMetric_;
    private TransportInfo transportInfo_;

    /* renamed from: com.google.firebase.perf.v1.g$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f36734a;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f36734a = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f36734a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f36734a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f36734a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f36734a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f36734a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f36734a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* renamed from: com.google.firebase.perf.v1.g$b */
    public static final class b extends GeneratedMessageLite.AbstractC12504a implements InterfaceC13969a {
        public /* synthetic */ b(a aVar) {
            this();
        }

        /* renamed from: C */
        public b m44071C(C12230c.b bVar) {
            m45071v();
            ((C12234g) this.f37507b).m44061Z((C12230c) bVar.m45068r());
            return this;
        }

        /* renamed from: D */
        public b m44072D(C12233f c12233f) {
            m45071v();
            ((C12234g) this.f37507b).m44062a0(c12233f);
            return this;
        }

        /* renamed from: E */
        public b m44073E(NetworkRequestMetric networkRequestMetric) {
            m45071v();
            ((C12234g) this.f37507b).m44063b0(networkRequestMetric);
            return this;
        }

        /* renamed from: F */
        public b m44074F(C12236i c12236i) {
            m45071v();
            ((C12234g) this.f37507b).m44065c0(c12236i);
            return this;
        }

        @Override // d50.InterfaceC13969a
        /* renamed from: c */
        public boolean mo44064c() {
            return ((C12234g) this.f37507b).mo44064c();
        }

        @Override // d50.InterfaceC13969a
        /* renamed from: d */
        public boolean mo44066d() {
            return ((C12234g) this.f37507b).mo44066d();
        }

        @Override // d50.InterfaceC13969a
        /* renamed from: e */
        public NetworkRequestMetric mo44067e() {
            return ((C12234g) this.f37507b).mo44067e();
        }

        @Override // d50.InterfaceC13969a
        /* renamed from: h */
        public boolean mo44068h() {
            return ((C12234g) this.f37507b).mo44068h();
        }

        @Override // d50.InterfaceC13969a
        /* renamed from: j */
        public C12236i mo44069j() {
            return ((C12234g) this.f37507b).mo44069j();
        }

        @Override // d50.InterfaceC13969a
        /* renamed from: l */
        public C12233f mo44070l() {
            return ((C12234g) this.f37507b).mo44070l();
        }

        public b() {
            super(C12234g.DEFAULT_INSTANCE);
        }
    }

    static {
        C12234g c12234g = new C12234g();
        DEFAULT_INSTANCE = c12234g;
        GeneratedMessageLite.m45037O(C12234g.class, c12234g);
    }

    /* renamed from: Y */
    public static b m44058Y() {
        return (b) DEFAULT_INSTANCE.m45059s();
    }

    /* renamed from: W */
    public C12230c m44059W() {
        C12230c c12230c = this.applicationInfo_;
        return c12230c == null ? C12230c.m43988Y() : c12230c;
    }

    /* renamed from: X */
    public boolean m44060X() {
        return (this.bitField0_ & 1) != 0;
    }

    /* renamed from: Z */
    public final void m44061Z(C12230c c12230c) {
        c12230c.getClass();
        this.applicationInfo_ = c12230c;
        this.bitField0_ |= 1;
    }

    /* renamed from: a0 */
    public final void m44062a0(C12233f c12233f) {
        c12233f.getClass();
        this.gaugeMetric_ = c12233f;
        this.bitField0_ |= 8;
    }

    /* renamed from: b0 */
    public final void m44063b0(NetworkRequestMetric networkRequestMetric) {
        networkRequestMetric.getClass();
        this.networkRequestMetric_ = networkRequestMetric;
        this.bitField0_ |= 4;
    }

    @Override // d50.InterfaceC13969a
    /* renamed from: c */
    public boolean mo44064c() {
        return (this.bitField0_ & 8) != 0;
    }

    /* renamed from: c0 */
    public final void m44065c0(C12236i c12236i) {
        c12236i.getClass();
        this.traceMetric_ = c12236i;
        this.bitField0_ |= 2;
    }

    @Override // d50.InterfaceC13969a
    /* renamed from: d */
    public boolean mo44066d() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // d50.InterfaceC13969a
    /* renamed from: e */
    public NetworkRequestMetric mo44067e() {
        NetworkRequestMetric networkRequestMetric = this.networkRequestMetric_;
        return networkRequestMetric == null ? NetworkRequestMetric.m43907j0() : networkRequestMetric;
    }

    @Override // d50.InterfaceC13969a
    /* renamed from: h */
    public boolean mo44068h() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // d50.InterfaceC13969a
    /* renamed from: j */
    public C12236i mo44069j() {
        C12236i c12236i = this.traceMetric_;
        return c12236i == null ? C12236i.m44098l0() : c12236i;
    }

    @Override // d50.InterfaceC13969a
    /* renamed from: l */
    public C12233f mo44070l() {
        C12233f c12233f = this.gaugeMetric_;
        return c12233f == null ? C12233f.m44036c0() : c12233f;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    /* renamed from: v */
    public final Object mo43936v(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        InterfaceC12576t0 c12505b;
        a aVar = null;
        switch (a.f36734a[methodToInvoke.ordinal()]) {
            case 1:
                return new C12234g();
            case 2:
                return new b(aVar);
            case 3:
                return GeneratedMessageLite.m45036M(DEFAULT_INSTANCE, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003\u0005ဉ\u0004", new Object[]{"bitField0_", "applicationInfo_", "traceMetric_", "networkRequestMetric_", "gaugeMetric_", "transportInfo_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC12576t0 interfaceC12576t0 = PARSER;
                if (interfaceC12576t0 != null) {
                    return interfaceC12576t0;
                }
                synchronized (C12234g.class) {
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
