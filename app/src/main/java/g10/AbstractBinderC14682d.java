package g10;

import android.os.Parcel;
import com.google.android.gms.signin.internal.zak;
import y00.AbstractBinderC23089b;
import y00.AbstractC23090c;

/* renamed from: g10.d */
/* loaded from: classes.dex */
public abstract class AbstractBinderC14682d extends AbstractBinderC23089b implements InterfaceC14683e {
    public AbstractBinderC14682d() {
        super("com.google.android.gms.signin.internal.ISignInCallbacks");
    }

    @Override // y00.AbstractBinderC23089b
    /* renamed from: B2 */
    public final boolean mo14706B2(int i11, Parcel parcel, Parcel parcel2, int i12) {
        switch (i11) {
            case 3:
                AbstractC23090c.m73061d(parcel);
                break;
            case 4:
                AbstractC23090c.m73061d(parcel);
                break;
            case 5:
            default:
                return false;
            case 6:
                AbstractC23090c.m73061d(parcel);
                break;
            case 7:
                AbstractC23090c.m73061d(parcel);
                break;
            case 8:
                zak zakVar = (zak) AbstractC23090c.m73058a(parcel, zak.CREATOR);
                AbstractC23090c.m73061d(parcel);
                mo14741G(zakVar);
                break;
            case 9:
                AbstractC23090c.m73061d(parcel);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
