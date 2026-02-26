package android.support.v4.media.session;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;

/* renamed from: android.support.v4.media.session.b */
/* loaded from: classes3.dex */
public interface InterfaceC0283b extends IInterface {

    /* renamed from: android.support.v4.media.session.b$a */
    public static abstract class a extends Binder implements InterfaceC0283b {

        /* renamed from: android.support.v4.media.session.b$a$a, reason: collision with other inner class name */
        public static class C23491a implements InterfaceC0283b {

            /* renamed from: a */
            public IBinder f692a;

            public C23491a(IBinder iBinder) {
                this.f692a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f692a;
            }
        }

        /* renamed from: u */
        public static InterfaceC0283b m892u(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("android.support.v4.media.session.IMediaSession");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC0283b)) ? new C23491a(iBinder) : (InterfaceC0283b) iInterfaceQueryLocalInterface;
        }
    }
}
