package androidx.camera.video;

import android.util.Range;
import androidx.camera.video.C1250g;
import java.util.Arrays;

/* renamed from: androidx.camera.video.y0 */
/* loaded from: classes3.dex */
public abstract class AbstractC1355y0 {

    /* renamed from: a */
    public static final Range f4624a = new Range(0, Integer.MAX_VALUE);

    /* renamed from: b */
    public static final Range f4625b = new Range(0, Integer.MAX_VALUE);

    /* renamed from: c */
    public static final C1330m f4626c;

    /* renamed from: androidx.camera.video.y0$a */
    public static abstract class a {
        /* renamed from: a */
        public abstract AbstractC1355y0 mo4974a();

        /* renamed from: b */
        public abstract a mo4975b(int i11);

        /* renamed from: c */
        public abstract a mo4976c(Range range);

        /* renamed from: d */
        public abstract a mo4977d(Range range);

        /* renamed from: e */
        public abstract a mo4978e(C1330m c1330m);
    }

    static {
        AbstractC1324j abstractC1324j = AbstractC1324j.f4541c;
        f4626c = C1330m.m5203c(Arrays.asList(abstractC1324j, AbstractC1324j.f4540b, AbstractC1324j.f4539a), AbstractC1254i.m4986a(abstractC1324j));
    }

    /* renamed from: a */
    public static a m5286a() {
        return new C1250g.b().mo4978e(f4626c).mo4977d(f4624a).mo4976c(f4625b).mo4975b(-1);
    }

    /* renamed from: b */
    public abstract int mo4969b();

    /* renamed from: c */
    public abstract Range mo4970c();

    /* renamed from: d */
    public abstract Range mo4971d();

    /* renamed from: e */
    public abstract C1330m mo4972e();

    /* renamed from: f */
    public abstract a mo4973f();
}
