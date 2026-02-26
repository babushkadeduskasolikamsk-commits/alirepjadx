package b00;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import y00.AbstractBinderC23089b;
import y00.AbstractC23090c;

/* renamed from: b00.g */
/* loaded from: classes5.dex */
public interface InterfaceC3154g extends IInterface {

    /* renamed from: b00.g$a */
    public static abstract class a extends AbstractBinderC23089b implements InterfaceC3154g {
        public a() {
            super("com.google.android.gms.common.api.internal.IStatusCallback");
        }

        @Override // y00.AbstractBinderC23089b
        /* renamed from: B2 */
        public final boolean mo14706B2(int i11, Parcel parcel, Parcel parcel2, int i12) {
            if (i11 != 1) {
                return false;
            }
            Status status = (Status) AbstractC23090c.m73058a(parcel, Status.CREATOR);
            AbstractC23090c.m73061d(parcel);
            mo14705l1(status);
            return true;
        }
    }

    /* renamed from: l1 */
    void mo14705l1(Status status);
}
