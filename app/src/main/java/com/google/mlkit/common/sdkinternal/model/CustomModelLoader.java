package com.google.mlkit.common.sdkinternal.model;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.internal.mlkit_common.AbstractC10005yc;
import com.google.android.gms.internal.mlkit_common.C9851nc;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.model.CustomRemoteModel;
import com.google.mlkit.common.model.LocalModel;
import com.google.mlkit.common.model.RemoteModel;
import com.google.mlkit.common.sdkinternal.C12462g;
import com.google.mlkit.common.sdkinternal.C12465j;
import d00.AbstractC13910m;
import d00.C13892g;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

@KeepForSdk
/* loaded from: classes5.dex */
public class CustomModelLoader {
    private static final C13892g zza = new C13892g("CustomModelLoader", "");

    @GuardedBy
    private static final Map zzb = new HashMap();
    private final C12462g zzc;

    @Nullable
    private final LocalModel zzd;

    @Nullable
    private final CustomRemoteModel zze;

    @Nullable
    private final RemoteModelDownloadManager zzf;

    @Nullable
    private final RemoteModelFileManager zzg;
    private final C9851nc zzh;
    private boolean zzi;

    @KeepForSdk
    public interface CustomModelLoaderHelper {
        @KeepForSdk
        void logLoad() throws MlKitException;

        @KeepForSdk
        boolean tryLoad(@NonNull LocalModel localModel) throws MlKitException;
    }

    private CustomModelLoader(@NonNull C12462g c12462g, @Nullable LocalModel localModel, @Nullable CustomRemoteModel customRemoteModel) {
        C12462g c12462g2;
        CustomRemoteModel customRemoteModel2;
        if (customRemoteModel != null) {
            c12462g2 = c12462g;
            customRemoteModel2 = customRemoteModel;
            RemoteModelFileManager remoteModelFileManager = new RemoteModelFileManager(c12462g2, customRemoteModel2, null, new ModelFileHelper(c12462g), new com.google.mlkit.common.internal.model.zza(c12462g, customRemoteModel.getUniqueModelNameForPersist()));
            this.zzg = remoteModelFileManager;
            this.zzf = RemoteModelDownloadManager.getInstance(c12462g2, customRemoteModel2, new ModelFileHelper(c12462g2), remoteModelFileManager, (ModelInfoRetrieverInterop) c12462g2.m44893a(ModelInfoRetrieverInterop.class));
            this.zzi = true;
        } else {
            c12462g2 = c12462g;
            customRemoteModel2 = customRemoteModel;
            this.zzg = null;
            this.zzf = null;
        }
        this.zzc = c12462g2;
        this.zzd = localModel;
        this.zze = customRemoteModel2;
        this.zzh = AbstractC10005yc.m36448b("common");
    }

    @NonNull
    @KeepForSdk
    public static synchronized CustomModelLoader getInstance(@NonNull C12462g c12462g, @Nullable LocalModel localModel, @Nullable CustomRemoteModel customRemoteModel) {
        String string;
        Map map;
        try {
            string = customRemoteModel == null ? ((LocalModel) AbstractC13910m.m49335l(localModel)).toString() : customRemoteModel.getUniqueModelNameForPersist();
            map = zzb;
            if (!map.containsKey(string)) {
                map.put(string, new CustomModelLoader(c12462g, localModel, customRemoteModel));
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return (CustomModelLoader) map.get(string);
    }

    @Nullable
    @WorkerThread
    private final File zza() throws MlKitException {
        String strZzb = ((RemoteModelFileManager) AbstractC13910m.m49335l(this.zzg)).zzb();
        if (strZzb == null) {
            zza.m49283b("CustomModelLoader", "No existing model file");
            return null;
        }
        File file = new File(strZzb);
        File[] fileArrListFiles = file.listFiles();
        return ((File[]) AbstractC13910m.m49335l(fileArrListFiles)).length == 1 ? fileArrListFiles[0] : file;
    }

    @WorkerThread
    private final void zzb() throws MlKitException {
        ((RemoteModelDownloadManager) AbstractC13910m.m49335l(this.zzf)).removeOrCancelDownload();
    }

    @WorkerThread
    private static final LocalModel zzc(File file) {
        if (file.isDirectory()) {
            LocalModel.Builder builder = new LocalModel.Builder();
            builder.setAbsoluteManifestFilePath(new File(file.getAbsolutePath(), "manifest.json").toString());
            return builder.build();
        }
        LocalModel.Builder builder2 = new LocalModel.Builder();
        builder2.setAbsoluteFilePath(file.getAbsolutePath());
        return builder2.build();
    }

    @VisibleForTesting
    @Nullable
    @KeepForSdk
    @WorkerThread
    public synchronized LocalModel createLocalModelByLatestExistingModel() throws MlKitException {
        zza.m49283b("CustomModelLoader", "Try to get the latest existing model file.");
        File fileZza = zza();
        if (fileZza == null) {
            return null;
        }
        return zzc(fileZza);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x009c A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x009e A[Catch: all -> 0x002f, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x002f, blocks: (B:3:0x0001, B:7:0x0022, B:9:0x002a, B:27:0x009e, B:13:0x0032, B:15:0x0049, B:18:0x0052, B:19:0x006b, B:21:0x0073, B:22:0x008f), top: B:32:0x0001 }] */
    @androidx.annotation.VisibleForTesting
    @androidx.annotation.Nullable
    @com.google.android.gms.common.annotation.KeepForSdk
    @androidx.annotation.WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized com.google.mlkit.common.model.LocalModel createLocalModelByNewlyDownloadedModel() throws com.google.mlkit.common.MlKitException {
        /*
            r7 = this;
            monitor-enter(r7)
            d00.g r0 = com.google.mlkit.common.sdkinternal.model.CustomModelLoader.zza     // Catch: java.lang.Throwable -> L2f
            java.lang.String r1 = "CustomModelLoader"
            java.lang.String r2 = "Try to get newly downloaded model file."
            r0.m49283b(r1, r2)     // Catch: java.lang.Throwable -> L2f
            com.google.mlkit.common.sdkinternal.model.RemoteModelDownloadManager r1 = r7.zzf     // Catch: java.lang.Throwable -> L2f
            java.lang.Object r1 = d00.AbstractC13910m.m49335l(r1)     // Catch: java.lang.Throwable -> L2f
            com.google.mlkit.common.sdkinternal.model.RemoteModelDownloadManager r1 = (com.google.mlkit.common.sdkinternal.model.RemoteModelDownloadManager) r1     // Catch: java.lang.Throwable -> L2f
            java.lang.Long r1 = r1.getDownloadingId()     // Catch: java.lang.Throwable -> L2f
            com.google.mlkit.common.sdkinternal.model.RemoteModelDownloadManager r2 = r7.zzf     // Catch: java.lang.Throwable -> L2f
            java.lang.String r2 = r2.getDownloadingModelHash()     // Catch: java.lang.Throwable -> L2f
            r3 = 0
            if (r1 == 0) goto L8f
            if (r2 != 0) goto L22
            goto L8f
        L22:
            com.google.mlkit.common.sdkinternal.model.RemoteModelDownloadManager r4 = r7.zzf     // Catch: java.lang.Throwable -> L2f
            java.lang.Integer r4 = r4.getDownloadingModelStatusCode()     // Catch: java.lang.Throwable -> L2f
            if (r4 != 0) goto L32
            r7.zzb()     // Catch: java.lang.Throwable -> L2f
        L2d:
            r1 = r3
            goto L9a
        L2f:
            r0 = move-exception
            goto La4
        L32:
            java.lang.String r5 = "Download Status code: "
            java.lang.String r6 = r4.toString()     // Catch: java.lang.Throwable -> L2f
            java.lang.String r5 = r5.concat(r6)     // Catch: java.lang.Throwable -> L2f
            java.lang.String r6 = "CustomModelLoader"
            r0.m49283b(r6, r5)     // Catch: java.lang.Throwable -> L2f
            int r5 = r4.intValue()     // Catch: java.lang.Throwable -> L2f
            r6 = 8
            if (r5 != r6) goto L6b
            com.google.mlkit.common.sdkinternal.model.RemoteModelDownloadManager r1 = r7.zzf     // Catch: java.lang.Throwable -> L2f
            java.io.File r1 = r1.zzi(r2)     // Catch: java.lang.Throwable -> L2f
            if (r1 != 0) goto L52
            goto L2d
        L52:
            java.lang.String r4 = r1.getParent()     // Catch: java.lang.Throwable -> L2f
            java.lang.String r4 = java.lang.String.valueOf(r4)     // Catch: java.lang.Throwable -> L2f
            java.lang.String r5 = "Moved the downloaded model to private folder successfully: "
            java.lang.String r6 = "CustomModelLoader"
            java.lang.String r4 = r5.concat(r4)     // Catch: java.lang.Throwable -> L2f
            r0.m49283b(r6, r4)     // Catch: java.lang.Throwable -> L2f
            com.google.mlkit.common.sdkinternal.model.RemoteModelDownloadManager r0 = r7.zzf     // Catch: java.lang.Throwable -> L2f
            r0.updateLatestModelHashAndType(r2)     // Catch: java.lang.Throwable -> L2f
            goto L9a
        L6b:
            int r0 = r4.intValue()     // Catch: java.lang.Throwable -> L2f
            r2 = 16
            if (r0 != r2) goto L2d
            com.google.android.gms.internal.mlkit_common.nc r0 = r7.zzh     // Catch: java.lang.Throwable -> L2f
            com.google.android.gms.internal.mlkit_common.ec r2 = com.google.android.gms.internal.mlkit_common.C9893qc.m36381g()     // Catch: java.lang.Throwable -> L2f
            com.google.mlkit.common.model.CustomRemoteModel r4 = r7.zze     // Catch: java.lang.Throwable -> L2f
            java.lang.Object r4 = d00.AbstractC13910m.m49335l(r4)     // Catch: java.lang.Throwable -> L2f
            com.google.mlkit.common.model.RemoteModel r4 = (com.google.mlkit.common.model.RemoteModel) r4     // Catch: java.lang.Throwable -> L2f
            com.google.mlkit.common.sdkinternal.model.RemoteModelDownloadManager r5 = r7.zzf     // Catch: java.lang.Throwable -> L2f
            int r1 = r5.getFailureReason(r1)     // Catch: java.lang.Throwable -> L2f
            r5 = 0
            r0.m36367e(r2, r4, r5, r1)     // Catch: java.lang.Throwable -> L2f
            r7.zzb()     // Catch: java.lang.Throwable -> L2f
            goto L2d
        L8f:
            java.lang.String r1 = "CustomModelLoader"
            java.lang.String r2 = "No new model is downloading."
            r0.m49283b(r1, r2)     // Catch: java.lang.Throwable -> L2f
            r7.zzb()     // Catch: java.lang.Throwable -> L2f
            goto L2d
        L9a:
            if (r1 != 0) goto L9e
            monitor-exit(r7)
            return r3
        L9e:
            com.google.mlkit.common.model.LocalModel r0 = zzc(r1)     // Catch: java.lang.Throwable -> L2f
            monitor-exit(r7)
            return r0
        La4:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L2f
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.mlkit.common.sdkinternal.model.CustomModelLoader.createLocalModelByNewlyDownloadedModel():com.google.mlkit.common.model.LocalModel");
    }

    @KeepForSdk
    @VisibleForTesting
    @WorkerThread
    public void deleteLatestExistingModel() throws MlKitException {
        File fileZza = zza();
        if (fileZza != null) {
            ((RemoteModelFileManager) AbstractC13910m.m49335l(this.zzg)).zzc(fileZza);
            C12465j.m44898e(this.zzc).m44900b((RemoteModel) AbstractC13910m.m49335l(this.zze));
        }
    }

    @KeepForSdk
    @VisibleForTesting
    @WorkerThread
    public void deleteOldModels(@NonNull LocalModel localModel) throws MlKitException {
        File parentFile = new File((String) AbstractC13910m.m49335l(localModel.getAbsoluteFilePath())).getParentFile();
        if (!((RemoteModelFileManager) AbstractC13910m.m49335l(this.zzg)).zzd((File) AbstractC13910m.m49335l(parentFile))) {
            zza.m49284c("CustomModelLoader", "Failed to delete old models");
        } else {
            zza.m49283b("CustomModelLoader", "All old models are deleted.");
            this.zzg.zza(parentFile);
        }
    }

    @KeepForSdk
    @WorkerThread
    public synchronized void load(@NonNull CustomModelLoaderHelper customModelLoaderHelper) throws MlKitException {
        try {
            LocalModel localModelCreateLocalModelByLatestExistingModel = this.zzd;
            if (localModelCreateLocalModelByLatestExistingModel == null) {
                localModelCreateLocalModelByLatestExistingModel = createLocalModelByNewlyDownloadedModel();
            }
            if (localModelCreateLocalModelByLatestExistingModel == null) {
                localModelCreateLocalModelByLatestExistingModel = createLocalModelByLatestExistingModel();
            }
            if (localModelCreateLocalModelByLatestExistingModel == null) {
                throw new MlKitException("Model is not available.", 14);
            }
            while (!customModelLoaderHelper.tryLoad(localModelCreateLocalModelByLatestExistingModel)) {
                if (this.zze != null) {
                    deleteLatestExistingModel();
                    localModelCreateLocalModelByLatestExistingModel = createLocalModelByLatestExistingModel();
                } else {
                    localModelCreateLocalModelByLatestExistingModel = null;
                }
                if (localModelCreateLocalModelByLatestExistingModel == null) {
                    customModelLoaderHelper.logLoad();
                    return;
                }
            }
            if (this.zze != null && this.zzi) {
                deleteOldModels((LocalModel) AbstractC13910m.m49335l(localModelCreateLocalModelByLatestExistingModel));
                this.zzi = false;
            }
            customModelLoaderHelper.logLoad();
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
