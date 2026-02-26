package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import java.util.Collections;
import java.util.Set;
import javax.annotation.CheckForNull;

@GwtCompatible
@ElementTypesAreNonnullByDefault
/* loaded from: classes5.dex */
final class Absent<T> extends Optional<T> {
    static final Absent<Object> INSTANCE = new Absent<>();
    private static final long serialVersionUID = 0;

    private Absent() {
    }

    private Object readResolve() {
        return INSTANCE;
    }

    public static <T> Optional<T> withType() {
        return INSTANCE;
    }

    @Override // com.google.common.base.Optional
    public Set<T> asSet() {
        return Collections.EMPTY_SET;
    }

    @Override // com.google.common.base.Optional
    public boolean equals(@CheckForNull Object obj) {
        return obj == this;
    }

    @Override // com.google.common.base.Optional
    public T get() {
        throw new IllegalStateException("Optional.get() cannot be called on an absent value");
    }

    @Override // com.google.common.base.Optional
    public int hashCode() {
        return 2040732332;
    }

    @Override // com.google.common.base.Optional
    public boolean isPresent() {
        return false;
    }

    @Override // com.google.common.base.Optional
    /* renamed from: or */
    public T mo40533or(T t11) {
        return (T) AbstractC11267o.m40616q(t11, "use Optional.orNull() instead of Optional.or(null)");
    }

    @Override // com.google.common.base.Optional
    @CheckForNull
    public T orNull() {
        return null;
    }

    @Override // com.google.common.base.Optional
    public String toString() {
        return "Optional.absent()";
    }

    @Override // com.google.common.base.Optional
    public <V> Optional<V> transform(InterfaceC11259g interfaceC11259g) {
        AbstractC11267o.m40615p(interfaceC11259g);
        return Optional.absent();
    }

    @Override // com.google.common.base.Optional
    /* renamed from: or */
    public Optional<T> mo40531or(Optional<? extends T> optional) {
        return (Optional) AbstractC11267o.m40615p(optional);
    }

    @Override // com.google.common.base.Optional
    /* renamed from: or */
    public T mo40532or(InterfaceC11271s interfaceC11271s) {
        return (T) AbstractC11267o.m40616q(interfaceC11271s.get(), "use Optional.orNull() instead of a Supplier that returns null");
    }
}
