package android.taobao.windvane.jsbridge.api;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.text.TextUtils;
import android.view.View;
import com.aliexpress.module.share.service.ShareConstants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p235g0.AbstractC14671l;
import p284i0.C15233a;

/* loaded from: classes.dex */
public class WVUIActionSheet extends WVApiPlugin {
    private static final String TAG = "WVUIActionSheet";
    private String _index;
    private C15233a mPopupWindowController;
    private WVCallBackContext mCallback = null;
    private View.OnClickListener popupClickListener = new ViewOnClickListenerC0393a();

    /* renamed from: android.taobao.windvane.jsbridge.api.WVUIActionSheet$a */
    /* loaded from: classes3.dex */
    public class ViewOnClickListenerC0393a implements View.OnClickListener {
        public ViewOnClickListenerC0393a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws JSONException {
            WVResult wVResult = new WVResult();
            wVResult.addData("type", (String) view.getTag());
            wVResult.addData("_index", WVUIActionSheet.this._index);
            if (AbstractC14671l.m51726h()) {
                AbstractC14671l.m51719a("WVUIActionSheet", "ActionSheet: click: 8.5.0");
            }
            WVUIActionSheet.this.mPopupWindowController.m53096f();
            wVResult.setSuccess();
            WVUIActionSheet.this.mCallback.success(wVResult);
            WVUIActionSheet.this.mCallback.fireEvent("wv.actionsheet", wVResult.toJsonString());
        }
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        if (!"show".equals(str)) {
            return false;
        }
        show(wVCallBackContext, str2);
        return true;
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin, com.uc.webview.export.extension.IEmbedViewContainer.OnStateChangedListener
    public void onDestroy() {
        this.mCallback = null;
    }

    public synchronized void show(WVCallBackContext wVCallBackContext, String str) {
        String[] strArr;
        String str2;
        String[] strArr2 = null;
        if (TextUtils.isEmpty(str)) {
            str2 = null;
            strArr = null;
        } else {
            try {
                JSONObject jSONObject = new JSONObject(str);
                String strOptString = jSONObject.optString(ShareConstants.SHARE_TITLE);
                this._index = jSONObject.optString("_index");
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("buttons");
                if (jSONArrayOptJSONArray != null) {
                    if (jSONArrayOptJSONArray.length() > 8) {
                        AbstractC14671l.m51739u("WVUIActionSheet", "WVUIDialog: ActionSheet is too long, limit 8");
                        WVResult wVResult = new WVResult();
                        wVResult.setResult("HY_PARAM_ERR");
                        wVResult.addData("msg", "ActionSheet is too long. limit 8");
                        wVCallBackContext.error(wVResult);
                        return;
                    }
                    strArr2 = new String[jSONArrayOptJSONArray.length()];
                    for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                        strArr2[i11] = jSONArrayOptJSONArray.optString(i11);
                    }
                }
                strArr = strArr2;
                str2 = strOptString;
            } catch (JSONException unused) {
                AbstractC14671l.m51722d("WVUIActionSheet", "WVUIDialog: param parse to JSON error, param=" + str);
                WVResult wVResult2 = new WVResult();
                wVResult2.setResult("HY_PARAM_ERR");
                wVCallBackContext.error(wVResult2);
                return;
            }
        }
        this.mCallback = wVCallBackContext;
        try {
            C15233a c15233a = new C15233a(this.mContext, this.mWebView.getView(), str2, strArr, this.popupClickListener);
            this.mPopupWindowController = c15233a;
            c15233a.m53099i();
            AbstractC14671l.m51719a("WVUIActionSheet", "ActionSheet: show");
        } catch (Exception e11) {
            AbstractC14671l.m51739u("WVUIActionSheet", e11.getMessage());
            WVResult wVResult3 = new WVResult();
            wVResult3.addData("errMsg", e11.getMessage());
            wVCallBackContext.error(wVResult3);
        }
    }
}
