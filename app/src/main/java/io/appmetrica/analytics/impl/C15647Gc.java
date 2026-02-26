package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.coreapi.internal.data.JsonParser;
import io.appmetrica.analytics.modulesapi.internal.service.RemoteConfigExtensionConfiguration;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* renamed from: io.appmetrica.analytics.impl.Gc */
/* loaded from: classes6.dex */
public final class C15647Gc implements JsonParser, Converter {

    /* renamed from: a */
    public final RemoteConfigExtensionConfiguration f46153a;

    /* renamed from: b */
    public final /* synthetic */ JsonParser f46154b;

    /* renamed from: c */
    public final /* synthetic */ Converter f46155c;

    public C15647Gc(@NotNull RemoteConfigExtensionConfiguration<Object> remoteConfigExtensionConfiguration) {
        this.f46153a = remoteConfigExtensionConfiguration;
        this.f46154b = remoteConfigExtensionConfiguration.getJsonParser();
        this.f46155c = remoteConfigExtensionConfiguration.getProtobufConverter();
    }

    @NotNull
    /* renamed from: a */
    public final byte[] m53825a(@NotNull Object obj) {
        return (byte[]) this.f46155c.fromModel(obj);
    }

    @Nullable
    /* renamed from: b */
    public final Object m53826b(@NotNull JSONObject jSONObject) {
        return this.f46154b.parseOrNull(jSONObject);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object fromModel(Object obj) {
        return (byte[]) this.f46155c.fromModel(obj);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Parser
    public final Object parse(JSONObject jSONObject) {
        return this.f46154b.parse(jSONObject);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Parser
    public final Object parseOrNull(JSONObject jSONObject) {
        return this.f46154b.parseOrNull(jSONObject);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        return this.f46155c.toModel((byte[]) obj);
    }

    @NotNull
    /* renamed from: a */
    public final Object m53823a(@NotNull JSONObject jSONObject) {
        return this.f46154b.parse(jSONObject);
    }

    @NotNull
    /* renamed from: a */
    public final Object m53824a(@NotNull byte[] bArr) {
        return this.f46155c.toModel(bArr);
    }

    @NotNull
    /* renamed from: a */
    public final RemoteConfigExtensionConfiguration<Object> m53822a() {
        return this.f46153a;
    }
}
