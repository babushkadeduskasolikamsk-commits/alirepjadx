package p005a1;

import android.hardware.camera2.params.DynamicRangeProfiles;
import androidx.camera.core.DynamicRange;
import androidx.core.util.AbstractC1614i;
import java.util.Collections;
import java.util.Set;
import p005a1.C0046f;

/* renamed from: a1.h */
/* loaded from: classes3.dex */
public class C0048h implements C0046f.a {

    /* renamed from: a */
    public static final C0046f f70a = new C0046f(new C0048h());

    /* renamed from: b */
    public static final Set f71b = Collections.singleton(DynamicRange.f3305d);

    @Override // p005a1.C0046f.a
    /* renamed from: a */
    public DynamicRangeProfiles mo99a() {
        return null;
    }

    @Override // p005a1.C0046f.a
    /* renamed from: b */
    public Set mo100b() {
        return f71b;
    }

    @Override // p005a1.C0046f.a
    /* renamed from: c */
    public Set mo101c(DynamicRange dynamicRange) {
        AbstractC1614i.m7163b(DynamicRange.f3305d.equals(dynamicRange), "DynamicRange is not supported: " + dynamicRange);
        return f71b;
    }
}
