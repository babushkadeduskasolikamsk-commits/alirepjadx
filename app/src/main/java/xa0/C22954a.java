package xa0;

import com.taobao.tlog.adapter.AdapterForTLog;
import mtopsdk.common.log.LogAdapter;

/* renamed from: xa0.a */
/* loaded from: classes3.dex */
public class C22954a implements LogAdapter {
    @Override // mtopsdk.common.log.LogAdapter
    /* renamed from: a */
    public void mo61541a(int i11, String str, String str2, Throwable th2) {
        if (i11 == 1) {
            AdapterForTLog.logv(str, str2);
            return;
        }
        if (i11 == 2) {
            AdapterForTLog.logd(str, str2);
            return;
        }
        if (i11 == 4) {
            AdapterForTLog.logi(str, str2);
        } else if (i11 == 8) {
            AdapterForTLog.logw(str, str2, th2);
        } else {
            if (i11 != 16) {
                return;
            }
            m72773c(str, str2, th2);
        }
    }

    @Override // mtopsdk.common.log.LogAdapter
    /* renamed from: b */
    public void mo61542b(String str, String str2) {
        AdapterForTLog.traceLog(str, str2);
    }

    /* renamed from: c */
    public final void m72773c(String str, String str2, Throwable th2) {
        if (th2 == null) {
            AdapterForTLog.loge(str, str2);
        } else {
            AdapterForTLog.loge(str, str2, th2);
        }
    }

    @Override // mtopsdk.common.log.LogAdapter
    public String getLogLevel() {
        return AdapterForTLog.getLogLevel();
    }
}
