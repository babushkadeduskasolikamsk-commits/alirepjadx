package com.google.common.base;

import com.google.common.annotations.VisibleForTesting;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.io.Serializable;
import java.util.concurrent.TimeUnit;
import javax.annotation.CheckForNull;
import p315j$.util.Objects;

/* loaded from: classes5.dex */
public abstract class Suppliers {

    @VisibleForTesting
    public static class ExpiringMemoizingSupplier<T> implements InterfaceC11271s, Serializable {
        private static final long serialVersionUID = 0;
        final InterfaceC11271s delegate;
        final long durationNanos;
        volatile transient long expirationNanos;

        @CheckForNull
        volatile transient T value;

        public ExpiringMemoizingSupplier(InterfaceC11271s interfaceC11271s, long j11, TimeUnit timeUnit) {
            this.delegate = (InterfaceC11271s) AbstractC11267o.m40615p(interfaceC11271s);
            this.durationNanos = timeUnit.toNanos(j11);
            AbstractC11267o.m40609j(j11 > 0, "duration (%s %s) must be > 0", j11, timeUnit);
        }

        @Override // com.google.common.base.InterfaceC11271s
        @ParametricNullness
        public T get() {
            long j11 = this.expirationNanos;
            long jM40599g = AbstractC11266n.m40599g();
            if (j11 == 0 || jM40599g - j11 >= 0) {
                synchronized (this) {
                    try {
                        if (j11 == this.expirationNanos) {
                            T t11 = (T) this.delegate.get();
                            this.value = t11;
                            long j12 = jM40599g + this.durationNanos;
                            if (j12 == 0) {
                                j12 = 1;
                            }
                            this.expirationNanos = j12;
                            return t11;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            return (T) AbstractC11263k.m40588a(this.value);
        }

        public String toString() {
            String strValueOf = String.valueOf(this.delegate);
            long j11 = this.durationNanos;
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 62);
            sb2.append("Suppliers.memoizeWithExpiration(");
            sb2.append(strValueOf);
            sb2.append(AVFSCacheConstants.COMMA_SEP);
            sb2.append(j11);
            sb2.append(", NANOS)");
            return sb2.toString();
        }
    }

    @VisibleForTesting
    public static class MemoizingSupplier<T> implements InterfaceC11271s, Serializable {
        private static final long serialVersionUID = 0;
        final InterfaceC11271s delegate;
        volatile transient boolean initialized;

        @CheckForNull
        transient T value;

        public MemoizingSupplier(InterfaceC11271s interfaceC11271s) {
            this.delegate = (InterfaceC11271s) AbstractC11267o.m40615p(interfaceC11271s);
        }

        @Override // com.google.common.base.InterfaceC11271s
        @ParametricNullness
        public T get() {
            if (!this.initialized) {
                synchronized (this) {
                    try {
                        if (!this.initialized) {
                            T t11 = (T) this.delegate.get();
                            this.value = t11;
                            this.initialized = true;
                            return t11;
                        }
                    } finally {
                    }
                }
            }
            return (T) AbstractC11263k.m40588a(this.value);
        }

        public String toString() {
            Object string;
            if (this.initialized) {
                String strValueOf = String.valueOf(this.value);
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 25);
                sb2.append("<supplier that returned ");
                sb2.append(strValueOf);
                sb2.append(">");
                string = sb2.toString();
            } else {
                string = this.delegate;
            }
            String strValueOf2 = String.valueOf(string);
            StringBuilder sb3 = new StringBuilder(strValueOf2.length() + 19);
            sb3.append("Suppliers.memoize(");
            sb3.append(strValueOf2);
            sb3.append(")");
            return sb3.toString();
        }
    }

    public static class SupplierComposition<F, T> implements InterfaceC11271s, Serializable {
        private static final long serialVersionUID = 0;
        final InterfaceC11259g function;
        final InterfaceC11271s supplier;

        public SupplierComposition(InterfaceC11259g interfaceC11259g, InterfaceC11271s interfaceC11271s) {
            this.function = (InterfaceC11259g) AbstractC11267o.m40615p(interfaceC11259g);
            this.supplier = (InterfaceC11271s) AbstractC11267o.m40615p(interfaceC11271s);
        }

        public boolean equals(@CheckForNull Object obj) {
            if (obj instanceof SupplierComposition) {
                SupplierComposition supplierComposition = (SupplierComposition) obj;
                if (this.function.equals(supplierComposition.function) && this.supplier.equals(supplierComposition.supplier)) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.common.base.InterfaceC11271s
        @ParametricNullness
        public T get() {
            return (T) this.function.apply(this.supplier.get());
        }

        public int hashCode() {
            return AbstractC11264l.m40590b(this.function, this.supplier);
        }

        public String toString() {
            String strValueOf = String.valueOf(this.function);
            String strValueOf2 = String.valueOf(this.supplier);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 21 + strValueOf2.length());
            sb2.append("Suppliers.compose(");
            sb2.append(strValueOf);
            sb2.append(AVFSCacheConstants.COMMA_SEP);
            sb2.append(strValueOf2);
            sb2.append(")");
            return sb2.toString();
        }
    }

    public enum SupplierFunctionImpl implements InterfaceC11259g {
        INSTANCE;

        @Override // java.lang.Enum
        public String toString() {
            return "Suppliers.supplierFunction()";
        }

        @Override // com.google.common.base.InterfaceC11259g
        @CheckForNull
        public Object apply(InterfaceC11271s interfaceC11271s) {
            return interfaceC11271s.get();
        }
    }

    public static class SupplierOfInstance<T> implements InterfaceC11271s, Serializable {
        private static final long serialVersionUID = 0;

        @ParametricNullness
        final T instance;

        public SupplierOfInstance(@ParametricNullness T t11) {
            this.instance = t11;
        }

        public boolean equals(@CheckForNull Object obj) {
            if (obj instanceof SupplierOfInstance) {
                return AbstractC11264l.m40589a(this.instance, ((SupplierOfInstance) obj).instance);
            }
            return false;
        }

        @Override // com.google.common.base.InterfaceC11271s
        @ParametricNullness
        public T get() {
            return this.instance;
        }

        public int hashCode() {
            return AbstractC11264l.m40590b(this.instance);
        }

        public String toString() {
            String strValueOf = String.valueOf(this.instance);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 22);
            sb2.append("Suppliers.ofInstance(");
            sb2.append(strValueOf);
            sb2.append(")");
            return sb2.toString();
        }
    }

    public static class ThreadSafeSupplier<T> implements InterfaceC11271s, Serializable {
        private static final long serialVersionUID = 0;
        final InterfaceC11271s delegate;

        public ThreadSafeSupplier(InterfaceC11271s interfaceC11271s) {
            this.delegate = (InterfaceC11271s) AbstractC11267o.m40615p(interfaceC11271s);
        }

        @Override // com.google.common.base.InterfaceC11271s
        @ParametricNullness
        public T get() {
            T t11;
            synchronized (this.delegate) {
                t11 = (T) this.delegate.get();
            }
            return t11;
        }

        public String toString() {
            String strValueOf = String.valueOf(this.delegate);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 32);
            sb2.append("Suppliers.synchronizedSupplier(");
            sb2.append(strValueOf);
            sb2.append(")");
            return sb2.toString();
        }
    }

    /* renamed from: com.google.common.base.Suppliers$a */
    public static class C11252a implements InterfaceC11271s {

        /* renamed from: a */
        public volatile InterfaceC11271s f34930a;

        /* renamed from: b */
        public volatile boolean f34931b;

        /* renamed from: c */
        public Object f34932c;

        public C11252a(InterfaceC11271s interfaceC11271s) {
            this.f34930a = (InterfaceC11271s) AbstractC11267o.m40615p(interfaceC11271s);
        }

        @Override // com.google.common.base.InterfaceC11271s
        public Object get() {
            if (!this.f34931b) {
                synchronized (this) {
                    try {
                        if (!this.f34931b) {
                            InterfaceC11271s interfaceC11271s = this.f34930a;
                            Objects.requireNonNull(interfaceC11271s);
                            Object obj = interfaceC11271s.get();
                            this.f34932c = obj;
                            this.f34931b = true;
                            this.f34930a = null;
                            return obj;
                        }
                    } finally {
                    }
                }
            }
            return AbstractC11263k.m40588a(this.f34932c);
        }

        public String toString() {
            Object string = this.f34930a;
            if (string == null) {
                String strValueOf = String.valueOf(this.f34932c);
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 25);
                sb2.append("<supplier that returned ");
                sb2.append(strValueOf);
                sb2.append(">");
                string = sb2.toString();
            }
            String strValueOf2 = String.valueOf(string);
            StringBuilder sb3 = new StringBuilder(strValueOf2.length() + 19);
            sb3.append("Suppliers.memoize(");
            sb3.append(strValueOf2);
            sb3.append(")");
            return sb3.toString();
        }
    }

    /* renamed from: a */
    public static InterfaceC11271s m40550a(InterfaceC11271s interfaceC11271s) {
        return ((interfaceC11271s instanceof C11252a) || (interfaceC11271s instanceof MemoizingSupplier)) ? interfaceC11271s : interfaceC11271s instanceof Serializable ? new MemoizingSupplier(interfaceC11271s) : new C11252a(interfaceC11271s);
    }

    /* renamed from: b */
    public static InterfaceC11271s m40551b(Object obj) {
        return new SupplierOfInstance(obj);
    }
}
