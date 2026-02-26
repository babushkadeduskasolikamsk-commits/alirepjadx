package com.aliexpress.aer.change.p068ui.changePassword;

import android.app.Activity;
import android.os.Bundle;
import com.aliexpress.aer.core.analytics.AERAnalyticsActivity;
import com.aliexpress.aer.core.analytics.C4777h;
import com.aliexpress.service.nav.Nav;
import de.C14015c;
import de.InterfaceC14019g;
import kotlin.Metadata;
import li.InterfaceC18927a;
import li.InterfaceC18928b;
import p741xd.AbstractC22971a;
import p741xd.AbstractC22972b;

@Metadata(m57990d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0006R\u001a\u0010\u0015\u001a\u00020\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u001b\u001a\u00020\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010 \u001a\u00020\u001c8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010#\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, m57991d2 = {"Lcom/aliexpress/aer/change/ui/changePassword/ChangePasswordActivity;", "Lcom/aliexpress/aer/core/analytics/AERAnalyticsActivity;", "Lli/a;", "Lli/b;", "Lde/g;", "<init>", "()V", "Lde/c;", "t2", "()Lde/c;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", "", "G", "I", "V0", "()I", "fragmentContainerId", "Landroid/app/Activity;", "H", "Landroid/app/Activity;", "P1", "()Landroid/app/Activity;", "activity", "Lcom/aliexpress/aer/core/analytics/h;", "Lcom/aliexpress/aer/core/analytics/h;", "p2", "()Lcom/aliexpress/aer/core/analytics/h;", "analytics", "J", "Lde/c;", "navigator", "module-change_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class ChangePasswordActivity extends AERAnalyticsActivity implements InterfaceC18927a, InterfaceC18928b, InterfaceC14019g {

    /* renamed from: G, reason: from kotlin metadata */
    public final int fragmentContainerId;

    /* renamed from: H, reason: from kotlin metadata */
    public final Activity activity;

    /* renamed from: I, reason: from kotlin metadata */
    public final C4777h analytics;

    /* renamed from: J, reason: from kotlin metadata */
    public final C14015c navigator;

    /* renamed from: com.aliexpress.aer.change.ui.changePassword.ChangePasswordActivity$a */
    public static final class C4642a extends C4777h {

        /* renamed from: l */
        public boolean f16887l;

        public C4642a() {
            super("");
        }

        @Override // com.aliexpress.aer.core.analytics.C4777h
        /* renamed from: G */
        public void mo19494G(boolean z11) {
            this.f16887l = z11;
        }

        @Override // com.aliexpress.aer.core.analytics.C4777h
        /* renamed from: v */
        public boolean mo19495v() {
            return this.f16887l;
        }
    }

    public ChangePasswordActivity() {
        super(0, 1, null);
        this.fragmentContainerId = AbstractC22971a.f68174i;
        this.activity = this;
        this.analytics = new C4642a();
        this.navigator = new C14015c(this, this);
    }

    @Override // li.InterfaceC18927a
    /* renamed from: P1, reason: from getter */
    public Activity getActivity() {
        return this.activity;
    }

    @Override // li.InterfaceC18928b
    /* renamed from: V0, reason: from getter */
    public int getFragmentContainerId() {
        return this.fragmentContainerId;
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (m9661l1().m9817z0() > 1) {
            m9661l1().m9772i1();
            return;
        }
        if (isTaskRoot()) {
            Nav.m30740h(this).m30750D("aliexpress://home");
        }
        finish();
    }

    @Override // com.aliexpress.aer.core.analytics.AERAnalyticsActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(AbstractC22972b.f68189c);
        if (savedInstanceState == null) {
            this.navigator.m49606G();
        }
    }

    @Override // com.aliexpress.aer.core.analytics.AERAnalyticsActivity
    /* renamed from: p2, reason: from getter */
    public C4777h getAnalytics() {
        return this.analytics;
    }

    @Override // de.InterfaceC14019g
    /* renamed from: t2, reason: from getter and merged with bridge method [inline-methods] */
    public C14015c mo19491U0() {
        return this.navigator;
    }
}
