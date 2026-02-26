package androidx.datastore.preferences;

import androidx.datastore.preferences.protobuf.C1898g0;
import androidx.datastore.preferences.protobuf.GeneratedMessageLite;
import androidx.datastore.preferences.protobuf.InterfaceC1916n0;
import androidx.datastore.preferences.protobuf.InterfaceC1930u0;
import androidx.datastore.preferences.protobuf.MapFieldLite;
import androidx.datastore.preferences.protobuf.WireFormat;
import java.io.InputStream;
import java.util.Collections;
import java.util.Map;

/* renamed from: androidx.datastore.preferences.d */
/* loaded from: classes3.dex */
public final class C1798d extends GeneratedMessageLite implements InterfaceC1916n0 {
    private static final C1798d DEFAULT_INSTANCE;
    private static volatile InterfaceC1930u0 PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private MapFieldLite<String, PreferencesProto$Value> preferences_ = MapFieldLite.emptyMapField();

    /* renamed from: androidx.datastore.preferences.d$a */
    public static final class a extends GeneratedMessageLite.AbstractC1854a implements InterfaceC1916n0 {
        public /* synthetic */ a(AbstractC1790c abstractC1790c) {
            this();
        }

        /* renamed from: w */
        public a m8132w(String str, PreferencesProto$Value preferencesProto$Value) {
            str.getClass();
            preferencesProto$Value.getClass();
            m8307o();
            ((C1798d) this.f6680b).m8128Q().put(str, preferencesProto$Value);
            return this;
        }

        public a() {
            super(C1798d.DEFAULT_INSTANCE);
        }
    }

    /* renamed from: androidx.datastore.preferences.d$b */
    public static final class b {

        /* renamed from: a */
        public static final C1898g0 f6629a = C1898g0.m8613d(WireFormat.FieldType.STRING, "", WireFormat.FieldType.MESSAGE, PreferencesProto$Value.m8060Z());
    }

    static {
        C1798d c1798d = new C1798d();
        DEFAULT_INSTANCE = c1798d;
        GeneratedMessageLite.m8272L(C1798d.class, c1798d);
    }

    /* renamed from: U */
    public static a m8126U() {
        return (a) DEFAULT_INSTANCE.m8292p();
    }

    /* renamed from: V */
    public static C1798d m8127V(InputStream inputStream) {
        return (C1798d) GeneratedMessageLite.m8270J(DEFAULT_INSTANCE, inputStream);
    }

    /* renamed from: Q */
    public final Map m8128Q() {
        return m8130S();
    }

    /* renamed from: R */
    public Map m8129R() {
        return Collections.unmodifiableMap(m8131T());
    }

    /* renamed from: S */
    public final MapFieldLite m8130S() {
        if (!this.preferences_.isMutable()) {
            this.preferences_ = this.preferences_.mutableCopy();
        }
        return this.preferences_;
    }

    /* renamed from: T */
    public final MapFieldLite m8131T() {
        return this.preferences_;
    }

    @Override // androidx.datastore.preferences.protobuf.GeneratedMessageLite
    /* renamed from: s */
    public final Object mo8079s(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        InterfaceC1930u0 c1855b;
        AbstractC1790c abstractC1790c = null;
        switch (AbstractC1790c.f6620a[methodToInvoke.ordinal()]) {
            case 1:
                return new C1798d();
            case 2:
                return new a(abstractC1790c);
            case 3:
                return GeneratedMessageLite.m8269H(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", b.f6629a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC1930u0 interfaceC1930u0 = PARSER;
                if (interfaceC1930u0 != null) {
                    return interfaceC1930u0;
                }
                synchronized (C1798d.class) {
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
