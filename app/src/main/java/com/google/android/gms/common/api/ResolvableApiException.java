package com.google.android.gms.common.api;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.IntentSender;
import androidx.annotation.NonNull;

/* loaded from: classes5.dex */
public class ResolvableApiException extends ApiException {
    public ResolvableApiException(@NonNull Status status) {
        super(status);
    }

    @NonNull
    public PendingIntent getResolution() {
        return getStatus().m34011k();
    }

    public void startResolutionForResult(@NonNull Activity activity, int i11) throws IntentSender.SendIntentException {
        getStatus().m34008Y0(activity, i11);
    }
}
