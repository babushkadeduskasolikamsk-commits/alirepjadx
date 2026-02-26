package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.AbstractC11909w;
import com.google.crypto.tink.shaded.protobuf.C11893o;
import com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite;
import com.google.crypto.tink.shaded.protobuf.InterfaceC11886k0;
import com.google.crypto.tink.shaded.protobuf.InterfaceC11900r0;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.crypto.tink.proto.a */
/* loaded from: classes.dex */
public final class C11817a extends GeneratedMessageLite implements InterfaceC11886k0 {
    private static final C11817a DEFAULT_INSTANCE;
    public static final int KEY_FIELD_NUMBER = 2;
    private static volatile InterfaceC11900r0 PARSER = null;
    public static final int PRIMARY_KEY_ID_FIELD_NUMBER = 1;
    private AbstractC11909w.d key_ = GeneratedMessageLite.m42160q();
    private int primaryKeyId_;

    /* renamed from: com.google.crypto.tink.proto.a$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f35807a;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f35807a = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f35807a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f35807a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f35807a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f35807a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f35807a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f35807a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* renamed from: com.google.crypto.tink.proto.a$b */
    public static final class b extends GeneratedMessageLite.AbstractC11834a implements InterfaceC11886k0 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        /* renamed from: A */
        public int m42028A() {
            return ((C11817a) this.f35833b).m42024N();
        }

        /* renamed from: B */
        public List m42029B() {
            return Collections.unmodifiableList(((C11817a) this.f35833b).m42025O());
        }

        /* renamed from: C */
        public b m42030C(int i11) {
            m42185p();
            ((C11817a) this.f35833b).m42027S(i11);
            return this;
        }

        /* renamed from: y */
        public b m42031y(c cVar) {
            m42185p();
            ((C11817a) this.f35833b).m42021K(cVar);
            return this;
        }

        /* renamed from: z */
        public c m42032z(int i11) {
            return ((C11817a) this.f35833b).m42023M(i11);
        }

        public b() {
            super(C11817a.DEFAULT_INSTANCE);
        }
    }

    /* renamed from: com.google.crypto.tink.proto.a$c */
    public static final class c extends GeneratedMessageLite implements InterfaceC11886k0 {
        private static final c DEFAULT_INSTANCE;
        public static final int KEY_DATA_FIELD_NUMBER = 1;
        public static final int KEY_ID_FIELD_NUMBER = 3;
        public static final int OUTPUT_PREFIX_TYPE_FIELD_NUMBER = 4;
        private static volatile InterfaceC11900r0 PARSER = null;
        public static final int STATUS_FIELD_NUMBER = 2;
        private KeyData keyData_;
        private int keyId_;
        private int outputPrefixType_;
        private int status_;

        /* renamed from: com.google.crypto.tink.proto.a$c$a */
        public static final class a extends GeneratedMessageLite.AbstractC11834a implements InterfaceC11886k0 {
            public /* synthetic */ a(a aVar) {
                this();
            }

            /* renamed from: A */
            public a m42048A(OutputPrefixType outputPrefixType) {
                m42185p();
                ((c) this.f35833b).m42039U(outputPrefixType);
                return this;
            }

            /* renamed from: B */
            public a m42049B(KeyStatusType keyStatusType) {
                m42185p();
                ((c) this.f35833b).m42047V(keyStatusType);
                return this;
            }

            /* renamed from: y */
            public a m42050y(KeyData keyData) {
                m42185p();
                ((c) this.f35833b).m42045S(keyData);
                return this;
            }

            /* renamed from: z */
            public a m42051z(int i11) {
                m42185p();
                ((c) this.f35833b).m42046T(i11);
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

        /* renamed from: R */
        public static a m42038R() {
            return (a) DEFAULT_INSTANCE.m42171m();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: U */
        public void m42039U(OutputPrefixType outputPrefixType) {
            this.outputPrefixType_ = outputPrefixType.getNumber();
        }

        /* renamed from: M */
        public KeyData m42040M() {
            KeyData keyData = this.keyData_;
            return keyData == null ? KeyData.m42004L() : keyData;
        }

        /* renamed from: N */
        public int m42041N() {
            return this.keyId_;
        }

        /* renamed from: O */
        public OutputPrefixType m42042O() {
            OutputPrefixType outputPrefixTypeForNumber = OutputPrefixType.forNumber(this.outputPrefixType_);
            return outputPrefixTypeForNumber == null ? OutputPrefixType.UNRECOGNIZED : outputPrefixTypeForNumber;
        }

        /* renamed from: P */
        public KeyStatusType m42043P() {
            KeyStatusType keyStatusTypeForNumber = KeyStatusType.forNumber(this.status_);
            return keyStatusTypeForNumber == null ? KeyStatusType.UNRECOGNIZED : keyStatusTypeForNumber;
        }

        /* renamed from: Q */
        public boolean m42044Q() {
            return this.keyData_ != null;
        }

        /* renamed from: S */
        public final void m42045S(KeyData keyData) {
            keyData.getClass();
            this.keyData_ = keyData;
        }

        /* renamed from: T */
        public final void m42046T(int i11) {
            this.keyId_ = i11;
        }

        /* renamed from: V */
        public final void m42047V(KeyStatusType keyStatusType) {
            this.status_ = keyStatusType.getNumber();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite
        /* renamed from: p */
        public final Object mo42012p(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            InterfaceC11900r0 c11835b;
            a aVar = null;
            switch (a.f35807a[methodToInvoke.ordinal()]) {
                case 1:
                    return new c();
                case 2:
                    return new a(aVar);
                case 3:
                    return GeneratedMessageLite.m42165z(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\t\u0002\f\u0003\u000b\u0004\f", new Object[]{"keyData_", "status_", "keyId_", "outputPrefixType_"});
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
        C11817a c11817a = new C11817a();
        DEFAULT_INSTANCE = c11817a;
        GeneratedMessageLite.m42158F(C11817a.class, c11817a);
    }

    /* renamed from: Q */
    public static b m42019Q() {
        return (b) DEFAULT_INSTANCE.m42171m();
    }

    /* renamed from: R */
    public static C11817a m42020R(byte[] bArr, C11893o c11893o) {
        return (C11817a) GeneratedMessageLite.m42154B(DEFAULT_INSTANCE, bArr, c11893o);
    }

    /* renamed from: K */
    public final void m42021K(c cVar) {
        cVar.getClass();
        m42022L();
        this.key_.add(cVar);
    }

    /* renamed from: L */
    public final void m42022L() {
        AbstractC11909w.d dVar = this.key_;
        if (dVar.mo42337j()) {
            return;
        }
        this.key_ = GeneratedMessageLite.m42164x(dVar);
    }

    /* renamed from: M */
    public c m42023M(int i11) {
        return (c) this.key_.get(i11);
    }

    /* renamed from: N */
    public int m42024N() {
        return this.key_.size();
    }

    /* renamed from: O */
    public List m42025O() {
        return this.key_;
    }

    /* renamed from: P */
    public int m42026P() {
        return this.primaryKeyId_;
    }

    /* renamed from: S */
    public final void m42027S(int i11) {
        this.primaryKeyId_ = i11;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite
    /* renamed from: p */
    public final Object mo42012p(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        InterfaceC11900r0 c11835b;
        a aVar = null;
        switch (a.f35807a[methodToInvoke.ordinal()]) {
            case 1:
                return new C11817a();
            case 2:
                return new b(aVar);
            case 3:
                return GeneratedMessageLite.m42165z(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"primaryKeyId_", "key_", c.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC11900r0 interfaceC11900r0 = PARSER;
                if (interfaceC11900r0 != null) {
                    return interfaceC11900r0;
                }
                synchronized (C11817a.class) {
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
