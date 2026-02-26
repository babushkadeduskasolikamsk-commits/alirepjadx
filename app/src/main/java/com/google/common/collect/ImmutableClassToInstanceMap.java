package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.AbstractC11267o;
import com.google.common.collect.ImmutableMap;
import com.google.common.primitives.AbstractC11696d;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.DoNotCall;
import com.google.errorprone.annotations.Immutable;
import java.io.Serializable;
import java.util.Map;
import javax.annotation.CheckForNull;

@Immutable
@GwtIncompatible
@ElementTypesAreNonnullByDefault
/* loaded from: classes5.dex */
public final class ImmutableClassToInstanceMap<B> extends AbstractC11627v implements Map, Serializable {
    private static final ImmutableClassToInstanceMap<Object> EMPTY = new ImmutableClassToInstanceMap<>(ImmutableMap.m40915of());
    private final ImmutableMap<Class<? extends B>, B> delegate;

    /* renamed from: com.google.common.collect.ImmutableClassToInstanceMap$b */
    public static final class C11403b {

        /* renamed from: a */
        public final ImmutableMap.C11413b f35222a = ImmutableMap.builder();

        /* renamed from: b */
        public static Object m40875b(Class cls, Object obj) {
            return AbstractC11696d.m41764d(cls).cast(obj);
        }

        /* renamed from: a */
        public ImmutableClassToInstanceMap m40876a() {
            ImmutableMap immutableMapMo40861a = this.f35222a.mo40861a();
            return immutableMapMo40861a.isEmpty() ? ImmutableClassToInstanceMap.m40873of() : new ImmutableClassToInstanceMap(immutableMapMo40861a);
        }

        /* renamed from: c */
        public C11403b m40877c(Map map) {
            for (Map.Entry entry : map.entrySet()) {
                Class cls = (Class) entry.getKey();
                this.f35222a.mo40863d(cls, m40875b(cls, entry.getValue()));
            }
            return this;
        }
    }

    public static <B> C11403b builder() {
        return new C11403b();
    }

    public static <B, S extends B> ImmutableClassToInstanceMap<B> copyOf(Map<? extends Class<? extends S>, ? extends S> map) {
        return map instanceof ImmutableClassToInstanceMap ? (ImmutableClassToInstanceMap) map : new C11403b().m40877c(map).m40876a();
    }

    /* renamed from: of */
    public static <B> ImmutableClassToInstanceMap<B> m40873of() {
        return (ImmutableClassToInstanceMap<B>) EMPTY;
    }

    @CheckForNull
    public <T extends B> T getInstance(Class<T> cls) {
        return this.delegate.get(AbstractC11267o.m40615p(cls));
    }

    @CheckForNull
    @DoNotCall
    @Deprecated
    @CanIgnoreReturnValue
    public <T extends B> T putInstance(Class<T> cls, T t11) {
        throw new UnsupportedOperationException();
    }

    public Object readResolve() {
        return isEmpty() ? m40873of() : this;
    }

    private ImmutableClassToInstanceMap(ImmutableMap<Class<? extends B>, B> immutableMap) {
        this.delegate = immutableMap;
    }

    /* renamed from: of */
    public static <B, T extends B> ImmutableClassToInstanceMap<B> m40874of(Class<T> cls, T t11) {
        return new ImmutableClassToInstanceMap<>(ImmutableMap.m40916of(cls, t11));
    }

    @Override // com.google.common.collect.AbstractC11635z
    public Map<Class<? extends B>, B> delegate() {
        return this.delegate;
    }
}
