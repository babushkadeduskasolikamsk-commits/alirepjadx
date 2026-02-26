package com.google.protobuf;

import com.google.protobuf.AbstractC12528a;
import com.google.protobuf.AbstractC12540e;
import com.google.protobuf.AbstractC12579v;
import java.io.IOException;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import p315j$.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public abstract class GeneratedMessageLite extends AbstractC12528a {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, GeneratedMessageLite> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize = -1;
    protected C12545f1 unknownFields = C12545f1.m45381c();

    public enum MethodToInvoke {
        GET_MEMOIZED_IS_INITIALIZED,
        SET_MEMOIZED_IS_INITIALIZED,
        BUILD_MESSAGE_INFO,
        NEW_MUTABLE_INSTANCE,
        NEW_BUILDER,
        GET_DEFAULT_INSTANCE,
        GET_PARSER
    }

    /* loaded from: classes5.dex */
    public static final class SerializedForm implements Serializable {
        private static final long serialVersionUID = 0;
        private final byte[] asBytes;
        private final Class<?> messageClass;
        private final String messageClassName;

        public SerializedForm(InterfaceC12560l0 interfaceC12560l0) {
            this.messageClass = interfaceC12560l0.getClass();
            this.messageClassName = interfaceC12560l0.getClass().getName();
            this.asBytes = interfaceC12560l0.mo45195a();
        }

        /* renamed from: of */
        public static SerializedForm m45063of(InterfaceC12560l0 interfaceC12560l0) {
            return new SerializedForm(interfaceC12560l0);
        }

        @Deprecated
        private Object readResolveFallback() throws ObjectStreamException, NoSuchFieldException, SecurityException {
            try {
                Field declaredField = resolveMessageClass().getDeclaredField("defaultInstance");
                declaredField.setAccessible(true);
                return ((InterfaceC12560l0) declaredField.get(null)).newBuilderForType().mo45200k(this.asBytes).mo45066i();
            } catch (InvalidProtocolBufferException e11) {
                throw new RuntimeException("Unable to understand proto buffer", e11);
            } catch (ClassNotFoundException e12) {
                throw new RuntimeException("Unable to find proto buffer class: " + this.messageClassName, e12);
            } catch (IllegalAccessException e13) {
                throw new RuntimeException("Unable to call parsePartialFrom", e13);
            } catch (NoSuchFieldException e14) {
                throw new RuntimeException("Unable to find defaultInstance in " + this.messageClassName, e14);
            } catch (SecurityException e15) {
                throw new RuntimeException("Unable to call defaultInstance in " + this.messageClassName, e15);
            }
        }

        private Class<?> resolveMessageClass() throws ClassNotFoundException {
            Class<?> cls = this.messageClass;
            return cls != null ? cls : Class.forName(this.messageClassName);
        }

        public Object readResolve() throws ObjectStreamException, NoSuchFieldException, SecurityException {
            try {
                Field declaredField = resolveMessageClass().getDeclaredField("DEFAULT_INSTANCE");
                declaredField.setAccessible(true);
                return ((InterfaceC12560l0) declaredField.get(null)).newBuilderForType().mo45200k(this.asBytes).mo45066i();
            } catch (InvalidProtocolBufferException e11) {
                throw new RuntimeException("Unable to understand proto buffer", e11);
            } catch (ClassNotFoundException e12) {
                throw new RuntimeException("Unable to find proto buffer class: " + this.messageClassName, e12);
            } catch (IllegalAccessException e13) {
                throw new RuntimeException("Unable to call parsePartialFrom", e13);
            } catch (NoSuchFieldException unused) {
                return readResolveFallback();
            } catch (SecurityException e14) {
                throw new RuntimeException("Unable to call DEFAULT_INSTANCE in " + this.messageClassName, e14);
            }
        }
    }

    /* renamed from: com.google.protobuf.GeneratedMessageLite$a */
    public static abstract class AbstractC12504a extends AbstractC12528a.a {

        /* renamed from: a */
        public final GeneratedMessageLite f37506a;

        /* renamed from: b */
        public GeneratedMessageLite f37507b;

        public AbstractC12504a(GeneratedMessageLite generatedMessageLite) {
            this.f37506a = generatedMessageLite;
            if (generatedMessageLite.m45045G()) {
                throw new IllegalArgumentException("Default instance must be immutable.");
            }
            this.f37507b = m45065B();
        }

        /* renamed from: A */
        public static void m45064A(Object obj, Object obj2) {
            C12580v0.m45716a().m45719d(obj).mo45625a(obj, obj2);
        }

        /* renamed from: B */
        private GeneratedMessageLite m45065B() {
            return this.f37506a.m45049N();
        }

        /* renamed from: r */
        public final GeneratedMessageLite m45068r() {
            GeneratedMessageLite generatedMessageLiteMo45066i = mo45066i();
            if (generatedMessageLiteMo45066i.m45044E()) {
                return generatedMessageLiteMo45066i;
            }
            throw AbstractC12528a.a.m45199q(generatedMessageLiteMo45066i);
        }

        @Override // com.google.protobuf.InterfaceC12560l0.a
        /* renamed from: s, reason: merged with bridge method [inline-methods] */
        public GeneratedMessageLite mo45066i() {
            if (!this.f37507b.m45045G()) {
                return this.f37507b;
            }
            this.f37507b.m45046H();
            return this.f37507b;
        }

        /* renamed from: u, reason: merged with bridge method [inline-methods] */
        public AbstractC12504a clone() {
            AbstractC12504a abstractC12504aNewBuilderForType = m45073x().newBuilderForType();
            abstractC12504aNewBuilderForType.f37507b = mo45066i();
            return abstractC12504aNewBuilderForType;
        }

        /* renamed from: v */
        public final void m45071v() {
            if (this.f37507b.m45045G()) {
                return;
            }
            m45072w();
        }

        /* renamed from: w */
        public void m45072w() {
            GeneratedMessageLite generatedMessageLiteM45065B = m45065B();
            m45064A(generatedMessageLiteM45065B, this.f37507b);
            this.f37507b = generatedMessageLiteM45065B;
        }

        /* renamed from: x */
        public GeneratedMessageLite m45073x() {
            return this.f37506a;
        }

        @Override // com.google.protobuf.AbstractC12528a.a
        /* renamed from: y, reason: merged with bridge method [inline-methods] */
        public AbstractC12504a mo45067p(byte[] bArr, int i11, int i12) {
            return m45075z(bArr, i11, i12, C12563n.m45576b());
        }

        /* renamed from: z */
        public AbstractC12504a m45075z(byte[] bArr, int i11, int i12, C12563n c12563n) throws InvalidProtocolBufferException {
            m45071v();
            try {
                C12580v0.m45716a().m45719d(this.f37507b).mo45640i(this.f37507b, bArr, i11, i11 + i12, new AbstractC12540e.a(c12563n));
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

    /* renamed from: com.google.protobuf.GeneratedMessageLite$b */
    /* loaded from: classes5.dex */
    public static class C12505b extends AbstractC12531b {

        /* renamed from: b */
        public final GeneratedMessageLite f37508b;

        public C12505b(GeneratedMessageLite generatedMessageLite) {
            this.f37508b = generatedMessageLite;
        }
    }

    /* renamed from: com.google.protobuf.GeneratedMessageLite$c */
    /* loaded from: classes5.dex */
    public static class C12506c extends AbstractC12559l {
    }

    /* renamed from: D */
    public static Object m45032D(Method method, Object obj, Object... objArr) {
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

    /* renamed from: F */
    public static final boolean m45033F(GeneratedMessageLite generatedMessageLite, boolean z11) {
        byte bByteValue = ((Byte) generatedMessageLite.m45060t(MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zMo45629c = C12580v0.m45716a().m45719d(generatedMessageLite).mo45629c(generatedMessageLite);
        if (z11) {
            generatedMessageLite.m45061u(MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED, zMo45629c ? generatedMessageLite : null);
        }
        return zMo45629c;
    }

    /* renamed from: J */
    public static AbstractC12579v.d m45034J(AbstractC12579v.d dVar) {
        int size = dVar.size();
        return dVar.mo45204a(size == 0 ? 10 : size * 2);
    }

    /* renamed from: K */
    public static AbstractC12579v.e m45035K(AbstractC12579v.e eVar) {
        int size = eVar.size();
        return eVar.mo45204a(size == 0 ? 10 : size * 2);
    }

    /* renamed from: M */
    public static Object m45036M(InterfaceC12560l0 interfaceC12560l0, String str, Object[] objArr) {
        return new C12584x0(interfaceC12560l0, str, objArr);
    }

    /* renamed from: O */
    public static void m45037O(Class cls, GeneratedMessageLite generatedMessageLite) {
        generatedMessageLite.m45047I();
        defaultInstanceMap.put(cls, generatedMessageLite);
    }

    /* renamed from: w */
    public static AbstractC12579v.d m45038w() {
        return C12577u.m45696k();
    }

    /* renamed from: x */
    public static AbstractC12579v.e m45039x() {
        return C12582w0.m45721f();
    }

    /* renamed from: y */
    public static GeneratedMessageLite m45040y(Class cls) throws ClassNotFoundException {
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
        GeneratedMessageLite defaultInstanceForType = ((GeneratedMessageLite) AbstractC12554i1.m45524l(cls)).getDefaultInstanceForType();
        if (defaultInstanceForType == null) {
            throw new IllegalStateException();
        }
        defaultInstanceMap.put(cls, defaultInstanceForType);
        return defaultInstanceForType;
    }

    /* renamed from: A */
    public int m45041A() {
        return this.memoizedHashCode;
    }

    /* renamed from: B */
    public int m45042B() {
        return this.memoizedSerializedSize & Integer.MAX_VALUE;
    }

    /* renamed from: C */
    public boolean m45043C() {
        return m45041A() == 0;
    }

    /* renamed from: E */
    public final boolean m45044E() {
        return m45033F(this, true);
    }

    /* renamed from: G */
    public boolean m45045G() {
        return (this.memoizedSerializedSize & Integer.MIN_VALUE) != 0;
    }

    /* renamed from: H */
    public void m45046H() {
        C12580v0.m45716a().m45719d(this).mo45627b(this);
        m45047I();
    }

    /* renamed from: I */
    public void m45047I() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    @Override // com.google.protobuf.InterfaceC12560l0
    /* renamed from: L, reason: merged with bridge method [inline-methods] */
    public final AbstractC12504a newBuilderForType() {
        return (AbstractC12504a) m45060t(MethodToInvoke.NEW_BUILDER);
    }

    /* renamed from: N */
    public GeneratedMessageLite m45049N() {
        return (GeneratedMessageLite) m45060t(MethodToInvoke.NEW_MUTABLE_INSTANCE);
    }

    /* renamed from: P */
    public void m45050P(int i11) {
        this.memoizedHashCode = i11;
    }

    /* renamed from: Q */
    public void m45051Q(int i11) {
        if (i11 >= 0) {
            this.memoizedSerializedSize = (i11 & Integer.MAX_VALUE) | (this.memoizedSerializedSize & Integer.MIN_VALUE);
        } else {
            throw new IllegalStateException("serialized size must be non-negative, was " + i11);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return C12580v0.m45716a().m45719d(this).mo45637g(this, (GeneratedMessageLite) obj);
        }
        return false;
    }

    @Override // com.google.protobuf.InterfaceC12560l0
    /* renamed from: f */
    public void mo45052f(CodedOutputStream codedOutputStream) {
        C12580v0.m45716a().m45719d(this).mo45639h(this, C12555j.m45562P(codedOutputStream));
    }

    @Override // com.google.protobuf.AbstractC12528a
    /* renamed from: g */
    public int mo45053g(InterfaceC12586y0 interfaceC12586y0) {
        if (!m45045G()) {
            if (m45042B() != Integer.MAX_VALUE) {
                return m45042B();
            }
            int iM45058r = m45058r(interfaceC12586y0);
            m45051Q(iM45058r);
            return iM45058r;
        }
        int iM45058r2 = m45058r(interfaceC12586y0);
        if (iM45058r2 >= 0) {
            return iM45058r2;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + iM45058r2);
    }

    @Override // com.google.protobuf.InterfaceC12560l0
    public int getSerializedSize() {
        return mo45053g(null);
    }

    public int hashCode() {
        if (m45045G()) {
            return m45057q();
        }
        if (m45043C()) {
            m45050P(m45057q());
        }
        return m45041A();
    }

    /* renamed from: n */
    public Object m45054n() {
        return m45060t(MethodToInvoke.BUILD_MESSAGE_INFO);
    }

    /* renamed from: o */
    public void m45055o() {
        this.memoizedHashCode = 0;
    }

    /* renamed from: p */
    public void m45056p() {
        m45051Q(Integer.MAX_VALUE);
    }

    /* renamed from: q */
    public int m45057q() {
        return C12580v0.m45716a().m45719d(this).mo45635f(this);
    }

    /* renamed from: r */
    public final int m45058r(InterfaceC12586y0 interfaceC12586y0) {
        return interfaceC12586y0 == null ? C12580v0.m45716a().m45719d(this).mo45631d(this) : interfaceC12586y0.mo45631d(this);
    }

    /* renamed from: s */
    public final AbstractC12504a m45059s() {
        return (AbstractC12504a) m45060t(MethodToInvoke.NEW_BUILDER);
    }

    /* renamed from: t */
    public Object m45060t(MethodToInvoke methodToInvoke) {
        return mo43936v(methodToInvoke, null, null);
    }

    public String toString() {
        return AbstractC12564n0.m45583f(this, super.toString());
    }

    /* renamed from: u */
    public Object m45061u(MethodToInvoke methodToInvoke, Object obj) {
        return mo43936v(methodToInvoke, obj, null);
    }

    /* renamed from: v */
    public abstract Object mo43936v(MethodToInvoke methodToInvoke, Object obj, Object obj2);

    @Override // com.google.protobuf.InterfaceC12562m0
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public final GeneratedMessageLite getDefaultInstanceForType() {
        return (GeneratedMessageLite) m45060t(MethodToInvoke.GET_DEFAULT_INSTANCE);
    }
}
