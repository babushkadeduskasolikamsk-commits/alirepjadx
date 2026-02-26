package com.google.firebase.perf.p116v1;

import com.google.firebase.perf.p116v1.C12228a;
import com.google.protobuf.C12544f0;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InterfaceC12562m0;
import com.google.protobuf.InterfaceC12576t0;
import com.google.protobuf.MapFieldLite;
import com.google.protobuf.WireFormat;
import java.util.Map;

/* renamed from: com.google.firebase.perf.v1.c */
/* loaded from: classes.dex */
public final class C12230c extends GeneratedMessageLite implements InterfaceC12562m0 {
    public static final int ANDROID_APP_INFO_FIELD_NUMBER = 3;
    public static final int APPLICATION_PROCESS_STATE_FIELD_NUMBER = 5;
    public static final int APP_INSTANCE_ID_FIELD_NUMBER = 2;
    public static final int CUSTOM_ATTRIBUTES_FIELD_NUMBER = 6;
    private static final C12230c DEFAULT_INSTANCE;
    public static final int GOOGLE_APP_ID_FIELD_NUMBER = 1;
    private static volatile InterfaceC12576t0 PARSER;
    private C12228a androidAppInfo_;
    private int applicationProcessState_;
    private int bitField0_;
    private MapFieldLite<String, String> customAttributes_ = MapFieldLite.emptyMapField();
    private String googleAppId_ = "";
    private String appInstanceId_ = "";

    /* renamed from: com.google.firebase.perf.v1.c$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f36729a;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f36729a = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f36729a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f36729a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f36729a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f36729a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f36729a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f36729a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* renamed from: com.google.firebase.perf.v1.c$b */
    public static final class b extends GeneratedMessageLite.AbstractC12504a implements InterfaceC12562m0 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        /* renamed from: C */
        public boolean m44001C() {
            return ((C12230c) this.f37507b).m43993b0();
        }

        /* renamed from: D */
        public b m44002D(Map map) {
            m45071v();
            ((C12230c) this.f37507b).m43991Z().putAll(map);
            return this;
        }

        /* renamed from: E */
        public b m44003E(C12228a.b bVar) {
            m45071v();
            ((C12230c) this.f37507b).m43997g0((C12228a) bVar.m45068r());
            return this;
        }

        /* renamed from: F */
        public b m44004F(String str) {
            m45071v();
            ((C12230c) this.f37507b).m43998h0(str);
            return this;
        }

        /* renamed from: G */
        public b m44005G(ApplicationProcessState applicationProcessState) {
            m45071v();
            ((C12230c) this.f37507b).m43999i0(applicationProcessState);
            return this;
        }

        /* renamed from: H */
        public b m44006H(String str) {
            m45071v();
            ((C12230c) this.f37507b).m44000j0(str);
            return this;
        }

        public b() {
            super(C12230c.DEFAULT_INSTANCE);
        }
    }

    /* renamed from: com.google.firebase.perf.v1.c$c */
    public static final class c {

        /* renamed from: a */
        public static final C12544f0 f36730a;

        static {
            WireFormat.FieldType fieldType = WireFormat.FieldType.STRING;
            f36730a = C12544f0.m45377d(fieldType, "", fieldType, "");
        }
    }

    static {
        C12230c c12230c = new C12230c();
        DEFAULT_INSTANCE = c12230c;
        GeneratedMessageLite.m45037O(C12230c.class, c12230c);
    }

    /* renamed from: Y */
    public static C12230c m43988Y() {
        return DEFAULT_INSTANCE;
    }

    /* renamed from: f0 */
    public static b m43989f0() {
        return (b) DEFAULT_INSTANCE.m45059s();
    }

    /* renamed from: X */
    public C12228a m43990X() {
        C12228a c12228a = this.androidAppInfo_;
        return c12228a == null ? C12228a.m43964V() : c12228a;
    }

    /* renamed from: Z */
    public final Map m43991Z() {
        return m43996e0();
    }

    /* renamed from: a0 */
    public boolean m43992a0() {
        return (this.bitField0_ & 4) != 0;
    }

    /* renamed from: b0 */
    public boolean m43993b0() {
        return (this.bitField0_ & 2) != 0;
    }

    /* renamed from: c0 */
    public boolean m43994c0() {
        return (this.bitField0_ & 8) != 0;
    }

    /* renamed from: d0 */
    public boolean m43995d0() {
        return (this.bitField0_ & 1) != 0;
    }

    /* renamed from: e0 */
    public final MapFieldLite m43996e0() {
        if (!this.customAttributes_.isMutable()) {
            this.customAttributes_ = this.customAttributes_.mutableCopy();
        }
        return this.customAttributes_;
    }

    /* renamed from: g0 */
    public final void m43997g0(C12228a c12228a) {
        c12228a.getClass();
        this.androidAppInfo_ = c12228a;
        this.bitField0_ |= 4;
    }

    /* renamed from: h0 */
    public final void m43998h0(String str) {
        str.getClass();
        this.bitField0_ |= 2;
        this.appInstanceId_ = str;
    }

    /* renamed from: i0 */
    public final void m43999i0(ApplicationProcessState applicationProcessState) {
        this.applicationProcessState_ = applicationProcessState.getNumber();
        this.bitField0_ |= 8;
    }

    /* renamed from: j0 */
    public final void m44000j0(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.googleAppId_ = str;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    /* renamed from: v */
    public final Object mo43936v(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        InterfaceC12576t0 c12505b;
        a aVar = null;
        switch (a.f36729a[methodToInvoke.ordinal()]) {
            case 1:
                return new C12230c();
            case 2:
                return new b(aVar);
            case 3:
                return GeneratedMessageLite.m45036M(DEFAULT_INSTANCE, "\u0001\u0005\u0000\u0001\u0001\u0006\u0005\u0001\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဉ\u0002\u0005᠌\u0003\u00062", new Object[]{"bitField0_", "googleAppId_", "appInstanceId_", "androidAppInfo_", "applicationProcessState_", ApplicationProcessState.internalGetVerifier(), "customAttributes_", c.f36730a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC12576t0 interfaceC12576t0 = PARSER;
                if (interfaceC12576t0 != null) {
                    return interfaceC12576t0;
                }
                synchronized (C12230c.class) {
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
