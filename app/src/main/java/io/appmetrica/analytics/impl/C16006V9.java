package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreutils.internal.p305io.FileUtils;
import java.io.File;
import kotlin.p369io.FilesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: io.appmetrica.analytics.impl.V9 */
/* loaded from: classes6.dex */
public final class C16006V9 implements InterfaceC15558Cn {

    /* renamed from: a */
    public final Context f46964a;

    /* renamed from: b */
    public final String f46965b;

    public C16006V9(@NotNull Context context, @NotNull String str) {
        this.f46964a = context;
        this.f46965b = str;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15558Cn
    @Nullable
    /* renamed from: a */
    public final String mo53723a() {
        try {
            File fileFromSdkStorage = FileUtils.getFileFromSdkStorage(this.f46964a, this.f46965b);
            if (fileFromSdkStorage == null) {
                return null;
            }
            fileFromSdkStorage.exists();
            File fileFromAppStorage = FileUtils.getFileFromAppStorage(this.f46964a, this.f46965b);
            if (fileFromAppStorage != null) {
                FileUtils.copyToNullable(fileFromAppStorage, fileFromSdkStorage);
            }
            return FilesKt.readText$default(fileFromSdkStorage, null, 1, null);
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15558Cn
    /* renamed from: a */
    public final void mo53724a(@NotNull String str) {
        try {
            File fileFromSdkStorage = FileUtils.getFileFromSdkStorage(this.f46964a, this.f46965b);
            if (fileFromSdkStorage != null) {
                FilesKt.writeText$default(fileFromSdkStorage, str, null, 2, null);
            }
        } catch (Throwable unused) {
        }
    }
}
