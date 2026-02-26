package com.aliexpress.aer.install.source.service;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import p300ij.InterfaceC15405b;

/* renamed from: com.aliexpress.aer.install.source.service.a */
/* loaded from: classes.dex */
public final class C5575a implements InterfaceC15405b {

    /* renamed from: a */
    public final Context f19029a;

    public C5575a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f19029a = context;
    }

    @Override // p300ij.InterfaceC15405b
    /* renamed from: a */
    public InstallSource mo22415a() {
        return InstallSource.INSTANCE.m22414b(this.f19029a.getPackageManager().getInstallerPackageName(this.f19029a.getPackageName()));
    }

    @Override // p300ij.InterfaceC15405b
    /* renamed from: b */
    public int mo22416b() {
        return this.f19029a.getPackageManager().getPackageInfo(this.f19029a.getPackageName(), 0).versionCode;
    }
}
