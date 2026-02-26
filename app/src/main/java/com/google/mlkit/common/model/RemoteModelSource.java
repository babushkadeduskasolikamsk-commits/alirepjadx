package com.google.mlkit.common.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.internal.mlkit_common.AbstractC9779id;
import com.google.android.gms.internal.mlkit_common.C9764hd;
import d00.AbstractC13904k;

/* loaded from: classes5.dex */
public abstract class RemoteModelSource {

    @Nullable
    private final String zza;

    @KeepForSdk
    public RemoteModelSource(@Nullable String str) {
        this.zza = str;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (obj.getClass().equals(getClass())) {
            return AbstractC13904k.m49313a(this.zza, ((RemoteModelSource) obj).zza);
        }
        return false;
    }

    public int hashCode() {
        return AbstractC13904k.m49314b(this.zza);
    }

    @NonNull
    public String toString() {
        C9764hd c9764hdM36349b = AbstractC9779id.m36349b("RemoteModelSource");
        c9764hdM36349b.m36345a("firebaseModelName", this.zza);
        return c9764hdM36349b.toString();
    }

    @Nullable
    public final String zza() {
        return this.zza;
    }
}
