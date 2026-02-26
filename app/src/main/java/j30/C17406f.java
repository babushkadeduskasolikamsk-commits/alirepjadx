package j30;

import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.C11893o;
import com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite;
import com.google.crypto.tink.shaded.protobuf.InterfaceC11886k0;
import com.google.crypto.tink.shaded.protobuf.InterfaceC11900r0;

/* renamed from: j30.f */
/* loaded from: classes5.dex */
public final class C17406f extends GeneratedMessageLite implements InterfaceC11886k0 {
    private static final C17406f DEFAULT_INSTANCE;
    public static final int KEY_VALUE_FIELD_NUMBER = 3;
    public static final int PARAMS_FIELD_NUMBER = 2;
    private static volatile InterfaceC11900r0 PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private ByteString keyValue_ = ByteString.EMPTY;
    private C17410h params_;
    private int version_;

    /* renamed from: j30.f$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f50392a;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f50392a = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f50392a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f50392a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f50392a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f50392a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f50392a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f50392a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* renamed from: j30.f$b */
    public static final class b extends GeneratedMessageLite.AbstractC11834a implements InterfaceC11886k0 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        /* renamed from: A */
        public b m56732A(int i11) {
            m42185p();
            ((C17406f) this.f35833b).m56727T(i11);
            return this;
        }

        /* renamed from: y */
        public b m56733y(ByteString byteString) {
            m42185p();
            ((C17406f) this.f35833b).m56726R(byteString);
            return this;
        }

        /* renamed from: z */
        public b m56734z(C17410h c17410h) {
            m42185p();
            ((C17406f) this.f35833b).m56731S(c17410h);
            return this;
        }

        public b() {
            super(C17406f.DEFAULT_INSTANCE);
        }
    }

    static {
        C17406f c17406f = new C17406f();
        DEFAULT_INSTANCE = c17406f;
        GeneratedMessageLite.m42158F(C17406f.class, c17406f);
    }

    /* renamed from: L */
    public static C17406f m56723L() {
        return DEFAULT_INSTANCE;
    }

    /* renamed from: P */
    public static b m56724P() {
        return (b) DEFAULT_INSTANCE.m42171m();
    }

    /* renamed from: Q */
    public static C17406f m56725Q(ByteString byteString, C11893o c11893o) {
        return (C17406f) GeneratedMessageLite.m42153A(DEFAULT_INSTANCE, byteString, c11893o);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R */
    public void m56726R(ByteString byteString) {
        byteString.getClass();
        this.keyValue_ = byteString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T */
    public void m56727T(int i11) {
        this.version_ = i11;
    }

    /* renamed from: M */
    public ByteString m56728M() {
        return this.keyValue_;
    }

    /* renamed from: N */
    public C17410h m56729N() {
        C17410h c17410h = this.params_;
        return c17410h == null ? C17410h.m56763J() : c17410h;
    }

    /* renamed from: O */
    public int m56730O() {
        return this.version_;
    }

    /* renamed from: S */
    public final void m56731S(C17410h c17410h) {
        c17410h.getClass();
        this.params_ = c17410h;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite
    /* renamed from: p */
    public final Object mo42012p(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        InterfaceC11900r0 c11835b;
        a aVar = null;
        switch (a.f50392a[methodToInvoke.ordinal()]) {
            case 1:
                return new C17406f();
            case 2:
                return new b(aVar);
            case 3:
                return GeneratedMessageLite.m42165z(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\n", new Object[]{"version_", "params_", "keyValue_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC11900r0 interfaceC11900r0 = PARSER;
                if (interfaceC11900r0 != null) {
                    return interfaceC11900r0;
                }
                synchronized (C17406f.class) {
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
