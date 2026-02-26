package org.jetbrains.kotlin.tooling.core;

import java.util.concurrent.locks.Lock;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.kotlin.tooling.core.InternerImpl;

@Metadata(m57990d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0012\u0010\u0000\u001a\u00020\u00012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u001a\u0012\u0010\u0004\u001a\u00020\u00012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¨\u0006\u0005"}, m57991d2 = {"Interner", "Lorg/jetbrains/kotlin/tooling/core/Interner;", "lock", "Ljava/util/concurrent/locks/Lock;", "WeakInterner", "kotlin-tooling-core"}, m57992k = 2, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public final class InternerKt {
    @NotNull
    public static final Interner Interner(@Nullable Lock lock) {
        return new InternerImpl(new InternerImpl.Store.Strong(), lock);
    }

    public static /* synthetic */ Interner Interner$default(Lock lock, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            lock = null;
        }
        return Interner(lock);
    }

    @NotNull
    public static final Interner WeakInterner(@Nullable Lock lock) {
        return new InternerImpl(new InternerImpl.Store.Weak(), lock);
    }

    public static /* synthetic */ Interner WeakInterner$default(Lock lock, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            lock = null;
        }
        return WeakInterner(lock);
    }
}
