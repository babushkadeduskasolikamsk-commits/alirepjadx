package d00;

import android.app.PendingIntent;
import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import p315j$.util.Objects;

/* renamed from: d00.o0 */
/* loaded from: classes.dex */
public abstract class AbstractC13917o0 extends AbstractC13940y0 {

    /* renamed from: d */
    public final int f41345d;

    /* renamed from: e */
    public final Bundle f41346e;

    /* renamed from: f */
    public final /* synthetic */ AbstractC13880c f41347f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC13917o0(AbstractC13880c abstractC13880c, int i11, Bundle bundle) {
        super(abstractC13880c, Boolean.TRUE);
        Objects.requireNonNull(abstractC13880c);
        this.f41347f = abstractC13880c;
        this.f41345d = i11;
        this.f41346e = bundle;
    }

    @Override // d00.AbstractC13940y0
    /* renamed from: a */
    public final /* bridge */ /* synthetic */ void mo49350a(Object obj) {
        int i11 = this.f41345d;
        if (i11 != 0) {
            this.f41347f.m49216b0(1, null);
            Bundle bundle = this.f41346e;
            mo49193f(new ConnectionResult(i11, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null));
        } else {
            if (mo49192e()) {
                return;
            }
            this.f41347f.m49216b0(1, null);
            mo49193f(new ConnectionResult(8, null));
        }
    }

    /* renamed from: e */
    public abstract boolean mo49192e();

    /* renamed from: f */
    public abstract void mo49193f(ConnectionResult connectionResult);
}
