package androidx.datastore.preferences;

import androidx.datastore.preferences.C1799e;
import androidx.datastore.preferences.protobuf.ByteString;
import androidx.datastore.preferences.protobuf.GeneratedMessageLite;
import androidx.datastore.preferences.protobuf.InterfaceC1916n0;
import androidx.datastore.preferences.protobuf.InterfaceC1930u0;

/* loaded from: classes3.dex */
public final class PreferencesProto$Value extends GeneratedMessageLite implements InterfaceC1916n0 {
    public static final int BOOLEAN_FIELD_NUMBER = 1;
    public static final int BYTES_FIELD_NUMBER = 8;
    private static final PreferencesProto$Value DEFAULT_INSTANCE;
    public static final int DOUBLE_FIELD_NUMBER = 7;
    public static final int FLOAT_FIELD_NUMBER = 2;
    public static final int INTEGER_FIELD_NUMBER = 3;
    public static final int LONG_FIELD_NUMBER = 4;
    private static volatile InterfaceC1930u0 PARSER = null;
    public static final int STRING_FIELD_NUMBER = 5;
    public static final int STRING_SET_FIELD_NUMBER = 6;
    private int valueCase_ = 0;
    private Object value_;

    public enum ValueCase {
        BOOLEAN(1),
        FLOAT(2),
        INTEGER(3),
        LONG(4),
        STRING(5),
        STRING_SET(6),
        DOUBLE(7),
        BYTES(8),
        VALUE_NOT_SET(0);

        private final int value;

        ValueCase(int i11) {
            this.value = i11;
        }

        public static ValueCase forNumber(int i11) {
            switch (i11) {
                case 0:
                    return VALUE_NOT_SET;
                case 1:
                    return BOOLEAN;
                case 2:
                    return FLOAT;
                case 3:
                    return INTEGER;
                case 4:
                    return LONG;
                case 5:
                    return STRING;
                case 6:
                    return STRING_SET;
                case 7:
                    return DOUBLE;
                case 8:
                    return BYTES;
                default:
                    return null;
            }
        }

        public int getNumber() {
            return this.value;
        }

        @Deprecated
        public static ValueCase valueOf(int i11) {
            return forNumber(i11);
        }
    }

    /* renamed from: androidx.datastore.preferences.PreferencesProto$Value$a */
    public static final class C1787a extends GeneratedMessageLite.AbstractC1854a implements InterfaceC1916n0 {
        public /* synthetic */ C1787a(AbstractC1790c abstractC1790c) {
            this();
        }

        /* renamed from: A */
        public C1787a m8080A(int i11) {
            m8307o();
            ((PreferencesProto$Value) this.f6680b).m8075m0(i11);
            return this;
        }

        /* renamed from: B */
        public C1787a m8081B(long j11) {
            m8307o();
            ((PreferencesProto$Value) this.f6680b).m8076n0(j11);
            return this;
        }

        /* renamed from: C */
        public C1787a m8082C(String str) {
            m8307o();
            ((PreferencesProto$Value) this.f6680b).m8077o0(str);
            return this;
        }

        /* renamed from: D */
        public C1787a m8083D(C1799e.a aVar) {
            m8307o();
            ((PreferencesProto$Value) this.f6680b).m8078p0((C1799e) aVar.m8304l());
            return this;
        }

        /* renamed from: w */
        public C1787a m8084w(boolean z11) {
            m8307o();
            ((PreferencesProto$Value) this.f6680b).m8071i0(z11);
            return this;
        }

        /* renamed from: x */
        public C1787a m8085x(ByteString byteString) {
            m8307o();
            ((PreferencesProto$Value) this.f6680b).m8072j0(byteString);
            return this;
        }

        /* renamed from: y */
        public C1787a m8086y(double d11) {
            m8307o();
            ((PreferencesProto$Value) this.f6680b).m8073k0(d11);
            return this;
        }

        /* renamed from: z */
        public C1787a m8087z(float f11) {
            m8307o();
            ((PreferencesProto$Value) this.f6680b).m8074l0(f11);
            return this;
        }

        public C1787a() {
            super(PreferencesProto$Value.DEFAULT_INSTANCE);
        }
    }

    static {
        PreferencesProto$Value preferencesProto$Value = new PreferencesProto$Value();
        DEFAULT_INSTANCE = preferencesProto$Value;
        GeneratedMessageLite.m8272L(PreferencesProto$Value.class, preferencesProto$Value);
    }

    /* renamed from: Z */
    public static PreferencesProto$Value m8060Z() {
        return DEFAULT_INSTANCE;
    }

    /* renamed from: h0 */
    public static C1787a m8061h0() {
        return (C1787a) DEFAULT_INSTANCE.m8292p();
    }

    /* renamed from: X */
    public boolean m8062X() {
        if (this.valueCase_ == 1) {
            return ((Boolean) this.value_).booleanValue();
        }
        return false;
    }

    /* renamed from: Y */
    public ByteString m8063Y() {
        return this.valueCase_ == 8 ? (ByteString) this.value_ : ByteString.EMPTY;
    }

    /* renamed from: a0 */
    public double m8064a0() {
        if (this.valueCase_ == 7) {
            return ((Double) this.value_).doubleValue();
        }
        return 0.0d;
    }

    /* renamed from: b0 */
    public float m8065b0() {
        if (this.valueCase_ == 2) {
            return ((Float) this.value_).floatValue();
        }
        return 0.0f;
    }

    /* renamed from: c0 */
    public int m8066c0() {
        if (this.valueCase_ == 3) {
            return ((Integer) this.value_).intValue();
        }
        return 0;
    }

    /* renamed from: d0 */
    public long m8067d0() {
        if (this.valueCase_ == 4) {
            return ((Long) this.value_).longValue();
        }
        return 0L;
    }

    /* renamed from: e0 */
    public String m8068e0() {
        return this.valueCase_ == 5 ? (String) this.value_ : "";
    }

    /* renamed from: f0 */
    public C1799e m8069f0() {
        return this.valueCase_ == 6 ? (C1799e) this.value_ : C1799e.m8135S();
    }

    /* renamed from: g0 */
    public ValueCase m8070g0() {
        return ValueCase.forNumber(this.valueCase_);
    }

    /* renamed from: i0 */
    public final void m8071i0(boolean z11) {
        this.valueCase_ = 1;
        this.value_ = Boolean.valueOf(z11);
    }

    /* renamed from: j0 */
    public final void m8072j0(ByteString byteString) {
        byteString.getClass();
        this.valueCase_ = 8;
        this.value_ = byteString;
    }

    /* renamed from: k0 */
    public final void m8073k0(double d11) {
        this.valueCase_ = 7;
        this.value_ = Double.valueOf(d11);
    }

    /* renamed from: l0 */
    public final void m8074l0(float f11) {
        this.valueCase_ = 2;
        this.value_ = Float.valueOf(f11);
    }

    /* renamed from: m0 */
    public final void m8075m0(int i11) {
        this.valueCase_ = 3;
        this.value_ = Integer.valueOf(i11);
    }

    /* renamed from: n0 */
    public final void m8076n0(long j11) {
        this.valueCase_ = 4;
        this.value_ = Long.valueOf(j11);
    }

    /* renamed from: o0 */
    public final void m8077o0(String str) {
        str.getClass();
        this.valueCase_ = 5;
        this.value_ = str;
    }

    /* renamed from: p0 */
    public final void m8078p0(C1799e c1799e) {
        c1799e.getClass();
        this.value_ = c1799e;
        this.valueCase_ = 6;
    }

    @Override // androidx.datastore.preferences.protobuf.GeneratedMessageLite
    /* renamed from: s */
    public final Object mo8079s(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        InterfaceC1930u0 c1855b;
        AbstractC1790c abstractC1790c = null;
        switch (AbstractC1790c.f6620a[methodToInvoke.ordinal()]) {
            case 1:
                return new PreferencesProto$Value();
            case 2:
                return new C1787a(abstractC1790c);
            case 3:
                return GeneratedMessageLite.m8269H(DEFAULT_INSTANCE, "\u0001\b\u0001\u0000\u0001\b\b\u0000\u0000\u0000\u0001:\u0000\u00024\u0000\u00037\u0000\u00045\u0000\u0005;\u0000\u0006<\u0000\u00073\u0000\b=\u0000", new Object[]{"value_", "valueCase_", C1799e.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC1930u0 interfaceC1930u0 = PARSER;
                if (interfaceC1930u0 != null) {
                    return interfaceC1930u0;
                }
                synchronized (PreferencesProto$Value.class) {
                    try {
                        c1855b = PARSER;
                        if (c1855b == null) {
                            c1855b = new GeneratedMessageLite.C1855b(DEFAULT_INSTANCE);
                            PARSER = c1855b;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return c1855b;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }
}
