package b00;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* renamed from: b00.i2 */
/* loaded from: classes.dex */
public abstract class AbstractC3165i2 {

    /* renamed from: a */
    public final int f11450a;

    public AbstractC3165i2(int i11) {
        this.f11450a = i11;
    }

    /* renamed from: e */
    public static /* synthetic */ Status m14731e(RemoteException remoteException) {
        return new Status(19, remoteException.getClass().getSimpleName() + ": " + remoteException.getLocalizedMessage());
    }

    /* renamed from: a */
    public abstract void mo14660a(Status status);

    /* renamed from: b */
    public abstract void mo14661b(Exception exc);

    /* renamed from: c */
    public abstract void mo14668c(C3222x c3222x, boolean z11);

    /* renamed from: d */
    public abstract void mo14662d(C3144d1 c3144d1);
}
