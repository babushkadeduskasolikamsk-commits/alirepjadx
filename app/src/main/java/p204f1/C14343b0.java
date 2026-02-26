package p204f1;

import androidx.camera.core.AbstractC1203z0;
import androidx.camera.core.C1176q1;
import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.InterfaceC1197x0;
import androidx.camera.core.impl.utils.C1107f;
import p315j$.util.Objects;
import p420n1.AbstractC19334y;
import p420n1.InterfaceC19333x;

/* renamed from: f1.b0 */
/* loaded from: classes3.dex */
public class C14343b0 implements InterfaceC19333x {
    @Override // p420n1.InterfaceC19333x
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AbstractC19334y apply(AbstractC19334y abstractC19334y) {
        C1176q1 c1176q1 = new C1176q1(AbstractC1203z0.m4731a(abstractC19334y.mo61966h().getWidth(), abstractC19334y.mo61966h().getHeight(), 256, 2));
        InterfaceC1197x0 interfaceC1197x0M3661e = ImageProcessingUtil.m3661e(c1176q1, (byte[]) abstractC19334y.mo61961c());
        c1176q1.m4684j();
        Objects.requireNonNull(interfaceC1197x0M3661e);
        C1107f c1107fMo61962d = abstractC19334y.mo61962d();
        Objects.requireNonNull(c1107fMo61962d);
        return AbstractC19334y.m62053k(interfaceC1197x0M3661e, c1107fMo61962d, abstractC19334y.mo61960b(), abstractC19334y.mo61964f(), abstractC19334y.mo61965g(), abstractC19334y.mo61959a());
    }
}
