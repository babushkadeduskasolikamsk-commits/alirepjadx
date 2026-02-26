package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: io.appmetrica.analytics.impl.mn */
/* loaded from: classes6.dex */
public final class C16441mn implements InterfaceC15570Da {
    @Override // io.appmetrica.analytics.impl.InterfaceC15570Da
    @Nullable
    /* renamed from: a */
    public final String mo53735a(@NotNull Context context) {
        ProtobufStateStorage<Object> protobufStateStorageMo54359a;
        C16639ul c16639ul;
        try {
            AbstractC16190cm abstractC16190cmM54643a = C16165bm.m54643a(C16639ul.class);
            if (abstractC16190cmM54643a == null || (protobufStateStorageMo54359a = abstractC16190cmM54643a.mo54359a(context, abstractC16190cmM54643a.mo54360c(context))) == null || (c16639ul = (C16639ul) protobufStateStorageMo54359a.read()) == null) {
                return null;
            }
            return c16639ul.f48715a;
        } catch (Throwable unused) {
            return null;
        }
    }
}
