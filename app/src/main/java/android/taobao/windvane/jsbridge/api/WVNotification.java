package android.taobao.windvane.jsbridge.api;

import android.media.ToneGenerator;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import org.json.JSONException;
import org.json.JSONObject;
import p235g0.AbstractC14671l;

/* loaded from: classes.dex */
public class WVNotification extends WVApiPlugin {
    private static final String TAG = "WVNotification";

    /* renamed from: android.taobao.windvane.jsbridge.api.WVNotification$a */
    /* loaded from: classes3.dex */
    public class C0389a extends Thread {

        /* renamed from: a */
        public final /* synthetic */ int f1041a;

        public C0389a(int i11) {
            this.f1041a = i11;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws InterruptedException {
            ToneGenerator toneGenerator = new ToneGenerator(1, 100);
            for (int i11 = 0; i11 < this.f1041a; i11++) {
                toneGenerator.startTone(24);
                try {
                    Thread.sleep(500L);
                } catch (InterruptedException e11) {
                    e11.printStackTrace();
                }
            }
            toneGenerator.stopTone();
            toneGenerator.release();
        }
    }

    public final void beep(String str, WVCallBackContext wVCallBackContext) {
        try {
            new C0389a(Integer.parseInt(new JSONObject(str).optString("count"))).start();
            wVCallBackContext.success("{}");
        } catch (JSONException unused) {
            AbstractC14671l.m51722d("WVNotification", "openWindow: param parse to JSON error, param=" + str);
            wVCallBackContext.error("param error");
        }
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        if (!"beep".equals(str)) {
            return false;
        }
        beep(str2, wVCallBackContext);
        return true;
    }
}
