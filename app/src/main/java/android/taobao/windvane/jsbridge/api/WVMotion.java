package android.taobao.windvane.jsbridge.api;

import android.annotation.TargetApi;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Vibrator;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.taobao.windvane.jsbridge.api.ShakeListener;
import android.text.TextUtils;
import com.taobao.orange.OConstant;
import java.net.URLDecoder;
import org.json.JSONException;
import org.json.JSONObject;
import p028b0.AbstractC3127a;
import p235g0.AbstractC14671l;

/* loaded from: classes.dex */
public class WVMotion extends WVApiPlugin implements Handler.Callback {
    private static final int SHAKE_STOP = 1;
    private static final String TAG = "WVMotion";
    private BlowSensor blowSensor;
    private Vibrator vibrator;
    private ShakeListener mShakeListener = null;

    /* renamed from: sm */
    private SensorManager f1033sm = null;
    private long currentTime = 0;
    private long currentTime2 = 0;
    private long frequency = 0;
    private long frequency2 = 0;
    private WVCallBackContext mCallback = null;
    protected SensorEventListener mSensorListener = new C0387c();
    protected SensorEventListener mSensorListener2 = new C0388d();
    private Handler handler = new Handler(Looper.getMainLooper(), this);

    /* loaded from: classes3.dex */
    public class MyShakeListener implements ShakeListener.OnShakeListener {
        private long frequency;
        private long mLastUpdateTime = 0;
        private WVCallBackContext wvCallback;

        public MyShakeListener(WVCallBackContext wVCallBackContext, long j11) {
            this.wvCallback = wVCallBackContext;
            this.frequency = j11;
        }

        @Override // android.taobao.windvane.jsbridge.api.ShakeListener.OnShakeListener
        public void onShake() {
            if (((WVApiPlugin) WVMotion.this).isAlive) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - this.mLastUpdateTime < this.frequency) {
                    return;
                }
                WVResult wVResult = new WVResult();
                wVResult.setSuccess();
                WVCallBackContext wVCallBackContext = this.wvCallback;
                if (wVCallBackContext != null) {
                    wVCallBackContext.fireEvent("motion.shake", wVResult.toJsonString());
                }
                this.mLastUpdateTime = jCurrentTimeMillis;
            }
        }
    }

    /* renamed from: android.taobao.windvane.jsbridge.api.WVMotion$a */
    /* loaded from: classes3.dex */
    public class RunnableC0385a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ WVCallBackContext f1034a;

        public RunnableC0385a(WVCallBackContext wVCallBackContext) {
            this.f1034a = wVCallBackContext;
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            WVResult wVResult = new WVResult();
            wVResult.addData("msg", "NO_PERMISSION");
            this.f1034a.error(wVResult);
        }
    }

    /* renamed from: android.taobao.windvane.jsbridge.api.WVMotion$b */
    /* loaded from: classes3.dex */
    public class RunnableC0386b implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ WVCallBackContext f1036a;

        /* renamed from: b */
        public final /* synthetic */ String f1037b;

        public RunnableC0386b(WVCallBackContext wVCallBackContext, String str) {
            this.f1036a = wVCallBackContext;
            this.f1037b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            WVMotion.this.listenBlow(this.f1036a, this.f1037b);
        }
    }

    /* renamed from: android.taobao.windvane.jsbridge.api.WVMotion$c */
    /* loaded from: classes3.dex */
    public class C0387c implements SensorEventListener {
        public C0387c() {
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i11) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            if (9 == sensorEvent.sensor.getType() && WVMotion.this.frequency <= System.currentTimeMillis() - WVMotion.this.currentTime) {
                float[] fArr = sensorEvent.values;
                String str = "{\"x\":\"" + ((-fArr[0]) / 10.0f) + "\",\"y\":\"" + ((-fArr[1]) / 10.0f) + "\",\"z\":\"" + ((-fArr[2]) / 10.0f) + "\"}";
                if (WVMotion.this.mCallback != null) {
                    WVMotion.this.mCallback.fireEvent("motion.gyro", str);
                } else {
                    WVMotion.this.stopListenGyro();
                }
                WVMotion.this.currentTime = System.currentTimeMillis();
            }
        }
    }

    /* renamed from: android.taobao.windvane.jsbridge.api.WVMotion$d */
    /* loaded from: classes3.dex */
    public class C0388d implements SensorEventListener {
        public C0388d() {
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i11) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            if (4 == sensorEvent.sensor.getType() && WVMotion.this.frequency2 <= System.currentTimeMillis() - WVMotion.this.currentTime2) {
                float[] fArr = sensorEvent.values;
                String str = "{\"alpha\":\"" + fArr[0] + "\",\"beta\":\"" + fArr[1] + "\",\"gama\":\"" + fArr[2] + "\"}";
                if (WVMotion.this.mCallback != null) {
                    WVMotion.this.mCallback.fireEvent("WV.Event.Motion.RotationRate", str);
                } else {
                    WVMotion.this.stopListenRota();
                }
                WVMotion.this.currentTime2 = System.currentTimeMillis();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopListenGyro() {
        SensorManager sensorManager = this.f1033sm;
        if (sensorManager != null) {
            SensorEventListener sensorEventListener = this.mSensorListener;
            if (sensorEventListener != null) {
                sensorManager.unregisterListener(sensorEventListener);
            }
            this.f1033sm = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopListenRota() {
        SensorManager sensorManager = this.f1033sm;
        if (sensorManager != null) {
            SensorEventListener sensorEventListener = this.mSensorListener2;
            if (sensorEventListener != null) {
                sensorManager.unregisterListener(sensorEventListener);
            }
            this.f1033sm = null;
        }
    }

    private void stopShake() {
        ShakeListener shakeListener = this.mShakeListener;
        if (shakeListener != null) {
            shakeListener.stop();
            this.mShakeListener = null;
        }
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        if ("listeningShake".equals(str)) {
            listeningShake(wVCallBackContext, str2);
            return true;
        }
        if ("vibrate".equals(str)) {
            vibrate(wVCallBackContext, str2);
            return true;
        }
        if ("listenBlow".equals(str)) {
            try {
                AbstractC3127a.m14571b(this.mContext, new String[]{"android.permission.RECORD_AUDIO"}).m14582h(new RunnableC0386b(wVCallBackContext, str2)).m14581g(new RunnableC0385a(wVCallBackContext)).m14578d();
                return true;
            } catch (Exception unused) {
                return true;
            }
        }
        if ("stopListenBlow".equals(str)) {
            stopListenBlow(wVCallBackContext, str2);
            return true;
        }
        if ("listenGyro".equals(str)) {
            listenGyro(wVCallBackContext, str2);
            return true;
        }
        if (!"listenRotationRate".equals(str)) {
            return false;
        }
        listenRotationRate(wVCallBackContext, str2);
        return true;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) throws JSONException {
        int i11 = message.what;
        if (i11 == 1) {
            stopShake();
            Object obj = message.obj;
            if (obj instanceof WVCallBackContext) {
                ((WVCallBackContext) obj).success(new WVResult());
            }
            return true;
        }
        if (i11 != 4101) {
            if (i11 != 4102) {
                return false;
            }
            WVCallBackContext wVCallBackContext = this.mCallback;
            if (wVCallBackContext != null) {
                wVCallBackContext.error(new WVResult());
            }
            return true;
        }
        if (!this.isAlive) {
            return true;
        }
        WVResult wVResult = new WVResult();
        wVResult.setSuccess();
        wVResult.addData("pass", "1");
        WVCallBackContext wVCallBackContext2 = this.mCallback;
        if (wVCallBackContext2 != null) {
            wVCallBackContext2.fireEvent("motion.blow", wVResult.toJsonString());
        }
        return true;
    }

    public synchronized void listenBlow(WVCallBackContext wVCallBackContext, String str) {
        try {
            if (AbstractC14671l.m51726h()) {
                AbstractC14671l.m51719a("WVMotion", "listenBlow: start. " + str);
            }
            this.mCallback = wVCallBackContext;
            BlowSensor blowSensor = this.blowSensor;
            if (blowSensor != null) {
                blowSensor.stop();
            }
            BlowSensor blowSensor2 = new BlowSensor(this.handler);
            this.blowSensor = blowSensor2;
            blowSensor2.start();
            wVCallBackContext.success(new WVResult());
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void listenGyro(WVCallBackContext wVCallBackContext, String str) {
        try {
            if (AbstractC14671l.m51726h()) {
                AbstractC14671l.m51719a("WVMotion", "listenGyro:  " + str);
            }
            WVResult wVResult = new WVResult();
            try {
                JSONObject jSONObject = new JSONObject(str);
                this.frequency = jSONObject.optInt("frequency", 100);
                boolean zOptBoolean = jSONObject.optBoolean("on");
                this.mCallback = wVCallBackContext;
                if (this.f1033sm == null) {
                    this.f1033sm = (SensorManager) this.mContext.getSystemService("sensor");
                }
                if (zOptBoolean) {
                    SensorManager sensorManager = this.f1033sm;
                    sensorManager.registerListener(this.mSensorListener, sensorManager.getDefaultSensor(9), 3);
                    this.currentTime = System.currentTimeMillis();
                } else {
                    stopListenGyro();
                }
                wVCallBackContext.success(new WVResult());
            } catch (JSONException unused) {
                AbstractC14671l.m51722d("WVMotion", "vibrate: param parse to JSON error, param=" + str);
                wVResult.setResult("HY_PARAM_ERR");
                wVCallBackContext.error(wVResult);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void listenRotationRate(WVCallBackContext wVCallBackContext, String str) {
        try {
            if (AbstractC14671l.m51726h()) {
                AbstractC14671l.m51719a("WVMotion", "listenRotationRate:  " + str);
            }
            WVResult wVResult = new WVResult();
            try {
                JSONObject jSONObject = new JSONObject(str);
                this.frequency2 = jSONObject.optInt("frequency", 100);
                boolean zOptBoolean = jSONObject.optBoolean("on");
                this.mCallback = wVCallBackContext;
                if (this.f1033sm == null) {
                    this.f1033sm = (SensorManager) this.mContext.getSystemService("sensor");
                }
                if (zOptBoolean) {
                    SensorManager sensorManager = this.f1033sm;
                    sensorManager.registerListener(this.mSensorListener2, sensorManager.getDefaultSensor(4), 3);
                    this.currentTime = System.currentTimeMillis();
                } else {
                    stopListenRota();
                }
                wVCallBackContext.success(new WVResult());
            } catch (JSONException unused) {
                AbstractC14671l.m51722d("WVMotion", "vibrate: param parse to JSON error, param=" + str);
                wVResult.setResult("HY_PARAM_ERR");
                wVCallBackContext.error(wVResult);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void listeningShake(WVCallBackContext wVCallBackContext, String str) {
        boolean z11;
        long jOptLong;
        WVResult wVResult = new WVResult();
        boolean z12 = false;
        if (TextUtils.isEmpty(str)) {
            jOptLong = 500;
            z11 = false;
        } else {
            try {
                str = URLDecoder.decode(str, OConstant.UTF_8);
            } catch (Exception unused) {
                AbstractC14671l.m51722d("WVMotion", "listeningShake: param decode error, param=" + str);
                z12 = true;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                z11 = jSONObject.getBoolean("on");
                jOptLong = jSONObject.optLong("frequency");
            } catch (JSONException unused2) {
                AbstractC14671l.m51722d("WVMotion", "listeningShake: param parse to JSON error, param=" + str);
                wVResult.setResult("HY_PARAM_ERR");
                wVCallBackContext.error(wVResult);
                return;
            }
        }
        if (z12) {
            if (AbstractC14671l.m51726h()) {
                AbstractC14671l.m51739u("WVMotion", "listeningShake: isFail");
            }
            wVCallBackContext.error(wVResult);
            return;
        }
        if (z11) {
            AbstractC14671l.m51719a("WVMotion", "listeningShake: start ...");
            if (this.mShakeListener == null) {
                this.mShakeListener = new ShakeListener(this.mContext);
            }
            this.mShakeListener.setOnShakeListener(new MyShakeListener(wVCallBackContext, jOptLong));
            wVCallBackContext.success(wVResult);
        } else {
            AbstractC14671l.m51719a("WVMotion", "listeningShake: stop.");
            Message message = new Message();
            message.what = 1;
            message.obj = wVCallBackContext;
            Handler handler = this.handler;
            if (handler != null) {
                handler.sendMessage(message);
            }
        }
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin, com.uc.webview.export.extension.IEmbedViewContainer.OnStateChangedListener
    public void onDestroy() throws IllegalStateException {
        stopShake();
        stopListenGyro();
        stopListenRota();
        Vibrator vibrator = this.vibrator;
        if (vibrator != null) {
            vibrator.cancel();
            this.vibrator = null;
        }
        this.mCallback = null;
        BlowSensor blowSensor = this.blowSensor;
        if (blowSensor != null) {
            blowSensor.stop();
        }
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public void onPause() throws IllegalStateException {
        SensorEventListener sensorEventListener;
        SensorManager sensorManager = this.f1033sm;
        if (sensorManager != null && (sensorEventListener = this.mSensorListener) != null) {
            sensorManager.unregisterListener(sensorEventListener);
        }
        ShakeListener shakeListener = this.mShakeListener;
        if (shakeListener != null) {
            shakeListener.pause();
        }
        BlowSensor blowSensor = this.blowSensor;
        if (blowSensor != null) {
            blowSensor.stop();
        }
        super.onPause();
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    @TargetApi(9)
    public void onResume() throws IllegalStateException {
        SensorEventListener sensorEventListener;
        SensorManager sensorManager = this.f1033sm;
        if (sensorManager != null && (sensorEventListener = this.mSensorListener) != null) {
            sensorManager.registerListener(sensorEventListener, sensorManager.getDefaultSensor(9), 3);
        }
        ShakeListener shakeListener = this.mShakeListener;
        if (shakeListener != null) {
            shakeListener.resume();
        }
        BlowSensor blowSensor = this.blowSensor;
        if (blowSensor != null) {
            blowSensor.start();
        }
        super.onResume();
    }

    public synchronized void stopListenBlow(WVCallBackContext wVCallBackContext, String str) {
        try {
            if (AbstractC14671l.m51726h()) {
                AbstractC14671l.m51719a("WVMotion", "stopListenBlow: stopped. " + str);
            }
            BlowSensor blowSensor = this.blowSensor;
            if (blowSensor != null) {
                blowSensor.stop();
                this.blowSensor = null;
            }
            wVCallBackContext.success(new WVResult());
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void vibrate(WVCallBackContext wVCallBackContext, String str) {
        try {
            WVResult wVResult = new WVResult();
            try {
                int iOptInt = new JSONObject(str).optInt("duration", 350);
                int i11 = iOptInt >= 0 ? iOptInt : 350;
                if (this.vibrator == null) {
                    this.vibrator = (Vibrator) this.mContext.getSystemService("vibrator");
                }
                this.vibrator.vibrate(i11);
                AbstractC14671l.m51719a("WVMotion", "vibrate: start ...");
                wVCallBackContext.success(new WVResult());
            } catch (JSONException unused) {
                AbstractC14671l.m51722d("WVMotion", "vibrate: param parse to JSON error, param=" + str);
                wVResult.setResult("HY_PARAM_ERR");
                wVCallBackContext.error(wVResult);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
