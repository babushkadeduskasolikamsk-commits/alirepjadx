package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.internal.measurement.AbstractBinderC9465p0;
import com.google.android.gms.internal.measurement.AbstractC9482q0;
import io.appmetrica.analytics.impl.C16177c9;
import java.util.List;
import p764y.C23082f;

/* renamed from: com.google.android.gms.measurement.internal.z4 */
/* loaded from: classes.dex */
public abstract class AbstractBinderC10765z4 extends AbstractBinderC9465p0 implements InterfaceC10383b5 {
    public AbstractBinderC10765z4() {
        super("com.google.android.gms.measurement.internal.IMeasurementService");
    }

    @Override // com.google.android.gms.internal.measurement.AbstractBinderC9465p0
    /* renamed from: u */
    public final boolean mo34802u(int i11, Parcel parcel, Parcel parcel2, int i12) {
        InterfaceC10479h5 c10447f5 = null;
        InterfaceC10431e5 c10399c5 = null;
        switch (i11) {
            case 1:
                zzbg zzbgVar = (zzbg) AbstractC9482q0.m35415b(parcel, zzbg.CREATOR);
                zzr zzrVar = (zzr) AbstractC9482q0.m35415b(parcel, zzr.CREATOR);
                AbstractC9482q0.m35419f(parcel);
                mo36726Y(zzbgVar, zzrVar);
                parcel2.writeNoException();
                return true;
            case 2:
                zzpk zzpkVar = (zzpk) AbstractC9482q0.m35415b(parcel, zzpk.CREATOR);
                zzr zzrVar2 = (zzr) AbstractC9482q0.m35415b(parcel, zzr.CREATOR);
                AbstractC9482q0.m35419f(parcel);
                mo36718B1(zzpkVar, zzrVar2);
                parcel2.writeNoException();
                return true;
            case 3:
            case 8:
            case 22:
            case 23:
            case 28:
            default:
                return false;
            case 4:
                zzr zzrVar3 = (zzr) AbstractC9482q0.m35415b(parcel, zzr.CREATOR);
                AbstractC9482q0.m35419f(parcel);
                mo36735i2(zzrVar3);
                parcel2.writeNoException();
                return true;
            case 5:
                zzbg zzbgVar2 = (zzbg) AbstractC9482q0.m35415b(parcel, zzbg.CREATOR);
                String string = parcel.readString();
                String string2 = parcel.readString();
                AbstractC9482q0.m35419f(parcel);
                mo36727Y0(zzbgVar2, string, string2);
                parcel2.writeNoException();
                return true;
            case 6:
                zzr zzrVar4 = (zzr) AbstractC9482q0.m35415b(parcel, zzr.CREATOR);
                AbstractC9482q0.m35419f(parcel);
                mo36728Z(zzrVar4);
                parcel2.writeNoException();
                return true;
            case 7:
                zzr zzrVar5 = (zzr) AbstractC9482q0.m35415b(parcel, zzr.CREATOR);
                boolean zM35414a = AbstractC9482q0.m35414a(parcel);
                AbstractC9482q0.m35419f(parcel);
                List listMo36722O0 = mo36722O0(zzrVar5, zM35414a);
                parcel2.writeNoException();
                parcel2.writeTypedList(listMo36722O0);
                return true;
            case 9:
                zzbg zzbgVar3 = (zzbg) AbstractC9482q0.m35415b(parcel, zzbg.CREATOR);
                String string3 = parcel.readString();
                AbstractC9482q0.m35419f(parcel);
                byte[] bArrMo36732e0 = mo36732e0(zzbgVar3, string3);
                parcel2.writeNoException();
                parcel2.writeByteArray(bArrMo36732e0);
                return true;
            case 10:
                long j11 = parcel.readLong();
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                AbstractC9482q0.m35419f(parcel);
                mo36731d1(j11, string4, string5, string6);
                parcel2.writeNoException();
                return true;
            case 11:
                zzr zzrVar6 = (zzr) AbstractC9482q0.m35415b(parcel, zzr.CREATOR);
                AbstractC9482q0.m35419f(parcel);
                String strMo36719J0 = mo36719J0(zzrVar6);
                parcel2.writeNoException();
                parcel2.writeString(strMo36719J0);
                return true;
            case 12:
                zzah zzahVar = (zzah) AbstractC9482q0.m35415b(parcel, zzah.CREATOR);
                zzr zzrVar7 = (zzr) AbstractC9482q0.m35415b(parcel, zzr.CREATOR);
                AbstractC9482q0.m35419f(parcel);
                mo36739q(zzahVar, zzrVar7);
                parcel2.writeNoException();
                return true;
            case 13:
                zzah zzahVar2 = (zzah) AbstractC9482q0.m35415b(parcel, zzah.CREATOR);
                AbstractC9482q0.m35419f(parcel);
                mo36734g0(zzahVar2);
                parcel2.writeNoException();
                return true;
            case 14:
                String string7 = parcel.readString();
                String string8 = parcel.readString();
                boolean zM35414a2 = AbstractC9482q0.m35414a(parcel);
                zzr zzrVar8 = (zzr) AbstractC9482q0.m35415b(parcel, zzr.CREATOR);
                AbstractC9482q0.m35419f(parcel);
                List listMo36737l2 = mo36737l2(string7, string8, zM35414a2, zzrVar8);
                parcel2.writeNoException();
                parcel2.writeTypedList(listMo36737l2);
                return true;
            case 15:
                String string9 = parcel.readString();
                String string10 = parcel.readString();
                String string11 = parcel.readString();
                boolean zM35414a3 = AbstractC9482q0.m35414a(parcel);
                AbstractC9482q0.m35419f(parcel);
                List listMo36738n = mo36738n(string9, string10, string11, zM35414a3);
                parcel2.writeNoException();
                parcel2.writeTypedList(listMo36738n);
                return true;
            case 16:
                String string12 = parcel.readString();
                String string13 = parcel.readString();
                zzr zzrVar9 = (zzr) AbstractC9482q0.m35415b(parcel, zzr.CREATOR);
                AbstractC9482q0.m35419f(parcel);
                List listMo36740q2 = mo36740q2(string12, string13, zzrVar9);
                parcel2.writeNoException();
                parcel2.writeTypedList(listMo36740q2);
                return true;
            case 17:
                String string14 = parcel.readString();
                String string15 = parcel.readString();
                String string16 = parcel.readString();
                AbstractC9482q0.m35419f(parcel);
                List listMo36721O = mo36721O(string14, string15, string16);
                parcel2.writeNoException();
                parcel2.writeTypedList(listMo36721O);
                return true;
            case 18:
                zzr zzrVar10 = (zzr) AbstractC9482q0.m35415b(parcel, zzr.CREATOR);
                AbstractC9482q0.m35419f(parcel);
                mo36733e1(zzrVar10);
                parcel2.writeNoException();
                return true;
            case 19:
                Bundle bundle = (Bundle) AbstractC9482q0.m35415b(parcel, Bundle.CREATOR);
                zzr zzrVar11 = (zzr) AbstractC9482q0.m35415b(parcel, zzr.CREATOR);
                AbstractC9482q0.m35419f(parcel);
                mo36729a2(bundle, zzrVar11);
                parcel2.writeNoException();
                return true;
            case 20:
                zzr zzrVar12 = (zzr) AbstractC9482q0.m35415b(parcel, zzr.CREATOR);
                AbstractC9482q0.m35419f(parcel);
                mo36742x2(zzrVar12);
                parcel2.writeNoException();
                return true;
            case 21:
                zzr zzrVar13 = (zzr) AbstractC9482q0.m35415b(parcel, zzr.CREATOR);
                AbstractC9482q0.m35419f(parcel);
                zzao zzaoVarMo36725W1 = mo36725W1(zzrVar13);
                parcel2.writeNoException();
                if (zzaoVarMo36725W1 == null) {
                    parcel2.writeInt(0);
                } else {
                    parcel2.writeInt(1);
                    zzaoVarMo36725W1.writeToParcel(parcel2, 1);
                }
                return true;
            case 24:
                zzr zzrVar14 = (zzr) AbstractC9482q0.m35415b(parcel, zzr.CREATOR);
                Bundle bundle2 = (Bundle) AbstractC9482q0.m35415b(parcel, Bundle.CREATOR);
                AbstractC9482q0.m35419f(parcel);
                List listMo36724V = mo36724V(zzrVar14, bundle2);
                parcel2.writeNoException();
                parcel2.writeTypedList(listMo36724V);
                return true;
            case 25:
                zzr zzrVar15 = (zzr) AbstractC9482q0.m35415b(parcel, zzr.CREATOR);
                AbstractC9482q0.m35419f(parcel);
                mo36723T(zzrVar15);
                parcel2.writeNoException();
                return true;
            case 26:
                zzr zzrVar16 = (zzr) AbstractC9482q0.m35415b(parcel, zzr.CREATOR);
                AbstractC9482q0.m35419f(parcel);
                mo36730b0(zzrVar16);
                parcel2.writeNoException();
                return true;
            case C16177c9.f47433J /* 27 */:
                zzr zzrVar17 = (zzr) AbstractC9482q0.m35415b(parcel, zzr.CREATOR);
                AbstractC9482q0.m35419f(parcel);
                mo36736j2(zzrVar17);
                parcel2.writeNoException();
                return true;
            case C16177c9.f47434K /* 29 */:
                zzr zzrVar18 = (zzr) AbstractC9482q0.m35415b(parcel, zzr.CREATOR);
                zzon zzonVar = (zzon) AbstractC9482q0.m35415b(parcel, zzon.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IUploadBatchesCallback");
                    c10447f5 = iInterfaceQueryLocalInterface instanceof InterfaceC10479h5 ? (InterfaceC10479h5) iInterfaceQueryLocalInterface : new C10447f5(strongBinder);
                }
                AbstractC9482q0.m35419f(parcel);
                mo36743z0(zzrVar18, zzonVar, c10447f5);
                parcel2.writeNoException();
                return true;
            case C23082f.HIGH_LIMITED_APP_NUM /* 30 */:
                zzr zzrVar19 = (zzr) AbstractC9482q0.m35415b(parcel, zzr.CREATOR);
                zzaf zzafVar = (zzaf) AbstractC9482q0.m35415b(parcel, zzaf.CREATOR);
                AbstractC9482q0.m35419f(parcel);
                mo36720J1(zzrVar19, zzafVar);
                parcel2.writeNoException();
                return true;
            case 31:
                zzr zzrVar20 = (zzr) AbstractC9482q0.m35415b(parcel, zzr.CREATOR);
                Bundle bundle3 = (Bundle) AbstractC9482q0.m35415b(parcel, Bundle.CREATOR);
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.measurement.internal.ITriggerUrisCallback");
                    c10399c5 = iInterfaceQueryLocalInterface2 instanceof InterfaceC10431e5 ? (InterfaceC10431e5) iInterfaceQueryLocalInterface2 : new C10399c5(strongBinder2);
                }
                AbstractC9482q0.m35419f(parcel);
                mo36741t1(zzrVar20, bundle3, c10399c5);
                parcel2.writeNoException();
                return true;
        }
    }
}
