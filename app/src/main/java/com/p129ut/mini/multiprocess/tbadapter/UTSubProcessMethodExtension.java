package com.p129ut.mini.multiprocess.tbadapter;

import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import com.p129ut.mini.UTAnalytics;
import com.p129ut.mini.UTHybridHelper;
import com.p129ut.mini.UTPageStatus;
import com.p129ut.mini.multiprocess.VirtualActivityMgr;
import com.p129ut.mini.multiprocess.model.VirtualActivity;
import com.p129ut.mini.multiprocess.tbadapter.IUTSubProcessProxy;
import com.taobao.process.interaction.annotation.ThreadType;
import com.taobao.process.interaction.utils.ProcessUtils;
import com.taobao.process.interaction.utils.executor.ExecutorType;
import java.util.Map;
import p326j9.AbstractC17461k;

/* loaded from: classes.dex */
public class UTSubProcessMethodExtension implements IUTSubProcessProxy.UTSubProcessMethod {
    private static final String TAG = "UTSubProcessMethodExtension";

    private boolean isMainProcess() {
        return ProcessUtils.isMainProcess();
    }

    @Override // com.ut.mini.multiprocess.tbadapter.IUTSubProcessProxy.UTSubProcessMethod
    @ThreadType(ExecutorType.UI)
    public void pageAppear(int i11, int i12, String str, boolean z11, Intent intent) {
        try {
            if (!isMainProcess()) {
                AbstractC17461k.m57063t(TAG, "pageAppear shouldn't be invoke in sub process");
                return;
            }
            AbstractC17461k.m57049f(TAG, "pageAppear pid", Integer.valueOf(i11), "pageObjectHashCode", Integer.valueOf(i12), "isDoNotSkipFlag", Boolean.valueOf(z11));
            VirtualActivity virtualActivity = VirtualActivityMgr.getVirtualActivity(i11, i12);
            virtualActivity.setIntent(intent);
            UTAnalytics.getInstance().getDefaultTracker().pageAppear(virtualActivity, str, z11);
        } catch (Exception unused) {
        }
    }

    @Override // com.ut.mini.multiprocess.tbadapter.IUTSubProcessProxy.UTSubProcessMethod
    @ThreadType(ExecutorType.UI)
    public void pageDisAppear(int i11, int i12) {
        try {
            if (!ProcessUtils.isMainProcess()) {
                AbstractC17461k.m57063t(TAG, "pageDisAppear shouldn't be invoke in sub process");
            } else {
                AbstractC17461k.m57049f(TAG, "pageDisAppear pid", Integer.valueOf(i11), "pageObjectHashCode", Integer.valueOf(i12));
                UTAnalytics.getInstance().getDefaultTracker().pageDisAppear(VirtualActivityMgr.getVirtualActivity(i11, i12));
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.ut.mini.multiprocess.tbadapter.IUTSubProcessProxy.UTSubProcessMethod
    @ThreadType(ExecutorType.NORMAL)
    public void sendNormal(Map<String, String> map) {
        try {
            if (ProcessUtils.isMainProcess()) {
                UTAnalytics.getInstance().getDefaultTracker().send(map);
            } else {
                AbstractC17461k.m57063t(TAG, "send shouldn't be invoke in sub process");
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.ut.mini.multiprocess.tbadapter.IUTSubProcessProxy.UTSubProcessMethod
    @ThreadType(ExecutorType.UI)
    public void sendUi(Map<String, String> map) {
        try {
            if (ProcessUtils.isMainProcess()) {
                UTAnalytics.getInstance().getDefaultTracker().send(map);
            } else {
                AbstractC17461k.m57063t(TAG, "send shouldn't be invoke in sub process");
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.ut.mini.multiprocess.tbadapter.IUTSubProcessProxy.UTSubProcessMethod
    @ThreadType(ExecutorType.UI)
    public void setH5Url(String str) {
        try {
            if (!ProcessUtils.isMainProcess()) {
                AbstractC17461k.m57063t(TAG, "skipPageBack shouldn't be invoke in sub process");
            } else {
                AbstractC17461k.m57049f(TAG, "setH5Url url", str);
                UTHybridHelper.getInstance().setH5Url(str);
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.ut.mini.multiprocess.tbadapter.IUTSubProcessProxy.UTSubProcessMethod
    @ThreadType(ExecutorType.UI)
    public void setPageStatusCode(int i11, int i12, int i13) {
        try {
            if (!ProcessUtils.isMainProcess()) {
                AbstractC17461k.m57063t(TAG, "setPageStatusCode shouldn't be invoke in sub process");
            } else {
                AbstractC17461k.m57049f(TAG, "setPageStatusCode pid", Integer.valueOf(i11), "pageObjectHashCode", Integer.valueOf(i12), "pageStatusCode", Integer.valueOf(i13));
                UTAnalytics.getInstance().getDefaultTracker().setPageStatusCode(VirtualActivityMgr.getVirtualActivity(i11, i12), i13);
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.ut.mini.multiprocess.tbadapter.IUTSubProcessProxy.UTSubProcessMethod
    @ThreadType(ExecutorType.UI)
    public void skipPage(int i11, int i12) {
        try {
            if (!isMainProcess()) {
                AbstractC17461k.m57063t(TAG, "skipPage shouldn't be invoke in sub process");
            } else {
                AbstractC17461k.m57049f(TAG, "skipPage pid", Integer.valueOf(i11), "pageObjectHashCode", Integer.valueOf(i12));
                UTAnalytics.getInstance().getDefaultTracker().skipPage(VirtualActivityMgr.getVirtualActivity(i11, i12));
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.ut.mini.multiprocess.tbadapter.IUTSubProcessProxy.UTSubProcessMethod
    @ThreadType(ExecutorType.UI)
    public void skipPageBack(int i11, int i12) {
        try {
            if (!ProcessUtils.isMainProcess()) {
                AbstractC17461k.m57063t(TAG, "skipPageBack shouldn't be invoke in sub process");
            } else {
                AbstractC17461k.m57049f(TAG, "skipPageBack pid", Integer.valueOf(i11), "pageObjectHashCode", Integer.valueOf(i12));
                UTAnalytics.getInstance().getDefaultTracker().skipPageBack(VirtualActivityMgr.getVirtualActivity(i11, i12));
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.ut.mini.multiprocess.tbadapter.IUTSubProcessProxy.UTSubProcessMethod
    public void toUT2Normal(Map<String, String> map) {
        try {
            if (!ProcessUtils.isMainProcess()) {
                AbstractC17461k.m57063t(TAG, "toUT2Normal shouldn't be invoke in sub process");
            } else {
                AbstractC17461k.m57049f(TAG, "toUT2Normal dataMap", map);
                UTHybridHelper.getInstance().h5UT2(map, null);
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.ut.mini.multiprocess.tbadapter.IUTSubProcessProxy.UTSubProcessMethod
    @ThreadType(ExecutorType.UI)
    public void toUT2Ui(int i11, int i12, Map<String, String> map) {
        try {
            if (!ProcessUtils.isMainProcess()) {
                AbstractC17461k.m57063t(TAG, "toUT2Ui shouldn't be invoke in sub process");
                return;
            }
            AbstractC17461k.m57049f(TAG, "toUT2Ui pid", Integer.valueOf(i11), "pageObjectHashCode", Integer.valueOf(i12), "dataMap", map);
            VirtualActivity virtualActivity = VirtualActivityMgr.getVirtualActivity(i11, i12);
            if (virtualActivity != null) {
                UTHybridHelper.getInstance().h5UT2(map, virtualActivity);
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.ut.mini.multiprocess.tbadapter.IUTSubProcessProxy.UTSubProcessMethod
    @ThreadType(ExecutorType.NORMAL)
    public void toUTNormal(Map<String, String> map) {
        try {
            if (!ProcessUtils.isMainProcess()) {
                AbstractC17461k.m57063t(TAG, "toUTNoraml shouldn't be invoke in sub process");
            } else {
                AbstractC17461k.m57049f(TAG, "toUTNoraml dataMap", map);
                UTHybridHelper.getInstance().h5UT(map, null);
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.ut.mini.multiprocess.tbadapter.IUTSubProcessProxy.UTSubProcessMethod
    @ThreadType(ExecutorType.UI)
    public void toUTUi(int i11, int i12, Map<String, String> map) {
        try {
            if (!ProcessUtils.isMainProcess()) {
                AbstractC17461k.m57063t(TAG, "toUTUi shouldn't be invoke in sub process");
                return;
            }
            AbstractC17461k.m57049f(TAG, "toUTUi pid", Integer.valueOf(i11), "pageObjectHashCode", Integer.valueOf(i12), "dataMap", map);
            VirtualActivity virtualActivity = VirtualActivityMgr.getVirtualActivity(i11, i12);
            if (virtualActivity != null) {
                UTHybridHelper.getInstance().h5UT(map, virtualActivity);
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.ut.mini.multiprocess.tbadapter.IUTSubProcessProxy.UTSubProcessMethod
    @ThreadType(ExecutorType.UI)
    public void updateNextPageProperties(Map<String, String> map) {
        try {
            if (!ProcessUtils.isMainProcess()) {
                AbstractC17461k.m57063t(TAG, "updateNextPageProperties shouldn't be invoke in sub process");
            } else {
                AbstractC17461k.m57049f(TAG, "updateNextPageProperties");
                UTAnalytics.getInstance().getDefaultTracker().updateNextPageProperties(map);
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.ut.mini.multiprocess.tbadapter.IUTSubProcessProxy.UTSubProcessMethod
    @ThreadType(ExecutorType.UI)
    public void updateNextPageUtparam(String str) {
        try {
            if (!ProcessUtils.isMainProcess()) {
                AbstractC17461k.m57063t(TAG, "updateNextPageUtparam shouldn't be invoke in sub process");
            } else {
                AbstractC17461k.m57049f(TAG, "updateNextPageUtparam pageUtparam", str);
                UTAnalytics.getInstance().getDefaultTracker().updateNextPageUtparam(str);
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.ut.mini.multiprocess.tbadapter.IUTSubProcessProxy.UTSubProcessMethod
    @ThreadType(ExecutorType.UI)
    public void updateNextPageUtparamCnt(String str) {
        try {
            if (!ProcessUtils.isMainProcess()) {
                AbstractC17461k.m57063t(TAG, "updateNextPageUtparamCnt shouldn't be invoke in sub process");
            } else {
                AbstractC17461k.m57049f(TAG, "updateNextPageUtparamCnt pageUtparamCnt", str);
                UTAnalytics.getInstance().getDefaultTracker().updateNextPageUtparamCnt(str);
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.ut.mini.multiprocess.tbadapter.IUTSubProcessProxy.UTSubProcessMethod
    @ThreadType(ExecutorType.UI)
    public void updatePageName(int i11, int i12, String str) {
        try {
            if (!ProcessUtils.isMainProcess()) {
                AbstractC17461k.m57063t(TAG, "updatePageName shouldn't be invoke in sub process");
            } else {
                AbstractC17461k.m57049f(TAG, "updatePageName pid", Integer.valueOf(i11), "pageObjectHashCode", Integer.valueOf(i12), DictionaryKeys.V2_PAGENAME, str);
                UTAnalytics.getInstance().getDefaultTracker().updatePageName(VirtualActivityMgr.getVirtualActivity(i11, i12), str);
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.ut.mini.multiprocess.tbadapter.IUTSubProcessProxy.UTSubProcessMethod
    @ThreadType(ExecutorType.UI)
    public void updatePageProperties(int i11, int i12, Map<String, String> map) {
        try {
            if (!ProcessUtils.isMainProcess()) {
                AbstractC17461k.m57063t(TAG, "updatePageProperties shouldn't be invoke in sub process");
            } else {
                AbstractC17461k.m57049f(TAG, "updatePageProperties pid", Integer.valueOf(i11), "pageObjectHashCode", Integer.valueOf(i12));
                UTAnalytics.getInstance().getDefaultTracker().updatePageProperties(VirtualActivityMgr.getVirtualActivity(i11, i12), map);
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.ut.mini.multiprocess.tbadapter.IUTSubProcessProxy.UTSubProcessMethod
    @ThreadType(ExecutorType.UI)
    public void updatePageStatus(int i11, int i12, int i13) {
        try {
            if (!ProcessUtils.isMainProcess()) {
                AbstractC17461k.m57063t(TAG, "updatePageStatus shouldn't be invoke in sub process");
                return;
            }
            AbstractC17461k.m57049f(TAG, "updatePageStatus pid", Integer.valueOf(i11), "pageObjectHashCode", Integer.valueOf(i12), "pageStatus", Integer.valueOf(i13));
            VirtualActivity virtualActivity = VirtualActivityMgr.getVirtualActivity(i11, i12);
            AbstractC17461k.m57049f(TAG, "updatePageStatus activity", virtualActivity, "pageStatus", Integer.valueOf(i13));
            if (i13 == 1) {
                UTAnalytics.getInstance().getDefaultTracker().updatePageStatus(virtualActivity, UTPageStatus.UT_H5_IN_WebView);
            } else {
                UTAnalytics.getInstance().getDefaultTracker().updatePageStatus(virtualActivity, null);
            }
        } catch (Exception e11) {
            AbstractC17461k.m57052i(TAG, e11.toString());
            e11.printStackTrace();
        }
    }

    @Override // com.ut.mini.multiprocess.tbadapter.IUTSubProcessProxy.UTSubProcessMethod
    @ThreadType(ExecutorType.UI)
    public void updatePageUrl(int i11, int i12, String str) {
        try {
            if (!ProcessUtils.isMainProcess()) {
                AbstractC17461k.m57063t(TAG, "updatePageUrl shouldn't be invoke in sub process");
                return;
            }
            AbstractC17461k.m57049f(TAG, "updatePageUrl pid", Integer.valueOf(i11), "pageObjectHashCode", Integer.valueOf(i12), "url", str);
            VirtualActivity virtualActivity = VirtualActivityMgr.getVirtualActivity(i11, i12);
            if (TextUtils.isEmpty(str)) {
                UTAnalytics.getInstance().getDefaultTracker().updatePageUrl(virtualActivity, null);
            } else {
                UTAnalytics.getInstance().getDefaultTracker().updatePageUrl(virtualActivity, Uri.parse(str));
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.ut.mini.multiprocess.tbadapter.IUTSubProcessProxy.UTSubProcessMethod
    @ThreadType(ExecutorType.UI)
    public void updatePageUtparam(int i11, int i12, String str) {
        try {
            if (!ProcessUtils.isMainProcess()) {
                AbstractC17461k.m57063t(TAG, "updatePageUtparam shouldn't be invoke in sub process");
            } else {
                AbstractC17461k.m57049f(TAG, "updatePageUtparam pid", Integer.valueOf(i11), "pageObjectHashCode", Integer.valueOf(i12), "pageUtparam", str);
                UTAnalytics.getInstance().getDefaultTracker().updatePageUtparam(VirtualActivityMgr.getVirtualActivity(i11, i12), str);
            }
        } catch (Exception unused) {
        }
    }
}
