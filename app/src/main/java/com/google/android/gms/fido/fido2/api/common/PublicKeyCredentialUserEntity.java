package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13904k;
import d00.AbstractC13910m;
import e00.AbstractC14106a;
import java.util.Arrays;
import s00.C21352m;

@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes5.dex */
public class PublicKeyCredentialUserEntity extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<PublicKeyCredentialUserEntity> CREATOR = new C21352m();

    /* renamed from: a */
    public final byte[] f28485a;

    /* renamed from: b */
    public final String f28486b;

    /* renamed from: c */
    public final String f28487c;

    /* renamed from: d */
    public final String f28488d;

    public PublicKeyCredentialUserEntity(byte[] bArr, String str, String str2, String str3) {
        this.f28485a = (byte[]) AbstractC13910m.m49335l(bArr);
        this.f28486b = (String) AbstractC13910m.m49335l(str);
        this.f28487c = str2;
        this.f28488d = (String) AbstractC13910m.m49335l(str3);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof PublicKeyCredentialUserEntity)) {
            return false;
        }
        PublicKeyCredentialUserEntity publicKeyCredentialUserEntity = (PublicKeyCredentialUserEntity) obj;
        return Arrays.equals(this.f28485a, publicKeyCredentialUserEntity.f28485a) && AbstractC13904k.m49313a(this.f28486b, publicKeyCredentialUserEntity.f28486b) && AbstractC13904k.m49313a(this.f28487c, publicKeyCredentialUserEntity.f28487c) && AbstractC13904k.m49313a(this.f28488d, publicKeyCredentialUserEntity.f28488d);
    }

    public String getName() {
        return this.f28486b;
    }

    public int hashCode() {
        return AbstractC13904k.m49314b(this.f28485a, this.f28486b, this.f28487c, this.f28488d);
    }

    /* renamed from: i */
    public String m34289i() {
        return this.f28488d;
    }

    /* renamed from: k */
    public String m34290k() {
        return this.f28487c;
    }

    /* renamed from: t */
    public byte[] m34291t() {
        return this.f28485a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49837f(parcel, 2, m34291t(), false);
        AbstractC14106a.m49853v(parcel, 3, getName(), false);
        AbstractC14106a.m49853v(parcel, 4, m34290k(), false);
        AbstractC14106a.m49853v(parcel, 5, m34289i(), false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
