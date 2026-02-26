package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.AbstractC1879a;
import androidx.datastore.preferences.protobuf.AbstractC1891e;
import androidx.datastore.preferences.protobuf.AbstractC1933w;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import p315j$.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public abstract class GeneratedMessageLite extends AbstractC1879a {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, GeneratedMessageLite> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize = -1;
    protected C1902h1 unknownFields = C1902h1.m8645c();

    public enum MethodToInvoke {
        GET_MEMOIZED_IS_INITIALIZED,
        SET_MEMOIZED_IS_INITIALIZED,
        BUILD_MESSAGE_INFO,
        NEW_MUTABLE_INSTANCE,
        NEW_BUILDER,
        GET_DEFAULT_INSTANCE,
        GET_PARSER
    }

    public static final class SerializedForm implements Serializable {
        private static final long serialVersionUID = 0;
        private final byte[] asBytes;
        private final Class<?> messageClass;
        private final String messageClassName;

        public SerializedForm(InterfaceC1914m0 interfaceC1914m0) {
            this.messageClass = interfaceC1914m0.getClass();
            this.messageClassName = interfaceC1914m0.getClass().getName();
            this.asBytes = interfaceC1914m0.mo8430a();
        }

        /* renamed from: of */
        public static SerializedForm m8299of(InterfaceC1914m0 interfaceC1914m0) {
            return new SerializedForm(interfaceC1914m0);
        }

        private Class<?> resolveMessageClass() throws ClassNotFoundException {
            Class<?> cls = this.messageClass;
            return cls != null ? cls : Class.forName(this.messageClassName);
        }

        public Object readResolve() throws ObjectStreamException, NoSuchFieldException, SecurityException {
            try {
                Field declaredField = resolveMessageClass().getDeclaredField("DEFAULT_INSTANCE");
                declaredField.setAccessible(true);
                return ((InterfaceC1914m0) declaredField.get(null)).newBuilderForType().mo8438k(this.asBytes).mo8303i();
            } catch (InvalidProtocolBufferException e11) {
                throw new RuntimeException("Unable to understand proto buffer", e11);
            } catch (ClassNotFoundException e12) {
                throw new RuntimeException("Unable to find proto buffer class: " + this.messageClassName, e12);
            } catch (IllegalAccessException e13) {
                throw new RuntimeException("Unable to call parsePartialFrom", e13);
            } catch (NoSuchFieldException e14) {
                throw new RuntimeException("Unable to find DEFAULT_INSTANCE in " + this.messageClassName, e14);
            } catch (SecurityException e15) {
                throw new RuntimeException("Unable to call DEFAULT_INSTANCE in " + this.messageClassName, e15);
            }
        }
    }

    /* renamed from: androidx.datastore.preferences.protobuf.GeneratedMessageLite$a */
    public static abstract class AbstractC1854a extends AbstractC1879a.a {

        /* renamed from: a */
        public final GeneratedMessageLite f6679a;

        /* renamed from: b */
        public GeneratedMessageLite f6680b;

        public AbstractC1854a(GeneratedMessageLite generatedMessageLite) {
            this.f6679a = generatedMessageLite;
            if (generatedMessageLite.m8278C()) {
                throw new IllegalArgumentException("Default instance must be immutable.");
            }
            this.f6680b = m8301v();
        }

        /* renamed from: u */
        public static void m8300u(Object obj, Object obj2) {
            C1934w0.m9084a().m9087d(obj).mo8441a(obj, obj2);
        }

        /* renamed from: v */
        private GeneratedMessageLite m8301v() {
            return this.f6679a.m8282I();
        }

        /* renamed from: l */
        public final GeneratedMessageLite m8304l() {
            GeneratedMessageLite generatedMessageLiteMo8303i = mo8303i();
            if (generatedMessageLiteMo8303i.m8277A()) {
                return generatedMessageLiteMo8303i;
            }
            throw AbstractC1879a.a.m8436j(generatedMessageLiteMo8303i);
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC1914m0.a
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public GeneratedMessageLite mo8303i() {
            if (!this.f6680b.m8278C()) {
                return this.f6680b;
            }
            this.f6680b.m8279D();
            return this.f6680b;
        }

        /* renamed from: n, reason: merged with bridge method [inline-methods] */
        public AbstractC1854a clone() {
            AbstractC1854a abstractC1854aNewBuilderForType = getDefaultInstanceForType().newBuilderForType();
            abstractC1854aNewBuilderForType.f6680b = mo8303i();
            return abstractC1854aNewBuilderForType;
        }

        /* renamed from: o */
        public final void m8307o() {
            if (this.f6680b.m8278C()) {
                return;
            }
            m8308p();
        }

        /* renamed from: p */
        public void m8308p() {
            GeneratedMessageLite generatedMessageLiteM8301v = m8301v();
            m8300u(generatedMessageLiteM8301v, this.f6680b);
            this.f6680b = generatedMessageLiteM8301v;
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC1916n0
        /* renamed from: q, reason: merged with bridge method [inline-methods] */
        public GeneratedMessageLite getDefaultInstanceForType() {
            return this.f6679a;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1879a.a
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public AbstractC1854a mo8302h(byte[] bArr, int i11, int i12) {
            return m8311s(bArr, i11, i12, C1917o.m8951b());
        }

        /* renamed from: s */
        public AbstractC1854a m8311s(byte[] bArr, int i11, int i12, C1917o c1917o) throws InvalidProtocolBufferException {
            m8307o();
            try {
                C1934w0.m9084a().m9087d(this.f6680b).mo8450j(this.f6680b, bArr, i11, i11 + i12, new AbstractC1891e.a(c1917o));
                return this;
            } catch (InvalidProtocolBufferException e11) {
                throw e11;
            } catch (IOException e12) {
                throw new RuntimeException("Reading from byte array should not throw IOException.", e12);
            } catch (IndexOutOfBoundsException unused) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
        }
    }

    /* renamed from: androidx.datastore.preferences.protobuf.GeneratedMessageLite$b */
    public static class C1855b extends AbstractC1882b {

        /* renamed from: b */
        public final GeneratedMessageLite f6681b;

        public C1855b(GeneratedMessageLite generatedMessageLite) {
            this.f6681b = generatedMessageLite;
        }
    }

    /* renamed from: androidx.datastore.preferences.protobuf.GeneratedMessageLite$c */
    public static class C1856c extends AbstractC1913m {
    }

    /* renamed from: B */
    public static final boolean m8267B(GeneratedMessageLite generatedMessageLite, boolean z11) {
        byte bByteValue = ((Byte) generatedMessageLite.m8293q(MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zMo8443c = C1934w0.m9084a().m9087d(generatedMessageLite).mo8443c(generatedMessageLite);
        if (z11) {
            generatedMessageLite.m8294r(MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED, zMo8443c ? generatedMessageLite : null);
        }
        return zMo8443c;
    }

    /* renamed from: F */
    public static AbstractC1933w.d m8268F(AbstractC1933w.d dVar) {
        int size = dVar.size();
        return dVar.mo9083a(size == 0 ? 10 : size * 2);
    }

    /* renamed from: H */
    public static Object m8269H(InterfaceC1914m0 interfaceC1914m0, String str, Object[] objArr) {
        return new C1938y0(interfaceC1914m0, str, objArr);
    }

    /* renamed from: J */
    public static GeneratedMessageLite m8270J(GeneratedMessageLite generatedMessageLite, InputStream inputStream) {
        return m8273j(m8271K(generatedMessageLite, AbstractC1903i.m8665g(inputStream), C1917o.m8951b()));
    }

    /* renamed from: K */
    public static GeneratedMessageLite m8271K(GeneratedMessageLite generatedMessageLite, AbstractC1903i abstractC1903i, C1917o c1917o) throws InvalidProtocolBufferException {
        GeneratedMessageLite generatedMessageLiteM8282I = generatedMessageLite.m8282I();
        try {
            InterfaceC1881a1 interfaceC1881a1M9087d = C1934w0.m9084a().m9087d(generatedMessageLiteM8282I);
            interfaceC1881a1M9087d.mo8448h(generatedMessageLiteM8282I, C1906j.m8779O(abstractC1903i), c1917o);
            interfaceC1881a1M9087d.mo8442b(generatedMessageLiteM8282I);
            return generatedMessageLiteM8282I;
        } catch (InvalidProtocolBufferException e11) {
            e = e11;
            if (e.getThrownFromInputStream()) {
                e = new InvalidProtocolBufferException((IOException) e);
            }
            throw e.setUnfinishedMessage(generatedMessageLiteM8282I);
        } catch (UninitializedMessageException e12) {
            throw e12.asInvalidProtocolBufferException().setUnfinishedMessage(generatedMessageLiteM8282I);
        } catch (IOException e13) {
            if (e13.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e13.getCause());
            }
            throw new InvalidProtocolBufferException(e13).setUnfinishedMessage(generatedMessageLiteM8282I);
        } catch (RuntimeException e14) {
            if (e14.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e14.getCause());
            }
            throw e14;
        }
    }

    /* renamed from: L */
    public static void m8272L(Class cls, GeneratedMessageLite generatedMessageLite) {
        generatedMessageLite.m8280E();
        defaultInstanceMap.put(cls, generatedMessageLite);
    }

    /* renamed from: j */
    public static GeneratedMessageLite m8273j(GeneratedMessageLite generatedMessageLite) throws InvalidProtocolBufferException {
        if (generatedMessageLite == null || generatedMessageLite.m8277A()) {
            return generatedMessageLite;
        }
        throw generatedMessageLite.m8432f().asInvalidProtocolBufferException().setUnfinishedMessage(generatedMessageLite);
    }

    /* renamed from: t */
    public static AbstractC1933w.d m8274t() {
        return C1936x0.m9091f();
    }

    /* renamed from: u */
    public static GeneratedMessageLite m8275u(Class cls) throws ClassNotFoundException {
        GeneratedMessageLite generatedMessageLite = defaultInstanceMap.get(cls);
        if (generatedMessageLite == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                generatedMessageLite = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e11) {
                throw new IllegalStateException("Class initialization cannot fail.", e11);
            }
        }
        if (generatedMessageLite != null) {
            return generatedMessageLite;
        }
        GeneratedMessageLite defaultInstanceForType = ((GeneratedMessageLite) AbstractC1908j1.m8870l(cls)).getDefaultInstanceForType();
        if (defaultInstanceForType == null) {
            throw new IllegalStateException();
        }
        defaultInstanceMap.put(cls, defaultInstanceForType);
        return defaultInstanceForType;
    }

    /* renamed from: z */
    public static Object m8276z(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e11) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e11);
        } catch (InvocationTargetException e12) {
            Throwable cause = e12.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    /* renamed from: A */
    public final boolean m8277A() {
        return m8267B(this, true);
    }

    /* renamed from: C */
    public boolean m8278C() {
        return (this.memoizedSerializedSize & Integer.MIN_VALUE) != 0;
    }

    /* renamed from: D */
    public void m8279D() {
        C1934w0.m9084a().m9087d(this).mo8442b(this);
        m8280E();
    }

    /* renamed from: E */
    public void m8280E() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1914m0
    /* renamed from: G, reason: merged with bridge method [inline-methods] */
    public final AbstractC1854a newBuilderForType() {
        return (AbstractC1854a) m8293q(MethodToInvoke.NEW_BUILDER);
    }

    /* renamed from: I */
    public GeneratedMessageLite m8282I() {
        return (GeneratedMessageLite) m8293q(MethodToInvoke.NEW_MUTABLE_INSTANCE);
    }

    /* renamed from: M */
    public void m8283M(int i11) {
        this.memoizedHashCode = i11;
    }

    /* renamed from: N */
    public void m8284N(int i11) {
        if (i11 >= 0) {
            this.memoizedSerializedSize = (i11 & Integer.MAX_VALUE) | (this.memoizedSerializedSize & Integer.MIN_VALUE);
        } else {
            throw new IllegalStateException("serialized size must be non-negative, was " + i11);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1914m0
    /* renamed from: c */
    public void mo8285c(CodedOutputStream codedOutputStream) {
        C1934w0.m9084a().m9087d(this).mo8449i(this, C1909k.m8908P(codedOutputStream));
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1879a
    /* renamed from: d */
    public int mo8286d(InterfaceC1881a1 interfaceC1881a1) {
        if (!m8278C()) {
            if (m8297x() != Integer.MAX_VALUE) {
                return m8297x();
            }
            int iM8291o = m8291o(interfaceC1881a1);
            m8284N(iM8291o);
            return iM8291o;
        }
        int iM8291o2 = m8291o(interfaceC1881a1);
        if (iM8291o2 >= 0) {
            return iM8291o2;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + iM8291o2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return C1934w0.m9084a().m9087d(this).mo8447g(this, (GeneratedMessageLite) obj);
        }
        return false;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1914m0
    public int getSerializedSize() {
        return mo8286d(null);
    }

    /* renamed from: h */
    public Object m8287h() {
        return m8293q(MethodToInvoke.BUILD_MESSAGE_INFO);
    }

    public int hashCode() {
        if (m8278C()) {
            return m8290n();
        }
        if (m8298y()) {
            m8283M(m8290n());
        }
        return m8296w();
    }

    /* renamed from: l */
    public void m8288l() {
        this.memoizedHashCode = 0;
    }

    /* renamed from: m */
    public void m8289m() {
        m8284N(Integer.MAX_VALUE);
    }

    /* renamed from: n */
    public int m8290n() {
        return C1934w0.m9084a().m9087d(this).mo8446f(this);
    }

    /* renamed from: o */
    public final int m8291o(InterfaceC1881a1 interfaceC1881a1) {
        return interfaceC1881a1 == null ? C1934w0.m9084a().m9087d(this).mo8444d(this) : interfaceC1881a1.mo8444d(this);
    }

    /* renamed from: p */
    public final AbstractC1854a m8292p() {
        return (AbstractC1854a) m8293q(MethodToInvoke.NEW_BUILDER);
    }

    /* renamed from: q */
    public Object m8293q(MethodToInvoke methodToInvoke) {
        return mo8079s(methodToInvoke, null, null);
    }

    /* renamed from: r */
    public Object m8294r(MethodToInvoke methodToInvoke, Object obj) {
        return mo8079s(methodToInvoke, obj, null);
    }

    /* renamed from: s */
    public abstract Object mo8079s(MethodToInvoke methodToInvoke, Object obj, Object obj2);

    public String toString() {
        return AbstractC1918o0.m8958f(this, super.toString());
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1916n0
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public final GeneratedMessageLite getDefaultInstanceForType() {
        return (GeneratedMessageLite) m8293q(MethodToInvoke.GET_DEFAULT_INSTANCE);
    }

    /* renamed from: w */
    public int m8296w() {
        return this.memoizedHashCode;
    }

    /* renamed from: x */
    public int m8297x() {
        return this.memoizedSerializedSize & Integer.MAX_VALUE;
    }

    /* renamed from: y */
    public boolean m8298y() {
        return m8296w() == 0;
    }
}
