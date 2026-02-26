package mv;

import android.graphics.Bitmap;
import com.bumptech.glide.gifdecoder.GifDecoder;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8337b;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8339d;

/* renamed from: mv.b */
/* loaded from: classes.dex */
public final class C19243b implements GifDecoder.InterfaceC8304a {

    /* renamed from: a */
    public final InterfaceC8339d f56327a;

    /* renamed from: b */
    public final InterfaceC8337b f56328b;

    public C19243b(InterfaceC8339d interfaceC8339d, InterfaceC8337b interfaceC8337b) {
        this.f56327a = interfaceC8339d;
        this.f56328b = interfaceC8337b;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder.InterfaceC8304a
    /* renamed from: a */
    public void mo31256a(Bitmap bitmap) {
        this.f56327a.mo31455b(bitmap);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder.InterfaceC8304a
    /* renamed from: b */
    public byte[] mo31257b(int i11) {
        InterfaceC8337b interfaceC8337b = this.f56328b;
        return interfaceC8337b == null ? new byte[i11] : (byte[]) interfaceC8337b.mo31449b(i11, byte[].class);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder.InterfaceC8304a
    /* renamed from: c */
    public Bitmap mo31258c(int i11, int i12, Bitmap.Config config) {
        return this.f56327a.mo31457d(i11, i12, config);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder.InterfaceC8304a
    /* renamed from: d */
    public int[] mo31259d(int i11) {
        InterfaceC8337b interfaceC8337b = this.f56328b;
        return interfaceC8337b == null ? new int[i11] : (int[]) interfaceC8337b.mo31449b(i11, int[].class);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder.InterfaceC8304a
    /* renamed from: e */
    public void mo31260e(byte[] bArr) {
        InterfaceC8337b interfaceC8337b = this.f56328b;
        if (interfaceC8337b == null) {
            return;
        }
        interfaceC8337b.put(bArr);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder.InterfaceC8304a
    /* renamed from: f */
    public void mo31261f(int[] iArr) {
        InterfaceC8337b interfaceC8337b = this.f56328b;
        if (interfaceC8337b == null) {
            return;
        }
        interfaceC8337b.put(iArr);
    }
}
