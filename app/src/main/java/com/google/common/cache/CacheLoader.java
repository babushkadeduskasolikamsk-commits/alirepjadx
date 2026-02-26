package com.google.common.cache;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.AbstractC11267o;
import com.google.common.base.InterfaceC11259g;
import com.google.common.base.InterfaceC11271s;
import com.google.common.util.concurrent.AbstractC11764j;
import com.google.common.util.concurrent.C11770p;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import com.google.errorprone.annotations.CheckReturnValue;
import java.io.Serializable;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* loaded from: classes5.dex */
public abstract class CacheLoader {

    public static final class FunctionToCacheLoader<K, V> extends CacheLoader implements Serializable {
        private static final long serialVersionUID = 0;
        private final InterfaceC11259g computingFunction;

        public FunctionToCacheLoader(InterfaceC11259g interfaceC11259g) {
            this.computingFunction = (InterfaceC11259g) AbstractC11267o.m40615p(interfaceC11259g);
        }

        @Override // com.google.common.cache.CacheLoader
        public V load(K k11) {
            return (V) this.computingFunction.apply(AbstractC11267o.m40615p(k11));
        }
    }

    public static final class InvalidCacheLoadException extends RuntimeException {
        public InvalidCacheLoadException(String str) {
            super(str);
        }
    }

    public static final class SupplierToCacheLoader<V> extends CacheLoader implements Serializable {
        private static final long serialVersionUID = 0;
        private final InterfaceC11271s computingSupplier;

        public SupplierToCacheLoader(InterfaceC11271s interfaceC11271s) {
            this.computingSupplier = (InterfaceC11271s) AbstractC11267o.m40615p(interfaceC11271s);
        }

        @Override // com.google.common.cache.CacheLoader
        public V load(Object obj) {
            AbstractC11267o.m40615p(obj);
            return (V) this.computingSupplier.get();
        }
    }

    public static final class UnsupportedLoadingOperationException extends UnsupportedOperationException {
    }

    /* renamed from: com.google.common.cache.CacheLoader$a */
    public class C11277a extends CacheLoader {

        /* renamed from: b */
        public final /* synthetic */ Executor f34988b;

        /* renamed from: com.google.common.cache.CacheLoader$a$a */
        public class a implements Callable {

            /* renamed from: a */
            public final /* synthetic */ Object f34989a;

            /* renamed from: b */
            public final /* synthetic */ Object f34990b;

            public a(Object obj, Object obj2) {
                this.f34989a = obj;
                this.f34990b = obj2;
            }

            @Override // java.util.concurrent.Callable
            public Object call() {
                return CacheLoader.this.reload(this.f34989a, this.f34990b).get();
            }
        }

        public C11277a(Executor executor) {
            this.f34988b = executor;
        }

        @Override // com.google.common.cache.CacheLoader
        public Object load(Object obj) {
            return CacheLoader.this.load(obj);
        }

        @Override // com.google.common.cache.CacheLoader
        public Map loadAll(Iterable iterable) {
            return CacheLoader.this.loadAll(iterable);
        }

        @Override // com.google.common.cache.CacheLoader
        public InterfaceFutureC11769o reload(Object obj, Object obj2) {
            C11770p c11770pM41924a = C11770p.m41924a(new a(obj, obj2));
            this.f34988b.execute(c11770pM41924a);
            return c11770pM41924a;
        }
    }

    @CheckReturnValue
    @GwtIncompatible
    public static <K, V> CacheLoader asyncReloading(CacheLoader cacheLoader, Executor executor) {
        AbstractC11267o.m40615p(cacheLoader);
        AbstractC11267o.m40615p(executor);
        return cacheLoader.new C11277a(executor);
    }

    @CheckReturnValue
    public static <K, V> CacheLoader from(InterfaceC11259g interfaceC11259g) {
        return new FunctionToCacheLoader(interfaceC11259g);
    }

    public abstract Object load(Object obj);

    public Map<Object, Object> loadAll(Iterable<Object> iterable) throws Exception {
        throw new UnsupportedLoadingOperationException();
    }

    @GwtIncompatible
    public InterfaceFutureC11769o reload(Object obj, Object obj2) throws Exception {
        AbstractC11267o.m40615p(obj);
        AbstractC11267o.m40615p(obj2);
        return AbstractC11764j.m41915d(load(obj));
    }

    @CheckReturnValue
    public static <V> CacheLoader from(InterfaceC11271s interfaceC11271s) {
        return new SupplierToCacheLoader(interfaceC11271s);
    }
}
