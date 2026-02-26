package com.bumptech.glide.load.resource.bitmap;

import android.graphics.ImageDecoder;
import com.bumptech.glide.load.engine.InterfaceC8365s;
import java.io.InputStream;
import p197ev.C14301e;
import p197ev.InterfaceC14302f;
import tv.AbstractC21935a;

/* renamed from: com.bumptech.glide.load.resource.bitmap.x */
/* loaded from: classes4.dex */
public final class C8421x implements InterfaceC14302f {

    /* renamed from: a */
    public final C8401e f25987a = new C8401e();

    @Override // p197ev.InterfaceC14302f
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC8365s mo31647b(InputStream inputStream, int i11, int i12, C14301e c14301e) {
        return this.f25987a.m31693c(ImageDecoder.createSource(AbstractC21935a.m70029b(inputStream)), i11, i12, c14301e);
    }

    @Override // p197ev.InterfaceC14302f
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo31646a(InputStream inputStream, C14301e c14301e) {
        return true;
    }
}
