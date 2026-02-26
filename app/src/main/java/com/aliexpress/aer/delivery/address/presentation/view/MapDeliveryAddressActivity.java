package com.aliexpress.aer.delivery.address.presentation.view;

import android.os.Bundle;
import androidx.fragment.app.AbstractC2075o0;
import com.aliexpress.aer.core.analytics.AERAnalyticsActivity;
import com.aliexpress.aer.core.analytics.C4777h;
import com.aliexpress.aer.delivery.address.presentation.view.MapDeliveryAddressFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p624ti.AbstractC21877d;
import p624ti.AbstractC21878e;

@Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u000e\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m57991d2 = {"Lcom/aliexpress/aer/delivery/address/presentation/view/MapDeliveryAddressActivity;", "Lcom/aliexpress/aer/core/analytics/AERAnalyticsActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/aliexpress/aer/core/analytics/h;", "G", "Lcom/aliexpress/aer/core/analytics/h;", "p2", "()Lcom/aliexpress/aer/core/analytics/h;", "analytics", "module-delivery-address_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public final class MapDeliveryAddressActivity extends AERAnalyticsActivity {

    /* renamed from: G, reason: from kotlin metadata */
    public final C4777h analytics;

    /* renamed from: com.aliexpress.aer.delivery.address.presentation.view.MapDeliveryAddressActivity$a */
    /* loaded from: classes4.dex */
    public static final class C5392a extends C4777h {

        /* renamed from: l */
        public boolean f18590l;

        public C5392a() {
            super("");
        }

        @Override // com.aliexpress.aer.core.analytics.C4777h
        /* renamed from: G */
        public void mo19494G(boolean z11) {
            this.f18590l = z11;
        }

        @Override // com.aliexpress.aer.core.analytics.C4777h
        /* renamed from: v */
        public boolean mo19495v() {
            return this.f18590l;
        }
    }

    public MapDeliveryAddressActivity() {
        super(0, 1, null);
        this.analytics = new C5392a();
    }

    @Override // com.aliexpress.aer.core.analytics.AERAnalyticsActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(AbstractC21878e.f65015a);
        if (savedInstanceState == null) {
            AbstractC2075o0 abstractC2075o0M9794r = m9661l1().m9794r();
            int i11 = AbstractC21877d.f65003o;
            MapDeliveryAddressFragment.Companion companion = MapDeliveryAddressFragment.INSTANCE;
            Bundle extras = getIntent().getExtras();
            Intrinsics.checkNotNull(extras);
            abstractC2075o0M9794r.m10024p(i11, companion.m21890a(extras)).mo9919h();
        }
    }

    @Override // com.aliexpress.aer.core.analytics.AERAnalyticsActivity
    /* renamed from: p2, reason: from getter */
    public C4777h getAnalytics() {
        return this.analytics;
    }
}
