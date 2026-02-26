package com.aliexpress.aer.core.mixer.experimental.view.functions;

import android.app.Activity;
import android.view.Window;
import android.view.WindowManager;
import androidx.view.AbstractC2150h;
import androidx.view.InterfaceC2152i;
import androidx.view.InterfaceC2178v;
import com.p125uc.webview.export.media.MessageID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m57990d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m57991d2 = {"Lcom/aliexpress/aer/core/mixer/experimental/view/functions/DisplayBrightnessChanger;", "Landroidx/lifecycle/i;", "", "percentBrightness", "Landroid/app/Activity;", "activity", "<init>", "(JLandroid/app/Activity;)V", "Landroidx/lifecycle/v;", "owner", "", "onResume", "(Landroidx/lifecycle/v;)V", MessageID.onPause, "a", "()V", "c", "Landroid/app/Activity;", "", "b", "F", "androidScreenBrightness", "core-mixer_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class DisplayBrightnessChanger implements InterfaceC2152i {

    /* renamed from: a, reason: from kotlin metadata */
    public final Activity activity;

    /* renamed from: b, reason: from kotlin metadata */
    public final float androidScreenBrightness;

    public DisplayBrightnessChanger(long j11, Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
        this.androidScreenBrightness = j11 / 100;
        m20859c();
    }

    /* renamed from: a */
    public final void m20858a() {
        Window window = this.activity.getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.screenBrightness = -1.0f;
            window.setAttributes(attributes);
        }
    }

    @Override // androidx.view.InterfaceC2152i
    /* renamed from: b */
    public /* synthetic */ void mo9208b(InterfaceC2178v interfaceC2178v) {
        AbstractC2150h.m10350a(this, interfaceC2178v);
    }

    /* renamed from: c */
    public final void m20859c() {
        if (this.activity.getWindow().getAttributes().screenBrightness == this.androidScreenBrightness) {
            return;
        }
        Window window = this.activity.getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.screenBrightness = this.androidScreenBrightness;
        window.setAttributes(attributes);
    }

    @Override // androidx.view.InterfaceC2152i
    public /* synthetic */ void onDestroy(InterfaceC2178v interfaceC2178v) {
        AbstractC2150h.m10351b(this, interfaceC2178v);
    }

    @Override // androidx.view.InterfaceC2152i
    public void onPause(InterfaceC2178v owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        m20858a();
    }

    @Override // androidx.view.InterfaceC2152i
    public void onResume(InterfaceC2178v owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        m20859c();
    }

    @Override // androidx.view.InterfaceC2152i
    public /* synthetic */ void onStart(InterfaceC2178v interfaceC2178v) {
        AbstractC2150h.m10354e(this, interfaceC2178v);
    }

    @Override // androidx.view.InterfaceC2152i
    public /* synthetic */ void onStop(InterfaceC2178v interfaceC2178v) {
        AbstractC2150h.m10355f(this, interfaceC2178v);
    }
}
