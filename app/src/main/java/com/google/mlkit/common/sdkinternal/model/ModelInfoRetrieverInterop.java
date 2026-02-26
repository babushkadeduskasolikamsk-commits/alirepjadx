package com.google.mlkit.common.sdkinternal.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.model.RemoteModel;
import com.google.mlkit.common.sdkinternal.AbstractC12464i;

@KeepForSdk
/* loaded from: classes5.dex */
public interface ModelInfoRetrieverInterop {
    @Nullable
    @KeepForSdk
    AbstractC12464i retrieveRemoteModelInfo(@NonNull RemoteModel remoteModel) throws MlKitException;
}
