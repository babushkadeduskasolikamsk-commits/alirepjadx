package com.taobao.tlog.adapter;

import android.content.Context;
import com.aliexpress.module.share.service.ShareConstants;
import com.p125uc.webview.export.extension.UCCore;
import com.taobao.tao.log.TLogConstant;
import com.taobao.tao.log.TLogUtils;
import com.taobao.tao.log.collect.LogFileUploadManager;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes5.dex */
public class TLogFileUploader {
    private static boolean isValid = true;

    public static void uploadLogFile(Context context, Map<String, Object> map) {
        uploadLogFile(context, map, null);
    }

    public static void uploadLogFile(Context context, Map<String, Object> map, String str) {
        if (isValid) {
            if (map != null) {
                Object obj = map.get("type");
                if ((obj instanceof String) && UCCore.EVENT_EXCEPTION.equalsIgnoreCase((String) obj)) {
                    return;
                }
            }
            LogFileUploadManager instances = LogFileUploadManager.getInstances(context);
            if (str == null) {
                instances.addFiles(TLogUtils.getFilePath(TLogConstant.FILE_PREFIX, 1, null));
            } else {
                instances.addFiles(TLogUtils.getFilePath(str, 1, null));
            }
            instances.setType("client");
            instances.setExtData(map);
            HashMap map2 = new HashMap();
            map2.put("userId", ShareConstants.PARAMS_INVALID);
            map2.put("serviceId", "motu-remote");
            map2.put(TLogConstant.PERSIST_SERIAL_NUMBER, ShareConstants.PARAMS_INVALID);
            map2.put(TLogConstant.PERSIST_TASK_ID, ShareConstants.PARAMS_INVALID);
            instances.setReportParams(map2);
            instances.startUpload();
        }
    }
}
