package x00;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* renamed from: x00.g */
/* loaded from: classes5.dex */
public abstract class AbstractBinderC22866g extends AbstractBinderC22863d implements InterfaceC22867h {
    public AbstractBinderC22866g() {
        super("com.google.android.gms.auth.api.phone.internal.ISmsRetrieverResultCallback");
    }

    @Override // x00.AbstractBinderC22863d
    /* renamed from: u */
    public final boolean mo72502u(int i11, Parcel parcel, Parcel parcel2, int i12) {
        if (i11 != 1) {
            return false;
        }
        mo72506B0((Status) AbstractC22864e.m72503a(parcel, Status.CREATOR));
        return true;
    }
}
