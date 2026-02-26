package j30;

import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.C11893o;
import com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite;
import com.google.crypto.tink.shaded.protobuf.InterfaceC11886k0;
import com.google.crypto.tink.shaded.protobuf.InterfaceC11900r0;

/* renamed from: j30.v */
/* loaded from: classes.dex */
public final class C17424v extends GeneratedMessageLite implements InterfaceC11886k0 {
    private static final C17424v DEFAULT_INSTANCE;
    public static final int KEY_SIZE_FIELD_NUMBER = 2;
    public static final int PARAMS_FIELD_NUMBER = 1;
    private static volatile InterfaceC11900r0 PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 3;
    private int keySize_;
    private C17425w params_;
    private int version_;

    /* renamed from: j30.v$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f50410a;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f50410a = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f50410a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f50410a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f50410a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f50410a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f50410a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f50410a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* renamed from: j30.v$b */
    public static final class b extends GeneratedMessageLite.AbstractC11834a implements InterfaceC11886k0 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        /* renamed from: y */
        public b m56905y(int i11) {
            m42185p();
            ((C17424v) this.f35833b).m56901P(i11);
            return this;
        }

        /* renamed from: z */
        public b m56906z(C17425w c17425w) {
            m42185p();
            ((C17424v) this.f35833b).m56902Q(c17425w);
            return this;
        }

        public b() {
            super(C17424v.DEFAULT_INSTANCE);
        }
    }

    static {
        C17424v c17424v = new C17424v();
        DEFAULT_INSTANCE = c17424v;
        GeneratedMessageLite.m42158F(C17424v.class, c17424v);
    }

    /* renamed from: K */
    public static C17424v m56898K() {
        return DEFAULT_INSTANCE;
    }

    /* renamed from: N */
    public static b m56899N() {
        return (b) DEFAULT_INSTANCE.m42171m();
    }

    /* renamed from: O */
    public static C17424v m56900O(ByteString byteString, C11893o c11893o) {
        return (C17424v) GeneratedMessageLite.m42153A(DEFAULT_INSTANCE, byteString, c11893o);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P */
    public void m56901P(int i11) {
        this.keySize_ = i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q */
    public void m56902Q(C17425w c17425w) {
        c17425w.getClass();
        this.params_ = c17425w;
    }

    /* renamed from: L */
    public int m56903L() {
        return this.keySize_;
    }

    /* renamed from: M */
    public C17425w m56904M() {
        C17425w c17425w = this.params_;
        return c17425w == null ? C17425w.m56910K() : c17425w;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite
    /* renamed from: p */
    public final Object mo42012p(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        InterfaceC11900r0 c11835b;
        a aVar = null;
        switch (a.f50410a[methodToInvoke.ordinal()]) {
            case 1:
                return new C17424v();
            case 2:
                return new b(aVar);
            case 3:
                return GeneratedMessageLite.m42165z(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\t\u0002\u000b\u0003\u000b", new Object[]{"params_", "keySize_", "version_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC11900r0 interfaceC11900r0 = PARSER;
                if (interfaceC11900r0 != null) {
                    return interfaceC11900r0;
                }
                synchronized (C17424v.class) {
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
