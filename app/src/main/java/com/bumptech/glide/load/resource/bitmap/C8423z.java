package com.bumptech.glide.load.resource.bitmap;

import android.os.Build;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.engine.InterfaceC8365s;
import p197ev.C14301e;
import p197ev.InterfaceC14302f;

/* renamed from: com.bumptech.glide.load.resource.bitmap.z */
/* loaded from: classes.dex */
public final class C8423z implements InterfaceC14302f {

    /* renamed from: a */
    public final C8414q f25990a;

    public C8423z(C8414q c8414q) {
        this.f25990a = c8414q;
    }

    @Override // p197ev.InterfaceC14302f
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC8365s mo31647b(ParcelFileDescriptor parcelFileDescriptor, int i11, int i12, C14301e c14301e) {
        return this.f25990a.m31725d(parcelFileDescriptor, i11, i12, c14301e);
    }

    @Override // p197ev.InterfaceC14302f
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo31646a(ParcelFileDescriptor parcelFileDescriptor, C14301e c14301e) {
        return m31757e(parcelFileDescriptor) && this.f25990a.m31730o(parcelFileDescriptor);
    }

    /* renamed from: e */
    public final boolean m31757e(ParcelFileDescriptor parcelFileDescriptor) {
        String str = Build.MANUFACTURER;
        return !("HUAWEI".equalsIgnoreCase(str) || "HONOR".equalsIgnoreCase(str)) || parcelFileDescriptor.getStatSize() <= 536870912;
    }
}
