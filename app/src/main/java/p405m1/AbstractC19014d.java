package p405m1;

import android.util.Size;
import androidx.camera.core.impl.ImageOutputConfig;
import androidx.camera.core.impl.InterfaceC1010a3;
import androidx.camera.core.impl.utils.AbstractC1096c;

/* renamed from: m1.d */
/* loaded from: classes3.dex */
public abstract class AbstractC19014d {
    /* renamed from: a */
    public static void m60981a(InterfaceC1010a3.a aVar, int i11) {
        Size sizeMo3947J;
        ImageOutputConfig imageOutputConfig = (ImageOutputConfig) aVar.mo3566e();
        int iMo3944B = imageOutputConfig.mo3944B(-1);
        if (iMo3944B == -1 || iMo3944B != i11) {
            ((ImageOutputConfig.InterfaceC0996a) aVar).mo3563b(i11);
        }
        if (iMo3944B == -1 || i11 == -1 || iMo3944B == i11) {
            return;
        }
        if (Math.abs(AbstractC1096c.m4321b(i11) - AbstractC1096c.m4321b(iMo3944B)) % 180 != 90 || (sizeMo3947J = imageOutputConfig.mo3947J(null)) == null) {
            return;
        }
        ((ImageOutputConfig.InterfaceC0996a) aVar).mo3565d(new Size(sizeMo3947J.getHeight(), sizeMo3947J.getWidth()));
    }
}
