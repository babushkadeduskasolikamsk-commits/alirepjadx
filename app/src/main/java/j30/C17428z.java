package j30;

import com.google.crypto.tink.proto.KeyStatusType;
import com.google.crypto.tink.proto.OutputPrefixType;
import com.google.crypto.tink.shaded.protobuf.AbstractC11909w;
import com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite;
import com.google.crypto.tink.shaded.protobuf.InterfaceC11886k0;
import com.google.crypto.tink.shaded.protobuf.InterfaceC11900r0;

/* renamed from: j30.z */
/* loaded from: classes.dex */
public final class C17428z extends GeneratedMessageLite implements InterfaceC11886k0 {
    private static final C17428z DEFAULT_INSTANCE;
    public static final int KEY_INFO_FIELD_NUMBER = 2;
    private static volatile InterfaceC11900r0 PARSER = null;
    public static final int PRIMARY_KEY_ID_FIELD_NUMBER = 1;
    private AbstractC11909w.d keyInfo_ = GeneratedMessageLite.m42160q();
    private int primaryKeyId_;

    /* renamed from: j30.z$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f50414a;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f50414a = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f50414a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f50414a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f50414a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f50414a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f50414a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f50414a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* renamed from: j30.z$b */
    public static final class b extends GeneratedMessageLite.AbstractC11834a implements InterfaceC11886k0 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        /* renamed from: y */
        public b m56942y(c cVar) {
            m42185p();
            ((C17428z) this.f35833b).m56939K(cVar);
            return this;
        }

        /* renamed from: z */
        public b m56943z(int i11) {
            m42185p();
            ((C17428z) this.f35833b).m56938O(i11);
            return this;
        }

        public b() {
            super(C17428z.DEFAULT_INSTANCE);
        }
    }

    /* renamed from: j30.z$c */
    public static final class c extends GeneratedMessageLite implements InterfaceC11886k0 {
        private static final c DEFAULT_INSTANCE;
        public static final int KEY_ID_FIELD_NUMBER = 3;
        public static final int OUTPUT_PREFIX_TYPE_FIELD_NUMBER = 4;
        private static volatile InterfaceC11900r0 PARSER = null;
        public static final int STATUS_FIELD_NUMBER = 2;
        public static final int TYPE_URL_FIELD_NUMBER = 1;
        private int keyId_;
        private int outputPrefixType_;
        private int status_;
        private String typeUrl_ = "";

        /* renamed from: j30.z$c$a */
        public static final class a extends GeneratedMessageLite.AbstractC11834a implements InterfaceC11886k0 {
            public /* synthetic */ a(a aVar) {
                this();
            }

            /* renamed from: A */
            public a m56955A(KeyStatusType keyStatusType) {
                m42185p();
                ((c) this.f35833b).m56952Q(keyStatusType);
                return this;
            }

            /* renamed from: B */
            public a m56956B(String str) {
                m42185p();
                ((c) this.f35833b).m56953R(str);
                return this;
            }

            /* renamed from: y */
            public a m56957y(int i11) {
                m42185p();
                ((c) this.f35833b).m56950O(i11);
                return this;
            }

            /* renamed from: z */
            public a m56958z(OutputPrefixType outputPrefixType) {
                m42185p();
                ((c) this.f35833b).m56951P(outputPrefixType);
                return this;
            }

            public a() {
                super(c.DEFAULT_INSTANCE);
            }
        }

        static {
            c cVar = new c();
            DEFAULT_INSTANCE = cVar;
            GeneratedMessageLite.m42158F(c.class, cVar);
        }

        /* renamed from: N */
        public static a m56949N() {
            return (a) DEFAULT_INSTANCE.m42171m();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: O */
        public void m56950O(int i11) {
            this.keyId_ = i11;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: P */
        public void m56951P(OutputPrefixType outputPrefixType) {
            this.outputPrefixType_ = outputPrefixType.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: Q */
        public void m56952Q(KeyStatusType keyStatusType) {
            this.status_ = keyStatusType.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: R */
        public void m56953R(String str) {
            str.getClass();
            this.typeUrl_ = str;
        }

        /* renamed from: M */
        public int m56954M() {
            return this.keyId_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite
        /* renamed from: p */
        public final Object mo42012p(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            InterfaceC11900r0 c11835b;
            a aVar = null;
            switch (a.f50414a[methodToInvoke.ordinal()]) {
                case 1:
                    return new c();
                case 2:
                    return new a(aVar);
                case 3:
                    return GeneratedMessageLite.m42165z(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002\f\u0003\u000b\u0004\f", new Object[]{"typeUrl_", "status_", "keyId_", "outputPrefixType_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    InterfaceC11900r0 interfaceC11900r0 = PARSER;
                    if (interfaceC11900r0 != null) {
                        return interfaceC11900r0;
                    }
                    synchronized (c.class) {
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

    static {
        C17428z c17428z = new C17428z();
        DEFAULT_INSTANCE = c17428z;
        GeneratedMessageLite.m42158F(C17428z.class, c17428z);
    }

    /* renamed from: N */
    public static b m56937N() {
        return (b) DEFAULT_INSTANCE.m42171m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O */
    public void m56938O(int i11) {
        this.primaryKeyId_ = i11;
    }

    /* renamed from: K */
    public final void m56939K(c cVar) {
        cVar.getClass();
        m56940L();
        this.keyInfo_.add(cVar);
    }

    /* renamed from: L */
    public final void m56940L() {
        AbstractC11909w.d dVar = this.keyInfo_;
        if (dVar.mo42337j()) {
            return;
        }
        this.keyInfo_ = GeneratedMessageLite.m42164x(dVar);
    }

    /* renamed from: M */
    public c m56941M(int i11) {
        return (c) this.keyInfo_.get(i11);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite
    /* renamed from: p */
    public final Object mo42012p(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        InterfaceC11900r0 c11835b;
        a aVar = null;
        switch (a.f50414a[methodToInvoke.ordinal()]) {
            case 1:
                return new C17428z();
            case 2:
                return new b(aVar);
            case 3:
                return GeneratedMessageLite.m42165z(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"primaryKeyId_", "keyInfo_", c.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC11900r0 interfaceC11900r0 = PARSER;
                if (interfaceC11900r0 != null) {
                    return interfaceC11900r0;
                }
                synchronized (C17428z.class) {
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
