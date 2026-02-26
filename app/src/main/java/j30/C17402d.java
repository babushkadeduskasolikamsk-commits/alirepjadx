package j30;

import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.C11893o;
import com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite;
import com.google.crypto.tink.shaded.protobuf.InterfaceC11886k0;
import com.google.crypto.tink.shaded.protobuf.InterfaceC11900r0;

/* renamed from: j30.d */
/* loaded from: classes.dex */
public final class C17402d extends GeneratedMessageLite implements InterfaceC11886k0 {
    public static final int AES_CTR_KEY_FIELD_NUMBER = 2;
    private static final C17402d DEFAULT_INSTANCE;
    public static final int HMAC_KEY_FIELD_NUMBER = 3;
    private static volatile InterfaceC11900r0 PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private C17406f aesCtrKey_;
    private C17423u hmacKey_;
    private int version_;

    /* renamed from: j30.d$a */
    /* loaded from: classes5.dex */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f50388a;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f50388a = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f50388a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f50388a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f50388a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f50388a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f50388a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f50388a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* renamed from: j30.d$b */
    /* loaded from: classes5.dex */
    public static final class b extends GeneratedMessageLite.AbstractC11834a implements InterfaceC11886k0 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        /* renamed from: A */
        public b m56697A(int i11) {
            m42185p();
            ((C17402d) this.f35833b).m56691S(i11);
            return this;
        }

        /* renamed from: y */
        public b m56698y(C17406f c17406f) {
            m42185p();
            ((C17402d) this.f35833b).m56695Q(c17406f);
            return this;
        }

        /* renamed from: z */
        public b m56699z(C17423u c17423u) {
            m42185p();
            ((C17402d) this.f35833b).m56696R(c17423u);
            return this;
        }

        public b() {
            super(C17402d.DEFAULT_INSTANCE);
        }
    }

    static {
        C17402d c17402d = new C17402d();
        DEFAULT_INSTANCE = c17402d;
        GeneratedMessageLite.m42158F(C17402d.class, c17402d);
    }

    /* renamed from: O */
    public static b m56689O() {
        return (b) DEFAULT_INSTANCE.m42171m();
    }

    /* renamed from: P */
    public static C17402d m56690P(ByteString byteString, C11893o c11893o) {
        return (C17402d) GeneratedMessageLite.m42153A(DEFAULT_INSTANCE, byteString, c11893o);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S */
    public void m56691S(int i11) {
        this.version_ = i11;
    }

    /* renamed from: L */
    public C17406f m56692L() {
        C17406f c17406f = this.aesCtrKey_;
        return c17406f == null ? C17406f.m56723L() : c17406f;
    }

    /* renamed from: M */
    public C17423u m56693M() {
        C17423u c17423u = this.hmacKey_;
        return c17423u == null ? C17423u.m56883L() : c17423u;
    }

    /* renamed from: N */
    public int m56694N() {
        return this.version_;
    }

    /* renamed from: Q */
    public final void m56695Q(C17406f c17406f) {
        c17406f.getClass();
        this.aesCtrKey_ = c17406f;
    }

    /* renamed from: R */
    public final void m56696R(C17423u c17423u) {
        c17423u.getClass();
        this.hmacKey_ = c17423u;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite
    /* renamed from: p */
    public final Object mo42012p(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        InterfaceC11900r0 c11835b;
        a aVar = null;
        switch (a.f50388a[methodToInvoke.ordinal()]) {
            case 1:
                return new C17402d();
            case 2:
                return new b(aVar);
            case 3:
                return GeneratedMessageLite.m42165z(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\t", new Object[]{"version_", "aesCtrKey_", "hmacKey_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC11900r0 interfaceC11900r0 = PARSER;
                if (interfaceC11900r0 != null) {
                    return interfaceC11900r0;
                }
                synchronized (C17402d.class) {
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
