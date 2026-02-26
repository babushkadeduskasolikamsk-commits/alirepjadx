package b00;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import i10.C15270j;

/* renamed from: b00.d2 */
/* loaded from: classes5.dex */
public abstract class AbstractC3145d2 extends AbstractC3196q1 {

    /* renamed from: b */
    public final C15270j f11399b;

    public AbstractC3145d2(int i11, C15270j c15270j) {
        super(i11);
        this.f11399b = c15270j;
    }

    @Override // b00.AbstractC3165i2
    /* renamed from: a */
    public final void mo14660a(Status status) {
        this.f11399b.m53170d(new ApiException(status));
    }

    @Override // b00.AbstractC3165i2
    /* renamed from: b */
    public final void mo14661b(Exception exc) {
        this.f11399b.m53170d(exc);
    }

    @Override // b00.AbstractC3165i2
    /* renamed from: d */
    public final void mo14662d(C3144d1 c3144d1) throws DeadObjectException {
        try {
            mo14663h(c3144d1);
        } catch (DeadObjectException e11) {
            mo14660a(AbstractC3165i2.m14731e(e11));
            throw e11;
        } catch (RemoteException e12) {
            mo14660a(AbstractC3165i2.m14731e(e12));
        } catch (RuntimeException e13) {
            this.f11399b.m53170d(e13);
        }
    }

    /* renamed from: h */
    public abstract void mo14663h(C3144d1 c3144d1);
}
