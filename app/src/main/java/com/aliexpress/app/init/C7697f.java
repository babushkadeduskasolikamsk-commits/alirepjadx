package com.aliexpress.app.init;

import android.app.Application;
import android.content.Intent;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.aliexpress.aer.core.navigation.tracer.NavigationTracer;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.utils.AbstractC8190i;
import p736x8.C22937g;

/* renamed from: com.aliexpress.app.init.f */
/* loaded from: classes.dex */
public class C7697f implements Nav.InterfaceC8167d {

    /* renamed from: a */
    public Application f23743a;

    public C7697f(Application application) {
        this.f23743a = application;
    }

    @Override // com.aliexpress.service.nav.Nav.InterfaceC8167d
    /* renamed from: a */
    public boolean mo29155a(Intent intent, Exception exc) {
        if (C7695d.m29151d() || C7726p.m29188d()) {
            NavigationTracer.m21116n(intent);
            return true;
        }
        String dataString = intent.getDataString();
        AbstractC8190i.m30863a("Nav", "onException URL: " + dataString, new Object[0]);
        if (dataString == null) {
            NavigationTracer.m21116n(intent);
            return false;
        }
        Intent intentM72752b = C22937g.m72752b(AbstractC8160a.m30717b(), dataString);
        if (intentM72752b != null && intent.getExtras() != null) {
            intentM72752b.putExtras(intent.getExtras());
        }
        TrackUtil.injectSpmUrl2Intent(intentM72752b, null);
        intentM72752b.addFlags(268435456);
        this.f23743a.startActivity(intentM72752b);
        return true;
    }
}
