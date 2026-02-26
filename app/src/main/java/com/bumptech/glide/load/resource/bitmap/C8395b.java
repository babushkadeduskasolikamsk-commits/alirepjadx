package com.bumptech.glide.load.resource.bitmap;

import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.engine.InterfaceC8365s;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8339d;
import java.io.File;
import p197ev.C14301e;
import p197ev.InterfaceC14303g;

/* renamed from: com.bumptech.glide.load.resource.bitmap.b */
/* loaded from: classes.dex */
public class C8395b implements InterfaceC14303g {

    /* renamed from: a */
    public final InterfaceC8339d f25926a;

    /* renamed from: b */
    public final InterfaceC14303g f25927b;

    public C8395b(InterfaceC8339d interfaceC8339d, InterfaceC14303g interfaceC14303g) {
        this.f25926a = interfaceC8339d;
        this.f25927b = interfaceC14303g;
    }

    @Override // p197ev.InterfaceC14303g
    /* renamed from: a */
    public EncodeStrategy mo31665a(C14301e c14301e) {
        return this.f25927b.mo31665a(c14301e);
    }

    @Override // p197ev.InterfaceC14297a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public boolean encode(InterfaceC8365s interfaceC8365s, File file, C14301e c14301e) {
        return this.f25927b.encode(new C8403f(((BitmapDrawable) interfaceC8365s.get()).getBitmap(), this.f25926a), file, c14301e);
    }
}
