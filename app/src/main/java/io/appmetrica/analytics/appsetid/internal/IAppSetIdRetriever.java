package io.appmetrica.analytics.appsetid.internal;

import android.content.Context;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, m57991d2 = {"Lio/appmetrica/analytics/appsetid/internal/IAppSetIdRetriever;", "", "retrieveAppSetId", "", "context", "Landroid/content/Context;", "listener", "Lio/appmetrica/analytics/appsetid/internal/AppSetIdListener;", "appsetid_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public interface IAppSetIdRetriever {
    void retrieveAppSetId(@NotNull Context context, @NotNull AppSetIdListener listener) throws Throwable;
}
