package com.google.android.gms.common.server.response;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import d00.AbstractC13904k;
import d00.AbstractC13910m;

@ShowFirstParty
@KeepForSdk
/* loaded from: classes5.dex */
public abstract class FastSafeParcelableJsonResponse extends FastJsonResponse implements SafeParcelable {
    @KeepForSdk
    public FastSafeParcelableJsonResponse() {
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    /* renamed from: c */
    public Object mo34175c(String str) {
        return null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    /* renamed from: e */
    public boolean mo34176e(String str) {
        return false;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!getClass().isInstance(obj)) {
            return false;
        }
        FastJsonResponse fastJsonResponse = (FastJsonResponse) obj;
        for (FastJsonResponse.Field field : mo33841a().values()) {
            if (mo33843d(field)) {
                if (!fastJsonResponse.mo33843d(field) || !AbstractC13904k.m49313a(mo33842b(field), fastJsonResponse.mo33842b(field))) {
                    return false;
                }
            } else if (fastJsonResponse.mo33843d(field)) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        int iHashCode = 0;
        for (FastJsonResponse.Field field : mo33841a().values()) {
            if (mo33843d(field)) {
                iHashCode = (iHashCode * 31) + AbstractC13910m.m49335l(mo33842b(field)).hashCode();
            }
        }
        return iHashCode;
    }
}
