package androidx.camera.video;

import android.util.Size;
import androidx.camera.core.DynamicRange;
import java.util.ArrayList;
import java.util.List;
import p694w1.AbstractC22624f;

/* renamed from: androidx.camera.video.f0 */
/* loaded from: classes3.dex */
public interface InterfaceC1249f0 {

    /* renamed from: a */
    public static final InterfaceC1249f0 f4338a = new a();

    /* renamed from: androidx.camera.video.f0$a */
    public class a implements InterfaceC1249f0 {
        @Override // androidx.camera.video.InterfaceC1249f0
        /* renamed from: a */
        public /* synthetic */ AbstractC22624f mo4956a(Size size, DynamicRange dynamicRange) {
            return AbstractC1247e0.m4966a(this, size, dynamicRange);
        }

        @Override // androidx.camera.video.InterfaceC1249f0
        /* renamed from: b */
        public List mo4957b(DynamicRange dynamicRange) {
            return new ArrayList();
        }

        @Override // androidx.camera.video.InterfaceC1249f0
        /* renamed from: c */
        public /* synthetic */ AbstractC22624f mo4958c(AbstractC1324j abstractC1324j, DynamicRange dynamicRange) {
            return AbstractC1247e0.m4968c(this, abstractC1324j, dynamicRange);
        }

        @Override // androidx.camera.video.InterfaceC1249f0
        /* renamed from: d */
        public /* synthetic */ AbstractC1324j mo4959d(Size size, DynamicRange dynamicRange) {
            return AbstractC1247e0.m4967b(this, size, dynamicRange);
        }
    }

    /* renamed from: a */
    AbstractC22624f mo4956a(Size size, DynamicRange dynamicRange);

    /* renamed from: b */
    List mo4957b(DynamicRange dynamicRange);

    /* renamed from: c */
    AbstractC22624f mo4958c(AbstractC1324j abstractC1324j, DynamicRange dynamicRange);

    /* renamed from: d */
    AbstractC1324j mo4959d(Size size, DynamicRange dynamicRange);
}
