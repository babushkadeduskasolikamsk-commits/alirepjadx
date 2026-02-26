package androidx.camera.core.resolutionselector;

import android.util.Size;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes3.dex */
public final class ResolutionStrategy {

    /* renamed from: c */
    public static final ResolutionStrategy f4092c = new ResolutionStrategy();

    /* renamed from: a */
    public Size f4093a;

    /* renamed from: b */
    public int f4094b;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface ResolutionFallbackRule {
    }

    public ResolutionStrategy() {
        this.f4093a = null;
        this.f4094b = 0;
    }

    /* renamed from: a */
    public Size m4702a() {
        return this.f4093a;
    }

    /* renamed from: b */
    public int m4703b() {
        return this.f4094b;
    }

    public ResolutionStrategy(Size size, int i11) {
        this.f4093a = size;
        this.f4094b = i11;
    }
}
