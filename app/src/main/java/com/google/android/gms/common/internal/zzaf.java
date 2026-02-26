package com.google.android.gms.common.internal;

import com.google.android.gms.common.ConnectionResult;
import d00.AbstractC13910m;

/* loaded from: classes5.dex */
public final class zzaf extends Exception {
    public final ConnectionResult zza;

    public zzaf(ConnectionResult connectionResult) {
        AbstractC13910m.m49325b(connectionResult.m33985d0(), "ResolvableConnectionException can only be created with a connection result containing a resolution.");
        this.zza = connectionResult;
    }
}
