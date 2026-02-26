package androidx.camera.core.impl;

import android.util.Range;
import android.util.Size;
import androidx.camera.core.DynamicRange;
import androidx.camera.core.impl.AbstractC1070p2;
import java.util.List;

/* renamed from: androidx.camera.core.impl.a */
/* loaded from: classes3.dex */
public abstract class AbstractC1006a {
    /* renamed from: a */
    public static AbstractC1006a m4037a(SurfaceConfig surfaceConfig, int i11, Size size, DynamicRange dynamicRange, List list, Config config, Range range) {
        return new C1011b(surfaceConfig, i11, size, dynamicRange, list, config, range);
    }

    /* renamed from: b */
    public abstract List mo4038b();

    /* renamed from: c */
    public abstract DynamicRange mo4039c();

    /* renamed from: d */
    public abstract int mo4040d();

    /* renamed from: e */
    public abstract Config mo4041e();

    /* renamed from: f */
    public abstract Size mo4042f();

    /* renamed from: g */
    public abstract SurfaceConfig mo4043g();

    /* renamed from: h */
    public abstract Range mo4044h();

    /* renamed from: i */
    public AbstractC1070p2 m4045i(Config config) {
        AbstractC1070p2.a aVarMo4155d = AbstractC1070p2.m4234a(mo4042f()).mo4153b(mo4039c()).mo4155d(config);
        if (mo4044h() != null) {
            aVarMo4155d.mo4154c(mo4044h());
        }
        return aVarMo4155d.mo4152a();
    }
}
