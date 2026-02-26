package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.identifiers.SdkIdentifiers;
import io.appmetrica.analytics.modulesapi.internal.service.ModuleRemoteConfig;
import io.appmetrica.analytics.modulesapi.internal.service.RemoteConfigMetaInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: io.appmetrica.analytics.impl.Hc */
/* loaded from: classes6.dex */
public final class C15672Hc implements ModuleRemoteConfig {

    /* renamed from: a */
    public final SdkIdentifiers f46197a;

    /* renamed from: b */
    public final RemoteConfigMetaInfo f46198b;

    /* renamed from: c */
    public final Object f46199c;

    public C15672Hc(@NotNull SdkIdentifiers sdkIdentifiers, @NotNull RemoteConfigMetaInfo remoteConfigMetaInfo, Object obj) {
        this.f46197a = sdkIdentifiers;
        this.f46198b = remoteConfigMetaInfo;
        this.f46199c = obj;
    }

    @NotNull
    /* renamed from: a */
    public final C15672Hc m53854a(@NotNull SdkIdentifiers sdkIdentifiers, @NotNull RemoteConfigMetaInfo remoteConfigMetaInfo, Object obj) {
        return new C15672Hc(sdkIdentifiers, remoteConfigMetaInfo, obj);
    }

    @NotNull
    /* renamed from: b */
    public final RemoteConfigMetaInfo m53855b() {
        return this.f46198b;
    }

    /* renamed from: c */
    public final Object m53856c() {
        return this.f46199c;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C15672Hc)) {
            return false;
        }
        C15672Hc c15672Hc = (C15672Hc) obj;
        return Intrinsics.areEqual(this.f46197a, c15672Hc.f46197a) && Intrinsics.areEqual(this.f46198b, c15672Hc.f46198b) && Intrinsics.areEqual(this.f46199c, c15672Hc.f46199c);
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ModuleRemoteConfig
    public final Object getFeaturesConfig() {
        return this.f46199c;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ModuleRemoteConfig
    @NotNull
    public final SdkIdentifiers getIdentifiers() {
        return this.f46197a;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ModuleRemoteConfig
    @NotNull
    public final RemoteConfigMetaInfo getRemoteConfigMetaInfo() {
        return this.f46198b;
    }

    public final int hashCode() {
        int iHashCode = (this.f46198b.hashCode() + (this.f46197a.hashCode() * 31)) * 31;
        Object obj = this.f46199c;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    @NotNull
    public final String toString() {
        return "ModuleRemoteConfigModel(identifiers=" + this.f46197a + ", remoteConfigMetaInfo=" + this.f46198b + ", featuresConfig=" + this.f46199c + ')';
    }

    @NotNull
    /* renamed from: a */
    public final SdkIdentifiers m53853a() {
        return this.f46197a;
    }

    /* renamed from: a */
    public static C15672Hc m53852a(C15672Hc c15672Hc, SdkIdentifiers sdkIdentifiers, RemoteConfigMetaInfo remoteConfigMetaInfo, Object obj, int i11, Object obj2) {
        if ((i11 & 1) != 0) {
            sdkIdentifiers = c15672Hc.f46197a;
        }
        if ((i11 & 2) != 0) {
            remoteConfigMetaInfo = c15672Hc.f46198b;
        }
        if ((i11 & 4) != 0) {
            obj = c15672Hc.f46199c;
        }
        c15672Hc.getClass();
        return new C15672Hc(sdkIdentifiers, remoteConfigMetaInfo, obj);
    }
}
