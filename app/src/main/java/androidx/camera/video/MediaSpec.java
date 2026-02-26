package androidx.camera.video;

import androidx.annotation.RestrictTo;
import androidx.camera.video.AbstractC1355y0;
import androidx.camera.video.C1242c;
import androidx.core.util.InterfaceC1607b;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes3.dex */
public abstract class MediaSpec {

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface OutputFormat {
    }

    /* renamed from: androidx.camera.video.MediaSpec$a */
    public static abstract class AbstractC1229a {
        /* renamed from: a */
        public abstract MediaSpec mo4833a();

        /* renamed from: b */
        public AbstractC1229a m4834b(InterfaceC1607b interfaceC1607b) {
            AbstractC1355y0.a aVarMo4973f = mo4835c().mo4973f();
            interfaceC1607b.accept(aVarMo4973f);
            mo4838f(aVarMo4973f.mo4974a());
            return this;
        }

        /* renamed from: c */
        public abstract AbstractC1355y0 mo4835c();

        /* renamed from: d */
        public abstract AbstractC1229a mo4836d(AudioSpec audioSpec);

        /* renamed from: e */
        public abstract AbstractC1229a mo4837e(int i11);

        /* renamed from: f */
        public abstract AbstractC1229a mo4838f(AbstractC1355y0 abstractC1355y0);
    }

    /* renamed from: a */
    public static AbstractC1229a m4826a() {
        return new C1242c.b().mo4837e(-1).mo4836d(AudioSpec.m4815a().mo4821a()).mo4838f(AbstractC1355y0.m5286a().mo4974a());
    }

    /* renamed from: e */
    public static int m4827e(int i11) {
        return i11 != 1 ? 0 : 1;
    }

    /* renamed from: f */
    public static String m4828f(int i11) {
        return i11 != 1 ? "video/avc" : "video/x-vnd.on2.vp8";
    }

    /* renamed from: b */
    public abstract AudioSpec mo4829b();

    /* renamed from: c */
    public abstract int mo4830c();

    /* renamed from: d */
    public abstract AbstractC1355y0 mo4831d();

    /* renamed from: g */
    public abstract AbstractC1229a mo4832g();
}
