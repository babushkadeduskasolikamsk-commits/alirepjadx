package com.google.android.gms.common.api;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes5.dex */
public class ApiException extends Exception {

    @NonNull
    @Deprecated
    protected final Status mStatus;

    public ApiException(@NonNull Status status) {
        int iM34012t = status.m34012t();
        String strM34009d0 = status.m34009d0() != null ? status.m34009d0() : "";
        StringBuilder sb2 = new StringBuilder(String.valueOf(iM34012t).length() + 2 + String.valueOf(strM34009d0).length());
        sb2.append(iM34012t);
        sb2.append(": ");
        sb2.append(strM34009d0);
        super(sb2.toString());
        this.mStatus = status;
    }

    @NonNull
    public Status getStatus() {
        return this.mStatus;
    }

    public int getStatusCode() {
        return this.mStatus.m34012t();
    }

    @Nullable
    @Deprecated
    public String getStatusMessage() {
        return this.mStatus.m34009d0();
    }
}
