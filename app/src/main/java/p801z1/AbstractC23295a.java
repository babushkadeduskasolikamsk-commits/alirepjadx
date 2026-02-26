package p801z1;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.util.LruCache;
import androidx.camera.video.internal.encoder.InterfaceC1291k;
import androidx.camera.video.internal.encoder.InvalidConfigException;
import java.io.IOException;

/* renamed from: z1.a */
/* loaded from: classes3.dex */
public abstract class AbstractC23295a {

    /* renamed from: a */
    public static final LruCache f69337a = new LruCache(10);

    /* renamed from: a */
    public static MediaCodec m73681a(InterfaceC1291k interfaceC1291k) {
        return m73682b(interfaceC1291k.mo5149b());
    }

    /* renamed from: b */
    public static MediaCodec m73682b(String str) throws InvalidConfigException {
        try {
            return MediaCodec.createEncoderByType(str);
        } catch (IOException | IllegalArgumentException e11) {
            throw new InvalidConfigException(e11);
        }
    }

    /* renamed from: c */
    public static MediaCodecInfo m73683c(InterfaceC1291k interfaceC1291k) throws Throwable {
        MediaCodecInfo mediaCodecInfo;
        MediaCodec mediaCodecM73682b;
        String strMo5149b = interfaceC1291k.mo5149b();
        LruCache lruCache = f69337a;
        synchronized (lruCache) {
            mediaCodecInfo = (MediaCodecInfo) lruCache.get(strMo5149b);
        }
        if (mediaCodecInfo != null) {
            return mediaCodecInfo;
        }
        try {
            mediaCodecM73682b = m73682b(strMo5149b);
        } catch (Throwable th2) {
            th = th2;
            mediaCodecM73682b = null;
        }
        try {
            MediaCodecInfo codecInfo = mediaCodecM73682b.getCodecInfo();
            synchronized (lruCache) {
                lruCache.put(strMo5149b, codecInfo);
            }
            mediaCodecM73682b.release();
            return codecInfo;
        } catch (Throwable th3) {
            th = th3;
            if (mediaCodecM73682b != null) {
                mediaCodecM73682b.release();
            }
            throw th;
        }
    }
}
