package lt;

import android.app.Activity;
import android.content.Intent;
import com.aliexpress.module.share.service.IShareDispatcher;
import com.aliexpress.service.utils.AbstractC8190i;

/* renamed from: lt.b */
/* loaded from: classes4.dex */
public class C18982b implements IShareDispatcher {
    @Override // com.aliexpress.module.share.service.IShareDispatcher
    public void dispatch(Activity activity, Intent intent) {
        intent.addFlags(8388608);
        intent.addFlags(268435456);
        try {
            activity.startActivity(intent);
        } catch (Exception e11) {
            AbstractC8190i.m30866d("", e11, new Object[0]);
        }
    }
}
