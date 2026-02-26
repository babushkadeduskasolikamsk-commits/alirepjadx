package io.appmetrica.analytics.modulesapi.internal.service;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0006H&¨\u0006\u0007"}, m57991d2 = {"Lio/appmetrica/analytics/modulesapi/internal/service/RemoteConfigUpdateListener;", "T", "", "onRemoteConfigUpdated", "", "config", "Lio/appmetrica/analytics/modulesapi/internal/service/ModuleRemoteConfig;", "modules-api_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes6.dex */
public interface RemoteConfigUpdateListener<T> {
    void onRemoteConfigUpdated(@NotNull ModuleRemoteConfig<T> config);
}
