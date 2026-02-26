package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13904k;
import d00.AbstractC13910m;
import e00.AbstractC14106a;
import s00.C21351l;

@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes5.dex */
public class PublicKeyCredentialRpEntity extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<PublicKeyCredentialRpEntity> CREATOR = new C21351l();

    /* renamed from: a */
    public final String f28482a;

    /* renamed from: b */
    public final String f28483b;

    /* renamed from: c */
    public final String f28484c;

    public PublicKeyCredentialRpEntity(String str, String str2, String str3) {
        this.f28482a = (String) AbstractC13910m.m49335l(str);
        this.f28483b = (String) AbstractC13910m.m49335l(str2);
        this.f28484c = str3;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof PublicKeyCredentialRpEntity)) {
            return false;
        }
        PublicKeyCredentialRpEntity publicKeyCredentialRpEntity = (PublicKeyCredentialRpEntity) obj;
        return AbstractC13904k.m49313a(this.f28482a, publicKeyCredentialRpEntity.f28482a) && AbstractC13904k.m49313a(this.f28483b, publicKeyCredentialRpEntity.f28483b) && AbstractC13904k.m49313a(this.f28484c, publicKeyCredentialRpEntity.f28484c);
    }

    public String getName() {
        return this.f28483b;
    }

    public int hashCode() {
        return AbstractC13904k.m49314b(this.f28482a, this.f28483b, this.f28484c);
    }

    /* renamed from: i */
    public String m34287i() {
        return this.f28484c;
    }

    /* renamed from: k */
    public String m34288k() {
        return this.f28482a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49853v(parcel, 2, m34288k(), false);
        AbstractC14106a.m49853v(parcel, 3, getName(), false);
        AbstractC14106a.m49853v(parcel, 4, m34287i(), false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
