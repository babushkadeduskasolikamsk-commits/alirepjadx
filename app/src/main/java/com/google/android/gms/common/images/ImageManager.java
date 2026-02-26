package com.google.android.gms.common.images;

import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.os.ResultReceiver;
import com.google.android.gms.common.annotation.KeepName;

/* loaded from: classes5.dex */
public abstract class ImageManager {

    @KeepName
    public final class ImageReceiver extends ResultReceiver {

        /* renamed from: a */
        public final Uri f28223a;

        @Override // android.os.ResultReceiver
        public final void onReceiveResult(int i11, Bundle bundle) {
            ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) bundle.getParcelable("com.google.android.gms.extra.fileDescriptor");
            new RunnableC8925a(null, this.f28223a, parcelFileDescriptor != null ? new AssetFileDescriptor(parcelFileDescriptor, bundle.getLong("assetFdStartOffset", 0L), bundle.getLong("assetFdLength", -1L)) : null);
            throw null;
        }
    }
}
