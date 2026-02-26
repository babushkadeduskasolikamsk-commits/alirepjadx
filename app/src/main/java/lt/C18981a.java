package lt;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import com.aliexpress.module.share.service.IShareDispatcher;
import com.aliexpress.service.utils.AbstractC8194m;

/* renamed from: lt.a */
/* loaded from: classes4.dex */
public class C18981a implements IShareDispatcher {
    @Override // com.aliexpress.module.share.service.IShareDispatcher
    public void dispatch(Activity activity, Intent intent) {
        String stringExtra = intent.getStringExtra("android.intent.extra.TEXT");
        if (AbstractC8194m.m30885f(stringExtra)) {
            return;
        }
        ((ClipboardManager) activity.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(null, stringExtra));
    }
}
