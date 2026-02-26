package p594rz;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.accounttransfer.zzo;
import com.google.android.gms.auth.api.accounttransfer.zzs;
import com.google.android.gms.auth.api.accounttransfer.zzu;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;
import java.util.HashSet;

/* renamed from: rz.a */
/* loaded from: classes5.dex */
public final class C21319a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        HashSet hashSet = new HashSet();
        ArrayList arrayList = null;
        zzs zzsVar = null;
        int i11 = 0;
        int i12 = 0;
        while (parcel.dataPosition() < iM34128M) {
            int iM34119D = SafeParcelReader.m34119D(parcel);
            int iM34153w = SafeParcelReader.m34153w(iM34119D);
            if (iM34153w == 1) {
                int iM34121F = SafeParcelReader.m34121F(parcel, iM34119D);
                hashSet.add(1);
                i11 = iM34121F;
            } else if (iM34153w == 2) {
                ArrayList arrayListM34151u = SafeParcelReader.m34151u(parcel, iM34119D, zzu.CREATOR);
                hashSet.add(2);
                arrayList = arrayListM34151u;
            } else if (iM34153w == 3) {
                int iM34121F2 = SafeParcelReader.m34121F(parcel, iM34119D);
                hashSet.add(3);
                i12 = iM34121F2;
            } else if (iM34153w != 4) {
                SafeParcelReader.m34127L(parcel, iM34119D);
            } else {
                zzs zzsVar2 = (zzs) SafeParcelReader.m34146p(parcel, iM34119D, zzs.CREATOR);
                hashSet.add(4);
                zzsVar = zzsVar2;
            }
        }
        if (parcel.dataPosition() == iM34128M) {
            return new zzo(hashSet, i11, arrayList, i12, zzsVar);
        }
        throw new SafeParcelReader.ParseException("Overread allowed size end=" + iM34128M, parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new zzo[i11];
    }
}
