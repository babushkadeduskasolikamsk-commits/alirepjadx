package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.networktasks.internal.ConfigProvider;
import kotlin.Lazy;
import kotlin.LazyKt;
import org.jetbrains.annotations.NotNull;

/* renamed from: io.appmetrica.analytics.impl.nb */
/* loaded from: classes6.dex */
public final class C16454nb implements ConfigProvider {

    /* renamed from: a */
    public final C16348j5 f48236a;

    /* renamed from: b */
    public final Lazy f48237b = LazyKt.lazy(new C16429mb(this));

    public C16454nb(@NotNull C16348j5 c16348j5) {
        this.f48236a = c16348j5;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.ConfigProvider
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C15798Mg getConfig() {
        return (C15798Mg) this.f48237b.getValue();
    }
}
