package com.google.android.gms.ads.identifier;

import a00.C0015e;
import a00.ServiceConnectionC0009b;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.RemoteException;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.annotation.KeepForSdkWithMembers;
import com.google.android.gms.common.internal.ShowFirstParty;
import d00.AbstractC13910m;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import javax.annotation.ParametersAreNonnullByDefault;
import m00.C19009a;
import v00.AbstractBinderC22320e;
import v00.InterfaceC22321f;

@ParametersAreNonnullByDefault
/* loaded from: classes.dex */
public class AdvertisingIdClient {
    private static final Object zzg = new Object();
    private static volatile AdvertisingIdClient zzh;

    @Nullable
    ServiceConnectionC0009b zza;

    @Nullable
    InterfaceC22321f zzb;
    boolean zzc;
    final Object zzd;

    @Nullable
    zzb zze;
    final long zzf;
    private final Context zzi;

    @KeepForSdkWithMembers
    public static final class Info {

        @Nullable
        private final String zza;
        private final boolean zzb;

        @Deprecated
        public Info(@Nullable String str, boolean z11) {
            this.zza = str;
            this.zzb = z11;
        }

        @Nullable
        public String getId() {
            return this.zza;
        }

        public boolean isLimitAdTrackingEnabled() {
            return this.zzb;
        }

        @NonNull
        public String toString() {
            return "{" + this.zza + "}" + this.zzb;
        }
    }

    @KeepForSdk
    public AdvertisingIdClient(@NonNull Context context) {
        this(context, 30000L, false, false);
    }

    @NonNull
    public static Info getAdvertisingIdInfo(@NonNull Context context) throws Throwable {
        AdvertisingIdClient advertisingIdClient = zzh;
        if (advertisingIdClient == null) {
            synchronized (zzg) {
                try {
                    advertisingIdClient = zzh;
                    if (advertisingIdClient == null) {
                        advertisingIdClient = new AdvertisingIdClient(context);
                        zzh = advertisingIdClient;
                    }
                } finally {
                }
            }
        }
        AdvertisingIdClient advertisingIdClient2 = advertisingIdClient;
        zzd zzdVarZza = zzd.zza(context);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            Info infoZzf = advertisingIdClient2.zzf(-1);
            advertisingIdClient2.zze(infoZzf, true, 0.0f, SystemClock.elapsedRealtime() - jElapsedRealtime, "", null);
            try {
                zzdVarZza.zzc(35401, 0, jElapsedRealtime, System.currentTimeMillis(), (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
                return infoZzf;
            } catch (Throwable th2) {
                th = th2;
                zzdVarZza = zzdVarZza;
                jElapsedRealtime = jElapsedRealtime;
                Throwable th3 = th;
                advertisingIdClient2.zze(null, true, 0.0f, -1L, "", th3);
                zzdVarZza.zzc(35401, !(th3 instanceof IOException) ? !(th3 instanceof GooglePlayServicesNotAvailableException) ? !(th3 instanceof GooglePlayServicesRepairableException) ? th3 instanceof IllegalStateException ? 8 : -1 : 16 : 9 : 1, jElapsedRealtime, System.currentTimeMillis(), (int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
                throw th3;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    @KeepForSdk
    public static boolean getIsAdIdFakeForDebugLogging(@NonNull Context context) throws GooglePlayServicesRepairableException, GooglePlayServicesNotAvailableException, IOException {
        boolean zMo71206d;
        AdvertisingIdClient advertisingIdClient = new AdvertisingIdClient(context, -1L, false, false);
        try {
            advertisingIdClient.zzc(false);
            AbstractC13910m.m49334k("Calling this from your main thread can lead to deadlock");
            synchronized (advertisingIdClient) {
                advertisingIdClient.zzd();
                AbstractC13910m.m49335l(advertisingIdClient.zza);
                AbstractC13910m.m49335l(advertisingIdClient.zzb);
                try {
                    zMo71206d = advertisingIdClient.zzb.mo71206d();
                } catch (RemoteException e11) {
                    throw new IOException("Remote exception", e11);
                }
            }
            advertisingIdClient.zzb();
            advertisingIdClient.zza();
            return zMo71206d;
        } catch (Throwable th2) {
            advertisingIdClient.zza();
            throw th2;
        }
    }

    @ShowFirstParty
    @KeepForSdk
    public static void setShouldSkipGmsCoreVersionCheck(boolean z11) {
    }

    private final Info zzf(int i11) throws IOException {
        Info info;
        AbstractC13910m.m49334k("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            zzd();
            AbstractC13910m.m49335l(this.zza);
            AbstractC13910m.m49335l(this.zzb);
            try {
                info = new Info(this.zzb.mo71205c(), this.zzb.mo71207y(true));
            } catch (RemoteException e11) {
                throw new IOException("Remote exception", e11);
            }
        }
        zzb();
        return info;
    }

    public final void finalize() throws Throwable {
        zza();
        super.finalize();
    }

    @NonNull
    @KeepForSdk
    public Info getInfo() throws IOException {
        return zzf(-1);
    }

    @KeepForSdk
    public void start() throws GooglePlayServicesRepairableException, IllegalStateException, GooglePlayServicesNotAvailableException, IOException {
        zzc(true);
    }

    public final void zza() {
        AbstractC13910m.m49334k("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (this.zzi == null || this.zza == null) {
                    return;
                }
                try {
                    if (this.zzc) {
                        C19009a.m60967b().m60972c(this.zzi, this.zza);
                    }
                } catch (Throwable unused) {
                }
                this.zzc = false;
                this.zzb = null;
                this.zza = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @VisibleForTesting
    public final void zzb() {
        synchronized (this.zzd) {
            zzb zzbVar = this.zze;
            if (zzbVar != null) {
                zzbVar.zza.countDown();
                try {
                    this.zze.join();
                } catch (InterruptedException unused) {
                }
            }
            long j11 = this.zzf;
            if (j11 > 0) {
                this.zze = new zzb(this, j11);
            }
        }
    }

    @VisibleForTesting
    public final void zzc(boolean z11) throws GooglePlayServicesRepairableException, IllegalStateException, GooglePlayServicesNotAvailableException, IOException {
        IOException iOException;
        AbstractC13910m.m49334k("Calling this from your main thread can lead to deadlock");
        if (z11) {
            zzb();
        }
        synchronized (this) {
            try {
                if (this.zzc) {
                    return;
                }
                Context context = this.zzi;
                try {
                    context.getPackageManager().getPackageInfo("com.android.vending", 0);
                    int iMo13j = C0015e.m31h().mo13j(context, 12451000);
                    if (iMo13j != 0 && iMo13j != 2) {
                        throw new IOException("Google Play services not available");
                    }
                    ServiceConnectionC0009b serviceConnectionC0009b = new ServiceConnectionC0009b();
                    Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
                    intent.setPackage("com.google.android.gms");
                    try {
                        if (!C19009a.m60967b().m60971a(context, intent, serviceConnectionC0009b, 1)) {
                            throw new IOException("Connection failure");
                        }
                        this.zza = serviceConnectionC0009b;
                        try {
                            try {
                                this.zzb = AbstractBinderC22320e.m71208u(serviceConnectionC0009b.m6b(10000L, TimeUnit.MILLISECONDS));
                                this.zzc = true;
                            } finally {
                            }
                        } catch (InterruptedException unused) {
                            throw new IOException("Interrupted exception");
                        }
                    } finally {
                    }
                } catch (PackageManager.NameNotFoundException unused2) {
                    throw new GooglePlayServicesNotAvailableException(9);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @VisibleForTesting
    public final synchronized void zzd() throws IOException {
        try {
            if (!this.zzc) {
                try {
                    zzc(false);
                    if (!this.zzc) {
                        throw new IOException("AdvertisingIdClient cannot reconnect.");
                    }
                } catch (Exception e11) {
                    throw new IOException("AdvertisingIdClient cannot reconnect.", e11);
                }
            }
        } finally {
        }
    }

    @VisibleForTesting
    public final boolean zze(@Nullable Info info, boolean z11, float f11, long j11, String str, @Nullable Throwable th2) {
        if (Math.random() > 0.0d) {
            return false;
        }
        HashMap map = new HashMap();
        map.put("app_context", "1");
        if (info != null) {
            map.put(CommonUrlParts.LIMIT_AD_TRACKING, true != info.isLimitAdTrackingEnabled() ? "0" : "1");
            String id2 = info.getId();
            if (id2 != null) {
                map.put("ad_id_size", Integer.toString(id2.length()));
            }
        }
        if (th2 != null) {
            map.put("error", th2.getClass().getName());
        }
        map.put("tag", "AdvertisingIdClient");
        map.put("time_spent", Long.toString(j11));
        new zza(this, map).start();
        return true;
    }

    @VisibleForTesting
    public AdvertisingIdClient(@NonNull Context context, long j11, boolean z11, boolean z12) {
        this.zzd = new Object();
        AbstractC13910m.m49335l(context);
        this.zzi = context.getApplicationContext();
        this.zzc = false;
        this.zzf = j11;
    }
}
