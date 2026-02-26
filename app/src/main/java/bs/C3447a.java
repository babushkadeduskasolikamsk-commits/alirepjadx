package bs;

import android.text.TextUtils;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.utils.AbstractC8190i;
import com.aliexpress.service.utils.AbstractC8192k;
import com.p129ut.mini.multiprocess.MultiUiProcessAdapter;
import com.taobao.android.launcher.common.api.runtime.ILaunchRuntime;

/* renamed from: bs.a */
/* loaded from: classes.dex */
public class C3447a extends MultiUiProcessAdapter {
    @Override // com.p129ut.mini.multiprocess.MultiUiProcessAdapter, com.p129ut.mini.module.process.AbsMultiProcessAdapter
    public boolean isUiSubProcess() {
        try {
            String strM30877d = AbstractC8192k.m30877d(AbstractC8160a.m30717b());
            if (!TextUtils.isEmpty(strM30877d)) {
                return strM30877d.contains(ILaunchRuntime.PROCESS_WINDMILL_SUFFIX);
            }
            AbstractC8190i.m30865c("AeMultiProcessAdapter", "processName is null", new Object[0]);
            return false;
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }
}
