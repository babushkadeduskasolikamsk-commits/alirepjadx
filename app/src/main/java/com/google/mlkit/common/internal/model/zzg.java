package com.google.mlkit.common.internal.model;

import com.google.android.gms.internal.mlkit_common.AbstractC10005yc;
import com.google.android.gms.internal.mlkit_common.C9833m8;
import com.google.android.gms.internal.mlkit_common.C9851nc;
import com.google.android.gms.internal.mlkit_common.C9893qc;
import com.google.android.gms.internal.mlkit_common.C9931t8;
import com.google.android.gms.internal.mlkit_common.C9972w7;
import com.google.android.gms.internal.mlkit_common.zzkc;
import com.google.android.gms.internal.mlkit_common.zzkl;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.model.CustomRemoteModel;
import com.google.mlkit.common.model.DownloadConditions;
import com.google.mlkit.common.model.RemoteModel;
import com.google.mlkit.common.sdkinternal.C12461f;
import com.google.mlkit.common.sdkinternal.C12462g;
import com.google.mlkit.common.sdkinternal.ModelType;
import com.google.mlkit.common.sdkinternal.model.ModelFileHelper;
import com.google.mlkit.common.sdkinternal.model.ModelInfoRetrieverInterop;
import com.google.mlkit.common.sdkinternal.model.RemoteModelDownloadManager;
import com.google.mlkit.common.sdkinternal.model.RemoteModelFileManager;
import com.google.mlkit.common.sdkinternal.model.RemoteModelManagerInterface;
import d00.AbstractC13910m;
import i10.AbstractC15274l;
import i10.C15270j;
import i10.InterfaceC15260e;
import i10.InterfaceC15268i;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final class zzg implements RemoteModelManagerInterface {
    private final C12462g zza;
    private final C9851nc zzb;

    public zzg(C12462g c12462g) {
        C9851nc c9851ncM36448b = AbstractC10005yc.m36448b("common");
        this.zza = c12462g;
        this.zzb = c9851ncM36448b;
    }

    private final RemoteModelDownloadManager zze(CustomRemoteModel customRemoteModel) {
        RemoteModelFileManager remoteModelFileManager = new RemoteModelFileManager(this.zza, customRemoteModel, null, new ModelFileHelper(this.zza), new zza(this.zza, customRemoteModel.getUniqueModelNameForPersist()));
        C12462g c12462g = this.zza;
        return RemoteModelDownloadManager.getInstance(c12462g, customRemoteModel, new ModelFileHelper(c12462g), remoteModelFileManager, (ModelInfoRetrieverInterop) c12462g.m44893a(ModelInfoRetrieverInterop.class));
    }

    @Override // com.google.mlkit.common.sdkinternal.model.RemoteModelManagerInterface
    public final /* bridge */ /* synthetic */ Task deleteDownloadedModel(RemoteModel remoteModel) {
        final CustomRemoteModel customRemoteModel = (CustomRemoteModel) remoteModel;
        final C15270j c15270j = new C15270j();
        C12461f.m44885e().execute(new Runnable() { // from class: com.google.mlkit.common.internal.model.zzc
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzb(customRemoteModel, c15270j);
            }
        });
        return c15270j.m53167a().mo37719c(new InterfaceC15260e() { // from class: com.google.mlkit.common.internal.model.zzd
            @Override // i10.InterfaceC15260e
            public final void onComplete(Task task) {
                this.zza.zzc(task);
            }
        });
    }

    @Override // com.google.mlkit.common.sdkinternal.model.RemoteModelManagerInterface
    public final /* bridge */ /* synthetic */ Task download(RemoteModel remoteModel, DownloadConditions downloadConditions) {
        final RemoteModelDownloadManager remoteModelDownloadManagerZze = zze((CustomRemoteModel) remoteModel);
        remoteModelDownloadManagerZze.setDownloadConditions(downloadConditions);
        return AbstractC15274l.m53186e(null).mo37735s(C12461f.m44885e(), new InterfaceC15268i() { // from class: com.google.mlkit.common.internal.model.zzb
            @Override // i10.InterfaceC15268i
            public final Task then(Object obj) {
                return remoteModelDownloadManagerZze.ensureModelDownloaded();
            }
        });
    }

    @Override // com.google.mlkit.common.sdkinternal.model.RemoteModelManagerInterface
    public final Task getDownloadedModels() {
        return AbstractC15274l.m53185d(new MlKitException("Custom Remote model does not support listing downloaded models", 12));
    }

    @Override // com.google.mlkit.common.sdkinternal.model.RemoteModelManagerInterface
    public final /* bridge */ /* synthetic */ Task isModelDownloaded(RemoteModel remoteModel) {
        final CustomRemoteModel customRemoteModel = (CustomRemoteModel) remoteModel;
        return C12461f.m44884b().m44888c(new Callable() { // from class: com.google.mlkit.common.internal.model.zze
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.zza.zza(customRemoteModel);
            }
        }).mo37719c(new InterfaceC15260e() { // from class: com.google.mlkit.common.internal.model.zzf
            @Override // i10.InterfaceC15260e
            public final void onComplete(Task task) {
                this.zza.zzd(task);
            }
        });
    }

    public final /* synthetic */ Boolean zza(CustomRemoteModel customRemoteModel) throws Exception {
        return Boolean.valueOf(zze(customRemoteModel).isModelDownloadedAndValid());
    }

    public final /* synthetic */ void zzb(CustomRemoteModel customRemoteModel, C15270j c15270j) {
        try {
            new ModelFileHelper(this.zza).deleteAllModels(ModelType.CUSTOM, (String) AbstractC13910m.m49335l(customRemoteModel.getModelName()));
            c15270j.m53169c(null);
        } catch (RuntimeException e11) {
            c15270j.m53168b(new MlKitException("Internal error has occurred when executing ML Kit tasks", 13, e11));
        }
    }

    public final /* synthetic */ void zzc(Task task) {
        boolean zMo37733q = task.mo37733q();
        C9851nc c9851nc = this.zzb;
        C9931t8 c9931t8 = new C9931t8();
        C9972w7 c9972w7 = new C9972w7();
        c9972w7.m36422b(zzkl.CUSTOM);
        c9972w7.m36421a(Boolean.valueOf(zMo37733q));
        c9931t8.m36402e(c9972w7.m36423c());
        c9851nc.m36366d(C9893qc.m36380f(c9931t8), zzkc.REMOTE_MODEL_DELETE_ON_DEVICE);
    }

    public final /* synthetic */ void zzd(Task task) {
        Boolean bool = (Boolean) task.mo37729m();
        bool.booleanValue();
        C9851nc c9851nc = this.zzb;
        C9931t8 c9931t8 = new C9931t8();
        C9833m8 c9833m8 = new C9833m8();
        c9833m8.m36359b(zzkl.CUSTOM);
        c9833m8.m36358a(bool);
        c9931t8.m36404g(c9833m8.m36360c());
        c9851nc.m36366d(C9893qc.m36380f(c9931t8), zzkc.REMOTE_MODEL_IS_DOWNLOADED);
    }
}
