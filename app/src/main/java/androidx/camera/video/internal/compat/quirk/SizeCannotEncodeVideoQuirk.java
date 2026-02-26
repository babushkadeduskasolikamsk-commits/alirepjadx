package androidx.camera.video.internal.compat.quirk;

import android.graphics.Rect;
import android.os.Build;
import android.util.Size;
import androidx.camera.core.impl.InterfaceC1018c2;
import androidx.camera.core.impl.utils.AbstractC1117p;
import androidx.camera.video.internal.encoder.InterfaceC1287i1;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes3.dex */
public class SizeCannotEncodeVideoQuirk implements InterfaceC1018c2 {
    /* renamed from: e */
    public static Set m5045e() {
        return m5046f() ? new HashSet(Collections.singletonList(new Size(720, 1280))) : Collections.EMPTY_SET;
    }

    /* renamed from: f */
    private static boolean m5046f() {
        return "motorola".equalsIgnoreCase(Build.BRAND) && "moto c".equalsIgnoreCase(Build.MODEL);
    }

    /* renamed from: h */
    public static boolean m5047h() {
        return m5046f();
    }

    /* renamed from: d */
    public Rect m5048d(Rect rect, int i11, InterfaceC1287i1 interfaceC1287i1) {
        Size sizeM4420p = AbstractC1117p.m4420p(AbstractC1117p.m4417m(rect), i11);
        if (!m5049g(sizeM4420p)) {
            return rect;
        }
        int iMo149c = interfaceC1287i1 != null ? interfaceC1287i1.mo149c() / 2 : 8;
        Rect rect2 = new Rect(rect);
        if (rect.width() == sizeM4420p.getHeight()) {
            rect2.left += iMo149c;
            rect2.right -= iMo149c;
            return rect2;
        }
        rect2.top += iMo149c;
        rect2.bottom -= iMo149c;
        return rect2;
    }

    /* renamed from: g */
    public boolean m5049g(Size size) {
        return m5045e().contains(size);
    }
}
