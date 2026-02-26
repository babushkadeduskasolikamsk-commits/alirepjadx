package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.networktasks.internal.BaseRequestConfig;

/* renamed from: io.appmetrica.analytics.impl.X4 */
/* loaded from: classes6.dex */
public abstract class AbstractC16049X4 extends AbstractC16623u5 {
    public AbstractC16049X4(@NonNull BaseRequestConfig.ComponentLoader<Object, Object, C15835O5> componentLoader, @NonNull C16539ql c16539ql, @NonNull BaseRequestConfig.BaseRequestArguments<C15614F4, Object> baseRequestArguments) {
        super(componentLoader, c16539ql, baseRequestArguments);
    }

    @Override // io.appmetrica.analytics.impl.AbstractC16623u5
    /* renamed from: a */
    public final void mo54204a(@NonNull Object obj) {
        C15614F4 c15614f4 = (C15614F4) obj;
        synchronized (this) {
            super.mo54204a((Object) c15614f4);
        }
    }

    /* renamed from: a */
    public final synchronized void m54414a(@NonNull C15614F4 c15614f4) {
        super.mo54204a((Object) c15614f4);
    }
}
