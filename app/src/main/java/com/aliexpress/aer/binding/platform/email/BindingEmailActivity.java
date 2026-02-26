package com.aliexpress.aer.binding.platform.email;

import android.app.Activity;
import android.os.Bundle;
import com.aliexpress.aer.core.localization.LocaleActivity;
import com.aliexpress.service.nav.Nav;
import kotlin.Metadata;
import li.InterfaceC18927a;
import li.InterfaceC18928b;
import p040bl.InterfaceC3417f;
import p040bl.InterfaceC3418g;
import p430nd.InterfaceC19428a;
import p430nd.InterfaceC19429b;
import sd.C21510a;
import tk.AbstractC21887d;
import tk.AbstractC21888e;

@Metadata(m57990d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0019\u001a\u00020\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001f\u001a\u00020\u001a8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, m57991d2 = {"Lcom/aliexpress/aer/binding/platform/email/BindingEmailActivity;", "Lcom/aliexpress/aer/core/localization/LocaleActivity;", "Lli/b;", "Lli/a;", "Lbl/g;", "Lnd/b;", "<init>", "()V", "Lbl/f;", "q", "()Lbl/f;", "Lnd/a;", "X", "()Lnd/a;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", "Landroid/app/Activity;", "F", "Landroid/app/Activity;", "P1", "()Landroid/app/Activity;", "activity", "", "G", "I", "V0", "()I", "fragmentContainerId", "Lsd/a;", "H", "Lsd/a;", "navigator", "module-binding_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class BindingEmailActivity extends LocaleActivity implements InterfaceC18928b, InterfaceC18927a, InterfaceC3418g, InterfaceC19429b {

    /* renamed from: F, reason: from kotlin metadata */
    public final Activity activity;

    /* renamed from: G, reason: from kotlin metadata */
    public final int fragmentContainerId;

    /* renamed from: H, reason: from kotlin metadata */
    public final C21510a navigator;

    public BindingEmailActivity() {
        super(0, 1, null);
        this.activity = this;
        this.fragmentContainerId = AbstractC21887d.f65120q;
        this.navigator = new C21510a(this, this);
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

    @Override // p430nd.InterfaceC19429b
    /* renamed from: X */
    public InterfaceC19428a mo19380X() {
        return this.navigator;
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

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(AbstractC21888e.f65138i);
        if (savedInstanceState == null) {
            this.navigator.m69037d(getIntent().getStringExtra("presetEmail"));
        }
    }

    @Override // p040bl.InterfaceC3418g
    /* renamed from: q */
    public InterfaceC3417f mo15272q() {
        return this.navigator;
    }
}
