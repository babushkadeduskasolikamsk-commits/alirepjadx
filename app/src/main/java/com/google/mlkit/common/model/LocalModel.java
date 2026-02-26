package com.google.mlkit.common.model;

import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.internal.mlkit_common.AbstractC9779id;
import com.google.android.gms.internal.mlkit_common.C9764hd;
import d00.AbstractC13904k;
import d00.AbstractC13910m;

/* loaded from: classes5.dex */
public class LocalModel {

    @Nullable
    private final String zza;

    @Nullable
    private final String zzb;

    @Nullable
    private final Uri zzc;
    private final boolean zzd;

    public static class Builder {

        @Nullable
        private String zza = null;

        @Nullable
        private String zzb = null;

        @Nullable
        private Uri zzc = null;
        private boolean zzd = false;

        @NonNull
        public LocalModel build() {
            String str = this.zza;
            boolean z11 = true;
            if ((str == null || this.zzb != null || this.zzc != null) && ((str != null || this.zzb == null || this.zzc != null) && (str != null || this.zzb != null || this.zzc == null))) {
                z11 = false;
            }
            AbstractC13910m.m49325b(z11, "Set one of filePath, assetFilePath and URI.");
            return new LocalModel(this.zza, this.zzb, this.zzc, this.zzd, null);
        }

        @NonNull
        public Builder setAbsoluteFilePath(@NonNull String str) {
            AbstractC13910m.m49330g(str, "Model Source file path can not be empty");
            boolean z11 = false;
            if (this.zzb == null && this.zzc == null && !this.zzd) {
                z11 = true;
            }
            AbstractC13910m.m49325b(z11, "A local model source is from absolute file path, asset file path or URI, you can only set one of them.");
            this.zza = str;
            return this;
        }

        @NonNull
        public Builder setAbsoluteManifestFilePath(@NonNull String str) {
            AbstractC13910m.m49330g(str, "Manifest file path can not be empty");
            boolean z11 = false;
            if (this.zzb == null && this.zzc == null && (this.zza == null || this.zzd)) {
                z11 = true;
            }
            AbstractC13910m.m49325b(z11, "A local model source is from absolute file path, asset file path or URI, you can only set one of them.");
            this.zza = str;
            this.zzd = true;
            return this;
        }

        @NonNull
        public Builder setAssetFilePath(@NonNull String str) {
            AbstractC13910m.m49330g(str, "Model Source file path can not be empty");
            boolean z11 = false;
            if (this.zza == null && this.zzc == null && !this.zzd) {
                z11 = true;
            }
            AbstractC13910m.m49325b(z11, "A local model source is from absolute file path, asset file path or URI, you can only set one of them.");
            this.zzb = str;
            return this;
        }

        @NonNull
        public Builder setAssetManifestFilePath(@NonNull String str) {
            AbstractC13910m.m49330g(str, "Manifest file path can not be empty");
            boolean z11 = false;
            if (this.zza == null && this.zzc == null && (this.zzb == null || this.zzd)) {
                z11 = true;
            }
            AbstractC13910m.m49325b(z11, "A local model source is from absolute file path, asset file path or URI, you can only set one of them.");
            this.zzb = str;
            this.zzd = true;
            return this;
        }

        @NonNull
        public Builder setUri(@NonNull Uri uri) {
            boolean z11 = false;
            if (this.zza == null && this.zzb == null) {
                z11 = true;
            }
            AbstractC13910m.m49325b(z11, "A local model source is from absolute file path, asset file path or URI, you can only set one of them.");
            this.zzc = uri;
            return this;
        }
    }

    public /* synthetic */ LocalModel(String str, String str2, Uri uri, boolean z11, zzc zzcVar) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = uri;
        this.zzd = z11;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LocalModel)) {
            return false;
        }
        LocalModel localModel = (LocalModel) obj;
        return AbstractC13904k.m49313a(this.zza, localModel.zza) && AbstractC13904k.m49313a(this.zzb, localModel.zzb) && AbstractC13904k.m49313a(this.zzc, localModel.zzc) && this.zzd == localModel.zzd;
    }

    @Nullable
    @KeepForSdk
    public String getAbsoluteFilePath() {
        return this.zza;
    }

    @Nullable
    @KeepForSdk
    public String getAssetFilePath() {
        return this.zzb;
    }

    @Nullable
    @KeepForSdk
    public Uri getUri() {
        return this.zzc;
    }

    public int hashCode() {
        return AbstractC13904k.m49314b(this.zza, this.zzb, this.zzc, Boolean.valueOf(this.zzd));
    }

    @KeepForSdk
    public boolean isManifestFile() {
        return this.zzd;
    }

    @NonNull
    public String toString() {
        C9764hd c9764hdM36348a = AbstractC9779id.m36348a(this);
        c9764hdM36348a.m36345a("absoluteFilePath", this.zza);
        c9764hdM36348a.m36345a("assetFilePath", this.zzb);
        c9764hdM36348a.m36345a("uri", this.zzc);
        c9764hdM36348a.m36346b("isManifestFile", this.zzd);
        return c9764hdM36348a.toString();
    }
}
