package mv;

import com.bumptech.glide.gifdecoder.GifDecoder;
import com.bumptech.glide.load.engine.InterfaceC8365s;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8339d;
import com.bumptech.glide.load.resource.bitmap.C8403f;
import p197ev.C14301e;
import p197ev.InterfaceC14302f;

/* renamed from: mv.h */
/* loaded from: classes.dex */
public final class C19249h implements InterfaceC14302f {

    /* renamed from: a */
    public final InterfaceC8339d f56365a;

    public C19249h(InterfaceC8339d interfaceC8339d) {
        this.f56365a = interfaceC8339d;
    }

    @Override // p197ev.InterfaceC14302f
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC8365s mo31647b(GifDecoder gifDecoder, int i11, int i12, C14301e c14301e) {
        return C8403f.m31698d(gifDecoder.mo31247a(), this.f56365a);
    }

    @Override // p197ev.InterfaceC14302f
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo31646a(GifDecoder gifDecoder, C14301e c14301e) {
        return true;
    }
}
