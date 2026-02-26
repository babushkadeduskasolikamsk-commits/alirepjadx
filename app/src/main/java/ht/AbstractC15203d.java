package ht;

import android.app.Activity;
import com.aliexpress.module.share.service.IShareCallback;
import com.aliexpress.module.share.service.ShareConstants;
import com.aliexpress.module.share.service.pojo.ShareParamsExternal;
import com.aliexpress.module.share.service.pojo.message.ShareMessage;
import java.util.List;

/* renamed from: ht.d */
/* loaded from: classes4.dex */
public abstract class AbstractC15203d {
    /* renamed from: a */
    public static boolean m53029a(Activity activity, ShareParamsExternal shareParamsExternal, IShareCallback iShareCallback) {
        if (activity != null && shareParamsExternal != null) {
            return false;
        }
        if (iShareCallback == null) {
            return true;
        }
        iShareCallback.onShareFailed(null, null, ShareConstants.PARAMS_INVALID, null);
        return true;
    }

    /* renamed from: b */
    public static boolean m53030b(Activity activity, ShareMessage shareMessage, IShareCallback iShareCallback) {
        if (activity != null && shareMessage != null && shareMessage.isParamsValid()) {
            return false;
        }
        if (iShareCallback == null) {
            return true;
        }
        iShareCallback.onShareFailed(null, shareMessage, ShareConstants.PARAMS_INVALID, null);
        return true;
    }

    /* renamed from: c */
    public static boolean m53031c(Activity activity, ShareMessage shareMessage, List list, IShareCallback iShareCallback) {
        if (activity != null && list != null && !list.isEmpty() && shareMessage != null && shareMessage.isParamsValid()) {
            return false;
        }
        if (iShareCallback == null) {
            return true;
        }
        iShareCallback.onShareFailed(null, shareMessage, ShareConstants.PARAMS_INVALID, null);
        return true;
    }
}
