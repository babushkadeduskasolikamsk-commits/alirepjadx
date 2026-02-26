package androidx.camera.core.impl.utils;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.AbstractC1614i;
import androidx.core.util.InterfaceC1615j;
import java.io.Serializable;

/* loaded from: classes3.dex */
public abstract class Optional<T> implements Serializable {
    private static final long serialVersionUID = 0;

    @NonNull
    public static <T> Optional<T> absent() {
        return Absent.withType();
    }

    @NonNull
    public static <T> Optional<T> fromNullable(@Nullable T t11) {
        return t11 == null ? absent() : new Present(t11);
    }

    @NonNull
    /* renamed from: of */
    public static <T> Optional<T> m4303of(@NonNull T t11) {
        return new Present(AbstractC1614i.m7168g(t11));
    }

    public abstract boolean equals(@Nullable Object obj);

    @NonNull
    public abstract T get();

    public abstract int hashCode();

    public abstract boolean isPresent();

    @NonNull
    /* renamed from: or */
    public abstract Optional<T> mo4279or(@NonNull Optional<? extends T> optional);

    @NonNull
    /* renamed from: or */
    public abstract T mo4280or(@NonNull InterfaceC1615j interfaceC1615j);

    @NonNull
    /* renamed from: or */
    public abstract T mo4281or(@NonNull T t11);

    @Nullable
    public abstract T orNull();

    @NonNull
    public abstract String toString();
}
