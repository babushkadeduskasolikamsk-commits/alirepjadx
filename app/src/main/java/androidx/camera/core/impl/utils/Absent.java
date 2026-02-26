package androidx.camera.core.impl.utils;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.AbstractC1614i;
import androidx.core.util.InterfaceC1615j;

/* loaded from: classes3.dex */
final class Absent<T> extends Optional<T> {
    static final Absent<Object> sInstance = new Absent<>();
    private static final long serialVersionUID = 0;

    private Absent() {
    }

    private Object readResolve() {
        return sInstance;
    }

    public static <T> Optional<T> withType() {
        return sInstance;
    }

    @Override // androidx.camera.core.impl.utils.Optional
    public boolean equals(@Nullable Object obj) {
        return obj == this;
    }

    @Override // androidx.camera.core.impl.utils.Optional
    @NonNull
    public T get() {
        throw new IllegalStateException("Optional.get() cannot be called on an absent value");
    }

    @Override // androidx.camera.core.impl.utils.Optional
    public int hashCode() {
        return 2040732332;
    }

    @Override // androidx.camera.core.impl.utils.Optional
    public boolean isPresent() {
        return false;
    }

    @Override // androidx.camera.core.impl.utils.Optional
    @NonNull
    /* renamed from: or */
    public T mo4281or(@NonNull T t11) {
        return (T) AbstractC1614i.m7169h(t11, "use Optional.orNull() instead of Optional.or(null)");
    }

    @Override // androidx.camera.core.impl.utils.Optional
    @Nullable
    public T orNull() {
        return null;
    }

    @Override // androidx.camera.core.impl.utils.Optional
    @NonNull
    public String toString() {
        return "Optional.absent()";
    }

    @Override // androidx.camera.core.impl.utils.Optional
    @NonNull
    /* renamed from: or */
    public Optional<T> mo4279or(@NonNull Optional<? extends T> optional) {
        return (Optional) AbstractC1614i.m7168g(optional);
    }

    @Override // androidx.camera.core.impl.utils.Optional
    @NonNull
    /* renamed from: or */
    public T mo4280or(@NonNull InterfaceC1615j interfaceC1615j) {
        return (T) AbstractC1614i.m7169h(interfaceC1615j.get(), "use Optional.orNull() instead of a Supplier that returns null");
    }
}
