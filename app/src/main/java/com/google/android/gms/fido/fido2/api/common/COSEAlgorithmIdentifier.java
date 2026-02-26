package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import d00.AbstractC13904k;
import d00.AbstractC13910m;

/* loaded from: classes5.dex */
public class COSEAlgorithmIdentifier implements Parcelable {

    @NonNull
    public static final Parcelable.Creator<COSEAlgorithmIdentifier> CREATOR = new C8952g();

    /* renamed from: a */
    public final InterfaceC8946a f28439a;

    public static class UnsupportedAlgorithmIdentifierException extends Exception {
        public UnsupportedAlgorithmIdentifierException(int i11) {
            super("Algorithm with COSE value " + i11 + " not supported");
        }
    }

    public COSEAlgorithmIdentifier(InterfaceC8946a interfaceC8946a) {
        this.f28439a = (InterfaceC8946a) AbstractC13910m.m49335l(interfaceC8946a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static COSEAlgorithmIdentifier m34250a(int i11) throws UnsupportedAlgorithmIdentifierException {
        RSAAlgorithm rSAAlgorithm;
        if (i11 == RSAAlgorithm.LEGACY_RS1.getAlgoValue()) {
            rSAAlgorithm = RSAAlgorithm.RS1;
        } else {
            RSAAlgorithm[] rSAAlgorithmArrValues = RSAAlgorithm.values();
            int length = rSAAlgorithmArrValues.length;
            int i12 = 0;
            while (true) {
                if (i12 >= length) {
                    for (RSAAlgorithm rSAAlgorithm2 : EC2Algorithm.values()) {
                        if (rSAAlgorithm2.getAlgoValue() == i11) {
                            rSAAlgorithm = rSAAlgorithm2;
                        }
                    }
                    throw new UnsupportedAlgorithmIdentifierException(i11);
                }
                RSAAlgorithm rSAAlgorithm3 = rSAAlgorithmArrValues[i12];
                if (rSAAlgorithm3.getAlgoValue() == i11) {
                    rSAAlgorithm = rSAAlgorithm3;
                    break;
                }
                i12++;
            }
        }
        return new COSEAlgorithmIdentifier(rSAAlgorithm);
    }

    /* renamed from: b */
    public int m34251b() {
        return this.f28439a.getAlgoValue();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return (obj instanceof COSEAlgorithmIdentifier) && this.f28439a.getAlgoValue() == ((COSEAlgorithmIdentifier) obj).f28439a.getAlgoValue();
    }

    public int hashCode() {
        return AbstractC13904k.m49314b(this.f28439a);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f28439a.getAlgoValue());
    }
}
