package com.taobao.orange.sync;

import android.text.TextUtils;
import com.taobao.orange.GlobalOrange;
import com.taobao.orange.OConstant;
import com.taobao.orange.impl.HurlNetConnection;
import com.taobao.orange.impl.TBNetConnection;
import com.taobao.orange.inner.INetConnection;
import com.taobao.orange.util.MD5Util;
import com.taobao.orange.util.OLog;

/* loaded from: classes5.dex */
public abstract class BaseCdnRequest<T> extends BaseRequest<T> {
    private static final String TAG = "CdnRequest";
    private String mMD5;
    private String mUrl;

    public BaseCdnRequest(String str, String str2) {
        this.mUrl = str;
        this.mMD5 = str2;
    }

    public abstract T parseResContent(String str);

    @Override // com.taobao.orange.sync.BaseRequest
    public T syncRequest() {
        String response;
        if (OLog.isPrintLog(1)) {
            OLog.m46630d(TAG, "syncRequest start", "cdn url", this.mUrl);
        }
        try {
            INetConnection iNetConnectionNewInstance = GlobalOrange.netConnection.newInstance();
            int i11 = iNetConnectionNewInstance instanceof HurlNetConnection ? GlobalOrange.reqRetryNum : 1;
            int i12 = 0;
            while (true) {
                if (i12 >= i11) {
                    response = null;
                    break;
                }
                try {
                    iNetConnectionNewInstance.openConnection(this.mUrl);
                    iNetConnectionNewInstance.setMethod("GET");
                    if (iNetConnectionNewInstance instanceof TBNetConnection) {
                        iNetConnectionNewInstance.addHeader("f-refer", OConstant.ORANGE);
                    }
                    iNetConnectionNewInstance.connect();
                    int responseCode = iNetConnectionNewInstance.getResponseCode();
                    this.code = responseCode;
                    if (responseCode == 200) {
                        response = iNetConnectionNewInstance.getResponse();
                        iNetConnectionNewInstance.disconnect();
                        break;
                    }
                } finally {
                    try {
                        iNetConnectionNewInstance.disconnect();
                        i12++;
                    } catch (Throwable th2) {
                    }
                }
                iNetConnectionNewInstance.disconnect();
                i12++;
            }
            if (TextUtils.isEmpty(response)) {
                this.code = -2;
                this.message = "content is empty";
                OLog.m46632e(TAG, "syncRequest fail", "code", -2, "msg", this.message);
                return null;
            }
            if (!TextUtils.isEmpty(this.mMD5) && !this.mMD5.equals(MD5Util.md5(response))) {
                this.code = -3;
                this.message = "content is broken";
                OLog.m46632e(TAG, "syncRequest fail", "code", -3, "msg", this.message);
                return null;
            }
            try {
                return parseResContent(response);
            } catch (Throwable th3) {
                this.code = -4;
                this.message = th3.getMessage();
                OLog.m46631e(TAG, "syncRequest fail", th3, new Object[0]);
                return null;
            }
        } catch (Throwable th4) {
            OLog.m46631e(TAG, "syncRequest", th4, new Object[0]);
            this.message = th4.getMessage();
            return null;
        }
    }
}
