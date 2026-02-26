package j30;

import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.C11893o;
import com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite;
import com.google.crypto.tink.shaded.protobuf.InterfaceC11886k0;
import com.google.crypto.tink.shaded.protobuf.InterfaceC11900r0;

/* renamed from: j30.d0 */
/* loaded from: classes.dex */
public final class C17403d0 extends GeneratedMessageLite implements InterfaceC11886k0 {
    private static final C17403d0 DEFAULT_INSTANCE;
    public static final int DEK_TEMPLATE_FIELD_NUMBER = 2;
    public static final int KEK_URI_FIELD_NUMBER = 1;
    private static volatile InterfaceC11900r0 PARSER;
    private C17426x dekTemplate_;
    private String kekUri_ = "";

    /* renamed from: j30.d0$a */
    /* loaded from: classes5.dex */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f50389a;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f50389a = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f50389a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f50389a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f50389a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f50389a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f50389a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f50389a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* renamed from: j30.d0$b */
    /* loaded from: classes5.dex */
    public static final class b extends GeneratedMessageLite.AbstractC11834a implements InterfaceC11886k0 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b() {
            super(C17403d0.DEFAULT_INSTANCE);
        }
    }

    static {
        C17403d0 c17403d0 = new C17403d0();
        DEFAULT_INSTANCE = c17403d0;
        GeneratedMessageLite.m42158F(C17403d0.class, c17403d0);
    }

    /* renamed from: I */
    public static C17403d0 m56701I() {
        return DEFAULT_INSTANCE;
    }

    /* renamed from: M */
    public static C17403d0 m56702M(ByteString byteString, C11893o c11893o) {
        return (C17403d0) GeneratedMessageLite.m42153A(DEFAULT_INSTANCE, byteString, c11893o);
    }

    /* renamed from: J */
    public C17426x m56703J() {
        C17426x c17426x = this.dekTemplate_;
        return c17426x == null ? C17426x.m56922L() : c17426x;
    }

    /* renamed from: K */
    public String m56704K() {
        return this.kekUri_;
    }

    /* renamed from: L */
    public boolean m56705L() {
        return this.dekTemplate_ != null;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite
    /* renamed from: p */
    public final Object mo42012p(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        InterfaceC11900r0 c11835b;
        a aVar = null;
        switch (a.f50389a[methodToInvoke.ordinal()]) {
            case 1:
                return new C17403d0();
            case 2:
                return new b(aVar);
            case 3:
                return GeneratedMessageLite.m42165z(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\t", new Object[]{"kekUri_", "dekTemplate_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC11900r0 interfaceC11900r0 = PARSER;
                if (interfaceC11900r0 != null) {
                    return interfaceC11900r0;
                }
                synchronized (C17403d0.class) {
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
