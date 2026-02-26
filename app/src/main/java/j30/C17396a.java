package j30;

import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.C11893o;
import com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite;
import com.google.crypto.tink.shaded.protobuf.InterfaceC11886k0;
import com.google.crypto.tink.shaded.protobuf.InterfaceC11900r0;

/* renamed from: j30.a */
/* loaded from: classes.dex */
public final class C17396a extends GeneratedMessageLite implements InterfaceC11886k0 {
    private static final C17396a DEFAULT_INSTANCE;
    public static final int KEY_VALUE_FIELD_NUMBER = 2;
    public static final int PARAMS_FIELD_NUMBER = 3;
    private static volatile InterfaceC11900r0 PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private ByteString keyValue_ = ByteString.EMPTY;
    private C17400c params_;
    private int version_;

    /* renamed from: j30.a$a */
    /* loaded from: classes5.dex */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f50382a;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f50382a = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f50382a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f50382a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f50382a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f50382a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f50382a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f50382a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* renamed from: j30.a$b */
    /* loaded from: classes5.dex */
    public static final class b extends GeneratedMessageLite.AbstractC11834a implements InterfaceC11886k0 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        /* renamed from: A */
        public b m56638A(int i11) {
            m42185p();
            ((C17396a) this.f35833b).m56637S(i11);
            return this;
        }

        /* renamed from: y */
        public b m56639y(ByteString byteString) {
            m42185p();
            ((C17396a) this.f35833b).m56635Q(byteString);
            return this;
        }

        /* renamed from: z */
        public b m56640z(C17400c c17400c) {
            m42185p();
            ((C17396a) this.f35833b).m56636R(c17400c);
            return this;
        }

        public b() {
            super(C17396a.DEFAULT_INSTANCE);
        }
    }

    static {
        C17396a c17396a = new C17396a();
        DEFAULT_INSTANCE = c17396a;
        GeneratedMessageLite.m42158F(C17396a.class, c17396a);
    }

    /* renamed from: O */
    public static b m56630O() {
        return (b) DEFAULT_INSTANCE.m42171m();
    }

    /* renamed from: P */
    public static C17396a m56631P(ByteString byteString, C11893o c11893o) {
        return (C17396a) GeneratedMessageLite.m42153A(DEFAULT_INSTANCE, byteString, c11893o);
    }

    /* renamed from: L */
    public ByteString m56632L() {
        return this.keyValue_;
    }

    /* renamed from: M */
    public C17400c m56633M() {
        C17400c c17400c = this.params_;
        return c17400c == null ? C17400c.m56669J() : c17400c;
    }

    /* renamed from: N */
    public int m56634N() {
        return this.version_;
    }

    /* renamed from: Q */
    public final void m56635Q(ByteString byteString) {
        byteString.getClass();
        this.keyValue_ = byteString;
    }

    /* renamed from: R */
    public final void m56636R(C17400c c17400c) {
        c17400c.getClass();
        this.params_ = c17400c;
    }

    /* renamed from: S */
    public final void m56637S(int i11) {
        this.version_ = i11;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite
    /* renamed from: p */
    public final Object mo42012p(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        InterfaceC11900r0 c11835b;
        a aVar = null;
        switch (a.f50382a[methodToInvoke.ordinal()]) {
            case 1:
                return new C17396a();
            case 2:
                return new b(aVar);
            case 3:
                return GeneratedMessageLite.m42165z(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\n\u0003\t", new Object[]{"version_", "keyValue_", "params_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC11900r0 interfaceC11900r0 = PARSER;
                if (interfaceC11900r0 != null) {
                    return interfaceC11900r0;
                }
                synchronized (C17396a.class) {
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
