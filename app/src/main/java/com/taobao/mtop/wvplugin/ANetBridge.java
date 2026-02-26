package com.taobao.mtop.wvplugin;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.text.TextUtils;
import anet.channel.request.ByteArrayEntry;
import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import java.util.Iterator;
import mtopsdk.common.util.TBSdkLog;
import nb0.C19419b;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p010a6.C0124e;
import p616t5.InterfaceC21758d;
import p616t5.InterfaceC21760f;
import p616t5.InterfaceC21762h;
import p616t5.InterfaceC21763i;
import p805z5.C23334a;
import ya0.AbstractC23171c;

/* loaded from: classes5.dex */
public class ANetBridge {
    private static final String DEFAULT_CHARSET = "UTF-8";
    private static final String ERR_BYTEARRAY_2_STRING = "ByteArray -> String Error";
    private static final String ERR_PARSE_PARAM = "parseParams error, param=";
    private static final String HTTP_STATUS = "status";
    private static final String HTTP_STATUS_CODE = "status_code";
    public static final String KEY_DATA = "data";
    public static final String KEY_HEADER = "header";
    public static final String KEY_METHOD = "method";
    public static final String KEY_URL = "url";
    public static final String METHOD_POST = "POST";
    public static final int MSG_ERR = -1;
    public static final int MSG_OK = 1;
    public static final String RESULT_CONTENT = "content";
    public static final String RESULT_KEY = "ret";
    private static final String TAG = "ANetBridge";
    private Context mContext = C19419b.m62237b().m62238a();
    private Handler mHandler = new Handler(Looper.getMainLooper()) { // from class: com.taobao.mtop.wvplugin.ANetBridge.1
        @Override // android.os.Handler
        public void handleMessage(Message message) throws JSONException {
            super.handleMessage(message);
            Bundle data = message.getData();
            WVResult wVResult = new WVResult();
            wVResult.addData(ANetBridge.HTTP_STATUS_CODE, String.valueOf(data.getInt(ANetBridge.HTTP_STATUS_CODE, 0)));
            String string = data.getString("status");
            if (TextUtils.isEmpty(string)) {
                wVResult.addData("status", string);
            }
            int i11 = message.what;
            if (i11 == -1) {
                wVResult.addData(ANetBridge.RESULT_KEY, new JSONArray().put("HY_FAILED"));
                ANetBridge.this.mJsContext.error(wVResult);
            } else if (i11 == 1) {
                wVResult.addData(ANetBridge.RESULT_KEY, new JSONArray().put(WVResult.SUCCESS));
                wVResult.addData("content", data.getString("content"));
                ANetBridge.this.mJsContext.success(wVResult);
            }
        }
    };
    private WVCallBackContext mJsContext;

    public class NetworkListener implements InterfaceC21758d, InterfaceC21760f {
        private ByteArrayOutputStream outStream;

        private NetworkListener() {
            this.outStream = new ByteArrayOutputStream();
        }

        @Override // p616t5.InterfaceC21760f
        public void onDataReceived(InterfaceC21763i interfaceC21763i, Object obj) {
            this.outStream.write(interfaceC21763i.mo14381a(), 0, interfaceC21763i.getSize());
        }

        @Override // p616t5.InterfaceC21758d
        public void onFinished(InterfaceC21762h interfaceC21762h, Object obj) {
            Message messageObtainMessage = ANetBridge.this.mHandler.obtainMessage();
            Bundle bundle = new Bundle();
            try {
                if (interfaceC21762h.mo14374a() > 0) {
                    messageObtainMessage.what = 1;
                    bundle.putString("content", new String(this.outStream.toByteArray(), "UTF-8"));
                } else {
                    messageObtainMessage.what = -1;
                }
            } catch (UnsupportedEncodingException unused) {
                TBSdkLog.m61546d(ANetBridge.TAG, ANetBridge.ERR_BYTEARRAY_2_STRING);
            }
            bundle.putInt(ANetBridge.HTTP_STATUS_CODE, interfaceC21762h.mo14374a());
            bundle.putString("status", interfaceC21762h.mo14377j());
            messageObtainMessage.setData(bundle);
            ANetBridge.this.mHandler.sendMessage(messageObtainMessage);
        }
    }

    private C0124e parseParams(String str) throws JSONException, UnsupportedEncodingException {
        byte[] bytes;
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("url");
            String string2 = jSONObject.getString("method");
            C0124e c0124e = new C0124e(string);
            c0124e.setMethod(string2);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(KEY_HEADER);
            if (jSONObjectOptJSONObject != null) {
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    String string3 = jSONObjectOptJSONObject.getString(next);
                    if (!TextUtils.isEmpty(next) && !TextUtils.isEmpty(string3)) {
                        c0124e.addHeader(next, string3);
                    }
                }
            }
            if ("POST".equals(string2)) {
                String string4 = jSONObject.getString("data");
                if (!AbstractC23171c.m73456c(string4)) {
                    try {
                        bytes = string4.getBytes("UTF-8");
                    } catch (UnsupportedEncodingException e11) {
                        e11.printStackTrace();
                        bytes = null;
                    }
                    if (bytes != null) {
                        c0124e.mo435o(new ByteArrayEntry(bytes));
                    }
                }
            }
            return c0124e;
        } catch (JSONException unused) {
            TBSdkLog.m61546d(TAG, ERR_PARSE_PARAM + str);
            return null;
        }
    }

    public void sendRequest(WVCallBackContext wVCallBackContext, String str) throws JSONException, UnsupportedEncodingException {
        if (TBSdkLog.m61553k()) {
            TBSdkLog.m61544b(TAG, "Send Params: " + str);
        }
        this.mJsContext = wVCallBackContext;
        C0124e params = parseParams(str);
        if (params == null) {
            this.mHandler.sendEmptyMessage(-1);
        }
        new C23334a(this.mContext).mo69597a(params, null, null, new NetworkListener());
    }
}
