package com.google.mlkit.common.sdkinternal.model;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.common.model.DownloadConditions;
import com.google.mlkit.common.model.RemoteModel;

@KeepForSdk
/* loaded from: classes.dex */
public interface RemoteModelManagerInterface<RemoteT extends RemoteModel> {
    @NonNull
    @KeepForSdk
    Task deleteDownloadedModel(@NonNull RemoteT remotet);

    @NonNull
    @KeepForSdk
    Task download(@NonNull RemoteT remotet, @NonNull DownloadConditions downloadConditions);

    @NonNull
    @KeepForSdk
    Task getDownloadedModels();

    @NonNull
    @KeepForSdk
    Task isModelDownloaded(@NonNull RemoteT remotet);
}
