package io.appmetrica.analytics.coreutils.internal.p305io;

import android.annotation.TargetApi;
import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.annotations.DoNotInline;
import java.io.File;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@DoNotInline
@Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m57991d2 = {"Lio/appmetrica/analytics/coreutils/internal/io/AppStorageDirectoryProviderForLollipop;", "", "()V", "getAppStorageDirectory", "Ljava/io/File;", "context", "Landroid/content/Context;", "core-utils_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
@TargetApi(21)
/* loaded from: classes5.dex */
public final class AppStorageDirectoryProviderForLollipop {

    @NotNull
    public static final AppStorageDirectoryProviderForLollipop INSTANCE = new AppStorageDirectoryProviderForLollipop();

    private AppStorageDirectoryProviderForLollipop() {
    }

    @Nullable
    public final File getAppStorageDirectory(@NotNull Context context) {
        return context.getNoBackupFilesDir();
    }
}
