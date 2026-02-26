package y00;

import android.os.Build;
import com.p125uc.webview.export.extension.UCExtension;

/* renamed from: y00.e */
/* loaded from: classes5.dex */
public abstract class AbstractC23092e {

    /* renamed from: a */
    public static final int f68470a;

    static {
        f68470a = Build.VERSION.SDK_INT >= 31 ? UCExtension.EXTEND_INPUT_TYPE_IDCARD : 0;
    }
}
