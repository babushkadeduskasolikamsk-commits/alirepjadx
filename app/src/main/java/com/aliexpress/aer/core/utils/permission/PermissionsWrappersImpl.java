package com.aliexpress.aer.core.utils.permission;

import androidx.view.AbstractC2150h;
import androidx.view.InterfaceC2152i;
import androidx.view.InterfaceC2178v;
import androidx.view.result.AbstractC0467d;
import androidx.view.result.ActivityResultRegistry;
import androidx.view.result.InterfaceC0464a;
import com.aliexpress.aer.core.utils.permission.PermissionsWrappersImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ni.C19467b;
import ni.C19471f;
import ni.C19473h;

@Metadata(m57990d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0004\u0018\u0000 \u00142\u00020\u00012\u00020\u0002:\u0001\tJ\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\"\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0006\u0010\u000fR(\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00110\r0\f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0012\u0010\u000f¨\u0006\u0015"}, m57991d2 = {"Lcom/aliexpress/aer/core/utils/permission/PermissionsWrappersImpl;", "", "Landroidx/lifecycle/i;", "Landroidx/lifecycle/v;", "owner", "", "b", "(Landroidx/lifecycle/v;)V", "Landroidx/activity/result/ActivityResultRegistry;", "a", "Landroidx/activity/result/ActivityResultRegistry;", "registry", "Landroidx/activity/result/d;", "Lni/b;", "", "Landroidx/activity/result/d;", "permissionLauncher", "", "c", "multiplePermissionsLauncher", "d", "core-utils_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class PermissionsWrappersImpl implements InterfaceC2152i {

    /* renamed from: a, reason: from kotlin metadata */
    public final ActivityResultRegistry registry;

    /* renamed from: b, reason: from kotlin metadata */
    public AbstractC0467d permissionLauncher;

    /* renamed from: c, reason: from kotlin metadata */
    public AbstractC0467d multiplePermissionsLauncher;

    /* renamed from: d */
    public static final void m21568d(C19467b c19467b) {
        c19467b.m62407a();
    }

    /* renamed from: e */
    public static final void m21569e(C19467b c19467b) {
        c19467b.m62407a();
    }

    @Override // androidx.view.InterfaceC2152i
    /* renamed from: b */
    public void mo9208b(InterfaceC2178v owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.permissionLauncher = this.registry.m1238i("permissionLauncher", owner, new C19473h(), new InterfaceC0464a() { // from class: ni.c
            @Override // androidx.view.result.InterfaceC0464a
            /* renamed from: a */
            public final void mo1255a(Object obj) {
                PermissionsWrappersImpl.m21568d((C19467b) obj);
            }
        });
        this.multiplePermissionsLauncher = this.registry.m1238i("multiplePermissionsLauncher", owner, new C19471f(), new InterfaceC0464a() { // from class: ni.d
            @Override // androidx.view.result.InterfaceC0464a
            /* renamed from: a */
            public final void mo1255a(Object obj) {
                PermissionsWrappersImpl.m21569e((C19467b) obj);
            }
        });
    }

    @Override // androidx.view.InterfaceC2152i
    public /* synthetic */ void onDestroy(InterfaceC2178v interfaceC2178v) {
        AbstractC2150h.m10351b(this, interfaceC2178v);
    }

    @Override // androidx.view.InterfaceC2152i
    public /* synthetic */ void onPause(InterfaceC2178v interfaceC2178v) {
        AbstractC2150h.m10352c(this, interfaceC2178v);
    }

    @Override // androidx.view.InterfaceC2152i
    public /* synthetic */ void onResume(InterfaceC2178v interfaceC2178v) {
        AbstractC2150h.m10353d(this, interfaceC2178v);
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
