package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import java.io.Serializable;
import javax.annotation.CheckForNull;

/* loaded from: classes5.dex */
public abstract class Equivalence {

    public static final class Equals extends Equivalence implements Serializable {
        static final Equals INSTANCE = new Equals();
        private static final long serialVersionUID = 1;

        private Object readResolve() {
            return INSTANCE;
        }

        @Override // com.google.common.base.Equivalence
        public boolean doEquivalent(Object obj, Object obj2) {
            return obj.equals(obj2);
        }

        @Override // com.google.common.base.Equivalence
        public int doHash(Object obj) {
            return obj.hashCode();
        }
    }

    public static final class EquivalentToPredicate<T> implements InterfaceC11268p, Serializable {
        private static final long serialVersionUID = 0;
        private final Equivalence equivalence;

        @CheckForNull
        private final T target;

        public EquivalentToPredicate(Equivalence equivalence, @CheckForNull T t11) {
            this.equivalence = (Equivalence) AbstractC11267o.m40615p(equivalence);
            this.target = t11;
        }

        @Override // com.google.common.base.InterfaceC11268p
        public boolean apply(@CheckForNull T t11) {
            return this.equivalence.equivalent(t11, this.target);
        }

        @Override // com.google.common.base.InterfaceC11268p
        public boolean equals(@CheckForNull Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof EquivalentToPredicate) {
                EquivalentToPredicate equivalentToPredicate = (EquivalentToPredicate) obj;
                if (this.equivalence.equals(equivalentToPredicate.equivalence) && AbstractC11264l.m40589a(this.target, equivalentToPredicate.target)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return AbstractC11264l.m40590b(this.equivalence, this.target);
        }

        public String toString() {
            String strValueOf = String.valueOf(this.equivalence);
            String strValueOf2 = String.valueOf(this.target);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 15 + strValueOf2.length());
            sb2.append(strValueOf);
            sb2.append(".equivalentTo(");
            sb2.append(strValueOf2);
            sb2.append(")");
            return sb2.toString();
        }
    }

    public static final class Identity extends Equivalence implements Serializable {
        static final Identity INSTANCE = new Identity();
        private static final long serialVersionUID = 1;

        private Object readResolve() {
            return INSTANCE;
        }

        @Override // com.google.common.base.Equivalence
        public boolean doEquivalent(Object obj, Object obj2) {
            return false;
        }

        @Override // com.google.common.base.Equivalence
        public int doHash(Object obj) {
            return System.identityHashCode(obj);
        }
    }

    public static final class Wrapper<T> implements Serializable {
        private static final long serialVersionUID = 0;
        private final Equivalence equivalence;

        @ParametricNullness
        private final T reference;

        public boolean equals(@CheckForNull Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Wrapper)) {
                return false;
            }
            Wrapper wrapper = (Wrapper) obj;
            if (this.equivalence.equals(wrapper.equivalence)) {
                return this.equivalence.equivalent(this.reference, wrapper.reference);
            }
            return false;
        }

        @ParametricNullness
        public T get() {
            return this.reference;
        }

        public int hashCode() {
            return this.equivalence.hash(this.reference);
        }

        public String toString() {
            String strValueOf = String.valueOf(this.equivalence);
            String strValueOf2 = String.valueOf(this.reference);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 7 + strValueOf2.length());
            sb2.append(strValueOf);
            sb2.append(".wrap(");
            sb2.append(strValueOf2);
            sb2.append(")");
            return sb2.toString();
        }

        private Wrapper(Equivalence equivalence, @ParametricNullness T t11) {
            this.equivalence = (Equivalence) AbstractC11267o.m40615p(equivalence);
            this.reference = t11;
        }
    }

    public static Equivalence equals() {
        return Equals.INSTANCE;
    }

    public static Equivalence identity() {
        return Identity.INSTANCE;
    }

    public abstract boolean doEquivalent(Object obj, Object obj2);

    public abstract int doHash(Object obj);

    public final boolean equivalent(@CheckForNull Object obj, @CheckForNull Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj == null || obj2 == null) {
            return false;
        }
        return doEquivalent(obj, obj2);
    }

    public final InterfaceC11268p equivalentTo(@CheckForNull Object obj) {
        return new EquivalentToPredicate(this, obj);
    }

    public final int hash(@CheckForNull Object obj) {
        if (obj == null) {
            return 0;
        }
        return doHash(obj);
    }

    public final <F> Equivalence onResultOf(InterfaceC11259g interfaceC11259g) {
        return new FunctionalEquivalence(interfaceC11259g, this);
    }

    @GwtCompatible
    public final <S> Equivalence pairwise() {
        return new PairwiseEquivalence(this);
    }

    public final <S> Wrapper<S> wrap(@ParametricNullness S s11) {
        return new Wrapper<>(s11);
    }
}
