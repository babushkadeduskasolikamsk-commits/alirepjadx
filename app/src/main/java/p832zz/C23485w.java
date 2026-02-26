package p832zz;

import android.os.Bundle;
import com.google.android.gms.cloudmessaging.zzt;
import com.taobao.accs.utl.BaseMonitor;

/* renamed from: zz.w */
/* loaded from: classes.dex */
public final class C23485w extends AbstractC23486x {
    public C23485w(int i11, int i12, Bundle bundle) {
        super(i11, i12, bundle);
    }

    @Override // p832zz.AbstractC23486x
    /* renamed from: a */
    public final void mo74252a(Bundle bundle) {
        if (bundle.getBoolean(BaseMonitor.COUNT_ACK, false)) {
            m74255d(null);
        } else {
            m74254c(new zzt(4, "Invalid response to one way request", null));
        }
    }

    @Override // p832zz.AbstractC23486x
    /* renamed from: b */
    public final boolean mo74253b() {
        return true;
    }
}
