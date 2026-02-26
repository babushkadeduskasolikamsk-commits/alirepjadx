package com.google.common.base;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.errorprone.annotations.DoNotMock;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Set;
import javax.annotation.CheckForNull;

@DoNotMock
@GwtCompatible
@ElementTypesAreNonnullByDefault
/* loaded from: classes5.dex */
public abstract class Optional<T> implements Serializable {
    private static final long serialVersionUID = 0;

    /* renamed from: com.google.common.base.Optional$a */
    public class C11246a implements Iterable {

        /* renamed from: a */
        public final /* synthetic */ Iterable f34925a;

        /* renamed from: com.google.common.base.Optional$a$a */
        public class a extends AbstractIterator {

            /* renamed from: c */
            public final Iterator f34926c;

            public a() {
                this.f34926c = (Iterator) AbstractC11267o.m40615p(C11246a.this.f34925a.iterator());
            }

            @Override // com.google.common.base.AbstractIterator
            /* renamed from: a */
            public Object mo40534a() {
                while (this.f34926c.hasNext()) {
                    Optional optional = (Optional) this.f34926c.next();
                    if (optional.isPresent()) {
                        return optional.get();
                    }
                }
                return m40535b();
            }
        }

        public C11246a(Iterable iterable) {
            this.f34925a = iterable;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return new a();
        }
    }

    public static <T> Optional<T> absent() {
        return Absent.withType();
    }

    public static <T> Optional<T> fromNullable(@CheckForNull T t11) {
        return t11 == null ? absent() : new Present(t11);
    }

    /* renamed from: of */
    public static <T> Optional<T> m40541of(T t11) {
        return new Present(AbstractC11267o.m40615p(t11));
    }

    @Beta
    public static <T> Iterable<T> presentInstances(Iterable<? extends Optional<? extends T>> iterable) {
        AbstractC11267o.m40615p(iterable);
        return new C11246a(iterable);
    }

    public abstract Set<T> asSet();

    public abstract boolean equals(@CheckForNull Object obj);

    public abstract T get();

    public abstract int hashCode();

    public abstract boolean isPresent();

    /* renamed from: or */
    public abstract Optional<T> mo40531or(Optional<? extends T> optional);

    @Beta
    /* renamed from: or */
    public abstract T mo40532or(InterfaceC11271s interfaceC11271s);

    /* renamed from: or */
    public abstract T mo40533or(T t11);

    @CheckForNull
    public abstract T orNull();

    public abstract String toString();

    public abstract <V> Optional<V> transform(InterfaceC11259g interfaceC11259g);
}
