package g10;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.internal.InterfaceC8929b;
import com.google.android.gms.signin.internal.zai;
import y00.AbstractC23088a;
import y00.AbstractC23090c;

/* renamed from: g10.f */
/* loaded from: classes5.dex */
public final class C14684f extends AbstractC23088a implements IInterface {
    public C14684f(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.signin.internal.ISignInService");
    }

    /* renamed from: E2 */
    public final void m51773E2(int i11) {
        Parcel parcelM73057u = m73057u();
        parcelM73057u.writeInt(i11);
        m73055C2(7, parcelM73057u);
    }

    /* renamed from: F2 */
    public final void m51774F2(InterfaceC8929b interfaceC8929b, int i11, boolean z11) {
        Parcel parcelM73057u = m73057u();
        AbstractC23090c.m73060c(parcelM73057u, interfaceC8929b);
        parcelM73057u.writeInt(i11);
        parcelM73057u.writeInt(z11 ? 1 : 0);
        m73055C2(9, parcelM73057u);
    }

    /* renamed from: G2 */
    public final void m51775G2(zai zaiVar, InterfaceC14683e interfaceC14683e) {
        Parcel parcelM73057u = m73057u();
        AbstractC23090c.m73059b(parcelM73057u, zaiVar);
        AbstractC23090c.m73060c(parcelM73057u, interfaceC14683e);
        m73055C2(12, parcelM73057u);
    }
}
