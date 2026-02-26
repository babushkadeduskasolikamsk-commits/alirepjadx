package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.AbstractC11267o;
import com.google.common.base.InterfaceC11259g;
import com.google.common.base.InterfaceC11268p;
import com.google.common.base.InterfaceC11271s;
import com.google.common.base.Predicates;
import com.google.common.collect.InterfaceC11581a1;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;
import p315j$.util.Objects;

@GwtCompatible
@ElementTypesAreNonnullByDefault
/* loaded from: classes5.dex */
class StandardTable<R, C, V> extends AbstractC11601i implements Serializable {
    private static final long serialVersionUID = 0;

    @GwtTransient
    final Map<R, Map<C, V>> backingMap;

    @CheckForNull
    private transient Set<C> columnKeySet;

    @CheckForNull
    private transient StandardTable<R, C, V>.C11552f columnMap;

    @GwtTransient
    final InterfaceC11271s factory;

    @CheckForNull
    private transient Map<R, Map<C, V>> rowMap;

    /* renamed from: com.google.common.collect.StandardTable$b */
    public class C11548b implements Iterator {

        /* renamed from: a */
        public final Iterator f35435a;

        /* renamed from: b */
        public Map.Entry f35436b;

        /* renamed from: c */
        public Iterator f35437c;

        public C11548b() {
            this.f35435a = StandardTable.this.backingMap.entrySet().iterator();
            this.f35437c = Iterators.m41071j();
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public InterfaceC11581a1.a next() {
            if (!this.f35437c.hasNext()) {
                Map.Entry entry = (Map.Entry) this.f35435a.next();
                this.f35436b = entry;
                this.f35437c = ((Map) entry.getValue()).entrySet().iterator();
            }
            Objects.requireNonNull(this.f35436b);
            Map.Entry entry2 = (Map.Entry) this.f35437c.next();
            return Tables.m41339c(this.f35436b.getKey(), entry2.getKey(), entry2.getValue());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f35435a.hasNext() || this.f35437c.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f35437c.remove();
            Map.Entry entry = this.f35436b;
            Objects.requireNonNull(entry);
            if (((Map) entry.getValue()).isEmpty()) {
                this.f35435a.remove();
                this.f35436b = null;
            }
        }
    }

    /* renamed from: com.google.common.collect.StandardTable$c */
    public class C11549c extends Maps.AbstractC11509u {

        /* renamed from: d */
        public final Object f35439d;

        /* renamed from: com.google.common.collect.StandardTable$c$a */
        public class a extends Sets.AbstractC11534b {
            public a() {
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public void clear() {
                C11549c.this.m41301d(Predicates.m40543b());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return StandardTable.this.containsMapping(entry.getKey(), C11549c.this.f35439d, entry.getValue());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean isEmpty() {
                C11549c c11549c = C11549c.this;
                return !StandardTable.this.containsColumn(c11549c.f35439d);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator iterator() {
                return new b();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return StandardTable.this.removeMapping(entry.getKey(), C11549c.this.f35439d, entry.getValue());
            }

            @Override // com.google.common.collect.Sets.AbstractC11534b, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean retainAll(Collection collection) {
                return C11549c.this.m41301d(Predicates.m40548g(Predicates.m40546e(collection)));
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                Iterator<Map<C, V>> it = StandardTable.this.backingMap.values().iterator();
                int i11 = 0;
                while (it.hasNext()) {
                    if (it.next().containsKey(C11549c.this.f35439d)) {
                        i11++;
                    }
                }
                return i11;
            }
        }

        /* renamed from: com.google.common.collect.StandardTable$c$b */
        public class b extends AbstractIterator {

            /* renamed from: c */
            public final Iterator f35442c;

            /* renamed from: com.google.common.collect.StandardTable$c$b$a */
            public class a extends AbstractC11582b {

                /* renamed from: a */
                public final /* synthetic */ Map.Entry f35444a;

                public a(Map.Entry entry) {
                    this.f35444a = entry;
                }

                @Override // com.google.common.collect.AbstractC11582b, java.util.Map.Entry
                public Object getKey() {
                    return this.f35444a.getKey();
                }

                @Override // com.google.common.collect.AbstractC11582b, java.util.Map.Entry
                public Object getValue() {
                    return ((Map) this.f35444a.getValue()).get(C11549c.this.f35439d);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.google.common.collect.AbstractC11582b, java.util.Map.Entry
                public Object setValue(Object obj) {
                    return AbstractC11606k0.m41447a(((Map) this.f35444a.getValue()).put(C11549c.this.f35439d, AbstractC11267o.m40615p(obj)));
                }
            }

            public b() {
                this.f35442c = StandardTable.this.backingMap.entrySet().iterator();
            }

            @Override // com.google.common.collect.AbstractIterator
            /* renamed from: d, reason: merged with bridge method [inline-methods] */
            public Map.Entry mo40768a() {
                while (this.f35442c.hasNext()) {
                    Map.Entry entry = (Map.Entry) this.f35442c.next();
                    if (((Map) entry.getValue()).containsKey(C11549c.this.f35439d)) {
                        return new a(entry);
                    }
                }
                return (Map.Entry) m40769b();
            }
        }

        /* renamed from: com.google.common.collect.StandardTable$c$c */
        public class c extends Maps.C11501m {
            public c() {
                super(C11549c.this);
            }

            @Override // com.google.common.collect.Maps.C11501m, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                C11549c c11549c = C11549c.this;
                return StandardTable.this.contains(obj, c11549c.f35439d);
            }

            @Override // com.google.common.collect.Maps.C11501m, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                C11549c c11549c = C11549c.this;
                return StandardTable.this.remove(obj, c11549c.f35439d) != null;
            }

            @Override // com.google.common.collect.Sets.AbstractC11534b, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean retainAll(Collection collection) {
                return C11549c.this.m41301d(Maps.m41218o(Predicates.m40548g(Predicates.m40546e(collection))));
            }
        }

        /* renamed from: com.google.common.collect.StandardTable$c$d */
        public class d extends Maps.C11508t {
            public d() {
                super(C11549c.this);
            }

            @Override // com.google.common.collect.Maps.C11508t, java.util.AbstractCollection, java.util.Collection
            public boolean remove(Object obj) {
                return obj != null && C11549c.this.m41301d(Maps.m41203M(Predicates.m40545d(obj)));
            }

            @Override // com.google.common.collect.Maps.C11508t, java.util.AbstractCollection, java.util.Collection
            public boolean removeAll(Collection collection) {
                return C11549c.this.m41301d(Maps.m41203M(Predicates.m40546e(collection)));
            }

            @Override // com.google.common.collect.Maps.C11508t, java.util.AbstractCollection, java.util.Collection
            public boolean retainAll(Collection collection) {
                return C11549c.this.m41301d(Maps.m41203M(Predicates.m40548g(Predicates.m40546e(collection))));
            }
        }

        public C11549c(Object obj) {
            this.f35439d = AbstractC11267o.m40615p(obj);
        }

        @Override // com.google.common.collect.Maps.AbstractC11509u
        /* renamed from: a */
        public Set mo40773a() {
            return new a();
        }

        @Override // com.google.common.collect.Maps.AbstractC11509u
        /* renamed from: b */
        public Set mo40780g() {
            return new c();
        }

        @Override // com.google.common.collect.Maps.AbstractC11509u
        /* renamed from: c */
        public Collection mo41245c() {
            return new d();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return StandardTable.this.contains(obj, this.f35439d);
        }

        /* renamed from: d */
        public boolean m41301d(InterfaceC11268p interfaceC11268p) {
            Iterator<Map.Entry<R, Map<C, V>>> it = StandardTable.this.backingMap.entrySet().iterator();
            boolean z11 = false;
            while (it.hasNext()) {
                Map.Entry<R, Map<C, V>> next = it.next();
                Map<C, V> value = next.getValue();
                V v11 = value.get(this.f35439d);
                if (v11 != null && interfaceC11268p.apply(Maps.m41213j(next.getKey(), v11))) {
                    value.remove(this.f35439d);
                    if (value.isEmpty()) {
                        it.remove();
                    }
                    z11 = true;
                }
            }
            return z11;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object get(Object obj) {
            return StandardTable.this.get(obj, this.f35439d);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractMap, java.util.Map
        public Object put(Object obj, Object obj2) {
            return StandardTable.this.put(obj, this.f35439d, obj2);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object remove(Object obj) {
            return StandardTable.this.remove(obj, this.f35439d);
        }
    }

    /* renamed from: com.google.common.collect.StandardTable$d */
    public class C11550d extends AbstractIterator {

        /* renamed from: c */
        public final Map f35448c;

        /* renamed from: d */
        public final Iterator f35449d;

        /* renamed from: e */
        public Iterator f35450e;

        public C11550d() {
            this.f35448c = (Map) StandardTable.this.factory.get();
            this.f35449d = StandardTable.this.backingMap.values().iterator();
            this.f35450e = Iterators.m41069h();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.AbstractIterator
        /* renamed from: a */
        public Object mo40768a() {
            while (true) {
                if (this.f35450e.hasNext()) {
                    Map.Entry entry = (Map.Entry) this.f35450e.next();
                    if (!this.f35448c.containsKey(entry.getKey())) {
                        this.f35448c.put(entry.getKey(), entry.getValue());
                        return entry.getKey();
                    }
                } else {
                    if (!this.f35449d.hasNext()) {
                        return m40769b();
                    }
                    this.f35450e = ((Map) this.f35449d.next()).entrySet().iterator();
                }
            }
        }
    }

    /* renamed from: com.google.common.collect.StandardTable$e */
    public class C11551e extends AbstractC11555i {
        public C11551e() {
            super();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return StandardTable.this.containsColumn(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return StandardTable.this.createColumnKeyIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            boolean z11 = false;
            if (obj == null) {
                return false;
            }
            Iterator<Map<C, V>> it = StandardTable.this.backingMap.values().iterator();
            while (it.hasNext()) {
                Map<C, V> next = it.next();
                if (next.keySet().remove(obj)) {
                    if (next.isEmpty()) {
                        it.remove();
                    }
                    z11 = true;
                }
            }
            return z11;
        }

        @Override // com.google.common.collect.Sets.AbstractC11534b, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection collection) {
            AbstractC11267o.m40615p(collection);
            Iterator<Map<C, V>> it = StandardTable.this.backingMap.values().iterator();
            boolean z11 = false;
            while (it.hasNext()) {
                Map<C, V> next = it.next();
                if (Iterators.m41079r(next.keySet().iterator(), collection)) {
                    if (next.isEmpty()) {
                        it.remove();
                    }
                    z11 = true;
                }
            }
            return z11;
        }

        @Override // com.google.common.collect.Sets.AbstractC11534b, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection collection) {
            AbstractC11267o.m40615p(collection);
            Iterator<Map<C, V>> it = StandardTable.this.backingMap.values().iterator();
            boolean z11 = false;
            while (it.hasNext()) {
                Map<C, V> next = it.next();
                if (next.keySet().retainAll(collection)) {
                    if (next.isEmpty()) {
                        it.remove();
                    }
                    z11 = true;
                }
            }
            return z11;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return Iterators.m41082u(iterator());
        }
    }

    /* renamed from: com.google.common.collect.StandardTable$f */
    public class C11552f extends Maps.AbstractC11509u {

        /* renamed from: com.google.common.collect.StandardTable$f$a */
        public class a extends AbstractC11555i {

            /* renamed from: com.google.common.collect.StandardTable$f$a$a, reason: collision with other inner class name */
            public class C23696a implements InterfaceC11259g {
                public C23696a() {
                }

                @Override // com.google.common.base.InterfaceC11259g
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public Map apply(Object obj) {
                    return StandardTable.this.column(obj);
                }
            }

            public a() {
                super();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                if (!StandardTable.this.containsColumn(entry.getKey())) {
                    return false;
                }
                Map map = C11552f.this.get(entry.getKey());
                Objects.requireNonNull(map);
                return map.equals(entry.getValue());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator iterator() {
                return Maps.m41207d(StandardTable.this.columnKeySet(), new C23696a());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                if (!contains(obj) || !(obj instanceof Map.Entry)) {
                    return false;
                }
                StandardTable.this.removeColumn(((Map.Entry) obj).getKey());
                return true;
            }

            @Override // com.google.common.collect.Sets.AbstractC11534b, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean removeAll(Collection collection) {
                AbstractC11267o.m40615p(collection);
                return Sets.m41291g(this, collection.iterator());
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.Sets.AbstractC11534b, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean retainAll(Collection collection) {
                AbstractC11267o.m40615p(collection);
                Iterator it = Lists.m41113k(StandardTable.this.columnKeySet().iterator()).iterator();
                boolean z11 = false;
                while (it.hasNext()) {
                    Object next = it.next();
                    if (!collection.contains(Maps.m41213j(next, StandardTable.this.column(next)))) {
                        StandardTable.this.removeColumn(next);
                        z11 = true;
                    }
                }
                return z11;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return StandardTable.this.columnKeySet().size();
            }
        }

        /* renamed from: com.google.common.collect.StandardTable$f$b */
        public class b extends Maps.C11508t {
            public b() {
                super(C11552f.this);
            }

            @Override // com.google.common.collect.Maps.C11508t, java.util.AbstractCollection, java.util.Collection
            public boolean remove(Object obj) {
                for (Map.Entry entry : C11552f.this.entrySet()) {
                    if (((Map) entry.getValue()).equals(obj)) {
                        StandardTable.this.removeColumn(entry.getKey());
                        return true;
                    }
                }
                return false;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.Maps.C11508t, java.util.AbstractCollection, java.util.Collection
            public boolean removeAll(Collection collection) {
                AbstractC11267o.m40615p(collection);
                Iterator it = Lists.m41113k(StandardTable.this.columnKeySet().iterator()).iterator();
                boolean z11 = false;
                while (it.hasNext()) {
                    Object next = it.next();
                    if (collection.contains(StandardTable.this.column(next))) {
                        StandardTable.this.removeColumn(next);
                        z11 = true;
                    }
                }
                return z11;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.Maps.C11508t, java.util.AbstractCollection, java.util.Collection
            public boolean retainAll(Collection collection) {
                AbstractC11267o.m40615p(collection);
                Iterator it = Lists.m41113k(StandardTable.this.columnKeySet().iterator()).iterator();
                boolean z11 = false;
                while (it.hasNext()) {
                    Object next = it.next();
                    if (!collection.contains(StandardTable.this.column(next))) {
                        StandardTable.this.removeColumn(next);
                        z11 = true;
                    }
                }
                return z11;
            }
        }

        public C11552f() {
        }

        @Override // com.google.common.collect.Maps.AbstractC11509u
        /* renamed from: a */
        public Set mo40773a() {
            return new a();
        }

        @Override // com.google.common.collect.Maps.AbstractC11509u
        /* renamed from: c */
        public Collection mo41245c() {
            return new b();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return StandardTable.this.containsColumn(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Map get(Object obj) {
            if (!StandardTable.this.containsColumn(obj)) {
                return null;
            }
            StandardTable standardTable = StandardTable.this;
            Objects.requireNonNull(obj);
            return standardTable.column(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Map remove(Object obj) {
            if (StandardTable.this.containsColumn(obj)) {
                return StandardTable.this.removeColumn(obj);
            }
            return null;
        }

        @Override // com.google.common.collect.Maps.AbstractC11509u, java.util.AbstractMap, java.util.Map
        /* renamed from: keySet */
        public Set mo40781h() {
            return StandardTable.this.columnKeySet();
        }
    }

    /* renamed from: com.google.common.collect.StandardTable$g */
    public class C11553g extends Maps.AbstractC11500l {

        /* renamed from: a */
        public final Object f35457a;

        /* renamed from: b */
        public Map f35458b;

        /* renamed from: com.google.common.collect.StandardTable$g$a */
        public class a implements Iterator {

            /* renamed from: a */
            public final /* synthetic */ Iterator f35460a;

            public a(Iterator it) {
                this.f35460a = it;
            }

            @Override // java.util.Iterator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Map.Entry next() {
                return C11553g.this.m41309e((Map.Entry) this.f35460a.next());
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f35460a.hasNext();
            }

            @Override // java.util.Iterator
            public void remove() {
                this.f35460a.remove();
                C11553g.this.mo41307c();
            }
        }

        /* renamed from: com.google.common.collect.StandardTable$g$b */
        public class b extends AbstractC11629w {

            /* renamed from: a */
            public final /* synthetic */ Map.Entry f35462a;

            public b(C11553g c11553g, Map.Entry entry) {
                this.f35462a = entry;
            }

            @Override // com.google.common.collect.AbstractC11635z
            /* renamed from: b */
            public Map.Entry delegate() {
                return this.f35462a;
            }

            @Override // com.google.common.collect.AbstractC11629w, java.util.Map.Entry
            public boolean equals(Object obj) {
                return standardEquals(obj);
            }

            @Override // com.google.common.collect.AbstractC11629w, java.util.Map.Entry
            public Object setValue(Object obj) {
                return super.setValue(AbstractC11267o.m40615p(obj));
            }
        }

        public C11553g(Object obj) {
            this.f35457a = AbstractC11267o.m40615p(obj);
        }

        @Override // com.google.common.collect.Maps.AbstractC11500l
        /* renamed from: a */
        public Iterator mo40813a() {
            m41308d();
            Map map = this.f35458b;
            return map == null ? Iterators.m41071j() : new a(map.entrySet().iterator());
        }

        /* renamed from: b */
        public Map mo41306b() {
            return StandardTable.this.backingMap.get(this.f35457a);
        }

        /* renamed from: c */
        public void mo41307c() {
            m41308d();
            Map map = this.f35458b;
            if (map == null || !map.isEmpty()) {
                return;
            }
            StandardTable.this.backingMap.remove(this.f35457a);
            this.f35458b = null;
        }

        @Override // com.google.common.collect.Maps.AbstractC11500l, java.util.AbstractMap, java.util.Map
        public void clear() {
            m41308d();
            Map map = this.f35458b;
            if (map != null) {
                map.clear();
            }
            mo41307c();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            Map map;
            m41308d();
            return (obj == null || (map = this.f35458b) == null || !Maps.m41225v(map, obj)) ? false : true;
        }

        /* renamed from: d */
        public final void m41308d() {
            Map map = this.f35458b;
            if (map == null || (map.isEmpty() && StandardTable.this.backingMap.containsKey(this.f35457a))) {
                this.f35458b = mo41306b();
            }
        }

        /* renamed from: e */
        public Map.Entry m41309e(Map.Entry entry) {
            return new b(this, entry);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object get(Object obj) {
            Map map;
            m41308d();
            if (obj == null || (map = this.f35458b) == null) {
                return null;
            }
            return Maps.m41226w(map, obj);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractMap, java.util.Map
        public Object put(Object obj, Object obj2) {
            AbstractC11267o.m40615p(obj);
            AbstractC11267o.m40615p(obj2);
            Map map = this.f35458b;
            return (map == null || map.isEmpty()) ? StandardTable.this.put(this.f35457a, obj, obj2) : this.f35458b.put(obj, obj2);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object remove(Object obj) {
            m41308d();
            Map map = this.f35458b;
            if (map == null) {
                return null;
            }
            Object objM41227x = Maps.m41227x(map, obj);
            mo41307c();
            return objM41227x;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            m41308d();
            Map map = this.f35458b;
            if (map == null) {
                return 0;
            }
            return map.size();
        }
    }

    /* renamed from: com.google.common.collect.StandardTable$h */
    public class C11554h extends Maps.AbstractC11509u {

        /* renamed from: com.google.common.collect.StandardTable$h$a */
        public class a extends AbstractC11555i {

            /* renamed from: com.google.common.collect.StandardTable$h$a$a, reason: collision with other inner class name */
            public class C23697a implements InterfaceC11259g {
                public C23697a() {
                }

                @Override // com.google.common.base.InterfaceC11259g
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public Map apply(Object obj) {
                    return StandardTable.this.row(obj);
                }
            }

            public a() {
                super();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (entry.getKey() != null && (entry.getValue() instanceof Map) && AbstractC11611n.m41497c(StandardTable.this.backingMap.entrySet(), entry)) {
                        return true;
                    }
                }
                return false;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator iterator() {
                return Maps.m41207d(StandardTable.this.backingMap.keySet(), new C23697a());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (entry.getKey() != null && (entry.getValue() instanceof Map) && StandardTable.this.backingMap.entrySet().remove(entry)) {
                        return true;
                    }
                }
                return false;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return StandardTable.this.backingMap.size();
            }
        }

        public C11554h() {
        }

        @Override // com.google.common.collect.Maps.AbstractC11509u
        /* renamed from: a */
        public Set mo40773a() {
            return new a();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return StandardTable.this.containsRow(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Map get(Object obj) {
            if (!StandardTable.this.containsRow(obj)) {
                return null;
            }
            StandardTable standardTable = StandardTable.this;
            Objects.requireNonNull(obj);
            return standardTable.row(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Map remove(Object obj) {
            if (obj == null) {
                return null;
            }
            return StandardTable.this.backingMap.remove(obj);
        }
    }

    /* renamed from: com.google.common.collect.StandardTable$i */
    public abstract class AbstractC11555i extends Sets.AbstractC11534b {
        public AbstractC11555i() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            StandardTable.this.backingMap.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return StandardTable.this.backingMap.isEmpty();
        }
    }

    public StandardTable(Map<R, Map<C, V>> map, InterfaceC11271s interfaceC11271s) {
        this.backingMap = map;
        this.factory = interfaceC11271s;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean containsMapping(@CheckForNull Object obj, @CheckForNull Object obj2, @CheckForNull Object obj3) {
        return obj3 != null && obj3.equals(get(obj, obj2));
    }

    private Map<C, V> getOrCreate(R r11) {
        Map<C, V> map = this.backingMap.get(r11);
        if (map != null) {
            return map;
        }
        Map<C, V> map2 = (Map) this.factory.get();
        this.backingMap.put(r11, map2);
        return map2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @CanIgnoreReturnValue
    public Map<R, V> removeColumn(@CheckForNull Object obj) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Map.Entry<R, Map<C, V>>> it = this.backingMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<R, Map<C, V>> next = it.next();
            V vRemove = next.getValue().remove(obj);
            if (vRemove != null) {
                linkedHashMap.put(next.getKey(), vRemove);
                if (next.getValue().isEmpty()) {
                    it.remove();
                }
            }
        }
        return linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean removeMapping(@CheckForNull Object obj, @CheckForNull Object obj2, @CheckForNull Object obj3) {
        if (!containsMapping(obj, obj2, obj3)) {
            return false;
        }
        remove(obj, obj2);
        return true;
    }

    @Override // com.google.common.collect.AbstractC11601i
    public Iterator<InterfaceC11581a1.a> cellIterator() {
        return new C11548b();
    }

    @Override // com.google.common.collect.AbstractC11601i, com.google.common.collect.InterfaceC11581a1
    public Set<InterfaceC11581a1.a> cellSet() {
        return super.cellSet();
    }

    @Override // com.google.common.collect.AbstractC11601i, com.google.common.collect.InterfaceC11581a1
    public void clear() {
        this.backingMap.clear();
    }

    @Override // com.google.common.collect.InterfaceC11581a1
    public Map<R, V> column(C c11) {
        return new C11549c(c11);
    }

    @Override // com.google.common.collect.InterfaceC11581a1
    public Set<C> columnKeySet() {
        Set<C> set = this.columnKeySet;
        if (set != null) {
            return set;
        }
        C11551e c11551e = new C11551e();
        this.columnKeySet = c11551e;
        return c11551e;
    }

    @Override // com.google.common.collect.InterfaceC11581a1
    public Map<C, Map<R, V>> columnMap() {
        StandardTable<R, C, V>.C11552f c11552f = this.columnMap;
        if (c11552f != null) {
            return c11552f;
        }
        StandardTable<R, C, V>.C11552f c11552f2 = new C11552f();
        this.columnMap = c11552f2;
        return c11552f2;
    }

    @Override // com.google.common.collect.AbstractC11601i, com.google.common.collect.InterfaceC11581a1
    public boolean contains(@CheckForNull Object obj, @CheckForNull Object obj2) {
        return (obj == null || obj2 == null || !super.contains(obj, obj2)) ? false : true;
    }

    @Override // com.google.common.collect.AbstractC11601i, com.google.common.collect.InterfaceC11581a1
    public boolean containsColumn(@CheckForNull Object obj) {
        if (obj == null) {
            return false;
        }
        Iterator<Map<C, V>> it = this.backingMap.values().iterator();
        while (it.hasNext()) {
            if (Maps.m41225v(it.next(), obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.common.collect.AbstractC11601i, com.google.common.collect.InterfaceC11581a1
    public boolean containsRow(@CheckForNull Object obj) {
        return obj != null && Maps.m41225v(this.backingMap, obj);
    }

    @Override // com.google.common.collect.AbstractC11601i, com.google.common.collect.InterfaceC11581a1
    public boolean containsValue(@CheckForNull Object obj) {
        return obj != null && super.containsValue(obj);
    }

    public Iterator<C> createColumnKeyIterator() {
        return new C11550d();
    }

    public Map<R, Map<C, V>> createRowMap() {
        return new C11554h();
    }

    @Override // com.google.common.collect.AbstractC11601i, com.google.common.collect.InterfaceC11581a1
    @CheckForNull
    public V get(@CheckForNull Object obj, @CheckForNull Object obj2) {
        if (obj == null || obj2 == null) {
            return null;
        }
        return (V) super.get(obj, obj2);
    }

    @Override // com.google.common.collect.AbstractC11601i, com.google.common.collect.InterfaceC11581a1
    public boolean isEmpty() {
        return this.backingMap.isEmpty();
    }

    @Override // com.google.common.collect.AbstractC11601i, com.google.common.collect.InterfaceC11581a1
    @CanIgnoreReturnValue
    @CheckForNull
    public V put(R r11, C c11, V v11) {
        AbstractC11267o.m40615p(r11);
        AbstractC11267o.m40615p(c11);
        AbstractC11267o.m40615p(v11);
        return getOrCreate(r11).put(c11, v11);
    }

    @Override // com.google.common.collect.InterfaceC11581a1
    @CanIgnoreReturnValue
    @CheckForNull
    public V remove(@CheckForNull Object obj, @CheckForNull Object obj2) {
        Map map;
        if (obj == null || obj2 == null || (map = (Map) Maps.m41226w(this.backingMap, obj)) == null) {
            return null;
        }
        V v11 = (V) map.remove(obj2);
        if (map.isEmpty()) {
            this.backingMap.remove(obj);
        }
        return v11;
    }

    @Override // com.google.common.collect.InterfaceC11581a1
    public Map<C, V> row(R r11) {
        return new C11553g(r11);
    }

    @Override // com.google.common.collect.InterfaceC11581a1
    public Set<R> rowKeySet() {
        return rowMap().keySet();
    }

    @Override // com.google.common.collect.InterfaceC11581a1
    public Map<R, Map<C, V>> rowMap() {
        Map<R, Map<C, V>> map = this.rowMap;
        if (map != null) {
            return map;
        }
        Map<R, Map<C, V>> mapCreateRowMap = createRowMap();
        this.rowMap = mapCreateRowMap;
        return mapCreateRowMap;
    }

    @Override // com.google.common.collect.InterfaceC11581a1
    public int size() {
        Iterator<Map<C, V>> it = this.backingMap.values().iterator();
        int size = 0;
        while (it.hasNext()) {
            size += it.next().size();
        }
        return size;
    }

    @Override // com.google.common.collect.AbstractC11601i, com.google.common.collect.InterfaceC11581a1
    public Collection<V> values() {
        return super.values();
    }
}
