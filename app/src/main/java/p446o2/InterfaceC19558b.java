package p446o2;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import kotlin.text.Typography;
import p446o2.InterfaceC19557a;

/* renamed from: o2.b */
/* loaded from: classes3.dex */
public interface InterfaceC19558b extends IInterface {

    /* renamed from: f */
    public static final String f57462f = "androidx$core$app$unusedapprestrictions$IUnusedAppRestrictionsBackportService".replace(Typography.dollar, '.');

    /* renamed from: L0 */
    void mo6946L0(InterfaceC19557a interfaceC19557a);

    /* renamed from: o2.b$a */
    public static abstract class a extends Binder implements InterfaceC19558b {
        public a() {
            attachInterface(this, InterfaceC19558b.f57462f);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) {
            String str = InterfaceC19558b.f57462f;
            if (i11 >= 1 && i11 <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i11 == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            if (i11 != 1) {
                return super.onTransact(i11, parcel, parcel2, i12);
            }
            mo6946L0(InterfaceC19557a.a.m62589u(parcel.readStrongBinder()));
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
