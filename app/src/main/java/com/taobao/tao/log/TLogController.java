package com.taobao.tao.log;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import java.util.Map;
import p315j$.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public class TLogController implements ITLogController {
    private static final String TAG = "TLogController";
    private LogLevel logLevel;
    private Map<String, LogLevel> moduleFilter;

    public static class SingletonHolder {
        private static final TLogController INSTANCE = new TLogController();

        private SingletonHolder() {
        }
    }

    public static final TLogController getInstance() {
        return SingletonHolder.INSTANCE;
    }

    public void addModuleFilter(Map<String, LogLevel> map) {
        if (map == null || map.size() <= 0) {
            return;
        }
        for (String str : map.keySet()) {
            getInstance().addModuleFilter(str, map.get(str));
        }
    }

    @Override // com.taobao.tao.log.ITLogController
    public boolean checkLogLength(String str) {
        return false;
    }

    public void cleanModuleFilter() {
        this.moduleFilter.clear();
    }

    public void closeLog() {
        if (TLogInitializer.getInstance().getInitState() == 2 && TLogNative.isSoOpen()) {
            try {
                TLogNative.setLogLevel(LogLevel.L.getIndex());
                TLogNative.appenderClose();
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }

    @Override // com.taobao.tao.log.ITLogController
    public String compress(String str) {
        return null;
    }

    @Override // com.taobao.tao.log.ITLogController
    public void destroyLog(boolean z11) {
    }

    @Override // com.taobao.tao.log.ITLogController
    public byte[] ecrypted(byte[] bArr, int i11, int i12) {
        return new byte[0];
    }

    @Override // com.taobao.tao.log.ITLogController
    public LogLevel getLogLevel(String str) {
        return TextUtils.isEmpty(str) ? this.logLevel : this.moduleFilter.get(str) == null ? this.logLevel : this.moduleFilter.get(str);
    }

    @Override // com.taobao.tao.log.ITLogController
    public boolean isFilter(LogLevel logLevel, String str) {
        LogLevel logLevel2 = this.logLevel;
        if (logLevel2 != null && logLevel != null && str != null) {
            if (logLevel2.getIndex() <= logLevel.getIndex()) {
                return true;
            }
            int iIndexOf = str.indexOf(".");
            if (iIndexOf >= 0 && iIndexOf < str.length()) {
                String strSubstring = str.substring(0, iIndexOf);
                if (!TextUtils.isEmpty(strSubstring) && this.moduleFilter.size() > 0 && this.moduleFilter.get(strSubstring) != null && this.moduleFilter.get(strSubstring).getIndex() <= logLevel.getIndex()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.taobao.tao.log.ITLogController
    public boolean isOpenLog() {
        return true;
    }

    @Override // com.taobao.tao.log.ITLogController
    public void openLog(boolean z11) {
    }

    public void resumeLog(Context context, LogLevel logLevel) {
        if (TLogInitializer.getInstance().getInitState() != 2) {
            return;
        }
        try {
            String str = context.getFilesDir().getAbsolutePath() + File.separator + TLogInitializer.DEFAULT_DIR;
            File file = TLogInitializer.getInstance().logDir;
            String appkey = TLogInitializer.getInstance().getAppkey();
            String nameprefix = TLogInitializer.getInstance().getNameprefix();
            long logMaxSize = TLogInitializer.getInstance().getLogMaxSize();
            Log.e(TAG, "resumeLog. logLevel:" + logLevel + " logDir:" + file.getAbsolutePath() + " namePrefix:" + nameprefix + " appKey:" + appkey + " cacheDir:" + str + " maxFileSize:" + logMaxSize);
            TLogNative.appenderOpen(logLevel.getIndex(), str, file.getAbsolutePath(), nameprefix, appkey, logMaxSize);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.taobao.tao.log.ITLogController
    @Deprecated
    public void setEndTime(long j11) {
    }

    public void setLogLevel(LogLevel logLevel) {
        this.logLevel = logLevel;
        if (TLogInitializer.getInstance().getInitState() == 2 && TLogNative.isSoOpen()) {
            try {
                TLogNative.setLogLevel(logLevel.getIndex());
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }

    @Override // com.taobao.tao.log.ITLogController
    public void setModuleFilter(Map<String, LogLevel> map) {
        addModuleFilter(map);
    }

    public void updateAsyncConfig() {
        if (this.moduleFilter == null || this.logLevel == null || !TLogNative.isSoOpen()) {
            return;
        }
        try {
            for (Map.Entry<String, LogLevel> entry : this.moduleFilter.entrySet()) {
                TLogNative.addModuleFilter(entry.getKey(), entry.getValue().getIndex());
            }
            TLogNative.setLogLevel(this.logLevel.getIndex());
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public void updateLogLevel(LogLevel logLevel) {
        this.logLevel = logLevel;
    }

    private TLogController() {
        this.logLevel = LogLevel.E;
        this.moduleFilter = new ConcurrentHashMap();
    }

    @Override // com.taobao.tao.log.ITLogController
    public byte[] ecrypted(byte[] bArr) {
        return new byte[0];
    }

    @Override // com.taobao.tao.log.ITLogController
    public void setLogLevel(String str) {
        updateLogLevel(TLogUtils.convertLogLevel(str));
    }

    public void addModuleFilter(String str, LogLevel logLevel) {
        if (str == null) {
            return;
        }
        this.moduleFilter.put(str, logLevel);
        if (TLogInitializer.getInstance().getInitState() == 2 && TLogNative.isSoOpen()) {
            try {
                TLogNative.addModuleFilter(str, logLevel.getIndex());
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }
}
