package com.taobao.orange.sync;

import android.text.TextUtils;
import com.taobao.orange.GlobalOrange;
import com.taobao.orange.OConstant;
import com.taobao.orange.impl.HmacSign;
import com.taobao.orange.impl.HurlNetConnection;
import com.taobao.orange.impl.TBGuardSign;
import com.taobao.orange.impl.TBNetConnection;
import com.taobao.orange.inner.INetConnection;
import com.taobao.orange.inner.ISign;
import com.taobao.orange.util.MD5Util;
import com.taobao.orange.util.OLog;
import com.taobao.orange.util.OrangeUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes5.dex */
public abstract class BaseAuthRequest<T> extends BaseRequest<T> {
    private static final String CURVER_SIGN = "1.0";
    private static final String REQUEST_APP_KEY = "o-app-key";
    private static final String REQUEST_APP_VERSION = "o-app-version";
    private static final String REQUEST_DEVICEID = "o-device-id";
    private static final String REQUEST_HOST = "host";
    private static final String REQUEST_NUMBER = "o-request-unique";
    private static final String REQUEST_SDK_VERSION = "o-sdk-version";
    private static final String REQUEST_SIGN_INFO = "o-sign";
    private static final String REQUEST_SIGN_VERSION = "o-sign-version";
    private static final String REQUEST_TIMESTAMP = "o-timestamp";
    private static final String REQUEST_USER_INFO = "o-user-info";
    private static final String RESPONSE_CODE = "o-code";
    private static final String RESPONSE_CODE_EXPIRED = "10002";
    private static final String RESPONSE_SERVER_TIMESTAMP = "o-server-timestamp";
    private static final String SIGN_SEPARETOR = "&";
    private static final String TAG = "AuthRequest";
    private long mCurTimestamp;
    private String mHost;
    private boolean mIsAckReq;
    private String mMD5;
    private String mReqNo;
    private String mReqType;
    private ISign mSign;

    public BaseAuthRequest(String str, boolean z11, String str2) {
        this.mMD5 = str;
        this.mIsAckReq = z11;
        this.mHost = z11 ? GlobalOrange.ackHost : GlobalOrange.dcHost;
        this.mReqType = str2;
        updateReqTimestamp();
        if (TextUtils.isEmpty(GlobalOrange.appSecret)) {
            this.mSign = new TBGuardSign();
        } else {
            this.mSign = new HmacSign();
        }
    }

    private void checkResposeHeads(Map<String, List<String>> map) {
        if (map == null || map.isEmpty() || !RESPONSE_CODE_EXPIRED.equals(OrangeUtils.getDecodeValue(map.get(RESPONSE_CODE).get(0)))) {
            return;
        }
        OLog.m46636w(TAG, "checkResposeHeads", "expired, correct timestamp");
        long j11 = OrangeUtils.parseLong(OrangeUtils.getDecodeValue(map.get(RESPONSE_SERVER_TIMESTAMP).get(0)));
        if (j11 != 0) {
            long j12 = this.mCurTimestamp;
            if (j12 != 0) {
                long j13 = j11 - j12;
                OLog.m46636w(TAG, "checkResposeHeads update global", "reqTimestampOffset(s)", Long.valueOf(j13), "server", Long.valueOf(j11), "client", Long.valueOf(this.mCurTimestamp));
                GlobalOrange.reqTimestampOffset = j13;
                updateReqTimestamp();
            }
        }
    }

    private void formatNetConnection(INetConnection iNetConnection, String str) throws Throwable {
        String encodeValue = OrangeUtils.getEncodeValue(GlobalOrange.appKey);
        String encodeValue2 = OrangeUtils.getEncodeValue(GlobalOrange.appVersion);
        String encodeValue3 = OrangeUtils.getEncodeValue(GlobalOrange.deviceId);
        String reqPostBody = getReqPostBody();
        String encodeValue4 = OrangeUtils.getEncodeValue(getSignInfoHeader(reqPostBody));
        if (TextUtils.isEmpty(encodeValue) || TextUtils.isEmpty(encodeValue3) || TextUtils.isEmpty(encodeValue2) || TextUtils.isEmpty(encodeValue4)) {
            OLog.m46632e(TAG, "getRequestImpl error", "signInfo", encodeValue4, "appKey", encodeValue, "appVersion", encodeValue2, "deviceId", encodeValue3);
            return;
        }
        iNetConnection.setParams(getReqParams());
        iNetConnection.openConnection(str);
        if (this.mIsAckReq) {
            iNetConnection.addHeader(REQUEST_NUMBER, OrangeUtils.getEncodeValue(this.mReqNo));
        }
        iNetConnection.addHeader(REQUEST_TIMESTAMP, OrangeUtils.getEncodeValue(String.valueOf(this.mCurTimestamp)));
        iNetConnection.addHeader(REQUEST_SIGN_VERSION, OrangeUtils.getEncodeValue("1.0"));
        iNetConnection.addHeader(REQUEST_SDK_VERSION, OrangeUtils.getEncodeValue("1.5.5"));
        iNetConnection.addHeader(REQUEST_APP_KEY, encodeValue);
        iNetConnection.addHeader(REQUEST_APP_VERSION, encodeValue2);
        iNetConnection.addHeader(REQUEST_DEVICEID, encodeValue3);
        iNetConnection.addHeader(REQUEST_SIGN_INFO, encodeValue4);
        if (iNetConnection instanceof TBNetConnection) {
            iNetConnection.addHeader("f-refer", OConstant.ORANGE);
        }
        String str2 = GlobalOrange.userId;
        if (!TextUtils.isEmpty(str2)) {
            iNetConnection.addHeader(REQUEST_USER_INFO, str2);
        }
        iNetConnection.addHeader("host", OrangeUtils.getEncodeValue(this.mHost));
        if (TextUtils.isEmpty(reqPostBody)) {
            iNetConnection.setMethod("GET");
        } else {
            iNetConnection.setMethod("POST");
            iNetConnection.setBody(reqPostBody.getBytes());
        }
        iNetConnection.connect();
    }

    private String formateReqUrl(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder(GlobalOrange.env == OConstant.ENV.ONLINE ? "https" : OConstant.HTTP);
        sb2.append("://");
        sb2.append(str);
        if (!TextUtils.isEmpty(str2)) {
            sb2.append(str2);
        }
        return sb2.toString();
    }

    private String getSignInfoHeader(String str) {
        StringBuilder sb2 = new StringBuilder(this.mReqType);
        sb2.append(SIGN_SEPARETOR);
        sb2.append(GlobalOrange.appKey);
        sb2.append(SIGN_SEPARETOR);
        sb2.append(GlobalOrange.appVersion);
        sb2.append(SIGN_SEPARETOR);
        sb2.append(GlobalOrange.deviceId);
        sb2.append(SIGN_SEPARETOR);
        sb2.append(this.mCurTimestamp);
        if (this.mIsAckReq) {
            sb2.append(SIGN_SEPARETOR);
            sb2.append(this.mReqNo);
            if (!TextUtils.isEmpty(str)) {
                sb2.append(SIGN_SEPARETOR);
                sb2.append(str);
            }
        }
        return this.mSign.sign(GlobalOrange.context, GlobalOrange.appKey, GlobalOrange.appSecret, sb2.toString(), GlobalOrange.authCode);
    }

    private void updateReqTimestamp() {
        this.mCurTimestamp = (System.currentTimeMillis() / 1000) + GlobalOrange.reqTimestampOffset;
        this.mReqNo = GlobalOrange.deviceId + "_" + this.mCurTimestamp;
    }

    public abstract Map<String, String> getReqParams();

    public abstract String getReqPostBody();

    public abstract T parseResContent(String str);

    @Override // com.taobao.orange.sync.BaseRequest
    public T syncRequest() {
        char c11;
        char c12;
        String response;
        int responseCode;
        int i11 = 3;
        if (OLog.isPrintLog(1)) {
            OLog.m46630d(TAG, "syncRequest start", "isAckReq", Boolean.valueOf(this.mIsAckReq), "reqType", this.mReqType);
        }
        if (TextUtils.isEmpty(GlobalOrange.deviceId)) {
            this.code = -6;
            this.message = "utdid is null";
            OLog.m46632e(TAG, "syncRequest fail", "code", -6, "message", this.message);
            return null;
        }
        try {
            INetConnection iNetConnectionNewInstance = GlobalOrange.netConnection.newInstance();
            if (iNetConnectionNewInstance instanceof HurlNetConnection) {
                List<String> listRandomListFromSet = OrangeUtils.randomListFromSet(this.mIsAckReq ? GlobalOrange.ackVips : GlobalOrange.dcVips);
                listRandomListFromSet.add(0, this.mHost);
                Iterator<String> it = listRandomListFromSet.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        c11 = 1;
                        response = null;
                        break;
                    }
                    c11 = 1;
                    try {
                        formatNetConnection(iNetConnectionNewInstance, formateReqUrl(it.next(), this.mReqType));
                        responseCode = iNetConnectionNewInstance.getResponseCode();
                        this.code = responseCode;
                    } finally {
                        try {
                            i11 = 3;
                        } finally {
                        }
                    }
                    if (responseCode == 200) {
                        checkResposeHeads(iNetConnectionNewInstance.getHeadFields());
                        response = iNetConnectionNewInstance.getResponse();
                        break;
                    }
                    iNetConnectionNewInstance.disconnect();
                    i11 = 3;
                }
                c12 = 3;
            } else {
                c11 = 1;
                c12 = 3;
                try {
                    formatNetConnection(iNetConnectionNewInstance, formateReqUrl(this.mHost, this.mReqType));
                    int responseCode2 = iNetConnectionNewInstance.getResponseCode();
                    this.code = responseCode2;
                    if (responseCode2 == 200) {
                        checkResposeHeads(iNetConnectionNewInstance.getHeadFields());
                        response = iNetConnectionNewInstance.getResponse();
                    } else {
                        response = null;
                    }
                } catch (Throwable th2) {
                    try {
                        if (OLog.isPrintLog(3)) {
                            OLog.m46635w(TAG, "syncRequest fail", th2, "host", this.mHost);
                        }
                        this.message = th2.getMessage();
                        iNetConnectionNewInstance.disconnect();
                        response = null;
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            }
            if (this.mIsAckReq) {
                return null;
            }
            if (TextUtils.isEmpty(response)) {
                this.code = -2;
                this.message = "content is empty";
                String str = this.message;
                Object[] objArr = new Object[4];
                objArr[0] = "code";
                objArr[c11] = -2;
                objArr[2] = "message";
                objArr[c12] = str;
                OLog.m46632e(TAG, "syncRequest fail", objArr);
                return null;
            }
            if (TextUtils.isEmpty(this.mMD5) || this.mMD5.equals(MD5Util.md5(response))) {
                try {
                    return parseResContent(response);
                } catch (Throwable th4) {
                    this.code = -4;
                    this.message = th4.getMessage();
                    OLog.m46631e(TAG, "syncRequest fail", th4, new Object[0]);
                    return null;
                }
            }
            this.code = -3;
            this.message = "content is broken";
            String str2 = this.message;
            Object[] objArr2 = new Object[4];
            objArr2[0] = "code";
            objArr2[c11] = -3;
            objArr2[2] = "message";
            objArr2[c12] = str2;
            OLog.m46632e(TAG, "syncRequest fail", objArr2);
            return null;
        } catch (Throwable th5) {
            OLog.m46631e(TAG, "syncRequest", th5, new Object[0]);
            this.message = th5.getMessage();
            return null;
        }
    }
}
