package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.AbstractC11858a;
import com.google.crypto.tink.shaded.protobuf.AbstractC11870e;
import com.google.crypto.tink.shaded.protobuf.AbstractC11909w;
import java.io.IOException;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import p315j$.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public abstract class GeneratedMessageLite extends AbstractC11858a {
    private static Map<Object, GeneratedMessageLite> defaultInstanceMap = new ConcurrentHashMap();
    protected C11869d1 unknownFields = C11869d1.m42370c();
    protected int memoizedSerializedSize = -1;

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

        public SerializedForm(InterfaceC11884j0 interfaceC11884j0) {
            Class<?> cls = interfaceC11884j0.getClass();
            this.messageClass = cls;
            this.messageClassName = cls.getName();
            this.asBytes = interfaceC11884j0.mo42311a();
        }

        /* renamed from: of */
        public static SerializedForm m42178of(InterfaceC11884j0 interfaceC11884j0) {
            return new SerializedForm(interfaceC11884j0);
        }

        @Deprecated
        private Object readResolveFallback() throws ObjectStreamException, NoSuchFieldException, SecurityException {
            try {
                Field declaredField = resolveMessageClass().getDeclaredField("defaultInstance");
                declaredField.setAccessible(true);
                return ((InterfaceC11884j0) declaredField.get(null)).newBuilderForType().mo42319k(this.asBytes).mo42180i();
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
                return ((InterfaceC11884j0) declaredField.get(null)).newBuilderForType().mo42319k(this.asBytes).mo42180i();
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

    /* renamed from: com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a */
    public static abstract class AbstractC11834a extends AbstractC11858a.a {

        /* renamed from: a */
        public final GeneratedMessageLite f35832a;

        /* renamed from: b */
        public GeneratedMessageLite f35833b;

        /* renamed from: c */
        public boolean f35834c = false;

        public AbstractC11834a(GeneratedMessageLite generatedMessageLite) {
            this.f35832a = generatedMessageLite;
            this.f35833b = (GeneratedMessageLite) generatedMessageLite.m42172n(MethodToInvoke.NEW_MUTABLE_INSTANCE);
        }

        /* renamed from: m */
        public final GeneratedMessageLite m42182m() {
            GeneratedMessageLite generatedMessageLiteMo42180i = mo42180i();
            if (generatedMessageLiteMo42180i.m42175u()) {
                return generatedMessageLiteMo42180i;
            }
            throw AbstractC11858a.a.m42316l(generatedMessageLiteMo42180i);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11884j0.a
        /* renamed from: n, reason: merged with bridge method [inline-methods] */
        public GeneratedMessageLite mo42180i() {
            if (this.f35834c) {
                return this.f35833b;
            }
            this.f35833b.m42176w();
            this.f35834c = true;
            return this.f35833b;
        }

        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public AbstractC11834a clone() {
            AbstractC11834a abstractC11834aNewBuilderForType = getDefaultInstanceForType().newBuilderForType();
            abstractC11834aNewBuilderForType.m42189u(mo42180i());
            return abstractC11834aNewBuilderForType;
        }

        /* renamed from: p */
        public final void m42185p() {
            if (this.f35834c) {
                m42186q();
                this.f35834c = false;
            }
        }

        /* renamed from: q */
        public void m42186q() {
            GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) this.f35833b.m42172n(MethodToInvoke.NEW_MUTABLE_INSTANCE);
            m42192x(generatedMessageLite, this.f35833b);
            this.f35833b = generatedMessageLite;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11886k0
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public GeneratedMessageLite getDefaultInstanceForType() {
            return this.f35832a;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11858a.a
        /* renamed from: s, reason: merged with bridge method [inline-methods] */
        public AbstractC11834a mo42179e(GeneratedMessageLite generatedMessageLite) {
            return m42189u(generatedMessageLite);
        }

        /* renamed from: u */
        public AbstractC11834a m42189u(GeneratedMessageLite generatedMessageLite) {
            m42185p();
            m42192x(this.f35833b, generatedMessageLite);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11858a.a
        /* renamed from: v, reason: merged with bridge method [inline-methods] */
        public AbstractC11834a mo42181j(byte[] bArr, int i11, int i12) {
            return m42191w(bArr, i11, i12, C11893o.m42790b());
        }

        /* renamed from: w */
        public AbstractC11834a m42191w(byte[] bArr, int i11, int i12, C11893o c11893o) throws InvalidProtocolBufferException {
            m42185p();
            try {
                C11904t0.m42818a().m42821d(this.f35833b).mo42753h(this.f35833b, bArr, i11, i11 + i12, new AbstractC11870e.a(c11893o));
                return this;
            } catch (InvalidProtocolBufferException e11) {
                throw e11;
            } catch (IOException e12) {
                throw new RuntimeException("Reading from byte array should not throw IOException.", e12);
            } catch (IndexOutOfBoundsException unused) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
        }

        /* renamed from: x */
        public final void m42192x(GeneratedMessageLite generatedMessageLite, GeneratedMessageLite generatedMessageLite2) {
            C11904t0.m42818a().m42821d(generatedMessageLite).mo42739a(generatedMessageLite, generatedMessageLite2);
        }
    }

    /* renamed from: com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$b */
    /* loaded from: classes5.dex */
    public static class C11835b extends AbstractC11861b {

        /* renamed from: b */
        public final GeneratedMessageLite f35835b;

        public C11835b(GeneratedMessageLite generatedMessageLite) {
            this.f35835b = generatedMessageLite;
        }
    }

    /* renamed from: com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$c */
    /* loaded from: classes5.dex */
    public static class C11836c extends AbstractC11889m {
    }

    /* renamed from: A */
    public static GeneratedMessageLite m42153A(GeneratedMessageLite generatedMessageLite, ByteString byteString, C11893o c11893o) {
        return m42159l(m42155C(generatedMessageLite, byteString, c11893o));
    }

    /* renamed from: B */
    public static GeneratedMessageLite m42154B(GeneratedMessageLite generatedMessageLite, byte[] bArr, C11893o c11893o) {
        return m42159l(m42157E(generatedMessageLite, bArr, 0, bArr.length, c11893o));
    }

    /* renamed from: C */
    public static GeneratedMessageLite m42155C(GeneratedMessageLite generatedMessageLite, ByteString byteString, C11893o c11893o) throws InvalidProtocolBufferException {
        AbstractC11881i abstractC11881iNewCodedInput = byteString.newCodedInput();
        GeneratedMessageLite generatedMessageLiteM42156D = m42156D(generatedMessageLite, abstractC11881iNewCodedInput, c11893o);
        try {
            abstractC11881iNewCodedInput.mo42565a(0);
            return generatedMessageLiteM42156D;
        } catch (InvalidProtocolBufferException e11) {
            throw e11.setUnfinishedMessage(generatedMessageLiteM42156D);
        }
    }

    /* renamed from: D */
    public static GeneratedMessageLite m42156D(GeneratedMessageLite generatedMessageLite, AbstractC11881i abstractC11881i, C11893o c11893o) throws InvalidProtocolBufferException {
        GeneratedMessageLite generatedMessageLite2 = (GeneratedMessageLite) generatedMessageLite.m42172n(MethodToInvoke.NEW_MUTABLE_INSTANCE);
        try {
            InterfaceC11912x0 interfaceC11912x0M42821d = C11904t0.m42818a().m42821d(generatedMessageLite2);
            interfaceC11912x0M42821d.mo42755i(generatedMessageLite2, C11883j.m42649O(abstractC11881i), c11893o);
            interfaceC11912x0M42821d.mo42741b(generatedMessageLite2);
            return generatedMessageLite2;
        } catch (InvalidProtocolBufferException e11) {
            e = e11;
            if (e.getThrownFromInputStream()) {
                e = new InvalidProtocolBufferException(e);
            }
            throw e.setUnfinishedMessage(generatedMessageLite2);
        } catch (IOException e12) {
            if (e12.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e12.getCause());
            }
            throw new InvalidProtocolBufferException(e12).setUnfinishedMessage(generatedMessageLite2);
        } catch (RuntimeException e13) {
            if (e13.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e13.getCause());
            }
            throw e13;
        }
    }

    /* renamed from: E */
    public static GeneratedMessageLite m42157E(GeneratedMessageLite generatedMessageLite, byte[] bArr, int i11, int i12, C11893o c11893o) throws InvalidProtocolBufferException {
        GeneratedMessageLite generatedMessageLite2 = (GeneratedMessageLite) generatedMessageLite.m42172n(MethodToInvoke.NEW_MUTABLE_INSTANCE);
        try {
            InterfaceC11912x0 interfaceC11912x0M42821d = C11904t0.m42818a().m42821d(generatedMessageLite2);
            interfaceC11912x0M42821d.mo42753h(generatedMessageLite2, bArr, i11, i11 + i12, new AbstractC11870e.a(c11893o));
            interfaceC11912x0M42821d.mo42741b(generatedMessageLite2);
            if (generatedMessageLite2.memoizedHashCode == 0) {
                return generatedMessageLite2;
            }
            throw new RuntimeException();
        } catch (InvalidProtocolBufferException e11) {
            InvalidProtocolBufferException invalidProtocolBufferException = e11;
            if (invalidProtocolBufferException.getThrownFromInputStream()) {
                invalidProtocolBufferException = new InvalidProtocolBufferException(invalidProtocolBufferException);
            }
            throw invalidProtocolBufferException.setUnfinishedMessage(generatedMessageLite2);
        } catch (IOException e12) {
            if (e12.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e12.getCause());
            }
            throw new InvalidProtocolBufferException(e12).setUnfinishedMessage(generatedMessageLite2);
        } catch (IndexOutOfBoundsException unused) {
            throw InvalidProtocolBufferException.truncatedMessage().setUnfinishedMessage(generatedMessageLite2);
        }
    }

    /* renamed from: F */
    public static void m42158F(Class cls, GeneratedMessageLite generatedMessageLite) {
        defaultInstanceMap.put(cls, generatedMessageLite);
    }

    /* renamed from: l */
    public static GeneratedMessageLite m42159l(GeneratedMessageLite generatedMessageLite) throws InvalidProtocolBufferException {
        if (generatedMessageLite == null || generatedMessageLite.m42175u()) {
            return generatedMessageLite;
        }
        throw generatedMessageLite.m42315g().asInvalidProtocolBufferException().setUnfinishedMessage(generatedMessageLite);
    }

    /* renamed from: q */
    public static AbstractC11909w.d m42160q() {
        return C11906u0.m42824f();
    }

    /* renamed from: r */
    public static GeneratedMessageLite m42161r(Class cls) throws ClassNotFoundException {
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
        GeneratedMessageLite defaultInstanceForType = ((GeneratedMessageLite) AbstractC11878g1.m42508l(cls)).getDefaultInstanceForType();
        if (defaultInstanceForType == null) {
            throw new IllegalStateException();
        }
        defaultInstanceMap.put(cls, defaultInstanceForType);
        return defaultInstanceForType;
    }

    /* renamed from: t */
    public static Object m42162t(Method method, Object obj, Object... objArr) {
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

    /* renamed from: v */
    public static final boolean m42163v(GeneratedMessageLite generatedMessageLite, boolean z11) {
        byte bByteValue = ((Byte) generatedMessageLite.m42172n(MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zMo42743c = C11904t0.m42818a().m42821d(generatedMessageLite).mo42743c(generatedMessageLite);
        if (z11) {
            generatedMessageLite.m42173o(MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED, zMo42743c ? generatedMessageLite : null);
        }
        return zMo42743c;
    }

    /* renamed from: x */
    public static AbstractC11909w.d m42164x(AbstractC11909w.d dVar) {
        int size = dVar.size();
        return dVar.mo42827a(size == 0 ? 10 : size * 2);
    }

    /* renamed from: z */
    public static Object m42165z(InterfaceC11884j0 interfaceC11884j0, String str, Object[] objArr) {
        return new C11908v0(interfaceC11884j0, str, objArr);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11884j0
    /* renamed from: G, reason: merged with bridge method [inline-methods] */
    public final AbstractC11834a toBuilder() {
        AbstractC11834a abstractC11834a = (AbstractC11834a) m42172n(MethodToInvoke.NEW_BUILDER);
        abstractC11834a.m42189u(this);
        return abstractC11834a;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11858a
    /* renamed from: b */
    public int mo42167b() {
        return this.memoizedSerializedSize;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11884j0
    /* renamed from: d */
    public void mo42168d(CodedOutputStream codedOutputStream) {
        C11904t0.m42818a().m42821d(this).mo42757j(this, C11885k.m42697P(codedOutputStream));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return C11904t0.m42818a().m42821d(this).mo42751g(this, (GeneratedMessageLite) obj);
        }
        return false;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11884j0
    public int getSerializedSize() {
        if (this.memoizedSerializedSize == -1) {
            this.memoizedSerializedSize = C11904t0.m42818a().m42821d(this).mo42745d(this);
        }
        return this.memoizedSerializedSize;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11858a
    /* renamed from: h */
    public void mo42169h(int i11) {
        this.memoizedSerializedSize = i11;
    }

    public int hashCode() {
        int i11 = this.memoizedHashCode;
        if (i11 != 0) {
            return i11;
        }
        int iMo42749f = C11904t0.m42818a().m42821d(this).mo42749f(this);
        this.memoizedHashCode = iMo42749f;
        return iMo42749f;
    }

    /* renamed from: j */
    public Object m42170j() {
        return m42172n(MethodToInvoke.BUILD_MESSAGE_INFO);
    }

    /* renamed from: m */
    public final AbstractC11834a m42171m() {
        return (AbstractC11834a) m42172n(MethodToInvoke.NEW_BUILDER);
    }

    /* renamed from: n */
    public Object m42172n(MethodToInvoke methodToInvoke) {
        return mo42012p(methodToInvoke, null, null);
    }

    /* renamed from: o */
    public Object m42173o(MethodToInvoke methodToInvoke, Object obj) {
        return mo42012p(methodToInvoke, obj, null);
    }

    /* renamed from: p */
    public abstract Object mo42012p(MethodToInvoke methodToInvoke, Object obj, Object obj2);

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11886k0
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public final GeneratedMessageLite getDefaultInstanceForType() {
        return (GeneratedMessageLite) m42172n(MethodToInvoke.GET_DEFAULT_INSTANCE);
    }

    public String toString() {
        return AbstractC11888l0.m42705e(this, super.toString());
    }

    /* renamed from: u */
    public final boolean m42175u() {
        return m42163v(this, true);
    }

    /* renamed from: w */
    public void m42176w() {
        C11904t0.m42818a().m42821d(this).mo42741b(this);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11884j0
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public final AbstractC11834a newBuilderForType() {
        return (AbstractC11834a) m42172n(MethodToInvoke.NEW_BUILDER);
    }
}
