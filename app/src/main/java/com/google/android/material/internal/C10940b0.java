package com.google.android.material.internal;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewOverlay;

/* renamed from: com.google.android.material.internal.b0 */
/* loaded from: classes5.dex */
public class C10940b0 implements InterfaceC10942c0 {

    /* renamed from: a */
    public final ViewOverlay f33739a;

    public C10940b0(View view) {
        this.f33739a = view.getOverlay();
    }

    @Override // com.google.android.material.internal.InterfaceC10942c0
    /* renamed from: a */
    public void mo39102a(Drawable drawable) {
        this.f33739a.add(drawable);
    }

    @Override // com.google.android.material.internal.InterfaceC10942c0
    /* renamed from: b */
    public void mo39103b(Drawable drawable) {
        this.f33739a.remove(drawable);
    }
}
