package com.google.common.base;

import com.google.common.annotations.GwtIncompatible;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.Serializable;
import java.util.Collection;
import java.util.List;
import javax.annotation.CheckForNull;

/* loaded from: classes5.dex */
public abstract class Predicates {

    public static class AndPredicate<T> implements InterfaceC11268p, Serializable {
        private static final long serialVersionUID = 0;
        private final List<? extends InterfaceC11268p> components;

        @Override // com.google.common.base.InterfaceC11268p
        public boolean apply(@ParametricNullness T t11) {
            for (int i11 = 0; i11 < this.components.size(); i11++) {
                if (!this.components.get(i11).apply(t11)) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.google.common.base.InterfaceC11268p
        public boolean equals(@CheckForNull Object obj) {
            if (obj instanceof AndPredicate) {
                return this.components.equals(((AndPredicate) obj).components);
            }
            return false;
        }

        public int hashCode() {
            return this.components.hashCode() + 306654252;
        }

        public String toString() {
            return Predicates.m40549h("and", this.components);
        }

        private AndPredicate(List<? extends InterfaceC11268p> list) {
            this.components = list;
        }
    }

    public static class CompositionPredicate<A, B> implements InterfaceC11268p, Serializable {
        private static final long serialVersionUID = 0;

        /* renamed from: f */
        final InterfaceC11259g f34928f;

        /* renamed from: p */
        final InterfaceC11268p f34929p;

        @Override // com.google.common.base.InterfaceC11268p
        public boolean apply(@ParametricNullness A a11) {
            return this.f34929p.apply(this.f34928f.apply(a11));
        }

        @Override // com.google.common.base.InterfaceC11268p
        public boolean equals(@CheckForNull Object obj) {
            if (obj instanceof CompositionPredicate) {
                CompositionPredicate compositionPredicate = (CompositionPredicate) obj;
                if (this.f34928f.equals(compositionPredicate.f34928f) && this.f34929p.equals(compositionPredicate.f34929p)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return this.f34928f.hashCode() ^ this.f34929p.hashCode();
        }

        public String toString() {
            String strValueOf = String.valueOf(this.f34929p);
            String strValueOf2 = String.valueOf(this.f34928f);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 2 + strValueOf2.length());
            sb2.append(strValueOf);
            sb2.append("(");
            sb2.append(strValueOf2);
            sb2.append(")");
            return sb2.toString();
        }

        private CompositionPredicate(InterfaceC11268p interfaceC11268p, InterfaceC11259g interfaceC11259g) {
            this.f34929p = (InterfaceC11268p) AbstractC11267o.m40615p(interfaceC11268p);
            this.f34928f = (InterfaceC11259g) AbstractC11267o.m40615p(interfaceC11259g);
        }
    }

    @GwtIncompatible
    public static class ContainsPatternFromStringPredicate extends ContainsPatternPredicate {
        private static final long serialVersionUID = 0;

        public ContainsPatternFromStringPredicate(String str) {
            super(AbstractC11266n.m40593a(str));
        }

        @Override // com.google.common.base.Predicates.ContainsPatternPredicate
        public String toString() {
            String strPattern = this.pattern.pattern();
            StringBuilder sb2 = new StringBuilder(String.valueOf(strPattern).length() + 28);
            sb2.append("Predicates.containsPattern(");
            sb2.append(strPattern);
            sb2.append(")");
            return sb2.toString();
        }
    }

    @GwtIncompatible
    public static class ContainsPatternPredicate implements InterfaceC11268p, Serializable {
        private static final long serialVersionUID = 0;
        final AbstractC11257e pattern;

        public ContainsPatternPredicate(AbstractC11257e abstractC11257e) {
            this.pattern = (AbstractC11257e) AbstractC11267o.m40615p(abstractC11257e);
        }

        @Override // com.google.common.base.InterfaceC11268p
        public boolean equals(@CheckForNull Object obj) {
            if (obj instanceof ContainsPatternPredicate) {
                ContainsPatternPredicate containsPatternPredicate = (ContainsPatternPredicate) obj;
                if (AbstractC11264l.m40589a(this.pattern.pattern(), containsPatternPredicate.pattern.pattern()) && this.pattern.flags() == containsPatternPredicate.pattern.flags()) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return AbstractC11264l.m40590b(this.pattern.pattern(), Integer.valueOf(this.pattern.flags()));
        }

        public String toString() {
            String string = AbstractC11262j.m40576b(this.pattern).m40581d("pattern", this.pattern.pattern()).m40579b("pattern.flags", this.pattern.flags()).toString();
            StringBuilder sb2 = new StringBuilder(String.valueOf(string).length() + 21);
            sb2.append("Predicates.contains(");
            sb2.append(string);
            sb2.append(")");
            return sb2.toString();
        }

        @Override // com.google.common.base.InterfaceC11268p
        public boolean apply(CharSequence charSequence) {
            return this.pattern.matcher(charSequence).mo40540a();
        }
    }

    public static class InPredicate<T> implements InterfaceC11268p, Serializable {
        private static final long serialVersionUID = 0;
        private final Collection<?> target;

        @Override // com.google.common.base.InterfaceC11268p
        public boolean apply(@ParametricNullness T t11) {
            try {
                return this.target.contains(t11);
            } catch (ClassCastException | NullPointerException unused) {
                return false;
            }
        }

        @Override // com.google.common.base.InterfaceC11268p
        public boolean equals(@CheckForNull Object obj) {
            if (obj instanceof InPredicate) {
                return this.target.equals(((InPredicate) obj).target);
            }
            return false;
        }

        public int hashCode() {
            return this.target.hashCode();
        }

        public String toString() {
            String strValueOf = String.valueOf(this.target);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 15);
            sb2.append("Predicates.in(");
            sb2.append(strValueOf);
            sb2.append(")");
            return sb2.toString();
        }

        private InPredicate(Collection<?> collection) {
            this.target = (Collection) AbstractC11267o.m40615p(collection);
        }
    }

    @GwtIncompatible
    public static class InstanceOfPredicate<T> implements InterfaceC11268p, Serializable {
        private static final long serialVersionUID = 0;
        private final Class<?> clazz;

        @Override // com.google.common.base.InterfaceC11268p
        public boolean apply(@ParametricNullness T t11) {
            return this.clazz.isInstance(t11);
        }

        @Override // com.google.common.base.InterfaceC11268p
        public boolean equals(@CheckForNull Object obj) {
            return (obj instanceof InstanceOfPredicate) && this.clazz == ((InstanceOfPredicate) obj).clazz;
        }

        public int hashCode() {
            return this.clazz.hashCode();
        }

        public String toString() {
            String name = this.clazz.getName();
            StringBuilder sb2 = new StringBuilder(name.length() + 23);
            sb2.append("Predicates.instanceOf(");
            sb2.append(name);
            sb2.append(")");
            return sb2.toString();
        }

        private InstanceOfPredicate(Class<?> cls) {
            this.clazz = (Class) AbstractC11267o.m40615p(cls);
        }
    }

    public static class IsEqualToPredicate implements InterfaceC11268p, Serializable {
        private static final long serialVersionUID = 0;
        private final Object target;

        @Override // com.google.common.base.InterfaceC11268p
        public boolean apply(@CheckForNull Object obj) {
            return this.target.equals(obj);
        }

        @Override // com.google.common.base.InterfaceC11268p
        public boolean equals(@CheckForNull Object obj) {
            if (obj instanceof IsEqualToPredicate) {
                return this.target.equals(((IsEqualToPredicate) obj).target);
            }
            return false;
        }

        public int hashCode() {
            return this.target.hashCode();
        }

        public String toString() {
            String strValueOf = String.valueOf(this.target);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 20);
            sb2.append("Predicates.equalTo(");
            sb2.append(strValueOf);
            sb2.append(")");
            return sb2.toString();
        }

        public <T> InterfaceC11268p withNarrowedType() {
            return this;
        }

        private IsEqualToPredicate(Object obj) {
            this.target = obj;
        }
    }

    public static class NotPredicate<T> implements InterfaceC11268p, Serializable {
        private static final long serialVersionUID = 0;
        final InterfaceC11268p predicate;

        public NotPredicate(InterfaceC11268p interfaceC11268p) {
            this.predicate = (InterfaceC11268p) AbstractC11267o.m40615p(interfaceC11268p);
        }

        @Override // com.google.common.base.InterfaceC11268p
        public boolean apply(@ParametricNullness T t11) {
            return !this.predicate.apply(t11);
        }

        @Override // com.google.common.base.InterfaceC11268p
        public boolean equals(@CheckForNull Object obj) {
            if (obj instanceof NotPredicate) {
                return this.predicate.equals(((NotPredicate) obj).predicate);
            }
            return false;
        }

        public int hashCode() {
            return ~this.predicate.hashCode();
        }

        public String toString() {
            String strValueOf = String.valueOf(this.predicate);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 16);
            sb2.append("Predicates.not(");
            sb2.append(strValueOf);
            sb2.append(")");
            return sb2.toString();
        }
    }

    public enum ObjectPredicate implements InterfaceC11268p {
        ALWAYS_TRUE { // from class: com.google.common.base.Predicates.ObjectPredicate.1
            @Override // com.google.common.base.Predicates.ObjectPredicate, com.google.common.base.InterfaceC11268p
            public boolean apply(@CheckForNull Object obj) {
                return true;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.alwaysTrue()";
            }
        },
        ALWAYS_FALSE { // from class: com.google.common.base.Predicates.ObjectPredicate.2
            @Override // com.google.common.base.Predicates.ObjectPredicate, com.google.common.base.InterfaceC11268p
            public boolean apply(@CheckForNull Object obj) {
                return false;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.alwaysFalse()";
            }
        },
        IS_NULL { // from class: com.google.common.base.Predicates.ObjectPredicate.3
            @Override // com.google.common.base.Predicates.ObjectPredicate, com.google.common.base.InterfaceC11268p
            public boolean apply(@CheckForNull Object obj) {
                return obj == null;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.isNull()";
            }
        },
        NOT_NULL { // from class: com.google.common.base.Predicates.ObjectPredicate.4
            @Override // com.google.common.base.Predicates.ObjectPredicate, com.google.common.base.InterfaceC11268p
            public boolean apply(@CheckForNull Object obj) {
                return obj != null;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.notNull()";
            }
        };

        @Override // com.google.common.base.InterfaceC11268p
        @CanIgnoreReturnValue
        public abstract /* synthetic */ boolean apply(@ParametricNullness Object obj);

        public <T> InterfaceC11268p withNarrowedType() {
            return this;
        }
    }

    public static class OrPredicate<T> implements InterfaceC11268p, Serializable {
        private static final long serialVersionUID = 0;
        private final List<? extends InterfaceC11268p> components;

        @Override // com.google.common.base.InterfaceC11268p
        public boolean apply(@ParametricNullness T t11) {
            for (int i11 = 0; i11 < this.components.size(); i11++) {
                if (this.components.get(i11).apply(t11)) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.common.base.InterfaceC11268p
        public boolean equals(@CheckForNull Object obj) {
            if (obj instanceof OrPredicate) {
                return this.components.equals(((OrPredicate) obj).components);
            }
            return false;
        }

        public int hashCode() {
            return this.components.hashCode() + 87855567;
        }

        public String toString() {
            return Predicates.m40549h("or", this.components);
        }

        private OrPredicate(List<? extends InterfaceC11268p> list) {
            this.components = list;
        }
    }

    @GwtIncompatible
    public static class SubtypeOfPredicate implements InterfaceC11268p, Serializable {
        private static final long serialVersionUID = 0;
        private final Class<?> clazz;

        @Override // com.google.common.base.InterfaceC11268p
        public boolean equals(@CheckForNull Object obj) {
            return (obj instanceof SubtypeOfPredicate) && this.clazz == ((SubtypeOfPredicate) obj).clazz;
        }

        public int hashCode() {
            return this.clazz.hashCode();
        }

        public String toString() {
            String name = this.clazz.getName();
            StringBuilder sb2 = new StringBuilder(name.length() + 22);
            sb2.append("Predicates.subtypeOf(");
            sb2.append(name);
            sb2.append(")");
            return sb2.toString();
        }

        private SubtypeOfPredicate(Class<?> cls) {
            this.clazz = (Class) AbstractC11267o.m40615p(cls);
        }

        @Override // com.google.common.base.InterfaceC11268p
        public boolean apply(Class<?> cls) {
            return this.clazz.isAssignableFrom(cls);
        }
    }

    /* renamed from: b */
    public static InterfaceC11268p m40543b() {
        return ObjectPredicate.ALWAYS_TRUE.withNarrowedType();
    }

    /* renamed from: c */
    public static InterfaceC11268p m40544c(InterfaceC11268p interfaceC11268p, InterfaceC11259g interfaceC11259g) {
        return new CompositionPredicate(interfaceC11268p, interfaceC11259g);
    }

    /* renamed from: d */
    public static InterfaceC11268p m40545d(Object obj) {
        return obj == null ? m40547f() : new IsEqualToPredicate(obj).withNarrowedType();
    }

    /* renamed from: e */
    public static InterfaceC11268p m40546e(Collection collection) {
        return new InPredicate(collection);
    }

    /* renamed from: f */
    public static InterfaceC11268p m40547f() {
        return ObjectPredicate.IS_NULL.withNarrowedType();
    }

    /* renamed from: g */
    public static InterfaceC11268p m40548g(InterfaceC11268p interfaceC11268p) {
        return new NotPredicate(interfaceC11268p);
    }

    /* renamed from: h */
    public static String m40549h(String str, Iterable iterable) {
        StringBuilder sb2 = new StringBuilder("Predicates.");
        sb2.append(str);
        sb2.append('(');
        boolean z11 = true;
        for (Object obj : iterable) {
            if (!z11) {
                sb2.append(',');
            }
            sb2.append(obj);
            z11 = false;
        }
        sb2.append(')');
        return sb2.toString();
    }
}
