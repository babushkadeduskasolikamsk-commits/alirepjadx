package androidx.datastore.preferences;

import androidx.datastore.preferences.protobuf.AbstractC1879a;
import androidx.datastore.preferences.protobuf.AbstractC1933w;
import androidx.datastore.preferences.protobuf.GeneratedMessageLite;
import androidx.datastore.preferences.protobuf.InterfaceC1916n0;
import androidx.datastore.preferences.protobuf.InterfaceC1930u0;
import java.util.List;

/* renamed from: androidx.datastore.preferences.e */
/* loaded from: classes3.dex */
public final class C1799e extends GeneratedMessageLite implements InterfaceC1916n0 {
    private static final C1799e DEFAULT_INSTANCE;
    private static volatile InterfaceC1930u0 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private AbstractC1933w.d strings_ = GeneratedMessageLite.m8274t();

    /* renamed from: androidx.datastore.preferences.e$a */
    public static final class a extends GeneratedMessageLite.AbstractC1854a implements InterfaceC1916n0 {
        public /* synthetic */ a(AbstractC1790c abstractC1790c) {
            this();
        }

        /* renamed from: w */
        public a m8140w(Iterable iterable) {
            m8307o();
            ((C1799e) this.f6680b).m8137Q(iterable);
            return this;
        }

        public a() {
            super(C1799e.DEFAULT_INSTANCE);
        }
    }

    static {
        C1799e c1799e = new C1799e();
        DEFAULT_INSTANCE = c1799e;
        GeneratedMessageLite.m8272L(C1799e.class, c1799e);
    }

    /* renamed from: S */
    public static C1799e m8135S() {
        return DEFAULT_INSTANCE;
    }

    /* renamed from: U */
    public static a m8136U() {
        return (a) DEFAULT_INSTANCE.m8292p();
    }

    /* renamed from: Q */
    public final void m8137Q(Iterable iterable) {
        m8138R();
        AbstractC1879a.m8429b(iterable, this.strings_);
    }

    /* renamed from: R */
    public final void m8138R() {
        AbstractC1933w.d dVar = this.strings_;
        if (dVar.mo8457j()) {
            return;
        }
        this.strings_ = GeneratedMessageLite.m8268F(dVar);
    }

    /* renamed from: T */
    public List m8139T() {
        return this.strings_;
    }

    @Override // androidx.datastore.preferences.protobuf.GeneratedMessageLite
    /* renamed from: s */
    public final Object mo8079s(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        InterfaceC1930u0 c1855b;
        AbstractC1790c abstractC1790c = null;
        switch (AbstractC1790c.f6620a[methodToInvoke.ordinal()]) {
            case 1:
                return new C1799e();
            case 2:
                return new a(abstractC1790c);
            case 3:
                return GeneratedMessageLite.m8269H(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC1930u0 interfaceC1930u0 = PARSER;
                if (interfaceC1930u0 != null) {
                    return interfaceC1930u0;
                }
                synchronized (C1799e.class) {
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
