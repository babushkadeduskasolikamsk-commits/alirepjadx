package ru.aliexpress.mixer.experimental.components.fusion;

import com.fusion.external.InterfaceC8679c;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;
import zd0.C23396b;

/* renamed from: ru.aliexpress.mixer.experimental.components.fusion.c */
/* loaded from: classes3.dex */
public final class C20913c implements InterfaceC8679c {

    /* renamed from: a */
    public final FusionMixerViewModel f62024a;

    public C20913c(FusionMixerViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f62024a = viewModel;
    }

    @Override // com.fusion.external.InterfaceC8679c
    /* renamed from: a */
    public String mo32861a(String key, boolean z11, boolean z12, Function1 onEvent) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(onEvent, "onEvent");
        return this.f62024a.m66978g1(new C20912b(key, onEvent), z11, z12);
    }

    @Override // com.fusion.external.InterfaceC8679c
    /* renamed from: b */
    public void mo32862b(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.f62024a.mo20558f1(path);
    }

    @Override // com.fusion.external.InterfaceC8679c
    /* renamed from: c */
    public JsonElement mo32863c(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (JsonElement) C23396b.m74044d(this.f62024a.m67121z0(), key, null, 2, null);
    }

    @Override // com.fusion.external.InterfaceC8679c
    /* renamed from: d */
    public void mo32864d(String key, JsonElement params, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(params, "params");
        this.f62024a.m67121z0().m74051f(key, params, str);
    }

    @Override // com.fusion.external.InterfaceC8679c
    /* renamed from: e */
    public void mo32865e(String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        this.f62024a.m66979h1(token);
    }
}
