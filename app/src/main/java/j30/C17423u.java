package j30;

import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.C11893o;
import com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite;
import com.google.crypto.tink.shaded.protobuf.InterfaceC11886k0;
import com.google.crypto.tink.shaded.protobuf.InterfaceC11900r0;

/* renamed from: j30.u */
/* loaded from: classes.dex */
public final class C17423u extends GeneratedMessageLite implements InterfaceC11886k0 {
    private static final C17423u DEFAULT_INSTANCE;
    public static final int KEY_VALUE_FIELD_NUMBER = 3;
    public static final int PARAMS_FIELD_NUMBER = 2;
    private static volatile InterfaceC11900r0 PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private ByteString keyValue_ = ByteString.EMPTY;
    private C17425w params_;
    private int version_;

    /* renamed from: j30.u$a */
    /* loaded from: classes5.dex */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f50409a;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f50409a = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f50409a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f50409a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f50409a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f50409a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f50409a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f50409a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* renamed from: j30.u$b */
    /* loaded from: classes5.dex */
    public static final class b extends GeneratedMessageLite.AbstractC11834a implements InterfaceC11886k0 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        /* renamed from: A */
        public b m56892A(int i11) {
            m42185p();
            ((C17423u) this.f35833b).m56887T(i11);
            return this;
        }

        /* renamed from: y */
        public b m56893y(ByteString byteString) {
            m42185p();
            ((C17423u) this.f35833b).m56886R(byteString);
            return this;
        }

        /* renamed from: z */
        public b m56894z(C17425w c17425w) {
            m42185p();
            ((C17423u) this.f35833b).m56891S(c17425w);
            return this;
        }

        public b() {
            super(C17423u.DEFAULT_INSTANCE);
        }
    }

    static {
        C17423u c17423u = new C17423u();
        DEFAULT_INSTANCE = c17423u;
        GeneratedMessageLite.m42158F(C17423u.class, c17423u);
    }

    /* renamed from: L */
    public static C17423u m56883L() {
        return DEFAULT_INSTANCE;
    }

    /* renamed from: P */
    public static b m56884P() {
        return (b) DEFAULT_INSTANCE.m42171m();
    }

    /* renamed from: Q */
    public static C17423u m56885Q(ByteString byteString, C11893o c11893o) {
        return (C17423u) GeneratedMessageLite.m42153A(DEFAULT_INSTANCE, byteString, c11893o);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R */
    public void m56886R(ByteString byteString) {
        byteString.getClass();
        this.keyValue_ = byteString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T */
    public void m56887T(int i11) {
        this.version_ = i11;
    }

    /* renamed from: M */
    public ByteString m56888M() {
        return this.keyValue_;
    }

    /* renamed from: N */
    public C17425w m56889N() {
        C17425w c17425w = this.params_;
        return c17425w == null ? C17425w.m56910K() : c17425w;
    }

    /* renamed from: O */
    public int m56890O() {
        return this.version_;
    }

    /* renamed from: S */
    public final void m56891S(C17425w c17425w) {
        c17425w.getClass();
        this.params_ = c17425w;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite
    /* renamed from: p */
    public final Object mo42012p(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        InterfaceC11900r0 c11835b;
        a aVar = null;
        switch (a.f50409a[methodToInvoke.ordinal()]) {
            case 1:
                return new C17423u();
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
                synchronized (C17423u.class) {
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
