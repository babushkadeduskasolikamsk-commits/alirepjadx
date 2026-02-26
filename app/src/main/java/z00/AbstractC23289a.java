package z00;

import android.os.Build;
import com.p125uc.webview.export.extension.UCExtension;

/* renamed from: z00.a */
/* loaded from: classes5.dex */
public abstract class AbstractC23289a {

    /* renamed from: a */
    public static final int f69333a;

    static {
        f69333a = Build.VERSION.SDK_INT >= 31 ? UCExtension.EXTEND_INPUT_TYPE_IDCARD : 0;
    }
}
