package com.google.android.gms.internal.mlkit_common;

import java.util.Set;
import javax.annotation.CheckForNull;

/* loaded from: classes5.dex */
public abstract class zzas extends zzak implements Set {

    @CheckForNull
    private transient zzao zza;

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(@CheckForNull Object obj) {
        if (obj == this || obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                if (size() == set.size()) {
                    return containsAll(set);
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        return AbstractC9894r.m36382a(this);
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzak, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* renamed from: zzd */
    public abstract AbstractC9908s iterator();

    public final zzao zzf() {
        zzao zzaoVar = this.zza;
        if (zzaoVar != null) {
            return zzaoVar;
        }
        zzao zzaoVarZzg = zzg();
        this.zza = zzaoVarZzg;
        return zzaoVarZzg;
    }

    public zzao zzg() {
        return zzao.zzh(toArray());
    }
}
