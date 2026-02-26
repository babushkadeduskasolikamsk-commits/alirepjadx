package com.google.android.gms.ads.identifier;

import android.content.Context;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.TelemetryData;
import d00.AbstractC13919p;
import d00.C13925r;
import d00.InterfaceC13922q;
import i10.InterfaceC15262f;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicLong;
import p315j$.time.Duration;

/* loaded from: classes5.dex */
public final class zzd {
    private static volatile zzd zza;
    private static final Object zzb = new Object();
    private static final Duration zzc = Duration.ofMinutes(30);

    @Nullable
    private final InterfaceC13922q zzd;
    private final AtomicLong zze = new AtomicLong(-1);

    private zzd(Context context, String str) {
        this.zzd = AbstractC13919p.m49353b(context, C13925r.m49359a().m49362b("ads_identifier:api").m49361a());
    }

    public static zzd zza(Context context) {
        if (zza == null) {
            synchronized (zzb) {
                try {
                    if (zza == null) {
                        zza = new zzd(context, "ads_identifier:api");
                    }
                } finally {
                }
            }
        }
        return zza;
    }

    public static /* synthetic */ void zzb(zzd zzdVar, long j11, Exception exc) {
        ConnectionResult connectionResultM34010i;
        "getting error as ".concat(String.valueOf(exc.getMessage()));
        if ((exc instanceof ApiException) && (connectionResultM34010i = ((ApiException) exc).getStatus().m34010i()) != null && connectionResultM34010i.m33986i() == 24) {
            zzdVar.zze.set(j11);
        }
    }

    public final synchronized void zzc(int i11, int i12, long j11, long j12, int i13) {
        AtomicLong atomicLong = this.zze;
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        atomicLong.get();
        if (this.zze.get() == -1 || jElapsedRealtime - this.zze.get() > zzc.toMillis()) {
            InterfaceC13922q interfaceC13922q = this.zzd;
            if (interfaceC13922q != null) {
                interfaceC13922q.mo49354c(new TelemetryData(0, Arrays.asList(new MethodInvocation(35401, i12, 0, j11, j12, null, null, 0, i13)))).mo37721e(new InterfaceC15262f() { // from class: com.google.android.gms.ads.identifier.zzc
                    @Override // i10.InterfaceC15262f
                    public final void onFailure(Exception exc) {
                        zzd.zzb(this.zza, jElapsedRealtime, exc);
                    }
                });
            }
        }
    }
}
