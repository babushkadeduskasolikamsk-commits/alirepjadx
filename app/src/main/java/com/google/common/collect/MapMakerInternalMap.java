package com.google.common.collect;

import android.support.v4.media.AbstractC0272a;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.AbstractC11267o;
import com.google.common.base.Equivalence;
import com.google.common.collect.MapMaker;
import com.google.common.collect.MapMakerInternalMap.InterfaceC11470h;
import com.google.common.collect.MapMakerInternalMap.Segment;
import com.google.common.primitives.Ints;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.concurrent.GuardedBy;
import com.google.j2objc.annotations.Weak;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import p315j$.util.concurrent.ConcurrentMap;

@GwtIncompatible
/* loaded from: classes.dex */
class MapMakerInternalMap<K, V, E extends InterfaceC11470h, S extends Segment<K, V, E, S>> extends AbstractMap<K, V> implements ConcurrentMap<K, V>, Serializable, p315j$.util.concurrent.ConcurrentMap {
    static final long CLEANUP_EXECUTOR_DELAY_SECS = 60;
    static final int CONTAINS_VALUE_RETRIES = 3;
    static final int DRAIN_MAX = 16;
    static final int DRAIN_THRESHOLD = 63;
    static final int MAXIMUM_CAPACITY = 1073741824;
    static final int MAX_SEGMENTS = 65536;
    static final InterfaceC11484v UNSET_WEAK_VALUE_REFERENCE = new C11463a();
    private static final long serialVersionUID = 5;
    final int concurrencyLevel;
    final transient InterfaceC11471i entryHelper;

    @NullableDecl
    transient Set<Map.Entry<K, V>> entrySet;
    final Equivalence keyEquivalence;

    @NullableDecl
    transient Set<K> keySet;
    final transient int segmentMask;
    final transient int segmentShift;
    final transient Segment<K, V, E, S>[] segments;

    @NullableDecl
    transient Collection<V> values;

    /* loaded from: classes5.dex */
    public static final class SerializationProxy<K, V> extends AbstractSerializationProxy<K, V> {
        private static final long serialVersionUID = 3;

        public SerializationProxy(Strength strength, Strength strength2, Equivalence equivalence, Equivalence equivalence2, int i11, ConcurrentMap<K, V> concurrentMap) {
            super(strength, strength2, equivalence, equivalence2, i11, concurrentMap);
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            this.delegate = readMapMaker(objectInputStream).m41125i();
            readEntries(objectInputStream);
        }

        private Object readResolve() {
            return this.delegate;
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.defaultWriteObject();
            writeMapTo(objectOutputStream);
        }
    }

    /* loaded from: classes5.dex */
    public enum Strength {
        STRONG { // from class: com.google.common.collect.MapMakerInternalMap.Strength.1
            @Override // com.google.common.collect.MapMakerInternalMap.Strength
            public Equivalence defaultEquivalence() {
                return Equivalence.equals();
            }
        },
        WEAK { // from class: com.google.common.collect.MapMakerInternalMap.Strength.2
            @Override // com.google.common.collect.MapMakerInternalMap.Strength
            public Equivalence defaultEquivalence() {
                return Equivalence.identity();
            }
        };

        public abstract Equivalence defaultEquivalence();

        /* synthetic */ Strength(C11463a c11463a) {
            this();
        }
    }

    /* loaded from: classes5.dex */
    public static final class StrongKeyDummyValueSegment<K> extends Segment<K, MapMaker.Dummy, C11475m, StrongKeyDummyValueSegment<K>> {
        public StrongKeyDummyValueSegment(MapMakerInternalMap<K, MapMaker.Dummy, C11475m, StrongKeyDummyValueSegment<K>> mapMakerInternalMap, int i11, int i12) {
            super(mapMakerInternalMap, i11, i12);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public StrongKeyDummyValueSegment<K> self() {
            return this;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public C11475m castForTesting(InterfaceC11470h interfaceC11470h) {
            return (C11475m) interfaceC11470h;
        }
    }

    /* loaded from: classes5.dex */
    public static final class StrongKeyStrongValueSegment<K, V> extends Segment<K, V, C11476n, StrongKeyStrongValueSegment<K, V>> {
        public StrongKeyStrongValueSegment(MapMakerInternalMap<K, V, C11476n, StrongKeyStrongValueSegment<K, V>> mapMakerInternalMap, int i11, int i12) {
            super(mapMakerInternalMap, i11, i12);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public StrongKeyStrongValueSegment<K, V> self() {
            return this;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public C11476n castForTesting(InterfaceC11470h interfaceC11470h) {
            return (C11476n) interfaceC11470h;
        }
    }

    /* loaded from: classes5.dex */
    public static final class StrongKeyWeakValueSegment<K, V> extends Segment<K, V, C11477o, StrongKeyWeakValueSegment<K, V>> {
        private final ReferenceQueue<V> queueForValues;

        public StrongKeyWeakValueSegment(MapMakerInternalMap<K, V, C11477o, StrongKeyWeakValueSegment<K, V>> mapMakerInternalMap, int i11, int i12) {
            super(mapMakerInternalMap, i11, i12);
            this.queueForValues = new ReferenceQueue<>();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public ReferenceQueue<V> getValueReferenceQueueForTesting() {
            return this.queueForValues;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public InterfaceC11484v getWeakValueReferenceForTesting(InterfaceC11470h interfaceC11470h) {
            return castForTesting(interfaceC11470h).getValueReference();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void maybeClearReferenceQueues() {
            clearReferenceQueue(this.queueForValues);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void maybeDrainReferenceQueues() {
            drainValueReferenceQueue(this.queueForValues);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public InterfaceC11484v newWeakValueReferenceForTesting(InterfaceC11470h interfaceC11470h, V v11) {
            return new C11485w(this.queueForValues, v11, castForTesting(interfaceC11470h));
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public StrongKeyWeakValueSegment<K, V> self() {
            return this;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void setWeakValueReferenceForTesting(InterfaceC11470h interfaceC11470h, InterfaceC11484v interfaceC11484v) {
            C11477o c11477oCastForTesting = castForTesting(interfaceC11470h);
            InterfaceC11484v interfaceC11484v2 = c11477oCastForTesting.f35368d;
            c11477oCastForTesting.f35368d = interfaceC11484v;
            interfaceC11484v2.clear();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public C11477o castForTesting(InterfaceC11470h interfaceC11470h) {
            return (C11477o) interfaceC11470h;
        }
    }

    /* loaded from: classes5.dex */
    public static final class WeakKeyDummyValueSegment<K> extends Segment<K, MapMaker.Dummy, C11480r, WeakKeyDummyValueSegment<K>> {
        private final ReferenceQueue<K> queueForKeys;

        public WeakKeyDummyValueSegment(MapMakerInternalMap<K, MapMaker.Dummy, C11480r, WeakKeyDummyValueSegment<K>> mapMakerInternalMap, int i11, int i12) {
            super(mapMakerInternalMap, i11, i12);
            this.queueForKeys = new ReferenceQueue<>();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public ReferenceQueue<K> getKeyReferenceQueueForTesting() {
            return this.queueForKeys;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void maybeClearReferenceQueues() {
            clearReferenceQueue(this.queueForKeys);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void maybeDrainReferenceQueues() {
            drainKeyReferenceQueue(this.queueForKeys);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public WeakKeyDummyValueSegment<K> self() {
            return this;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public C11480r castForTesting(InterfaceC11470h interfaceC11470h) {
            return (C11480r) interfaceC11470h;
        }
    }

    /* loaded from: classes5.dex */
    public static final class WeakKeyStrongValueSegment<K, V> extends Segment<K, V, C11481s, WeakKeyStrongValueSegment<K, V>> {
        private final ReferenceQueue<K> queueForKeys;

        public WeakKeyStrongValueSegment(MapMakerInternalMap<K, V, C11481s, WeakKeyStrongValueSegment<K, V>> mapMakerInternalMap, int i11, int i12) {
            super(mapMakerInternalMap, i11, i12);
            this.queueForKeys = new ReferenceQueue<>();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public ReferenceQueue<K> getKeyReferenceQueueForTesting() {
            return this.queueForKeys;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void maybeClearReferenceQueues() {
            clearReferenceQueue(this.queueForKeys);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void maybeDrainReferenceQueues() {
            drainKeyReferenceQueue(this.queueForKeys);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public WeakKeyStrongValueSegment<K, V> self() {
            return this;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public C11481s castForTesting(InterfaceC11470h interfaceC11470h) {
            return (C11481s) interfaceC11470h;
        }
    }

    /* loaded from: classes5.dex */
    public static final class WeakKeyWeakValueSegment<K, V> extends Segment<K, V, C11482t, WeakKeyWeakValueSegment<K, V>> {
        private final ReferenceQueue<K> queueForKeys;
        private final ReferenceQueue<V> queueForValues;

        public WeakKeyWeakValueSegment(MapMakerInternalMap<K, V, C11482t, WeakKeyWeakValueSegment<K, V>> mapMakerInternalMap, int i11, int i12) {
            super(mapMakerInternalMap, i11, i12);
            this.queueForKeys = new ReferenceQueue<>();
            this.queueForValues = new ReferenceQueue<>();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public ReferenceQueue<K> getKeyReferenceQueueForTesting() {
            return this.queueForKeys;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public ReferenceQueue<V> getValueReferenceQueueForTesting() {
            return this.queueForValues;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public InterfaceC11484v getWeakValueReferenceForTesting(InterfaceC11470h interfaceC11470h) {
            return castForTesting(interfaceC11470h).getValueReference();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void maybeClearReferenceQueues() {
            clearReferenceQueue(this.queueForKeys);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void maybeDrainReferenceQueues() {
            drainKeyReferenceQueue(this.queueForKeys);
            drainValueReferenceQueue(this.queueForValues);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public InterfaceC11484v newWeakValueReferenceForTesting(InterfaceC11470h interfaceC11470h, V v11) {
            return new C11485w(this.queueForValues, v11, castForTesting(interfaceC11470h));
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public WeakKeyWeakValueSegment<K, V> self() {
            return this;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void setWeakValueReferenceForTesting(InterfaceC11470h interfaceC11470h, InterfaceC11484v interfaceC11484v) {
            C11482t c11482tCastForTesting = castForTesting(interfaceC11470h);
            InterfaceC11484v interfaceC11484v2 = c11482tCastForTesting.f35374c;
            c11482tCastForTesting.f35374c = interfaceC11484v;
            interfaceC11484v2.clear();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public C11482t castForTesting(InterfaceC11470h interfaceC11470h) {
            return (C11482t) interfaceC11470h;
        }
    }

    /* renamed from: com.google.common.collect.MapMakerInternalMap$a */
    /* loaded from: classes5.dex */
    public class C11463a implements InterfaceC11484v {
        @Override // com.google.common.collect.MapMakerInternalMap.InterfaceC11484v
        /* renamed from: a */
        public /* bridge */ /* synthetic */ InterfaceC11470h mo41129a() {
            m41132d();
            return null;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InterfaceC11484v
        /* renamed from: b */
        public /* bridge */ /* synthetic */ InterfaceC11484v mo41130b(ReferenceQueue referenceQueue, InterfaceC11470h interfaceC11470h) {
            AbstractC0272a.m854a(interfaceC11470h);
            return m41131c(referenceQueue, null);
        }

        /* renamed from: c */
        public InterfaceC11484v m41131c(ReferenceQueue referenceQueue, C11466d c11466d) {
            return this;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InterfaceC11484v
        public void clear() {
        }

        /* renamed from: d */
        public C11466d m41132d() {
            return null;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InterfaceC11484v
        public Object get() {
            return null;
        }
    }

    /* renamed from: com.google.common.collect.MapMakerInternalMap$b */
    /* loaded from: classes5.dex */
    public static abstract class AbstractC11464b implements InterfaceC11470h {

        /* renamed from: a */
        public final Object f35350a;

        /* renamed from: b */
        public final int f35351b;

        /* renamed from: c */
        public final InterfaceC11470h f35352c;

        public AbstractC11464b(Object obj, int i11, InterfaceC11470h interfaceC11470h) {
            this.f35350a = obj;
            this.f35351b = i11;
            this.f35352c = interfaceC11470h;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InterfaceC11470h
        public int getHash() {
            return this.f35351b;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InterfaceC11470h
        public Object getKey() {
            return this.f35350a;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InterfaceC11470h
        public InterfaceC11470h getNext() {
            return this.f35352c;
        }
    }

    /* renamed from: com.google.common.collect.MapMakerInternalMap$c */
    /* loaded from: classes5.dex */
    public static abstract class AbstractC11465c extends WeakReference implements InterfaceC11470h {

        /* renamed from: a */
        public final int f35353a;

        /* renamed from: b */
        public final InterfaceC11470h f35354b;

        public AbstractC11465c(ReferenceQueue referenceQueue, Object obj, int i11, InterfaceC11470h interfaceC11470h) {
            super(obj, referenceQueue);
            this.f35353a = i11;
            this.f35354b = interfaceC11470h;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InterfaceC11470h
        public int getHash() {
            return this.f35353a;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InterfaceC11470h
        public Object getKey() {
            return get();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InterfaceC11470h
        public InterfaceC11470h getNext() {
            return this.f35354b;
        }
    }

    /* renamed from: com.google.common.collect.MapMakerInternalMap$d */
    /* loaded from: classes5.dex */
    public static final class C11466d implements InterfaceC11470h {
    }

    /* renamed from: com.google.common.collect.MapMakerInternalMap$e */
    /* loaded from: classes5.dex */
    public final class C11467e extends AbstractC11469g {
        public C11467e(MapMakerInternalMap mapMakerInternalMap) {
            super();
        }

        @Override // java.util.Iterator
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            return m41136c();
        }
    }

    /* renamed from: com.google.common.collect.MapMakerInternalMap$f */
    /* loaded from: classes5.dex */
    public final class C11468f extends AbstractC11474l {
        public C11468f() {
            super(null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            MapMakerInternalMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry;
            Object key;
            Object obj2;
            return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && (obj2 = MapMakerInternalMap.this.get(key)) != null && MapMakerInternalMap.this.valueEquivalence().equivalent(entry.getValue(), obj2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return MapMakerInternalMap.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new C11467e(MapMakerInternalMap.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry;
            Object key;
            return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && MapMakerInternalMap.this.remove(key, entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return MapMakerInternalMap.this.size();
        }
    }

    /* renamed from: com.google.common.collect.MapMakerInternalMap$g */
    /* loaded from: classes5.dex */
    public abstract class AbstractC11469g implements Iterator {

        /* renamed from: a */
        public int f35356a;

        /* renamed from: b */
        public int f35357b = -1;

        /* renamed from: c */
        public Segment f35358c;

        /* renamed from: d */
        public AtomicReferenceArray f35359d;

        /* renamed from: e */
        public InterfaceC11470h f35360e;

        /* renamed from: f */
        public C11486x f35361f;

        /* renamed from: g */
        public C11486x f35362g;

        public AbstractC11469g() {
            this.f35356a = MapMakerInternalMap.this.segments.length - 1;
            m41134a();
        }

        /* renamed from: a */
        public final void m41134a() {
            this.f35361f = null;
            if (m41137d() || m41138e()) {
                return;
            }
            while (true) {
                int i11 = this.f35356a;
                if (i11 < 0) {
                    return;
                }
                Segment<K, V, E, S>[] segmentArr = MapMakerInternalMap.this.segments;
                this.f35356a = i11 - 1;
                Segment<K, V, E, S> segment = segmentArr[i11];
                this.f35358c = segment;
                if (segment.count != 0) {
                    this.f35359d = this.f35358c.table;
                    this.f35357b = r0.length() - 1;
                    if (m41138e()) {
                        return;
                    }
                }
            }
        }

        /* renamed from: b */
        public boolean m41135b(InterfaceC11470h interfaceC11470h) {
            try {
                Object key = interfaceC11470h.getKey();
                Object liveValue = MapMakerInternalMap.this.getLiveValue(interfaceC11470h);
                if (liveValue == null) {
                    this.f35358c.postReadCleanup();
                    return false;
                }
                this.f35361f = new C11486x(key, liveValue);
                this.f35358c.postReadCleanup();
                return true;
            } catch (Throwable th2) {
                this.f35358c.postReadCleanup();
                throw th2;
            }
        }

        /* renamed from: c */
        public C11486x m41136c() {
            C11486x c11486x = this.f35361f;
            if (c11486x == null) {
                throw new NoSuchElementException();
            }
            this.f35362g = c11486x;
            m41134a();
            return this.f35362g;
        }

        /* renamed from: d */
        public boolean m41137d() {
            InterfaceC11470h interfaceC11470h = this.f35360e;
            if (interfaceC11470h == null) {
                return false;
            }
            while (true) {
                this.f35360e = interfaceC11470h.getNext();
                InterfaceC11470h interfaceC11470h2 = this.f35360e;
                if (interfaceC11470h2 == null) {
                    return false;
                }
                if (m41135b(interfaceC11470h2)) {
                    return true;
                }
                interfaceC11470h = this.f35360e;
            }
        }

        /* renamed from: e */
        public boolean m41138e() {
            while (true) {
                int i11 = this.f35357b;
                if (i11 < 0) {
                    return false;
                }
                AtomicReferenceArray atomicReferenceArray = this.f35359d;
                this.f35357b = i11 - 1;
                InterfaceC11470h interfaceC11470h = (InterfaceC11470h) atomicReferenceArray.get(i11);
                this.f35360e = interfaceC11470h;
                if (interfaceC11470h != null && (m41135b(interfaceC11470h) || m41137d())) {
                    return true;
                }
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f35361f != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            AbstractC11609m.m41463e(this.f35362g != null);
            MapMakerInternalMap.this.remove(this.f35362g.getKey());
            this.f35362g = null;
        }
    }

    /* renamed from: com.google.common.collect.MapMakerInternalMap$h */
    /* loaded from: classes5.dex */
    public interface InterfaceC11470h {
        int getHash();

        Object getKey();

        InterfaceC11470h getNext();

        Object getValue();
    }

    /* renamed from: com.google.common.collect.MapMakerInternalMap$i */
    /* loaded from: classes5.dex */
    public interface InterfaceC11471i {
        /* renamed from: a */
        InterfaceC11470h mo41139a(Segment segment, InterfaceC11470h interfaceC11470h, InterfaceC11470h interfaceC11470h2);

        /* renamed from: b */
        Strength mo41140b();

        /* renamed from: c */
        void mo41141c(Segment segment, InterfaceC11470h interfaceC11470h, Object obj);

        /* renamed from: d */
        InterfaceC11470h mo41142d(Segment segment, Object obj, int i11, InterfaceC11470h interfaceC11470h);

        /* renamed from: e */
        Strength mo41143e();

        /* renamed from: f */
        Segment mo41144f(MapMakerInternalMap mapMakerInternalMap, int i11, int i12);
    }

    /* renamed from: com.google.common.collect.MapMakerInternalMap$j */
    /* loaded from: classes5.dex */
    public final class C11472j extends AbstractC11469g {
        public C11472j(MapMakerInternalMap mapMakerInternalMap) {
            super();
        }

        @Override // java.util.Iterator
        public Object next() {
            return m41136c().getKey();
        }
    }

    /* renamed from: com.google.common.collect.MapMakerInternalMap$k */
    /* loaded from: classes5.dex */
    public final class C11473k extends AbstractC11474l {
        public C11473k() {
            super(null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            MapMakerInternalMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return MapMakerInternalMap.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return MapMakerInternalMap.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new C11472j(MapMakerInternalMap.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return MapMakerInternalMap.this.remove(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return MapMakerInternalMap.this.size();
        }
    }

    /* renamed from: com.google.common.collect.MapMakerInternalMap$l */
    /* loaded from: classes5.dex */
    public static abstract class AbstractC11474l extends AbstractSet {
        public AbstractC11474l() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public Object[] toArray() {
            return MapMakerInternalMap.toArrayList(this).toArray();
        }

        public /* synthetic */ AbstractC11474l(C11463a c11463a) {
            this();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public Object[] toArray(Object[] objArr) {
            return MapMakerInternalMap.toArrayList(this).toArray(objArr);
        }
    }

    /* renamed from: com.google.common.collect.MapMakerInternalMap$m */
    /* loaded from: classes5.dex */
    public static final class C11475m extends AbstractC11464b implements InterfaceC11470h {

        /* renamed from: com.google.common.collect.MapMakerInternalMap$m$a */
        public static final class a implements InterfaceC11471i {

            /* renamed from: a */
            public static final a f35365a = new a();

            /* renamed from: h */
            public static a m41147h() {
                return f35365a;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InterfaceC11471i
            /* renamed from: b */
            public Strength mo41140b() {
                return Strength.STRONG;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InterfaceC11471i
            /* renamed from: e */
            public Strength mo41143e() {
                return Strength.STRONG;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InterfaceC11471i
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public C11475m mo41139a(StrongKeyDummyValueSegment strongKeyDummyValueSegment, C11475m c11475m, C11475m c11475m2) {
                return c11475m.m41145a(c11475m2);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InterfaceC11471i
            /* renamed from: i, reason: merged with bridge method [inline-methods] */
            public C11475m mo41142d(StrongKeyDummyValueSegment strongKeyDummyValueSegment, Object obj, int i11, C11475m c11475m) {
                return new C11475m(obj, i11, c11475m);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InterfaceC11471i
            /* renamed from: j, reason: merged with bridge method [inline-methods] */
            public StrongKeyDummyValueSegment mo41144f(MapMakerInternalMap mapMakerInternalMap, int i11, int i12) {
                return new StrongKeyDummyValueSegment(mapMakerInternalMap, i11, i12);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InterfaceC11471i
            /* renamed from: k, reason: merged with bridge method [inline-methods] */
            public void mo41141c(StrongKeyDummyValueSegment strongKeyDummyValueSegment, C11475m c11475m, MapMaker.Dummy dummy) {
            }
        }

        public C11475m(Object obj, int i11, C11475m c11475m) {
            super(obj, i11, c11475m);
        }

        /* renamed from: a */
        public C11475m m41145a(C11475m c11475m) {
            return new C11475m(this.f35350a, this.f35351b, c11475m);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InterfaceC11470h
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MapMaker.Dummy getValue() {
            return MapMaker.Dummy.VALUE;
        }
    }

    /* renamed from: com.google.common.collect.MapMakerInternalMap$n */
    /* loaded from: classes5.dex */
    public static final class C11476n extends AbstractC11464b implements InterfaceC11470h {

        /* renamed from: d */
        public volatile Object f35366d;

        /* renamed from: com.google.common.collect.MapMakerInternalMap$n$a */
        public static final class a implements InterfaceC11471i {

            /* renamed from: a */
            public static final a f35367a = new a();

            /* renamed from: h */
            public static a m41154h() {
                return f35367a;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InterfaceC11471i
            /* renamed from: b */
            public Strength mo41140b() {
                return Strength.STRONG;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InterfaceC11471i
            /* renamed from: e */
            public Strength mo41143e() {
                return Strength.STRONG;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InterfaceC11471i
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public C11476n mo41139a(StrongKeyStrongValueSegment strongKeyStrongValueSegment, C11476n c11476n, C11476n c11476n2) {
                return c11476n.m41152a(c11476n2);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InterfaceC11471i
            /* renamed from: i, reason: merged with bridge method [inline-methods] */
            public C11476n mo41142d(StrongKeyStrongValueSegment strongKeyStrongValueSegment, Object obj, int i11, C11476n c11476n) {
                return new C11476n(obj, i11, c11476n);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InterfaceC11471i
            /* renamed from: j, reason: merged with bridge method [inline-methods] */
            public StrongKeyStrongValueSegment mo41144f(MapMakerInternalMap mapMakerInternalMap, int i11, int i12) {
                return new StrongKeyStrongValueSegment(mapMakerInternalMap, i11, i12);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InterfaceC11471i
            /* renamed from: k, reason: merged with bridge method [inline-methods] */
            public void mo41141c(StrongKeyStrongValueSegment strongKeyStrongValueSegment, C11476n c11476n, Object obj) {
                c11476n.m41153b(obj);
            }
        }

        public C11476n(Object obj, int i11, C11476n c11476n) {
            super(obj, i11, c11476n);
            this.f35366d = null;
        }

        /* renamed from: a */
        public C11476n m41152a(C11476n c11476n) {
            C11476n c11476n2 = new C11476n(this.f35350a, this.f35351b, c11476n);
            c11476n2.f35366d = this.f35366d;
            return c11476n2;
        }

        /* renamed from: b */
        public void m41153b(Object obj) {
            this.f35366d = obj;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InterfaceC11470h
        public Object getValue() {
            return this.f35366d;
        }
    }

    /* renamed from: com.google.common.collect.MapMakerInternalMap$o */
    /* loaded from: classes5.dex */
    public static final class C11477o extends AbstractC11464b implements InterfaceC11483u {

        /* renamed from: d */
        public volatile InterfaceC11484v f35368d;

        /* renamed from: com.google.common.collect.MapMakerInternalMap$o$a */
        public static final class a implements InterfaceC11471i {

            /* renamed from: a */
            public static final a f35369a = new a();

            /* renamed from: h */
            public static a m41163h() {
                return f35369a;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InterfaceC11471i
            /* renamed from: b */
            public Strength mo41140b() {
                return Strength.WEAK;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InterfaceC11471i
            /* renamed from: e */
            public Strength mo41143e() {
                return Strength.STRONG;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InterfaceC11471i
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public C11477o mo41139a(StrongKeyWeakValueSegment strongKeyWeakValueSegment, C11477o c11477o, C11477o c11477o2) {
                if (Segment.isCollected(c11477o)) {
                    return null;
                }
                return c11477o.m41161c(strongKeyWeakValueSegment.queueForValues, c11477o2);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InterfaceC11471i
            /* renamed from: i, reason: merged with bridge method [inline-methods] */
            public C11477o mo41142d(StrongKeyWeakValueSegment strongKeyWeakValueSegment, Object obj, int i11, C11477o c11477o) {
                return new C11477o(obj, i11, c11477o);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InterfaceC11471i
            /* renamed from: j, reason: merged with bridge method [inline-methods] */
            public StrongKeyWeakValueSegment mo41144f(MapMakerInternalMap mapMakerInternalMap, int i11, int i12) {
                return new StrongKeyWeakValueSegment(mapMakerInternalMap, i11, i12);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InterfaceC11471i
            /* renamed from: k, reason: merged with bridge method [inline-methods] */
            public void mo41141c(StrongKeyWeakValueSegment strongKeyWeakValueSegment, C11477o c11477o, Object obj) {
                c11477o.m41162d(obj, strongKeyWeakValueSegment.queueForValues);
            }
        }

        public C11477o(Object obj, int i11, C11477o c11477o) {
            super(obj, i11, c11477o);
            this.f35368d = MapMakerInternalMap.unsetWeakValueReference();
        }

        /* renamed from: c */
        public C11477o m41161c(ReferenceQueue referenceQueue, C11477o c11477o) {
            C11477o c11477o2 = new C11477o(this.f35350a, this.f35351b, c11477o);
            c11477o2.f35368d = this.f35368d.mo41130b(referenceQueue, c11477o2);
            return c11477o2;
        }

        /* renamed from: d */
        public void m41162d(Object obj, ReferenceQueue referenceQueue) {
            InterfaceC11484v interfaceC11484v = this.f35368d;
            this.f35368d = new C11485w(referenceQueue, obj, this);
            interfaceC11484v.clear();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InterfaceC11470h
        public Object getValue() {
            return this.f35368d.get();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InterfaceC11483u
        public InterfaceC11484v getValueReference() {
            return this.f35368d;
        }
    }

    /* renamed from: com.google.common.collect.MapMakerInternalMap$p */
    /* loaded from: classes5.dex */
    public final class C11478p extends AbstractC11469g {
        public C11478p(MapMakerInternalMap mapMakerInternalMap) {
            super();
        }

        @Override // java.util.Iterator
        public Object next() {
            return m41136c().getValue();
        }
    }

    /* renamed from: com.google.common.collect.MapMakerInternalMap$q */
    /* loaded from: classes5.dex */
    public final class C11479q extends AbstractCollection {
        public C11479q() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            MapMakerInternalMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return MapMakerInternalMap.this.containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return MapMakerInternalMap.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return new C11478p(MapMakerInternalMap.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return MapMakerInternalMap.this.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray() {
            return MapMakerInternalMap.toArrayList(this).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray(Object[] objArr) {
            return MapMakerInternalMap.toArrayList(this).toArray(objArr);
        }
    }

    /* renamed from: com.google.common.collect.MapMakerInternalMap$r */
    /* loaded from: classes5.dex */
    public static final class C11480r extends AbstractC11465c implements InterfaceC11470h {

        /* renamed from: com.google.common.collect.MapMakerInternalMap$r$a */
        public static final class a implements InterfaceC11471i {

            /* renamed from: a */
            public static final a f35371a = new a();

            /* renamed from: h */
            public static a m41170h() {
                return f35371a;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InterfaceC11471i
            /* renamed from: b */
            public Strength mo41140b() {
                return Strength.STRONG;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InterfaceC11471i
            /* renamed from: e */
            public Strength mo41143e() {
                return Strength.WEAK;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InterfaceC11471i
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public C11480r mo41139a(WeakKeyDummyValueSegment weakKeyDummyValueSegment, C11480r c11480r, C11480r c11480r2) {
                if (c11480r.getKey() == null) {
                    return null;
                }
                return c11480r.m41168a(weakKeyDummyValueSegment.queueForKeys, c11480r2);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InterfaceC11471i
            /* renamed from: i, reason: merged with bridge method [inline-methods] */
            public C11480r mo41142d(WeakKeyDummyValueSegment weakKeyDummyValueSegment, Object obj, int i11, C11480r c11480r) {
                return new C11480r(weakKeyDummyValueSegment.queueForKeys, obj, i11, c11480r);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InterfaceC11471i
            /* renamed from: j, reason: merged with bridge method [inline-methods] */
            public WeakKeyDummyValueSegment mo41144f(MapMakerInternalMap mapMakerInternalMap, int i11, int i12) {
                return new WeakKeyDummyValueSegment(mapMakerInternalMap, i11, i12);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InterfaceC11471i
            /* renamed from: k, reason: merged with bridge method [inline-methods] */
            public void mo41141c(WeakKeyDummyValueSegment weakKeyDummyValueSegment, C11480r c11480r, MapMaker.Dummy dummy) {
            }
        }

        public C11480r(ReferenceQueue referenceQueue, Object obj, int i11, C11480r c11480r) {
            super(referenceQueue, obj, i11, c11480r);
        }

        /* renamed from: a */
        public C11480r m41168a(ReferenceQueue referenceQueue, C11480r c11480r) {
            return new C11480r(referenceQueue, getKey(), this.f35353a, c11480r);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InterfaceC11470h
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MapMaker.Dummy getValue() {
            return MapMaker.Dummy.VALUE;
        }
    }

    /* renamed from: com.google.common.collect.MapMakerInternalMap$s */
    /* loaded from: classes5.dex */
    public static final class C11481s extends AbstractC11465c implements InterfaceC11470h {

        /* renamed from: c */
        public volatile Object f35372c;

        /* renamed from: com.google.common.collect.MapMakerInternalMap$s$a */
        public static final class a implements InterfaceC11471i {

            /* renamed from: a */
            public static final a f35373a = new a();

            /* renamed from: h */
            public static a m41177h() {
                return f35373a;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InterfaceC11471i
            /* renamed from: b */
            public Strength mo41140b() {
                return Strength.STRONG;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InterfaceC11471i
            /* renamed from: e */
            public Strength mo41143e() {
                return Strength.WEAK;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InterfaceC11471i
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public C11481s mo41139a(WeakKeyStrongValueSegment weakKeyStrongValueSegment, C11481s c11481s, C11481s c11481s2) {
                if (c11481s.getKey() == null) {
                    return null;
                }
                return c11481s.m41175a(weakKeyStrongValueSegment.queueForKeys, c11481s2);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InterfaceC11471i
            /* renamed from: i, reason: merged with bridge method [inline-methods] */
            public C11481s mo41142d(WeakKeyStrongValueSegment weakKeyStrongValueSegment, Object obj, int i11, C11481s c11481s) {
                return new C11481s(weakKeyStrongValueSegment.queueForKeys, obj, i11, c11481s);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InterfaceC11471i
            /* renamed from: j, reason: merged with bridge method [inline-methods] */
            public WeakKeyStrongValueSegment mo41144f(MapMakerInternalMap mapMakerInternalMap, int i11, int i12) {
                return new WeakKeyStrongValueSegment(mapMakerInternalMap, i11, i12);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InterfaceC11471i
            /* renamed from: k, reason: merged with bridge method [inline-methods] */
            public void mo41141c(WeakKeyStrongValueSegment weakKeyStrongValueSegment, C11481s c11481s, Object obj) {
                c11481s.m41176b(obj);
            }
        }

        public C11481s(ReferenceQueue referenceQueue, Object obj, int i11, C11481s c11481s) {
            super(referenceQueue, obj, i11, c11481s);
            this.f35372c = null;
        }

        /* renamed from: a */
        public C11481s m41175a(ReferenceQueue referenceQueue, C11481s c11481s) {
            C11481s c11481s2 = new C11481s(referenceQueue, getKey(), this.f35353a, c11481s);
            c11481s2.m41176b(this.f35372c);
            return c11481s2;
        }

        /* renamed from: b */
        public void m41176b(Object obj) {
            this.f35372c = obj;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InterfaceC11470h
        public Object getValue() {
            return this.f35372c;
        }
    }

    /* renamed from: com.google.common.collect.MapMakerInternalMap$t */
    /* loaded from: classes5.dex */
    public static final class C11482t extends AbstractC11465c implements InterfaceC11483u {

        /* renamed from: c */
        public volatile InterfaceC11484v f35374c;

        /* renamed from: com.google.common.collect.MapMakerInternalMap$t$a */
        public static final class a implements InterfaceC11471i {

            /* renamed from: a */
            public static final a f35375a = new a();

            /* renamed from: h */
            public static a m41186h() {
                return f35375a;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InterfaceC11471i
            /* renamed from: b */
            public Strength mo41140b() {
                return Strength.WEAK;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InterfaceC11471i
            /* renamed from: e */
            public Strength mo41143e() {
                return Strength.WEAK;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InterfaceC11471i
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public C11482t mo41139a(WeakKeyWeakValueSegment weakKeyWeakValueSegment, C11482t c11482t, C11482t c11482t2) {
                if (c11482t.getKey() == null || Segment.isCollected(c11482t)) {
                    return null;
                }
                return c11482t.m41184c(weakKeyWeakValueSegment.queueForKeys, weakKeyWeakValueSegment.queueForValues, c11482t2);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InterfaceC11471i
            /* renamed from: i, reason: merged with bridge method [inline-methods] */
            public C11482t mo41142d(WeakKeyWeakValueSegment weakKeyWeakValueSegment, Object obj, int i11, C11482t c11482t) {
                return new C11482t(weakKeyWeakValueSegment.queueForKeys, obj, i11, c11482t);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InterfaceC11471i
            /* renamed from: j, reason: merged with bridge method [inline-methods] */
            public WeakKeyWeakValueSegment mo41144f(MapMakerInternalMap mapMakerInternalMap, int i11, int i12) {
                return new WeakKeyWeakValueSegment(mapMakerInternalMap, i11, i12);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InterfaceC11471i
            /* renamed from: k, reason: merged with bridge method [inline-methods] */
            public void mo41141c(WeakKeyWeakValueSegment weakKeyWeakValueSegment, C11482t c11482t, Object obj) {
                c11482t.m41185d(obj, weakKeyWeakValueSegment.queueForValues);
            }
        }

        public C11482t(ReferenceQueue referenceQueue, Object obj, int i11, C11482t c11482t) {
            super(referenceQueue, obj, i11, c11482t);
            this.f35374c = MapMakerInternalMap.unsetWeakValueReference();
        }

        /* renamed from: c */
        public C11482t m41184c(ReferenceQueue referenceQueue, ReferenceQueue referenceQueue2, C11482t c11482t) {
            C11482t c11482t2 = new C11482t(referenceQueue, getKey(), this.f35353a, c11482t);
            c11482t2.f35374c = this.f35374c.mo41130b(referenceQueue2, c11482t2);
            return c11482t2;
        }

        /* renamed from: d */
        public void m41185d(Object obj, ReferenceQueue referenceQueue) {
            InterfaceC11484v interfaceC11484v = this.f35374c;
            this.f35374c = new C11485w(referenceQueue, obj, this);
            interfaceC11484v.clear();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InterfaceC11470h
        public Object getValue() {
            return this.f35374c.get();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InterfaceC11483u
        public InterfaceC11484v getValueReference() {
            return this.f35374c;
        }
    }

    /* renamed from: com.google.common.collect.MapMakerInternalMap$u */
    /* loaded from: classes5.dex */
    public interface InterfaceC11483u extends InterfaceC11470h {
        InterfaceC11484v getValueReference();
    }

    /* renamed from: com.google.common.collect.MapMakerInternalMap$v */
    /* loaded from: classes5.dex */
    public interface InterfaceC11484v {
        /* renamed from: a */
        InterfaceC11470h mo41129a();

        /* renamed from: b */
        InterfaceC11484v mo41130b(ReferenceQueue referenceQueue, InterfaceC11470h interfaceC11470h);

        void clear();

        Object get();
    }

    /* renamed from: com.google.common.collect.MapMakerInternalMap$w */
    /* loaded from: classes5.dex */
    public static final class C11485w extends WeakReference implements InterfaceC11484v {

        /* renamed from: a */
        public final InterfaceC11470h f35376a;

        public C11485w(ReferenceQueue referenceQueue, Object obj, InterfaceC11470h interfaceC11470h) {
            super(obj, referenceQueue);
            this.f35376a = interfaceC11470h;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InterfaceC11484v
        /* renamed from: a */
        public InterfaceC11470h mo41129a() {
            return this.f35376a;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InterfaceC11484v
        /* renamed from: b */
        public InterfaceC11484v mo41130b(ReferenceQueue referenceQueue, InterfaceC11470h interfaceC11470h) {
            return new C11485w(referenceQueue, get(), interfaceC11470h);
        }
    }

    /* renamed from: com.google.common.collect.MapMakerInternalMap$x */
    /* loaded from: classes5.dex */
    public final class C11486x extends AbstractC11582b {

        /* renamed from: a */
        public final Object f35377a;

        /* renamed from: b */
        public Object f35378b;

        public C11486x(Object obj, Object obj2) {
            this.f35377a = obj;
            this.f35378b = obj2;
        }

        @Override // com.google.common.collect.AbstractC11582b, java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                if (this.f35377a.equals(entry.getKey()) && this.f35378b.equals(entry.getValue())) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.common.collect.AbstractC11582b, java.util.Map.Entry
        public Object getKey() {
            return this.f35377a;
        }

        @Override // com.google.common.collect.AbstractC11582b, java.util.Map.Entry
        public Object getValue() {
            return this.f35378b;
        }

        @Override // com.google.common.collect.AbstractC11582b, java.util.Map.Entry
        public int hashCode() {
            return this.f35377a.hashCode() ^ this.f35378b.hashCode();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.AbstractC11582b, java.util.Map.Entry
        public Object setValue(Object obj) {
            Object objPut = MapMakerInternalMap.this.put(this.f35377a, obj);
            this.f35378b = obj;
            return objPut;
        }
    }

    private MapMakerInternalMap(MapMaker mapMaker, InterfaceC11471i interfaceC11471i) {
        this.concurrencyLevel = Math.min(mapMaker.m41118b(), MAX_SEGMENTS);
        this.keyEquivalence = mapMaker.m41120d();
        this.entryHelper = interfaceC11471i;
        int iMin = Math.min(mapMaker.m41119c(), 1073741824);
        int i11 = 0;
        int i12 = 1;
        int i13 = 1;
        int i14 = 0;
        while (i13 < this.concurrencyLevel) {
            i14++;
            i13 <<= 1;
        }
        this.segmentShift = 32 - i14;
        this.segmentMask = i13 - 1;
        this.segments = newSegmentArray(i13);
        int i15 = iMin / i13;
        while (i12 < (i13 * i15 < iMin ? i15 + 1 : i15)) {
            i12 <<= 1;
        }
        while (true) {
            Segment<K, V, E, S>[] segmentArr = this.segments;
            if (i11 >= segmentArr.length) {
                return;
            }
            segmentArr[i11] = createSegment(i12, -1);
            i11++;
        }
    }

    public static <K, V> MapMakerInternalMap<K, V, ? extends InterfaceC11470h, ?> create(MapMaker mapMaker) {
        Strength strengthM41121e = mapMaker.m41121e();
        Strength strength = Strength.STRONG;
        if (strengthM41121e == strength && mapMaker.m41122f() == strength) {
            return new MapMakerInternalMap<>(mapMaker, C11476n.a.m41154h());
        }
        if (mapMaker.m41121e() == strength && mapMaker.m41122f() == Strength.WEAK) {
            return new MapMakerInternalMap<>(mapMaker, C11477o.a.m41163h());
        }
        Strength strengthM41121e2 = mapMaker.m41121e();
        Strength strength2 = Strength.WEAK;
        if (strengthM41121e2 == strength2 && mapMaker.m41122f() == strength) {
            return new MapMakerInternalMap<>(mapMaker, C11481s.a.m41177h());
        }
        if (mapMaker.m41121e() == strength2 && mapMaker.m41122f() == strength2) {
            return new MapMakerInternalMap<>(mapMaker, C11482t.a.m41186h());
        }
        throw new AssertionError();
    }

    public static <K> MapMakerInternalMap<K, MapMaker.Dummy, ? extends InterfaceC11470h, ?> createWithDummyValues(MapMaker mapMaker) {
        Strength strengthM41121e = mapMaker.m41121e();
        Strength strength = Strength.STRONG;
        if (strengthM41121e == strength && mapMaker.m41122f() == strength) {
            return new MapMakerInternalMap<>(mapMaker, C11475m.a.m41147h());
        }
        Strength strengthM41121e2 = mapMaker.m41121e();
        Strength strength2 = Strength.WEAK;
        if (strengthM41121e2 == strength2 && mapMaker.m41122f() == strength) {
            return new MapMakerInternalMap<>(mapMaker, C11480r.a.m41170h());
        }
        if (mapMaker.m41122f() == strength2) {
            throw new IllegalArgumentException("Map cannot have both weak and dummy values");
        }
        throw new AssertionError();
    }

    public static int rehash(int i11) {
        int i12 = i11 + ((i11 << 15) ^ (-12931));
        int i13 = i12 ^ (i12 >>> 10);
        int i14 = i13 + (i13 << 3);
        int i15 = i14 ^ (i14 >>> 6);
        int i16 = i15 + (i15 << 2) + (i15 << 14);
        return i16 ^ (i16 >>> 16);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <E> ArrayList<E> toArrayList(Collection<E> collection) {
        ArrayList<E> arrayList = new ArrayList<>(collection.size());
        Iterators.m41062a(arrayList, collection.iterator());
        return arrayList;
    }

    public static <K, V, E extends InterfaceC11470h> InterfaceC11484v unsetWeakValueReference() {
        return UNSET_WEAK_VALUE_REFERENCE;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        for (Segment<K, V, E, S> segment : this.segments) {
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
    public boolean containsKey(@NullableDecl Object obj) {
        if (obj == null) {
            return false;
        }
        int iHash = hash(obj);
        return segmentFor(iHash).containsKey(obj, iHash);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(@NullableDecl Object obj) {
        if (obj == null) {
            return false;
        }
        Segment<K, V, E, S>[] segmentArr = this.segments;
        long j11 = -1;
        int i11 = 0;
        while (i11 < 3) {
            long j12 = 0;
            for (Segment<K, V, E, S> segment : segmentArr) {
                int i12 = segment.count;
                AtomicReferenceArray<E> atomicReferenceArray = segment.table;
                for (int i13 = 0; i13 < atomicReferenceArray.length(); i13++) {
                    for (E next = atomicReferenceArray.get(i13); next != null; next = next.getNext()) {
                        V liveValue = segment.getLiveValue(next);
                        if (liveValue != null && valueEquivalence().equivalent(obj, liveValue)) {
                            return true;
                        }
                    }
                }
                j12 += segment.modCount;
            }
            if (j12 == j11) {
                return false;
            }
            i11++;
            j11 = j12;
        }
        return false;
    }

    @VisibleForTesting
    public E copyEntry(E e11, E e12) {
        return (E) segmentFor(e11.getHash()).copyEntry(e11, e12);
    }

    public Segment<K, V, E, S> createSegment(int i11, int i12) {
        return this.entryHelper.mo41144f(this, i11, i12);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.entrySet;
        if (set != null) {
            return set;
        }
        C11468f c11468f = new C11468f();
        this.entrySet = c11468f;
        return c11468f;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, p315j$.util.concurrent.ConcurrentMap, p315j$.util.Map
    public /* synthetic */ void forEach(BiConsumer biConsumer) {
        ConcurrentMap.CC.$default$forEach(this, biConsumer);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(@NullableDecl Object obj) {
        if (obj == null) {
            return null;
        }
        int iHash = hash(obj);
        return segmentFor(iHash).get(obj, iHash);
    }

    public E getEntry(@NullableDecl Object obj) {
        if (obj == null) {
            return null;
        }
        int iHash = hash(obj);
        return (E) segmentFor(iHash).getEntry(obj, iHash);
    }

    public V getLiveValue(E e11) {
        if (e11.getKey() == null) {
            return null;
        }
        return (V) e11.getValue();
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, p315j$.util.concurrent.ConcurrentMap, p315j$.util.Map
    public /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        return ConcurrentMap.CC.$default$getOrDefault(this, obj, obj2);
    }

    public int hash(Object obj) {
        return rehash(this.keyEquivalence.hash(obj));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        Segment<K, V, E, S>[] segmentArr = this.segments;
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

    @VisibleForTesting
    public boolean isLiveForTesting(InterfaceC11470h interfaceC11470h) {
        return segmentFor(interfaceC11470h.getHash()).getLiveValueForTesting(interfaceC11470h) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.keySet;
        if (set != null) {
            return set;
        }
        C11473k c11473k = new C11473k();
        this.keySet = c11473k;
        return c11473k;
    }

    @VisibleForTesting
    public Strength keyStrength() {
        return this.entryHelper.mo41143e();
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, p315j$.util.concurrent.ConcurrentMap, p315j$.util.Map
    public /* synthetic */ Object merge(Object obj, Object obj2, BiFunction biFunction) {
        return ConcurrentMap.CC.$default$merge(this, obj, obj2, biFunction);
    }

    public final Segment<K, V, E, S>[] newSegmentArray(int i11) {
        return new Segment[i11];
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CanIgnoreReturnValue
    public V put(K k11, V v11) {
        AbstractC11267o.m40615p(k11);
        AbstractC11267o.m40615p(v11);
        int iHash = hash(k11);
        return segmentFor(iHash).put(k11, iHash, v11, false);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, p315j$.util.Map
    @CanIgnoreReturnValue
    public V putIfAbsent(K k11, V v11) {
        AbstractC11267o.m40615p(k11);
        AbstractC11267o.m40615p(v11);
        int iHash = hash(k11);
        return segmentFor(iHash).put(k11, iHash, v11, true);
    }

    public void reclaimKey(E e11) {
        int hash = e11.getHash();
        segmentFor(hash).reclaimKey(e11, hash);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void reclaimValue(InterfaceC11484v interfaceC11484v) {
        InterfaceC11470h interfaceC11470hMo41129a = interfaceC11484v.mo41129a();
        int hash = interfaceC11470hMo41129a.getHash();
        segmentFor(hash).reclaimValue(interfaceC11470hMo41129a.getKey(), hash, interfaceC11484v);
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CanIgnoreReturnValue
    public V remove(@NullableDecl Object obj) {
        if (obj == null) {
            return null;
        }
        int iHash = hash(obj);
        return segmentFor(iHash).remove(obj, iHash);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, p315j$.util.Map
    @CanIgnoreReturnValue
    public boolean replace(K k11, @NullableDecl V v11, V v12) {
        AbstractC11267o.m40615p(k11);
        AbstractC11267o.m40615p(v12);
        if (v11 == null) {
            return false;
        }
        int iHash = hash(k11);
        return segmentFor(iHash).replace(k11, iHash, v11, v12);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, p315j$.util.concurrent.ConcurrentMap, p315j$.util.Map
    public /* synthetic */ void replaceAll(BiFunction biFunction) {
        ConcurrentMap.CC.$default$replaceAll(this, biFunction);
    }

    public Segment<K, V, E, S> segmentFor(int i11) {
        return this.segments[(i11 >>> this.segmentShift) & this.segmentMask];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        long j11 = 0;
        for (int i11 = 0; i11 < this.segments.length; i11++) {
            j11 += r0[i11].count;
        }
        return Ints.m41727k(j11);
    }

    @VisibleForTesting
    public Equivalence valueEquivalence() {
        return this.entryHelper.mo41140b().defaultEquivalence();
    }

    @VisibleForTesting
    public Strength valueStrength() {
        return this.entryHelper.mo41140b();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        Collection<V> collection = this.values;
        if (collection != null) {
            return collection;
        }
        C11479q c11479q = new C11479q();
        this.values = c11479q;
        return c11479q;
    }

    public Object writeReplace() {
        return new SerializationProxy(this.entryHelper.mo41143e(), this.entryHelper.mo41140b(), this.keyEquivalence, this.entryHelper.mo41140b().defaultEquivalence(), this.concurrencyLevel, this);
    }

    /* loaded from: classes5.dex */
    public static abstract class AbstractSerializationProxy<K, V> extends AbstractConcurrentMapC11623t implements Serializable {
        private static final long serialVersionUID = 3;
        final int concurrencyLevel;
        transient java.util.concurrent.ConcurrentMap<K, V> delegate;
        final Equivalence keyEquivalence;
        final Strength keyStrength;
        final Equivalence valueEquivalence;
        final Strength valueStrength;

        public AbstractSerializationProxy(Strength strength, Strength strength2, Equivalence equivalence, Equivalence equivalence2, int i11, java.util.concurrent.ConcurrentMap<K, V> concurrentMap) {
            this.keyStrength = strength;
            this.valueStrength = strength2;
            this.keyEquivalence = equivalence;
            this.valueEquivalence = equivalence2;
            this.concurrencyLevel = i11;
            this.delegate = concurrentMap;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void readEntries(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            while (true) {
                Object object = objectInputStream.readObject();
                if (object == null) {
                    return;
                }
                this.delegate.put(object, objectInputStream.readObject());
            }
        }

        public MapMaker readMapMaker(ObjectInputStream objectInputStream) throws IOException {
            return new MapMaker().m41123g(objectInputStream.readInt()).m41126j(this.keyStrength).m41127k(this.valueStrength).m41124h(this.keyEquivalence).m41117a(this.concurrencyLevel);
        }

        public void writeMapTo(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.writeInt(this.delegate.size());
            for (Map.Entry<K, V> entry : this.delegate.entrySet()) {
                objectOutputStream.writeObject(entry.getKey());
                objectOutputStream.writeObject(entry.getValue());
            }
            objectOutputStream.writeObject(null);
        }

        @Override // com.google.common.collect.AbstractC11627v, com.google.common.collect.AbstractC11635z
        public java.util.concurrent.ConcurrentMap<K, V> delegate() {
            return this.delegate;
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, p315j$.util.Map
    @CanIgnoreReturnValue
    public boolean remove(@NullableDecl Object obj, @NullableDecl Object obj2) {
        if (obj == null || obj2 == null) {
            return false;
        }
        int iHash = hash(obj);
        return segmentFor(iHash).remove(obj, iHash, obj2);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, p315j$.util.Map
    @CanIgnoreReturnValue
    public V replace(K k11, V v11) {
        AbstractC11267o.m40615p(k11);
        AbstractC11267o.m40615p(v11);
        int iHash = hash(k11);
        return segmentFor(iHash).replace(k11, iHash, v11);
    }

    /* loaded from: classes5.dex */
    public static abstract class Segment<K, V, E extends InterfaceC11470h, S extends Segment<K, V, E, S>> extends ReentrantLock {
        volatile int count;

        @Weak
        final MapMakerInternalMap<K, V, E, S> map;
        final int maxSegmentSize;
        int modCount;
        final AtomicInteger readCount = new AtomicInteger();

        @NullableDecl
        volatile AtomicReferenceArray<E> table;
        int threshold;

        public Segment(MapMakerInternalMap<K, V, E, S> mapMakerInternalMap, int i11, int i12) {
            this.map = mapMakerInternalMap;
            this.maxSegmentSize = i12;
            initTable(newEntryArray(i11));
        }

        public static <K, V, E extends InterfaceC11470h> boolean isCollected(E e11) {
            return e11.getValue() == null;
        }

        public abstract E castForTesting(InterfaceC11470h interfaceC11470h);

        public void clear() {
            if (this.count != 0) {
                lock();
                try {
                    AtomicReferenceArray<E> atomicReferenceArray = this.table;
                    for (int i11 = 0; i11 < atomicReferenceArray.length(); i11++) {
                        atomicReferenceArray.set(i11, null);
                    }
                    maybeClearReferenceQueues();
                    this.readCount.set(0);
                    this.modCount++;
                    this.count = 0;
                    unlock();
                } catch (Throwable th2) {
                    unlock();
                    throw th2;
                }
            }
        }

        public <T> void clearReferenceQueue(ReferenceQueue<T> referenceQueue) {
            while (referenceQueue.poll() != null) {
            }
        }

        @CanIgnoreReturnValue
        public boolean clearValueForTesting(K k11, int i11, InterfaceC11484v interfaceC11484v) {
            lock();
            try {
                AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i11;
                InterfaceC11470h interfaceC11470h = (InterfaceC11470h) atomicReferenceArray.get(length);
                for (InterfaceC11470h next = interfaceC11470h; next != null; next = next.getNext()) {
                    Object key = next.getKey();
                    if (next.getHash() == i11 && key != null && this.map.keyEquivalence.equivalent(k11, key)) {
                        if (((InterfaceC11483u) next).getValueReference() != interfaceC11484v) {
                            return false;
                        }
                        atomicReferenceArray.set(length, removeFromChain(interfaceC11470h, next));
                        return true;
                    }
                }
                return false;
            } finally {
                unlock();
            }
        }

        public boolean containsKey(Object obj, int i11) {
            try {
                boolean z11 = false;
                if (this.count == 0) {
                    return false;
                }
                InterfaceC11470h liveEntry = getLiveEntry(obj, i11);
                if (liveEntry != null) {
                    if (liveEntry.getValue() != null) {
                        z11 = true;
                    }
                }
                return z11;
            } finally {
                postReadCleanup();
            }
        }

        @VisibleForTesting
        public boolean containsValue(Object obj) {
            try {
                if (this.count != 0) {
                    AtomicReferenceArray<E> atomicReferenceArray = this.table;
                    int length = atomicReferenceArray.length();
                    for (int i11 = 0; i11 < length; i11++) {
                        for (E next = atomicReferenceArray.get(i11); next != null; next = next.getNext()) {
                            V liveValue = getLiveValue(next);
                            if (liveValue != null && this.map.valueEquivalence().equivalent(obj, liveValue)) {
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

        public E copyEntry(E e11, E e12) {
            return (E) this.map.entryHelper.mo41139a(self(), e11, e12);
        }

        public E copyForTesting(InterfaceC11470h interfaceC11470h, @NullableDecl InterfaceC11470h interfaceC11470h2) {
            return (E) this.map.entryHelper.mo41139a(self(), castForTesting(interfaceC11470h), castForTesting(interfaceC11470h2));
        }

        @GuardedBy
        public void drainKeyReferenceQueue(ReferenceQueue<K> referenceQueue) {
            int i11 = 0;
            do {
                Reference<? extends K> referencePoll = referenceQueue.poll();
                if (referencePoll == null) {
                    return;
                }
                this.map.reclaimKey((InterfaceC11470h) referencePoll);
                i11++;
            } while (i11 != 16);
        }

        @GuardedBy
        public void drainValueReferenceQueue(ReferenceQueue<V> referenceQueue) {
            int i11 = 0;
            do {
                Reference<? extends V> referencePoll = referenceQueue.poll();
                if (referencePoll == null) {
                    return;
                }
                this.map.reclaimValue((InterfaceC11484v) referencePoll);
                i11++;
            } while (i11 != 16);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @GuardedBy
        public void expand() {
            AtomicReferenceArray<E> atomicReferenceArray = this.table;
            int length = atomicReferenceArray.length();
            if (length >= 1073741824) {
                return;
            }
            int i11 = this.count;
            AtomicReferenceArray<E> atomicReferenceArrayNewEntryArray = newEntryArray(length << 1);
            this.threshold = (atomicReferenceArrayNewEntryArray.length() * 3) / 4;
            int length2 = atomicReferenceArrayNewEntryArray.length() - 1;
            for (int i12 = 0; i12 < length; i12++) {
                E next = atomicReferenceArray.get(i12);
                if (next != null) {
                    InterfaceC11470h next2 = next.getNext();
                    int hash = next.getHash() & length2;
                    if (next2 == null) {
                        atomicReferenceArrayNewEntryArray.set(hash, next);
                    } else {
                        InterfaceC11470h interfaceC11470h = next;
                        while (next2 != null) {
                            int hash2 = next2.getHash() & length2;
                            if (hash2 != hash) {
                                interfaceC11470h = next2;
                                hash = hash2;
                            }
                            next2 = next2.getNext();
                        }
                        atomicReferenceArrayNewEntryArray.set(hash, interfaceC11470h);
                        while (next != interfaceC11470h) {
                            int hash3 = next.getHash() & length2;
                            InterfaceC11470h interfaceC11470hCopyEntry = copyEntry(next, (InterfaceC11470h) atomicReferenceArrayNewEntryArray.get(hash3));
                            if (interfaceC11470hCopyEntry != null) {
                                atomicReferenceArrayNewEntryArray.set(hash3, interfaceC11470hCopyEntry);
                            } else {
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

        public V get(Object obj, int i11) {
            try {
                InterfaceC11470h liveEntry = getLiveEntry(obj, i11);
                if (liveEntry == null) {
                    postReadCleanup();
                    return null;
                }
                V v11 = (V) liveEntry.getValue();
                if (v11 == null) {
                    tryDrainReferenceQueues();
                }
                return v11;
            } finally {
                postReadCleanup();
            }
        }

        public E getEntry(Object obj, int i11) {
            if (this.count == 0) {
                return null;
            }
            for (E e11 = (E) getFirst(i11); e11 != null; e11 = (E) e11.getNext()) {
                if (e11.getHash() == i11) {
                    Object key = e11.getKey();
                    if (key == null) {
                        tryDrainReferenceQueues();
                    } else if (this.map.keyEquivalence.equivalent(obj, key)) {
                        return e11;
                    }
                }
            }
            return null;
        }

        public E getFirst(int i11) {
            return this.table.get(i11 & (r0.length() - 1));
        }

        public ReferenceQueue<K> getKeyReferenceQueueForTesting() {
            throw new AssertionError();
        }

        public E getLiveEntry(Object obj, int i11) {
            return (E) getEntry(obj, i11);
        }

        @NullableDecl
        public V getLiveValue(E e11) {
            if (e11.getKey() == null) {
                tryDrainReferenceQueues();
                return null;
            }
            V v11 = (V) e11.getValue();
            if (v11 != null) {
                return v11;
            }
            tryDrainReferenceQueues();
            return null;
        }

        @NullableDecl
        public V getLiveValueForTesting(InterfaceC11470h interfaceC11470h) {
            return getLiveValue(castForTesting(interfaceC11470h));
        }

        public ReferenceQueue<V> getValueReferenceQueueForTesting() {
            throw new AssertionError();
        }

        public InterfaceC11484v getWeakValueReferenceForTesting(InterfaceC11470h interfaceC11470h) {
            throw new AssertionError();
        }

        public void initTable(AtomicReferenceArray<E> atomicReferenceArray) {
            int length = (atomicReferenceArray.length() * 3) / 4;
            this.threshold = length;
            if (length == this.maxSegmentSize) {
                this.threshold = length + 1;
            }
            this.table = atomicReferenceArray;
        }

        public void maybeClearReferenceQueues() {
        }

        @GuardedBy
        public void maybeDrainReferenceQueues() {
        }

        public AtomicReferenceArray<E> newEntryArray(int i11) {
            return new AtomicReferenceArray<>(i11);
        }

        public E newEntryForTesting(K k11, int i11, @NullableDecl InterfaceC11470h interfaceC11470h) {
            return (E) this.map.entryHelper.mo41142d(self(), k11, i11, castForTesting(interfaceC11470h));
        }

        public InterfaceC11484v newWeakValueReferenceForTesting(InterfaceC11470h interfaceC11470h, V v11) {
            throw new AssertionError();
        }

        public void postReadCleanup() {
            if ((this.readCount.incrementAndGet() & 63) == 0) {
                runCleanup();
            }
        }

        @GuardedBy
        public void preWriteCleanup() {
            runLockedCleanup();
        }

        public V put(K k11, int i11, V v11, boolean z11) {
            lock();
            try {
                preWriteCleanup();
                int i12 = this.count + 1;
                if (i12 > this.threshold) {
                    expand();
                    i12 = this.count + 1;
                }
                AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i11;
                InterfaceC11470h interfaceC11470h = (InterfaceC11470h) atomicReferenceArray.get(length);
                for (InterfaceC11470h next = interfaceC11470h; next != null; next = next.getNext()) {
                    Object key = next.getKey();
                    if (next.getHash() == i11 && key != null && this.map.keyEquivalence.equivalent(k11, key)) {
                        V v12 = (V) next.getValue();
                        if (v12 == null) {
                            this.modCount++;
                            setValue(next, v11);
                            this.count = this.count;
                            unlock();
                            return null;
                        }
                        if (z11) {
                            unlock();
                            return v12;
                        }
                        this.modCount++;
                        setValue(next, v11);
                        unlock();
                        return v12;
                    }
                }
                this.modCount++;
                InterfaceC11470h interfaceC11470hMo41142d = this.map.entryHelper.mo41142d(self(), k11, i11, interfaceC11470h);
                setValue(interfaceC11470hMo41142d, v11);
                atomicReferenceArray.set(length, interfaceC11470hMo41142d);
                this.count = i12;
                unlock();
                return null;
            } catch (Throwable th2) {
                unlock();
                throw th2;
            }
        }

        @CanIgnoreReturnValue
        public boolean reclaimKey(E e11, int i11) {
            lock();
            try {
                AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = i11 & (atomicReferenceArray.length() - 1);
                InterfaceC11470h interfaceC11470h = (InterfaceC11470h) atomicReferenceArray.get(length);
                for (InterfaceC11470h next = interfaceC11470h; next != null; next = next.getNext()) {
                    if (next == e11) {
                        this.modCount++;
                        InterfaceC11470h interfaceC11470hRemoveFromChain = removeFromChain(interfaceC11470h, next);
                        int i12 = this.count - 1;
                        atomicReferenceArray.set(length, interfaceC11470hRemoveFromChain);
                        this.count = i12;
                        return true;
                    }
                }
                unlock();
                return false;
            } finally {
                unlock();
            }
        }

        @CanIgnoreReturnValue
        public boolean reclaimValue(K k11, int i11, InterfaceC11484v interfaceC11484v) {
            lock();
            try {
                AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i11;
                InterfaceC11470h interfaceC11470h = (InterfaceC11470h) atomicReferenceArray.get(length);
                for (InterfaceC11470h next = interfaceC11470h; next != null; next = next.getNext()) {
                    Object key = next.getKey();
                    if (next.getHash() == i11 && key != null && this.map.keyEquivalence.equivalent(k11, key)) {
                        if (((InterfaceC11483u) next).getValueReference() != interfaceC11484v) {
                            return false;
                        }
                        this.modCount++;
                        InterfaceC11470h interfaceC11470hRemoveFromChain = removeFromChain(interfaceC11470h, next);
                        int i12 = this.count - 1;
                        atomicReferenceArray.set(length, interfaceC11470hRemoveFromChain);
                        this.count = i12;
                        return true;
                    }
                }
                return false;
            } finally {
                unlock();
            }
        }

        @CanIgnoreReturnValue
        public V remove(Object obj, int i11) {
            lock();
            try {
                preWriteCleanup();
                AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i11;
                InterfaceC11470h interfaceC11470h = (InterfaceC11470h) atomicReferenceArray.get(length);
                for (InterfaceC11470h next = interfaceC11470h; next != null; next = next.getNext()) {
                    Object key = next.getKey();
                    if (next.getHash() == i11 && key != null && this.map.keyEquivalence.equivalent(obj, key)) {
                        V v11 = (V) next.getValue();
                        if (v11 == null && !isCollected(next)) {
                            return null;
                        }
                        this.modCount++;
                        InterfaceC11470h interfaceC11470hRemoveFromChain = removeFromChain(interfaceC11470h, next);
                        int i12 = this.count - 1;
                        atomicReferenceArray.set(length, interfaceC11470hRemoveFromChain);
                        this.count = i12;
                        return v11;
                    }
                }
                return null;
            } finally {
                unlock();
            }
        }

        @GuardedBy
        public boolean removeEntryForTesting(E e11) {
            int hash = e11.getHash();
            AtomicReferenceArray<E> atomicReferenceArray = this.table;
            int length = hash & (atomicReferenceArray.length() - 1);
            InterfaceC11470h interfaceC11470h = (InterfaceC11470h) atomicReferenceArray.get(length);
            for (InterfaceC11470h next = interfaceC11470h; next != null; next = next.getNext()) {
                if (next == e11) {
                    this.modCount++;
                    InterfaceC11470h interfaceC11470hRemoveFromChain = removeFromChain(interfaceC11470h, next);
                    int i11 = this.count - 1;
                    atomicReferenceArray.set(length, interfaceC11470hRemoveFromChain);
                    this.count = i11;
                    return true;
                }
            }
            return false;
        }

        @GuardedBy
        public E removeFromChain(E e11, E e12) {
            int i11 = this.count;
            E e13 = (E) e12.getNext();
            while (e11 != e12) {
                InterfaceC11470h interfaceC11470hCopyEntry = copyEntry(e11, e13);
                if (interfaceC11470hCopyEntry != null) {
                    e13 = (E) interfaceC11470hCopyEntry;
                } else {
                    i11--;
                }
                e11 = (E) e11.getNext();
            }
            this.count = i11;
            return e13;
        }

        public E removeFromChainForTesting(InterfaceC11470h interfaceC11470h, InterfaceC11470h interfaceC11470h2) {
            return (E) removeFromChain(castForTesting(interfaceC11470h), castForTesting(interfaceC11470h2));
        }

        @CanIgnoreReturnValue
        public boolean removeTableEntryForTesting(InterfaceC11470h interfaceC11470h) {
            return removeEntryForTesting(castForTesting(interfaceC11470h));
        }

        public boolean replace(K k11, int i11, V v11, V v12) {
            lock();
            try {
                preWriteCleanup();
                AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i11;
                InterfaceC11470h interfaceC11470h = (InterfaceC11470h) atomicReferenceArray.get(length);
                for (InterfaceC11470h next = interfaceC11470h; next != null; next = next.getNext()) {
                    Object key = next.getKey();
                    if (next.getHash() == i11 && key != null && this.map.keyEquivalence.equivalent(k11, key)) {
                        Object value = next.getValue();
                        if (value != null) {
                            if (!this.map.valueEquivalence().equivalent(v11, value)) {
                                return false;
                            }
                            this.modCount++;
                            setValue(next, v12);
                            return true;
                        }
                        if (isCollected(next)) {
                            this.modCount++;
                            InterfaceC11470h interfaceC11470hRemoveFromChain = removeFromChain(interfaceC11470h, next);
                            int i12 = this.count - 1;
                            atomicReferenceArray.set(length, interfaceC11470hRemoveFromChain);
                            this.count = i12;
                        }
                        return false;
                    }
                }
                return false;
            } finally {
                unlock();
            }
        }

        public void runCleanup() {
            runLockedCleanup();
        }

        public void runLockedCleanup() {
            if (tryLock()) {
                try {
                    maybeDrainReferenceQueues();
                    this.readCount.set(0);
                } finally {
                    unlock();
                }
            }
        }

        public abstract S self();

        public void setTableEntryForTesting(int i11, InterfaceC11470h interfaceC11470h) {
            this.table.set(i11, castForTesting(interfaceC11470h));
        }

        public void setValue(E e11, V v11) {
            this.map.entryHelper.mo41141c(self(), e11, v11);
        }

        public void setValueForTesting(InterfaceC11470h interfaceC11470h, V v11) {
            this.map.entryHelper.mo41141c(self(), castForTesting(interfaceC11470h), v11);
        }

        public void setWeakValueReferenceForTesting(InterfaceC11470h interfaceC11470h, InterfaceC11484v interfaceC11484v) {
            throw new AssertionError();
        }

        public void tryDrainReferenceQueues() {
            if (tryLock()) {
                try {
                    maybeDrainReferenceQueues();
                } finally {
                    unlock();
                }
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:12:0x003d, code lost:
        
            if (r8.map.valueEquivalence().equivalent(r11, r4.getValue()) == false) goto L14;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x003f, code lost:
        
            r5 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0045, code lost:
        
            if (isCollected(r4) == false) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0047, code lost:
        
            r8.modCount++;
            r9 = removeFromChain(r3, r4);
            r10 = r8.count - 1;
            r0.set(r1, r9);
            r8.count = r10;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x005b, code lost:
        
            return r5;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0061, code lost:
        
            return false;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean remove(java.lang.Object r9, int r10, java.lang.Object r11) {
            /*
                r8 = this;
                r8.lock()
                r8.preWriteCleanup()     // Catch: java.lang.Throwable -> L5c
                java.util.concurrent.atomic.AtomicReferenceArray<E extends com.google.common.collect.MapMakerInternalMap$h> r0 = r8.table     // Catch: java.lang.Throwable -> L5c
                int r1 = r0.length()     // Catch: java.lang.Throwable -> L5c
                r2 = 1
                int r1 = r1 - r2
                r1 = r1 & r10
                java.lang.Object r3 = r0.get(r1)     // Catch: java.lang.Throwable -> L5c
                com.google.common.collect.MapMakerInternalMap$h r3 = (com.google.common.collect.MapMakerInternalMap.InterfaceC11470h) r3     // Catch: java.lang.Throwable -> L5c
                r4 = r3
            L16:
                r5 = 0
                if (r4 == 0) goto L67
                java.lang.Object r6 = r4.getKey()     // Catch: java.lang.Throwable -> L5c
                int r7 = r4.getHash()     // Catch: java.lang.Throwable -> L5c
                if (r7 != r10) goto L62
                if (r6 == 0) goto L62
                com.google.common.collect.MapMakerInternalMap<K, V, E extends com.google.common.collect.MapMakerInternalMap$h, S extends com.google.common.collect.MapMakerInternalMap$Segment<K, V, E, S>> r7 = r8.map     // Catch: java.lang.Throwable -> L5c
                com.google.common.base.Equivalence r7 = r7.keyEquivalence     // Catch: java.lang.Throwable -> L5c
                boolean r6 = r7.equivalent(r9, r6)     // Catch: java.lang.Throwable -> L5c
                if (r6 == 0) goto L62
                java.lang.Object r9 = r4.getValue()     // Catch: java.lang.Throwable -> L5c
                com.google.common.collect.MapMakerInternalMap<K, V, E extends com.google.common.collect.MapMakerInternalMap$h, S extends com.google.common.collect.MapMakerInternalMap$Segment<K, V, E, S>> r10 = r8.map     // Catch: java.lang.Throwable -> L5c
                com.google.common.base.Equivalence r10 = r10.valueEquivalence()     // Catch: java.lang.Throwable -> L5c
                boolean r9 = r10.equivalent(r11, r9)     // Catch: java.lang.Throwable -> L5c
                if (r9 == 0) goto L41
                r5 = 1
                goto L47
            L41:
                boolean r9 = isCollected(r4)     // Catch: java.lang.Throwable -> L5c
                if (r9 == 0) goto L5e
            L47:
                int r9 = r8.modCount     // Catch: java.lang.Throwable -> L5c
                int r9 = r9 + r2
                r8.modCount = r9     // Catch: java.lang.Throwable -> L5c
                com.google.common.collect.MapMakerInternalMap$h r9 = r8.removeFromChain(r3, r4)     // Catch: java.lang.Throwable -> L5c
                int r10 = r8.count     // Catch: java.lang.Throwable -> L5c
                int r10 = r10 - r2
                r0.set(r1, r9)     // Catch: java.lang.Throwable -> L5c
                r8.count = r10     // Catch: java.lang.Throwable -> L5c
                r8.unlock()
                return r5
            L5c:
                r9 = move-exception
                goto L6b
            L5e:
                r8.unlock()
                return r5
            L62:
                com.google.common.collect.MapMakerInternalMap$h r4 = r4.getNext()     // Catch: java.lang.Throwable -> L5c
                goto L16
            L67:
                r8.unlock()
                return r5
            L6b:
                r8.unlock()
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.common.collect.MapMakerInternalMap.Segment.remove(java.lang.Object, int, java.lang.Object):boolean");
        }

        public V replace(K k11, int i11, V v11) {
            lock();
            try {
                preWriteCleanup();
                AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i11;
                InterfaceC11470h interfaceC11470h = (InterfaceC11470h) atomicReferenceArray.get(length);
                for (InterfaceC11470h next = interfaceC11470h; next != null; next = next.getNext()) {
                    Object key = next.getKey();
                    if (next.getHash() == i11 && key != null && this.map.keyEquivalence.equivalent(k11, key)) {
                        V v12 = (V) next.getValue();
                        if (v12 == null) {
                            if (isCollected(next)) {
                                this.modCount++;
                                InterfaceC11470h interfaceC11470hRemoveFromChain = removeFromChain(interfaceC11470h, next);
                                int i12 = this.count - 1;
                                atomicReferenceArray.set(length, interfaceC11470hRemoveFromChain);
                                this.count = i12;
                            }
                            return null;
                        }
                        this.modCount++;
                        setValue(next, v11);
                        return v12;
                    }
                }
                return null;
            } finally {
                unlock();
            }
        }
    }
}
