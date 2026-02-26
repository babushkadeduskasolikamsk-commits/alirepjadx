package com.google.firebase.perf.p116v1;

import com.google.protobuf.AbstractC12528a;
import com.google.protobuf.AbstractC12579v;
import com.google.protobuf.C12544f0;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InterfaceC12562m0;
import com.google.protobuf.InterfaceC12576t0;
import com.google.protobuf.MapFieldLite;
import com.google.protobuf.WireFormat;
import java.util.List;

/* loaded from: classes.dex */
public final class NetworkRequestMetric extends GeneratedMessageLite implements InterfaceC12562m0 {
    public static final int CLIENT_START_TIME_US_FIELD_NUMBER = 7;
    public static final int CUSTOM_ATTRIBUTES_FIELD_NUMBER = 12;
    private static final NetworkRequestMetric DEFAULT_INSTANCE;
    public static final int HTTP_METHOD_FIELD_NUMBER = 2;
    public static final int HTTP_RESPONSE_CODE_FIELD_NUMBER = 5;
    public static final int NETWORK_CLIENT_ERROR_REASON_FIELD_NUMBER = 11;
    private static volatile InterfaceC12576t0 PARSER = null;
    public static final int PERF_SESSIONS_FIELD_NUMBER = 13;
    public static final int REQUEST_PAYLOAD_BYTES_FIELD_NUMBER = 3;
    public static final int RESPONSE_CONTENT_TYPE_FIELD_NUMBER = 6;
    public static final int RESPONSE_PAYLOAD_BYTES_FIELD_NUMBER = 4;
    public static final int TIME_TO_REQUEST_COMPLETED_US_FIELD_NUMBER = 8;
    public static final int TIME_TO_RESPONSE_COMPLETED_US_FIELD_NUMBER = 10;
    public static final int TIME_TO_RESPONSE_INITIATED_US_FIELD_NUMBER = 9;
    public static final int URL_FIELD_NUMBER = 1;
    private int bitField0_;
    private long clientStartTimeUs_;
    private int httpMethod_;
    private int httpResponseCode_;
    private int networkClientErrorReason_;
    private long requestPayloadBytes_;
    private long responsePayloadBytes_;
    private long timeToRequestCompletedUs_;
    private long timeToResponseCompletedUs_;
    private long timeToResponseInitiatedUs_;
    private MapFieldLite<String, String> customAttributes_ = MapFieldLite.emptyMapField();
    private String url_ = "";
    private String responseContentType_ = "";
    private AbstractC12579v.e perfSessions_ = GeneratedMessageLite.m45039x();

    public enum HttpMethod implements AbstractC12579v.a {
        HTTP_METHOD_UNKNOWN(0),
        GET(1),
        PUT(2),
        POST(3),
        DELETE(4),
        HEAD(5),
        PATCH(6),
        OPTIONS(7),
        TRACE(8),
        CONNECT(9);

        public static final int CONNECT_VALUE = 9;
        public static final int DELETE_VALUE = 4;
        public static final int GET_VALUE = 1;
        public static final int HEAD_VALUE = 5;
        public static final int HTTP_METHOD_UNKNOWN_VALUE = 0;
        public static final int OPTIONS_VALUE = 7;
        public static final int PATCH_VALUE = 6;
        public static final int POST_VALUE = 3;
        public static final int PUT_VALUE = 2;
        public static final int TRACE_VALUE = 8;
        private static final AbstractC12579v.b internalValueMap = new C12215a();
        private final int value;

        /* renamed from: com.google.firebase.perf.v1.NetworkRequestMetric$HttpMethod$a */
        public class C12215a implements AbstractC12579v.b {
        }

        /* renamed from: com.google.firebase.perf.v1.NetworkRequestMetric$HttpMethod$b */
        public static final class C12216b implements AbstractC12579v.c {

            /* renamed from: a */
            public static final AbstractC12579v.c f36720a = new C12216b();

            @Override // com.google.protobuf.AbstractC12579v.c
            /* renamed from: a */
            public boolean mo40530a(int i11) {
                return HttpMethod.forNumber(i11) != null;
            }
        }

        HttpMethod(int i11) {
            this.value = i11;
        }

        public static HttpMethod forNumber(int i11) {
            switch (i11) {
                case 0:
                    return HTTP_METHOD_UNKNOWN;
                case 1:
                    return GET;
                case 2:
                    return PUT;
                case 3:
                    return POST;
                case 4:
                    return DELETE;
                case 5:
                    return HEAD;
                case 6:
                    return PATCH;
                case 7:
                    return OPTIONS;
                case 8:
                    return TRACE;
                case 9:
                    return CONNECT;
                default:
                    return null;
            }
        }

        public static AbstractC12579v.b internalGetValueMap() {
            return internalValueMap;
        }

        public static AbstractC12579v.c internalGetVerifier() {
            return C12216b.f36720a;
        }

        @Override // com.google.protobuf.AbstractC12579v.a
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static HttpMethod valueOf(int i11) {
            return forNumber(i11);
        }
    }

    public enum NetworkClientErrorReason implements AbstractC12579v.a {
        NETWORK_CLIENT_ERROR_REASON_UNKNOWN(0),
        GENERIC_CLIENT_ERROR(1);

        public static final int GENERIC_CLIENT_ERROR_VALUE = 1;
        public static final int NETWORK_CLIENT_ERROR_REASON_UNKNOWN_VALUE = 0;
        private static final AbstractC12579v.b internalValueMap = new C12217a();
        private final int value;

        /* renamed from: com.google.firebase.perf.v1.NetworkRequestMetric$NetworkClientErrorReason$a */
        public class C12217a implements AbstractC12579v.b {
        }

        /* renamed from: com.google.firebase.perf.v1.NetworkRequestMetric$NetworkClientErrorReason$b */
        public static final class C12218b implements AbstractC12579v.c {

            /* renamed from: a */
            public static final AbstractC12579v.c f36721a = new C12218b();

            @Override // com.google.protobuf.AbstractC12579v.c
            /* renamed from: a */
            public boolean mo40530a(int i11) {
                return NetworkClientErrorReason.forNumber(i11) != null;
            }
        }

        NetworkClientErrorReason(int i11) {
            this.value = i11;
        }

        public static NetworkClientErrorReason forNumber(int i11) {
            if (i11 == 0) {
                return NETWORK_CLIENT_ERROR_REASON_UNKNOWN;
            }
            if (i11 != 1) {
                return null;
            }
            return GENERIC_CLIENT_ERROR;
        }

        public static AbstractC12579v.b internalGetValueMap() {
            return internalValueMap;
        }

        public static AbstractC12579v.c internalGetVerifier() {
            return C12218b.f36721a;
        }

        @Override // com.google.protobuf.AbstractC12579v.a
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static NetworkClientErrorReason valueOf(int i11) {
            return forNumber(i11);
        }
    }

    /* renamed from: com.google.firebase.perf.v1.NetworkRequestMetric$a */
    public static /* synthetic */ class C12219a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f36722a;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f36722a = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f36722a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f36722a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f36722a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f36722a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f36722a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f36722a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* renamed from: com.google.firebase.perf.v1.NetworkRequestMetric$b */
    public static final class C12220b extends GeneratedMessageLite.AbstractC12504a implements InterfaceC12562m0 {
        public /* synthetic */ C12220b(C12219a c12219a) {
            this();
        }

        /* renamed from: C */
        public C12220b m43942C(Iterable iterable) {
            m45071v();
            ((NetworkRequestMetric) this.f37507b).m43921f0(iterable);
            return this;
        }

        /* renamed from: D */
        public C12220b m43943D() {
            m45071v();
            ((NetworkRequestMetric) this.f37507b).m43922g0();
            return this;
        }

        /* renamed from: E */
        public long m43944E() {
            return ((NetworkRequestMetric) this.f37507b).m43933s0();
        }

        /* renamed from: F */
        public boolean m43945F() {
            return ((NetworkRequestMetric) this.f37507b).m43935u0();
        }

        /* renamed from: G */
        public boolean m43946G() {
            return ((NetworkRequestMetric) this.f37507b).m43938w0();
        }

        /* renamed from: H */
        public boolean m43947H() {
            return ((NetworkRequestMetric) this.f37507b).m43908A0();
        }

        /* renamed from: I */
        public C12220b m43948I(long j11) {
            m45071v();
            ((NetworkRequestMetric) this.f37507b).m43910D0(j11);
            return this;
        }

        /* renamed from: J */
        public C12220b m43949J(HttpMethod httpMethod) {
            m45071v();
            ((NetworkRequestMetric) this.f37507b).m43911E0(httpMethod);
            return this;
        }

        /* renamed from: K */
        public C12220b m43950K(int i11) {
            m45071v();
            ((NetworkRequestMetric) this.f37507b).m43912F0(i11);
            return this;
        }

        /* renamed from: L */
        public C12220b m43951L(NetworkClientErrorReason networkClientErrorReason) {
            m45071v();
            ((NetworkRequestMetric) this.f37507b).m43913G0(networkClientErrorReason);
            return this;
        }

        /* renamed from: M */
        public C12220b m43952M(long j11) {
            m45071v();
            ((NetworkRequestMetric) this.f37507b).m43914H0(j11);
            return this;
        }

        /* renamed from: N */
        public C12220b m43953N(String str) {
            m45071v();
            ((NetworkRequestMetric) this.f37507b).m43915I0(str);
            return this;
        }

        /* renamed from: O */
        public C12220b m43954O(long j11) {
            m45071v();
            ((NetworkRequestMetric) this.f37507b).m43916J0(j11);
            return this;
        }

        /* renamed from: P */
        public C12220b m43955P(long j11) {
            m45071v();
            ((NetworkRequestMetric) this.f37507b).m43917K0(j11);
            return this;
        }

        /* renamed from: Q */
        public C12220b m43956Q(long j11) {
            m45071v();
            ((NetworkRequestMetric) this.f37507b).m43918L0(j11);
            return this;
        }

        /* renamed from: R */
        public C12220b m43957R(long j11) {
            m45071v();
            ((NetworkRequestMetric) this.f37507b).m43919M0(j11);
            return this;
        }

        /* renamed from: S */
        public C12220b m43958S(String str) {
            m45071v();
            ((NetworkRequestMetric) this.f37507b).m43920N0(str);
            return this;
        }

        public C12220b() {
            super(NetworkRequestMetric.DEFAULT_INSTANCE);
        }
    }

    /* renamed from: com.google.firebase.perf.v1.NetworkRequestMetric$c */
    public static final class C12221c {

        /* renamed from: a */
        public static final C12544f0 f36723a;

        static {
            WireFormat.FieldType fieldType = WireFormat.FieldType.STRING;
            f36723a = C12544f0.m45377d(fieldType, "", fieldType, "");
        }
    }

    static {
        NetworkRequestMetric networkRequestMetric = new NetworkRequestMetric();
        DEFAULT_INSTANCE = networkRequestMetric;
        GeneratedMessageLite.m45037O(NetworkRequestMetric.class, networkRequestMetric);
    }

    /* renamed from: C0 */
    public static C12220b m43892C0() {
        return (C12220b) DEFAULT_INSTANCE.m45059s();
    }

    /* renamed from: j0 */
    public static NetworkRequestMetric m43907j0() {
        return DEFAULT_INSTANCE;
    }

    /* renamed from: A0 */
    public boolean m43908A0() {
        return (this.bitField0_ & 1024) != 0;
    }

    /* renamed from: B0 */
    public boolean m43909B0() {
        return (this.bitField0_ & 512) != 0;
    }

    /* renamed from: D0 */
    public final void m43910D0(long j11) {
        this.bitField0_ |= 128;
        this.clientStartTimeUs_ = j11;
    }

    /* renamed from: E0 */
    public final void m43911E0(HttpMethod httpMethod) {
        this.httpMethod_ = httpMethod.getNumber();
        this.bitField0_ |= 2;
    }

    /* renamed from: F0 */
    public final void m43912F0(int i11) {
        this.bitField0_ |= 32;
        this.httpResponseCode_ = i11;
    }

    /* renamed from: G0 */
    public final void m43913G0(NetworkClientErrorReason networkClientErrorReason) {
        this.networkClientErrorReason_ = networkClientErrorReason.getNumber();
        this.bitField0_ |= 16;
    }

    /* renamed from: H0 */
    public final void m43914H0(long j11) {
        this.bitField0_ |= 4;
        this.requestPayloadBytes_ = j11;
    }

    /* renamed from: I0 */
    public final void m43915I0(String str) {
        str.getClass();
        this.bitField0_ |= 64;
        this.responseContentType_ = str;
    }

    /* renamed from: J0 */
    public final void m43916J0(long j11) {
        this.bitField0_ |= 8;
        this.responsePayloadBytes_ = j11;
    }

    /* renamed from: K0 */
    public final void m43917K0(long j11) {
        this.bitField0_ |= 256;
        this.timeToRequestCompletedUs_ = j11;
    }

    /* renamed from: L0 */
    public final void m43918L0(long j11) {
        this.bitField0_ |= 1024;
        this.timeToResponseCompletedUs_ = j11;
    }

    /* renamed from: M0 */
    public final void m43919M0(long j11) {
        this.bitField0_ |= 512;
        this.timeToResponseInitiatedUs_ = j11;
    }

    /* renamed from: N0 */
    public final void m43920N0(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.url_ = str;
    }

    /* renamed from: f0 */
    public final void m43921f0(Iterable iterable) {
        m43923h0();
        AbstractC12528a.m45194b(iterable, this.perfSessions_);
    }

    /* renamed from: g0 */
    public final void m43922g0() {
        this.bitField0_ &= -65;
        this.responseContentType_ = m43907j0().m43929o0();
    }

    /* renamed from: h0 */
    public final void m43923h0() {
        AbstractC12579v.e eVar = this.perfSessions_;
        if (eVar.mo45207j()) {
            return;
        }
        this.perfSessions_ = GeneratedMessageLite.m45035K(eVar);
    }

    /* renamed from: i0 */
    public long m43924i0() {
        return this.clientStartTimeUs_;
    }

    /* renamed from: k0 */
    public HttpMethod m43925k0() {
        HttpMethod httpMethodForNumber = HttpMethod.forNumber(this.httpMethod_);
        return httpMethodForNumber == null ? HttpMethod.HTTP_METHOD_UNKNOWN : httpMethodForNumber;
    }

    /* renamed from: l0 */
    public int m43926l0() {
        return this.httpResponseCode_;
    }

    /* renamed from: m0 */
    public List m43927m0() {
        return this.perfSessions_;
    }

    /* renamed from: n0 */
    public long m43928n0() {
        return this.requestPayloadBytes_;
    }

    /* renamed from: o0 */
    public String m43929o0() {
        return this.responseContentType_;
    }

    /* renamed from: p0 */
    public long m43930p0() {
        return this.responsePayloadBytes_;
    }

    /* renamed from: q0 */
    public long m43931q0() {
        return this.timeToRequestCompletedUs_;
    }

    /* renamed from: r0 */
    public long m43932r0() {
        return this.timeToResponseCompletedUs_;
    }

    /* renamed from: s0 */
    public long m43933s0() {
        return this.timeToResponseInitiatedUs_;
    }

    /* renamed from: t0 */
    public String m43934t0() {
        return this.url_;
    }

    /* renamed from: u0 */
    public boolean m43935u0() {
        return (this.bitField0_ & 128) != 0;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    /* renamed from: v */
    public final Object mo43936v(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        InterfaceC12576t0 c12505b;
        C12219a c12219a = null;
        switch (C12219a.f36722a[methodToInvoke.ordinal()]) {
            case 1:
                return new NetworkRequestMetric();
            case 2:
                return new C12220b(c12219a);
            case 3:
                return GeneratedMessageLite.m45036M(DEFAULT_INSTANCE, "\u0001\r\u0000\u0001\u0001\r\r\u0001\u0001\u0000\u0001ဈ\u0000\u0002᠌\u0001\u0003ဂ\u0002\u0004ဂ\u0003\u0005င\u0005\u0006ဈ\u0006\u0007ဂ\u0007\bဂ\b\tဂ\t\nဂ\n\u000b᠌\u0004\f2\r\u001b", new Object[]{"bitField0_", "url_", "httpMethod_", HttpMethod.internalGetVerifier(), "requestPayloadBytes_", "responsePayloadBytes_", "httpResponseCode_", "responseContentType_", "clientStartTimeUs_", "timeToRequestCompletedUs_", "timeToResponseInitiatedUs_", "timeToResponseCompletedUs_", "networkClientErrorReason_", NetworkClientErrorReason.internalGetVerifier(), "customAttributes_", C12221c.f36723a, "perfSessions_", C12235h.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC12576t0 interfaceC12576t0 = PARSER;
                if (interfaceC12576t0 != null) {
                    return interfaceC12576t0;
                }
                synchronized (NetworkRequestMetric.class) {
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
    public boolean m43937v0() {
        return (this.bitField0_ & 2) != 0;
    }

    /* renamed from: w0 */
    public boolean m43938w0() {
        return (this.bitField0_ & 32) != 0;
    }

    /* renamed from: x0 */
    public boolean m43939x0() {
        return (this.bitField0_ & 4) != 0;
    }

    /* renamed from: y0 */
    public boolean m43940y0() {
        return (this.bitField0_ & 8) != 0;
    }

    /* renamed from: z0 */
    public boolean m43941z0() {
        return (this.bitField0_ & 256) != 0;
    }
}
