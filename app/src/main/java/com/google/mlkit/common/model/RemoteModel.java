package com.google.mlkit.common.model;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.internal.mlkit_common.AbstractC9779id;
import com.google.android.gms.internal.mlkit_common.C9764hd;
import com.google.mlkit.common.sdkinternal.ModelType;
import com.google.mlkit.common.sdkinternal.model.BaseModel;
import d00.AbstractC13904k;
import d00.AbstractC13910m;
import java.util.EnumMap;
import java.util.Map;

/* loaded from: classes5.dex */
public abstract class RemoteModel {

    @Nullable
    private final String zzc;

    @Nullable
    private final BaseModel zzd;
    private final ModelType zze;
    private String zzf;
    private static final Map zzb = new EnumMap(BaseModel.class);

    @NonNull
    @VisibleForTesting
    public static final Map zza = new EnumMap(BaseModel.class);

    @KeepForSdk
    public RemoteModel(@Nullable String str, @Nullable BaseModel baseModel, @NonNull ModelType modelType) {
        AbstractC13910m.m49325b(TextUtils.isEmpty(str) == (baseModel != null), "One of cloud model name and base model cannot be empty");
        this.zzc = str;
        this.zzd = baseModel;
        this.zze = modelType;
    }

    @KeepForSdk
    public boolean baseModelHashMatches(@NonNull String str) {
        BaseModel baseModel = this.zzd;
        if (baseModel == null) {
            return false;
        }
        return str.equals(zzb.get(baseModel));
    }

    public boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RemoteModel)) {
            return false;
        }
        RemoteModel remoteModel = (RemoteModel) obj;
        return AbstractC13904k.m49313a(this.zzc, remoteModel.zzc) && AbstractC13904k.m49313a(this.zzd, remoteModel.zzd) && AbstractC13904k.m49313a(this.zze, remoteModel.zze);
    }

    @NonNull
    @KeepForSdk
    public String getModelHash() {
        return this.zzf;
    }

    @Nullable
    @KeepForSdk
    public String getModelName() {
        return this.zzc;
    }

    @NonNull
    @KeepForSdk
    public String getModelNameForBackend() {
        String str = this.zzc;
        return str != null ? str : (String) zza.get(this.zzd);
    }

    @NonNull
    @KeepForSdk
    public ModelType getModelType() {
        return this.zze;
    }

    @NonNull
    @KeepForSdk
    public String getUniqueModelNameForPersist() {
        String str = this.zzc;
        return str != null ? str : "COM.GOOGLE.BASE_".concat(String.valueOf((String) zza.get(this.zzd)));
    }

    public int hashCode() {
        return AbstractC13904k.m49314b(this.zzc, this.zzd, this.zze);
    }

    @KeepForSdk
    public boolean isBaseModel() {
        return this.zzd != null;
    }

    @KeepForSdk
    public void setModelHash(@NonNull String str) {
        this.zzf = str;
    }

    @NonNull
    public String toString() {
        C9764hd c9764hdM36349b = AbstractC9779id.m36349b("RemoteModel");
        c9764hdM36349b.m36345a("modelName", this.zzc);
        c9764hdM36349b.m36345a("baseModel", this.zzd);
        c9764hdM36349b.m36345a("modelType", this.zze);
        return c9764hdM36349b.toString();
    }
}
