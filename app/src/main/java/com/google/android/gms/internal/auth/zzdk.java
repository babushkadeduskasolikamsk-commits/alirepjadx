package com.google.android.gms.internal.auth;

import java.io.Serializable;
import javax.annotation.CheckForNull;

/* loaded from: classes5.dex */
final class zzdk implements Serializable, InterfaceC9080t0 {
    final InterfaceC9080t0 zza;
    volatile transient boolean zzb;

    @CheckForNull
    transient Object zzc;

    public zzdk(InterfaceC9080t0 interfaceC9080t0) {
        interfaceC9080t0.getClass();
        this.zza = interfaceC9080t0;
    }

    public final String toString() {
        Object obj;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Suppliers.memoize(");
        if (this.zzb) {
            obj = "<supplier that returned " + this.zzc + ">";
        } else {
            obj = this.zza;
        }
        sb2.append(obj);
        sb2.append(")");
        return sb2.toString();
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC9080t0
    public final Object zza() {
        if (!this.zzb) {
            synchronized (this) {
                try {
                    if (!this.zzb) {
                        Object objZza = this.zza.zza();
                        this.zzc = objZza;
                        this.zzb = true;
                        return objZza;
                    }
                } finally {
                }
            }
        }
        return this.zzc;
    }
}
