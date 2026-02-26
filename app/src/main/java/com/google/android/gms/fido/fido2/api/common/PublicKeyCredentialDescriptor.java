package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialType;
import com.google.android.gms.internal.fido.AbstractC9135b0;
import com.google.android.gms.internal.fido.zzau;
import d00.AbstractC13904k;
import d00.AbstractC13910m;
import e00.AbstractC14106a;
import java.util.Arrays;
import java.util.List;
import s00.C21348i;

@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes5.dex */
public class PublicKeyCredentialDescriptor extends AbstractSafeParcelable {

    /* renamed from: a */
    public final PublicKeyCredentialType f28468a;

    /* renamed from: b */
    public final byte[] f28469b;

    /* renamed from: c */
    public final List f28470c;

    /* renamed from: d */
    public static final zzau f28467d = zzau.zzi(AbstractC9135b0.f28804a, AbstractC9135b0.f28805b);

    @NonNull
    public static final Parcelable.Creator<PublicKeyCredentialDescriptor> CREATOR = new C21348i();

    public static class UnsupportedPubKeyCredDescriptorException extends Exception {
        public UnsupportedPubKeyCredDescriptorException(@NonNull String str) {
            super(str);
        }

        public UnsupportedPubKeyCredDescriptorException(@NonNull String str, @NonNull Throwable th2) {
            super(str, th2);
        }
    }

    public PublicKeyCredentialDescriptor(String str, byte[] bArr, List list) {
        AbstractC13910m.m49335l(str);
        try {
            this.f28468a = PublicKeyCredentialType.fromString(str);
            this.f28469b = (byte[]) AbstractC13910m.m49335l(bArr);
            this.f28470c = list;
        } catch (PublicKeyCredentialType.UnsupportedPublicKeyCredTypeException e11) {
            throw new IllegalArgumentException(e11);
        }
    }

    public boolean equals(Object obj) {
        List list;
        if (!(obj instanceof PublicKeyCredentialDescriptor)) {
            return false;
        }
        PublicKeyCredentialDescriptor publicKeyCredentialDescriptor = (PublicKeyCredentialDescriptor) obj;
        if (!this.f28468a.equals(publicKeyCredentialDescriptor.f28468a) || !Arrays.equals(this.f28469b, publicKeyCredentialDescriptor.f28469b)) {
            return false;
        }
        List list2 = this.f28470c;
        if (list2 == null && publicKeyCredentialDescriptor.f28470c == null) {
            return true;
        }
        return list2 != null && (list = publicKeyCredentialDescriptor.f28470c) != null && list2.containsAll(list) && publicKeyCredentialDescriptor.f28470c.containsAll(this.f28470c);
    }

    public int hashCode() {
        return AbstractC13904k.m49314b(this.f28468a, Integer.valueOf(Arrays.hashCode(this.f28469b)), this.f28470c);
    }

    /* renamed from: i */
    public byte[] m34275i() {
        return this.f28469b;
    }

    /* renamed from: k */
    public List m34276k() {
        return this.f28470c;
    }

    /* renamed from: t */
    public String m34277t() {
        return this.f28468a.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49853v(parcel, 2, m34277t(), false);
        AbstractC14106a.m49837f(parcel, 3, m34275i(), false);
        AbstractC14106a.m49857z(parcel, 4, m34276k(), false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
