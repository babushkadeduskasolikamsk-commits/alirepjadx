package com.bumptech.glide.load.resource.bitmap;

import android.content.res.Resources;
import com.bumptech.glide.load.engine.InterfaceC8365s;
import p197ev.C14301e;
import p197ev.InterfaceC14302f;
import tv.AbstractC21945k;

/* renamed from: com.bumptech.glide.load.resource.bitmap.a */
/* loaded from: classes.dex */
public class C8393a implements InterfaceC14302f {

    /* renamed from: a */
    public final InterfaceC14302f f25922a;

    /* renamed from: b */
    public final Resources f25923b;

    public C8393a(Resources resources, InterfaceC14302f interfaceC14302f) {
        this.f25923b = (Resources) AbstractC21945k.m70053d(resources);
        this.f25922a = (InterfaceC14302f) AbstractC21945k.m70053d(interfaceC14302f);
    }

    @Override // p197ev.InterfaceC14302f
    /* renamed from: a */
    public boolean mo31646a(Object obj, C14301e c14301e) {
        return this.f25922a.mo31646a(obj, c14301e);
    }

    @Override // p197ev.InterfaceC14302f
    /* renamed from: b */
    public InterfaceC8365s mo31647b(Object obj, int i11, int i12, C14301e c14301e) {
        return C8422y.m31753d(this.f25923b, this.f25922a.mo31647b(obj, i11, i12, c14301e));
    }
}
