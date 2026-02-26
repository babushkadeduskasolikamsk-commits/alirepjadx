package androidx.camera.core.resolutionselector;

import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes3.dex */
public final class AspectRatioStrategy {

    /* renamed from: c */
    public static final AspectRatioStrategy f4080c = new AspectRatioStrategy(0, 1);

    /* renamed from: d */
    public static final AspectRatioStrategy f4081d = new AspectRatioStrategy(1, 1);

    /* renamed from: a */
    public final int f4082a;

    /* renamed from: b */
    public final int f4083b;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface AspectRatioFallbackRule {
    }

    public AspectRatioStrategy(int i11, int i12) {
        this.f4082a = i11;
        this.f4083b = i12;
    }

    /* renamed from: a */
    public int m4690a() {
        return this.f4083b;
    }

    /* renamed from: b */
    public int m4691b() {
        return this.f4082a;
    }
}
