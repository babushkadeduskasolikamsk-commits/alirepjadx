package p141d;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;

/* renamed from: d.a */
/* loaded from: classes3.dex */
public interface InterfaceC13866a extends IInterface {

    /* renamed from: d.a$a */
    public static abstract class a extends Binder implements InterfaceC13866a {

        /* renamed from: d.a$a$a, reason: collision with other inner class name */
        public static class C23705a implements InterfaceC13866a {

            /* renamed from: a */
            public IBinder f41214a;

            public C23705a(IBinder iBinder) {
                this.f41214a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f41214a;
            }
        }

        /* renamed from: u */
        public static InterfaceC13866a m49174u(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("android.support.customtabs.trusted.ITrustedWebActivityCallback");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC13866a)) ? new C23705a(iBinder) : (InterfaceC13866a) iInterfaceQueryLocalInterface;
        }
    }
}
