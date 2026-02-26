package com.alibaba.analytics;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.alibaba.mtl.appmonitor.Transaction;
import com.alibaba.mtl.appmonitor.model.DimensionSet;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.MeasureSet;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;
import io.appmetrica.analytics.impl.C16177c9;
import java.util.Map;
import p764y.C23082f;

/* renamed from: com.alibaba.analytics.b */
/* loaded from: classes4.dex */
public interface InterfaceC4241b extends IInterface {

    /* renamed from: com.alibaba.analytics.b$a */
    /* loaded from: classes.dex */
    public static abstract class a extends Binder implements InterfaceC4241b {

        /* renamed from: com.alibaba.analytics.b$a$a, reason: collision with other inner class name */
        public static class C23537a implements InterfaceC4241b {

            /* renamed from: a */
            public IBinder f14370a;

            public C23537a(IBinder iBinder) {
                this.f14370a = iBinder;
            }

            @Override // com.alibaba.analytics.InterfaceC4241b
            /* renamed from: A */
            public void mo17806A(String str, String str2) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    this.f14370a.transact(56, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.InterfaceC4241b
            /* renamed from: A2 */
            public void mo17807A2(String str, String str2, String str3) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    this.f14370a.transact(41, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.InterfaceC4241b
            /* renamed from: D0 */
            public void mo17810D0(Map map) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    parcelObtain.writeMap(map);
                    this.f14370a.transact(16, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.InterfaceC4241b
            /* renamed from: E */
            public void mo17811E() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    this.f14370a.transact(10, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.InterfaceC4241b
            /* renamed from: I0 */
            public void mo17813I0() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    this.f14370a.transact(7, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.InterfaceC4241b
            /* renamed from: M */
            public void mo17815M(String str, String str2, MeasureSet measureSet) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    if (measureSet != null) {
                        parcelObtain.writeInt(1);
                        measureSet.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    this.f14370a.transact(23, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th2) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th2;
                }
            }

            @Override // com.alibaba.analytics.InterfaceC4241b
            /* renamed from: N0 */
            public void mo17817N0() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    this.f14370a.transact(17, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.InterfaceC4241b
            /* renamed from: T1 */
            public void mo17823T1(boolean z11, boolean z12, String str, String str2) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    parcelObtain.writeInt(z11 ? 1 : 0);
                    parcelObtain.writeInt(z12 ? 1 : 0);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    this.f14370a.transact(15, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.InterfaceC4241b
            /* renamed from: U0 */
            public void mo17824U0(String str, String str2, DimensionValueSet dimensionValueSet, MeasureValueSet measureValueSet) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    if (dimensionValueSet != null) {
                        parcelObtain.writeInt(1);
                        dimensionValueSet.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (measureValueSet != null) {
                        parcelObtain.writeInt(1);
                        measureValueSet.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    this.f14370a.transact(51, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th2) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th2;
                }
            }

            @Override // com.alibaba.analytics.InterfaceC4241b
            /* renamed from: V0 */
            public void mo17825V0(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    parcelObtain.writeString(str);
                    this.f14370a.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.InterfaceC4241b
            /* renamed from: V1 */
            public void mo17826V1(Map map) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    parcelObtain.writeMap(map);
                    this.f14370a.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.InterfaceC4241b
            /* renamed from: W0 */
            public void mo17827W0(Map map) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    parcelObtain.writeMap(map);
                    this.f14370a.transact(8, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f14370a;
            }

            @Override // com.alibaba.analytics.InterfaceC4241b
            /* renamed from: b2 */
            public void mo17830b2(String str, String str2, MeasureSet measureSet, DimensionSet dimensionSet, boolean z11) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    if (measureSet != null) {
                        parcelObtain.writeInt(1);
                        measureSet.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (dimensionSet != null) {
                        parcelObtain.writeInt(1);
                        dimensionSet.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeInt(z11 ? 1 : 0);
                    this.f14370a.transact(26, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th2) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th2;
                }
            }

            @Override // com.alibaba.analytics.InterfaceC4241b
            /* renamed from: d0 */
            public String mo17832d0(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    parcelObtain.writeString(str);
                    this.f14370a.transact(55, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.InterfaceC4241b
            /* renamed from: d2 */
            public void mo17833d2(String str, String str2, String str3, String str4) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    parcelObtain.writeString(str4);
                    this.f14370a.transact(42, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.InterfaceC4241b
            public String getValue(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    parcelObtain.writeString(str);
                    this.f14370a.transact(12, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.InterfaceC4241b
            /* renamed from: h2 */
            public void mo17838h2() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    this.f14370a.transact(19, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.InterfaceC4241b
            /* renamed from: j1 */
            public void mo17840j1(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    parcelObtain.writeString(str);
                    this.f14370a.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.InterfaceC4241b
            /* renamed from: m1 */
            public void mo17843m1() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    this.f14370a.transact(11, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.InterfaceC4241b
            /* renamed from: n1 */
            public void mo17844n1(String str, String str2, String str3, double d11) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    parcelObtain.writeDouble(d11);
                    this.f14370a.transact(32, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.InterfaceC4241b
            /* renamed from: o0 */
            public void mo17846o0() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    this.f14370a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.InterfaceC4241b
            /* renamed from: p0 */
            public void mo17847p0() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    this.f14370a.transact(58, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.InterfaceC4241b
            /* renamed from: r1 */
            public void mo17849r1(String str, String str2, String str3) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    this.f14370a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.InterfaceC4241b
            /* renamed from: r2 */
            public void mo17850r2(String str, String str2, MeasureSet measureSet, DimensionSet dimensionSet) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    if (measureSet != null) {
                        parcelObtain.writeInt(1);
                        measureSet.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (dimensionSet != null) {
                        parcelObtain.writeInt(1);
                        dimensionSet.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    this.f14370a.transact(25, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th2) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th2;
                }
            }

            @Override // com.alibaba.analytics.InterfaceC4241b
            /* renamed from: u1 */
            public void mo17853u1(String str, String str2, String str3, String str4, String str5) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    parcelObtain.writeString(str4);
                    parcelObtain.writeString(str5);
                    this.f14370a.transact(43, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alibaba.analytics.InterfaceC4241b
            /* renamed from: v1 */
            public void mo17855v1(Map map) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alibaba.analytics.IAnalytics");
                    parcelObtain.writeMap(map);
                    this.f14370a.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public a() {
            attachInterface(this, "com.alibaba.analytics.IAnalytics");
        }

        /* renamed from: u */
        public static InterfaceC4241b m17860u(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.alibaba.analytics.IAnalytics");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC4241b)) ? new C23537a(iBinder) : (InterfaceC4241b) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) {
            if (i11 == 1598968902) {
                parcel2.writeString("com.alibaba.analytics.IAnalytics");
                return true;
            }
            switch (i11) {
                case 1:
                    parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                    mo17846o0();
                    parcel2.writeNoException();
                    return true;
                case 2:
                    parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                    mo17849r1(parcel.readString(), parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 3:
                    parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                    mo17825V0(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 4:
                    parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                    mo17840j1(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 5:
                    parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                    mo17855v1(parcel.readHashMap(getClass().getClassLoader()));
                    parcel2.writeNoException();
                    return true;
                case 6:
                    parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                    mo17826V1(parcel.readHashMap(getClass().getClassLoader()));
                    parcel2.writeNoException();
                    return true;
                case 7:
                    parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                    mo17813I0();
                    parcel2.writeNoException();
                    return true;
                case 8:
                    parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                    mo17827W0(parcel.readHashMap(getClass().getClassLoader()));
                    parcel2.writeNoException();
                    return true;
                default:
                    switch (i11) {
                        case 10:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            mo17811E();
                            parcel2.writeNoException();
                            return true;
                        case 11:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            mo17843m1();
                            parcel2.writeNoException();
                            return true;
                        case 12:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            String value = getValue(parcel.readString());
                            parcel2.writeNoException();
                            parcel2.writeString(value);
                            return true;
                        case 13:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            init();
                            parcel2.writeNoException();
                            return true;
                        case 14:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            mo17828Y1(parcel.readInt() != 0);
                            parcel2.writeNoException();
                            return true;
                        case 15:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            mo17823T1(parcel.readInt() != 0, parcel.readInt() != 0, parcel.readString(), parcel.readString());
                            parcel2.writeNoException();
                            return true;
                        case 16:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            mo17810D0(parcel.readHashMap(getClass().getClassLoader()));
                            parcel2.writeNoException();
                            return true;
                        case 17:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            mo17817N0();
                            parcel2.writeNoException();
                            return true;
                        case 18:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            destroy();
                            parcel2.writeNoException();
                            return true;
                        case 19:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            mo17838h2();
                            parcel2.writeNoException();
                            return true;
                        case 20:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            mo17834f0(parcel.readInt());
                            parcel2.writeNoException();
                            return true;
                        case 21:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            mo17857w1(parcel.readInt());
                            parcel2.writeNoException();
                            return true;
                        case 22:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            mo17841k2(parcel.readInt(), parcel.readInt());
                            parcel2.writeNoException();
                            return true;
                        case 23:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            mo17815M(parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? MeasureSet.CREATOR.createFromParcel(parcel) : null);
                            parcel2.writeNoException();
                            return true;
                        case 24:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            mo17820Q0(parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? MeasureSet.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0);
                            parcel2.writeNoException();
                            return true;
                        case 25:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            mo17850r2(parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? MeasureSet.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? DimensionSet.CREATOR.createFromParcel(parcel) : null);
                            parcel2.writeNoException();
                            return true;
                        case 26:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            mo17830b2(parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? MeasureSet.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? DimensionSet.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0);
                            parcel2.writeNoException();
                            return true;
                        case C16177c9.f47433J /* 27 */:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            mo17821R0(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readDouble(), parcel.readDouble(), parcel.readDouble());
                            parcel2.writeNoException();
                            return true;
                        case 28:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            mo17814L1(parcel.readInt());
                            parcel2.writeNoException();
                            return true;
                        case C16177c9.f47434K /* 29 */:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            mo17816M0(parcel.readInt());
                            parcel2.writeNoException();
                            return true;
                        case C23082f.HIGH_LIMITED_APP_NUM /* 30 */:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            boolean zMo17842m = mo17842m(parcel.readString(), parcel.readString());
                            parcel2.writeNoException();
                            parcel2.writeInt(zMo17842m ? 1 : 0);
                            return true;
                        case 31:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            mo17845o(parcel.readString(), parcel.readString(), parcel.readDouble());
                            parcel2.writeNoException();
                            return true;
                        case 32:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            mo17844n1(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readDouble());
                            parcel2.writeNoException();
                            return true;
                        case 33:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            mo17808C(parcel.readInt());
                            parcel2.writeNoException();
                            return true;
                        case 34:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            mo17819Q(parcel.readInt());
                            parcel2.writeNoException();
                            return true;
                        case C16177c9.f47435L /* 35 */:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            boolean zMo17859z2 = mo17859z2(parcel.readString(), parcel.readString());
                            parcel2.writeNoException();
                            parcel2.writeInt(zMo17859z2 ? 1 : 0);
                            return true;
                        case 36:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            mo17822T0(parcel.readString(), parcel.readString(), parcel.readDouble());
                            parcel2.writeNoException();
                            return true;
                        case 37:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            mo17837h0(parcel.readInt());
                            parcel2.writeNoException();
                            return true;
                        case C16177c9.f47436M /* 38 */:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            mo17851s1(parcel.readInt());
                            parcel2.writeNoException();
                            return true;
                        case 39:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            boolean zMo17831c2 = mo17831c2(parcel.readString(), parcel.readString());
                            parcel2.writeNoException();
                            parcel2.writeInt(zMo17831c2 ? 1 : 0);
                            return true;
                        case 40:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            mo17812I(parcel.readString(), parcel.readString());
                            parcel2.writeNoException();
                            return true;
                        case 41:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            mo17807A2(parcel.readString(), parcel.readString(), parcel.readString());
                            parcel2.writeNoException();
                            return true;
                        case C16177c9.f47438O /* 42 */:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            mo17833d2(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
                            parcel2.writeNoException();
                            return true;
                        case 43:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            mo17853u1(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
                            parcel2.writeNoException();
                            return true;
                        case 44:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            mo17829Z0(parcel.readString(), parcel.readString(), parcel.readString());
                            parcel2.writeNoException();
                            return true;
                        case 45:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            mo17836g2(parcel.readString(), parcel.readString(), parcel.readString());
                            parcel2.writeNoException();
                            return true;
                        case 46:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            mo17835f1(parcel.readInt());
                            parcel2.writeNoException();
                            return true;
                        case 47:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            mo17839i1(parcel.readInt());
                            parcel2.writeNoException();
                            return true;
                        case 48:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            boolean zMo17854v = mo17854v(parcel.readString(), parcel.readString());
                            parcel2.writeNoException();
                            parcel2.writeInt(zMo17854v ? 1 : 0);
                            return true;
                        case 49:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            mo17818O1(parcel.readString(), parcel.readString(), parcel.readDouble());
                            parcel2.writeNoException();
                            return true;
                        case C23082f.MEDIUM_LIMITED_APP_NUM /* 50 */:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            mo17856w0(parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? DimensionValueSet.CREATOR.createFromParcel(parcel) : null, parcel.readDouble());
                            parcel2.writeNoException();
                            return true;
                        case 51:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            mo17824U0(parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? DimensionValueSet.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? MeasureValueSet.CREATOR.createFromParcel(parcel) : null);
                            parcel2.writeNoException();
                            return true;
                        case 52:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            mo17858z(parcel.readInt() != 0 ? (Transaction) Transaction.f16221f.createFromParcel(parcel) : null, parcel.readString());
                            parcel2.writeNoException();
                            return true;
                        case 53:
                            parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                            mo17852t(parcel.readInt() != 0 ? (Transaction) Transaction.f16221f.createFromParcel(parcel) : null, parcel.readString());
                            parcel2.writeNoException();
                            return true;
                        default:
                            switch (i11) {
                                case 55:
                                    parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                                    String strMo17832d0 = mo17832d0(parcel.readString());
                                    parcel2.writeNoException();
                                    parcel2.writeString(strMo17832d0);
                                    return true;
                                case 56:
                                    parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                                    mo17806A(parcel.readString(), parcel.readString());
                                    parcel2.writeNoException();
                                    return true;
                                case 57:
                                    parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                                    mo17848p1(parcel.readString());
                                    parcel2.writeNoException();
                                    return true;
                                case 58:
                                    parcel.enforceInterface("com.alibaba.analytics.IAnalytics");
                                    mo17847p0();
                                    parcel2.writeNoException();
                                    return true;
                                default:
                                    return super.onTransact(i11, parcel, parcel2, i12);
                            }
                    }
            }
        }
    }

    /* renamed from: A */
    void mo17806A(String str, String str2);

    /* renamed from: A2 */
    void mo17807A2(String str, String str2, String str3);

    /* renamed from: C */
    void mo17808C(int i11);

    /* renamed from: D0 */
    void mo17810D0(Map map);

    /* renamed from: E */
    void mo17811E();

    /* renamed from: I */
    void mo17812I(String str, String str2);

    /* renamed from: I0 */
    void mo17813I0();

    /* renamed from: L1 */
    void mo17814L1(int i11);

    /* renamed from: M */
    void mo17815M(String str, String str2, MeasureSet measureSet);

    /* renamed from: M0 */
    void mo17816M0(int i11);

    /* renamed from: N0 */
    void mo17817N0();

    /* renamed from: O1 */
    void mo17818O1(String str, String str2, double d11);

    /* renamed from: Q */
    void mo17819Q(int i11);

    /* renamed from: Q0 */
    void mo17820Q0(String str, String str2, MeasureSet measureSet, boolean z11);

    /* renamed from: R0 */
    void mo17821R0(String str, String str2, String str3, double d11, double d12, double d13);

    /* renamed from: T0 */
    void mo17822T0(String str, String str2, double d11);

    /* renamed from: T1 */
    void mo17823T1(boolean z11, boolean z12, String str, String str2);

    /* renamed from: U0 */
    void mo17824U0(String str, String str2, DimensionValueSet dimensionValueSet, MeasureValueSet measureValueSet);

    /* renamed from: V0 */
    void mo17825V0(String str);

    /* renamed from: V1 */
    void mo17826V1(Map map);

    /* renamed from: W0 */
    void mo17827W0(Map map);

    /* renamed from: Y1 */
    void mo17828Y1(boolean z11);

    /* renamed from: Z0 */
    void mo17829Z0(String str, String str2, String str3);

    /* renamed from: b2 */
    void mo17830b2(String str, String str2, MeasureSet measureSet, DimensionSet dimensionSet, boolean z11);

    /* renamed from: c2 */
    boolean mo17831c2(String str, String str2);

    /* renamed from: d0 */
    String mo17832d0(String str);

    /* renamed from: d2 */
    void mo17833d2(String str, String str2, String str3, String str4);

    void destroy();

    /* renamed from: f0 */
    void mo17834f0(int i11);

    /* renamed from: f1 */
    void mo17835f1(int i11);

    /* renamed from: g2 */
    void mo17836g2(String str, String str2, String str3);

    String getValue(String str);

    /* renamed from: h0 */
    void mo17837h0(int i11);

    /* renamed from: h2 */
    void mo17838h2();

    /* renamed from: i1 */
    void mo17839i1(int i11);

    void init();

    /* renamed from: j1 */
    void mo17840j1(String str);

    /* renamed from: k2 */
    void mo17841k2(int i11, int i12);

    /* renamed from: m */
    boolean mo17842m(String str, String str2);

    /* renamed from: m1 */
    void mo17843m1();

    /* renamed from: n1 */
    void mo17844n1(String str, String str2, String str3, double d11);

    /* renamed from: o */
    void mo17845o(String str, String str2, double d11);

    /* renamed from: o0 */
    void mo17846o0();

    /* renamed from: p0 */
    void mo17847p0();

    /* renamed from: p1 */
    void mo17848p1(String str);

    /* renamed from: r1 */
    void mo17849r1(String str, String str2, String str3);

    /* renamed from: r2 */
    void mo17850r2(String str, String str2, MeasureSet measureSet, DimensionSet dimensionSet);

    /* renamed from: s1 */
    void mo17851s1(int i11);

    /* renamed from: t */
    void mo17852t(Transaction transaction, String str);

    /* renamed from: u1 */
    void mo17853u1(String str, String str2, String str3, String str4, String str5);

    /* renamed from: v */
    boolean mo17854v(String str, String str2);

    /* renamed from: v1 */
    void mo17855v1(Map map);

    /* renamed from: w0 */
    void mo17856w0(String str, String str2, DimensionValueSet dimensionValueSet, double d11);

    /* renamed from: w1 */
    void mo17857w1(int i11);

    /* renamed from: z */
    void mo17858z(Transaction transaction, String str);

    /* renamed from: z2 */
    boolean mo17859z2(String str, String str2);
}
