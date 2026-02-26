package com.google.common.cache;

import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.AbstractC11267o;
import com.google.common.base.AbstractC11273u;
import com.google.common.base.C11269q;
import com.google.common.base.Equivalence;
import com.google.common.base.InterfaceC11259g;
import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.collect.AbstractC11597g;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Iterators;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.google.common.primitives.Ints;
import com.google.common.util.concurrent.AbstractC11764j;
import com.google.common.util.concurrent.AbstractC11771q;
import com.google.common.util.concurrent.AbstractC11777w;
import com.google.common.util.concurrent.C11775u;
import com.google.common.util.concurrent.ExecutionError;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import com.google.common.util.concurrent.UncheckedExecutionException;
import com.google.errorprone.annotations.concurrent.GuardedBy;
import com.google.j2objc.annotations.Weak;
import com.p125uc.webview.export.extension.UCCore;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractQueue;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.LongCompanionObject;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import p315j$.util.concurrent.ConcurrentMap;

/* loaded from: classes.dex */
public class LocalCache extends AbstractMap implements ConcurrentMap, p315j$.util.concurrent.ConcurrentMap {

    /* renamed from: w */
    public static final Logger f34992w = Logger.getLogger(LocalCache.class.getName());

    /* renamed from: x */
    public static final InterfaceC11313s f34993x = new C11291a();

    /* renamed from: y */
    public static final Queue f34994y = new C11293b();

    /* renamed from: a */
    public final int f34995a;

    /* renamed from: b */
    public final int f34996b;

    /* renamed from: c */
    public final Segment[] f34997c;

    /* renamed from: d */
    public final int f34998d;

    /* renamed from: e */
    public final Equivalence f34999e;

    /* renamed from: f */
    public final Equivalence f35000f;

    /* renamed from: g */
    public final Strength f35001g;

    /* renamed from: h */
    public final Strength f35002h;

    /* renamed from: i */
    public final long f35003i;

    /* renamed from: j */
    public final InterfaceC11339j f35004j;

    /* renamed from: k */
    public final long f35005k;

    /* renamed from: l */
    public final long f35006l;

    /* renamed from: m */
    public final long f35007m;

    /* renamed from: n */
    public final Queue f35008n;

    /* renamed from: o */
    public final InterfaceC11338i f35009o;

    /* renamed from: p */
    public final AbstractC11273u f35010p;

    /* renamed from: q */
    public final EntryFactory f35011q;

    /* renamed from: r */
    public final InterfaceC11331b f35012r;

    /* renamed from: s */
    public final CacheLoader f35013s;

    /* renamed from: t */
    public Set f35014t;

    /* renamed from: u */
    public Collection f35015u;

    /* renamed from: v */
    public Set f35016v;

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 com.google.common.cache.LocalCache$EntryFactory, still in use, count: 1, list:
  (r0v0 com.google.common.cache.LocalCache$EntryFactory) from 0x005a: FILLED_NEW_ARRAY 
  (r0v0 com.google.common.cache.LocalCache$EntryFactory)
  (r1v1 com.google.common.cache.LocalCache$EntryFactory)
  (r3v1 com.google.common.cache.LocalCache$EntryFactory)
  (r5v1 com.google.common.cache.LocalCache$EntryFactory)
  (r7v1 com.google.common.cache.LocalCache$EntryFactory)
  (r9v1 com.google.common.cache.LocalCache$EntryFactory)
  (r11v1 com.google.common.cache.LocalCache$EntryFactory)
  (r13v1 com.google.common.cache.LocalCache$EntryFactory)
 A[WRAPPED] (LINE:91) elemType: com.google.common.cache.LocalCache$EntryFactory
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:252)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:180)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* loaded from: classes5.dex */
    public static abstract class EntryFactory {
        STRONG { // from class: com.google.common.cache.LocalCache.EntryFactory.1
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> InterfaceC11337h newEntry(Segment<K, V> segment, K k11, int i11, @NullableDecl InterfaceC11337h interfaceC11337h) {
                return new C11309o(k11, i11, interfaceC11337h);
            }
        },
        STRONG_ACCESS { // from class: com.google.common.cache.LocalCache.EntryFactory.2
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> InterfaceC11337h copyEntry(Segment<K, V> segment, InterfaceC11337h interfaceC11337h, InterfaceC11337h interfaceC11337h2) {
                InterfaceC11337h interfaceC11337hCopyEntry = super.copyEntry(segment, interfaceC11337h, interfaceC11337h2);
                copyAccessEntry(interfaceC11337h, interfaceC11337hCopyEntry);
                return interfaceC11337hCopyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> InterfaceC11337h newEntry(Segment<K, V> segment, K k11, int i11, @NullableDecl InterfaceC11337h interfaceC11337h) {
                return new C11307m(k11, i11, interfaceC11337h);
            }
        },
        STRONG_WRITE { // from class: com.google.common.cache.LocalCache.EntryFactory.3
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> InterfaceC11337h copyEntry(Segment<K, V> segment, InterfaceC11337h interfaceC11337h, InterfaceC11337h interfaceC11337h2) {
                InterfaceC11337h interfaceC11337hCopyEntry = super.copyEntry(segment, interfaceC11337h, interfaceC11337h2);
                copyWriteEntry(interfaceC11337h, interfaceC11337hCopyEntry);
                return interfaceC11337hCopyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> InterfaceC11337h newEntry(Segment<K, V> segment, K k11, int i11, @NullableDecl InterfaceC11337h interfaceC11337h) {
                return new C11311q(k11, i11, interfaceC11337h);
            }
        },
        STRONG_ACCESS_WRITE { // from class: com.google.common.cache.LocalCache.EntryFactory.4
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> InterfaceC11337h copyEntry(Segment<K, V> segment, InterfaceC11337h interfaceC11337h, InterfaceC11337h interfaceC11337h2) {
                InterfaceC11337h interfaceC11337hCopyEntry = super.copyEntry(segment, interfaceC11337h, interfaceC11337h2);
                copyAccessEntry(interfaceC11337h, interfaceC11337hCopyEntry);
                copyWriteEntry(interfaceC11337h, interfaceC11337hCopyEntry);
                return interfaceC11337hCopyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> InterfaceC11337h newEntry(Segment<K, V> segment, K k11, int i11, @NullableDecl InterfaceC11337h interfaceC11337h) {
                return new C11308n(k11, i11, interfaceC11337h);
            }
        },
        WEAK { // from class: com.google.common.cache.LocalCache.EntryFactory.5
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> InterfaceC11337h newEntry(Segment<K, V> segment, K k11, int i11, @NullableDecl InterfaceC11337h interfaceC11337h) {
                return new C11317w(segment.keyReferenceQueue, k11, i11, interfaceC11337h);
            }
        },
        WEAK_ACCESS { // from class: com.google.common.cache.LocalCache.EntryFactory.6
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> InterfaceC11337h copyEntry(Segment<K, V> segment, InterfaceC11337h interfaceC11337h, InterfaceC11337h interfaceC11337h2) {
                InterfaceC11337h interfaceC11337hCopyEntry = super.copyEntry(segment, interfaceC11337h, interfaceC11337h2);
                copyAccessEntry(interfaceC11337h, interfaceC11337hCopyEntry);
                return interfaceC11337hCopyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> InterfaceC11337h newEntry(Segment<K, V> segment, K k11, int i11, @NullableDecl InterfaceC11337h interfaceC11337h) {
                return new C11315u(segment.keyReferenceQueue, k11, i11, interfaceC11337h);
            }
        },
        WEAK_WRITE { // from class: com.google.common.cache.LocalCache.EntryFactory.7
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> InterfaceC11337h copyEntry(Segment<K, V> segment, InterfaceC11337h interfaceC11337h, InterfaceC11337h interfaceC11337h2) {
                InterfaceC11337h interfaceC11337hCopyEntry = super.copyEntry(segment, interfaceC11337h, interfaceC11337h2);
                copyWriteEntry(interfaceC11337h, interfaceC11337hCopyEntry);
                return interfaceC11337hCopyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> InterfaceC11337h newEntry(Segment<K, V> segment, K k11, int i11, @NullableDecl InterfaceC11337h interfaceC11337h) {
                return new C11319y(segment.keyReferenceQueue, k11, i11, interfaceC11337h);
            }
        },
        WEAK_ACCESS_WRITE { // from class: com.google.common.cache.LocalCache.EntryFactory.8
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> InterfaceC11337h copyEntry(Segment<K, V> segment, InterfaceC11337h interfaceC11337h, InterfaceC11337h interfaceC11337h2) {
                InterfaceC11337h interfaceC11337hCopyEntry = super.copyEntry(segment, interfaceC11337h, interfaceC11337h2);
                copyAccessEntry(interfaceC11337h, interfaceC11337hCopyEntry);
                copyWriteEntry(interfaceC11337h, interfaceC11337hCopyEntry);
                return interfaceC11337hCopyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> InterfaceC11337h newEntry(Segment<K, V> segment, K k11, int i11, @NullableDecl InterfaceC11337h interfaceC11337h) {
                return new C11316v(segment.keyReferenceQueue, k11, i11, interfaceC11337h);
            }
        };

        static final int ACCESS_MASK = 1;
        static final int WEAK_MASK = 4;
        static final int WRITE_MASK = 2;
        static final EntryFactory[] factories = {new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.1
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> InterfaceC11337h newEntry(Segment<K, V> segment, K k11, int i11, @NullableDecl InterfaceC11337h interfaceC11337h) {
                return new C11309o(k11, i11, interfaceC11337h);
            }
        }, new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.2
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> InterfaceC11337h copyEntry(Segment<K, V> segment, InterfaceC11337h interfaceC11337h, InterfaceC11337h interfaceC11337h2) {
                InterfaceC11337h interfaceC11337hCopyEntry = super.copyEntry(segment, interfaceC11337h, interfaceC11337h2);
                copyAccessEntry(interfaceC11337h, interfaceC11337hCopyEntry);
                return interfaceC11337hCopyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> InterfaceC11337h newEntry(Segment<K, V> segment, K k11, int i11, @NullableDecl InterfaceC11337h interfaceC11337h) {
                return new C11307m(k11, i11, interfaceC11337h);
            }
        }, new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.3
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> InterfaceC11337h copyEntry(Segment<K, V> segment, InterfaceC11337h interfaceC11337h, InterfaceC11337h interfaceC11337h2) {
                InterfaceC11337h interfaceC11337hCopyEntry = super.copyEntry(segment, interfaceC11337h, interfaceC11337h2);
                copyWriteEntry(interfaceC11337h, interfaceC11337hCopyEntry);
                return interfaceC11337hCopyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> InterfaceC11337h newEntry(Segment<K, V> segment, K k11, int i11, @NullableDecl InterfaceC11337h interfaceC11337h) {
                return new C11311q(k11, i11, interfaceC11337h);
            }
        }, new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.4
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> InterfaceC11337h copyEntry(Segment<K, V> segment, InterfaceC11337h interfaceC11337h, InterfaceC11337h interfaceC11337h2) {
                InterfaceC11337h interfaceC11337hCopyEntry = super.copyEntry(segment, interfaceC11337h, interfaceC11337h2);
                copyAccessEntry(interfaceC11337h, interfaceC11337hCopyEntry);
                copyWriteEntry(interfaceC11337h, interfaceC11337hCopyEntry);
                return interfaceC11337hCopyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> InterfaceC11337h newEntry(Segment<K, V> segment, K k11, int i11, @NullableDecl InterfaceC11337h interfaceC11337h) {
                return new C11308n(k11, i11, interfaceC11337h);
            }
        }, new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.5
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> InterfaceC11337h newEntry(Segment<K, V> segment, K k11, int i11, @NullableDecl InterfaceC11337h interfaceC11337h) {
                return new C11317w(segment.keyReferenceQueue, k11, i11, interfaceC11337h);
            }
        }, new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.6
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> InterfaceC11337h copyEntry(Segment<K, V> segment, InterfaceC11337h interfaceC11337h, InterfaceC11337h interfaceC11337h2) {
                InterfaceC11337h interfaceC11337hCopyEntry = super.copyEntry(segment, interfaceC11337h, interfaceC11337h2);
                copyAccessEntry(interfaceC11337h, interfaceC11337hCopyEntry);
                return interfaceC11337hCopyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> InterfaceC11337h newEntry(Segment<K, V> segment, K k11, int i11, @NullableDecl InterfaceC11337h interfaceC11337h) {
                return new C11315u(segment.keyReferenceQueue, k11, i11, interfaceC11337h);
            }
        }, new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.7
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> InterfaceC11337h copyEntry(Segment<K, V> segment, InterfaceC11337h interfaceC11337h, InterfaceC11337h interfaceC11337h2) {
                InterfaceC11337h interfaceC11337hCopyEntry = super.copyEntry(segment, interfaceC11337h, interfaceC11337h2);
                copyWriteEntry(interfaceC11337h, interfaceC11337hCopyEntry);
                return interfaceC11337hCopyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> InterfaceC11337h newEntry(Segment<K, V> segment, K k11, int i11, @NullableDecl InterfaceC11337h interfaceC11337h) {
                return new C11319y(segment.keyReferenceQueue, k11, i11, interfaceC11337h);
            }
        }, new EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.8
            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> InterfaceC11337h copyEntry(Segment<K, V> segment, InterfaceC11337h interfaceC11337h, InterfaceC11337h interfaceC11337h2) {
                InterfaceC11337h interfaceC11337hCopyEntry = super.copyEntry(segment, interfaceC11337h, interfaceC11337h2);
                copyAccessEntry(interfaceC11337h, interfaceC11337hCopyEntry);
                copyWriteEntry(interfaceC11337h, interfaceC11337hCopyEntry);
                return interfaceC11337hCopyEntry;
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            public <K, V> InterfaceC11337h newEntry(Segment<K, V> segment, K k11, int i11, @NullableDecl InterfaceC11337h interfaceC11337h) {
                return new C11316v(segment.keyReferenceQueue, k11, i11, interfaceC11337h);
            }
        }};

        static {
        }

        private EntryFactory() {
        }

        public static EntryFactory getFactory(Strength strength, boolean z11, boolean z12) {
            return factories[(strength == Strength.WEAK ? 4 : 0) | (z11 ? 1 : 0) | (z12 ? 2 : 0)];
        }

        public static EntryFactory valueOf(String str) {
            return (EntryFactory) Enum.valueOf(EntryFactory.class, str);
        }

        public static EntryFactory[] values() {
            return (EntryFactory[]) $VALUES.clone();
        }

        public <K, V> void copyAccessEntry(InterfaceC11337h interfaceC11337h, InterfaceC11337h interfaceC11337h2) {
            interfaceC11337h2.setAccessTime(interfaceC11337h.getAccessTime());
            LocalCache.m40686c(interfaceC11337h.getPreviousInAccessQueue(), interfaceC11337h2);
            LocalCache.m40686c(interfaceC11337h2, interfaceC11337h.getNextInAccessQueue());
            LocalCache.m40690x(interfaceC11337h);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public <K, V> InterfaceC11337h copyEntry(Segment<K, V> segment, InterfaceC11337h interfaceC11337h, InterfaceC11337h interfaceC11337h2) {
            return newEntry(segment, interfaceC11337h.getKey(), interfaceC11337h.getHash(), interfaceC11337h2);
        }

        public <K, V> void copyWriteEntry(InterfaceC11337h interfaceC11337h, InterfaceC11337h interfaceC11337h2) {
            interfaceC11337h2.setWriteTime(interfaceC11337h.getWriteTime());
            LocalCache.m40687d(interfaceC11337h.getPreviousInWriteQueue(), interfaceC11337h2);
            LocalCache.m40687d(interfaceC11337h2, interfaceC11337h.getNextInWriteQueue());
            LocalCache.m40691y(interfaceC11337h);
        }

        public abstract <K, V> InterfaceC11337h newEntry(Segment<K, V> segment, K k11, int i11, @NullableDecl InterfaceC11337h interfaceC11337h);

        public /* synthetic */ EntryFactory(C11291a c11291a) {
            this(str, i);
        }
    }

    /* loaded from: classes5.dex */
    public static final class LoadingSerializationProxy<K, V> extends ManualSerializationProxy<K, V> implements InterfaceC11335f, Serializable {
        private static final long serialVersionUID = 1;

        @NullableDecl
        transient InterfaceC11335f autoDelegate;

        public LoadingSerializationProxy(LocalCache localCache) {
            super(localCache);
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            this.autoDelegate = recreateCacheBuilder().m40651b(this.loader);
        }

        private Object readResolve() {
            return this.autoDelegate;
        }

        @Override // com.google.common.cache.InterfaceC11335f, com.google.common.base.InterfaceC11259g
        public final V apply(K k11) {
            return (V) this.autoDelegate.apply(k11);
        }

        @Override // com.google.common.cache.InterfaceC11335f
        public V get(K k11) throws ExecutionException {
            return (V) this.autoDelegate.get(k11);
        }

        @Override // com.google.common.cache.InterfaceC11335f
        public ImmutableMap<K, V> getAll(Iterable<? extends K> iterable) throws ExecutionException {
            return this.autoDelegate.getAll(iterable);
        }

        @Override // com.google.common.cache.InterfaceC11335f
        public V getUnchecked(K k11) {
            return (V) this.autoDelegate.getUnchecked(k11);
        }

        @Override // com.google.common.cache.InterfaceC11335f
        public void refresh(K k11) {
            this.autoDelegate.refresh(k11);
        }
    }

    /* loaded from: classes5.dex */
    public static class LocalLoadingCache<K, V> extends LocalManualCache<K, V> implements InterfaceC11335f {
        private static final long serialVersionUID = 1;

        public LocalLoadingCache(CacheBuilder cacheBuilder, CacheLoader cacheLoader) {
            super(new LocalCache(cacheBuilder, (CacheLoader) AbstractC11267o.m40615p(cacheLoader)), null);
        }

        @Override // com.google.common.cache.InterfaceC11335f, com.google.common.base.InterfaceC11259g
        public final V apply(K k11) {
            return getUnchecked(k11);
        }

        @Override // com.google.common.cache.InterfaceC11335f
        public V get(K k11) throws ExecutionException {
            return (V) this.localCache.m40717p(k11);
        }

        @Override // com.google.common.cache.InterfaceC11335f
        public ImmutableMap<K, V> getAll(Iterable<? extends K> iterable) throws ExecutionException {
            return this.localCache.m40713l(iterable);
        }

        @Override // com.google.common.cache.InterfaceC11335f
        public V getUnchecked(K k11) {
            try {
                return get(k11);
            } catch (ExecutionException e11) {
                throw new UncheckedExecutionException(e11.getCause());
            }
        }

        @Override // com.google.common.cache.InterfaceC11335f
        public void refresh(K k11) {
            this.localCache.m40697F(k11);
        }

        @Override // com.google.common.cache.LocalCache.LocalManualCache
        public Object writeReplace() {
            return new LoadingSerializationProxy(this.localCache);
        }
    }

    /* loaded from: classes5.dex */
    public static class LocalManualCache<K, V> implements InterfaceC11332c, Serializable {
        private static final long serialVersionUID = 1;
        final LocalCache localCache;

        /* renamed from: com.google.common.cache.LocalCache$LocalManualCache$a */
        public class C11286a extends CacheLoader {

            /* renamed from: a */
            public final /* synthetic */ Callable f35017a;

            public C11286a(LocalManualCache localManualCache, Callable callable) {
                this.f35017a = callable;
            }

            @Override // com.google.common.cache.CacheLoader
            public Object load(Object obj) {
                return this.f35017a.call();
            }
        }

        public /* synthetic */ LocalManualCache(LocalCache localCache, C11291a c11291a) {
            this(localCache);
        }

        @Override // com.google.common.cache.InterfaceC11332c
        public ConcurrentMap<K, V> asMap() {
            return this.localCache;
        }

        @Override // com.google.common.cache.InterfaceC11332c
        public void cleanUp() {
            this.localCache.m40706b();
        }

        @Override // com.google.common.cache.InterfaceC11332c
        public V get(K k11, Callable<? extends V> callable) throws ExecutionException {
            AbstractC11267o.m40615p(callable);
            return (V) this.localCache.m40712k(k11, new C11286a(this, callable));
        }

        @Override // com.google.common.cache.InterfaceC11332c
        public ImmutableMap<K, V> getAllPresent(Iterable<?> iterable) {
            return this.localCache.m40714m(iterable);
        }

        @Override // com.google.common.cache.InterfaceC11332c
        @NullableDecl
        public V getIfPresent(Object obj) {
            return (V) this.localCache.m40715n(obj);
        }

        @Override // com.google.common.cache.InterfaceC11332c
        public void invalidate(Object obj) {
            AbstractC11267o.m40615p(obj);
            this.localCache.remove(obj);
        }

        @Override // com.google.common.cache.InterfaceC11332c
        public void invalidateAll(Iterable<?> iterable) {
            this.localCache.m40719r(iterable);
        }

        @Override // com.google.common.cache.InterfaceC11332c
        public void put(K k11, V v11) {
            this.localCache.put(k11, v11);
        }

        @Override // com.google.common.cache.InterfaceC11332c
        public void putAll(Map<? extends K, ? extends V> map) {
            this.localCache.putAll(map);
        }

        @Override // com.google.common.cache.InterfaceC11332c
        public long size() {
            return this.localCache.m40722u();
        }

        @Override // com.google.common.cache.InterfaceC11332c
        public C11333d stats() {
            C11330a c11330a = new C11330a();
            c11330a.m40759g(this.localCache.f35012r);
            for (Segment segment : this.localCache.f34997c) {
                c11330a.m40759g(segment.statsCounter);
            }
            return c11330a.mo40680f();
        }

        public Object writeReplace() {
            return new ManualSerializationProxy(this.localCache);
        }

        public LocalManualCache(CacheBuilder cacheBuilder) {
            this(new LocalCache(cacheBuilder, null));
        }

        @Override // com.google.common.cache.InterfaceC11332c
        public void invalidateAll() throws Throwable {
            this.localCache.clear();
        }

        private LocalManualCache(LocalCache localCache) {
            this.localCache = localCache;
        }
    }

    /* loaded from: classes5.dex */
    public static class ManualSerializationProxy<K, V> extends AbstractC11334e implements Serializable {
        private static final long serialVersionUID = 1;
        final int concurrencyLevel;

        @NullableDecl
        transient InterfaceC11332c delegate;
        final long expireAfterAccessNanos;
        final long expireAfterWriteNanos;
        final Equivalence keyEquivalence;
        final Strength keyStrength;
        final CacheLoader loader;
        final long maxWeight;
        final InterfaceC11338i removalListener;

        @NullableDecl
        final AbstractC11273u ticker;
        final Equivalence valueEquivalence;
        final Strength valueStrength;
        final InterfaceC11339j weigher;

        public ManualSerializationProxy(LocalCache localCache) {
            this(localCache.f35001g, localCache.f35002h, localCache.f34999e, localCache.f35000f, localCache.f35006l, localCache.f35005k, localCache.f35003i, localCache.f35004j, localCache.f34998d, localCache.f35009o, localCache.f35010p, localCache.f35013s);
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            this.delegate = recreateCacheBuilder().m40650a();
        }

        private Object readResolve() {
            return this.delegate;
        }

        public CacheBuilder recreateCacheBuilder() {
            CacheBuilder cacheBuilderM40674z = CacheBuilder.m40644y().m40645A(this.keyStrength).m40646B(this.valueStrength).m40671v(this.keyEquivalence).m40648D(this.valueEquivalence).m40654e(this.concurrencyLevel).m40674z(this.removalListener);
            cacheBuilderM40674z.f34971a = false;
            long j11 = this.expireAfterWriteNanos;
            if (j11 > 0) {
                cacheBuilderM40674z.m40656g(j11, TimeUnit.NANOSECONDS);
            }
            long j12 = this.expireAfterAccessNanos;
            if (j12 > 0) {
                cacheBuilderM40674z.m40655f(j12, TimeUnit.NANOSECONDS);
            }
            InterfaceC11339j interfaceC11339j = this.weigher;
            if (interfaceC11339j != CacheBuilder.OneWeigher.INSTANCE) {
                cacheBuilderM40674z.m40649E(interfaceC11339j);
                long j13 = this.maxWeight;
                if (j13 != -1) {
                    cacheBuilderM40674z.m40673x(j13);
                }
            } else {
                long j14 = this.maxWeight;
                if (j14 != -1) {
                    cacheBuilderM40674z.m40672w(j14);
                }
            }
            AbstractC11273u abstractC11273u = this.ticker;
            if (abstractC11273u != null) {
                cacheBuilderM40674z.m40647C(abstractC11273u);
            }
            return cacheBuilderM40674z;
        }

        private ManualSerializationProxy(Strength strength, Strength strength2, Equivalence equivalence, Equivalence equivalence2, long j11, long j12, long j13, InterfaceC11339j interfaceC11339j, int i11, InterfaceC11338i interfaceC11338i, AbstractC11273u abstractC11273u, CacheLoader cacheLoader) {
            this.keyStrength = strength;
            this.valueStrength = strength2;
            this.keyEquivalence = equivalence;
            this.valueEquivalence = equivalence2;
            this.expireAfterWriteNanos = j11;
            this.expireAfterAccessNanos = j12;
            this.maxWeight = j13;
            this.weigher = interfaceC11339j;
            this.concurrencyLevel = i11;
            this.removalListener = interfaceC11338i;
            this.ticker = (abstractC11273u == AbstractC11273u.m40642b() || abstractC11273u == CacheBuilder.f34969t) ? null : abstractC11273u;
            this.loader = cacheLoader;
        }

        @Override // com.google.common.collect.AbstractC11635z
        public InterfaceC11332c delegate() {
            return this.delegate;
        }
    }

    /* loaded from: classes5.dex */
    public enum NullEntry implements InterfaceC11337h {
        INSTANCE;

        @Override // com.google.common.cache.InterfaceC11337h
        public long getAccessTime() {
            return 0L;
        }

        @Override // com.google.common.cache.InterfaceC11337h
        public int getHash() {
            return 0;
        }

        @Override // com.google.common.cache.InterfaceC11337h
        public Object getKey() {
            return null;
        }

        @Override // com.google.common.cache.InterfaceC11337h
        public InterfaceC11337h getNext() {
            return null;
        }

        @Override // com.google.common.cache.InterfaceC11337h
        public InterfaceC11337h getNextInAccessQueue() {
            return this;
        }

        @Override // com.google.common.cache.InterfaceC11337h
        public InterfaceC11337h getNextInWriteQueue() {
            return this;
        }

        @Override // com.google.common.cache.InterfaceC11337h
        public InterfaceC11337h getPreviousInAccessQueue() {
            return this;
        }

        @Override // com.google.common.cache.InterfaceC11337h
        public InterfaceC11337h getPreviousInWriteQueue() {
            return this;
        }

        @Override // com.google.common.cache.InterfaceC11337h
        public InterfaceC11313s getValueReference() {
            return null;
        }

        @Override // com.google.common.cache.InterfaceC11337h
        public long getWriteTime() {
            return 0L;
        }

        @Override // com.google.common.cache.InterfaceC11337h
        public void setAccessTime(long j11) {
        }

        @Override // com.google.common.cache.InterfaceC11337h
        public void setNextInAccessQueue(InterfaceC11337h interfaceC11337h) {
        }

        @Override // com.google.common.cache.InterfaceC11337h
        public void setNextInWriteQueue(InterfaceC11337h interfaceC11337h) {
        }

        @Override // com.google.common.cache.InterfaceC11337h
        public void setPreviousInAccessQueue(InterfaceC11337h interfaceC11337h) {
        }

        @Override // com.google.common.cache.InterfaceC11337h
        public void setPreviousInWriteQueue(InterfaceC11337h interfaceC11337h) {
        }

        @Override // com.google.common.cache.InterfaceC11337h
        public void setValueReference(InterfaceC11313s interfaceC11313s) {
        }

        @Override // com.google.common.cache.InterfaceC11337h
        public void setWriteTime(long j11) {
        }
    }

    /* loaded from: classes5.dex */
    public enum Strength {
        STRONG { // from class: com.google.common.cache.LocalCache.Strength.1
            @Override // com.google.common.cache.LocalCache.Strength
            public Equivalence defaultEquivalence() {
                return Equivalence.equals();
            }

            @Override // com.google.common.cache.LocalCache.Strength
            public <K, V> InterfaceC11313s referenceValue(Segment<K, V> segment, InterfaceC11337h interfaceC11337h, V v11, int i11) {
                return i11 == 1 ? new C11310p(v11) : new C11292a0(v11, i11);
            }
        },
        SOFT { // from class: com.google.common.cache.LocalCache.Strength.2
            @Override // com.google.common.cache.LocalCache.Strength
            public Equivalence defaultEquivalence() {
                return Equivalence.identity();
            }

            @Override // com.google.common.cache.LocalCache.Strength
            public <K, V> InterfaceC11313s referenceValue(Segment<K, V> segment, InterfaceC11337h interfaceC11337h, V v11, int i11) {
                return i11 == 1 ? new C11306l(segment.valueReferenceQueue, v11, interfaceC11337h) : new C11320z(segment.valueReferenceQueue, v11, interfaceC11337h, i11);
            }
        },
        WEAK { // from class: com.google.common.cache.LocalCache.Strength.3
            @Override // com.google.common.cache.LocalCache.Strength
            public Equivalence defaultEquivalence() {
                return Equivalence.identity();
            }

            @Override // com.google.common.cache.LocalCache.Strength
            public <K, V> InterfaceC11313s referenceValue(Segment<K, V> segment, InterfaceC11337h interfaceC11337h, V v11, int i11) {
                return i11 == 1 ? new C11318x(segment.valueReferenceQueue, v11, interfaceC11337h) : new C11294b0(segment.valueReferenceQueue, v11, interfaceC11337h, i11);
            }
        };

        public abstract Equivalence defaultEquivalence();

        public abstract <K, V> InterfaceC11313s referenceValue(Segment<K, V> segment, InterfaceC11337h interfaceC11337h, V v11, int i11);

        /* synthetic */ Strength(C11291a c11291a) {
            this();
        }
    }

    /* renamed from: com.google.common.cache.LocalCache$a */
    /* loaded from: classes5.dex */
    public class C11291a implements InterfaceC11313s {
        @Override // com.google.common.cache.LocalCache.InterfaceC11313s
        /* renamed from: a */
        public InterfaceC11337h mo40725a() {
            return null;
        }

        @Override // com.google.common.cache.LocalCache.InterfaceC11313s
        /* renamed from: b */
        public void mo40726b(Object obj) {
        }

        @Override // com.google.common.cache.LocalCache.InterfaceC11313s
        /* renamed from: c */
        public int mo40727c() {
            return 0;
        }

        @Override // com.google.common.cache.LocalCache.InterfaceC11313s
        /* renamed from: d */
        public InterfaceC11313s mo40728d(ReferenceQueue referenceQueue, Object obj, InterfaceC11337h interfaceC11337h) {
            return this;
        }

        @Override // com.google.common.cache.LocalCache.InterfaceC11313s
        /* renamed from: e */
        public Object mo40729e() {
            return null;
        }

        @Override // com.google.common.cache.LocalCache.InterfaceC11313s
        public Object get() {
            return null;
        }

        @Override // com.google.common.cache.LocalCache.InterfaceC11313s
        public boolean isActive() {
            return false;
        }

        @Override // com.google.common.cache.LocalCache.InterfaceC11313s
        /* renamed from: p */
        public boolean mo40730p() {
            return false;
        }
    }

    /* renamed from: com.google.common.cache.LocalCache$a0 */
    /* loaded from: classes5.dex */
    public static final class C11292a0 extends C11310p {

        /* renamed from: b */
        public final int f35023b;

        public C11292a0(Object obj, int i11) {
            super(obj);
            this.f35023b = i11;
        }

        @Override // com.google.common.cache.LocalCache.C11310p, com.google.common.cache.LocalCache.InterfaceC11313s
        /* renamed from: c */
        public int mo40727c() {
            return this.f35023b;
        }
    }

    /* renamed from: com.google.common.cache.LocalCache$b */
    /* loaded from: classes5.dex */
    public class C11293b extends AbstractQueue {
        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return ImmutableSet.m40965of().iterator();
        }

        @Override // java.util.Queue
        public boolean offer(Object obj) {
            return true;
        }

        @Override // java.util.Queue
        public Object peek() {
            return null;
        }

        @Override // java.util.Queue
        public Object poll() {
            return null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return 0;
        }
    }

    /* renamed from: com.google.common.cache.LocalCache$b0 */
    /* loaded from: classes5.dex */
    public static final class C11294b0 extends C11318x {

        /* renamed from: b */
        public final int f35024b;

        public C11294b0(ReferenceQueue referenceQueue, Object obj, InterfaceC11337h interfaceC11337h, int i11) {
            super(referenceQueue, obj, interfaceC11337h);
            this.f35024b = i11;
        }

        @Override // com.google.common.cache.LocalCache.C11318x, com.google.common.cache.LocalCache.InterfaceC11313s
        /* renamed from: c */
        public int mo40727c() {
            return this.f35024b;
        }

        @Override // com.google.common.cache.LocalCache.C11318x, com.google.common.cache.LocalCache.InterfaceC11313s
        /* renamed from: d */
        public InterfaceC11313s mo40728d(ReferenceQueue referenceQueue, Object obj, InterfaceC11337h interfaceC11337h) {
            return new C11294b0(referenceQueue, obj, interfaceC11337h, this.f35024b);
        }
    }

    /* renamed from: com.google.common.cache.LocalCache$c */
    /* loaded from: classes5.dex */
    public abstract class AbstractC11295c extends AbstractSet {
        public AbstractC11295c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() throws Throwable {
            LocalCache.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return LocalCache.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LocalCache.this.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public Object[] toArray() {
            return LocalCache.m40683J(this).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public Object[] toArray(Object[] objArr) {
            return LocalCache.m40683J(this).toArray(objArr);
        }
    }

    /* renamed from: com.google.common.cache.LocalCache$c0 */
    /* loaded from: classes5.dex */
    public static final class C11296c0 extends AbstractQueue {

        /* renamed from: a */
        public final InterfaceC11337h f35026a = new a(this);

        /* renamed from: com.google.common.cache.LocalCache$c0$a */
        public class a extends AbstractC11297d {

            /* renamed from: a */
            public InterfaceC11337h f35027a = this;

            /* renamed from: b */
            public InterfaceC11337h f35028b = this;

            public a(C11296c0 c11296c0) {
            }

            @Override // com.google.common.cache.LocalCache.AbstractC11297d, com.google.common.cache.InterfaceC11337h
            public InterfaceC11337h getNextInWriteQueue() {
                return this.f35027a;
            }

            @Override // com.google.common.cache.LocalCache.AbstractC11297d, com.google.common.cache.InterfaceC11337h
            public InterfaceC11337h getPreviousInWriteQueue() {
                return this.f35028b;
            }

            @Override // com.google.common.cache.LocalCache.AbstractC11297d, com.google.common.cache.InterfaceC11337h
            public long getWriteTime() {
                return LongCompanionObject.MAX_VALUE;
            }

            @Override // com.google.common.cache.LocalCache.AbstractC11297d, com.google.common.cache.InterfaceC11337h
            public void setNextInWriteQueue(InterfaceC11337h interfaceC11337h) {
                this.f35027a = interfaceC11337h;
            }

            @Override // com.google.common.cache.LocalCache.AbstractC11297d, com.google.common.cache.InterfaceC11337h
            public void setPreviousInWriteQueue(InterfaceC11337h interfaceC11337h) {
                this.f35028b = interfaceC11337h;
            }

            @Override // com.google.common.cache.LocalCache.AbstractC11297d, com.google.common.cache.InterfaceC11337h
            public void setWriteTime(long j11) {
            }
        }

        /* renamed from: com.google.common.cache.LocalCache$c0$b */
        public class b extends AbstractC11597g {
            public b(InterfaceC11337h interfaceC11337h) {
                super(interfaceC11337h);
            }

            @Override // com.google.common.collect.AbstractC11597g
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public InterfaceC11337h mo40734a(InterfaceC11337h interfaceC11337h) {
                InterfaceC11337h nextInWriteQueue = interfaceC11337h.getNextInWriteQueue();
                if (nextInWriteQueue == C11296c0.this.f35026a) {
                    return null;
                }
                return nextInWriteQueue;
            }
        }

        @Override // java.util.Queue
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public boolean offer(InterfaceC11337h interfaceC11337h) {
            LocalCache.m40687d(interfaceC11337h.getPreviousInWriteQueue(), interfaceC11337h.getNextInWriteQueue());
            LocalCache.m40687d(this.f35026a.getPreviousInWriteQueue(), interfaceC11337h);
            LocalCache.m40687d(interfaceC11337h, this.f35026a);
            return true;
        }

        @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
        public void clear() {
            InterfaceC11337h nextInWriteQueue = this.f35026a.getNextInWriteQueue();
            while (true) {
                InterfaceC11337h interfaceC11337h = this.f35026a;
                if (nextInWriteQueue == interfaceC11337h) {
                    interfaceC11337h.setNextInWriteQueue(interfaceC11337h);
                    InterfaceC11337h interfaceC11337h2 = this.f35026a;
                    interfaceC11337h2.setPreviousInWriteQueue(interfaceC11337h2);
                    return;
                } else {
                    InterfaceC11337h nextInWriteQueue2 = nextInWriteQueue.getNextInWriteQueue();
                    LocalCache.m40691y(nextInWriteQueue);
                    nextInWriteQueue = nextInWriteQueue2;
                }
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return ((InterfaceC11337h) obj).getNextInWriteQueue() != NullEntry.INSTANCE;
        }

        @Override // java.util.Queue
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public InterfaceC11337h peek() {
            InterfaceC11337h nextInWriteQueue = this.f35026a.getNextInWriteQueue();
            if (nextInWriteQueue == this.f35026a) {
                return null;
            }
            return nextInWriteQueue;
        }

        @Override // java.util.Queue
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public InterfaceC11337h poll() {
            InterfaceC11337h nextInWriteQueue = this.f35026a.getNextInWriteQueue();
            if (nextInWriteQueue == this.f35026a) {
                return null;
            }
            remove(nextInWriteQueue);
            return nextInWriteQueue;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return this.f35026a.getNextInWriteQueue() == this.f35026a;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return new b(peek());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            InterfaceC11337h interfaceC11337h = (InterfaceC11337h) obj;
            InterfaceC11337h previousInWriteQueue = interfaceC11337h.getPreviousInWriteQueue();
            InterfaceC11337h nextInWriteQueue = interfaceC11337h.getNextInWriteQueue();
            LocalCache.m40687d(previousInWriteQueue, nextInWriteQueue);
            LocalCache.m40691y(interfaceC11337h);
            return nextInWriteQueue != NullEntry.INSTANCE;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            int i11 = 0;
            for (InterfaceC11337h nextInWriteQueue = this.f35026a.getNextInWriteQueue(); nextInWriteQueue != this.f35026a; nextInWriteQueue = nextInWriteQueue.getNextInWriteQueue()) {
                i11++;
            }
            return i11;
        }
    }

    /* renamed from: com.google.common.cache.LocalCache$d */
    /* loaded from: classes5.dex */
    public static abstract class AbstractC11297d implements InterfaceC11337h {
        @Override // com.google.common.cache.InterfaceC11337h
        public long getAccessTime() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.InterfaceC11337h
        public int getHash() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.InterfaceC11337h
        public Object getKey() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.InterfaceC11337h
        public InterfaceC11337h getNext() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.InterfaceC11337h
        public InterfaceC11337h getNextInAccessQueue() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.InterfaceC11337h
        public InterfaceC11337h getNextInWriteQueue() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.InterfaceC11337h
        public InterfaceC11337h getPreviousInAccessQueue() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.InterfaceC11337h
        public InterfaceC11337h getPreviousInWriteQueue() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.InterfaceC11337h
        public InterfaceC11313s getValueReference() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.InterfaceC11337h
        public long getWriteTime() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.InterfaceC11337h
        public void setAccessTime(long j11) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.InterfaceC11337h
        public void setNextInAccessQueue(InterfaceC11337h interfaceC11337h) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.InterfaceC11337h
        public void setNextInWriteQueue(InterfaceC11337h interfaceC11337h) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.InterfaceC11337h
        public void setPreviousInAccessQueue(InterfaceC11337h interfaceC11337h) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.InterfaceC11337h
        public void setPreviousInWriteQueue(InterfaceC11337h interfaceC11337h) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.InterfaceC11337h
        public void setValueReference(InterfaceC11313s interfaceC11313s) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.InterfaceC11337h
        public void setWriteTime(long j11) {
            throw new UnsupportedOperationException();
        }
    }

    /* renamed from: com.google.common.cache.LocalCache$d0 */
    /* loaded from: classes5.dex */
    public final class C11298d0 implements Map.Entry {

        /* renamed from: a */
        public final Object f35030a;

        /* renamed from: b */
        public Object f35031b;

        public C11298d0(Object obj, Object obj2) {
            this.f35030a = obj;
            this.f35031b = obj2;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                if (this.f35030a.equals(entry.getKey()) && this.f35031b.equals(entry.getValue())) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.f35030a;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f35031b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.f35030a.hashCode() ^ this.f35031b.hashCode();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            Object objPut = LocalCache.this.put(this.f35030a, obj);
            this.f35031b = obj;
            return objPut;
        }

        public String toString() {
            String strValueOf = String.valueOf(getKey());
            String strValueOf2 = String.valueOf(getValue());
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 1 + strValueOf2.length());
            sb2.append(strValueOf);
            sb2.append("=");
            sb2.append(strValueOf2);
            return sb2.toString();
        }
    }

    /* renamed from: com.google.common.cache.LocalCache$e */
    /* loaded from: classes5.dex */
    public static final class C11299e extends AbstractQueue {

        /* renamed from: a */
        public final InterfaceC11337h f35033a = new a(this);

        /* renamed from: com.google.common.cache.LocalCache$e$a */
        public class a extends AbstractC11297d {

            /* renamed from: a */
            public InterfaceC11337h f35034a = this;

            /* renamed from: b */
            public InterfaceC11337h f35035b = this;

            public a(C11299e c11299e) {
            }

            @Override // com.google.common.cache.LocalCache.AbstractC11297d, com.google.common.cache.InterfaceC11337h
            public long getAccessTime() {
                return LongCompanionObject.MAX_VALUE;
            }

            @Override // com.google.common.cache.LocalCache.AbstractC11297d, com.google.common.cache.InterfaceC11337h
            public InterfaceC11337h getNextInAccessQueue() {
                return this.f35034a;
            }

            @Override // com.google.common.cache.LocalCache.AbstractC11297d, com.google.common.cache.InterfaceC11337h
            public InterfaceC11337h getPreviousInAccessQueue() {
                return this.f35035b;
            }

            @Override // com.google.common.cache.LocalCache.AbstractC11297d, com.google.common.cache.InterfaceC11337h
            public void setAccessTime(long j11) {
            }

            @Override // com.google.common.cache.LocalCache.AbstractC11297d, com.google.common.cache.InterfaceC11337h
            public void setNextInAccessQueue(InterfaceC11337h interfaceC11337h) {
                this.f35034a = interfaceC11337h;
            }

            @Override // com.google.common.cache.LocalCache.AbstractC11297d, com.google.common.cache.InterfaceC11337h
            public void setPreviousInAccessQueue(InterfaceC11337h interfaceC11337h) {
                this.f35035b = interfaceC11337h;
            }
        }

        /* renamed from: com.google.common.cache.LocalCache$e$b */
        public class b extends AbstractC11597g {
            public b(InterfaceC11337h interfaceC11337h) {
                super(interfaceC11337h);
            }

            @Override // com.google.common.collect.AbstractC11597g
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public InterfaceC11337h mo40734a(InterfaceC11337h interfaceC11337h) {
                InterfaceC11337h nextInAccessQueue = interfaceC11337h.getNextInAccessQueue();
                if (nextInAccessQueue == C11299e.this.f35033a) {
                    return null;
                }
                return nextInAccessQueue;
            }
        }

        @Override // java.util.Queue
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public boolean offer(InterfaceC11337h interfaceC11337h) {
            LocalCache.m40686c(interfaceC11337h.getPreviousInAccessQueue(), interfaceC11337h.getNextInAccessQueue());
            LocalCache.m40686c(this.f35033a.getPreviousInAccessQueue(), interfaceC11337h);
            LocalCache.m40686c(interfaceC11337h, this.f35033a);
            return true;
        }

        @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
        public void clear() {
            InterfaceC11337h nextInAccessQueue = this.f35033a.getNextInAccessQueue();
            while (true) {
                InterfaceC11337h interfaceC11337h = this.f35033a;
                if (nextInAccessQueue == interfaceC11337h) {
                    interfaceC11337h.setNextInAccessQueue(interfaceC11337h);
                    InterfaceC11337h interfaceC11337h2 = this.f35033a;
                    interfaceC11337h2.setPreviousInAccessQueue(interfaceC11337h2);
                    return;
                } else {
                    InterfaceC11337h nextInAccessQueue2 = nextInAccessQueue.getNextInAccessQueue();
                    LocalCache.m40690x(nextInAccessQueue);
                    nextInAccessQueue = nextInAccessQueue2;
                }
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return ((InterfaceC11337h) obj).getNextInAccessQueue() != NullEntry.INSTANCE;
        }

        @Override // java.util.Queue
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public InterfaceC11337h peek() {
            InterfaceC11337h nextInAccessQueue = this.f35033a.getNextInAccessQueue();
            if (nextInAccessQueue == this.f35033a) {
                return null;
            }
            return nextInAccessQueue;
        }

        @Override // java.util.Queue
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public InterfaceC11337h poll() {
            InterfaceC11337h nextInAccessQueue = this.f35033a.getNextInAccessQueue();
            if (nextInAccessQueue == this.f35033a) {
                return null;
            }
            remove(nextInAccessQueue);
            return nextInAccessQueue;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return this.f35033a.getNextInAccessQueue() == this.f35033a;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return new b(peek());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            InterfaceC11337h interfaceC11337h = (InterfaceC11337h) obj;
            InterfaceC11337h previousInAccessQueue = interfaceC11337h.getPreviousInAccessQueue();
            InterfaceC11337h nextInAccessQueue = interfaceC11337h.getNextInAccessQueue();
            LocalCache.m40686c(previousInAccessQueue, nextInAccessQueue);
            LocalCache.m40690x(interfaceC11337h);
            return nextInAccessQueue != NullEntry.INSTANCE;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            int i11 = 0;
            for (InterfaceC11337h nextInAccessQueue = this.f35033a.getNextInAccessQueue(); nextInAccessQueue != this.f35033a; nextInAccessQueue = nextInAccessQueue.getNextInAccessQueue()) {
                i11++;
            }
            return i11;
        }
    }

    /* renamed from: com.google.common.cache.LocalCache$f */
    /* loaded from: classes5.dex */
    public final class C11300f extends AbstractC11302h {
        public C11300f(LocalCache localCache) {
            super();
        }

        @Override // java.util.Iterator
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            return m40743c();
        }
    }

    /* renamed from: com.google.common.cache.LocalCache$g */
    /* loaded from: classes5.dex */
    public final class C11301g extends AbstractC11295c {
        public C11301g() {
            super();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry;
            Object key;
            Object obj2;
            return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && (obj2 = LocalCache.this.get(key)) != null && LocalCache.this.f35000f.equivalent(entry.getValue(), obj2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new C11300f(LocalCache.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry;
            Object key;
            return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && LocalCache.this.remove(key, entry.getValue());
        }
    }

    /* renamed from: com.google.common.cache.LocalCache$h */
    /* loaded from: classes5.dex */
    public abstract class AbstractC11302h implements Iterator {

        /* renamed from: a */
        public int f35038a;

        /* renamed from: b */
        public int f35039b = -1;

        /* renamed from: c */
        public Segment f35040c;

        /* renamed from: d */
        public AtomicReferenceArray f35041d;

        /* renamed from: e */
        public InterfaceC11337h f35042e;

        /* renamed from: f */
        public C11298d0 f35043f;

        /* renamed from: g */
        public C11298d0 f35044g;

        public AbstractC11302h() {
            this.f35038a = LocalCache.this.f34997c.length - 1;
            m40741a();
        }

        /* renamed from: a */
        public final void m40741a() {
            this.f35043f = null;
            if (m40744d() || m40745e()) {
                return;
            }
            while (true) {
                int i11 = this.f35038a;
                if (i11 < 0) {
                    return;
                }
                Segment[] segmentArr = LocalCache.this.f34997c;
                this.f35038a = i11 - 1;
                Segment segment = segmentArr[i11];
                this.f35040c = segment;
                if (segment.count != 0) {
                    this.f35041d = this.f35040c.table;
                    this.f35039b = r0.length() - 1;
                    if (m40745e()) {
                        return;
                    }
                }
            }
        }

        /* renamed from: b */
        public boolean m40742b(InterfaceC11337h interfaceC11337h) {
            try {
                long jMo40643a = LocalCache.this.f35010p.mo40643a();
                Object key = interfaceC11337h.getKey();
                Object objM40716o = LocalCache.this.m40716o(interfaceC11337h, jMo40643a);
                if (objM40716o == null) {
                    this.f35040c.postReadCleanup();
                    return false;
                }
                this.f35043f = LocalCache.this.new C11298d0(key, objM40716o);
                this.f35040c.postReadCleanup();
                return true;
            } catch (Throwable th2) {
                this.f35040c.postReadCleanup();
                throw th2;
            }
        }

        /* renamed from: c */
        public C11298d0 m40743c() {
            C11298d0 c11298d0 = this.f35043f;
            if (c11298d0 == null) {
                throw new NoSuchElementException();
            }
            this.f35044g = c11298d0;
            m40741a();
            return this.f35044g;
        }

        /* renamed from: d */
        public boolean m40744d() {
            InterfaceC11337h interfaceC11337h = this.f35042e;
            if (interfaceC11337h == null) {
                return false;
            }
            while (true) {
                this.f35042e = interfaceC11337h.getNext();
                InterfaceC11337h interfaceC11337h2 = this.f35042e;
                if (interfaceC11337h2 == null) {
                    return false;
                }
                if (m40742b(interfaceC11337h2)) {
                    return true;
                }
                interfaceC11337h = this.f35042e;
            }
        }

        /* renamed from: e */
        public boolean m40745e() {
            while (true) {
                int i11 = this.f35039b;
                if (i11 < 0) {
                    return false;
                }
                AtomicReferenceArray atomicReferenceArray = this.f35041d;
                this.f35039b = i11 - 1;
                InterfaceC11337h interfaceC11337h = (InterfaceC11337h) atomicReferenceArray.get(i11);
                this.f35042e = interfaceC11337h;
                if (interfaceC11337h != null && (m40742b(interfaceC11337h) || m40744d())) {
                    return true;
                }
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f35043f != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            AbstractC11267o.m40620u(this.f35044g != null);
            LocalCache.this.remove(this.f35044g.getKey());
            this.f35044g = null;
        }
    }

    /* renamed from: com.google.common.cache.LocalCache$i */
    /* loaded from: classes5.dex */
    public final class C11303i extends AbstractC11302h {
        public C11303i(LocalCache localCache) {
            super();
        }

        @Override // java.util.Iterator
        public Object next() {
            return m40743c().getKey();
        }
    }

    /* renamed from: com.google.common.cache.LocalCache$j */
    /* loaded from: classes5.dex */
    public final class C11304j extends AbstractC11295c {
        public C11304j() {
            super();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return LocalCache.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new C11303i(LocalCache.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return LocalCache.this.remove(obj) != null;
        }
    }

    /* renamed from: com.google.common.cache.LocalCache$k */
    /* loaded from: classes5.dex */
    public static class C11305k implements InterfaceC11313s {

        /* renamed from: a */
        public volatile InterfaceC11313s f35047a;

        /* renamed from: b */
        public final C11775u f35048b;

        /* renamed from: c */
        public final C11269q f35049c;

        /* renamed from: com.google.common.cache.LocalCache$k$a */
        public class a implements InterfaceC11259g {
            public a() {
            }

            @Override // com.google.common.base.InterfaceC11259g
            public Object apply(Object obj) {
                C11305k.this.m40750j(obj);
                return obj;
            }
        }

        public C11305k() {
            this(LocalCache.m40684K());
        }

        @Override // com.google.common.cache.LocalCache.InterfaceC11313s
        /* renamed from: a */
        public InterfaceC11337h mo40725a() {
            return null;
        }

        @Override // com.google.common.cache.LocalCache.InterfaceC11313s
        /* renamed from: b */
        public void mo40726b(Object obj) {
            if (obj != null) {
                m40750j(obj);
            } else {
                this.f35047a = LocalCache.m40684K();
            }
        }

        @Override // com.google.common.cache.LocalCache.InterfaceC11313s
        /* renamed from: c */
        public int mo40727c() {
            return this.f35047a.mo40727c();
        }

        @Override // com.google.common.cache.LocalCache.InterfaceC11313s
        /* renamed from: d */
        public InterfaceC11313s mo40728d(ReferenceQueue referenceQueue, Object obj, InterfaceC11337h interfaceC11337h) {
            return this;
        }

        @Override // com.google.common.cache.LocalCache.InterfaceC11313s
        /* renamed from: e */
        public Object mo40729e() {
            return AbstractC11777w.m41931a(this.f35048b);
        }

        /* renamed from: f */
        public long m40746f() {
            return this.f35049c.m40629e(TimeUnit.NANOSECONDS);
        }

        /* renamed from: g */
        public final InterfaceFutureC11769o m40747g(Throwable th2) {
            return AbstractC11764j.m41914c(th2);
        }

        @Override // com.google.common.cache.LocalCache.InterfaceC11313s
        public Object get() {
            return this.f35047a.get();
        }

        /* renamed from: h */
        public InterfaceC11313s m40748h() {
            return this.f35047a;
        }

        /* renamed from: i */
        public InterfaceFutureC11769o m40749i(Object obj, CacheLoader cacheLoader) {
            try {
                this.f35049c.m40631g();
                Object obj2 = this.f35047a.get();
                if (obj2 == null) {
                    Object objLoad = cacheLoader.load(obj);
                    return m40750j(objLoad) ? this.f35048b : AbstractC11764j.m41915d(objLoad);
                }
                InterfaceFutureC11769o interfaceFutureC11769oReload = cacheLoader.reload(obj, obj2);
                return interfaceFutureC11769oReload == null ? AbstractC11764j.m41915d(null) : AbstractC11764j.m41916e(interfaceFutureC11769oReload, new a(), AbstractC11771q.m41925a());
            } catch (Throwable th2) {
                InterfaceFutureC11769o interfaceFutureC11769oM40747g = m40751k(th2) ? this.f35048b : m40747g(th2);
                if (th2 instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                return interfaceFutureC11769oM40747g;
            }
        }

        @Override // com.google.common.cache.LocalCache.InterfaceC11313s
        public boolean isActive() {
            return this.f35047a.isActive();
        }

        /* renamed from: j */
        public boolean m40750j(Object obj) {
            return this.f35048b.mo41868D(obj);
        }

        /* renamed from: k */
        public boolean m40751k(Throwable th2) {
            return this.f35048b.mo41869E(th2);
        }

        @Override // com.google.common.cache.LocalCache.InterfaceC11313s
        /* renamed from: p */
        public boolean mo40730p() {
            return true;
        }

        public C11305k(InterfaceC11313s interfaceC11313s) {
            this.f35048b = C11775u.m41930H();
            this.f35049c = C11269q.m40628d();
            this.f35047a = interfaceC11313s;
        }
    }

    /* renamed from: com.google.common.cache.LocalCache$l */
    /* loaded from: classes5.dex */
    public static class C11306l extends SoftReference implements InterfaceC11313s {

        /* renamed from: a */
        public final InterfaceC11337h f35051a;

        public C11306l(ReferenceQueue referenceQueue, Object obj, InterfaceC11337h interfaceC11337h) {
            super(obj, referenceQueue);
            this.f35051a = interfaceC11337h;
        }

        @Override // com.google.common.cache.LocalCache.InterfaceC11313s
        /* renamed from: a */
        public InterfaceC11337h mo40725a() {
            return this.f35051a;
        }

        @Override // com.google.common.cache.LocalCache.InterfaceC11313s
        /* renamed from: b */
        public void mo40726b(Object obj) {
        }

        @Override // com.google.common.cache.LocalCache.InterfaceC11313s
        /* renamed from: c */
        public int mo40727c() {
            return 1;
        }

        @Override // com.google.common.cache.LocalCache.InterfaceC11313s
        /* renamed from: d */
        public InterfaceC11313s mo40728d(ReferenceQueue referenceQueue, Object obj, InterfaceC11337h interfaceC11337h) {
            return new C11306l(referenceQueue, obj, interfaceC11337h);
        }

        @Override // com.google.common.cache.LocalCache.InterfaceC11313s
        /* renamed from: e */
        public Object mo40729e() {
            return get();
        }

        @Override // com.google.common.cache.LocalCache.InterfaceC11313s
        public boolean isActive() {
            return true;
        }

        @Override // com.google.common.cache.LocalCache.InterfaceC11313s
        /* renamed from: p */
        public boolean mo40730p() {
            return false;
        }
    }

    /* renamed from: com.google.common.cache.LocalCache$m */
    /* loaded from: classes5.dex */
    public static final class C11307m extends C11309o {

        /* renamed from: e */
        public volatile long f35052e;

        /* renamed from: f */
        public InterfaceC11337h f35053f;

        /* renamed from: g */
        public InterfaceC11337h f35054g;

        public C11307m(Object obj, int i11, InterfaceC11337h interfaceC11337h) {
            super(obj, i11, interfaceC11337h);
            this.f35052e = LongCompanionObject.MAX_VALUE;
            this.f35053f = LocalCache.m40689w();
            this.f35054g = LocalCache.m40689w();
        }

        @Override // com.google.common.cache.LocalCache.AbstractC11297d, com.google.common.cache.InterfaceC11337h
        public long getAccessTime() {
            return this.f35052e;
        }

        @Override // com.google.common.cache.LocalCache.AbstractC11297d, com.google.common.cache.InterfaceC11337h
        public InterfaceC11337h getNextInAccessQueue() {
            return this.f35053f;
        }

        @Override // com.google.common.cache.LocalCache.AbstractC11297d, com.google.common.cache.InterfaceC11337h
        public InterfaceC11337h getPreviousInAccessQueue() {
            return this.f35054g;
        }

        @Override // com.google.common.cache.LocalCache.AbstractC11297d, com.google.common.cache.InterfaceC11337h
        public void setAccessTime(long j11) {
            this.f35052e = j11;
        }

        @Override // com.google.common.cache.LocalCache.AbstractC11297d, com.google.common.cache.InterfaceC11337h
        public void setNextInAccessQueue(InterfaceC11337h interfaceC11337h) {
            this.f35053f = interfaceC11337h;
        }

        @Override // com.google.common.cache.LocalCache.AbstractC11297d, com.google.common.cache.InterfaceC11337h
        public void setPreviousInAccessQueue(InterfaceC11337h interfaceC11337h) {
            this.f35054g = interfaceC11337h;
        }
    }

    /* renamed from: com.google.common.cache.LocalCache$n */
    /* loaded from: classes5.dex */
    public static final class C11308n extends C11309o {

        /* renamed from: e */
        public volatile long f35055e;

        /* renamed from: f */
        public InterfaceC11337h f35056f;

        /* renamed from: g */
        public InterfaceC11337h f35057g;

        /* renamed from: h */
        public volatile long f35058h;

        /* renamed from: i */
        public InterfaceC11337h f35059i;

        /* renamed from: j */
        public InterfaceC11337h f35060j;

        public C11308n(Object obj, int i11, InterfaceC11337h interfaceC11337h) {
            super(obj, i11, interfaceC11337h);
            this.f35055e = LongCompanionObject.MAX_VALUE;
            this.f35056f = LocalCache.m40689w();
            this.f35057g = LocalCache.m40689w();
            this.f35058h = LongCompanionObject.MAX_VALUE;
            this.f35059i = LocalCache.m40689w();
            this.f35060j = LocalCache.m40689w();
        }

        @Override // com.google.common.cache.LocalCache.AbstractC11297d, com.google.common.cache.InterfaceC11337h
        public long getAccessTime() {
            return this.f35055e;
        }

        @Override // com.google.common.cache.LocalCache.AbstractC11297d, com.google.common.cache.InterfaceC11337h
        public InterfaceC11337h getNextInAccessQueue() {
            return this.f35056f;
        }

        @Override // com.google.common.cache.LocalCache.AbstractC11297d, com.google.common.cache.InterfaceC11337h
        public InterfaceC11337h getNextInWriteQueue() {
            return this.f35059i;
        }

        @Override // com.google.common.cache.LocalCache.AbstractC11297d, com.google.common.cache.InterfaceC11337h
        public InterfaceC11337h getPreviousInAccessQueue() {
            return this.f35057g;
        }

        @Override // com.google.common.cache.LocalCache.AbstractC11297d, com.google.common.cache.InterfaceC11337h
        public InterfaceC11337h getPreviousInWriteQueue() {
            return this.f35060j;
        }

        @Override // com.google.common.cache.LocalCache.AbstractC11297d, com.google.common.cache.InterfaceC11337h
        public long getWriteTime() {
            return this.f35058h;
        }

        @Override // com.google.common.cache.LocalCache.AbstractC11297d, com.google.common.cache.InterfaceC11337h
        public void setAccessTime(long j11) {
            this.f35055e = j11;
        }

        @Override // com.google.common.cache.LocalCache.AbstractC11297d, com.google.common.cache.InterfaceC11337h
        public void setNextInAccessQueue(InterfaceC11337h interfaceC11337h) {
            this.f35056f = interfaceC11337h;
        }

        @Override // com.google.common.cache.LocalCache.AbstractC11297d, com.google.common.cache.InterfaceC11337h
        public void setNextInWriteQueue(InterfaceC11337h interfaceC11337h) {
            this.f35059i = interfaceC11337h;
        }

        @Override // com.google.common.cache.LocalCache.AbstractC11297d, com.google.common.cache.InterfaceC11337h
        public void setPreviousInAccessQueue(InterfaceC11337h interfaceC11337h) {
            this.f35057g = interfaceC11337h;
        }

        @Override // com.google.common.cache.LocalCache.AbstractC11297d, com.google.common.cache.InterfaceC11337h
        public void setPreviousInWriteQueue(InterfaceC11337h interfaceC11337h) {
            this.f35060j = interfaceC11337h;
        }

        @Override // com.google.common.cache.LocalCache.AbstractC11297d, com.google.common.cache.InterfaceC11337h
        public void setWriteTime(long j11) {
            this.f35058h = j11;
        }
    }

    /* renamed from: com.google.common.cache.LocalCache$o */
    /* loaded from: classes5.dex */
    public static class C11309o extends AbstractC11297d {

        /* renamed from: a */
        public final Object f35061a;

        /* renamed from: b */
        public final int f35062b;

        /* renamed from: c */
        public final InterfaceC11337h f35063c;

        /* renamed from: d */
        public volatile InterfaceC11313s f35064d = LocalCache.m40684K();

        public C11309o(Object obj, int i11, InterfaceC11337h interfaceC11337h) {
            this.f35061a = obj;
            this.f35062b = i11;
            this.f35063c = interfaceC11337h;
        }

        @Override // com.google.common.cache.LocalCache.AbstractC11297d, com.google.common.cache.InterfaceC11337h
        public int getHash() {
            return this.f35062b;
        }

        @Override // com.google.common.cache.LocalCache.AbstractC11297d, com.google.common.cache.InterfaceC11337h
        public Object getKey() {
            return this.f35061a;
        }

        @Override // com.google.common.cache.LocalCache.AbstractC11297d, com.google.common.cache.InterfaceC11337h
        public InterfaceC11337h getNext() {
            return this.f35063c;
        }

        @Override // com.google.common.cache.LocalCache.AbstractC11297d, com.google.common.cache.InterfaceC11337h
        public InterfaceC11313s getValueReference() {
            return this.f35064d;
        }

        @Override // com.google.common.cache.LocalCache.AbstractC11297d, com.google.common.cache.InterfaceC11337h
        public void setValueReference(InterfaceC11313s interfaceC11313s) {
            this.f35064d = interfaceC11313s;
        }
    }

    /* renamed from: com.google.common.cache.LocalCache$p */
    /* loaded from: classes5.dex */
    public static class C11310p implements InterfaceC11313s {

        /* renamed from: a */
        public final Object f35065a;

        public C11310p(Object obj) {
            this.f35065a = obj;
        }

        @Override // com.google.common.cache.LocalCache.InterfaceC11313s
        /* renamed from: a */
        public InterfaceC11337h mo40725a() {
            return null;
        }

        @Override // com.google.common.cache.LocalCache.InterfaceC11313s
        /* renamed from: b */
        public void mo40726b(Object obj) {
        }

        @Override // com.google.common.cache.LocalCache.InterfaceC11313s
        /* renamed from: c */
        public int mo40727c() {
            return 1;
        }

        @Override // com.google.common.cache.LocalCache.InterfaceC11313s
        /* renamed from: d */
        public InterfaceC11313s mo40728d(ReferenceQueue referenceQueue, Object obj, InterfaceC11337h interfaceC11337h) {
            return this;
        }

        @Override // com.google.common.cache.LocalCache.InterfaceC11313s
        /* renamed from: e */
        public Object mo40729e() {
            return get();
        }

        @Override // com.google.common.cache.LocalCache.InterfaceC11313s
        public Object get() {
            return this.f35065a;
        }

        @Override // com.google.common.cache.LocalCache.InterfaceC11313s
        public boolean isActive() {
            return true;
        }

        @Override // com.google.common.cache.LocalCache.InterfaceC11313s
        /* renamed from: p */
        public boolean mo40730p() {
            return false;
        }
    }

    /* renamed from: com.google.common.cache.LocalCache$q */
    /* loaded from: classes5.dex */
    public static final class C11311q extends C11309o {

        /* renamed from: e */
        public volatile long f35066e;

        /* renamed from: f */
        public InterfaceC11337h f35067f;

        /* renamed from: g */
        public InterfaceC11337h f35068g;

        public C11311q(Object obj, int i11, InterfaceC11337h interfaceC11337h) {
            super(obj, i11, interfaceC11337h);
            this.f35066e = LongCompanionObject.MAX_VALUE;
            this.f35067f = LocalCache.m40689w();
            this.f35068g = LocalCache.m40689w();
        }

        @Override // com.google.common.cache.LocalCache.AbstractC11297d, com.google.common.cache.InterfaceC11337h
        public InterfaceC11337h getNextInWriteQueue() {
            return this.f35067f;
        }

        @Override // com.google.common.cache.LocalCache.AbstractC11297d, com.google.common.cache.InterfaceC11337h
        public InterfaceC11337h getPreviousInWriteQueue() {
            return this.f35068g;
        }

        @Override // com.google.common.cache.LocalCache.AbstractC11297d, com.google.common.cache.InterfaceC11337h
        public long getWriteTime() {
            return this.f35066e;
        }

        @Override // com.google.common.cache.LocalCache.AbstractC11297d, com.google.common.cache.InterfaceC11337h
        public void setNextInWriteQueue(InterfaceC11337h interfaceC11337h) {
            this.f35067f = interfaceC11337h;
        }

        @Override // com.google.common.cache.LocalCache.AbstractC11297d, com.google.common.cache.InterfaceC11337h
        public void setPreviousInWriteQueue(InterfaceC11337h interfaceC11337h) {
            this.f35068g = interfaceC11337h;
        }

        @Override // com.google.common.cache.LocalCache.AbstractC11297d, com.google.common.cache.InterfaceC11337h
        public void setWriteTime(long j11) {
            this.f35066e = j11;
        }
    }

    /* renamed from: com.google.common.cache.LocalCache$r */
    /* loaded from: classes5.dex */
    public final class C11312r extends AbstractC11302h {
        public C11312r(LocalCache localCache) {
            super();
        }

        @Override // java.util.Iterator
        public Object next() {
            return m40743c().getValue();
        }
    }

    /* renamed from: com.google.common.cache.LocalCache$s */
    /* loaded from: classes5.dex */
    public interface InterfaceC11313s {
        /* renamed from: a */
        InterfaceC11337h mo40725a();

        /* renamed from: b */
        void mo40726b(Object obj);

        /* renamed from: c */
        int mo40727c();

        /* renamed from: d */
        InterfaceC11313s mo40728d(ReferenceQueue referenceQueue, Object obj, InterfaceC11337h interfaceC11337h);

        /* renamed from: e */
        Object mo40729e();

        Object get();

        boolean isActive();

        /* renamed from: p */
        boolean mo40730p();
    }

    /* renamed from: com.google.common.cache.LocalCache$t */
    /* loaded from: classes5.dex */
    public final class C11314t extends AbstractCollection {
        public C11314t() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() throws Throwable {
            LocalCache.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return LocalCache.this.containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return LocalCache.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return new C11312r(LocalCache.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return LocalCache.this.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray() {
            return LocalCache.m40683J(this).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray(Object[] objArr) {
            return LocalCache.m40683J(this).toArray(objArr);
        }
    }

    /* renamed from: com.google.common.cache.LocalCache$u */
    /* loaded from: classes5.dex */
    public static final class C11315u extends C11317w {

        /* renamed from: d */
        public volatile long f35070d;

        /* renamed from: e */
        public InterfaceC11337h f35071e;

        /* renamed from: f */
        public InterfaceC11337h f35072f;

        public C11315u(ReferenceQueue referenceQueue, Object obj, int i11, InterfaceC11337h interfaceC11337h) {
            super(referenceQueue, obj, i11, interfaceC11337h);
            this.f35070d = LongCompanionObject.MAX_VALUE;
            this.f35071e = LocalCache.m40689w();
            this.f35072f = LocalCache.m40689w();
        }

        @Override // com.google.common.cache.LocalCache.C11317w, com.google.common.cache.InterfaceC11337h
        public long getAccessTime() {
            return this.f35070d;
        }

        @Override // com.google.common.cache.LocalCache.C11317w, com.google.common.cache.InterfaceC11337h
        public InterfaceC11337h getNextInAccessQueue() {
            return this.f35071e;
        }

        @Override // com.google.common.cache.LocalCache.C11317w, com.google.common.cache.InterfaceC11337h
        public InterfaceC11337h getPreviousInAccessQueue() {
            return this.f35072f;
        }

        @Override // com.google.common.cache.LocalCache.C11317w, com.google.common.cache.InterfaceC11337h
        public void setAccessTime(long j11) {
            this.f35070d = j11;
        }

        @Override // com.google.common.cache.LocalCache.C11317w, com.google.common.cache.InterfaceC11337h
        public void setNextInAccessQueue(InterfaceC11337h interfaceC11337h) {
            this.f35071e = interfaceC11337h;
        }

        @Override // com.google.common.cache.LocalCache.C11317w, com.google.common.cache.InterfaceC11337h
        public void setPreviousInAccessQueue(InterfaceC11337h interfaceC11337h) {
            this.f35072f = interfaceC11337h;
        }
    }

    /* renamed from: com.google.common.cache.LocalCache$v */
    /* loaded from: classes5.dex */
    public static final class C11316v extends C11317w {

        /* renamed from: d */
        public volatile long f35073d;

        /* renamed from: e */
        public InterfaceC11337h f35074e;

        /* renamed from: f */
        public InterfaceC11337h f35075f;

        /* renamed from: g */
        public volatile long f35076g;

        /* renamed from: h */
        public InterfaceC11337h f35077h;

        /* renamed from: i */
        public InterfaceC11337h f35078i;

        public C11316v(ReferenceQueue referenceQueue, Object obj, int i11, InterfaceC11337h interfaceC11337h) {
            super(referenceQueue, obj, i11, interfaceC11337h);
            this.f35073d = LongCompanionObject.MAX_VALUE;
            this.f35074e = LocalCache.m40689w();
            this.f35075f = LocalCache.m40689w();
            this.f35076g = LongCompanionObject.MAX_VALUE;
            this.f35077h = LocalCache.m40689w();
            this.f35078i = LocalCache.m40689w();
        }

        @Override // com.google.common.cache.LocalCache.C11317w, com.google.common.cache.InterfaceC11337h
        public long getAccessTime() {
            return this.f35073d;
        }

        @Override // com.google.common.cache.LocalCache.C11317w, com.google.common.cache.InterfaceC11337h
        public InterfaceC11337h getNextInAccessQueue() {
            return this.f35074e;
        }

        @Override // com.google.common.cache.LocalCache.C11317w, com.google.common.cache.InterfaceC11337h
        public InterfaceC11337h getNextInWriteQueue() {
            return this.f35077h;
        }

        @Override // com.google.common.cache.LocalCache.C11317w, com.google.common.cache.InterfaceC11337h
        public InterfaceC11337h getPreviousInAccessQueue() {
            return this.f35075f;
        }

        @Override // com.google.common.cache.LocalCache.C11317w, com.google.common.cache.InterfaceC11337h
        public InterfaceC11337h getPreviousInWriteQueue() {
            return this.f35078i;
        }

        @Override // com.google.common.cache.LocalCache.C11317w, com.google.common.cache.InterfaceC11337h
        public long getWriteTime() {
            return this.f35076g;
        }

        @Override // com.google.common.cache.LocalCache.C11317w, com.google.common.cache.InterfaceC11337h
        public void setAccessTime(long j11) {
            this.f35073d = j11;
        }

        @Override // com.google.common.cache.LocalCache.C11317w, com.google.common.cache.InterfaceC11337h
        public void setNextInAccessQueue(InterfaceC11337h interfaceC11337h) {
            this.f35074e = interfaceC11337h;
        }

        @Override // com.google.common.cache.LocalCache.C11317w, com.google.common.cache.InterfaceC11337h
        public void setNextInWriteQueue(InterfaceC11337h interfaceC11337h) {
            this.f35077h = interfaceC11337h;
        }

        @Override // com.google.common.cache.LocalCache.C11317w, com.google.common.cache.InterfaceC11337h
        public void setPreviousInAccessQueue(InterfaceC11337h interfaceC11337h) {
            this.f35075f = interfaceC11337h;
        }

        @Override // com.google.common.cache.LocalCache.C11317w, com.google.common.cache.InterfaceC11337h
        public void setPreviousInWriteQueue(InterfaceC11337h interfaceC11337h) {
            this.f35078i = interfaceC11337h;
        }

        @Override // com.google.common.cache.LocalCache.C11317w, com.google.common.cache.InterfaceC11337h
        public void setWriteTime(long j11) {
            this.f35076g = j11;
        }
    }

    /* renamed from: com.google.common.cache.LocalCache$w */
    /* loaded from: classes5.dex */
    public static class C11317w extends WeakReference implements InterfaceC11337h {

        /* renamed from: a */
        public final int f35079a;

        /* renamed from: b */
        public final InterfaceC11337h f35080b;

        /* renamed from: c */
        public volatile InterfaceC11313s f35081c;

        public C11317w(ReferenceQueue referenceQueue, Object obj, int i11, InterfaceC11337h interfaceC11337h) {
            super(obj, referenceQueue);
            this.f35081c = LocalCache.m40684K();
            this.f35079a = i11;
            this.f35080b = interfaceC11337h;
        }

        public long getAccessTime() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.InterfaceC11337h
        public int getHash() {
            return this.f35079a;
        }

        @Override // com.google.common.cache.InterfaceC11337h
        public Object getKey() {
            return get();
        }

        @Override // com.google.common.cache.InterfaceC11337h
        public InterfaceC11337h getNext() {
            return this.f35080b;
        }

        public InterfaceC11337h getNextInAccessQueue() {
            throw new UnsupportedOperationException();
        }

        public InterfaceC11337h getNextInWriteQueue() {
            throw new UnsupportedOperationException();
        }

        public InterfaceC11337h getPreviousInAccessQueue() {
            throw new UnsupportedOperationException();
        }

        public InterfaceC11337h getPreviousInWriteQueue() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.InterfaceC11337h
        public InterfaceC11313s getValueReference() {
            return this.f35081c;
        }

        public long getWriteTime() {
            throw new UnsupportedOperationException();
        }

        public void setAccessTime(long j11) {
            throw new UnsupportedOperationException();
        }

        public void setNextInAccessQueue(InterfaceC11337h interfaceC11337h) {
            throw new UnsupportedOperationException();
        }

        public void setNextInWriteQueue(InterfaceC11337h interfaceC11337h) {
            throw new UnsupportedOperationException();
        }

        public void setPreviousInAccessQueue(InterfaceC11337h interfaceC11337h) {
            throw new UnsupportedOperationException();
        }

        public void setPreviousInWriteQueue(InterfaceC11337h interfaceC11337h) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.InterfaceC11337h
        public void setValueReference(InterfaceC11313s interfaceC11313s) {
            this.f35081c = interfaceC11313s;
        }

        public void setWriteTime(long j11) {
            throw new UnsupportedOperationException();
        }
    }

    /* renamed from: com.google.common.cache.LocalCache$x */
    /* loaded from: classes5.dex */
    public static class C11318x extends WeakReference implements InterfaceC11313s {

        /* renamed from: a */
        public final InterfaceC11337h f35082a;

        public C11318x(ReferenceQueue referenceQueue, Object obj, InterfaceC11337h interfaceC11337h) {
            super(obj, referenceQueue);
            this.f35082a = interfaceC11337h;
        }

        @Override // com.google.common.cache.LocalCache.InterfaceC11313s
        /* renamed from: a */
        public InterfaceC11337h mo40725a() {
            return this.f35082a;
        }

        @Override // com.google.common.cache.LocalCache.InterfaceC11313s
        /* renamed from: b */
        public void mo40726b(Object obj) {
        }

        /* renamed from: c */
        public int mo40727c() {
            return 1;
        }

        /* renamed from: d */
        public InterfaceC11313s mo40728d(ReferenceQueue referenceQueue, Object obj, InterfaceC11337h interfaceC11337h) {
            return new C11318x(referenceQueue, obj, interfaceC11337h);
        }

        @Override // com.google.common.cache.LocalCache.InterfaceC11313s
        /* renamed from: e */
        public Object mo40729e() {
            return get();
        }

        @Override // com.google.common.cache.LocalCache.InterfaceC11313s
        public boolean isActive() {
            return true;
        }

        @Override // com.google.common.cache.LocalCache.InterfaceC11313s
        /* renamed from: p */
        public boolean mo40730p() {
            return false;
        }
    }

    /* renamed from: com.google.common.cache.LocalCache$y */
    /* loaded from: classes5.dex */
    public static final class C11319y extends C11317w {

        /* renamed from: d */
        public volatile long f35083d;

        /* renamed from: e */
        public InterfaceC11337h f35084e;

        /* renamed from: f */
        public InterfaceC11337h f35085f;

        public C11319y(ReferenceQueue referenceQueue, Object obj, int i11, InterfaceC11337h interfaceC11337h) {
            super(referenceQueue, obj, i11, interfaceC11337h);
            this.f35083d = LongCompanionObject.MAX_VALUE;
            this.f35084e = LocalCache.m40689w();
            this.f35085f = LocalCache.m40689w();
        }

        @Override // com.google.common.cache.LocalCache.C11317w, com.google.common.cache.InterfaceC11337h
        public InterfaceC11337h getNextInWriteQueue() {
            return this.f35084e;
        }

        @Override // com.google.common.cache.LocalCache.C11317w, com.google.common.cache.InterfaceC11337h
        public InterfaceC11337h getPreviousInWriteQueue() {
            return this.f35085f;
        }

        @Override // com.google.common.cache.LocalCache.C11317w, com.google.common.cache.InterfaceC11337h
        public long getWriteTime() {
            return this.f35083d;
        }

        @Override // com.google.common.cache.LocalCache.C11317w, com.google.common.cache.InterfaceC11337h
        public void setNextInWriteQueue(InterfaceC11337h interfaceC11337h) {
            this.f35084e = interfaceC11337h;
        }

        @Override // com.google.common.cache.LocalCache.C11317w, com.google.common.cache.InterfaceC11337h
        public void setPreviousInWriteQueue(InterfaceC11337h interfaceC11337h) {
            this.f35085f = interfaceC11337h;
        }

        @Override // com.google.common.cache.LocalCache.C11317w, com.google.common.cache.InterfaceC11337h
        public void setWriteTime(long j11) {
            this.f35083d = j11;
        }
    }

    /* renamed from: com.google.common.cache.LocalCache$z */
    /* loaded from: classes5.dex */
    public static final class C11320z extends C11306l {

        /* renamed from: b */
        public final int f35086b;

        public C11320z(ReferenceQueue referenceQueue, Object obj, InterfaceC11337h interfaceC11337h, int i11) {
            super(referenceQueue, obj, interfaceC11337h);
            this.f35086b = i11;
        }

        @Override // com.google.common.cache.LocalCache.C11306l, com.google.common.cache.LocalCache.InterfaceC11313s
        /* renamed from: c */
        public int mo40727c() {
            return this.f35086b;
        }

        @Override // com.google.common.cache.LocalCache.C11306l, com.google.common.cache.LocalCache.InterfaceC11313s
        /* renamed from: d */
        public InterfaceC11313s mo40728d(ReferenceQueue referenceQueue, Object obj, InterfaceC11337h interfaceC11337h) {
            return new C11320z(referenceQueue, obj, interfaceC11337h, this.f35086b);
        }
    }

    public LocalCache(CacheBuilder cacheBuilder, CacheLoader cacheLoader) {
        this.f34998d = Math.min(cacheBuilder.m40657h(), 65536);
        Strength strengthM40662m = cacheBuilder.m40662m();
        this.f35001g = strengthM40662m;
        this.f35002h = cacheBuilder.m40669t();
        this.f34999e = cacheBuilder.m40661l();
        this.f35000f = cacheBuilder.m40668s();
        long jM40663n = cacheBuilder.m40663n();
        this.f35003i = jM40663n;
        this.f35004j = cacheBuilder.m40670u();
        this.f35005k = cacheBuilder.m40658i();
        this.f35006l = cacheBuilder.m40659j();
        this.f35007m = cacheBuilder.m40664o();
        InterfaceC11338i interfaceC11338iM40665p = cacheBuilder.m40665p();
        this.f35009o = interfaceC11338iM40665p;
        this.f35008n = interfaceC11338iM40665p == CacheBuilder.NullListener.INSTANCE ? m40688g() : new ConcurrentLinkedQueue();
        this.f35010p = cacheBuilder.m40667r(m40695D());
        this.f35011q = EntryFactory.getFactory(strengthM40662m, m40700L(), m40704P());
        this.f35012r = (InterfaceC11331b) cacheBuilder.m40666q().get();
        this.f35013s = cacheLoader;
        int iMin = Math.min(cacheBuilder.m40660k(), UCCore.VERIFY_POLICY_QUICK);
        if (m40709h() && !m40708f()) {
            iMin = (int) Math.min(iMin, jM40663n);
        }
        int i11 = 0;
        int i12 = 1;
        int i13 = 1;
        int i14 = 0;
        while (i13 < this.f34998d && (!m40709h() || i13 * 20 <= this.f35003i)) {
            i14++;
            i13 <<= 1;
        }
        this.f34996b = 32 - i14;
        this.f34995a = i13 - 1;
        this.f34997c = m40723v(i13);
        int i15 = iMin / i13;
        while (i12 < (i15 * i13 < iMin ? i15 + 1 : i15)) {
            i12 <<= 1;
        }
        if (m40709h()) {
            long j11 = this.f35003i;
            long j12 = i13;
            long j13 = (j11 / j12) + 1;
            long j14 = j11 % j12;
            while (true) {
                Segment[] segmentArr = this.f34997c;
                if (i11 >= segmentArr.length) {
                    return;
                }
                if (i11 == j14) {
                    j13--;
                }
                segmentArr[i11] = m40707e(i12, j13, (InterfaceC11331b) cacheBuilder.m40666q().get());
                i11++;
            }
        } else {
            while (true) {
                Segment[] segmentArr2 = this.f34997c;
                if (i11 >= segmentArr2.length) {
                    return;
                }
                segmentArr2[i11] = m40707e(i12, -1L, (InterfaceC11331b) cacheBuilder.m40666q().get());
                i11++;
            }
        }
    }

    /* renamed from: H */
    public static int m40682H(int i11) {
        int i12 = i11 + ((i11 << 15) ^ (-12931));
        int i13 = i12 ^ (i12 >>> 10);
        int i14 = i13 + (i13 << 3);
        int i15 = i14 ^ (i14 >>> 6);
        int i16 = i15 + (i15 << 2) + (i15 << 14);
        return i16 ^ (i16 >>> 16);
    }

    /* renamed from: J */
    public static ArrayList m40683J(Collection collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterators.m41062a(arrayList, collection.iterator());
        return arrayList;
    }

    /* renamed from: K */
    public static InterfaceC11313s m40684K() {
        return f34993x;
    }

    /* renamed from: c */
    public static void m40686c(InterfaceC11337h interfaceC11337h, InterfaceC11337h interfaceC11337h2) {
        interfaceC11337h.setNextInAccessQueue(interfaceC11337h2);
        interfaceC11337h2.setPreviousInAccessQueue(interfaceC11337h);
    }

    /* renamed from: d */
    public static void m40687d(InterfaceC11337h interfaceC11337h, InterfaceC11337h interfaceC11337h2) {
        interfaceC11337h.setNextInWriteQueue(interfaceC11337h2);
        interfaceC11337h2.setPreviousInWriteQueue(interfaceC11337h);
    }

    /* renamed from: g */
    public static Queue m40688g() {
        return f34994y;
    }

    /* renamed from: w */
    public static InterfaceC11337h m40689w() {
        return NullEntry.INSTANCE;
    }

    /* renamed from: x */
    public static void m40690x(InterfaceC11337h interfaceC11337h) {
        InterfaceC11337h interfaceC11337hM40689w = m40689w();
        interfaceC11337h.setNextInAccessQueue(interfaceC11337hM40689w);
        interfaceC11337h.setPreviousInAccessQueue(interfaceC11337hM40689w);
    }

    /* renamed from: y */
    public static void m40691y(InterfaceC11337h interfaceC11337h) {
        InterfaceC11337h interfaceC11337hM40689w = m40689w();
        interfaceC11337h.setNextInWriteQueue(interfaceC11337hM40689w);
        interfaceC11337h.setPreviousInWriteQueue(interfaceC11337hM40689w);
    }

    /* renamed from: A */
    public void m40692A(InterfaceC11337h interfaceC11337h) throws Throwable {
        int hash = interfaceC11337h.getHash();
        m40699I(hash).reclaimKey(interfaceC11337h, hash);
    }

    /* renamed from: B */
    public void m40693B(InterfaceC11313s interfaceC11313s) throws Throwable {
        InterfaceC11337h interfaceC11337hMo40725a = interfaceC11313s.mo40725a();
        int hash = interfaceC11337hMo40725a.getHash();
        m40699I(hash).reclaimValue(interfaceC11337hMo40725a.getKey(), hash, interfaceC11313s);
    }

    /* renamed from: C */
    public boolean m40694C() {
        return m40710i();
    }

    /* renamed from: D */
    public boolean m40695D() {
        return m40696E() || m40694C();
    }

    /* renamed from: E */
    public boolean m40696E() {
        return m40711j() || m40698G();
    }

    /* renamed from: F */
    public void m40697F(Object obj) {
        int iM40718q = m40718q(AbstractC11267o.m40615p(obj));
        m40699I(iM40718q).refresh(obj, iM40718q, this.f35013s, false);
    }

    /* renamed from: G */
    public boolean m40698G() {
        return this.f35007m > 0;
    }

    /* renamed from: I */
    public Segment m40699I(int i11) {
        return this.f34997c[(i11 >>> this.f34996b) & this.f34995a];
    }

    /* renamed from: L */
    public boolean m40700L() {
        return m40701M() || m40694C();
    }

    /* renamed from: M */
    public boolean m40701M() {
        return m40710i() || m40709h();
    }

    /* renamed from: N */
    public boolean m40702N() {
        return this.f35001g != Strength.STRONG;
    }

    /* renamed from: O */
    public boolean m40703O() {
        return this.f35002h != Strength.STRONG;
    }

    /* renamed from: P */
    public boolean m40704P() {
        return m40705Q() || m40696E();
    }

    /* renamed from: Q */
    public boolean m40705Q() {
        return m40711j();
    }

    /* renamed from: b */
    public void m40706b() {
        for (Segment segment : this.f34997c) {
            segment.cleanUp();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() throws Throwable {
        for (Segment segment : this.f34997c) {
            segment.clear();
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, p315j$.util.concurrent.ConcurrentMap, p315j$.util.Map
    public /* synthetic */ Object compute(Object obj, BiFunction biFunction) {
        return ConcurrentMap.CC.$default$compute(this, obj, biFunction);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, p315j$.util.concurrent.ConcurrentMap, p315j$.util.Map
    public /* synthetic */ Object computeIfAbsent(Object obj, Function function) {
        return ConcurrentMap.CC.$default$computeIfAbsent(this, obj, function);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, p315j$.util.concurrent.ConcurrentMap, p315j$.util.Map
    public /* synthetic */ Object computeIfPresent(Object obj, BiFunction biFunction) {
        return ConcurrentMap.CC.$default$computeIfPresent(this, obj, biFunction);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        if (obj == null) {
            return false;
        }
        int iM40718q = m40718q(obj);
        return m40699I(iM40718q).containsKey(obj, iM40718q);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        if (obj == null) {
            return false;
        }
        long jMo40643a = this.f35010p.mo40643a();
        Segment[] segmentArr = this.f34997c;
        long j11 = -1;
        int i11 = 0;
        while (i11 < 3) {
            int length = segmentArr.length;
            long j12 = 0;
            for (int i12 = 0; i12 < length; i12++) {
                Segment segment = segmentArr[i12];
                int i13 = segment.count;
                AtomicReferenceArray<InterfaceC11337h> atomicReferenceArray = segment.table;
                for (int i14 = 0; i14 < atomicReferenceArray.length(); i14++) {
                    InterfaceC11337h next = atomicReferenceArray.get(i14);
                    while (next != null) {
                        Segment[] segmentArr2 = segmentArr;
                        Object liveValue = segment.getLiveValue(next, jMo40643a);
                        InterfaceC11337h interfaceC11337h = next;
                        if (liveValue != null && this.f35000f.equivalent(obj, liveValue)) {
                            return true;
                        }
                        next = interfaceC11337h.getNext();
                        segmentArr = segmentArr2;
                    }
                }
                j12 += segment.modCount;
            }
            Segment[] segmentArr3 = segmentArr;
            if (j12 == j11) {
                return false;
            }
            i11++;
            j11 = j12;
            segmentArr = segmentArr3;
        }
        return false;
    }

    /* renamed from: e */
    public Segment m40707e(int i11, long j11, InterfaceC11331b interfaceC11331b) {
        return new Segment(this, i11, j11, interfaceC11331b);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        Set set = this.f35016v;
        if (set != null) {
            return set;
        }
        C11301g c11301g = new C11301g();
        this.f35016v = c11301g;
        return c11301g;
    }

    /* renamed from: f */
    public boolean m40708f() {
        return this.f35004j != CacheBuilder.OneWeigher.INSTANCE;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, p315j$.util.concurrent.ConcurrentMap, p315j$.util.Map
    public /* synthetic */ void forEach(BiConsumer biConsumer) {
        ConcurrentMap.CC.$default$forEach(this, biConsumer);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        if (obj == null) {
            return null;
        }
        int iM40718q = m40718q(obj);
        return m40699I(iM40718q).get(obj, iM40718q);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, p315j$.util.concurrent.ConcurrentMap, p315j$.util.Map
    public Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    /* renamed from: h */
    public boolean m40709h() {
        return this.f35003i >= 0;
    }

    /* renamed from: i */
    public boolean m40710i() {
        return this.f35005k > 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        Segment[] segmentArr = this.f34997c;
        long j11 = 0;
        for (int i11 = 0; i11 < segmentArr.length; i11++) {
            if (segmentArr[i11].count != 0) {
                return false;
            }
            j11 += segmentArr[i11].modCount;
        }
        if (j11 == 0) {
            return true;
        }
        for (int i12 = 0; i12 < segmentArr.length; i12++) {
            if (segmentArr[i12].count != 0) {
                return false;
            }
            j11 -= segmentArr[i12].modCount;
        }
        return j11 == 0;
    }

    /* renamed from: j */
    public boolean m40711j() {
        return this.f35006l > 0;
    }

    /* renamed from: k */
    public Object m40712k(Object obj, CacheLoader cacheLoader) {
        int iM40718q = m40718q(AbstractC11267o.m40615p(obj));
        return m40699I(iM40718q).get(obj, iM40718q, cacheLoader);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        Set set = this.f35014t;
        if (set != null) {
            return set;
        }
        C11304j c11304j = new C11304j();
        this.f35014t = c11304j;
        return c11304j;
    }

    /* renamed from: l */
    public ImmutableMap m40713l(Iterable iterable) {
        LinkedHashMap linkedHashMapM41221r = Maps.m41221r();
        LinkedHashSet linkedHashSetM41289e = Sets.m41289e();
        int i11 = 0;
        int i12 = 0;
        for (Object obj : iterable) {
            Object obj2 = get(obj);
            if (!linkedHashMapM41221r.containsKey(obj)) {
                linkedHashMapM41221r.put(obj, obj2);
                if (obj2 == null) {
                    i12++;
                    linkedHashSetM41289e.add(obj);
                } else {
                    i11++;
                }
            }
        }
        try {
            if (!linkedHashSetM41289e.isEmpty()) {
                try {
                    Map mapM40721t = m40721t(linkedHashSetM41289e, this.f35013s);
                    for (Object obj3 : linkedHashSetM41289e) {
                        Object obj4 = mapM40721t.get(obj3);
                        if (obj4 == null) {
                            String strValueOf = String.valueOf(obj3);
                            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 37);
                            sb2.append("loadAll failed to return a value for ");
                            sb2.append(strValueOf);
                            throw new CacheLoader.InvalidCacheLoadException(sb2.toString());
                        }
                        linkedHashMapM41221r.put(obj3, obj4);
                    }
                } catch (CacheLoader.UnsupportedLoadingOperationException unused) {
                    for (Object obj5 : linkedHashSetM41289e) {
                        i12--;
                        linkedHashMapM41221r.put(obj5, m40712k(obj5, this.f35013s));
                    }
                }
            }
            ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf((Map) linkedHashMapM41221r);
            this.f35012r.mo40675a(i11);
            this.f35012r.mo40676b(i12);
            return immutableMapCopyOf;
        } catch (Throwable th2) {
            this.f35012r.mo40675a(i11);
            this.f35012r.mo40676b(i12);
            throw th2;
        }
    }

    /* renamed from: m */
    public ImmutableMap m40714m(Iterable iterable) {
        LinkedHashMap linkedHashMapM41221r = Maps.m41221r();
        int i11 = 0;
        int i12 = 0;
        for (Object obj : iterable) {
            Object obj2 = get(obj);
            if (obj2 == null) {
                i12++;
            } else {
                linkedHashMapM41221r.put(obj, obj2);
                i11++;
            }
        }
        this.f35012r.mo40675a(i11);
        this.f35012r.mo40676b(i12);
        return ImmutableMap.copyOf((Map) linkedHashMapM41221r);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, p315j$.util.concurrent.ConcurrentMap, p315j$.util.Map
    public /* synthetic */ Object merge(Object obj, Object obj2, BiFunction biFunction) {
        return ConcurrentMap.CC.$default$merge(this, obj, obj2, biFunction);
    }

    /* renamed from: n */
    public Object m40715n(Object obj) {
        int iM40718q = m40718q(AbstractC11267o.m40615p(obj));
        Object obj2 = m40699I(iM40718q).get(obj, iM40718q);
        if (obj2 == null) {
            this.f35012r.mo40676b(1);
            return obj2;
        }
        this.f35012r.mo40675a(1);
        return obj2;
    }

    /* renamed from: o */
    public Object m40716o(InterfaceC11337h interfaceC11337h, long j11) {
        Object obj;
        if (interfaceC11337h.getKey() == null || (obj = interfaceC11337h.getValueReference().get()) == null || m40720s(interfaceC11337h, j11)) {
            return null;
        }
        return obj;
    }

    /* renamed from: p */
    public Object m40717p(Object obj) {
        return m40712k(obj, this.f35013s);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        AbstractC11267o.m40615p(obj);
        AbstractC11267o.m40615p(obj2);
        int iM40718q = m40718q(obj);
        return m40699I(iM40718q).put(obj, iM40718q, obj2, false);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void putAll(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, p315j$.util.Map
    public Object putIfAbsent(Object obj, Object obj2) {
        AbstractC11267o.m40615p(obj);
        AbstractC11267o.m40615p(obj2);
        int iM40718q = m40718q(obj);
        return m40699I(iM40718q).put(obj, iM40718q, obj2, true);
    }

    /* renamed from: q */
    public int m40718q(Object obj) {
        return m40682H(this.f34999e.hash(obj));
    }

    /* renamed from: r */
    public void m40719r(Iterable iterable) {
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        if (obj == null) {
            return null;
        }
        int iM40718q = m40718q(obj);
        return m40699I(iM40718q).remove(obj, iM40718q);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, p315j$.util.Map
    public boolean replace(Object obj, Object obj2, Object obj3) {
        AbstractC11267o.m40615p(obj);
        AbstractC11267o.m40615p(obj3);
        if (obj2 == null) {
            return false;
        }
        int iM40718q = m40718q(obj);
        return m40699I(iM40718q).replace(obj, iM40718q, obj2, obj3);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, p315j$.util.concurrent.ConcurrentMap, p315j$.util.Map
    public /* synthetic */ void replaceAll(BiFunction biFunction) {
        ConcurrentMap.CC.$default$replaceAll(this, biFunction);
    }

    /* renamed from: s */
    public boolean m40720s(InterfaceC11337h interfaceC11337h, long j11) {
        AbstractC11267o.m40615p(interfaceC11337h);
        if (!m40710i() || j11 - interfaceC11337h.getAccessTime() < this.f35005k) {
            return m40711j() && j11 - interfaceC11337h.getWriteTime() >= this.f35006l;
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return Ints.m41727k(m40722u());
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00cd  */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.Map m40721t(java.util.Set r7, com.google.common.cache.CacheLoader r8) throws java.lang.Throwable {
        /*
            r6 = this;
            com.google.common.base.AbstractC11267o.m40615p(r8)
            com.google.common.base.AbstractC11267o.m40615p(r7)
            com.google.common.base.q r0 = com.google.common.base.C11269q.m40627c()
            r1 = 1
            r2 = 0
            java.util.Map r7 = r8.loadAll(r7)     // Catch: java.lang.Throwable -> La2 java.lang.Error -> La5 java.lang.Exception -> Lac java.lang.RuntimeException -> Lb3 java.lang.InterruptedException -> Lba com.google.common.cache.CacheLoader.UnsupportedLoadingOperationException -> Lc8
            if (r7 == 0) goto L76
            r0.m40632h()
            java.util.Set r3 = r7.entrySet()
            java.util.Iterator r3 = r3.iterator()
        L1d:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L3c
            java.lang.Object r4 = r3.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r5 = r4.getKey()
            java.lang.Object r4 = r4.getValue()
            if (r5 == 0) goto L3a
            if (r4 != 0) goto L36
            goto L3a
        L36:
            r6.put(r5, r4)
            goto L1d
        L3a:
            r2 = 1
            goto L1d
        L3c:
            if (r2 != 0) goto L4a
            com.google.common.cache.b r8 = r6.f35012r
            java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.NANOSECONDS
            long r0 = r0.m40629e(r1)
            r8.mo40679e(r0)
            return r7
        L4a:
            com.google.common.cache.b r7 = r6.f35012r
            java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.NANOSECONDS
            long r0 = r0.m40629e(r1)
            r7.mo40678d(r0)
            com.google.common.cache.CacheLoader$InvalidCacheLoadException r7 = new com.google.common.cache.CacheLoader$InvalidCacheLoadException
            java.lang.String r8 = java.lang.String.valueOf(r8)
            int r0 = r8.length()
            int r0 = r0 + 42
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r0)
            r1.append(r8)
            java.lang.String r8 = " returned null keys or values from loadAll"
            r1.append(r8)
            java.lang.String r8 = r1.toString()
            r7.<init>(r8)
            throw r7
        L76:
            com.google.common.cache.b r7 = r6.f35012r
            java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.NANOSECONDS
            long r0 = r0.m40629e(r1)
            r7.mo40678d(r0)
            com.google.common.cache.CacheLoader$InvalidCacheLoadException r7 = new com.google.common.cache.CacheLoader$InvalidCacheLoadException
            java.lang.String r8 = java.lang.String.valueOf(r8)
            int r0 = r8.length()
            int r0 = r0 + 31
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r0)
            r1.append(r8)
            java.lang.String r8 = " returned null map from loadAll"
            r1.append(r8)
            java.lang.String r8 = r1.toString()
            r7.<init>(r8)
            throw r7
        La2:
            r7 = move-exception
            r1 = 0
            goto Lcb
        La5:
            r7 = move-exception
            com.google.common.util.concurrent.ExecutionError r8 = new com.google.common.util.concurrent.ExecutionError     // Catch: java.lang.Throwable -> La2
            r8.<init>(r7)     // Catch: java.lang.Throwable -> La2
            throw r8     // Catch: java.lang.Throwable -> La2
        Lac:
            r7 = move-exception
            java.util.concurrent.ExecutionException r8 = new java.util.concurrent.ExecutionException     // Catch: java.lang.Throwable -> La2
            r8.<init>(r7)     // Catch: java.lang.Throwable -> La2
            throw r8     // Catch: java.lang.Throwable -> La2
        Lb3:
            r7 = move-exception
            com.google.common.util.concurrent.UncheckedExecutionException r8 = new com.google.common.util.concurrent.UncheckedExecutionException     // Catch: java.lang.Throwable -> La2
            r8.<init>(r7)     // Catch: java.lang.Throwable -> La2
            throw r8     // Catch: java.lang.Throwable -> La2
        Lba:
            r7 = move-exception
            java.lang.Thread r8 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> La2
            r8.interrupt()     // Catch: java.lang.Throwable -> La2
            java.util.concurrent.ExecutionException r8 = new java.util.concurrent.ExecutionException     // Catch: java.lang.Throwable -> La2
            r8.<init>(r7)     // Catch: java.lang.Throwable -> La2
            throw r8     // Catch: java.lang.Throwable -> La2
        Lc8:
            r7 = move-exception
            throw r7     // Catch: java.lang.Throwable -> Lca
        Lca:
            r7 = move-exception
        Lcb:
            if (r1 != 0) goto Ld8
            com.google.common.cache.b r8 = r6.f35012r
            java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.NANOSECONDS
            long r0 = r0.m40629e(r1)
            r8.mo40678d(r0)
        Ld8:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.cache.LocalCache.m40721t(java.util.Set, com.google.common.cache.CacheLoader):java.util.Map");
    }

    /* renamed from: u */
    public long m40722u() {
        long jMax = 0;
        for (int i11 = 0; i11 < this.f34997c.length; i11++) {
            jMax += Math.max(0, r0[i11].count);
        }
        return jMax;
    }

    /* renamed from: v */
    public final Segment[] m40723v(int i11) {
        return new Segment[i11];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection values() {
        Collection collection = this.f35015u;
        if (collection != null) {
            return collection;
        }
        C11314t c11314t = new C11314t();
        this.f35015u = c11314t;
        return c11314t;
    }

    /* renamed from: z */
    public void m40724z() {
        while (true) {
            RemovalNotification removalNotification = (RemovalNotification) this.f35008n.poll();
            if (removalNotification == null) {
                return;
            }
            try {
                this.f35009o.onRemoval(removalNotification);
            } catch (Throwable th2) {
                f34992w.log(Level.WARNING, "Exception thrown by removal listener", th2);
            }
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, p315j$.util.Map
    public boolean remove(Object obj, Object obj2) {
        if (obj == null || obj2 == null) {
            return false;
        }
        int iM40718q = m40718q(obj);
        return m40699I(iM40718q).remove(obj, iM40718q, obj2);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, p315j$.util.Map
    public Object replace(Object obj, Object obj2) {
        AbstractC11267o.m40615p(obj);
        AbstractC11267o.m40615p(obj2);
        int iM40718q = m40718q(obj);
        return m40699I(iM40718q).replace(obj, iM40718q, obj2);
    }

    /* loaded from: classes5.dex */
    public static class Segment<K, V> extends ReentrantLock {

        @GuardedBy
        final Queue<InterfaceC11337h> accessQueue;
        volatile int count;

        @NullableDecl
        final ReferenceQueue<K> keyReferenceQueue;

        @Weak
        final LocalCache map;
        final long maxSegmentWeight;
        int modCount;
        final AtomicInteger readCount = new AtomicInteger();
        final Queue<InterfaceC11337h> recencyQueue;
        final InterfaceC11331b statsCounter;

        @NullableDecl
        volatile AtomicReferenceArray<InterfaceC11337h> table;
        int threshold;

        @GuardedBy
        long totalWeight;

        @NullableDecl
        final ReferenceQueue<V> valueReferenceQueue;

        @GuardedBy
        final Queue<InterfaceC11337h> writeQueue;

        /* renamed from: com.google.common.cache.LocalCache$Segment$a */
        public class RunnableC11287a implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ Object f35018a;

            /* renamed from: b */
            public final /* synthetic */ int f35019b;

            /* renamed from: c */
            public final /* synthetic */ C11305k f35020c;

            /* renamed from: d */
            public final /* synthetic */ InterfaceFutureC11769o f35021d;

            public RunnableC11287a(Object obj, int i11, C11305k c11305k, InterfaceFutureC11769o interfaceFutureC11769o) {
                this.f35018a = obj;
                this.f35019b = i11;
                this.f35020c = c11305k;
                this.f35021d = interfaceFutureC11769o;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Segment.this.getAndRecordStats(this.f35018a, this.f35019b, this.f35020c, this.f35021d);
                } catch (Throwable th2) {
                    LocalCache.f34992w.log(Level.WARNING, "Exception thrown during refresh", th2);
                    this.f35020c.m40751k(th2);
                }
            }
        }

        public Segment(LocalCache localCache, int i11, long j11, InterfaceC11331b interfaceC11331b) {
            this.map = localCache;
            this.maxSegmentWeight = j11;
            this.statsCounter = (InterfaceC11331b) AbstractC11267o.m40615p(interfaceC11331b);
            initTable(newEntryArray(i11));
            this.keyReferenceQueue = localCache.m40702N() ? new ReferenceQueue<>() : null;
            this.valueReferenceQueue = localCache.m40703O() ? new ReferenceQueue<>() : null;
            this.recencyQueue = localCache.m40701M() ? new ConcurrentLinkedQueue<>() : LocalCache.m40688g();
            this.writeQueue = localCache.m40705Q() ? new C11296c0() : LocalCache.m40688g();
            this.accessQueue = localCache.m40701M() ? new C11299e() : LocalCache.m40688g();
        }

        public void cleanUp() {
            runLockedCleanup(this.map.f35010p.mo40643a());
            runUnlockedCleanup();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void clear() throws Throwable {
            if (this.count == 0) {
                return;
            }
            lock();
            try {
                preWriteCleanup(this.map.f35010p.mo40643a());
                AtomicReferenceArray<InterfaceC11337h> atomicReferenceArray = this.table;
                for (int i11 = 0; i11 < atomicReferenceArray.length(); i11++) {
                    for (InterfaceC11337h next = atomicReferenceArray.get(i11); next != null; next = next.getNext()) {
                        if (next.getValueReference().isActive()) {
                            Object key = next.getKey();
                            Object obj = next.getValueReference().get();
                            try {
                                enqueueNotification(key, next.getHash(), obj, next.getValueReference().mo40727c(), (key == null || obj == null) ? RemovalCause.COLLECTED : RemovalCause.EXPLICIT);
                            } catch (Throwable th2) {
                                th = th2;
                                unlock();
                                postWriteCleanup();
                                throw th;
                            }
                        }
                    }
                }
                for (int i12 = 0; i12 < atomicReferenceArray.length(); i12++) {
                    atomicReferenceArray.set(i12, null);
                }
                clearReferenceQueues();
                this.writeQueue.clear();
                this.accessQueue.clear();
                this.readCount.set(0);
                this.modCount++;
                this.count = 0;
                unlock();
                postWriteCleanup();
            } catch (Throwable th3) {
                th = th3;
            }
        }

        public void clearKeyReferenceQueue() {
            while (this.keyReferenceQueue.poll() != null) {
            }
        }

        public void clearReferenceQueues() {
            if (this.map.m40702N()) {
                clearKeyReferenceQueue();
            }
            if (this.map.m40703O()) {
                clearValueReferenceQueue();
            }
        }

        public void clearValueReferenceQueue() {
            while (this.valueReferenceQueue.poll() != null) {
            }
        }

        public boolean containsKey(Object obj, int i11) {
            try {
                if (this.count == 0) {
                    return false;
                }
                InterfaceC11337h liveEntry = getLiveEntry(obj, i11, this.map.f35010p.mo40643a());
                if (liveEntry == null) {
                    return false;
                }
                return liveEntry.getValueReference().get() != null;
            } finally {
                postReadCleanup();
            }
        }

        @VisibleForTesting
        public boolean containsValue(Object obj) {
            try {
                if (this.count != 0) {
                    long jMo40643a = this.map.f35010p.mo40643a();
                    AtomicReferenceArray<InterfaceC11337h> atomicReferenceArray = this.table;
                    int length = atomicReferenceArray.length();
                    for (int i11 = 0; i11 < length; i11++) {
                        for (InterfaceC11337h next = atomicReferenceArray.get(i11); next != null; next = next.getNext()) {
                            V liveValue = getLiveValue(next, jMo40643a);
                            if (liveValue != null && this.map.f35000f.equivalent(obj, liveValue)) {
                                postReadCleanup();
                                return true;
                            }
                        }
                    }
                }
                return false;
            } finally {
                postReadCleanup();
            }
        }

        @GuardedBy
        public InterfaceC11337h copyEntry(InterfaceC11337h interfaceC11337h, InterfaceC11337h interfaceC11337h2) {
            if (interfaceC11337h.getKey() == null) {
                return null;
            }
            InterfaceC11313s valueReference = interfaceC11337h.getValueReference();
            Object obj = valueReference.get();
            if (obj == null && valueReference.isActive()) {
                return null;
            }
            InterfaceC11337h interfaceC11337hCopyEntry = this.map.f35011q.copyEntry(this, interfaceC11337h, interfaceC11337h2);
            interfaceC11337hCopyEntry.setValueReference(valueReference.mo40728d(this.valueReferenceQueue, obj, interfaceC11337hCopyEntry));
            return interfaceC11337hCopyEntry;
        }

        @GuardedBy
        public void drainKeyReferenceQueue() throws Throwable {
            int i11 = 0;
            do {
                Reference<? extends K> referencePoll = this.keyReferenceQueue.poll();
                if (referencePoll == null) {
                    return;
                }
                this.map.m40692A((InterfaceC11337h) referencePoll);
                i11++;
            } while (i11 != 16);
        }

        @GuardedBy
        public void drainRecencyQueue() {
            while (true) {
                InterfaceC11337h interfaceC11337hPoll = this.recencyQueue.poll();
                if (interfaceC11337hPoll == null) {
                    return;
                }
                if (this.accessQueue.contains(interfaceC11337hPoll)) {
                    this.accessQueue.add(interfaceC11337hPoll);
                }
            }
        }

        @GuardedBy
        public void drainReferenceQueues() throws Throwable {
            if (this.map.m40702N()) {
                drainKeyReferenceQueue();
            }
            if (this.map.m40703O()) {
                drainValueReferenceQueue();
            }
        }

        @GuardedBy
        public void drainValueReferenceQueue() throws Throwable {
            int i11 = 0;
            do {
                Reference<? extends V> referencePoll = this.valueReferenceQueue.poll();
                if (referencePoll == null) {
                    return;
                }
                this.map.m40693B((InterfaceC11313s) referencePoll);
                i11++;
            } while (i11 != 16);
        }

        @GuardedBy
        public void enqueueNotification(@NullableDecl K k11, int i11, @NullableDecl V v11, int i12, RemovalCause removalCause) {
            this.totalWeight -= i12;
            if (removalCause.wasEvicted()) {
                this.statsCounter.mo40677c();
            }
            if (this.map.f35008n != LocalCache.f34994y) {
                this.map.f35008n.offer(RemovalNotification.create(k11, v11, removalCause));
            }
        }

        @GuardedBy
        public void evictEntries(InterfaceC11337h interfaceC11337h) {
            if (this.map.m40709h()) {
                drainRecencyQueue();
                if (interfaceC11337h.getValueReference().mo40727c() > this.maxSegmentWeight && !removeEntry(interfaceC11337h, interfaceC11337h.getHash(), RemovalCause.SIZE)) {
                    throw new AssertionError();
                }
                while (this.totalWeight > this.maxSegmentWeight) {
                    InterfaceC11337h nextEvictable = getNextEvictable();
                    if (!removeEntry(nextEvictable, nextEvictable.getHash(), RemovalCause.SIZE)) {
                        throw new AssertionError();
                    }
                }
            }
        }

        @GuardedBy
        public void expand() {
            AtomicReferenceArray<InterfaceC11337h> atomicReferenceArray = this.table;
            int length = atomicReferenceArray.length();
            if (length >= 1073741824) {
                return;
            }
            int i11 = this.count;
            AtomicReferenceArray<InterfaceC11337h> atomicReferenceArrayNewEntryArray = newEntryArray(length << 1);
            this.threshold = (atomicReferenceArrayNewEntryArray.length() * 3) / 4;
            int length2 = atomicReferenceArrayNewEntryArray.length() - 1;
            for (int i12 = 0; i12 < length; i12++) {
                InterfaceC11337h next = atomicReferenceArray.get(i12);
                if (next != null) {
                    InterfaceC11337h next2 = next.getNext();
                    int hash = next.getHash() & length2;
                    if (next2 == null) {
                        atomicReferenceArrayNewEntryArray.set(hash, next);
                    } else {
                        InterfaceC11337h interfaceC11337h = next;
                        while (next2 != null) {
                            int hash2 = next2.getHash() & length2;
                            if (hash2 != hash) {
                                interfaceC11337h = next2;
                                hash = hash2;
                            }
                            next2 = next2.getNext();
                        }
                        atomicReferenceArrayNewEntryArray.set(hash, interfaceC11337h);
                        while (next != interfaceC11337h) {
                            int hash3 = next.getHash() & length2;
                            InterfaceC11337h interfaceC11337hCopyEntry = copyEntry(next, atomicReferenceArrayNewEntryArray.get(hash3));
                            if (interfaceC11337hCopyEntry != null) {
                                atomicReferenceArrayNewEntryArray.set(hash3, interfaceC11337hCopyEntry);
                            } else {
                                removeCollectedEntry(next);
                                i11--;
                            }
                            next = next.getNext();
                        }
                    }
                }
            }
            this.table = atomicReferenceArrayNewEntryArray;
            this.count = i11;
        }

        @GuardedBy
        public void expireEntries(long j11) {
            InterfaceC11337h interfaceC11337hPeek;
            InterfaceC11337h interfaceC11337hPeek2;
            drainRecencyQueue();
            do {
                interfaceC11337hPeek = this.writeQueue.peek();
                if (interfaceC11337hPeek == null || !this.map.m40720s(interfaceC11337hPeek, j11)) {
                    do {
                        interfaceC11337hPeek2 = this.accessQueue.peek();
                        if (interfaceC11337hPeek2 == null || !this.map.m40720s(interfaceC11337hPeek2, j11)) {
                            return;
                        }
                    } while (removeEntry(interfaceC11337hPeek2, interfaceC11337hPeek2.getHash(), RemovalCause.EXPIRED));
                    throw new AssertionError();
                }
            } while (removeEntry(interfaceC11337hPeek, interfaceC11337hPeek.getHash(), RemovalCause.EXPIRED));
            throw new AssertionError();
        }

        public V get(K k11, int i11, CacheLoader cacheLoader) throws Throwable {
            K k12;
            int i12;
            CacheLoader cacheLoader2;
            InterfaceC11337h entry;
            AbstractC11267o.m40615p(k11);
            AbstractC11267o.m40615p(cacheLoader);
            try {
                try {
                } catch (ExecutionException e11) {
                    e = e11;
                } catch (Throwable th2) {
                    th = th2;
                    Throwable th3 = th;
                    postReadCleanup();
                    throw th3;
                }
                try {
                    if (this.count == 0 || (entry = getEntry(k11, i11)) == null) {
                        k12 = k11;
                        i12 = i11;
                        cacheLoader2 = cacheLoader;
                    } else {
                        long jMo40643a = this.map.f35010p.mo40643a();
                        V liveValue = getLiveValue(entry, jMo40643a);
                        if (liveValue != null) {
                            recordRead(entry, jMo40643a);
                            this.statsCounter.mo40675a(1);
                            V vScheduleRefresh = scheduleRefresh(entry, k11, i11, liveValue, jMo40643a, cacheLoader);
                            postReadCleanup();
                            return vScheduleRefresh;
                        }
                        k12 = k11;
                        i12 = i11;
                        cacheLoader2 = cacheLoader;
                        InterfaceC11313s valueReference = entry.getValueReference();
                        if (valueReference.mo40730p()) {
                            V vWaitForLoadingValue = waitForLoadingValue(entry, k12, valueReference);
                            postReadCleanup();
                            return vWaitForLoadingValue;
                        }
                    }
                    V vLockedGetOrLoad = lockedGetOrLoad(k12, i12, cacheLoader2);
                    postReadCleanup();
                    return vLockedGetOrLoad;
                } catch (ExecutionException e12) {
                    e = e12;
                    ExecutionException executionException = e;
                    Throwable cause = executionException.getCause();
                    if (cause instanceof Error) {
                        throw new ExecutionError((Error) cause);
                    }
                    if (cause instanceof RuntimeException) {
                        throw new UncheckedExecutionException(cause);
                    }
                    throw executionException;
                }
            } catch (Throwable th4) {
                th = th4;
                Throwable th32 = th;
                postReadCleanup();
                throw th32;
            }
        }

        public V getAndRecordStats(K k11, int i11, C11305k c11305k, InterfaceFutureC11769o interfaceFutureC11769o) throws Throwable {
            V v11;
            try {
                v11 = (V) AbstractC11777w.m41931a(interfaceFutureC11769o);
            } catch (Throwable th2) {
                th = th2;
                v11 = null;
            }
            try {
                if (v11 != null) {
                    this.statsCounter.mo40679e(c11305k.m40746f());
                    storeLoadedValue(k11, i11, c11305k, v11);
                    return v11;
                }
                String strValueOf = String.valueOf(k11);
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 35);
                sb2.append("CacheLoader returned null for key ");
                sb2.append(strValueOf);
                sb2.append(".");
                throw new CacheLoader.InvalidCacheLoadException(sb2.toString());
            } catch (Throwable th3) {
                th = th3;
                if (v11 == null) {
                    this.statsCounter.mo40678d(c11305k.m40746f());
                    removeLoadingValue(k11, i11, c11305k);
                }
                throw th;
            }
        }

        @NullableDecl
        public InterfaceC11337h getEntry(Object obj, int i11) {
            for (InterfaceC11337h first = getFirst(i11); first != null; first = first.getNext()) {
                if (first.getHash() == i11) {
                    Object key = first.getKey();
                    if (key == null) {
                        tryDrainReferenceQueues();
                    } else if (this.map.f34999e.equivalent(obj, key)) {
                        return first;
                    }
                }
            }
            return null;
        }

        public InterfaceC11337h getFirst(int i11) {
            return this.table.get(i11 & (r0.length() - 1));
        }

        @NullableDecl
        public InterfaceC11337h getLiveEntry(Object obj, int i11, long j11) {
            InterfaceC11337h entry = getEntry(obj, i11);
            if (entry == null) {
                return null;
            }
            if (!this.map.m40720s(entry, j11)) {
                return entry;
            }
            tryExpireEntries(j11);
            return null;
        }

        public V getLiveValue(InterfaceC11337h interfaceC11337h, long j11) {
            if (interfaceC11337h.getKey() == null) {
                tryDrainReferenceQueues();
                return null;
            }
            V v11 = (V) interfaceC11337h.getValueReference().get();
            if (v11 == null) {
                tryDrainReferenceQueues();
                return null;
            }
            if (!this.map.m40720s(interfaceC11337h, j11)) {
                return v11;
            }
            tryExpireEntries(j11);
            return null;
        }

        @GuardedBy
        public InterfaceC11337h getNextEvictable() {
            for (InterfaceC11337h interfaceC11337h : this.accessQueue) {
                if (interfaceC11337h.getValueReference().mo40727c() > 0) {
                    return interfaceC11337h;
                }
            }
            throw new AssertionError();
        }

        public void initTable(AtomicReferenceArray<InterfaceC11337h> atomicReferenceArray) {
            this.threshold = (atomicReferenceArray.length() * 3) / 4;
            if (!this.map.m40708f()) {
                int i11 = this.threshold;
                if (i11 == this.maxSegmentWeight) {
                    this.threshold = i11 + 1;
                }
            }
            this.table = atomicReferenceArray;
        }

        /* JADX WARN: Finally extract failed */
        @NullableDecl
        public C11305k insertLoadingValueReference(K k11, int i11, boolean z11) {
            lock();
            try {
                long jMo40643a = this.map.f35010p.mo40643a();
                preWriteCleanup(jMo40643a);
                AtomicReferenceArray<InterfaceC11337h> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i11;
                InterfaceC11337h interfaceC11337h = atomicReferenceArray.get(length);
                for (InterfaceC11337h next = interfaceC11337h; next != null; next = next.getNext()) {
                    Object key = next.getKey();
                    if (next.getHash() == i11 && key != null && this.map.f34999e.equivalent(k11, key)) {
                        InterfaceC11313s valueReference = next.getValueReference();
                        if (!valueReference.mo40730p() && (!z11 || jMo40643a - next.getWriteTime() >= this.map.f35007m)) {
                            this.modCount++;
                            C11305k c11305k = new C11305k(valueReference);
                            next.setValueReference(c11305k);
                            unlock();
                            postWriteCleanup();
                            return c11305k;
                        }
                        unlock();
                        postWriteCleanup();
                        return null;
                    }
                }
                this.modCount++;
                C11305k c11305k2 = new C11305k();
                InterfaceC11337h interfaceC11337hNewEntry = newEntry(k11, i11, interfaceC11337h);
                interfaceC11337hNewEntry.setValueReference(c11305k2);
                atomicReferenceArray.set(length, interfaceC11337hNewEntry);
                unlock();
                postWriteCleanup();
                return c11305k2;
            } catch (Throwable th2) {
                unlock();
                postWriteCleanup();
                throw th2;
            }
        }

        public InterfaceFutureC11769o loadAsync(K k11, int i11, C11305k c11305k, CacheLoader cacheLoader) {
            InterfaceFutureC11769o interfaceFutureC11769oM40749i = c11305k.m40749i(k11, cacheLoader);
            interfaceFutureC11769oM40749i.mo5612b(new RunnableC11287a(k11, i11, c11305k, interfaceFutureC11769oM40749i), AbstractC11771q.m41925a());
            return interfaceFutureC11769oM40749i;
        }

        public V loadSync(K k11, int i11, C11305k c11305k, CacheLoader cacheLoader) throws ExecutionException {
            return getAndRecordStats(k11, i11, c11305k, c11305k.m40749i(k11, cacheLoader));
        }

        /* JADX WARN: Multi-variable type inference failed */
        public V lockedGetOrLoad(K k11, int i11, CacheLoader cacheLoader) throws ExecutionException {
            C11305k c11305k;
            InterfaceC11313s valueReference;
            boolean z11;
            V v11;
            int i12 = i11;
            lock();
            try {
                long jMo40643a = this.map.f35010p.mo40643a();
                preWriteCleanup(jMo40643a);
                int i13 = this.count - 1;
                AtomicReferenceArray<InterfaceC11337h> atomicReferenceArray = this.table;
                int length = i12 & (atomicReferenceArray.length() - 1);
                InterfaceC11337h interfaceC11337h = atomicReferenceArray.get(length);
                InterfaceC11337h interfaceC11337hNewEntry = interfaceC11337h;
                while (true) {
                    c11305k = null;
                    if (interfaceC11337hNewEntry == null) {
                        valueReference = null;
                        break;
                    }
                    long j11 = jMo40643a;
                    Object key = interfaceC11337hNewEntry.getKey();
                    if (interfaceC11337hNewEntry.getHash() == i12 && key != null && this.map.f34999e.equivalent(k11, key)) {
                        valueReference = interfaceC11337hNewEntry.getValueReference();
                        if (valueReference.mo40730p()) {
                            z11 = false;
                        } else {
                            V v12 = (V) valueReference.get();
                            if (v12 == null) {
                                enqueueNotification(key, i12, v12, valueReference.mo40727c(), RemovalCause.COLLECTED);
                                i12 = i11;
                            } else {
                                if (!this.map.m40720s(interfaceC11337hNewEntry, j11)) {
                                    recordLockedRead(interfaceC11337hNewEntry, j11);
                                    this.statsCounter.mo40675a(1);
                                    unlock();
                                    postWriteCleanup();
                                    return v12;
                                }
                                i12 = i11;
                                enqueueNotification(key, i12, v12, valueReference.mo40727c(), RemovalCause.EXPIRED);
                            }
                            this.writeQueue.remove(interfaceC11337hNewEntry);
                            this.accessQueue.remove(interfaceC11337hNewEntry);
                            this.count = i13;
                        }
                    } else {
                        interfaceC11337hNewEntry = interfaceC11337hNewEntry.getNext();
                        jMo40643a = j11;
                    }
                }
                z11 = true;
                if (z11) {
                    c11305k = new C11305k();
                    if (interfaceC11337hNewEntry == null) {
                        interfaceC11337hNewEntry = newEntry(k11, i12, interfaceC11337h);
                        interfaceC11337hNewEntry.setValueReference(c11305k);
                        atomicReferenceArray.set(length, interfaceC11337hNewEntry);
                    } else {
                        interfaceC11337hNewEntry.setValueReference(c11305k);
                    }
                }
                unlock();
                postWriteCleanup();
                if (!z11) {
                    return (V) waitForLoadingValue(interfaceC11337hNewEntry, k11, valueReference);
                }
                try {
                    synchronized (interfaceC11337hNewEntry) {
                        v11 = (V) loadSync(k11, i12, c11305k, cacheLoader);
                    }
                    return v11;
                } finally {
                    this.statsCounter.mo40676b(1);
                }
            } catch (Throwable th2) {
                unlock();
                postWriteCleanup();
                throw th2;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @GuardedBy
        public InterfaceC11337h newEntry(K k11, int i11, @NullableDecl InterfaceC11337h interfaceC11337h) {
            return this.map.f35011q.newEntry(this, AbstractC11267o.m40615p(k11), i11, interfaceC11337h);
        }

        public AtomicReferenceArray<InterfaceC11337h> newEntryArray(int i11) {
            return new AtomicReferenceArray<>(i11);
        }

        public void postReadCleanup() {
            if ((this.readCount.incrementAndGet() & 63) == 0) {
                cleanUp();
            }
        }

        public void postWriteCleanup() {
            runUnlockedCleanup();
        }

        @GuardedBy
        public void preWriteCleanup(long j11) {
            runLockedCleanup(j11);
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x0088, code lost:
        
            unlock();
            postWriteCleanup();
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x008e, code lost:
        
            return null;
         */
        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public V put(K r13, int r14, V r15, boolean r16) {
            /*
                Method dump skipped, instructions count: 242
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.common.cache.LocalCache.Segment.put(java.lang.Object, int, java.lang.Object, boolean):java.lang.Object");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public boolean reclaimKey(InterfaceC11337h interfaceC11337h, int i11) throws Throwable {
            AtomicReferenceArray<InterfaceC11337h> atomicReferenceArray;
            int length;
            InterfaceC11337h interfaceC11337h2;
            InterfaceC11337h next;
            lock();
            try {
                atomicReferenceArray = this.table;
                length = (atomicReferenceArray.length() - 1) & i11;
                interfaceC11337h2 = atomicReferenceArray.get(length);
                next = interfaceC11337h2;
            } catch (Throwable th2) {
                th = th2;
            }
            while (next != null) {
                if (next == interfaceC11337h) {
                    this.modCount++;
                    InterfaceC11337h interfaceC11337hRemoveValueFromChain = removeValueFromChain(interfaceC11337h2, next, next.getKey(), i11, next.getValueReference().get(), next.getValueReference(), RemovalCause.COLLECTED);
                    int i12 = this.count - 1;
                    atomicReferenceArray.set(length, interfaceC11337hRemoveValueFromChain);
                    this.count = i12;
                    unlock();
                    postWriteCleanup();
                    return true;
                }
                int i13 = i11;
                try {
                    next = next.getNext();
                    i11 = i13;
                } catch (Throwable th3) {
                    th = th3;
                }
                th = th3;
                Throwable th4 = th;
                unlock();
                postWriteCleanup();
                throw th4;
            }
            unlock();
            postWriteCleanup();
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public boolean reclaimValue(K k11, int i11, InterfaceC11313s interfaceC11313s) throws Throwable {
            AtomicReferenceArray<InterfaceC11337h> atomicReferenceArray;
            int length;
            InterfaceC11337h interfaceC11337h;
            InterfaceC11337h next;
            lock();
            try {
                atomicReferenceArray = this.table;
                length = (atomicReferenceArray.length() - 1) & i11;
                interfaceC11337h = atomicReferenceArray.get(length);
                next = interfaceC11337h;
            } catch (Throwable th2) {
                th = th2;
            }
            while (next != null) {
                Object key = next.getKey();
                if (next.getHash() == i11 && key != null && this.map.f34999e.equivalent(k11, key)) {
                    if (next.getValueReference() != interfaceC11313s) {
                        unlock();
                        if (!isHeldByCurrentThread()) {
                            postWriteCleanup();
                        }
                        return false;
                    }
                    this.modCount++;
                    InterfaceC11337h interfaceC11337hRemoveValueFromChain = removeValueFromChain(interfaceC11337h, next, key, i11, interfaceC11313s.get(), interfaceC11313s, RemovalCause.COLLECTED);
                    int i12 = this.count - 1;
                    atomicReferenceArray.set(length, interfaceC11337hRemoveValueFromChain);
                    this.count = i12;
                    unlock();
                    if (!isHeldByCurrentThread()) {
                        postWriteCleanup();
                    }
                    return true;
                }
                int i13 = i11;
                InterfaceC11313s interfaceC11313s2 = interfaceC11313s;
                try {
                    next = next.getNext();
                    i11 = i13;
                    interfaceC11313s = interfaceC11313s2;
                } catch (Throwable th3) {
                    th = th3;
                }
                th = th3;
                Throwable th4 = th;
                unlock();
                if (isHeldByCurrentThread()) {
                    throw th4;
                }
                postWriteCleanup();
                throw th4;
            }
            unlock();
            if (!isHeldByCurrentThread()) {
                postWriteCleanup();
            }
            return false;
        }

        @GuardedBy
        public void recordLockedRead(InterfaceC11337h interfaceC11337h, long j11) {
            if (this.map.m40694C()) {
                interfaceC11337h.setAccessTime(j11);
            }
            this.accessQueue.add(interfaceC11337h);
        }

        public void recordRead(InterfaceC11337h interfaceC11337h, long j11) {
            if (this.map.m40694C()) {
                interfaceC11337h.setAccessTime(j11);
            }
            this.recencyQueue.add(interfaceC11337h);
        }

        @GuardedBy
        public void recordWrite(InterfaceC11337h interfaceC11337h, int i11, long j11) {
            drainRecencyQueue();
            this.totalWeight += i11;
            if (this.map.m40694C()) {
                interfaceC11337h.setAccessTime(j11);
            }
            if (this.map.m40696E()) {
                interfaceC11337h.setWriteTime(j11);
            }
            this.accessQueue.add(interfaceC11337h);
            this.writeQueue.add(interfaceC11337h);
        }

        @NullableDecl
        public V refresh(K k11, int i11, CacheLoader cacheLoader, boolean z11) {
            C11305k c11305kInsertLoadingValueReference = insertLoadingValueReference(k11, i11, z11);
            if (c11305kInsertLoadingValueReference == null) {
                return null;
            }
            InterfaceFutureC11769o interfaceFutureC11769oLoadAsync = loadAsync(k11, i11, c11305kInsertLoadingValueReference, cacheLoader);
            if (interfaceFutureC11769oLoadAsync.isDone()) {
                try {
                    return (V) AbstractC11777w.m41931a(interfaceFutureC11769oLoadAsync);
                } catch (Throwable unused) {
                }
            }
            return null;
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0038, code lost:
        
            r9 = r5.getValueReference();
            r8 = (V) r9.get();
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0040, code lost:
        
            if (r8 == null) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0042, code lost:
        
            r12 = com.google.common.cache.RemovalCause.EXPLICIT;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x0044, code lost:
        
            r10 = r12;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0046, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0047, code lost:
        
            r12 = r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x004e, code lost:
        
            if (r9.isActive() == false) goto L29;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0050, code lost:
        
            r12 = com.google.common.cache.RemovalCause.COLLECTED;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
        
            r11.modCount++;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x005b, code lost:
        
            r12 = removeValueFromChain(r4, r5, r6, r13, r8, r9, r10);
            r13 = r11.count - 1;
            r0.set(r1, r12);
            r11.count = r13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0068, code lost:
        
            unlock();
            postWriteCleanup();
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x006e, code lost:
        
            return r8;
         */
        /* JADX WARN: Multi-variable type inference failed */
        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public V remove(java.lang.Object r12, int r13) throws java.lang.Throwable {
            /*
                r11 = this;
                r11.lock()
                com.google.common.cache.LocalCache r0 = r11.map     // Catch: java.lang.Throwable -> L72
                com.google.common.base.u r0 = r0.f35010p     // Catch: java.lang.Throwable -> L72
                long r0 = r0.mo40643a()     // Catch: java.lang.Throwable -> L72
                r11.preWriteCleanup(r0)     // Catch: java.lang.Throwable -> L72
                java.util.concurrent.atomic.AtomicReferenceArray<com.google.common.cache.h> r0 = r11.table     // Catch: java.lang.Throwable -> L72
                int r1 = r0.length()     // Catch: java.lang.Throwable -> L72
                int r1 = r1 + (-1)
                r1 = r1 & r13
                java.lang.Object r2 = r0.get(r1)     // Catch: java.lang.Throwable -> L72
                r4 = r2
                com.google.common.cache.h r4 = (com.google.common.cache.InterfaceC11337h) r4     // Catch: java.lang.Throwable -> L72
                r5 = r4
            L1f:
                r2 = 0
                if (r5 == 0) goto L75
                java.lang.Object r6 = r5.getKey()     // Catch: java.lang.Throwable -> L72
                int r3 = r5.getHash()     // Catch: java.lang.Throwable -> L72
                if (r3 != r13) goto L7d
                if (r6 == 0) goto L7d
                com.google.common.cache.LocalCache r3 = r11.map     // Catch: java.lang.Throwable -> L72
                com.google.common.base.Equivalence r3 = r3.f34999e     // Catch: java.lang.Throwable -> L72
                boolean r3 = r3.equivalent(r12, r6)     // Catch: java.lang.Throwable -> L72
                if (r3 == 0) goto L7d
                com.google.common.cache.LocalCache$s r9 = r5.getValueReference()     // Catch: java.lang.Throwable -> L72
                java.lang.Object r8 = r9.get()     // Catch: java.lang.Throwable -> L72
                if (r8 == 0) goto L4a
                com.google.common.cache.RemovalCause r12 = com.google.common.cache.RemovalCause.EXPLICIT     // Catch: java.lang.Throwable -> L46
            L44:
                r10 = r12
                goto L53
            L46:
                r0 = move-exception
                r12 = r0
                r3 = r11
                goto L85
            L4a:
                boolean r12 = r9.isActive()     // Catch: java.lang.Throwable -> L72
                if (r12 == 0) goto L75
                com.google.common.cache.RemovalCause r12 = com.google.common.cache.RemovalCause.COLLECTED     // Catch: java.lang.Throwable -> L72
                goto L44
            L53:
                int r12 = r11.modCount     // Catch: java.lang.Throwable -> L72
                int r12 = r12 + 1
                r11.modCount = r12     // Catch: java.lang.Throwable -> L72
                r3 = r11
                r7 = r13
                com.google.common.cache.h r12 = r3.removeValueFromChain(r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L6f
                int r13 = r3.count     // Catch: java.lang.Throwable -> L6f
                int r13 = r13 + (-1)
                r0.set(r1, r12)     // Catch: java.lang.Throwable -> L6f
                r3.count = r13     // Catch: java.lang.Throwable -> L6f
                r11.unlock()
                r11.postWriteCleanup()
                return r8
            L6f:
                r0 = move-exception
            L70:
                r12 = r0
                goto L85
            L72:
                r0 = move-exception
                r3 = r11
                goto L70
            L75:
                r3 = r11
                r11.unlock()
                r11.postWriteCleanup()
                return r2
            L7d:
                r3 = r11
                r7 = r13
                com.google.common.cache.h r5 = r5.getNext()     // Catch: java.lang.Throwable -> L6f
                r13 = r7
                goto L1f
            L85:
                r11.unlock()
                r11.postWriteCleanup()
                throw r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.common.cache.LocalCache.Segment.remove(java.lang.Object, int):java.lang.Object");
        }

        /* JADX WARN: Multi-variable type inference failed */
        @GuardedBy
        public void removeCollectedEntry(InterfaceC11337h interfaceC11337h) {
            enqueueNotification(interfaceC11337h.getKey(), interfaceC11337h.getHash(), interfaceC11337h.getValueReference().get(), interfaceC11337h.getValueReference().mo40727c(), RemovalCause.COLLECTED);
            this.writeQueue.remove(interfaceC11337h);
            this.accessQueue.remove(interfaceC11337h);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @VisibleForTesting
        @GuardedBy
        public boolean removeEntry(InterfaceC11337h interfaceC11337h, int i11, RemovalCause removalCause) {
            AtomicReferenceArray<InterfaceC11337h> atomicReferenceArray = this.table;
            int length = (atomicReferenceArray.length() - 1) & i11;
            InterfaceC11337h interfaceC11337h2 = atomicReferenceArray.get(length);
            for (InterfaceC11337h next = interfaceC11337h2; next != null; next = next.getNext()) {
                if (next == interfaceC11337h) {
                    this.modCount++;
                    InterfaceC11337h interfaceC11337hRemoveValueFromChain = removeValueFromChain(interfaceC11337h2, next, next.getKey(), i11, next.getValueReference().get(), next.getValueReference(), removalCause);
                    int i12 = this.count - 1;
                    atomicReferenceArray.set(length, interfaceC11337hRemoveValueFromChain);
                    this.count = i12;
                    return true;
                }
            }
            return false;
        }

        @NullableDecl
        @GuardedBy
        public InterfaceC11337h removeEntryFromChain(InterfaceC11337h interfaceC11337h, InterfaceC11337h interfaceC11337h2) {
            int i11 = this.count;
            InterfaceC11337h next = interfaceC11337h2.getNext();
            while (interfaceC11337h != interfaceC11337h2) {
                InterfaceC11337h interfaceC11337hCopyEntry = copyEntry(interfaceC11337h, next);
                if (interfaceC11337hCopyEntry != null) {
                    next = interfaceC11337hCopyEntry;
                } else {
                    removeCollectedEntry(interfaceC11337h);
                    i11--;
                }
                interfaceC11337h = interfaceC11337h.getNext();
            }
            this.count = i11;
            return next;
        }

        public boolean removeLoadingValue(K k11, int i11, C11305k c11305k) {
            lock();
            try {
                AtomicReferenceArray<InterfaceC11337h> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i11;
                InterfaceC11337h interfaceC11337h = atomicReferenceArray.get(length);
                InterfaceC11337h next = interfaceC11337h;
                while (true) {
                    if (next == null) {
                        break;
                    }
                    Object key = next.getKey();
                    if (next.getHash() != i11 || key == null || !this.map.f34999e.equivalent(k11, key)) {
                        next = next.getNext();
                    } else if (next.getValueReference() == c11305k) {
                        if (c11305k.isActive()) {
                            next.setValueReference(c11305k.m40748h());
                        } else {
                            atomicReferenceArray.set(length, removeEntryFromChain(interfaceC11337h, next));
                        }
                        unlock();
                        postWriteCleanup();
                        return true;
                    }
                }
                unlock();
                postWriteCleanup();
                return false;
            } catch (Throwable th2) {
                unlock();
                postWriteCleanup();
                throw th2;
            }
        }

        @NullableDecl
        @GuardedBy
        public InterfaceC11337h removeValueFromChain(InterfaceC11337h interfaceC11337h, InterfaceC11337h interfaceC11337h2, @NullableDecl K k11, int i11, V v11, InterfaceC11313s interfaceC11313s, RemovalCause removalCause) {
            enqueueNotification(k11, i11, v11, interfaceC11313s.mo40727c(), removalCause);
            this.writeQueue.remove(interfaceC11337h2);
            this.accessQueue.remove(interfaceC11337h2);
            if (!interfaceC11313s.mo40730p()) {
                return removeEntryFromChain(interfaceC11337h, interfaceC11337h2);
            }
            interfaceC11313s.mo40726b(null);
            return interfaceC11337h;
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x006f, code lost:
        
            return false;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean replace(K r17, int r18, V r19, V r20) {
            /*
                r16 = this;
                r1 = r16
                r3 = r18
                r1.lock()
                com.google.common.cache.LocalCache r0 = r1.map     // Catch: java.lang.Throwable -> L67
                com.google.common.base.u r0 = r0.f35010p     // Catch: java.lang.Throwable -> L67
                long r7 = r0.mo40643a()     // Catch: java.lang.Throwable -> L67
                r1.preWriteCleanup(r7)     // Catch: java.lang.Throwable -> L67
                java.util.concurrent.atomic.AtomicReferenceArray<com.google.common.cache.h> r0 = r1.table     // Catch: java.lang.Throwable -> L67
                int r2 = r0.length()     // Catch: java.lang.Throwable -> L67
                r9 = 1
                int r2 = r2 - r9
                r10 = r3 & r2
                java.lang.Object r2 = r0.get(r10)     // Catch: java.lang.Throwable -> L67
                com.google.common.cache.h r2 = (com.google.common.cache.InterfaceC11337h) r2     // Catch: java.lang.Throwable -> L67
                r4 = r2
            L23:
                r11 = 0
                if (r4 == 0) goto L69
                r5 = r4
                java.lang.Object r4 = r5.getKey()     // Catch: java.lang.Throwable -> L67
                int r6 = r5.getHash()     // Catch: java.lang.Throwable -> L67
                if (r6 != r3) goto La9
                if (r4 == 0) goto La9
                com.google.common.cache.LocalCache r6 = r1.map     // Catch: java.lang.Throwable -> L67
                com.google.common.base.Equivalence r6 = r6.f34999e     // Catch: java.lang.Throwable -> L67
                r12 = r17
                boolean r6 = r6.equivalent(r12, r4)     // Catch: java.lang.Throwable -> L67
                if (r6 == 0) goto La9
                r13 = r7
                com.google.common.cache.LocalCache$s r7 = r5.getValueReference()     // Catch: java.lang.Throwable -> L67
                java.lang.Object r6 = r7.get()     // Catch: java.lang.Throwable -> L67
                if (r6 != 0) goto L70
                boolean r8 = r7.isActive()     // Catch: java.lang.Throwable -> L67
                if (r8 == 0) goto L69
                int r8 = r1.modCount     // Catch: java.lang.Throwable -> L67
                int r8 = r8 + r9
                r1.modCount = r8     // Catch: java.lang.Throwable -> L67
                com.google.common.cache.RemovalCause r8 = com.google.common.cache.RemovalCause.COLLECTED     // Catch: java.lang.Throwable -> L67
                r15 = r5
                r5 = r3
                r3 = r15
                com.google.common.cache.h r2 = r1.removeValueFromChain(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L67
                int r3 = r1.count     // Catch: java.lang.Throwable -> L67
                int r3 = r3 - r9
                r0.set(r10, r2)     // Catch: java.lang.Throwable -> L67
                r1.count = r3     // Catch: java.lang.Throwable -> L67
                goto L69
            L67:
                r0 = move-exception
                goto Lba
            L69:
                r1.unlock()
                r1.postWriteCleanup()
                return r11
            L70:
                r0 = r5
                r4 = r6
                com.google.common.cache.LocalCache r2 = r1.map     // Catch: java.lang.Throwable -> L67
                com.google.common.base.Equivalence r2 = r2.f35000f     // Catch: java.lang.Throwable -> L67
                r3 = r19
                boolean r2 = r2.equivalent(r3, r4)     // Catch: java.lang.Throwable -> L67
                if (r2 == 0) goto La4
                int r2 = r1.modCount     // Catch: java.lang.Throwable -> L67
                int r2 = r2 + r9
                r1.modCount = r2     // Catch: java.lang.Throwable -> L67
                int r5 = r7.mo40727c()     // Catch: java.lang.Throwable -> L67
                com.google.common.cache.RemovalCause r6 = com.google.common.cache.RemovalCause.REPLACED     // Catch: java.lang.Throwable -> L67
                r3 = r18
                r2 = r12
                r1.enqueueNotification(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L67
                r1 = r16
                r3 = r17
                r4 = r20
                r2 = r0
                r5 = r13
                r1.setValue(r2, r3, r4, r5)     // Catch: java.lang.Throwable -> L67
                r1.evictEntries(r2)     // Catch: java.lang.Throwable -> L67
                r1.unlock()
                r1.postWriteCleanup()
                return r9
            La4:
                r2 = r0
                r1.recordLockedRead(r2, r13)     // Catch: java.lang.Throwable -> L67
                goto L69
            La9:
                r3 = r19
                r4 = r2
                r2 = r5
                r13 = r7
                com.google.common.cache.h r2 = r2.getNext()     // Catch: java.lang.Throwable -> L67
                r3 = r4
                r4 = r2
                r2 = r3
                r3 = r18
                r7 = r13
                goto L23
            Lba:
                r1.unlock()
                r1.postWriteCleanup()
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.common.cache.LocalCache.Segment.replace(java.lang.Object, int, java.lang.Object, java.lang.Object):boolean");
        }

        public void runLockedCleanup(long j11) {
            if (tryLock()) {
                try {
                    drainReferenceQueues();
                    expireEntries(j11);
                    this.readCount.set(0);
                } finally {
                    unlock();
                }
            }
        }

        public void runUnlockedCleanup() {
            if (isHeldByCurrentThread()) {
                return;
            }
            this.map.m40724z();
        }

        public V scheduleRefresh(InterfaceC11337h interfaceC11337h, K k11, int i11, V v11, long j11, CacheLoader cacheLoader) {
            V vRefresh;
            return (!this.map.m40698G() || j11 - interfaceC11337h.getWriteTime() <= this.map.f35007m || interfaceC11337h.getValueReference().mo40730p() || (vRefresh = refresh(k11, i11, cacheLoader, true)) == null) ? v11 : vRefresh;
        }

        @GuardedBy
        public void setValue(InterfaceC11337h interfaceC11337h, K k11, V v11, long j11) {
            InterfaceC11313s valueReference = interfaceC11337h.getValueReference();
            int iWeigh = this.map.f35004j.weigh(k11, v11);
            AbstractC11267o.m40621v(iWeigh >= 0, "Weights must be non-negative");
            interfaceC11337h.setValueReference(this.map.f35002h.referenceValue(this, interfaceC11337h, v11, iWeigh));
            recordWrite(interfaceC11337h, iWeigh, j11);
            valueReference.mo40726b(v11);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public boolean storeLoadedValue(K k11, int i11, C11305k c11305k, V v11) {
            lock();
            try {
                long jMo40643a = this.map.f35010p.mo40643a();
                preWriteCleanup(jMo40643a);
                int i12 = this.count + 1;
                if (i12 > this.threshold) {
                    expand();
                    i12 = this.count + 1;
                }
                AtomicReferenceArray<InterfaceC11337h> atomicReferenceArray = this.table;
                int length = i11 & (atomicReferenceArray.length() - 1);
                InterfaceC11337h interfaceC11337h = atomicReferenceArray.get(length);
                InterfaceC11337h next = interfaceC11337h;
                while (true) {
                    if (next == null) {
                        this.modCount++;
                        InterfaceC11337h interfaceC11337hNewEntry = newEntry(k11, i11, interfaceC11337h);
                        setValue(interfaceC11337hNewEntry, k11, v11, jMo40643a);
                        atomicReferenceArray.set(length, interfaceC11337hNewEntry);
                        this.count = i12;
                        evictEntries(interfaceC11337hNewEntry);
                        break;
                    }
                    Object key = next.getKey();
                    if (next.getHash() == i11 && key != null && this.map.f34999e.equivalent(k11, key)) {
                        InterfaceC11313s valueReference = next.getValueReference();
                        Object obj = valueReference.get();
                        if (c11305k != valueReference && (obj != null || valueReference == LocalCache.f34993x)) {
                            enqueueNotification(k11, i11, v11, 0, RemovalCause.REPLACED);
                            unlock();
                            postWriteCleanup();
                            return false;
                        }
                        this.modCount++;
                        if (c11305k.isActive()) {
                            enqueueNotification(k11, i11, obj, c11305k.mo40727c(), obj == null ? RemovalCause.COLLECTED : RemovalCause.REPLACED);
                            i12--;
                        }
                        InterfaceC11337h interfaceC11337h2 = next;
                        setValue(interfaceC11337h2, k11, v11, jMo40643a);
                        this.count = i12;
                        evictEntries(interfaceC11337h2);
                    } else {
                        next = next.getNext();
                    }
                }
                unlock();
                postWriteCleanup();
                return true;
            } catch (Throwable th2) {
                unlock();
                postWriteCleanup();
                throw th2;
            }
        }

        public void tryDrainReferenceQueues() {
            if (tryLock()) {
                try {
                    drainReferenceQueues();
                } finally {
                    unlock();
                }
            }
        }

        public void tryExpireEntries(long j11) {
            if (tryLock()) {
                try {
                    expireEntries(j11);
                } finally {
                    unlock();
                }
            }
        }

        public V waitForLoadingValue(InterfaceC11337h interfaceC11337h, K k11, InterfaceC11313s interfaceC11313s) throws ExecutionException {
            if (!interfaceC11313s.mo40730p()) {
                throw new AssertionError();
            }
            AbstractC11267o.m40624y(!Thread.holdsLock(interfaceC11337h), "Recursive load of: %s", k11);
            try {
                V v11 = (V) interfaceC11313s.mo40729e();
                if (v11 != null) {
                    recordRead(interfaceC11337h, this.map.f35010p.mo40643a());
                    return v11;
                }
                String strValueOf = String.valueOf(k11);
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 35);
                sb2.append("CacheLoader returned null for key ");
                sb2.append(strValueOf);
                sb2.append(".");
                throw new CacheLoader.InvalidCacheLoadException(sb2.toString());
            } finally {
                this.statsCounter.mo40676b(1);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NullableDecl
        public V get(Object obj, int i11) {
            try {
                if (this.count != 0) {
                    long jMo40643a = this.map.f35010p.mo40643a();
                    InterfaceC11337h liveEntry = getLiveEntry(obj, i11, jMo40643a);
                    if (liveEntry == null) {
                        postReadCleanup();
                        return null;
                    }
                    Object obj2 = liveEntry.getValueReference().get();
                    if (obj2 != null) {
                        recordRead(liveEntry, jMo40643a);
                        V v11 = (V) scheduleRefresh(liveEntry, liveEntry.getKey(), i11, obj2, jMo40643a, this.map.f35013s);
                        postReadCleanup();
                        return v11;
                    }
                    tryDrainReferenceQueues();
                }
                postReadCleanup();
                return null;
            } catch (Throwable th2) {
                postReadCleanup();
                throw th2;
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0038, code lost:
        
            r10 = r6.getValueReference();
            r9 = r10.get();
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0048, code lost:
        
            if (r12.map.f35000f.equivalent(r15, r9) == false) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x004a, code lost:
        
            r13 = com.google.common.cache.RemovalCause.EXPLICIT;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x004c, code lost:
        
            r11 = r13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x004e, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x004f, code lost:
        
            r13 = r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0052, code lost:
        
            if (r9 != null) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0058, code lost:
        
            if (r10.isActive() == false) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x005a, code lost:
        
            r13 = com.google.common.cache.RemovalCause.COLLECTED;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x005d, code lost:
        
            r12.modCount++;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0064, code lost:
        
            r13 = removeValueFromChain(r5, r6, r7, r14, r9, r10, r11);
            r14 = r12.count - 1;
            r0.set(r1, r13);
            r12.count = r14;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0072, code lost:
        
            if (r11 != com.google.common.cache.RemovalCause.EXPLICIT) goto L26;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0075, code lost:
        
            r2 = false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x0076, code lost:
        
            unlock();
            postWriteCleanup();
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x007c, code lost:
        
            return r2;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean remove(java.lang.Object r13, int r14, java.lang.Object r15) throws java.lang.Throwable {
            /*
                r12 = this;
                r12.lock()
                com.google.common.cache.LocalCache r0 = r12.map     // Catch: java.lang.Throwable -> L80
                com.google.common.base.u r0 = r0.f35010p     // Catch: java.lang.Throwable -> L80
                long r0 = r0.mo40643a()     // Catch: java.lang.Throwable -> L80
                r12.preWriteCleanup(r0)     // Catch: java.lang.Throwable -> L80
                java.util.concurrent.atomic.AtomicReferenceArray<com.google.common.cache.h> r0 = r12.table     // Catch: java.lang.Throwable -> L80
                int r1 = r0.length()     // Catch: java.lang.Throwable -> L80
                r2 = 1
                int r1 = r1 - r2
                r1 = r1 & r14
                java.lang.Object r3 = r0.get(r1)     // Catch: java.lang.Throwable -> L80
                r5 = r3
                com.google.common.cache.h r5 = (com.google.common.cache.InterfaceC11337h) r5     // Catch: java.lang.Throwable -> L80
                r6 = r5
            L1f:
                r3 = 0
                if (r6 == 0) goto L92
                java.lang.Object r7 = r6.getKey()     // Catch: java.lang.Throwable -> L80
                int r4 = r6.getHash()     // Catch: java.lang.Throwable -> L80
                if (r4 != r14) goto L8a
                if (r7 == 0) goto L8a
                com.google.common.cache.LocalCache r4 = r12.map     // Catch: java.lang.Throwable -> L80
                com.google.common.base.Equivalence r4 = r4.f34999e     // Catch: java.lang.Throwable -> L80
                boolean r4 = r4.equivalent(r13, r7)     // Catch: java.lang.Throwable -> L80
                if (r4 == 0) goto L8a
                com.google.common.cache.LocalCache$s r10 = r6.getValueReference()     // Catch: java.lang.Throwable -> L80
                java.lang.Object r9 = r10.get()     // Catch: java.lang.Throwable -> L80
                com.google.common.cache.LocalCache r13 = r12.map     // Catch: java.lang.Throwable -> L80
                com.google.common.base.Equivalence r13 = r13.f35000f     // Catch: java.lang.Throwable -> L80
                boolean r13 = r13.equivalent(r15, r9)     // Catch: java.lang.Throwable -> L80
                if (r13 == 0) goto L52
                com.google.common.cache.RemovalCause r13 = com.google.common.cache.RemovalCause.EXPLICIT     // Catch: java.lang.Throwable -> L4e
            L4c:
                r11 = r13
                goto L5d
            L4e:
                r0 = move-exception
                r13 = r0
                r4 = r12
                goto L94
            L52:
                if (r9 != 0) goto L92
                boolean r13 = r10.isActive()     // Catch: java.lang.Throwable -> L80
                if (r13 == 0) goto L92
                com.google.common.cache.RemovalCause r13 = com.google.common.cache.RemovalCause.COLLECTED     // Catch: java.lang.Throwable -> L80
                goto L4c
            L5d:
                int r13 = r12.modCount     // Catch: java.lang.Throwable -> L80
                int r13 = r13 + r2
                r12.modCount = r13     // Catch: java.lang.Throwable -> L80
                r4 = r12
                r8 = r14
                com.google.common.cache.h r13 = r4.removeValueFromChain(r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L7d
                int r14 = r4.count     // Catch: java.lang.Throwable -> L7d
                int r14 = r14 - r2
                r0.set(r1, r13)     // Catch: java.lang.Throwable -> L7d
                r4.count = r14     // Catch: java.lang.Throwable -> L7d
                com.google.common.cache.RemovalCause r13 = com.google.common.cache.RemovalCause.EXPLICIT     // Catch: java.lang.Throwable -> L7d
                if (r11 != r13) goto L75
                goto L76
            L75:
                r2 = 0
            L76:
                r12.unlock()
                r12.postWriteCleanup()
                return r2
            L7d:
                r0 = move-exception
            L7e:
                r13 = r0
                goto L94
            L80:
                r0 = move-exception
                r4 = r12
                goto L7e
            L83:
                r12.unlock()
                r12.postWriteCleanup()
                return r3
            L8a:
                r4 = r12
                r8 = r14
                com.google.common.cache.h r6 = r6.getNext()     // Catch: java.lang.Throwable -> L7d
                r14 = r8
                goto L1f
            L92:
                r4 = r12
                goto L83
            L94:
                r12.unlock()
                r12.postWriteCleanup()
                throw r13
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.common.cache.LocalCache.Segment.remove(java.lang.Object, int, java.lang.Object):boolean");
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x006c, code lost:
        
            return null;
         */
        /* JADX WARN: Multi-variable type inference failed */
        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public V replace(K r14, int r15, V r16) {
            /*
                r13 = this;
                r13.lock()
                com.google.common.cache.LocalCache r0 = r13.map     // Catch: java.lang.Throwable -> L63
                com.google.common.base.u r0 = r0.f35010p     // Catch: java.lang.Throwable -> L63
                long r7 = r0.mo40643a()     // Catch: java.lang.Throwable -> L63
                r13.preWriteCleanup(r7)     // Catch: java.lang.Throwable -> L63
                java.util.concurrent.atomic.AtomicReferenceArray<com.google.common.cache.h> r0 = r13.table     // Catch: java.lang.Throwable -> L63
                int r1 = r0.length()     // Catch: java.lang.Throwable -> L63
                int r1 = r1 + (-1)
                r9 = r15 & r1
                java.lang.Object r1 = r0.get(r9)     // Catch: java.lang.Throwable -> L63
                r2 = r1
                com.google.common.cache.h r2 = (com.google.common.cache.InterfaceC11337h) r2     // Catch: java.lang.Throwable -> L63
                r1 = r2
            L20:
                r10 = 0
                if (r1 == 0) goto L66
                java.lang.Object r4 = r1.getKey()     // Catch: java.lang.Throwable -> L63
                int r5 = r1.getHash()     // Catch: java.lang.Throwable -> L63
                if (r5 != r15) goto L95
                if (r4 == 0) goto L95
                com.google.common.cache.LocalCache r5 = r13.map     // Catch: java.lang.Throwable -> L63
                com.google.common.base.Equivalence r5 = r5.f34999e     // Catch: java.lang.Throwable -> L63
                boolean r5 = r5.equivalent(r14, r4)     // Catch: java.lang.Throwable -> L63
                if (r5 == 0) goto L95
                r11 = r7
                com.google.common.cache.LocalCache$s r7 = r1.getValueReference()     // Catch: java.lang.Throwable -> L63
                java.lang.Object r6 = r7.get()     // Catch: java.lang.Throwable -> L63
                if (r6 != 0) goto L6d
                boolean r14 = r7.isActive()     // Catch: java.lang.Throwable -> L63
                if (r14 == 0) goto L66
                int r14 = r13.modCount     // Catch: java.lang.Throwable -> L63
                int r14 = r14 + 1
                r13.modCount = r14     // Catch: java.lang.Throwable -> L63
                com.google.common.cache.RemovalCause r8 = com.google.common.cache.RemovalCause.COLLECTED     // Catch: java.lang.Throwable -> L63
                r5 = r15
                r3 = r1
                r1 = r13
                com.google.common.cache.h r14 = r1.removeValueFromChain(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L63
                int r2 = r13.count     // Catch: java.lang.Throwable -> L63
                int r2 = r2 + (-1)
                r0.set(r9, r14)     // Catch: java.lang.Throwable -> L63
                r13.count = r2     // Catch: java.lang.Throwable -> L63
                goto L66
            L63:
                r0 = move-exception
                r14 = r0
                goto La0
            L66:
                r13.unlock()
                r13.postWriteCleanup()
                return r10
            L6d:
                r0 = r1
                r4 = r6
                int r2 = r13.modCount     // Catch: java.lang.Throwable -> L63
                int r2 = r2 + 1
                r13.modCount = r2     // Catch: java.lang.Throwable -> L63
                int r5 = r7.mo40727c()     // Catch: java.lang.Throwable -> L63
                com.google.common.cache.RemovalCause r6 = com.google.common.cache.RemovalCause.REPLACED     // Catch: java.lang.Throwable -> L63
                r1 = r13
                r2 = r14
                r3 = r15
                r1.enqueueNotification(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L63
                r7 = r4
                r1 = r13
                r3 = r14
                r4 = r16
                r2 = r0
                r5 = r11
                r1.setValue(r2, r3, r4, r5)     // Catch: java.lang.Throwable -> L63
                r13.evictEntries(r2)     // Catch: java.lang.Throwable -> L63
                r13.unlock()
                r13.postWriteCleanup()
                return r7
            L95:
                r3 = r2
                r5 = r7
                r2 = r1
                com.google.common.cache.h r2 = r2.getNext()     // Catch: java.lang.Throwable -> L63
                r1 = r2
                r2 = r3
                r7 = r5
                goto L20
            La0:
                r13.unlock()
                r13.postWriteCleanup()
                throw r14
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.common.cache.LocalCache.Segment.replace(java.lang.Object, int, java.lang.Object):java.lang.Object");
        }
    }
}
