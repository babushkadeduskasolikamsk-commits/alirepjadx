package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.toggle.SimpleThreadSafeToggle;
import java.util.WeakHashMap;
import org.jetbrains.annotations.NotNull;

/* renamed from: io.appmetrica.analytics.impl.Dn */
/* loaded from: classes6.dex */
public final class C15583Dn extends SimpleThreadSafeToggle {

    /* renamed from: a */
    public final WeakHashMap f46035a;

    public C15583Dn() {
        super(false, "[WakelocksToggle]");
        this.f46035a = new WeakHashMap();
    }

    /* renamed from: a */
    public final synchronized void m53756a(@NotNull Object obj) {
        this.f46035a.put(obj, null);
        if (this.f46035a.size() == 1) {
            updateState(true);
        }
    }

    /* renamed from: b */
    public final synchronized void m53757b(@NotNull Object obj) {
        this.f46035a.remove(obj);
        if (this.f46035a.isEmpty()) {
            updateState(false);
        }
    }
}
