package com.google.mlkit.common.sdkinternal.model;

import android.app.DownloadManager;
import android.content.IntentFilter;
import android.database.Cursor;
import android.os.ParcelFileDescriptor;
import android.util.LongSparseArray;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.internal.mlkit_common.AbstractC10005yc;
import com.google.android.gms.internal.mlkit_common.C9851nc;
import com.google.android.gms.internal.mlkit_common.C9893qc;
import com.google.android.gms.internal.mlkit_common.InterfaceC9718ec;
import com.google.android.gms.internal.mlkit_common.zzkb;
import com.google.android.gms.internal.mlkit_common.zzkh;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.model.DownloadConditions;
import com.google.mlkit.common.model.RemoteModel;
import com.google.mlkit.common.sdkinternal.AbstractC12464i;
import com.google.mlkit.common.sdkinternal.C12461f;
import com.google.mlkit.common.sdkinternal.C12462g;
import com.google.mlkit.common.sdkinternal.C12465j;
import com.google.mlkit.common.sdkinternal.ModelType;
import d00.AbstractC13904k;
import d00.AbstractC13910m;
import d00.C13892g;
import i10.AbstractC15274l;
import i10.C15270j;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Map;

@KeepForSdk
/* loaded from: classes5.dex */
public class RemoteModelDownloadManager {
    private static final C13892g zza = new C13892g("ModelDownloadManager", "");

    @GuardedBy
    private static final Map zzb = new HashMap();

    @GuardedBy
    private final LongSparseArray zzc = new LongSparseArray();

    @GuardedBy
    private final LongSparseArray zzd = new LongSparseArray();
    private final C12462g zze;

    @Nullable
    private final DownloadManager zzf;
    private final RemoteModel zzg;
    private final ModelType zzh;
    private final C9851nc zzi;
    private final C12465j zzj;
    private final ModelFileHelper zzk;

    @Nullable
    private final ModelInfoRetrieverInterop zzl;
    private final RemoteModelFileManager zzm;
    private DownloadConditions zzn;

    @VisibleForTesting
    public RemoteModelDownloadManager(@NonNull C12462g c12462g, @NonNull RemoteModel remoteModel, @NonNull ModelFileHelper modelFileHelper, @NonNull RemoteModelFileManager remoteModelFileManager, @Nullable ModelInfoRetrieverInterop modelInfoRetrieverInterop, @NonNull C9851nc c9851nc) {
        this.zze = c12462g;
        this.zzh = remoteModel.getModelType();
        this.zzg = remoteModel;
        DownloadManager downloadManager = (DownloadManager) c12462g.m44894b().getSystemService("download");
        this.zzf = downloadManager;
        this.zzi = c9851nc;
        if (downloadManager == null) {
            zza.m49283b("ModelDownloadManager", "Download manager service is not available in the service.");
        }
        this.zzk = modelFileHelper;
        this.zzj = C12465j.m44898e(c12462g);
        this.zzl = modelInfoRetrieverInterop;
        this.zzm = remoteModelFileManager;
    }

    @NonNull
    @KeepForSdk
    public static synchronized RemoteModelDownloadManager getInstance(@NonNull C12462g c12462g, @NonNull RemoteModel remoteModel, @NonNull ModelFileHelper modelFileHelper, @NonNull RemoteModelFileManager remoteModelFileManager, @Nullable ModelInfoRetrieverInterop modelInfoRetrieverInterop) {
        Map map;
        RemoteModel remoteModel2;
        try {
            map = zzb;
            if (map.containsKey(remoteModel)) {
                remoteModel2 = remoteModel;
            } else {
                remoteModel2 = remoteModel;
                map.put(remoteModel2, new RemoteModelDownloadManager(c12462g, remoteModel2, modelFileHelper, remoteModelFileManager, modelInfoRetrieverInterop, AbstractC10005yc.m36448b("common")));
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return (RemoteModelDownloadManager) map.get(remoteModel2);
    }

    private final Task zzj(long j11) throws Throwable {
        this.zze.m44894b().registerReceiver(zzm(j11), new IntentFilter("android.intent.action.DOWNLOAD_COMPLETE"), null, C12461f.m44884b().m44887a());
        return zzk(j11).m53167a();
    }

    private final synchronized C15270j zzk(long j11) {
        C15270j c15270j = (C15270j) this.zzd.get(j11);
        if (c15270j != null) {
            return c15270j;
        }
        C15270j c15270j2 = new C15270j();
        this.zzd.put(j11, c15270j2);
        return c15270j2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MlKitException zzl(@Nullable Long l11) {
        DownloadManager downloadManager = this.zzf;
        Cursor cursorQuery = null;
        if (downloadManager != null && l11 != null) {
            cursorQuery = downloadManager.query(new DownloadManager.Query().setFilterById(l11.longValue()));
        }
        int i11 = 13;
        String str = "Model downloading failed";
        if (cursorQuery != null && cursorQuery.moveToFirst()) {
            int i12 = cursorQuery.getInt(cursorQuery.getColumnIndex("reason"));
            if (i12 == 1006) {
                str = "Model downloading failed due to insufficient space on the device.";
                i11 = 101;
            } else {
                str = "Model downloading failed due to error code: " + i12 + " from Android DownloadManager";
            }
        }
        return new MlKitException(str, i11);
    }

    private final synchronized zzd zzm(long j11) throws Throwable {
        try {
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            zzd zzdVar = (zzd) this.zzc.get(j11);
            if (zzdVar != null) {
                return zzdVar;
            }
            zzd zzdVar2 = new zzd(this, j11, zzk(j11), null);
            this.zzc.put(j11, zzdVar2);
            return zzdVar2;
        } catch (Throwable th3) {
            th = th3;
            throw th;
        }
    }

    @Nullable
    private final synchronized Long zzn(@NonNull DownloadManager.Request request, @NonNull AbstractC12464i abstractC12464i) {
        DownloadManager downloadManager = this.zzf;
        if (downloadManager != null) {
            long jEnqueue = downloadManager.enqueue(request);
            zza.m49283b("ModelDownloadManager", "Schedule a new downloading task: " + jEnqueue);
            this.zzj.m44906i(jEnqueue, abstractC12464i);
            C9893qc.m36381g();
            zzkb zzkbVar = zzkb.NO_ERROR;
            throw null;
        }
        return null;
    }

    @Nullable
    @WorkerThread
    private final synchronized Long zzo(@NonNull AbstractC12464i abstractC12464i, @NonNull DownloadConditions downloadConditions) throws MlKitException {
        try {
            AbstractC13910m.m49336m(downloadConditions, "DownloadConditions can not be null");
            String strM44901c = this.zzj.m44901c(this.zzg);
            getDownloadingModelStatusCode();
            if (strM44901c != null) {
                throw null;
            }
            zza.m49283b("ModelDownloadManager", "Need to download a new model.");
            removeOrCancelDownload();
            throw null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @NonNull
    @KeepForSdk
    @WorkerThread
    public Task ensureModelDownloaded() {
        this.zzi.m36368f(C9893qc.m36381g(), this.zzg, zzkb.NO_ERROR, false, ModelType.UNKNOWN, zzkh.EXPLICITLY_REQUESTED);
        try {
            zzg();
            e = null;
        } catch (MlKitException e11) {
            e = e11;
        }
        try {
            Integer downloadingModelStatusCode = getDownloadingModelStatusCode();
            Long downloadingId = getDownloadingId();
            if (!modelExistsLocally() && (downloadingModelStatusCode == null || downloadingModelStatusCode.intValue() != 8)) {
                if (downloadingModelStatusCode != null && downloadingModelStatusCode.intValue() == 16) {
                    MlKitException mlKitExceptionZzl = zzl(downloadingId);
                    removeOrCancelDownload();
                    return AbstractC15274l.m53185d(mlKitExceptionZzl);
                }
                if (downloadingModelStatusCode == null || (!(downloadingModelStatusCode.intValue() == 4 || downloadingModelStatusCode.intValue() == 2 || downloadingModelStatusCode.intValue() == 1) || downloadingId == null || getDownloadingModelHash() == null)) {
                    return AbstractC15274l.m53185d(new MlKitException("Failed to schedule the download task", 13, e));
                }
                C9851nc c9851nc = this.zzi;
                InterfaceC9718ec interfaceC9718ecM36381g = C9893qc.m36381g();
                RemoteModel remoteModel = this.zzg;
                c9851nc.m36368f(interfaceC9718ecM36381g, remoteModel, zzkb.NO_ERROR, false, remoteModel.getModelType(), zzkh.DOWNLOADING);
                return zzj(downloadingId.longValue());
            }
            return AbstractC15274l.m53186e(null);
        } catch (MlKitException e12) {
            return AbstractC15274l.m53185d(new MlKitException("Failed to ensure the model is downloaded.", 13, e12));
        }
    }

    @Nullable
    @KeepForSdk
    public synchronized ParcelFileDescriptor getDownloadedFile() {
        Long downloadingId = getDownloadingId();
        DownloadManager downloadManager = this.zzf;
        ParcelFileDescriptor parcelFileDescriptorOpenDownloadedFile = null;
        if (downloadManager == null || downloadingId == null) {
            return null;
        }
        try {
            parcelFileDescriptorOpenDownloadedFile = downloadManager.openDownloadedFile(downloadingId.longValue());
        } catch (FileNotFoundException unused) {
            zza.m49284c("ModelDownloadManager", "Downloaded file is not found");
        }
        return parcelFileDescriptorOpenDownloadedFile;
    }

    @Nullable
    @KeepForSdk
    public synchronized Long getDownloadingId() {
        return this.zzj.m44902d(this.zzg);
    }

    @Nullable
    @KeepForSdk
    public synchronized String getDownloadingModelHash() {
        return this.zzj.m44901c(this.zzg);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0070  */
    @androidx.annotation.Nullable
    @com.google.android.gms.common.annotation.KeepForSdk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized java.lang.Integer getDownloadingModelStatusCode() {
        /*
            r8 = this;
            monitor-enter(r8)
            java.lang.Long r0 = r8.getDownloadingId()     // Catch: java.lang.Throwable -> L47
            android.app.DownloadManager r1 = r8.zzf     // Catch: java.lang.Throwable -> L47
            r2 = 0
            if (r1 == 0) goto L91
            if (r0 != 0) goto Le
            goto L91
        Le:
            android.app.DownloadManager$Query r3 = new android.app.DownloadManager$Query     // Catch: java.lang.Throwable -> L47
            r3.<init>()     // Catch: java.lang.Throwable -> L47
            long r4 = r0.longValue()     // Catch: java.lang.Throwable -> L47
            r0 = 1
            long[] r6 = new long[r0]     // Catch: java.lang.Throwable -> L47
            r7 = 0
            r6[r7] = r4     // Catch: java.lang.Throwable -> L47
            android.app.DownloadManager$Query r3 = r3.setFilterById(r6)     // Catch: java.lang.Throwable -> L47
            android.database.Cursor r1 = r1.query(r3)     // Catch: java.lang.Throwable -> L47
            if (r1 == 0) goto L3e
            boolean r3 = r1.moveToFirst()     // Catch: java.lang.Throwable -> L3c
            if (r3 == 0) goto L3e
            java.lang.String r3 = "status"
            int r3 = r1.getColumnIndex(r3)     // Catch: java.lang.Throwable -> L3c
            int r3 = r1.getInt(r3)     // Catch: java.lang.Throwable -> L3c
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> L3c
            goto L3f
        L3c:
            r2 = move-exception
            goto L76
        L3e:
            r3 = r2
        L3f:
            if (r3 != 0) goto L4b
            if (r1 == 0) goto L49
            r1.close()     // Catch: java.lang.Throwable -> L47
            goto L49
        L47:
            r0 = move-exception
            goto L93
        L49:
            monitor-exit(r8)
            return r2
        L4b:
            int r4 = r3.intValue()     // Catch: java.lang.Throwable -> L3c
            r5 = 2
            if (r4 == r5) goto L70
            int r4 = r3.intValue()     // Catch: java.lang.Throwable -> L3c
            r5 = 4
            if (r4 == r5) goto L70
            int r4 = r3.intValue()     // Catch: java.lang.Throwable -> L3c
            if (r4 == r0) goto L70
            int r4 = r3.intValue()     // Catch: java.lang.Throwable -> L3c
            r5 = 8
            if (r4 == r5) goto L70
            int r0 = r3.intValue()     // Catch: java.lang.Throwable -> L3c
            r4 = 16
            if (r0 == r4) goto L70
            goto L71
        L70:
            r2 = r3
        L71:
            r1.close()     // Catch: java.lang.Throwable -> L47
            monitor-exit(r8)
            return r2
        L76:
            r1.close()     // Catch: java.lang.Throwable -> L7a
            goto L90
        L7a:
            r1 = move-exception
            java.lang.Class<java.lang.Throwable> r3 = java.lang.Throwable.class
            java.lang.String r4 = "addSuppressed"
            java.lang.Class[] r5 = new java.lang.Class[r0]     // Catch: java.lang.Throwable -> L47 java.lang.Exception -> L90
            java.lang.Class<java.lang.Throwable> r6 = java.lang.Throwable.class
            r5[r7] = r6     // Catch: java.lang.Throwable -> L47 java.lang.Exception -> L90
            java.lang.reflect.Method r3 = r3.getDeclaredMethod(r4, r5)     // Catch: java.lang.Throwable -> L47 java.lang.Exception -> L90
            java.lang.Object[] r0 = new java.lang.Object[r0]     // Catch: java.lang.Throwable -> L47 java.lang.Exception -> L90
            r0[r7] = r1     // Catch: java.lang.Throwable -> L47 java.lang.Exception -> L90
            r3.invoke(r2, r0)     // Catch: java.lang.Throwable -> L47 java.lang.Exception -> L90
        L90:
            throw r2     // Catch: java.lang.Throwable -> L47
        L91:
            monitor-exit(r8)
            return r2
        L93:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L47
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.mlkit.common.sdkinternal.model.RemoteModelDownloadManager.getDownloadingModelStatusCode():java.lang.Integer");
    }

    @KeepForSdk
    public int getFailureReason(@NonNull Long l11) {
        int columnIndex;
        DownloadManager downloadManager = this.zzf;
        Cursor cursorQuery = null;
        if (downloadManager != null && l11 != null) {
            cursorQuery = downloadManager.query(new DownloadManager.Query().setFilterById(l11.longValue()));
        }
        if (cursorQuery == null || !cursorQuery.moveToFirst() || (columnIndex = cursorQuery.getColumnIndex("reason")) == -1) {
            return 0;
        }
        return cursorQuery.getInt(columnIndex);
    }

    @KeepForSdk
    @WorkerThread
    public boolean isModelDownloadedAndValid() throws MlKitException {
        try {
            if (modelExistsLocally()) {
                return true;
            }
        } catch (MlKitException unused) {
            zza.m49283b("ModelDownloadManager", "Failed to check if the model exist locally.");
        }
        Long downloadingId = getDownloadingId();
        String downloadingModelHash = getDownloadingModelHash();
        if (downloadingId == null || downloadingModelHash == null) {
            zza.m49283b("ModelDownloadManager", "No new model is downloading.");
            removeOrCancelDownload();
            return false;
        }
        Integer downloadingModelStatusCode = getDownloadingModelStatusCode();
        zza.m49283b("ModelDownloadManager", "Download Status code: ".concat(String.valueOf(downloadingModelStatusCode)));
        if (downloadingModelStatusCode != null) {
            return AbstractC13904k.m49313a(downloadingModelStatusCode, 8) && zzi(downloadingModelHash) != null;
        }
        removeOrCancelDownload();
        return false;
    }

    @KeepForSdk
    public boolean modelExistsLocally() throws MlKitException {
        return this.zzk.modelExistsLocally(this.zzg.getUniqueModelNameForPersist(), this.zzh);
    }

    @KeepForSdk
    public synchronized void removeOrCancelDownload() throws MlKitException {
        Long downloadingId = getDownloadingId();
        if (this.zzf != null && downloadingId != null) {
            zza.m49283b("ModelDownloadManager", "Cancel or remove existing downloading task: ".concat(downloadingId.toString()));
            if (this.zzf.remove(downloadingId.longValue()) > 0 || getDownloadingModelStatusCode() == null) {
                this.zzk.deleteTempFilesInPrivateFolder(this.zzg.getUniqueModelNameForPersist(), this.zzg.getModelType());
                this.zzj.m44899a(this.zzg);
            }
        }
    }

    @KeepForSdk
    public void setDownloadConditions(@NonNull DownloadConditions downloadConditions) {
        AbstractC13910m.m49336m(downloadConditions, "DownloadConditions can not be null");
        this.zzn = downloadConditions;
    }

    @KeepForSdk
    public synchronized void updateLatestModelHashAndType(@NonNull String str) throws MlKitException {
        this.zzj.m44908k(this.zzg, str);
        removeOrCancelDownload();
    }

    @Nullable
    @WorkerThread
    public final synchronized AbstractC12464i zzg() throws MlKitException {
        try {
            if (modelExistsLocally()) {
                C9851nc c9851nc = this.zzi;
                InterfaceC9718ec interfaceC9718ecM36381g = C9893qc.m36381g();
                RemoteModel remoteModel = this.zzg;
                c9851nc.m36368f(interfaceC9718ecM36381g, remoteModel, zzkb.NO_ERROR, false, remoteModel.getModelType(), zzkh.LIVE);
            }
            ModelInfoRetrieverInterop modelInfoRetrieverInterop = this.zzl;
            if (modelInfoRetrieverInterop == null) {
                throw new MlKitException("Please include com.google.mlkit:linkfirebase sdk as your dependency when you try to download from Firebase.", 14);
            }
            modelInfoRetrieverInterop.retrieveRemoteModelInfo(this.zzg);
        } catch (Throwable th2) {
            throw th2;
        }
        return null;
    }

    @Nullable
    public final File zzi(@NonNull String str) throws MlKitException {
        C13892g c13892g = zza;
        c13892g.m49283b("ModelDownloadManager", "Model downloaded successfully");
        this.zzi.m36368f(C9893qc.m36381g(), this.zzg, zzkb.NO_ERROR, true, this.zzh, zzkh.SUCCEEDED);
        ParcelFileDescriptor downloadedFile = getDownloadedFile();
        if (downloadedFile == null) {
            removeOrCancelDownload();
            return null;
        }
        c13892g.m49283b("ModelDownloadManager", "moving downloaded model from external storage to private folder.");
        try {
            return this.zzm.moveModelToPrivateFolder(downloadedFile, str, this.zzg);
        } finally {
            removeOrCancelDownload();
        }
    }
}
