package com.google.mlkit.common.model;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.sdkinternal.C12462g;
import com.google.mlkit.common.sdkinternal.model.RemoteModelManagerInterface;
import d00.AbstractC13910m;
import i10.AbstractC15274l;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import k40.InterfaceC17676b;

/* loaded from: classes.dex */
public class RemoteModelManager {
    private final Map zza = new HashMap();

    @KeepForSdk
    public static class RemoteModelManagerRegistration {
        private final Class zza;
        private final InterfaceC17676b zzb;

        @KeepForSdk
        public <RemoteT extends RemoteModel> RemoteModelManagerRegistration(@NonNull Class<RemoteT> cls, @NonNull InterfaceC17676b interfaceC17676b) {
            this.zza = cls;
            this.zzb = interfaceC17676b;
        }

        public final InterfaceC17676b zza() {
            return this.zzb;
        }

        public final Class zzb() {
            return this.zza;
        }
    }

    @KeepForSdk
    public RemoteModelManager(@NonNull Set<RemoteModelManagerRegistration> set) {
        for (RemoteModelManagerRegistration remoteModelManagerRegistration : set) {
            this.zza.put(remoteModelManagerRegistration.zzb(), remoteModelManagerRegistration.zza());
        }
    }

    @NonNull
    public static synchronized RemoteModelManager getInstance() {
        return (RemoteModelManager) C12462g.m44890c().m44893a(RemoteModelManager.class);
    }

    private final RemoteModelManagerInterface zza(Class cls) {
        return (RemoteModelManagerInterface) ((InterfaceC17676b) AbstractC13910m.m49335l((InterfaceC17676b) this.zza.get(cls))).get();
    }

    @NonNull
    public Task deleteDownloadedModel(@NonNull RemoteModel remoteModel) {
        AbstractC13910m.m49336m(remoteModel, "RemoteModel cannot be null");
        return zza(remoteModel.getClass()).deleteDownloadedModel(remoteModel);
    }

    @NonNull
    public Task download(@NonNull RemoteModel remoteModel, @NonNull DownloadConditions downloadConditions) {
        AbstractC13910m.m49336m(remoteModel, "RemoteModel cannot be null");
        AbstractC13910m.m49336m(downloadConditions, "DownloadConditions cannot be null");
        if (this.zza.containsKey(remoteModel.getClass())) {
            return zza(remoteModel.getClass()).download(remoteModel, downloadConditions);
        }
        return AbstractC15274l.m53185d(new MlKitException("Feature model '" + remoteModel.getClass().getSimpleName() + "' doesn't have a corresponding modelmanager registered.", 13));
    }

    @NonNull
    public <T extends RemoteModel> Task getDownloadedModels(@NonNull Class<T> cls) {
        return ((RemoteModelManagerInterface) ((InterfaceC17676b) AbstractC13910m.m49335l((InterfaceC17676b) this.zza.get(cls))).get()).getDownloadedModels();
    }

    @NonNull
    public Task isModelDownloaded(@NonNull RemoteModel remoteModel) {
        AbstractC13910m.m49336m(remoteModel, "RemoteModel cannot be null");
        return zza(remoteModel.getClass()).isModelDownloaded(remoteModel);
    }
}
