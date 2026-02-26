package p735x7;

import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;

/* renamed from: x7.h */
/* loaded from: classes4.dex */
public class C22928h extends DownsampleStrategy {
    @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
    /* renamed from: a */
    public DownsampleStrategy.SampleSizeRounding mo31631a(int i11, int i12, int i13, int i14) {
        return Math.max(i12, i11) >= 16000 ? DownsampleStrategy.SampleSizeRounding.MEMORY : DownsampleStrategy.SampleSizeRounding.QUALITY;
    }

    @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
    /* renamed from: b */
    public float mo31632b(int i11, int i12, int i13, int i14) {
        if (Math.max(i11, i12) < 16000) {
            if (Math.min(i12 / i14, i11 / i13) == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(r4);
        }
        if (i14 > 16000) {
            i14 = 16000;
        }
        if (i13 > 16000) {
            i13 = 16000;
        }
        return Math.min((i14 * 1.0f) / i12, (i13 * 1.0f) / i11);
    }
}
