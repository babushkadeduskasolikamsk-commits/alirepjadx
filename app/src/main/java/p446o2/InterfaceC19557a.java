package p446o2;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import kotlin.text.Typography;

/* renamed from: o2.a */
/* loaded from: classes3.dex */
public interface InterfaceC19557a extends IInterface {

    /* renamed from: e */
    public static final String f57460e = "androidx$core$app$unusedapprestrictions$IUnusedAppRestrictionsBackportCallback".replace(Typography.dollar, '.');

    /* renamed from: o2.a$a */
    public static abstract class a extends Binder implements InterfaceC19557a {

        /* renamed from: o2.a$a$a, reason: collision with other inner class name */
        public static class C23796a implements InterfaceC19557a {

            /* renamed from: a */
            public IBinder f57461a;

            public C23796a(IBinder iBinder) {
                this.f57461a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f57461a;
            }
        }

        /* renamed from: u */
        public static InterfaceC19557a m62589u(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(InterfaceC19557a.f57460e);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC19557a)) ? new C23796a(iBinder) : (InterfaceC19557a) iInterfaceQueryLocalInterface;
        }
    }
}
