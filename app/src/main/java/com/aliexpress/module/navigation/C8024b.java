package com.aliexpress.module.navigation;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import p563rq.AbstractC20859d;
import p563rq.AbstractC20860e;
import p563rq.AbstractC20861f;
import p754xq.AbstractC23029c;

/* renamed from: com.aliexpress.module.navigation.b */
/* loaded from: classes4.dex */
public class C8024b extends AbstractC23029c {

    /* renamed from: J0 */
    public FrameLayout f24751J0;

    /* renamed from: K0 */
    public LayoutInflater f24752K0;

    /* renamed from: b5 */
    public final View m30191b5() {
        LayoutInflater layoutInflater = (LayoutInflater) m9576d2().getSystemService("layout_inflater");
        this.f24752K0 = layoutInflater;
        View viewInflate = layoutInflater.inflate(AbstractC20860e.f61755a, (ViewGroup) null);
        ((TextView) viewInflate.findViewById(AbstractC20859d.f61747c)).setText((m9588h2() != null ? m9588h2().getString("url") : "") + "\r\n" + m9539N2(AbstractC20861f.f61769g));
        return viewInflate;
    }

    @Override // p754xq.AbstractC23029c, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f24751J0.removeAllViews();
        this.f24751J0.addView(m30191b5());
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: s3 */
    public View mo9621s3(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f24751J0 = new FrameLayout(m9594j2());
        this.f24751J0.addView(m30191b5());
        return this.f24751J0;
    }
}
