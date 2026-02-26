package com.google.mlkit.common.sdkinternal.model;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.internal.mlkit_common.AbstractC10005yc;
import com.google.android.gms.internal.mlkit_common.C9851nc;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.model.RemoteModel;
import com.google.mlkit.common.sdkinternal.C12462g;
import d00.C13892g;
import java.io.File;
import java.nio.MappedByteBuffer;
import java.util.HashMap;
import java.util.Map;

@KeepForSdk
/* loaded from: classes5.dex */
public class RemoteModelLoader {
    private static final C13892g zza = new C13892g("RemoteModelLoader", "");

    @GuardedBy
    private static final Map zzb = new HashMap();
    private final C12462g zzc;
    private final RemoteModel zzd;
    private final RemoteModelDownloadManager zze;
    private final RemoteModelFileManager zzf;
    private final RemoteModelLoaderHelper zzg;
    private final C9851nc zzh;
    private boolean zzi;

    private RemoteModelLoader(@NonNull C12462g c12462g, @NonNull RemoteModel remoteModel, @NonNull ModelValidator modelValidator, @NonNull RemoteModelLoaderHelper remoteModelLoaderHelper, @NonNull RemoteModelFileMover remoteModelFileMover) {
        RemoteModelFileManager remoteModelFileManager = new RemoteModelFileManager(c12462g, remoteModel, modelValidator, new ModelFileHelper(c12462g), remoteModelFileMover);
        this.zzf = remoteModelFileManager;
        this.zzi = true;
        this.zze = RemoteModelDownloadManager.getInstance(c12462g, remoteModel, new ModelFileHelper(c12462g), remoteModelFileManager, (ModelInfoRetrieverInterop) c12462g.m44893a(ModelInfoRetrieverInterop.class));
        this.zzg = remoteModelLoaderHelper;
        this.zzc = c12462g;
        this.zzd = remoteModel;
        this.zzh = AbstractC10005yc.m36448b("common");
    }

    @NonNull
    @KeepForSdk
    public static synchronized RemoteModelLoader getInstance(@NonNull C12462g c12462g, @NonNull RemoteModel remoteModel, @NonNull ModelValidator modelValidator, @NonNull RemoteModelLoaderHelper remoteModelLoaderHelper, @NonNull RemoteModelFileMover remoteModelFileMover) {
        String uniqueModelNameForPersist;
        Map map;
        try {
            uniqueModelNameForPersist = remoteModel.getUniqueModelNameForPersist();
            map = zzb;
            if (!map.containsKey(uniqueModelNameForPersist)) {
                map.put(uniqueModelNameForPersist, new RemoteModelLoader(c12462g, remoteModel, modelValidator, remoteModelLoaderHelper, remoteModelFileMover));
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return (RemoteModelLoader) map.get(uniqueModelNameForPersist);
    }

    @NonNull
    @WorkerThread
    private final MappedByteBuffer zza(@NonNull String str) throws MlKitException {
        return this.zzg.loadModelAtPath(str);
    }

    private final MappedByteBuffer zzb(File file) throws MlKitException {
        try {
            return zza(file.getAbsolutePath());
        } catch (Exception e11) {
            this.zzf.zzc(file);
            throw new MlKitException("Failed to load newly downloaded model.", 14, e11);
        }
    }

    @NonNull
    @KeepForSdk
    public RemoteModel getRemoteModel() {
        return this.zzd;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00ba A[Catch: all -> 0x0030, TryCatch #0 {all -> 0x0030, blocks: (B:3:0x0001, B:7:0x0020, B:9:0x0028, B:28:0x00ba, B:30:0x00c9, B:32:0x00d1, B:35:0x00d7, B:36:0x00f5, B:37:0x00f6, B:13:0x0033, B:15:0x004a, B:18:0x0053, B:20:0x0071, B:22:0x0079, B:23:0x008b, B:25:0x0093, B:26:0x00aa), top: B:43:0x0001, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00f6 A[Catch: all -> 0x0030, TRY_LEAVE, TryCatch #0 {all -> 0x0030, blocks: (B:3:0x0001, B:7:0x0020, B:9:0x0028, B:28:0x00ba, B:30:0x00c9, B:32:0x00d1, B:35:0x00d7, B:36:0x00f5, B:37:0x00f6, B:13:0x0033, B:15:0x004a, B:18:0x0053, B:20:0x0071, B:22:0x0079, B:23:0x008b, B:25:0x0093, B:26:0x00aa), top: B:43:0x0001, inners: #1 }] */
    @androidx.annotation.Nullable
    @com.google.android.gms.common.annotation.KeepForSdk
    @androidx.annotation.WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized java.nio.MappedByteBuffer load() throws com.google.mlkit.common.MlKitException {
        /*
            Method dump skipped, instructions count: 253
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.mlkit.common.sdkinternal.model.RemoteModelLoader.load():java.nio.MappedByteBuffer");
    }
}
