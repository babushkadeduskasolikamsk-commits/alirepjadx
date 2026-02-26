package nz;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import p762xy.AbstractBinderC23051b;
import p762xy.AbstractC23050a;
import p762xy.AbstractC23052c;

/* renamed from: nz.a */
/* loaded from: classes.dex */
public interface InterfaceC19528a extends IInterface {

    /* renamed from: nz.a$a */
    /* loaded from: classes3.dex */
    public static abstract class a extends AbstractBinderC23051b implements InterfaceC19528a {

        /* renamed from: nz.a$a$a, reason: collision with other inner class name */
        public static class C23795a extends AbstractC23050a implements InterfaceC19528a {
            public C23795a(IBinder iBinder) {
                super(iBinder);
            }

            @Override // nz.InterfaceC19528a
            /* renamed from: R */
            public final Bundle mo62561R(Bundle bundle) {
                Parcel parcelM73021u = m73021u();
                AbstractC23052c.m73023b(parcelM73021u, bundle);
                Parcel parcelM73020B2 = m73020B2(parcelM73021u);
                Bundle bundle2 = (Bundle) AbstractC23052c.m73022a(parcelM73020B2, Bundle.CREATOR);
                parcelM73020B2.recycle();
                return bundle2;
            }
        }

        /* renamed from: u */
        public static InterfaceC19528a m62562u(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
            return iInterfaceQueryLocalInterface instanceof InterfaceC19528a ? (InterfaceC19528a) iInterfaceQueryLocalInterface : new C23795a(iBinder);
        }
    }

    /* renamed from: R */
    Bundle mo62561R(Bundle bundle);
}
