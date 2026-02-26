package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.AbstractC11909w;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite;
import com.google.crypto.tink.shaded.protobuf.InterfaceC11886k0;
import com.google.crypto.tink.shaded.protobuf.InterfaceC11900r0;

/* loaded from: classes.dex */
public final class KeyData extends GeneratedMessageLite implements InterfaceC11886k0 {
    private static final KeyData DEFAULT_INSTANCE;
    public static final int KEY_MATERIAL_TYPE_FIELD_NUMBER = 3;
    private static volatile InterfaceC11900r0 PARSER = null;
    public static final int TYPE_URL_FIELD_NUMBER = 1;
    public static final int VALUE_FIELD_NUMBER = 2;
    private int keyMaterialType_;
    private String typeUrl_ = "";
    private ByteString value_ = ByteString.EMPTY;

    public enum KeyMaterialType implements AbstractC11909w.a {
        UNKNOWN_KEYMATERIAL(0),
        SYMMETRIC(1),
        ASYMMETRIC_PRIVATE(2),
        ASYMMETRIC_PUBLIC(3),
        REMOTE(4),
        UNRECOGNIZED(-1);

        public static final int ASYMMETRIC_PRIVATE_VALUE = 2;
        public static final int ASYMMETRIC_PUBLIC_VALUE = 3;
        public static final int REMOTE_VALUE = 4;
        public static final int SYMMETRIC_VALUE = 1;
        public static final int UNKNOWN_KEYMATERIAL_VALUE = 0;
        private static final AbstractC11909w.b internalValueMap = new C11809a();
        private final int value;

        /* renamed from: com.google.crypto.tink.proto.KeyData$KeyMaterialType$a */
        public class C11809a implements AbstractC11909w.b {
        }

        /* renamed from: com.google.crypto.tink.proto.KeyData$KeyMaterialType$b */
        /* loaded from: classes5.dex */
        public static final class C11810b implements AbstractC11909w.c {

            /* renamed from: a */
            public static final AbstractC11909w.c f35803a = new C11810b();

            @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11909w.c
            /* renamed from: a */
            public boolean mo41999a(int i11) {
                return KeyMaterialType.forNumber(i11) != null;
            }
        }

        KeyMaterialType(int i11) {
            this.value = i11;
        }

        public static KeyMaterialType forNumber(int i11) {
            if (i11 == 0) {
                return UNKNOWN_KEYMATERIAL;
            }
            if (i11 == 1) {
                return SYMMETRIC;
            }
            if (i11 == 2) {
                return ASYMMETRIC_PRIVATE;
            }
            if (i11 == 3) {
                return ASYMMETRIC_PUBLIC;
            }
            if (i11 != 4) {
                return null;
            }
            return REMOTE;
        }

        public static AbstractC11909w.b internalGetValueMap() {
            return internalValueMap;
        }

        public static AbstractC11909w.c internalGetVerifier() {
            return C11810b.f35803a;
        }

        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static KeyMaterialType valueOf(int i11) {
            return forNumber(i11);
        }
    }

    /* renamed from: com.google.crypto.tink.proto.KeyData$a */
    public static /* synthetic */ class C11811a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f35804a;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f35804a = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f35804a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f35804a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f35804a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f35804a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f35804a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f35804a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* renamed from: com.google.crypto.tink.proto.KeyData$b */
    public static final class C11812b extends GeneratedMessageLite.AbstractC11834a implements InterfaceC11886k0 {
        public /* synthetic */ C11812b(C11811a c11811a) {
            this();
        }

        /* renamed from: A */
        public C11812b m42013A(ByteString byteString) {
            m42185p();
            ((KeyData) this.f35833b).m42011S(byteString);
            return this;
        }

        /* renamed from: y */
        public C11812b m42014y(KeyMaterialType keyMaterialType) {
            m42185p();
            ((KeyData) this.f35833b).m42009Q(keyMaterialType);
            return this;
        }

        /* renamed from: z */
        public C11812b m42015z(String str) {
            m42185p();
            ((KeyData) this.f35833b).m42010R(str);
            return this;
        }

        public C11812b() {
            super(KeyData.DEFAULT_INSTANCE);
        }
    }

    static {
        KeyData keyData = new KeyData();
        DEFAULT_INSTANCE = keyData;
        GeneratedMessageLite.m42158F(KeyData.class, keyData);
    }

    /* renamed from: L */
    public static KeyData m42004L() {
        return DEFAULT_INSTANCE;
    }

    /* renamed from: P */
    public static C11812b m42005P() {
        return (C11812b) DEFAULT_INSTANCE.m42171m();
    }

    /* renamed from: M */
    public KeyMaterialType m42006M() {
        KeyMaterialType keyMaterialTypeForNumber = KeyMaterialType.forNumber(this.keyMaterialType_);
        return keyMaterialTypeForNumber == null ? KeyMaterialType.UNRECOGNIZED : keyMaterialTypeForNumber;
    }

    /* renamed from: N */
    public String m42007N() {
        return this.typeUrl_;
    }

    /* renamed from: O */
    public ByteString m42008O() {
        return this.value_;
    }

    /* renamed from: Q */
    public final void m42009Q(KeyMaterialType keyMaterialType) {
        this.keyMaterialType_ = keyMaterialType.getNumber();
    }

    /* renamed from: R */
    public final void m42010R(String str) {
        str.getClass();
        this.typeUrl_ = str;
    }

    /* renamed from: S */
    public final void m42011S(ByteString byteString) {
        byteString.getClass();
        this.value_ = byteString;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite
    /* renamed from: p */
    public final Object mo42012p(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        InterfaceC11900r0 c11835b;
        C11811a c11811a = null;
        switch (C11811a.f35804a[methodToInvoke.ordinal()]) {
            case 1:
                return new KeyData();
            case 2:
                return new C11812b(c11811a);
            case 3:
                return GeneratedMessageLite.m42165z(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003\f", new Object[]{"typeUrl_", "value_", "keyMaterialType_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC11900r0 interfaceC11900r0 = PARSER;
                if (interfaceC11900r0 != null) {
                    return interfaceC11900r0;
                }
                synchronized (KeyData.class) {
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
