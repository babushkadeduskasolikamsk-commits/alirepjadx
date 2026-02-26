package com.alibaba.aliexpress.painter.image.plugin.glide;

import android.content.Context;
import com.bumptech.glide.C8300d;
import com.bumptech.glide.annotation.GlideModule;
import com.bumptech.glide.load.engine.bitmap_recycle.C8345j;
import com.bumptech.glide.request.C8448g;
import com.p125uc.webview.export.extension.UCCore;
import com.taobao.accs.utl.UtilityImpl;
import p249gv.C14968f;
import p249gv.C14969g;
import p474ov.AbstractC19976a;
import p533qv.AbstractC20535j;
import p670v7.C22424e;
import p771y6.AbstractC23146c;

@GlideModule
/* loaded from: classes.dex */
public class PainterGlideModule extends AbstractC19976a {

    /* renamed from: a */
    public final int f13928a = 104857600;

    @Override // p474ov.AbstractC19976a
    /* renamed from: b */
    public void mo17212b(Context context, C8300d c8300d) {
        int i11;
        c8300d.m31231d(new C8448g());
        AbstractC20535j.m65605o(AbstractC23146c.f68639a);
        if (C22424e.m71561n(context).m71591y()) {
            c8300d.m31233f(new C14969g(UtilityImpl.TNET_FILE_SIZE));
            c8300d.m31229b(new C8345j(UCCore.VERIFY_POLICY_WITH_SHA1));
            i11 = 8388608;
        } else {
            i11 = 104857600;
        }
        c8300d.m31232e(new C14968f(context, i11));
    }
}
