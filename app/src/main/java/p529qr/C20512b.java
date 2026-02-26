package p529qr;

import android.content.Context;
import android.content.Intent;
import com.alibaba.aliexpress.masonry.track.InterfaceC4085d;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.aliexpress.service.nav.Nav;

/* renamed from: qr.b */
/* loaded from: classes.dex */
public class C20512b implements Nav.InterfaceC8169f {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.aliexpress.service.nav.Nav.InterfaceC8169f
    /* renamed from: a */
    public boolean mo29152a(Context context, Intent intent) {
        if (!(context instanceof InterfaceC4085d)) {
            return true;
        }
        TrackUtil.injectSpmUrl2Intent(intent, (InterfaceC4085d) context);
        return true;
    }
}
