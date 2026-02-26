package com.aliexpress.aer.change.p068ui.changeEmail;

import android.app.Activity;
import android.os.Bundle;
import com.aliexpress.aer.core.analytics.AERAnalyticsActivity;
import com.aliexpress.aer.core.analytics.C4777h;
import com.aliexpress.service.nav.Nav;
import de.C14014b;
import de.InterfaceC14013a;
import de.InterfaceC14019g;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import li.InterfaceC18927a;
import li.InterfaceC18928b;
import p040bl.InterfaceC3417f;
import p040bl.InterfaceC3418g;
import p741xd.AbstractC22971a;
import p741xd.AbstractC22972b;

@Metadata(m57990d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0019\u001a\u00020\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\u000b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001a\u0010!\u001a\u00020\u001d8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010'\u001a\u00020\"8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&¨\u0006("}, m57991d2 = {"Lcom/aliexpress/aer/change/ui/changeEmail/ChangeEmailActivity;", "Lcom/aliexpress/aer/core/analytics/AERAnalyticsActivity;", "Lli/a;", "Lli/b;", "Lbl/g;", "Lde/g;", "<init>", "()V", "Lbl/f;", "q", "()Lbl/f;", "Lde/a;", "t2", "()Lde/a;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", "Lcom/aliexpress/aer/core/analytics/h;", "G", "Lcom/aliexpress/aer/core/analytics/h;", "p2", "()Lcom/aliexpress/aer/core/analytics/h;", "analytics", "H", "Lde/a;", "navigator", "", "I", "V0", "()I", "fragmentContainerId", "Landroid/app/Activity;", "J", "Landroid/app/Activity;", "P1", "()Landroid/app/Activity;", "activity", "module-change_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class ChangeEmailActivity extends AERAnalyticsActivity implements InterfaceC18927a, InterfaceC18928b, InterfaceC3418g, InterfaceC14019g {

    /* renamed from: G, reason: from kotlin metadata */
    public final C4777h analytics;

    /* renamed from: H, reason: from kotlin metadata */
    public InterfaceC14013a navigator;

    /* renamed from: I, reason: from kotlin metadata */
    public final int fragmentContainerId;

    /* renamed from: J, reason: from kotlin metadata */
    public final Activity activity;

    /* renamed from: com.aliexpress.aer.change.ui.changeEmail.ChangeEmailActivity$a */
    public static final class C4637a extends C4777h {

        /* renamed from: l */
        public boolean f16877l;

        public C4637a() {
            super("");
        }

        @Override // com.aliexpress.aer.core.analytics.C4777h
        /* renamed from: G */
        public void mo19494G(boolean z11) {
            this.f16877l = z11;
        }

        @Override // com.aliexpress.aer.core.analytics.C4777h
        /* renamed from: v */
        public boolean mo19495v() {
            return this.f16877l;
        }
    }

    public ChangeEmailActivity() {
        super(0, 1, null);
        this.analytics = new C4637a();
        this.fragmentContainerId = AbstractC22971a.f68174i;
        this.activity = this;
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
        setContentView(AbstractC22972b.f68187a);
        C14014b c14014b = new C14014b(this, this);
        this.navigator = c14014b;
        if (savedInstanceState == null) {
            c14014b.mo49597n();
        }
    }

    @Override // com.aliexpress.aer.core.analytics.AERAnalyticsActivity
    /* renamed from: p2, reason: from getter */
    public C4777h getAnalytics() {
        return this.analytics;
    }

    @Override // p040bl.InterfaceC3418g
    /* renamed from: q */
    public InterfaceC3417f mo15272q() {
        InterfaceC14013a interfaceC14013a = this.navigator;
        if (interfaceC14013a != null) {
            return interfaceC14013a;
        }
        Intrinsics.throwUninitializedPropertyAccessException("navigator");
        return null;
    }

    @Override // de.InterfaceC14019g
    /* renamed from: t2, reason: merged with bridge method [inline-methods] */
    public InterfaceC14013a mo19491U0() {
        InterfaceC14013a interfaceC14013a = this.navigator;
        if (interfaceC14013a != null) {
            return interfaceC14013a;
        }
        Intrinsics.throwUninitializedPropertyAccessException("navigator");
        return null;
    }
}
