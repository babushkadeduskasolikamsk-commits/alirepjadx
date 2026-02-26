package com.alibaba.snsauth.user.google;

import a00.AbstractC0007a;
import a00.AbstractC0017f;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.AsyncTask;
import android.os.Looper;
import cc.AbstractC3653f;
import com.adjust.sdk.Constants;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.alibaba.snsauth.user.google.bean.GoogleUserInfo;
import com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin;
import com.google.android.gms.auth.GoogleAuthException;
import com.google.android.gms.auth.GooglePlayServicesAvailabilityException;
import com.google.android.gms.auth.UserRecoverableAuthException;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.p125uc.webview.export.extension.UCCore;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import org.json.JSONObject;
import p490pb.InterfaceC20126a;
import p501pz.AbstractC20303a;

/* loaded from: classes4.dex */
public class GoogleUserPlugin extends AbstractSnsUserPlugin {
    private static final String GET_GOOGLE_ACCOUNT_USER_INFO_URL = "https://www.googleapis.com/oauth2/v1/userinfo?access_token=";
    private static final int GOOGLE_DIALOG_THEME_DARK = 0;
    private static final int GOOLGE_DIALOG_THEME_LIGHT = 1;
    static final int REQUEST_CODE_PICK_ACCOUNT = 1000;
    static final int REQUEST_CODE_RECOVER_FROM_AUTH_ERROR = 1001;
    static final int REQUEST_CODE_RECOVER_FROM_PLAY_SERVICES_ERROR = 1002;
    private static final String SCOPE = "oauth2:https://www.googleapis.com/auth/userinfo.profile";
    private static final String TAG = "GoogleUserPlugin";
    private static boolean sAlwaysPromptForAccount = true;
    private Activity mActivity;
    private String mEmail;
    private InterfaceC20126a mSnsAuthCallback;

    /* renamed from: com.alibaba.snsauth.user.google.GoogleUserPlugin$a */
    public class DialogInterfaceOnDismissListenerC4484a implements DialogInterface.OnDismissListener {
        public DialogInterfaceOnDismissListenerC4484a() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            AbstractC3653f.m15846b(GoogleUserPlugin.TAG, "dialog onDismiss");
            SnsAuthErrorInfo snsAuthErrorInfo = new SnsAuthErrorInfo();
            snsAuthErrorInfo.err_code = 10001;
            snsAuthErrorInfo.err_msg = "snsAuthLogin google play service is not available but can be recovery by user";
            GoogleUserPlugin.this.onSnsAuthFailedCallback(snsAuthErrorInfo);
        }
    }

    /* renamed from: com.alibaba.snsauth.user.google.GoogleUserPlugin$b */
    public class AsyncTaskC4485b extends AsyncTask {

        /* renamed from: a */
        public final /* synthetic */ String f16242a;

        public AsyncTaskC4485b(String str) {
            this.f16242a = str;
        }

        @Override // android.os.AsyncTask
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public String doInBackground(String... strArr) throws IOException {
            GoogleUserPlugin.this.authLoginImpl(this.f16242a);
            return null;
        }
    }

    /* renamed from: com.alibaba.snsauth.user.google.GoogleUserPlugin$c */
    public class C4486c implements InterfaceC4489f {

        /* renamed from: a */
        public final /* synthetic */ long f16244a;

        /* renamed from: b */
        public final /* synthetic */ String f16245b;

        /* renamed from: c */
        public final /* synthetic */ String f16246c;

        /* renamed from: com.alibaba.snsauth.user.google.GoogleUserPlugin$c$a */
        public class a extends AsyncTask {
            public a() {
            }

            @Override // android.os.AsyncTask
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String doInBackground(String... strArr) throws IOException {
                C4486c c4486c = C4486c.this;
                GoogleUserPlugin.this.handleTokenIsInvalid(c4486c.f16246c);
                return null;
            }
        }

        public C4486c(long j11, String str, String str2) {
            this.f16244a = j11;
            this.f16245b = str;
            this.f16246c = str2;
        }

        @Override // com.alibaba.snsauth.user.google.GoogleUserPlugin.InterfaceC4489f
        /* renamed from: a */
        public void mo18846a(int i11, String str) throws IOException {
            AbstractC3653f.m15846b(GoogleUserPlugin.TAG, "authLoginImpl getUserInfo onGetUserInfoFailed err_code: " + i11 + " err_msg: " + str);
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f16244a;
            AbstractC3653f.m15846b(GoogleUserPlugin.TAG, "authLoginImpl getUserInfo need " + jCurrentTimeMillis + "ms");
            if (i11 != 1000) {
                SnsAuthErrorInfo snsAuthErrorInfo = new SnsAuthErrorInfo();
                snsAuthErrorInfo.err_code = SnsAuthErrorInfo.GOOGLE_AUTH_FAILED_GET_USER_INFO_FAILED;
                snsAuthErrorInfo.err_msg = "get user info failed token is valid err_code: " + i11 + " err_msg: " + str;
                GoogleUserPlugin.this.onSnsAuthFailedCallback(snsAuthErrorInfo);
                return;
            }
            AbstractC3653f.m15846b(GoogleUserPlugin.TAG, "authLoginImpl getUserInfo onGetUserInfoFailed token is expired");
            try {
                AbstractC3653f.m15846b(GoogleUserPlugin.TAG, "authLoginImpl getUserInfo onGetUserInfoFailed clearToken begin");
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                AbstractC20303a.m64992a(GoogleUserPlugin.this.mActivity, this.f16245b);
                long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis2;
                AbstractC3653f.m15846b(GoogleUserPlugin.TAG, "authLoginImpl getUserInfo onGetUserInfoFailed clearToken need " + jCurrentTimeMillis3 + "ms");
                AbstractC3653f.m15846b(GoogleUserPlugin.TAG, "authLoginImpl getUserInfo onGetUserInfoFailed clearToken end");
            } catch (Exception unused) {
            }
            if (Looper.myLooper() == Looper.getMainLooper()) {
                new a().execute(new String[0]);
            } else {
                GoogleUserPlugin.this.handleTokenIsInvalid(this.f16246c);
            }
        }

        @Override // com.alibaba.snsauth.user.google.GoogleUserPlugin.InterfaceC4489f
        /* renamed from: b */
        public void mo18847b(GoogleUserInfo googleUserInfo) {
            AbstractC3653f.m15846b(GoogleUserPlugin.TAG, "authLoginImpl getUserInfo onGetUserInfoSuccess userInfo: " + googleUserInfo);
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f16244a;
            AbstractC3653f.m15846b(GoogleUserPlugin.TAG, "authLoginImpl getUserInfo need " + jCurrentTimeMillis + "ms");
            GoogleUserPlugin.this.onSnsAuthSuccessCallback(googleUserInfo);
        }
    }

    /* renamed from: com.alibaba.snsauth.user.google.GoogleUserPlugin$d */
    public class C4487d implements InterfaceC4489f {

        /* renamed from: a */
        public final /* synthetic */ long f16249a;

        /* renamed from: b */
        public final /* synthetic */ String f16250b;

        public C4487d(long j11, String str) {
            this.f16249a = j11;
            this.f16250b = str;
        }

        @Override // com.alibaba.snsauth.user.google.GoogleUserPlugin.InterfaceC4489f
        /* renamed from: a */
        public void mo18846a(int i11, String str) {
            AbstractC3653f.m15846b(GoogleUserPlugin.TAG, "handleTokenIsInvalid getUserInfo onGetUserInfoFailed err_code: " + i11 + " err_msg: " + str);
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f16249a;
            AbstractC3653f.m15846b(GoogleUserPlugin.TAG, "handleTokenIsInvalid getUserInfo need " + jCurrentTimeMillis + "ms");
            if (i11 != 1000) {
                SnsAuthErrorInfo snsAuthErrorInfo = new SnsAuthErrorInfo();
                snsAuthErrorInfo.err_code = SnsAuthErrorInfo.f16237x37c9565c;
                snsAuthErrorInfo.err_msg = "token is invalid reauthorize get user failed token is valid";
                GoogleUserPlugin.this.onSnsAuthFailedCallback(snsAuthErrorInfo);
                return;
            }
            AbstractC3653f.m15846b(GoogleUserPlugin.TAG, "handleTokenIsInvalid getUserInfo onGetUserInfoFailed token is expired");
            try {
                AbstractC3653f.m15846b(GoogleUserPlugin.TAG, "handleTokenIsInvalid getUserInfo onGetUserInfoFailed clearToken begin");
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                AbstractC20303a.m64992a(GoogleUserPlugin.this.mActivity, this.f16250b);
                long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis2;
                AbstractC3653f.m15846b(GoogleUserPlugin.TAG, "handleTokenIsInvalid getUserInfo onGetUserInfoFailed clearToken need " + jCurrentTimeMillis3 + "ms");
                AbstractC3653f.m15846b(GoogleUserPlugin.TAG, "handleTokenIsInvalid getUserInfo onGetUserInfoFailed clearToken end");
            } catch (Exception unused) {
            }
            SnsAuthErrorInfo snsAuthErrorInfo2 = new SnsAuthErrorInfo();
            snsAuthErrorInfo2.err_code = SnsAuthErrorInfo.f16238xa883d4ce;
            snsAuthErrorInfo2.err_msg = "token is invalid reauthorize get user failed token is invalid";
            GoogleUserPlugin.this.onSnsAuthFailedCallback(snsAuthErrorInfo2);
        }

        @Override // com.alibaba.snsauth.user.google.GoogleUserPlugin.InterfaceC4489f
        /* renamed from: b */
        public void mo18847b(GoogleUserInfo googleUserInfo) {
            AbstractC3653f.m15846b(GoogleUserPlugin.TAG, "handleTokenIsInvalid getUserInfo onGetUserInfoSuccess userInfo: " + googleUserInfo);
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f16249a;
            AbstractC3653f.m15846b(GoogleUserPlugin.TAG, "handleTokenIsInvalid getUserInfo need " + jCurrentTimeMillis + "ms");
            GoogleUserPlugin.this.onSnsAuthSuccessCallback(googleUserInfo);
        }
    }

    /* renamed from: com.alibaba.snsauth.user.google.GoogleUserPlugin$e */
    public class RunnableC4488e implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Exception f16252a;

        /* renamed from: b */
        public final /* synthetic */ Activity f16253b;

        /* renamed from: com.alibaba.snsauth.user.google.GoogleUserPlugin$e$a */
        public class a implements DialogInterface.OnDismissListener {
            public a() {
            }

            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                SnsAuthErrorInfo snsAuthErrorInfo = new SnsAuthErrorInfo();
                snsAuthErrorInfo.err_code = 10006;
                snsAuthErrorInfo.err_msg = "handleGetTokenException The Google Play services APK is old disabled or not present";
                GoogleUserPlugin.this.onSnsAuthFailedCallback(snsAuthErrorInfo);
            }
        }

        public RunnableC4488e(Exception exc, Activity activity) {
            this.f16252a = exc;
            this.f16253b = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            Exception exc = this.f16252a;
            if (exc instanceof GooglePlayServicesAvailabilityException) {
                AbstractC3653f.m15846b(GoogleUserPlugin.TAG, "handleGetTokenException The Google Play services APK is old, disabled, or not present");
                Dialog dialogM43o = AbstractC0017f.m43o(((GooglePlayServicesAvailabilityException) this.f16252a).getConnectionStatusCode(), this.f16253b, 1002);
                dialogM43o.setOnDismissListener(new a());
                dialogM43o.show();
                return;
            }
            if (exc instanceof UserRecoverableAuthException) {
                AbstractC3653f.m15846b(GoogleUserPlugin.TAG, "handleGetTokenException Unable to authenticate, such as when the user has not yet granted the app access to the account, but the user can fix this.");
                this.f16253b.startActivityForResult(((UserRecoverableAuthException) this.f16252a).getIntent(), 1002);
            } else {
                SnsAuthErrorInfo snsAuthErrorInfo = new SnsAuthErrorInfo();
                snsAuthErrorInfo.err_code = 10007;
                snsAuthErrorInfo.err_msg = "handleGetTokenException other exception";
                GoogleUserPlugin.this.onSnsAuthFailedCallback(snsAuthErrorInfo);
            }
        }
    }

    /* renamed from: com.alibaba.snsauth.user.google.GoogleUserPlugin$f */
    public interface InterfaceC4489f {
        /* renamed from: a */
        void mo18846a(int i11, String str);

        /* renamed from: b */
        void mo18847b(GoogleUserInfo googleUserInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void authLoginImpl(String str) throws IOException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strM64993d = null;
        try {
            String str2 = TAG;
            AbstractC3653f.m15846b(str2, "authLoginImpl getToken begin");
            strM64993d = AbstractC20303a.m64993d(this.mActivity, str, SCOPE);
            AbstractC3653f.m15846b(str2, "authLoginImpl getToken success token: " + strM64993d);
            AbstractC3653f.m15846b(str2, "authLoginImpl getToken end");
        } catch (UserRecoverableAuthException e11) {
            AbstractC3653f.m15846b(TAG, "authLoginImpl getToken end exception: " + e11);
            handleGetTokenException(e11);
            e11.printStackTrace();
        } catch (GoogleAuthException e12) {
            e12.printStackTrace();
            AbstractC3653f.m15846b(TAG, "authLoginImpl getToken end exception: " + e12);
            SnsAuthErrorInfo snsAuthErrorInfo = new SnsAuthErrorInfo();
            snsAuthErrorInfo.err_code = SnsAuthErrorInfo.GOOGLE_AUTH_FAILED_GET_TOKEN_FAILED_GOOGLE_AUTH_EXCEPTION;
            snsAuthErrorInfo.err_msg = "get token failed GoogleAuthException";
            onSnsAuthFailedCallback(snsAuthErrorInfo);
        } catch (IOException e13) {
            AbstractC3653f.m15846b(TAG, "authLoginImpl getToken end exception: " + e13);
            e13.printStackTrace();
            SnsAuthErrorInfo snsAuthErrorInfo2 = new SnsAuthErrorInfo();
            snsAuthErrorInfo2.err_code = SnsAuthErrorInfo.GOOGLE_AUTH_FAILED_GET_TOKEN_FAILED_IO_EXCEPTION;
            snsAuthErrorInfo2.err_msg = "get token failed IOException";
            onSnsAuthFailedCallback(snsAuthErrorInfo2);
        } catch (Exception e14) {
            AbstractC3653f.m15846b(TAG, "authLoginImpl getToken end exception: " + e14);
            e14.printStackTrace();
            SnsAuthErrorInfo snsAuthErrorInfo3 = new SnsAuthErrorInfo();
            snsAuthErrorInfo3.err_code = SnsAuthErrorInfo.GOOGLE_AUTH_FAILED_GET_TOKEN_FAILED_OTHER_EXCEPTION;
            snsAuthErrorInfo3.err_msg = "get token failed other Exception";
            onSnsAuthFailedCallback(snsAuthErrorInfo3);
        }
        String str3 = strM64993d;
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        AbstractC3653f.m15846b(TAG, "authLoginImpl getToken need " + jCurrentTimeMillis2 + "ms");
        if (str3 != null) {
            getUserInfo(str3, new C4486c(System.currentTimeMillis(), str3, str));
        }
    }

    private void doAuthLogin(String str) throws IOException {
        String str2 = TAG;
        AbstractC3653f.m15846b(str2, "doAuthLogin email: " + str);
        if (isDeviceOnline()) {
            AbstractC3653f.m15846b(str2, "doAuthLogin network is ok");
            if (Looper.myLooper() == Looper.getMainLooper()) {
                new AsyncTaskC4485b(str).execute(new String[0]);
                return;
            } else {
                authLoginImpl(str);
                return;
            }
        }
        AbstractC3653f.m15846b(str2, "doAuthLogin network is not ok");
        SnsAuthErrorInfo snsAuthErrorInfo = new SnsAuthErrorInfo();
        snsAuthErrorInfo.err_code = SnsAuthErrorInfo.GOOGLE_AUTH_FAILED_NETWORK_IS_NOT_OK;
        snsAuthErrorInfo.err_msg = "doAuthLogin network is not ok";
        onSnsAuthFailedCallback(snsAuthErrorInfo);
    }

    private void getUserInfo(String str, InterfaceC4489f interfaceC4489f) throws IOException {
        String str2 = TAG;
        AbstractC3653f.m15846b(str2, "getUserInfo begin");
        AbstractC3653f.m15846b(str2, "getUserInfo accessToken: " + str + " callback: " + interfaceC4489f);
        if (str != null) {
            String str3 = "";
            if (!"".equals(str)) {
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(GET_GOOGLE_ACCOUNT_USER_INFO_URL + str).openConnection()));
                    int responseCode = httpURLConnection.getResponseCode();
                    if (responseCode == 200) {
                        InputStream inputStream = null;
                        try {
                            try {
                                inputStream = httpURLConnection.getInputStream();
                                JSONObject jSONObject = new JSONObject(readResponse(inputStream));
                                GoogleUserInfo googleUserInfo = new GoogleUserInfo();
                                googleUserInfo.from = Constants.REFERRER_API_GOOGLE;
                                googleUserInfo.accessToken = str;
                                googleUserInfo.email = this.mEmail;
                                googleUserInfo.userId = jSONObject.optString("id");
                                googleUserInfo.firstName = jSONObject.optString("given_name");
                                googleUserInfo.lastName = jSONObject.optString("family_name");
                                String strOptString = jSONObject.optString("gender");
                                if ("male".equals(strOptString)) {
                                    str3 = "M";
                                } else if ("female".equals(strOptString)) {
                                    str3 = "F";
                                }
                                googleUserInfo.gender = str3;
                                googleUserInfo.name = jSONObject.optString("name");
                                googleUserInfo.link = jSONObject.optString("link");
                                googleUserInfo.picture = jSONObject.optString("picture");
                                googleUserInfo.locale = jSONObject.optString(CommonUrlParts.LOCALE);
                                AbstractC3653f.m15846b(str2, "getUserInfo get user info success origin Google UserInfo: " + jSONObject);
                                AbstractC3653f.m15846b(str2, "getUserInfo get user info success transform UserInfo: " + googleUserInfo);
                                if (interfaceC4489f != null) {
                                    interfaceC4489f.mo18847b(googleUserInfo);
                                }
                            } catch (Exception e11) {
                                AbstractC3653f.m15846b(TAG, "getUserInfo http code " + responseCode + " get user info failed exception: " + e11);
                                e11.printStackTrace();
                                if (interfaceC4489f != null) {
                                    interfaceC4489f.mo18846a(1002, UCCore.EVENT_EXCEPTION);
                                }
                                if (inputStream != null) {
                                }
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                        } catch (Throwable th2) {
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            throw th2;
                        }
                    } else if (responseCode == 401) {
                        AbstractC3653f.m15846b(str2, "getUserInfo http code " + responseCode + " get user info failed token is expired");
                        if (interfaceC4489f != null) {
                            interfaceC4489f.mo18846a(1000, "token is expired");
                        }
                    } else {
                        AbstractC3653f.m15846b(str2, "getUserInfo http code " + responseCode + " get user info failed token is expired");
                        if (interfaceC4489f != null) {
                            interfaceC4489f.mo18846a(1002, UCCore.EVENT_EXCEPTION);
                        }
                    }
                } catch (Exception e12) {
                    AbstractC3653f.m15846b(TAG, "getUserInfo get user info failed exception: " + e12);
                    if (interfaceC4489f != null) {
                        interfaceC4489f.mo18846a(1002, UCCore.EVENT_EXCEPTION);
                    }
                }
                AbstractC3653f.m15846b(TAG, "getUserInfo end");
                return;
            }
        }
        if (interfaceC4489f != null) {
            interfaceC4489f.mo18846a(1001, "accessToken is null");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleTokenIsInvalid(String str) throws IOException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strM64993d = null;
        try {
            String str2 = TAG;
            AbstractC3653f.m15846b(str2, "handleTokenIsInvalid getToken begin");
            strM64993d = AbstractC20303a.m64993d(this.mActivity, str, SCOPE);
            AbstractC3653f.m15846b(str2, "handleTokenIsInvalid getToken success token: " + strM64993d);
            AbstractC3653f.m15846b(str2, "handleTokenIsInvalid getToken end");
        } catch (UserRecoverableAuthException e11) {
            AbstractC3653f.m15846b(TAG, "handleTokenIsInvalid getToken end exception: " + e11);
            handleGetTokenException(e11);
            e11.printStackTrace();
        } catch (GoogleAuthException e12) {
            e12.printStackTrace();
            AbstractC3653f.m15846b(TAG, "handleTokenIsInvalid getToken end exception: " + e12);
            SnsAuthErrorInfo snsAuthErrorInfo = new SnsAuthErrorInfo();
            snsAuthErrorInfo.err_code = SnsAuthErrorInfo.f16234x17370616;
            snsAuthErrorInfo.err_msg = "token is invalid reauthorize get token failed GoogleAuthException";
            onSnsAuthFailedCallback(snsAuthErrorInfo);
        } catch (IOException e13) {
            AbstractC3653f.m15846b(TAG, "handleTokenIsInvalid getToken end exception: " + e13);
            e13.printStackTrace();
            SnsAuthErrorInfo snsAuthErrorInfo2 = new SnsAuthErrorInfo();
            snsAuthErrorInfo2.err_code = SnsAuthErrorInfo.f16235x98a6305e;
            snsAuthErrorInfo2.err_msg = "token is invalid reauthorize get token failed IOException";
            onSnsAuthFailedCallback(snsAuthErrorInfo2);
        } catch (Exception e14) {
            AbstractC3653f.m15846b(TAG, "handleTokenIsInvalid getToken end exception: " + e14);
            e14.printStackTrace();
            SnsAuthErrorInfo snsAuthErrorInfo3 = new SnsAuthErrorInfo();
            snsAuthErrorInfo3.err_code = SnsAuthErrorInfo.f16236xf9f49498;
            snsAuthErrorInfo3.err_msg = "token is invalid reauthorize get token failed other Exception";
            onSnsAuthFailedCallback(snsAuthErrorInfo3);
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        AbstractC3653f.m15846b(TAG, "handleTokenIsInvalid getToken need " + jCurrentTimeMillis2 + "ms");
        if (strM64993d != null) {
            getUserInfo(strM64993d, new C4487d(System.currentTimeMillis(), strM64993d));
        }
    }

    private boolean isDeviceOnline() {
        NetworkInfo activeNetworkInfo;
        Activity activity = this.mActivity;
        return (activity == null || (activeNetworkInfo = ((ConnectivityManager) activity.getSystemService("connectivity")).getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnected()) ? false : true;
    }

    private void onGetUserEmail(String str) throws IOException {
        doAuthLogin(str);
    }

    private void onSnsAuthCancelCallback() {
        InterfaceC20126a interfaceC20126a = this.mSnsAuthCallback;
        if (interfaceC20126a != null) {
            interfaceC20126a.mo18913c(Constants.REFERRER_API_GOOGLE);
        }
        this.mSnsAuthCallback = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSnsAuthFailedCallback(SnsAuthErrorInfo snsAuthErrorInfo) {
        snsAuthErrorInfo.from = Constants.REFERRER_API_GOOGLE;
        InterfaceC20126a interfaceC20126a = this.mSnsAuthCallback;
        if (interfaceC20126a != null) {
            interfaceC20126a.mo18911a(snsAuthErrorInfo);
        }
        this.mSnsAuthCallback = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSnsAuthSuccessCallback(GoogleUserInfo googleUserInfo) {
        InterfaceC20126a interfaceC20126a = this.mSnsAuthCallback;
        if (interfaceC20126a != null) {
            interfaceC20126a.mo18912b(googleUserInfo);
        }
        this.mSnsAuthCallback = null;
    }

    private void pickUserAccount() {
        try {
            String str = TAG;
            AbstractC3653f.m15846b(str, "pickUserAccount begin");
            Intent intentM4a = AbstractC0007a.m4a(null, null, new String[]{"com.google"}, true, null, null, null, null);
            Activity activity = this.mActivity;
            if (activity != null) {
                activity.startActivityForResult(intentM4a, 1000);
            }
            AbstractC3653f.m15846b(str, "pickUserAccount end");
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    private static String readResponse(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[2048];
        while (true) {
            int i11 = inputStream.read(bArr, 0, 2048);
            if (i11 < 0) {
                return new String(byteArrayOutputStream.toByteArray(), Constants.ENCODING);
            }
            byteArrayOutputStream.write(bArr, 0, i11);
        }
    }

    @Override // com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public String getPluginName() {
        return Constants.REFERRER_API_GOOGLE;
    }

    public void handleGetTokenException(Exception exc) {
        String str = TAG;
        AbstractC3653f.m15846b(str, "handleGetTokenException begin");
        AbstractC3653f.m15846b(str, "handleGetTokenException exception: " + exc);
        Activity activity = this.mActivity;
        if (activity != null) {
            activity.runOnUiThread(new RunnableC4488e(exc, activity));
        } else {
            SnsAuthErrorInfo snsAuthErrorInfo = new SnsAuthErrorInfo();
            snsAuthErrorInfo.err_code = SnsAuthErrorInfo.f16228x5a3c9473;
            snsAuthErrorInfo.err_msg = "handleGetTokenException activity is null";
            onSnsAuthFailedCallback(snsAuthErrorInfo);
        }
        AbstractC3653f.m15846b(str, "handleGetTokenException end");
    }

    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public void logout() {
    }

    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public void onActivityResult(int i11, int i12, Intent intent) throws IOException {
        super.onActivityResult(i11, i12, intent);
        String str = TAG;
        AbstractC3653f.m15846b(str, "onActivityResult requestCode: " + i11 + " resultCode: " + i12);
        if (i11 == 1000) {
            if (i12 == -1) {
                this.mEmail = intent.getStringExtra("authAccount");
                AbstractC3653f.m15846b(str, "onActivityResult pickUserAccount, user select account: " + this.mEmail);
                onGetUserEmail(this.mEmail);
                return;
            }
            if (i12 == 0) {
                AbstractC3653f.m15846b(str, "onActivityResult pickUserAccount, user not select any account");
                onSnsAuthCancelCallback();
                return;
            } else {
                SnsAuthErrorInfo snsAuthErrorInfo = new SnsAuthErrorInfo();
                snsAuthErrorInfo.err_code = SnsAuthErrorInfo.GOOGLE_AUTH_FAILED_ON_ACTIVITY_RESULT_PICK_ACCOUNT_FAILED;
                snsAuthErrorInfo.err_msg = "onActivityResult pickUserAccount other error";
                onSnsAuthFailedCallback(snsAuthErrorInfo);
                return;
            }
        }
        if (i11 == 1001) {
            if (i12 == -1) {
                AbstractC3653f.m15846b(str, "onActivityResult user recovery from auth error, auth login retry");
                doAuthLogin(this.mEmail);
                return;
            } else if (i12 == 0) {
                AbstractC3653f.m15846b(str, "onActivityResult auth cancel");
                onSnsAuthCancelCallback();
                return;
            } else {
                SnsAuthErrorInfo snsAuthErrorInfo2 = new SnsAuthErrorInfo();
                snsAuthErrorInfo2.err_code = 10008;
                snsAuthErrorInfo2.err_msg = "onActivityResult auth error";
                onSnsAuthFailedCallback(snsAuthErrorInfo2);
                return;
            }
        }
        if (i11 != 1002) {
            SnsAuthErrorInfo snsAuthErrorInfo3 = new SnsAuthErrorInfo();
            snsAuthErrorInfo3.err_code = 10010;
            snsAuthErrorInfo3.err_msg = "onActivityResult other error";
            onSnsAuthFailedCallback(snsAuthErrorInfo3);
            return;
        }
        if (i12 == -1) {
            AbstractC3653f.m15846b(str, "onActivityResult user recovery from google play services error, auth login retry");
            doAuthLogin(this.mEmail);
        } else if (i12 == 0) {
            AbstractC3653f.m15846b(str, "onActivityResult google play services error");
            onSnsAuthCancelCallback();
        } else {
            SnsAuthErrorInfo snsAuthErrorInfo4 = new SnsAuthErrorInfo();
            snsAuthErrorInfo4.err_code = 10009;
            snsAuthErrorInfo4.err_msg = "onActivityResult google play services error";
            onSnsAuthFailedCallback(snsAuthErrorInfo4);
        }
    }

    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public void snsAuthLogin(Activity activity, InterfaceC20126a interfaceC20126a) throws IOException {
        String str = TAG;
        AbstractC3653f.m15846b(str, "snsAuthLogin activity: " + activity + ", callback: " + interfaceC20126a);
        if (activity == null) {
            SnsAuthErrorInfo snsAuthErrorInfo = new SnsAuthErrorInfo();
            snsAuthErrorInfo.err_code = 10000;
            snsAuthErrorInfo.err_msg = "snsAuthLogin activity is null";
            onSnsAuthFailedCallback(snsAuthErrorInfo);
            return;
        }
        this.mActivity = activity;
        this.mSnsAuthCallback = interfaceC20126a;
        int iM41h = AbstractC0017f.m41h(activity);
        if (iM41h == 0) {
            AbstractC3653f.m15846b(str, "snsAuthLogin google play service is available email: " + this.mEmail);
            String str2 = this.mEmail;
            if (str2 == null || "".equals(str2)) {
                pickUserAccount();
                return;
            } else {
                onGetUserEmail(this.mEmail);
                return;
            }
        }
        if (!AbstractC0017f.m42l(iM41h)) {
            AbstractC3653f.m15846b(str, "snsAuthLogin google play service is not available, can not be recovery");
            SnsAuthErrorInfo snsAuthErrorInfo2 = new SnsAuthErrorInfo();
            snsAuthErrorInfo2.err_code = 10002;
            snsAuthErrorInfo2.err_msg = "snsAuthLogin google play service is not available can not be recovery";
            onSnsAuthFailedCallback(snsAuthErrorInfo2);
            return;
        }
        AbstractC3653f.m15846b(str, "snsAuthLogin google play service is not available, but can be recovery by user");
        try {
            Dialog dialogM43o = AbstractC0017f.m43o(iM41h, activity, 0);
            dialogM43o.setOnDismissListener(new DialogInterfaceOnDismissListenerC4484a());
            dialogM43o.show();
        } catch (Exception e11) {
            AbstractC3653f.m15845a(TAG, e11);
        }
    }
}
