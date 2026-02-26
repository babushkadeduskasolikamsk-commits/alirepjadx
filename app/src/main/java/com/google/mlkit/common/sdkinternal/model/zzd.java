package com.google.mlkit.common.sdkinternal.model;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.WorkerThread;
import com.google.android.gms.internal.mlkit_common.AbstractC9865oc;
import com.google.android.gms.internal.mlkit_common.AbstractC9879pc;
import com.google.android.gms.internal.mlkit_common.C9851nc;
import com.google.android.gms.internal.mlkit_common.C9893qc;
import com.google.android.gms.internal.mlkit_common.InterfaceC9718ec;
import com.google.android.gms.internal.mlkit_common.zzkb;
import com.google.android.gms.internal.mlkit_common.zzkh;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.model.RemoteModel;
import i10.C15270j;

@WorkerThread
/* loaded from: classes5.dex */
final class zzd extends BroadcastReceiver {
    final /* synthetic */ RemoteModelDownloadManager zza;
    private final long zzb;
    private final C15270j zzc;

    public /* synthetic */ zzd(RemoteModelDownloadManager remoteModelDownloadManager, long j11, C15270j c15270j, zzc zzcVar) {
        this.zza = remoteModelDownloadManager;
        this.zzb = j11;
        this.zzc = c15270j;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        long longExtra = intent.getLongExtra("extra_download_id", -1L);
        if (longExtra != this.zzb) {
            return;
        }
        Integer downloadingModelStatusCode = this.zza.getDownloadingModelStatusCode();
        synchronized (this.zza) {
            try {
                this.zza.zze.m44894b().unregisterReceiver(this);
            } catch (IllegalArgumentException e11) {
                RemoteModelDownloadManager.zza.m49289h("ModelDownloadManager", "Exception thrown while trying to unregister the broadcast receiver for the download", e11);
            }
            this.zza.zzc.remove(this.zzb);
            this.zza.zzd.remove(this.zzb);
        }
        if (downloadingModelStatusCode != null) {
            if (downloadingModelStatusCode.intValue() == 16) {
                C9851nc c9851nc = this.zza.zzi;
                InterfaceC9718ec interfaceC9718ecM36381g = C9893qc.m36381g();
                RemoteModelDownloadManager remoteModelDownloadManager = this.zza;
                RemoteModel remoteModel = remoteModelDownloadManager.zzg;
                Long lValueOf = Long.valueOf(longExtra);
                c9851nc.m36367e(interfaceC9718ecM36381g, remoteModel, false, remoteModelDownloadManager.getFailureReason(lValueOf));
                this.zzc.m53168b(this.zza.zzl(lValueOf));
                return;
            }
            if (downloadingModelStatusCode.intValue() == 8) {
                C9851nc c9851nc2 = this.zza.zzi;
                InterfaceC9718ec interfaceC9718ecM36381g2 = C9893qc.m36381g();
                RemoteModel remoteModel2 = this.zza.zzg;
                AbstractC9865oc abstractC9865ocM36378h = AbstractC9879pc.m36378h();
                abstractC9865ocM36378h.mo36286b(zzkb.NO_ERROR);
                abstractC9865ocM36378h.mo36289e(true);
                abstractC9865ocM36378h.mo36288d(this.zza.zzg.getModelType());
                abstractC9865ocM36378h.mo36285a(zzkh.SUCCEEDED);
                c9851nc2.m36369g(interfaceC9718ecM36381g2, remoteModel2, abstractC9865ocM36378h.mo36291g());
                this.zzc.m53169c(null);
                return;
            }
        }
        this.zza.zzi.m36367e(C9893qc.m36381g(), this.zza.zzg, false, 0);
        this.zzc.m53168b(new MlKitException("Model downloading failed", 13));
    }
}
