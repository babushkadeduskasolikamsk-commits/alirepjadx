package ru.aliexpress.mixer.experimental.components.fusion;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.serialization.json.JsonElement;
import org.jetbrains.annotations.NotNull;
import zd0.InterfaceC23395a;

/* renamed from: ru.aliexpress.mixer.experimental.components.fusion.b */
/* loaded from: classes3.dex */
public final class C20912b implements InterfaceC23395a {

    /* renamed from: a */
    public final String f62020a;

    /* renamed from: b */
    public final Function1 f62021b;

    /* renamed from: c */
    public final String f62022c;

    /* renamed from: d */
    public final KClass f62023d;

    public C20912b(String key, Function1 handle) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(handle, "handle");
        this.f62020a = key;
        this.f62021b = handle;
        this.f62023d = Reflection.getOrCreateKotlinClass(JsonElement.class);
    }

    @Override // zd0.InterfaceC23395a
    /* renamed from: a */
    public KClass mo698a() {
        return this.f62023d;
    }

    @Override // zd0.InterfaceC23395a
    /* renamed from: b */
    public String mo699b() {
        return this.f62022c;
    }

    @Override // zd0.InterfaceC23395a
    public String getId() {
        return toString();
    }

    @Override // zd0.InterfaceC23395a
    public String getKey() {
        return this.f62020a;
    }

    @Override // zd0.InterfaceC23395a
    public void onEvent(@NotNull JsonElement params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.f62021b.invoke(params);
    }
}
