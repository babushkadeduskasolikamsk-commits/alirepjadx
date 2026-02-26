package d00;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.internal.zax;
import q00.InterfaceC20340a;
import y00.AbstractC23088a;
import y00.AbstractC23090c;

/* renamed from: d00.e0 */
/* loaded from: classes5.dex */
public final class C13887e0 extends AbstractC23088a implements IInterface {
    public C13887e0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.ISignInButtonCreator");
    }

    /* renamed from: E2 */
    public final InterfaceC20340a m49274E2(InterfaceC20340a interfaceC20340a, zax zaxVar) {
        Parcel parcelM73057u = m73057u();
        AbstractC23090c.m73060c(parcelM73057u, interfaceC20340a);
        AbstractC23090c.m73059b(parcelM73057u, zaxVar);
        Parcel parcelM73054B2 = m73054B2(2, parcelM73057u);
        InterfaceC20340a interfaceC20340aM65071B2 = InterfaceC20340a.a.m65071B2(parcelM73054B2.readStrongBinder());
        parcelM73054B2.recycle();
        return interfaceC20340aM65071B2;
    }
}
