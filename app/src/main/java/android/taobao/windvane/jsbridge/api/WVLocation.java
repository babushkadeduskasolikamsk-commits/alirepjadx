package android.taobao.windvane.jsbridge.api;

import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.text.TextUtils;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.aliexpress.framework.pojo.MailingAddress;
import com.taobao.orange.OrangeConfig;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import p028b0.AbstractC3127a;
import p173e0.C14105c;
import p235g0.AbstractC14671l;

/* loaded from: classes.dex */
public class WVLocation extends WVApiPlugin implements LocationListener, Handler.Callback {
    private static final int GPS_TIMEOUT = 15000;
    private static final String ORANGE_GROUP = "windvane_common";
    private static final String PERMISSION_SWITCH = "locationPermissionSwitch";
    private static final String TAG = "WVLocation";
    private Handler mHandler;
    private int MIN_TIME = SnsAuthErrorInfo.FACEBOOK_AUTH_FAILED_GET_TOKEN_SUCCESS_LOGIN_RESULT_IS_NULL;
    private int MIN_DISTANCE = 30;
    private ArrayList<WVCallBackContext> mCallbacks = new ArrayList<>();
    private boolean getLocationSuccess = false;
    private boolean enableAddress = false;
    private LocationManager locationManager = null;

    /* renamed from: android.taobao.windvane.jsbridge.api.WVLocation$a */
    /* loaded from: classes3.dex */
    public class RunnableC0381a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ WVCallBackContext f1025a;

        public RunnableC0381a(WVCallBackContext wVCallBackContext) {
            this.f1025a = wVCallBackContext;
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            WVResult wVResult = new WVResult();
            wVResult.addData("msg", "no permission");
            this.f1025a.error(wVResult);
        }
    }

    /* renamed from: android.taobao.windvane.jsbridge.api.WVLocation$b */
    /* loaded from: classes3.dex */
    public class RunnableC0382b implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ WVCallBackContext f1027a;

        /* renamed from: b */
        public final /* synthetic */ String f1028b;

        public RunnableC0382b(WVCallBackContext wVCallBackContext, String str) {
            this.f1027a = wVCallBackContext;
            this.f1028b = str;
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            WVLocation.this.requestLocation(this.f1027a, this.f1028b);
        }
    }

    /* renamed from: android.taobao.windvane.jsbridge.api.WVLocation$c */
    /* loaded from: classes3.dex */
    public class RunnableC0383c implements Runnable {
        public RunnableC0383c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            WVLocation.this.mHandler.sendEmptyMessageDelayed(1, 15000L);
        }
    }

    /* renamed from: android.taobao.windvane.jsbridge.api.WVLocation$d */
    /* loaded from: classes3.dex */
    public class RunnableC0384d implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Location f1031a;

        public RunnableC0384d(Location location) {
            this.f1031a = location;
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException, IOException {
            WVResult wVResult = new WVResult();
            JSONObject jSONObject = new JSONObject();
            double longitude = this.f1031a.getLongitude();
            double latitude = this.f1031a.getLatitude();
            try {
                jSONObject.put("longitude", longitude);
                jSONObject.put("latitude", latitude);
                jSONObject.put("altitude", this.f1031a.getAltitude());
                jSONObject.put("accuracy", this.f1031a.getAccuracy());
                jSONObject.put("heading", this.f1031a.getBearing());
                jSONObject.put("speed", this.f1031a.getSpeed());
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
            wVResult.addData("coords", jSONObject);
            if (AbstractC14671l.m51726h()) {
                AbstractC14671l.m51719a("WVLocation", " getLocation success. latitude: " + latitude + "; longitude: " + longitude);
            }
            if (WVLocation.this.enableAddress) {
                Address address = WVLocation.this.getAddress(latitude, longitude);
                JSONObject jSONObject2 = new JSONObject();
                if (address != null) {
                    try {
                        jSONObject2.put("country", address.getCountryName());
                        jSONObject2.put(MailingAddress.NEED_UPDATE_PROVINCE, address.getAdminArea());
                        jSONObject2.put(MailingAddress.NEED_UPDATE_CITY, address.getLocality());
                        jSONObject2.put("cityCode", address.getPostalCode());
                        jSONObject2.put("area", address.getSubLocality());
                        jSONObject2.put("road", address.getThoroughfare());
                        StringBuilder sb2 = new StringBuilder();
                        for (int i11 = 1; i11 <= 2; i11++) {
                            if (!TextUtils.isEmpty(address.getAddressLine(i11))) {
                                sb2.append(address.getAddressLine(i11));
                            }
                        }
                        jSONObject2.put("addressLine", sb2.toString());
                        if (AbstractC14671l.m51726h()) {
                            AbstractC14671l.m51719a("WVLocation", " getAddress success. " + address.getAddressLine(0));
                        }
                    } catch (JSONException e12) {
                        e12.printStackTrace();
                    }
                } else if (AbstractC14671l.m51726h()) {
                    AbstractC14671l.m51739u("WVLocation", " getAddress fail. ");
                }
                wVResult.addData("address", jSONObject2);
            }
            try {
                Iterator it = WVLocation.this.mCallbacks.iterator();
                while (it.hasNext()) {
                    ((WVCallBackContext) it.next()).success(wVResult);
                }
                WVLocation.this.mCallbacks.clear();
                if (AbstractC14671l.m51726h()) {
                    AbstractC14671l.m51719a("WVLocation", "callback success. retString: " + wVResult.toJsonString());
                }
            } catch (Throwable unused) {
            }
        }
    }

    public WVLocation() {
        this.mHandler = null;
        this.mHandler = new Handler(Looper.getMainLooper(), this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Address getAddress(double d11, double d12) throws IOException {
        try {
            List<Address> fromLocation = new Geocoder(this.mContext).getFromLocation(d11, d12, 1);
            if (fromLocation == null || fromLocation.size() <= 0) {
                return null;
            }
            return fromLocation.get(0);
        } catch (Exception e11) {
            AbstractC14671l.m51722d("WVLocation", "getAddress: getFromLocation error. " + e11.getMessage());
            return null;
        }
    }

    private void registerLocation(boolean z11) {
        if (this.locationManager == null) {
            this.locationManager = (LocationManager) this.mContext.getSystemService("location");
        }
        try {
            this.getLocationSuccess = false;
            this.locationManager.requestLocationUpdates("network", this.MIN_TIME, this.MIN_DISTANCE, this);
            this.locationManager.requestLocationUpdates("gps", this.MIN_TIME, this.MIN_DISTANCE, this);
            if (AbstractC14671l.m51726h()) {
                AbstractC14671l.m51719a("WVLocation", " registerLocation start provider GPS and NETWORK");
            }
        } catch (Exception e11) {
            AbstractC14671l.m51722d("WVLocation", "registerLocation error: " + e11.getMessage());
        }
    }

    private void wrapResult(Location location) {
        ArrayList<WVCallBackContext> arrayList = this.mCallbacks;
        if (arrayList == null || arrayList.isEmpty()) {
            AbstractC14671l.m51719a("WVLocation", "GetLocation wrapResult callbackContext is null");
            return;
        }
        if (location != null) {
            AsyncTask.execute(new RunnableC0384d(location));
            return;
        }
        AbstractC14671l.m51739u("WVLocation", "getLocation: location is null");
        Iterator<WVCallBackContext> it = this.mCallbacks.iterator();
        while (it.hasNext()) {
            it.next().error(new WVResult());
        }
        this.mCallbacks.clear();
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        if (!"getLocation".equals(str)) {
            return false;
        }
        getLocation(wVCallBackContext, str2);
        return true;
    }

    public synchronized void getLocation(WVCallBackContext wVCallBackContext, String str) {
        try {
            String[] strArr = {"android.permission.ACCESS_FINE_LOCATION"};
            if ("0".equals(OrangeConfig.getInstance().getConfig(ORANGE_GROUP, PERMISSION_SWITCH, "1"))) {
                strArr = new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"};
            }
            AbstractC3127a.m14571b(this.mContext, strArr).m14582h(new RunnableC0382b(wVCallBackContext, str)).m14581g(new RunnableC0381a(wVCallBackContext)).m14578d();
        } catch (Exception unused) {
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 1) {
            return false;
        }
        LocationManager locationManager = this.locationManager;
        if (locationManager != null) {
            try {
                locationManager.removeUpdates(this);
                ArrayList<WVCallBackContext> arrayList = this.mCallbacks;
                if (arrayList != null && !arrayList.isEmpty()) {
                    if (!this.getLocationSuccess) {
                        Iterator<WVCallBackContext> it = this.mCallbacks.iterator();
                        while (it.hasNext()) {
                            it.next().error(new WVResult());
                        }
                        this.mCallbacks.clear();
                    }
                }
                AbstractC14671l.m51719a("WVLocation", "GetLocation wrapResult callbackContext is null");
                return false;
            } catch (Exception e11) {
                AbstractC14671l.m51722d("WVLocation", "GetLocation timeout" + e11.getMessage());
                Iterator<WVCallBackContext> it2 = this.mCallbacks.iterator();
                while (it2.hasNext()) {
                    it2.next().error(new WVResult());
                }
                this.mCallbacks.clear();
            }
        }
        return true;
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin, com.uc.webview.export.extension.IEmbedViewContainer.OnStateChangedListener
    public void onDestroy() {
        LocationManager locationManager = this.locationManager;
        if (locationManager != null) {
            if (!this.getLocationSuccess) {
                try {
                    locationManager.removeUpdates(this);
                } catch (Exception unused) {
                }
            }
            this.locationManager = null;
        }
        ArrayList<WVCallBackContext> arrayList = this.mCallbacks;
        if (arrayList != null) {
            arrayList.clear();
        }
    }

    @Override // android.location.LocationListener
    public void onLocationChanged(Location location) {
        if (AbstractC14671l.m51726h()) {
            AbstractC14671l.m51719a("WVLocation", " onLocationChanged. ");
        }
        if (this.locationManager == null) {
            return;
        }
        wrapResult(location);
        this.locationManager.removeUpdates(this);
        this.getLocationSuccess = true;
    }

    @Override // android.location.LocationListener
    public void onProviderDisabled(String str) {
        if (AbstractC14671l.m51726h()) {
            AbstractC14671l.m51719a("WVLocation", " onProviderDisabled. provider: " + str);
        }
    }

    @Override // android.location.LocationListener
    public void onProviderEnabled(String str) {
        if (AbstractC14671l.m51726h()) {
            AbstractC14671l.m51719a("WVLocation", " onProviderEnabled. provider: " + str);
        }
    }

    @Override // android.location.LocationListener
    public void onStatusChanged(String str, int i11, Bundle bundle) {
        if (AbstractC14671l.m51726h()) {
            AbstractC14671l.m51719a("WVLocation", " onStatusChanged. provider: " + str + ";status: " + i11);
        }
    }

    public void requestLocation(WVCallBackContext wVCallBackContext, String str) throws JSONException {
        boolean zOptBoolean;
        if (TextUtils.isEmpty(str)) {
            zOptBoolean = false;
        } else {
            try {
                JSONObject jSONObject = new JSONObject(str);
                zOptBoolean = jSONObject.optBoolean("enableHighAcuracy");
                this.enableAddress = jSONObject.optBoolean("address");
            } catch (JSONException unused) {
                AbstractC14671l.m51722d("WVLocation", "getLocation: param parse to JSON error, param=" + str);
                WVResult wVResult = new WVResult();
                wVResult.setResult("HY_PARAM_ERR");
                wVCallBackContext.error(wVResult);
                return;
            }
        }
        if (this.mCallbacks == null) {
            this.mCallbacks = new ArrayList<>();
        }
        this.mCallbacks.add(wVCallBackContext);
        registerLocation(zOptBoolean);
        C14105c.m49823d().m49824a(new RunnableC0383c());
    }
}
