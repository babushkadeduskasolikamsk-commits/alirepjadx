package ru.aliexpress.buyer.core.activity;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import pd0.C20158g;
import pd0.InterfaceC20157f;
import pd0.InterfaceC20163l;

@Metadata(m57990d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\b\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB\u0013\b\u0017\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\tJ)\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0096\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0096\u0001¢\u0006\u0004\b\u0016\u0010\u0015R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m57991d2 = {"Lru/aliexpress/buyer/core/activity/CoreActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "Lpd0/f;", "", "contentLayoutId", "Lpd0/g;", "activityStarterImpl", "<init>", "(ILpd0/g;)V", "(I)V", "Landroid/content/Intent;", "intent", "requestCode", "Landroid/os/Bundle;", "options", "", "startActivityForResult", "(Landroid/content/Intent;ILandroid/os/Bundle;)V", "Lpd0/l;", "listener", "S", "(Lpd0/l;)V", "f0", "C", "Lpd0/g;", "activity_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes3.dex */
public class CoreActivity extends AppCompatActivity implements InterfaceC20157f {

    /* renamed from: C, reason: from kotlin metadata */
    public final C20158g activityStarterImpl;

    @JvmOverloads
    public CoreActivity() {
        this(0, 1, null);
    }

    @Override // pd0.InterfaceC20157f
    /* renamed from: S */
    public void mo29106S(InterfaceC20163l listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.activityStarterImpl.mo29106S(listener);
    }

    @Override // pd0.InterfaceC20157f
    /* renamed from: f0 */
    public void mo29114f0(InterfaceC20163l listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.activityStarterImpl.mo29114f0(listener);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public final void startActivityForResult(Intent intent, int requestCode, Bundle options) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        this.activityStarterImpl.m64608b(intent);
        super.startActivityForResult(intent, requestCode, options);
        this.activityStarterImpl.m64607a(intent);
    }

    public CoreActivity(int i11, C20158g c20158g) {
        super(i11);
        this.activityStarterImpl = c20158g;
    }

    public /* synthetic */ CoreActivity(int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 0 : i11);
    }

    public CoreActivity(int i11) {
        this(i11, new C20158g());
    }
}
