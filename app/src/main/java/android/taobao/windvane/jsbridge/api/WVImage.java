package android.taobao.windvane.jsbridge.api;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;
import p235g0.AbstractC14666g;

/* loaded from: classes.dex */
public class WVImage extends WVApiPlugin {

    /* renamed from: android.taobao.windvane.jsbridge.api.WVImage$a */
    /* loaded from: classes3.dex */
    public class C0380a implements AbstractC14666g.c {

        /* renamed from: a */
        public final /* synthetic */ WVCallBackContext f1023a;

        public C0380a(WVCallBackContext wVCallBackContext) {
            this.f1023a = wVCallBackContext;
        }

        @Override // p235g0.AbstractC14666g.c
        /* renamed from: a */
        public void mo1074a() {
            this.f1023a.success();
        }

        @Override // p235g0.AbstractC14666g.c
        public void error(String str) throws JSONException {
            WVResult wVResult = new WVResult();
            wVResult.addData("msg", str);
            this.f1023a.error(wVResult);
        }
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) throws JSONException {
        if (!TextUtils.equals(str, "saveImage")) {
            return false;
        }
        try {
            String strOptString = new JSONObject(str2).optString("url", "");
            if (TextUtils.isEmpty(strOptString)) {
                return true;
            }
            AbstractC14666g.m51703g(this.mContext, strOptString, new C0380a(wVCallBackContext));
            return true;
        } catch (JSONException e11) {
            WVResult wVResult = new WVResult();
            wVResult.addData("msg", e11.getMessage());
            wVCallBackContext.error(wVResult);
            return true;
        }
    }
}
