package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.AbstractC11267o;
import com.google.common.primitives.AbstractC11696d;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;

@GwtIncompatible
@ElementTypesAreNonnullByDefault
/* loaded from: classes5.dex */
public final class MutableClassToInstanceMap<B> extends AbstractC11627v implements Map, Serializable {
    private final Map<Class<? extends B>, B> delegate;

    public static final class SerializedForm<B> implements Serializable {
        private static final long serialVersionUID = 0;
        private final Map<Class<? extends B>, B> backingMap;

        public SerializedForm(Map<Class<? extends B>, B> map) {
            this.backingMap = map;
        }

        public Object readResolve() {
            return MutableClassToInstanceMap.create(this.backingMap);
        }
    }

    /* renamed from: com.google.common.collect.MutableClassToInstanceMap$a */
    public class C11520a extends AbstractC11629w {

        /* renamed from: a */
        public final /* synthetic */ Map.Entry f35415a;

        public C11520a(Map.Entry entry) {
            this.f35415a = entry;
        }

        @Override // com.google.common.collect.AbstractC11635z
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry delegate() {
            return this.f35415a;
        }

        @Override // com.google.common.collect.AbstractC11629w, java.util.Map.Entry
        public Object setValue(Object obj) {
            return super.setValue(MutableClassToInstanceMap.cast((Class) getKey(), obj));
        }
    }

    /* renamed from: com.google.common.collect.MutableClassToInstanceMap$b */
    public class C11521b extends AbstractC11583b0 {

        /* renamed from: com.google.common.collect.MutableClassToInstanceMap$b$a */
        public class a extends AbstractC11587c1 {
            public a(C11521b c11521b, Iterator it) {
                super(it);
            }

            @Override // com.google.common.collect.AbstractC11587c1
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Map.Entry mo41086a(Map.Entry entry) {
                return MutableClassToInstanceMap.checkedEntry(entry);
            }
        }

        public C11521b() {
        }

        @Override // com.google.common.collect.AbstractC11621s, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new a(this, delegate().iterator());
        }

        @Override // com.google.common.collect.AbstractC11621s, java.util.Collection, java.util.Set
        public Object[] toArray() {
            return standardToArray();
        }

        @Override // com.google.common.collect.AbstractC11621s, java.util.Collection, java.util.Set
        public Object[] toArray(Object[] objArr) {
            return standardToArray(objArr);
        }

        @Override // com.google.common.collect.AbstractC11621s, com.google.common.collect.AbstractC11635z
        public Set delegate() {
            return MutableClassToInstanceMap.this.delegate().entrySet();
        }
    }

    private MutableClassToInstanceMap(Map<Class<? extends B>, B> map) {
        this.delegate = (Map) AbstractC11267o.m40615p(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @CanIgnoreReturnValue
    @CheckForNull
    public static <B, T extends B> T cast(Class<T> cls, @CheckForNull B b11) {
        return (T) AbstractC11696d.m41764d(cls).cast(b11);
    }

    public static <B> Map.Entry<Class<? extends B>, B> checkedEntry(Map.Entry<Class<? extends B>, B> entry) {
        return new C11520a(entry);
    }

    public static <B> MutableClassToInstanceMap<B> create() {
        return new MutableClassToInstanceMap<>(new HashMap());
    }

    private Object writeReplace() {
        return new SerializedForm(delegate());
    }

    @Override // com.google.common.collect.AbstractC11627v, java.util.Map
    public Set<Map.Entry<Class<? extends B>, B>> entrySet() {
        return new C11521b();
    }

    @CheckForNull
    public <T extends B> T getInstance(Class<T> cls) {
        return (T) cast(cls, get(cls));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.AbstractC11627v, java.util.Map
    @CanIgnoreReturnValue
    @CheckForNull
    public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
        return put((Class<? extends Class<? extends B>>) obj, (Class<? extends B>) obj2);
    }

    @Override // com.google.common.collect.AbstractC11627v, java.util.Map
    public void putAll(Map<? extends Class<? extends B>, ? extends B> map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        for (Map.Entry<Object, Object> entry : linkedHashMap.entrySet()) {
            cast((Class) entry.getKey(), entry.getValue());
        }
        super.putAll(linkedHashMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @CanIgnoreReturnValue
    @CheckForNull
    public <T extends B> T putInstance(Class<T> cls, T t11) {
        return (T) cast(cls, put((Class<? extends Class<T>>) cls, (Class<T>) t11));
    }

    public static <B> MutableClassToInstanceMap<B> create(Map<Class<? extends B>, B> map) {
        return new MutableClassToInstanceMap<>(map);
    }

    @Override // com.google.common.collect.AbstractC11635z
    public Map<Class<? extends B>, B> delegate() {
        return this.delegate;
    }

    @CanIgnoreReturnValue
    @CheckForNull
    public B put(Class<? extends B> cls, B b11) {
        return (B) super.put((Object) cls, cast(cls, b11));
    }
}
