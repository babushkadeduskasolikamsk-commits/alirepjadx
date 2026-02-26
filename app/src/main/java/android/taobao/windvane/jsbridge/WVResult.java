package android.taobao.windvane.jsbridge;

import com.taobao.mtop.wvplugin.ANetBridge;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class WVResult {
    public static final String ERROR_EXECUTE = "HY_ERROR_EXECUTE";
    public static final String FAIL = "HY_FAILED";
    public static final String NO_CLASS = "HY_NO_CLASS";
    public static final String PARAM_ERR = "HY_PARAM_ERR";
    public static final String SUCCESS = "HY_SUCCESS";
    public static final WVResult RET_SUCCESS = new WVResult(SUCCESS);
    public static final WVResult RET_FAIL = new WVResult("HY_FAILED");
    public static final WVResult RET_PARAM_ERR = new WVResult("HY_PARAM_ERR");
    public static final String NO_METHOD = "HY_NO_HANDLER";
    public static final WVResult RET_NO_METHOD = new WVResult(NO_METHOD);
    public static final String NO_PERMISSION = "HY_NO_PERMISSION";
    public static final WVResult RET_NO_PERMISSION = new WVResult(NO_PERMISSION);
    public static final String CLOSED = "HY_CLOSED";
    public static final WVResult RET_CLOSED = new WVResult(CLOSED);
    private int success = 0;
    private JSONObject result = new JSONObject();

    public WVResult() {
    }

    public void addData(String str, String str2) throws JSONException {
        if (str == null || str2 == null) {
            return;
        }
        try {
            this.result.put(str, str2);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    public String get(String str, String str2) {
        try {
            JSONObject jSONObject = this.result;
            return jSONObject == null ? "HY_FAILED_NO_RESULT" : jSONObject.optString(str, str2);
        } catch (Throwable unused) {
            return "HY_FAILED_EXCEPTION";
        }
    }

    public void setData(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.result = jSONObject;
        }
    }

    public void setResult(String str) throws JSONException {
        try {
            this.result.put(ANetBridge.RESULT_KEY, str);
            this.success = SUCCESS.equals(str) ? 1 : -1;
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    public void setSuccess() {
        this.success = 1;
    }

    public String toJsonString() throws JSONException {
        try {
            int i11 = this.success;
            if (i11 == 1) {
                this.result.put(ANetBridge.RESULT_KEY, SUCCESS);
            } else if (i11 == 0) {
                this.result.put(ANetBridge.RESULT_KEY, "HY_FAILED");
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        return this.result.toString();
    }

    public void addData(String str, JSONObject jSONObject) throws JSONException {
        if (str == null || jSONObject == null) {
            return;
        }
        try {
            this.result.put(str, jSONObject);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    public WVResult(String str) throws JSONException {
        setResult(str);
    }

    public void addData(String str, JSONArray jSONArray) throws JSONException {
        if (str == null || jSONArray == null) {
            return;
        }
        try {
            this.result.put(str, jSONArray);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    public void addData(String str, Object obj) throws JSONException {
        if (str == null || obj == null) {
            return;
        }
        try {
            this.result.put(str, obj);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }
}
