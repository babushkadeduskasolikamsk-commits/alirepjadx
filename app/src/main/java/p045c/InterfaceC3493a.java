package p045c;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: c.a */
/* loaded from: classes3.dex */
public interface InterfaceC3493a extends IInterface {

    /* renamed from: c.a$a */
    public static abstract class a extends Binder implements InterfaceC3493a {

        /* renamed from: c.a$a$a, reason: collision with other inner class name */
        public static class C23527a implements InterfaceC3493a {

            /* renamed from: g */
            public static InterfaceC3493a f12162g;

            /* renamed from: a */
            public IBinder f12163a;

            public C23527a(IBinder iBinder) {
                this.f12163a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f12163a;
            }

            @Override // p045c.InterfaceC3493a
            /* renamed from: n2 */
            public void mo15459n2(String str, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.customtabs.ICustomTabsCallback");
                    parcelObtain.writeString(str);
                    if (bundle != null) {
                        parcelObtain.writeInt(1);
                        bundle.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (this.f12163a.transact(5, parcelObtain, parcelObtain2, 0) || a.m15461B2() == null) {
                        parcelObtain2.readException();
                    } else {
                        a.m15461B2().mo15459n2(str, bundle);
                    }
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th2) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th2;
                }
            }

            @Override // p045c.InterfaceC3493a
            /* renamed from: s2 */
            public void mo15460s2(Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.customtabs.ICustomTabsCallback");
                    if (bundle != null) {
                        parcelObtain.writeInt(1);
                        bundle.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (this.f12163a.transact(4, parcelObtain, parcelObtain2, 0) || a.m15461B2() == null) {
                        parcelObtain2.readException();
                    } else {
                        a.m15461B2().mo15460s2(bundle);
                    }
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th2) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th2;
                }
            }
        }

        /* renamed from: B2 */
        public static InterfaceC3493a m15461B2() {
            return C23527a.f12162g;
        }

        /* renamed from: u */
        public static InterfaceC3493a m15462u(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("android.support.customtabs.ICustomTabsCallback");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC3493a)) ? new C23527a(iBinder) : (InterfaceC3493a) iInterfaceQueryLocalInterface;
        }
    }

    /* renamed from: n2 */
    void mo15459n2(String str, Bundle bundle);

    /* renamed from: s2 */
    void mo15460s2(Bundle bundle);
}
