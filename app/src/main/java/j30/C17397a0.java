package j30;

import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.C11893o;
import com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite;
import com.google.crypto.tink.shaded.protobuf.InterfaceC11886k0;
import com.google.crypto.tink.shaded.protobuf.InterfaceC11900r0;

/* renamed from: j30.a0 */
/* loaded from: classes.dex */
public final class C17397a0 extends GeneratedMessageLite implements InterfaceC11886k0 {
    private static final C17397a0 DEFAULT_INSTANCE;
    public static final int PARAMS_FIELD_NUMBER = 2;
    private static volatile InterfaceC11900r0 PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private C17399b0 params_;
    private int version_;

    /* renamed from: j30.a0$a */
    /* loaded from: classes5.dex */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f50383a;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f50383a = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f50383a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f50383a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f50383a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f50383a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f50383a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f50383a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* renamed from: j30.a0$b */
    /* loaded from: classes5.dex */
    public static final class b extends GeneratedMessageLite.AbstractC11834a implements InterfaceC11886k0 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        /* renamed from: y */
        public b m56650y(C17399b0 c17399b0) {
            m42185p();
            ((C17397a0) this.f35833b).m56649O(c17399b0);
            return this;
        }

        /* renamed from: z */
        public b m56651z(int i11) {
            m42185p();
            ((C17397a0) this.f35833b).m56646P(i11);
            return this;
        }

        public b() {
            super(C17397a0.DEFAULT_INSTANCE);
        }
    }

    static {
        C17397a0 c17397a0 = new C17397a0();
        DEFAULT_INSTANCE = c17397a0;
        GeneratedMessageLite.m42158F(C17397a0.class, c17397a0);
    }

    /* renamed from: M */
    public static b m56644M() {
        return (b) DEFAULT_INSTANCE.m42171m();
    }

    /* renamed from: N */
    public static C17397a0 m56645N(ByteString byteString, C11893o c11893o) {
        return (C17397a0) GeneratedMessageLite.m42153A(DEFAULT_INSTANCE, byteString, c11893o);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P */
    public void m56646P(int i11) {
        this.version_ = i11;
    }

    /* renamed from: K */
    public C17399b0 m56647K() {
        C17399b0 c17399b0 = this.params_;
        return c17399b0 == null ? C17399b0.m56664I() : c17399b0;
    }

    /* renamed from: L */
    public int m56648L() {
        return this.version_;
    }

    /* renamed from: O */
    public final void m56649O(C17399b0 c17399b0) {
        c17399b0.getClass();
        this.params_ = c17399b0;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite
    /* renamed from: p */
    public final Object mo42012p(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        InterfaceC11900r0 c11835b;
        a aVar = null;
        switch (a.f50383a[methodToInvoke.ordinal()]) {
            case 1:
                return new C17397a0();
            case 2:
                return new b(aVar);
            case 3:
                return GeneratedMessageLite.m42165z(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\t", new Object[]{"version_", "params_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC11900r0 interfaceC11900r0 = PARSER;
                if (interfaceC11900r0 != null) {
                    return interfaceC11900r0;
                }
                synchronized (C17397a0.class) {
                    try {
                        c11835b = PARSER;
                        if (c11835b == null) {
                            c11835b = new GeneratedMessageLite.C11835b(DEFAULT_INSTANCE);
                            PARSER = c11835b;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return c11835b;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }
}
