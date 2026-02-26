package d00;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.GetServiceRequest;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import e00.AbstractC14106a;

/* renamed from: d00.g1 */
/* loaded from: classes5.dex */
public final class C13894g1 implements Parcelable.Creator {
    /* renamed from: a */
    public static void m49291a(GetServiceRequest getServiceRequest, Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49844m(parcel, 1, getServiceRequest.f28243a);
        AbstractC14106a.m49844m(parcel, 2, getServiceRequest.f28244b);
        AbstractC14106a.m49844m(parcel, 3, getServiceRequest.f28245c);
        AbstractC14106a.m49853v(parcel, 4, getServiceRequest.f28246d, false);
        AbstractC14106a.m49843l(parcel, 5, getServiceRequest.f28247e, false);
        AbstractC14106a.m49856y(parcel, 6, getServiceRequest.f28248f, i11, false);
        AbstractC14106a.m49836e(parcel, 7, getServiceRequest.f28249g, false);
        AbstractC14106a.m49851t(parcel, 8, getServiceRequest.f28250h, i11, false);
        AbstractC14106a.m49856y(parcel, 10, getServiceRequest.f28251i, i11, false);
        AbstractC14106a.m49856y(parcel, 11, getServiceRequest.f28252j, i11, false);
        AbstractC14106a.m49834c(parcel, 12, getServiceRequest.f28253k);
        AbstractC14106a.m49844m(parcel, 13, getServiceRequest.f28254l);
        AbstractC14106a.m49834c(parcel, 14, getServiceRequest.f28255m);
        AbstractC14106a.m49853v(parcel, 15, getServiceRequest.m34106i(), false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM34128M = SafeParcelReader.m34128M(parcel);
        Scope[] scopeArr = GetServiceRequest.f28241o;
        Bundle bundle = new Bundle();
        Feature[] featureArr = GetServiceRequest.f28242p;
        Feature[] featureArr2 = featureArr;
        String strM34147q = null;
        IBinder iBinderM34120E = null;
        Account account = null;
        String strM34147q2 = null;
        int iM34121F = 0;
        int iM34121F2 = 0;
        int iM34121F3 = 0;
        boolean zM34154x = false;
        int iM34121F4 = 0;
        boolean zM34154x2 = false;
        while (parcel.dataPosition() < iM34128M) {
            int iM34119D = SafeParcelReader.m34119D(parcel);
            switch (SafeParcelReader.m34153w(iM34119D)) {
                case 1:
                    iM34121F = SafeParcelReader.m34121F(parcel, iM34119D);
                    break;
                case 2:
                    iM34121F2 = SafeParcelReader.m34121F(parcel, iM34119D);
                    break;
                case 3:
                    iM34121F3 = SafeParcelReader.m34121F(parcel, iM34119D);
                    break;
                case 4:
                    strM34147q = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
                case 5:
                    iBinderM34120E = SafeParcelReader.m34120E(parcel, iM34119D);
                    break;
                case 6:
                    scopeArr = (Scope[]) SafeParcelReader.m34150t(parcel, iM34119D, Scope.CREATOR);
                    break;
                case 7:
                    bundle = SafeParcelReader.m34136f(parcel, iM34119D);
                    break;
                case 8:
                    account = (Account) SafeParcelReader.m34146p(parcel, iM34119D, Account.CREATOR);
                    break;
                case 9:
                default:
                    SafeParcelReader.m34127L(parcel, iM34119D);
                    break;
                case 10:
                    featureArr = (Feature[]) SafeParcelReader.m34150t(parcel, iM34119D, Feature.CREATOR);
                    break;
                case 11:
                    featureArr2 = (Feature[]) SafeParcelReader.m34150t(parcel, iM34119D, Feature.CREATOR);
                    break;
                case 12:
                    zM34154x = SafeParcelReader.m34154x(parcel, iM34119D);
                    break;
                case 13:
                    iM34121F4 = SafeParcelReader.m34121F(parcel, iM34119D);
                    break;
                case 14:
                    zM34154x2 = SafeParcelReader.m34154x(parcel, iM34119D);
                    break;
                case 15:
                    strM34147q2 = SafeParcelReader.m34147q(parcel, iM34119D);
                    break;
            }
        }
        SafeParcelReader.m34152v(parcel, iM34128M);
        return new GetServiceRequest(iM34121F, iM34121F2, iM34121F3, strM34147q, iBinderM34120E, scopeArr, bundle, account, featureArr, featureArr2, zM34154x, iM34121F4, zM34154x2, strM34147q2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new GetServiceRequest[i11];
    }
}
