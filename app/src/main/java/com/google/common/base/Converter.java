package com.google.common.base;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.concurrent.LazyInit;
import com.google.j2objc.annotations.RetainedWith;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.io.Serializable;
import java.util.Iterator;
import javax.annotation.CheckForNull;

/* loaded from: classes5.dex */
public abstract class Converter implements InterfaceC11259g {
    private final boolean handleNullAutomatically;

    @RetainedWith
    @CheckForNull
    @LazyInit
    private transient Converter reverse;

    public static final class ConverterComposition<A, B, C> extends Converter implements Serializable {
        private static final long serialVersionUID = 0;
        final Converter first;
        final Converter second;

        public ConverterComposition(Converter converter, Converter converter2) {
            this.first = converter;
            this.second = converter2;
        }

        @Override // com.google.common.base.Converter
        @CheckForNull
        public A correctedDoBackward(@CheckForNull C c11) {
            return (A) this.first.correctedDoBackward(this.second.correctedDoBackward(c11));
        }

        @Override // com.google.common.base.Converter
        @CheckForNull
        public C correctedDoForward(@CheckForNull A a11) {
            return (C) this.second.correctedDoForward(this.first.correctedDoForward(a11));
        }

        @Override // com.google.common.base.Converter
        public A doBackward(C c11) {
            throw new AssertionError();
        }

        @Override // com.google.common.base.Converter
        public C doForward(A a11) {
            throw new AssertionError();
        }

        @Override // com.google.common.base.Converter, com.google.common.base.InterfaceC11259g
        public boolean equals(@CheckForNull Object obj) {
            if (obj instanceof ConverterComposition) {
                ConverterComposition converterComposition = (ConverterComposition) obj;
                if (this.first.equals(converterComposition.first) && this.second.equals(converterComposition.second)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (this.first.hashCode() * 31) + this.second.hashCode();
        }

        public String toString() {
            String strValueOf = String.valueOf(this.first);
            String strValueOf2 = String.valueOf(this.second);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 10 + strValueOf2.length());
            sb2.append(strValueOf);
            sb2.append(".andThen(");
            sb2.append(strValueOf2);
            sb2.append(")");
            return sb2.toString();
        }
    }

    public static final class FunctionBasedConverter<A, B> extends Converter implements Serializable {
        private final InterfaceC11259g backwardFunction;
        private final InterfaceC11259g forwardFunction;

        public /* synthetic */ FunctionBasedConverter(InterfaceC11259g interfaceC11259g, InterfaceC11259g interfaceC11259g2, C11243a c11243a) {
            this(interfaceC11259g, interfaceC11259g2);
        }

        @Override // com.google.common.base.Converter
        public A doBackward(B b11) {
            return (A) this.backwardFunction.apply(b11);
        }

        @Override // com.google.common.base.Converter
        public B doForward(A a11) {
            return (B) this.forwardFunction.apply(a11);
        }

        @Override // com.google.common.base.Converter, com.google.common.base.InterfaceC11259g
        public boolean equals(@CheckForNull Object obj) {
            if (obj instanceof FunctionBasedConverter) {
                FunctionBasedConverter functionBasedConverter = (FunctionBasedConverter) obj;
                if (this.forwardFunction.equals(functionBasedConverter.forwardFunction) && this.backwardFunction.equals(functionBasedConverter.backwardFunction)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (this.forwardFunction.hashCode() * 31) + this.backwardFunction.hashCode();
        }

        public String toString() {
            String strValueOf = String.valueOf(this.forwardFunction);
            String strValueOf2 = String.valueOf(this.backwardFunction);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 18 + strValueOf2.length());
            sb2.append("Converter.from(");
            sb2.append(strValueOf);
            sb2.append(AVFSCacheConstants.COMMA_SEP);
            sb2.append(strValueOf2);
            sb2.append(")");
            return sb2.toString();
        }

        private FunctionBasedConverter(InterfaceC11259g interfaceC11259g, InterfaceC11259g interfaceC11259g2) {
            this.forwardFunction = (InterfaceC11259g) AbstractC11267o.m40615p(interfaceC11259g);
            this.backwardFunction = (InterfaceC11259g) AbstractC11267o.m40615p(interfaceC11259g2);
        }
    }

    public static final class IdentityConverter<T> extends Converter implements Serializable {
        static final IdentityConverter<?> INSTANCE = new IdentityConverter<>();
        private static final long serialVersionUID = 0;

        private IdentityConverter() {
        }

        private Object readResolve() {
            return INSTANCE;
        }

        @Override // com.google.common.base.Converter
        public <S> Converter doAndThen(Converter converter) {
            return (Converter) AbstractC11267o.m40616q(converter, "otherConverter");
        }

        @Override // com.google.common.base.Converter
        public T doBackward(T t11) {
            return t11;
        }

        @Override // com.google.common.base.Converter
        public T doForward(T t11) {
            return t11;
        }

        @Override // com.google.common.base.Converter
        public IdentityConverter<T> reverse() {
            return this;
        }

        public String toString() {
            return "Converter.identity()";
        }
    }

    public static final class ReverseConverter<A, B> extends Converter implements Serializable {
        private static final long serialVersionUID = 0;
        final Converter original;

        public ReverseConverter(Converter converter) {
            this.original = converter;
        }

        @Override // com.google.common.base.Converter
        @CheckForNull
        public B correctedDoBackward(@CheckForNull A a11) {
            return (B) this.original.correctedDoForward(a11);
        }

        @Override // com.google.common.base.Converter
        @CheckForNull
        public A correctedDoForward(@CheckForNull B b11) {
            return (A) this.original.correctedDoBackward(b11);
        }

        @Override // com.google.common.base.Converter
        public B doBackward(A a11) {
            throw new AssertionError();
        }

        @Override // com.google.common.base.Converter
        public A doForward(B b11) {
            throw new AssertionError();
        }

        @Override // com.google.common.base.Converter, com.google.common.base.InterfaceC11259g
        public boolean equals(@CheckForNull Object obj) {
            if (obj instanceof ReverseConverter) {
                return this.original.equals(((ReverseConverter) obj).original);
            }
            return false;
        }

        public int hashCode() {
            return ~this.original.hashCode();
        }

        @Override // com.google.common.base.Converter
        public Converter reverse() {
            return this.original;
        }

        public String toString() {
            String strValueOf = String.valueOf(this.original);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 10);
            sb2.append(strValueOf);
            sb2.append(".reverse()");
            return sb2.toString();
        }
    }

    /* renamed from: com.google.common.base.Converter$a */
    public class C11243a implements Iterable {

        /* renamed from: a */
        public final /* synthetic */ Iterable f34918a;

        /* renamed from: com.google.common.base.Converter$a$a */
        public class a implements Iterator {

            /* renamed from: a */
            public final Iterator f34920a;

            public a() {
                this.f34920a = C11243a.this.f34918a.iterator();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f34920a.hasNext();
            }

            @Override // java.util.Iterator
            public Object next() {
                return Converter.this.convert(this.f34920a.next());
            }

            @Override // java.util.Iterator
            public void remove() {
                this.f34920a.remove();
            }
        }

        public C11243a(Iterable iterable) {
            this.f34918a = iterable;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return new a();
        }
    }

    public Converter() {
        this(true);
    }

    public static <A, B> Converter from(InterfaceC11259g interfaceC11259g, InterfaceC11259g interfaceC11259g2) {
        return new FunctionBasedConverter(interfaceC11259g, interfaceC11259g2, null);
    }

    public static <T> Converter identity() {
        return IdentityConverter.INSTANCE;
    }

    /* renamed from: a */
    public final Object m40538a(Object obj) {
        return doBackward(AbstractC11263k.m40588a(obj));
    }

    public final <C> Converter andThen(Converter converter) {
        return doAndThen(converter);
    }

    @Override // com.google.common.base.InterfaceC11259g
    @CanIgnoreReturnValue
    @CheckForNull
    @Deprecated
    public final Object apply(@CheckForNull Object obj) {
        return convert(obj);
    }

    /* renamed from: b */
    public final Object m40539b(Object obj) {
        return doForward(AbstractC11263k.m40588a(obj));
    }

    @CanIgnoreReturnValue
    @CheckForNull
    public final Object convert(@CheckForNull Object obj) {
        return correctedDoForward(obj);
    }

    @CanIgnoreReturnValue
    public Iterable<Object> convertAll(Iterable<Object> iterable) {
        AbstractC11267o.m40616q(iterable, "fromIterable");
        return new C11243a(iterable);
    }

    @CheckForNull
    public Object correctedDoBackward(@CheckForNull Object obj) {
        if (!this.handleNullAutomatically) {
            return m40538a(obj);
        }
        if (obj == null) {
            return null;
        }
        return AbstractC11267o.m40615p(doBackward(obj));
    }

    @CheckForNull
    public Object correctedDoForward(@CheckForNull Object obj) {
        if (!this.handleNullAutomatically) {
            return m40539b(obj);
        }
        if (obj == null) {
            return null;
        }
        return AbstractC11267o.m40615p(doForward(obj));
    }

    public <C> Converter doAndThen(Converter converter) {
        return new ConverterComposition(this, (Converter) AbstractC11267o.m40615p(converter));
    }

    public abstract Object doBackward(Object obj);

    public abstract Object doForward(Object obj);

    @Override // com.google.common.base.InterfaceC11259g
    public boolean equals(@CheckForNull Object obj) {
        return super.equals(obj);
    }

    @CanIgnoreReturnValue
    public Converter reverse() {
        Converter converter = this.reverse;
        if (converter != null) {
            return converter;
        }
        ReverseConverter reverseConverter = new ReverseConverter(this);
        this.reverse = reverseConverter;
        return reverseConverter;
    }

    public Converter(boolean z11) {
        this.handleNullAutomatically = z11;
    }
}
