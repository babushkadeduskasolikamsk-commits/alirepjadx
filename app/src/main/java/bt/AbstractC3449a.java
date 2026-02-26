package bt;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.text.TextUtils;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.service.app.AbstractC8160a;

/* renamed from: bt.a */
/* loaded from: classes4.dex */
public abstract class AbstractC3449a {
    /* renamed from: a */
    public static void m15337a(String str, String str2, boolean z11) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            Context contextM30717b = AbstractC8160a.m30717b();
            ClipboardManager clipboardManager = (ClipboardManager) contextM30717b.getSystemService("clipboard");
            if (clipboardManager != null) {
                clipboardManager.setPrimaryClip(ClipData.newPlainText(null, str));
            }
            if (TextUtils.isEmpty(str2) || !z11) {
                return;
            }
            ToastUtil.m29423a(contextM30717b, str2, 0);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
