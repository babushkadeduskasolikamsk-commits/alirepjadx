package w60;

import android.view.View;
import androidx.core.view.InterfaceC1706u;
import androidx.core.view.WindowInsetsCompat;
import kotlin.jvm.internal.Intrinsics;
import p598s2.C21374c;

/* renamed from: w60.a */
/* loaded from: classes4.dex */
public interface InterfaceC22683a extends InterfaceC1706u {

    /* renamed from: w60.a$a */
    public static final class a {
        /* renamed from: a */
        public static WindowInsetsCompat m72260a(InterfaceC22683a interfaceC22683a, View v11, WindowInsetsCompat insets) {
            Intrinsics.checkNotNullParameter(v11, "v");
            Intrinsics.checkNotNullParameter(insets, "insets");
            C21374c c21374cM7460f = insets.m7460f(WindowInsetsCompat.Type.m7483g());
            v11.setPadding(c21374cM7460f.f63316a, c21374cM7460f.f63317b, c21374cM7460f.f63318c, c21374cM7460f.f63319d);
            WindowInsetsCompat CONSUMED = WindowInsetsCompat.f6353b;
            Intrinsics.checkNotNullExpressionValue(CONSUMED, "CONSUMED");
            return CONSUMED;
        }
    }
}
