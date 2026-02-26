package c00;

import android.database.CursorWindow;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* renamed from: c00.b */
/* loaded from: classes5.dex */
public final class C3498b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        String[] strArrM34148r = null;
        CursorWindow[] cursorWindowArr = null;
        Bundle bundleM34136f = null;
        int iM34121F = 0;
        int iM34121F2 = 0;
        while (parcel.dataPosition() < iM34128M) {
            int iM34119D = SafeParcelReader.m34119D(parcel);
            int iM34153w = SafeParcelReader.m34153w(iM34119D);
            if (iM34153w == 1) {
                strArrM34148r = SafeParcelReader.m34148r(parcel, iM34119D);
            } else if (iM34153w == 2) {
                cursorWindowArr = (CursorWindow[]) SafeParcelReader.m34150t(parcel, iM34119D, CursorWindow.CREATOR);
            } else if (iM34153w == 3) {
                iM34121F2 = SafeParcelReader.m34121F(parcel, iM34119D);
            } else if (iM34153w == 4) {
                bundleM34136f = SafeParcelReader.m34136f(parcel, iM34119D);
            } else if (iM34153w != 1000) {
                SafeParcelReader.m34127L(parcel, iM34119D);
            } else {
                iM34121F = SafeParcelReader.m34121F(parcel, iM34119D);
            }
        }
        SafeParcelReader.m34152v(parcel, iM34128M);
        DataHolder dataHolder = new DataHolder(iM34121F, strArrM34148r, cursorWindowArr, iM34121F2, bundleM34136f);
        dataHolder.m34096t();
        return dataHolder;
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new DataHolder[i11];
    }
}
