package android.taobao.windvane.embed;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.p125uc.webview.export.extension.EmbedViewConfig;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class EmbedViewDemo extends BaseEmbedView {

    /* renamed from: tv */
    TextView f793tv;

    @Override // android.taobao.windvane.embed.BaseEmbedView, android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        if (str2 == null) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(str2);
            if ("setText".equals(str)) {
                TextView textView = this.f793tv;
                if (textView != null) {
                    textView.setText(jSONObject.getString("text"));
                    wVCallBackContext.success();
                }
                return true;
            }
            if ("setTextSize".equals(str)) {
                TextView textView2 = this.f793tv;
                if (textView2 != null) {
                    textView2.setTextSize(Float.valueOf(jSONObject.getString("size")).floatValue());
                    wVCallBackContext.success();
                }
                return true;
            }
            if ("setBackground".equals(str)) {
                TextView textView3 = this.f793tv;
                if (textView3 != null) {
                    textView3.setBackgroundColor(Color.parseColor(jSONObject.getString("color")));
                    wVCallBackContext.success();
                }
                return true;
            }
            if (!"setTextColor".equals(str)) {
                return false;
            }
            TextView textView4 = this.f793tv;
            if (textView4 != null) {
                textView4.setTextColor(Color.parseColor(jSONObject.getString("color")));
                wVCallBackContext.success();
            }
            return true;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return false;
        }
    }

    @Override // android.taobao.windvane.embed.BaseEmbedView
    public View generateView(Context context) {
        int i11;
        RelativeLayout relativeLayout = new RelativeLayout(context);
        relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
        EmbedViewConfig embedViewConfig = this.params;
        int i12 = embedViewConfig.mWidth;
        int i13 = embedViewConfig.mHeight;
        if (context instanceof Activity) {
            Display defaultDisplay = ((Activity) context).getWindowManager().getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getMetrics(displayMetrics);
            i11 = displayMetrics.widthPixels;
        } else {
            i11 = 0;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, (int) (i13 * (i11 / i12)));
        layoutParams.addRule(13);
        TextView textView = new TextView(context);
        this.f793tv = textView;
        textView.setBackgroundColor(-7829368);
        this.f793tv.setText("EmbedView DEMO");
        this.f793tv.setTextColor(-65536);
        this.f793tv.setTextSize(30.0f);
        this.f793tv.setGravity(17);
        relativeLayout.addView(this.f793tv, layoutParams);
        return relativeLayout;
    }

    @Override // android.taobao.windvane.embed.BaseEmbedView
    public String getViewType() {
        return "demo";
    }
}
