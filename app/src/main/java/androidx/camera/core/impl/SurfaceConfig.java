package androidx.camera.core.impl;

import android.util.Size;
import p405m1.AbstractC19013c;

/* loaded from: classes3.dex */
public abstract class SurfaceConfig {

    public enum ConfigSize {
        VGA(0),
        s720p(1),
        PREVIEW(2),
        s1440p(3),
        RECORD(4),
        MAXIMUM(5),
        ULTRA_MAXIMUM(6),
        NOT_SUPPORT(7);

        final int mId;

        ConfigSize(int i11) {
            this.mId = i11;
        }

        public int getId() {
            return this.mId;
        }
    }

    public enum ConfigType {
        PRIV,
        YUV,
        JPEG,
        JPEG_R,
        RAW
    }

    /* renamed from: a */
    public static SurfaceConfig m4028a(ConfigType configType, ConfigSize configSize) {
        return new C1051l(configType, configSize, 0L);
    }

    /* renamed from: b */
    public static SurfaceConfig m4029b(ConfigType configType, ConfigSize configSize, long j11) {
        return new C1051l(configType, configSize, j11);
    }

    /* renamed from: e */
    public static ConfigType m4030e(int i11) {
        return i11 == 35 ? ConfigType.YUV : i11 == 256 ? ConfigType.JPEG : i11 == 4101 ? ConfigType.JPEG_R : i11 == 32 ? ConfigType.RAW : ConfigType.PRIV;
    }

    /* renamed from: h */
    public static SurfaceConfig m4031h(int i11, int i12, Size size, AbstractC1078r2 abstractC1078r2) {
        ConfigType configTypeM4030e = m4030e(i12);
        ConfigSize configSize = ConfigSize.NOT_SUPPORT;
        int iM60979c = AbstractC19013c.m60979c(size);
        if (i11 == 1) {
            if (iM60979c <= AbstractC19013c.m60979c(abstractC1078r2.m4257i(i12))) {
                configSize = ConfigSize.s720p;
            } else if (iM60979c <= AbstractC19013c.m60979c(abstractC1078r2.m4256g(i12))) {
                configSize = ConfigSize.s1440p;
            }
        } else if (iM60979c <= AbstractC19013c.m60979c(abstractC1078r2.mo4198b())) {
            configSize = ConfigSize.VGA;
        } else if (iM60979c <= AbstractC19013c.m60979c(abstractC1078r2.mo4200e())) {
            configSize = ConfigSize.PREVIEW;
        } else if (iM60979c <= AbstractC19013c.m60979c(abstractC1078r2.mo4201f())) {
            configSize = ConfigSize.RECORD;
        } else if (iM60979c <= AbstractC19013c.m60979c(abstractC1078r2.m4255c(i12))) {
            configSize = ConfigSize.MAXIMUM;
        } else {
            Size sizeM4258k = abstractC1078r2.m4258k(i12);
            if (sizeM4258k != null && iM60979c <= AbstractC19013c.m60979c(sizeM4258k)) {
                configSize = ConfigSize.ULTRA_MAXIMUM;
            }
        }
        return m4028a(configTypeM4030e, configSize);
    }

    /* renamed from: c */
    public abstract ConfigSize mo4032c();

    /* renamed from: d */
    public abstract ConfigType mo4033d();

    /* renamed from: f */
    public abstract long mo4034f();

    /* renamed from: g */
    public final boolean m4035g(SurfaceConfig surfaceConfig) {
        return surfaceConfig.mo4032c().getId() <= mo4032c().getId() && surfaceConfig.mo4033d() == mo4033d();
    }
}
