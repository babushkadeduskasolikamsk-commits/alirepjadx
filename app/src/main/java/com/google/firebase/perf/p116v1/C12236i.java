package com.google.firebase.perf.p116v1;

import com.google.protobuf.AbstractC12528a;
import com.google.protobuf.AbstractC12579v;
import com.google.protobuf.C12544f0;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InterfaceC12562m0;
import com.google.protobuf.InterfaceC12576t0;
import com.google.protobuf.MapFieldLite;
import com.google.protobuf.WireFormat;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.firebase.perf.v1.i */
/* loaded from: classes.dex */
public final class C12236i extends GeneratedMessageLite implements InterfaceC12562m0 {
    public static final int CLIENT_START_TIME_US_FIELD_NUMBER = 4;
    public static final int COUNTERS_FIELD_NUMBER = 6;
    public static final int CUSTOM_ATTRIBUTES_FIELD_NUMBER = 8;
    private static final C12236i DEFAULT_INSTANCE;
    public static final int DURATION_US_FIELD_NUMBER = 5;
    public static final int IS_AUTO_FIELD_NUMBER = 2;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile InterfaceC12576t0 PARSER = null;
    public static final int PERF_SESSIONS_FIELD_NUMBER = 9;
    public static final int SUBTRACES_FIELD_NUMBER = 7;
    private int bitField0_;
    private long clientStartTimeUs_;
    private long durationUs_;
    private boolean isAuto_;
    private MapFieldLite<String, Long> counters_ = MapFieldLite.emptyMapField();
    private MapFieldLite<String, String> customAttributes_ = MapFieldLite.emptyMapField();
    private String name_ = "";
    private AbstractC12579v.e subtraces_ = GeneratedMessageLite.m45039x();
    private AbstractC12579v.e perfSessions_ = GeneratedMessageLite.m45039x();

    /* renamed from: com.google.firebase.perf.v1.i$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f36736a;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f36736a = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f36736a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f36736a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f36736a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f36736a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f36736a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f36736a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* renamed from: com.google.firebase.perf.v1.i$b */
    public static final class b extends GeneratedMessageLite.AbstractC12504a implements InterfaceC12562m0 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        /* renamed from: C */
        public b m44122C(Iterable iterable) {
            m45071v();
            ((C12236i) this.f37507b).m44096b0(iterable);
            return this;
        }

        /* renamed from: D */
        public b m44123D(Iterable iterable) {
            m45071v();
            ((C12236i) this.f37507b).m44104c0(iterable);
            return this;
        }

        /* renamed from: E */
        public b m44124E(C12235h c12235h) {
            m45071v();
            ((C12236i) this.f37507b).m44105d0(c12235h);
            return this;
        }

        /* renamed from: F */
        public b m44125F(C12236i c12236i) {
            m45071v();
            ((C12236i) this.f37507b).m44106e0(c12236i);
            return this;
        }

        /* renamed from: G */
        public b m44126G(Map map) {
            m45071v();
            ((C12236i) this.f37507b).m44113n0().putAll(map);
            return this;
        }

        /* renamed from: H */
        public b m44127H(Map map) {
            m45071v();
            ((C12236i) this.f37507b).m44099o0().putAll(map);
            return this;
        }

        /* renamed from: I */
        public b m44128I(String str, long j11) {
            str.getClass();
            m45071v();
            ((C12236i) this.f37507b).m44113n0().put(str, Long.valueOf(j11));
            return this;
        }

        /* renamed from: J */
        public b m44129J(String str, String str2) {
            str.getClass();
            str2.getClass();
            m45071v();
            ((C12236i) this.f37507b).m44099o0().put(str, str2);
            return this;
        }

        /* renamed from: K */
        public b m44130K(long j11) {
            m45071v();
            ((C12236i) this.f37507b).m44102y0(j11);
            return this;
        }

        /* renamed from: L */
        public b m44131L(long j11) {
            m45071v();
            ((C12236i) this.f37507b).m44121z0(j11);
            return this;
        }

        /* renamed from: M */
        public b m44132M(String str) {
            m45071v();
            ((C12236i) this.f37507b).m44103A0(str);
            return this;
        }

        public b() {
            super(C12236i.DEFAULT_INSTANCE);
        }
    }

    /* renamed from: com.google.firebase.perf.v1.i$c */
    public static final class c {

        /* renamed from: a */
        public static final C12544f0 f36737a = C12544f0.m45377d(WireFormat.FieldType.STRING, "", WireFormat.FieldType.INT64, 0L);
    }

    /* renamed from: com.google.firebase.perf.v1.i$d */
    public static final class d {

        /* renamed from: a */
        public static final C12544f0 f36738a;

        static {
            WireFormat.FieldType fieldType = WireFormat.FieldType.STRING;
            f36738a = C12544f0.m45377d(fieldType, "", fieldType, "");
        }
    }

    static {
        C12236i c12236i = new C12236i();
        DEFAULT_INSTANCE = c12236i;
        GeneratedMessageLite.m45037O(C12236i.class, c12236i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b0 */
    public void m44096b0(Iterable iterable) {
        m44097g0();
        AbstractC12528a.m45194b(iterable, this.perfSessions_);
    }

    /* renamed from: g0 */
    private void m44097g0() {
        AbstractC12579v.e eVar = this.perfSessions_;
        if (eVar.mo45207j()) {
            return;
        }
        this.perfSessions_ = GeneratedMessageLite.m45035K(eVar);
    }

    /* renamed from: l0 */
    public static C12236i m44098l0() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o0 */
    public Map m44099o0() {
        return m44100w0();
    }

    /* renamed from: w0 */
    private MapFieldLite m44100w0() {
        if (!this.customAttributes_.isMutable()) {
            this.customAttributes_ = this.customAttributes_.mutableCopy();
        }
        return this.customAttributes_;
    }

    /* renamed from: x0 */
    public static b m44101x0() {
        return (b) DEFAULT_INSTANCE.m45059s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y0 */
    public void m44102y0(long j11) {
        this.bitField0_ |= 4;
        this.clientStartTimeUs_ = j11;
    }

    /* renamed from: A0 */
    public final void m44103A0(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.name_ = str;
    }

    /* renamed from: c0 */
    public final void m44104c0(Iterable iterable) {
        m44108h0();
        AbstractC12528a.m45194b(iterable, this.subtraces_);
    }

    /* renamed from: d0 */
    public final void m44105d0(C12235h c12235h) {
        c12235h.getClass();
        m44097g0();
        this.perfSessions_.add(c12235h);
    }

    /* renamed from: e0 */
    public final void m44106e0(C12236i c12236i) {
        c12236i.getClass();
        m44108h0();
        this.subtraces_.add(c12236i);
    }

    /* renamed from: f0 */
    public boolean m44107f0(String str) {
        str.getClass();
        return m44119u0().containsKey(str);
    }

    /* renamed from: h0 */
    public final void m44108h0() {
        AbstractC12579v.e eVar = this.subtraces_;
        if (eVar.mo45207j()) {
            return;
        }
        this.subtraces_ = GeneratedMessageLite.m45035K(eVar);
    }

    /* renamed from: i0 */
    public int m44109i0() {
        return m44118t0().size();
    }

    /* renamed from: j0 */
    public Map m44110j0() {
        return Collections.unmodifiableMap(m44118t0());
    }

    /* renamed from: k0 */
    public Map m44111k0() {
        return Collections.unmodifiableMap(m44119u0());
    }

    /* renamed from: m0 */
    public long m44112m0() {
        return this.durationUs_;
    }

    /* renamed from: n0 */
    public final Map m44113n0() {
        return m44120v0();
    }

    /* renamed from: p0 */
    public String m44114p0() {
        return this.name_;
    }

    /* renamed from: q0 */
    public List m44115q0() {
        return this.perfSessions_;
    }

    /* renamed from: r0 */
    public List m44116r0() {
        return this.subtraces_;
    }

    /* renamed from: s0 */
    public boolean m44117s0() {
        return (this.bitField0_ & 4) != 0;
    }

    /* renamed from: t0 */
    public final MapFieldLite m44118t0() {
        return this.counters_;
    }

    /* renamed from: u0 */
    public final MapFieldLite m44119u0() {
        return this.customAttributes_;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    /* renamed from: v */
    public final Object mo43936v(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        InterfaceC12576t0 c12505b;
        a aVar = null;
        switch (a.f36736a[methodToInvoke.ordinal()]) {
            case 1:
                return new C12236i();
            case 2:
                return new b(aVar);
            case 3:
                return GeneratedMessageLite.m45036M(DEFAULT_INSTANCE, "\u0001\b\u0000\u0001\u0001\t\b\u0002\u0002\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0004ဂ\u0002\u0005ဂ\u0003\u00062\u0007\u001b\b2\t\u001b", new Object[]{"bitField0_", "name_", "isAuto_", "clientStartTimeUs_", "durationUs_", "counters_", c.f36737a, "subtraces_", C12236i.class, "customAttributes_", d.f36738a, "perfSessions_", C12235h.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC12576t0 interfaceC12576t0 = PARSER;
                if (interfaceC12576t0 != null) {
                    return interfaceC12576t0;
                }
                synchronized (C12236i.class) {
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

    /* renamed from: v0 */
    public final MapFieldLite m44120v0() {
        if (!this.counters_.isMutable()) {
            this.counters_ = this.counters_.mutableCopy();
        }
        return this.counters_;
    }

    /* renamed from: z0 */
    public final void m44121z0(long j11) {
        this.bitField0_ |= 8;
        this.durationUs_ = j11;
    }
}
