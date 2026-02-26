package p309iv;

import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.os.Build;
import android.util.Log;
import android.util.Size;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.PreferredColorSpace;
import com.bumptech.glide.load.resource.bitmap.C8414q;
import com.bumptech.glide.load.resource.bitmap.C8419v;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import p197ev.C14300d;
import p197ev.C14301e;

/* renamed from: iv.c */
/* loaded from: classes4.dex */
public final class C16870c implements ImageDecoder.OnHeaderDecodedListener {

    /* renamed from: a */
    public final C8419v f49297a = C8419v.m31738b();

    /* renamed from: b */
    public final int f49298b;

    /* renamed from: c */
    public final int f49299c;

    /* renamed from: d */
    public final DecodeFormat f49300d;

    /* renamed from: e */
    public final DownsampleStrategy f49301e;

    /* renamed from: f */
    public final boolean f49302f;

    /* renamed from: g */
    public final PreferredColorSpace f49303g;

    /* renamed from: iv.c$a */
    public class a implements ImageDecoder.OnPartialImageListener {
        public a() {
        }

        @Override // android.graphics.ImageDecoder.OnPartialImageListener
        public boolean onPartialImage(ImageDecoder.DecodeException decodeException) {
            return false;
        }
    }

    public C16870c(int i11, int i12, C14301e c14301e) {
        this.f49298b = i11;
        this.f49299c = i12;
        this.f49300d = (DecodeFormat) c14301e.m50448b(C8414q.f25952f);
        this.f49301e = (DownsampleStrategy) c14301e.m50448b(DownsampleStrategy.f25903h);
        C14300d c14300d = C8414q.f25956j;
        this.f49302f = c14301e.m50448b(c14300d) != null && ((Boolean) c14301e.m50448b(c14300d)).booleanValue();
        this.f49303g = (PreferredColorSpace) c14301e.m50448b(C8414q.f25953g);
    }

    @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
    public void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
        if (this.f49297a.m31743f(this.f49298b, this.f49299c, this.f49302f, false)) {
            imageDecoder.setAllocator(3);
        } else {
            imageDecoder.setAllocator(1);
        }
        if (this.f49300d == DecodeFormat.PREFER_RGB_565) {
            imageDecoder.setMemorySizePolicy(0);
        }
        imageDecoder.setOnPartialImageListener(new a());
        Size size = imageInfo.getSize();
        int width = this.f49298b;
        if (width == Integer.MIN_VALUE) {
            width = size.getWidth();
        }
        int height = this.f49299c;
        if (height == Integer.MIN_VALUE) {
            height = size.getHeight();
        }
        float fMo31632b = this.f49301e.mo31632b(size.getWidth(), size.getHeight(), width, height);
        int iRound = Math.round(size.getWidth() * fMo31632b);
        int iRound2 = Math.round(fMo31632b * size.getHeight());
        if (Log.isLoggable("ImageDecoder", 2)) {
            size.getWidth();
            size.getHeight();
        }
        imageDecoder.setTargetSize(iRound, iRound2);
        PreferredColorSpace preferredColorSpace = this.f49303g;
        if (preferredColorSpace != null) {
            int i11 = Build.VERSION.SDK_INT;
            if (i11 >= 28) {
                imageDecoder.setTargetColorSpace(ColorSpace.get((preferredColorSpace == PreferredColorSpace.DISPLAY_P3 && imageInfo.getColorSpace() != null && imageInfo.getColorSpace().isWideGamut()) ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB));
            } else if (i11 >= 26) {
                imageDecoder.setTargetColorSpace(ColorSpace.get(ColorSpace.Named.SRGB));
            }
        }
    }
}
