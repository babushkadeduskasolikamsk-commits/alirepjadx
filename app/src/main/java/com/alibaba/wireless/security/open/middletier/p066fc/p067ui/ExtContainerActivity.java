package com.alibaba.wireless.security.open.middletier.p066fc.p067ui;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.app.DownloadManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.taobao.windvane.extra.p020uc.WVUCWebView;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.text.TextUtils;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.MimeTypeMap;
import android.webkit.URLUtil;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.core.app.AbstractC1528b;
import androidx.core.content.ContextCompat;
import com.alibaba.wireless.security.SecExceptionCode;
import com.alibaba.wireless.security.framework.utils.UserTrackMethodJniBridge;
import com.alibaba.wireless.security.open.middletier.C4557R;
import com.alibaba.wireless.security.open.middletier.p066fc.p067ui.IBXWebview;
import com.p125uc.webview.export.media.MessageID;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public class ExtContainerActivity extends Activity {

    /* renamed from: H */
    private static ActivityManager f16580H;

    /* renamed from: f */
    long f16593f;

    /* renamed from: a */
    IBXWebview f16588a = null;

    /* renamed from: b */
    Handler f16589b = null;

    /* renamed from: c */
    long f16590c = 0;

    /* renamed from: d */
    String f16591d = "";

    /* renamed from: e */
    String f16592e = "?action=close";

    /* renamed from: g */
    String f16594g = "";

    /* renamed from: h */
    String f16595h = "";

    /* renamed from: i */
    String f16596i = null;

    /* renamed from: j */
    String f16597j = null;

    /* renamed from: k */
    boolean f16598k = false;

    /* renamed from: l */
    boolean f16599l = false;

    /* renamed from: m */
    boolean f16600m = false;

    /* renamed from: n */
    boolean f16601n = true;

    /* renamed from: o */
    boolean f16602o = false;

    /* renamed from: p */
    boolean f16603p = false;

    /* renamed from: q */
    boolean f16604q = true;

    /* renamed from: r */
    boolean f16605r = false;

    /* renamed from: s */
    boolean f16606s = true;

    /* renamed from: t */
    boolean f16607t = true;

    /* renamed from: u */
    boolean f16608u = false;

    /* renamed from: v */
    boolean f16609v = false;

    /* renamed from: w */
    int f16610w = 0;

    /* renamed from: x */
    float f16611x = 1.0f;

    /* renamed from: y */
    int f16612y = 0;

    /* renamed from: z */
    volatile int f16613z = 0;

    /* renamed from: A */
    volatile int f16581A = 0;

    /* renamed from: B */
    volatile int f16582B = 0;

    /* renamed from: C */
    volatile int f16583C = 0;

    /* renamed from: D */
    private DownloadCompleteReceiver f16584D = null;

    /* renamed from: E */
    private long f16585E = -1;

    /* renamed from: F */
    private int f16586F = 0;

    /* renamed from: G */
    private String f16587G = null;

    public class DownloadCompleteReceiver extends BroadcastReceiver {
        private DownloadCompleteReceiver() {
        }

        /* renamed from: a */
        private File m19162a(Context context, long j11) {
            DownloadManager downloadManager = (DownloadManager) context.getSystemService("download");
            File file = null;
            if (j11 != -1) {
                DownloadManager.Query query = new DownloadManager.Query();
                query.setFilterById(j11);
                query.setFilterByStatus(8);
                Cursor cursorQuery = downloadManager.query(query);
                if (cursorQuery != null) {
                    if (cursorQuery.moveToFirst()) {
                        String string = cursorQuery.getString(cursorQuery.getColumnIndex("local_uri"));
                        if (!TextUtils.isEmpty(string)) {
                            file = new File(Uri.parse(string).getPath());
                        }
                    }
                    cursorQuery.close();
                }
            }
            return file;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Uri uriFromFile;
            if (intent != null) {
                try {
                    long longExtra = intent.getLongExtra("extra_download_id", -1L);
                    if (longExtra == ExtContainerActivity.this.f16585E && "android.intent.action.DOWNLOAD_COMPLETE".equals(intent.getAction())) {
                        ExtContainerActivity extContainerActivity = ExtContainerActivity.this;
                        if (extContainerActivity.f16605r) {
                            extContainerActivity.startActivity(new Intent("android.intent.action.VIEW_DOWNLOADS"));
                        } else if (extContainerActivity.f16608u) {
                            DownloadManager downloadManager = (DownloadManager) context.getSystemService("download");
                            String mimeTypeForDownloadedFile = downloadManager.getMimeTypeForDownloadedFile(longExtra);
                            if (TextUtils.isEmpty(mimeTypeForDownloadedFile)) {
                                mimeTypeForDownloadedFile = "*/*";
                            }
                            Intent intent2 = new Intent("android.intent.action.VIEW");
                            intent2.addFlags(268435456);
                            int i11 = Build.VERSION.SDK_INT;
                            if (i11 < 23) {
                                uriFromFile = downloadManager.getUriForDownloadedFile(longExtra);
                            } else if (i11 < 24) {
                                uriFromFile = Uri.fromFile(m19162a(context, longExtra));
                            } else {
                                ExtContainerActivity.this.startActivity(new Intent("android.intent.action.VIEW_DOWNLOADS"));
                                uriFromFile = null;
                            }
                            if (uriFromFile != null) {
                                intent2.setDataAndType(uriFromFile, mimeTypeForDownloadedFile);
                                ExtContainerActivity.this.startActivity(intent2);
                            }
                        }
                    }
                } catch (Exception e11) {
                    ExtContainerActivity.this.m19160a(true, 2305, "", 0L, e11.getMessage(), "");
                }
            }
            ExtContainerActivity extContainerActivity2 = ExtContainerActivity.this;
            extContainerActivity2.m19160a(extContainerActivity2.f16598k, 0, "", 0L, "onReceive", "" + ExtContainerActivity.this.f16585E);
        }
    }

    public class DownloadSerice implements IBXWebview.IBXDownloadService {
        private DownloadSerice() {
        }

        @Override // com.alibaba.wireless.security.open.middletier.fc.ui.IBXWebview.IBXDownloadService
        public long startDownload(String str, String str2) {
            Exception exc;
            int size;
            int iM19147a;
            String absolutePath;
            ExtContainerActivity extContainerActivity;
            ExtContainerActivity extContainerActivity2;
            AlertDialog.Builder positiveButton;
            int i11 = 0;
            try {
                Context applicationContext = ExtContainerActivity.this.getApplicationContext();
                ExtContainerActivity extContainerActivity3 = ExtContainerActivity.this;
                extContainerActivity3.f16596i = str;
                extContainerActivity3.f16597j = str2;
                if (extContainerActivity3.f16586F < 33) {
                    extContainerActivity = ExtContainerActivity.this;
                    absolutePath = Environment.DIRECTORY_DOWNLOADS;
                } else {
                    File externalCacheDir = applicationContext.getExternalCacheDir();
                    ExtContainerActivity extContainerActivity4 = ExtContainerActivity.this;
                    absolutePath = externalCacheDir.getAbsolutePath();
                    extContainerActivity = extContainerActivity4;
                }
                extContainerActivity.f16587G = absolutePath;
                extContainerActivity2 = ExtContainerActivity.this;
            } catch (Exception e11) {
                exc = e11;
                size = 0;
            }
            if (!extContainerActivity2.f16601n) {
                if (extContainerActivity2.f16602o) {
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.addCategory("android.intent.category.BROWSABLE");
                    intent.setData(Uri.parse(str));
                    ExtContainerActivity.this.startActivity(intent);
                } else if (extContainerActivity2.f16603p) {
                    size = 0;
                }
                iM19147a = 0;
                ExtContainerActivity extContainerActivity5 = ExtContainerActivity.this;
                extContainerActivity5.m19160a(extContainerActivity5.f16598k, 0, "", 0L, "startDownload", ExtContainerActivity.this.f16585E + "|" + i11 + "|" + iM19147a + "|" + ExtContainerActivity.this.f16601n + "|" + ExtContainerActivity.this.f16602o + "|" + ExtContainerActivity.this.f16603p);
                return ExtContainerActivity.this.f16585E;
            }
            final HashMap<String, String> installedMarketPackageName = AppStoreUtils.getInstalledMarketPackageName(extContainerActivity2);
            size = installedMarketPackageName.size();
            try {
            } catch (Exception e12) {
                exc = e12;
                ExtContainerActivity.this.m19160a(true, SecExceptionCode.SEC_ERROR_MIDDLE_TIER_UNSUPPORT_BINARY_DATA_YET, "", 0L, exc.getMessage(), "");
                i11 = size;
                iM19147a = 0;
                ExtContainerActivity extContainerActivity52 = ExtContainerActivity.this;
                extContainerActivity52.m19160a(extContainerActivity52.f16598k, 0, "", 0L, "startDownload", ExtContainerActivity.this.f16585E + "|" + i11 + "|" + iM19147a + "|" + ExtContainerActivity.this.f16601n + "|" + ExtContainerActivity.this.f16602o + "|" + ExtContainerActivity.this.f16603p);
                return ExtContainerActivity.this.f16585E;
            }
            if (installedMarketPackageName.size() > 1) {
                final String[] strArr = new String[installedMarketPackageName.size()];
                Iterator<String> it = installedMarketPackageName.keySet().iterator();
                int i12 = 0;
                while (it.hasNext()) {
                    strArr[i12] = it.next();
                    i12++;
                }
                positiveButton = new AlertDialog.Builder(ExtContainerActivity.this).setTitle(C4557R.string.sg_app_store_select).setItems(strArr, new DialogInterface.OnClickListener() { // from class: com.alibaba.wireless.security.open.middletier.fc.ui.ExtContainerActivity.DownloadSerice.1
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i13) {
                        ExtContainerActivity extContainerActivity6 = ExtContainerActivity.this;
                        AppStoreUtils.toMarket(extContainerActivity6, ExtContainerActivity.getPackageNameWrapper(extContainerActivity6), (String) installedMarketPackageName.get(strArr[i13]));
                    }
                });
            } else {
                if (installedMarketPackageName.size() == 1) {
                    ExtContainerActivity extContainerActivity6 = ExtContainerActivity.this;
                    AppStoreUtils.toMarket(extContainerActivity6, ExtContainerActivity.getPackageNameWrapper(extContainerActivity6), installedMarketPackageName.get(installedMarketPackageName.keySet().iterator().next()));
                    i11 = size;
                    iM19147a = 0;
                    ExtContainerActivity extContainerActivity522 = ExtContainerActivity.this;
                    extContainerActivity522.m19160a(extContainerActivity522.f16598k, 0, "", 0L, "startDownload", ExtContainerActivity.this.f16585E + "|" + i11 + "|" + iM19147a + "|" + ExtContainerActivity.this.f16601n + "|" + ExtContainerActivity.this.f16602o + "|" + ExtContainerActivity.this.f16603p);
                    return ExtContainerActivity.this.f16585E;
                }
                extContainerActivity2 = ExtContainerActivity.this;
                if (!extContainerActivity2.f16603p) {
                    positiveButton = new AlertDialog.Builder(ExtContainerActivity.this).setMessage(C4557R.string.sg_app_store_not_exist).setPositiveButton(C4557R.string.sg_dialog_ok, (DialogInterface.OnClickListener) null);
                }
            }
            positiveButton.create().show();
            i11 = size;
            iM19147a = 0;
            ExtContainerActivity extContainerActivity5222 = ExtContainerActivity.this;
            extContainerActivity5222.m19160a(extContainerActivity5222.f16598k, 0, "", 0L, "startDownload", ExtContainerActivity.this.f16585E + "|" + i11 + "|" + iM19147a + "|" + ExtContainerActivity.this.f16601n + "|" + ExtContainerActivity.this.f16602o + "|" + ExtContainerActivity.this.f16603p);
            return ExtContainerActivity.this.f16585E;
            iM19147a = extContainerActivity2.m19147a(str, str2);
            i11 = size;
            ExtContainerActivity extContainerActivity52222 = ExtContainerActivity.this;
            extContainerActivity52222.m19160a(extContainerActivity52222.f16598k, 0, "", 0L, "startDownload", ExtContainerActivity.this.f16585E + "|" + i11 + "|" + iM19147a + "|" + ExtContainerActivity.this.f16601n + "|" + ExtContainerActivity.this.f16602o + "|" + ExtContainerActivity.this.f16603p);
            return ExtContainerActivity.this.f16585E;
        }
    }

    public static String getMIMEType(String str) {
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(str);
        if (fileExtensionFromUrl != null) {
            return MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileExtensionFromUrl);
        }
        return null;
    }

    public static String getPackageNameWrapper(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).packageName;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.f16599l && this.f16581A == 0) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action == 2 && this.f16582B == 0) {
                        this.f16582B = 1;
                    }
                } else if (this.f16581A == 0) {
                    this.f16581A = 1;
                    m19158a(0, "", "Dispatchtouchevent", "" + this.f16613z + "" + this.f16582B + "" + this.f16581A, false, true, 21);
                }
            } else if (this.f16613z == 0) {
                this.f16613z = 1;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (this.f16600m) {
            return;
        }
        super.onBackPressed();
        this.f16583C = 4;
        m19150a();
        m19159a(this.f16590c, IUIBridge.INTENT_ACTIVITY_RESULT, 4);
        m19158a(0, "", "Onbackpressed", "" + this.f16600m, false, this.f16598k, 19);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        String strM19149a;
        IBXWebview bXWebview;
        String str;
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT != 26) {
            setRequestedOrientation(1);
        }
        setFinishOnTouchOutside(false);
        this.f16593f = System.currentTimeMillis();
        this.f16609v = false;
        String str2 = "Oncreate";
        this.f16589b = new Handler(Looper.getMainLooper());
        try {
            Intent intent = getIntent();
            this.f16598k = intent.getBooleanExtra("needUT", false);
            this.f16599l = intent.getBooleanExtra("isSample", false);
            this.f16590c = intent.getLongExtra("sessionId", 0L);
            this.f16594g = intent.getStringExtra("pluginVersion");
            this.f16595h = intent.getStringExtra("bxUUID");
            this.f16600m = intent.getBooleanExtra("hideCloseBtn", false);
            this.f16612y = intent.getIntExtra("apiTimeOut", 0);
            this.f16611x = intent.getFloatExtra("windowHeight", 1.0f);
            this.f16610w = intent.getIntExtra("closeOverLaySw", 0);
            try {
                Display defaultDisplay = getWindowManager().getDefaultDisplay();
                Window window = getWindow();
                window.getDecorView().setPadding(0, 0, 0, 0);
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.width = -1;
                attributes.height = (int) (defaultDisplay.getHeight() * this.f16611x);
                attributes.gravity = 80;
                window.setAttributes(attributes);
            } catch (Exception e11) {
                m19161b(true, 2306, "", 0L, e11.getMessage(), "");
            }
            String[] strArrSplit = intent.getStringExtra("downloadConfig").split("\\|", -1);
            if (strArrSplit.length >= 7) {
                this.f16601n = Integer.valueOf(strArrSplit[0]).intValue() > 0;
                this.f16602o = Integer.valueOf(strArrSplit[1]).intValue() > 0;
                this.f16603p = Integer.valueOf(strArrSplit[2]).intValue() > 0;
                this.f16604q = Integer.valueOf(strArrSplit[3]).intValue() > 0;
                this.f16605r = Integer.valueOf(strArrSplit[4]).intValue() > 0;
                this.f16608u = Integer.valueOf(strArrSplit[5]).intValue() > 0;
                this.f16606s = Integer.valueOf(strArrSplit[6]).intValue() > 0;
            }
            if (strArrSplit.length >= 8) {
                this.f16607t = Integer.valueOf(strArrSplit[7]).intValue() > 0;
            }
            strM19149a = m19149a(intent.getStringExtra("location"));
            try {
                LinearLayout linearLayout = new LinearLayout(this);
                linearLayout.setOrientation(1);
                linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
                setContentView(linearLayout);
                try {
                    String str3 = WVUCWebView.WINDVANE;
                    bXWebview = new BXWVWebview(this, strM19149a);
                } catch (Exception unused) {
                    bXWebview = new BXWebview(this, strM19149a);
                }
                this.f16588a = bXWebview;
                linearLayout.addView((View) this.f16588a, new ViewGroup.LayoutParams(-1, -1));
                this.f16584D = new DownloadCompleteReceiver();
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.DOWNLOAD_COMPLETE");
                getApplication().registerReceiver(this.f16584D, intentFilter);
                this.f16588a.bxSetUp(this, new IUrlVerifyCallback() { // from class: com.alibaba.wireless.security.open.middletier.fc.ui.ExtContainerActivity.1
                    /* JADX WARN: Code restructure failed: missing block: B:15:0x0046, code lost:
                    
                        if (r11.equalsIgnoreCase(r10.f16614a.f16591d + r10.f16614a.f16592e) != false) goto L16;
                     */
                    @Override // com.alibaba.wireless.security.open.middletier.p066fc.p067ui.IUrlVerifyCallback
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                    */
                    public boolean shouldOverrideUrlLoading(java.lang.String r11) {
                        /*
                            r10 = this;
                            boolean r0 = android.text.TextUtils.isEmpty(r11)
                            r1 = 0
                            if (r0 != 0) goto L18
                            int r0 = r11.length()
                            r2 = 1000(0x3e8, float:1.401E-42)
                            if (r0 <= r2) goto L18
                            java.lang.String r0 = r11.substring(r1, r2)     // Catch: java.lang.Exception -> L15
                        L13:
                            r6 = r0
                            goto L19
                        L15:
                            java.lang.String r0 = ""
                            goto L13
                        L18:
                            r6 = r11
                        L19:
                            boolean r0 = android.text.TextUtils.isEmpty(r11)
                            java.lang.String r2 = "Shouldoverrideurlloading"
                            if (r0 != 0) goto L9e
                            com.alibaba.wireless.security.open.middletier.fc.ui.ExtContainerActivity r0 = com.alibaba.wireless.security.open.middletier.p066fc.p067ui.ExtContainerActivity.this
                            java.lang.String r0 = r0.f16591d
                            boolean r0 = r11.equalsIgnoreCase(r0)
                            if (r0 != 0) goto L48
                            java.lang.StringBuilder r0 = new java.lang.StringBuilder
                            r0.<init>()
                            com.alibaba.wireless.security.open.middletier.fc.ui.ExtContainerActivity r3 = com.alibaba.wireless.security.open.middletier.p066fc.p067ui.ExtContainerActivity.this
                            java.lang.String r3 = r3.f16591d
                            r0.append(r3)
                            com.alibaba.wireless.security.open.middletier.fc.ui.ExtContainerActivity r3 = com.alibaba.wireless.security.open.middletier.p066fc.p067ui.ExtContainerActivity.this
                            java.lang.String r3 = r3.f16592e
                            r0.append(r3)
                            java.lang.String r0 = r0.toString()
                            boolean r0 = r11.equalsIgnoreCase(r0)
                            if (r0 == 0) goto L9e
                        L48:
                            com.alibaba.wireless.security.open.middletier.fc.ui.ExtContainerActivity r0 = com.alibaba.wireless.security.open.middletier.p066fc.p067ui.ExtContainerActivity.this
                            java.lang.String r0 = r0.f16591d
                            boolean r11 = r11.equalsIgnoreCase(r0)
                            r0 = 1
                            if (r11 == 0) goto L6b
                            java.lang.StringBuilder r11 = new java.lang.StringBuilder
                            r11.<init>()
                            r11.append(r2)
                            java.lang.String r1 = "|Uisuccess"
                            r11.append(r1)
                            java.lang.String r11 = r11.toString()
                            r1 = 15
                            r1 = 1
                            r9 = 15
                        L69:
                            r5 = r11
                            goto L82
                        L6b:
                            java.lang.StringBuilder r11 = new java.lang.StringBuilder
                            r11.<init>()
                            r11.append(r2)
                            java.lang.String r1 = "|UICloseAction"
                            r11.append(r1)
                            java.lang.String r11 = r11.toString()
                            r1 = 4
                            r2 = 16
                            r9 = 16
                            goto L69
                        L82:
                            com.alibaba.wireless.security.open.middletier.fc.ui.ExtContainerActivity r11 = com.alibaba.wireless.security.open.middletier.p066fc.p067ui.ExtContainerActivity.this
                            r11.f16583C = r0
                            com.alibaba.wireless.security.open.middletier.p066fc.p067ui.ExtContainerActivity.m19156c(r11)
                            com.alibaba.wireless.security.open.middletier.fc.ui.ExtContainerActivity r11 = com.alibaba.wireless.security.open.middletier.p066fc.p067ui.ExtContainerActivity.this
                            long r2 = r11.f16590c
                            java.lang.String r4 = "com.alibaba.wireless.security.open.middletier.fc.ui.BXIntentResult4323"
                            r11.m19159a(r2, r4, r1)
                            com.alibaba.wireless.security.open.middletier.fc.ui.ExtContainerActivity r2 = com.alibaba.wireless.security.open.middletier.p066fc.p067ui.ExtContainerActivity.this
                            boolean r8 = r2.f16598k
                            java.lang.String r4 = ""
                            r7 = 0
                            r3 = 0
                            r2.m19158a(r3, r4, r5, r6, r7, r8, r9)
                            return r0
                        L9e:
                            java.lang.StringBuilder r11 = new java.lang.StringBuilder
                            r11.<init>()
                            r11.append(r2)
                            java.lang.String r0 = "|Uifail"
                            r11.append(r0)
                            java.lang.String r5 = r11.toString()
                            com.alibaba.wireless.security.open.middletier.fc.ui.ExtContainerActivity r2 = com.alibaba.wireless.security.open.middletier.p066fc.p067ui.ExtContainerActivity.this
                            boolean r8 = r2.f16598k
                            r7 = 0
                            r9 = 17
                            r3 = 0
                            java.lang.String r4 = ""
                            r2.m19158a(r3, r4, r5, r6, r7, r8, r9)
                            return r1
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.wireless.security.open.middletier.p066fc.p067ui.ExtContainerActivity.C45661.shouldOverrideUrlLoading(java.lang.String):boolean");
                    }
                }, new DownloadSerice());
                this.f16588a.bxLoadUrl(strM19149a);
                str = "Oncreate|Loadurl";
            } catch (Exception e12) {
                e = e12;
                this.f16598k = true;
                m19158a(SecExceptionCode.SEC_ERROR_MIDDLE_TIER_INIT_FAILED, "" + e.getMessage(), str2 + "|Exception", strM19149a, false, this.f16598k, 12);
                this.f16583C = 2;
                m19150a();
            }
        } catch (Exception e13) {
            e = e13;
            strM19149a = "";
            this.f16598k = true;
            m19158a(SecExceptionCode.SEC_ERROR_MIDDLE_TIER_INIT_FAILED, "" + e.getMessage(), str2 + "|Exception", strM19149a, false, this.f16598k, 12);
            this.f16583C = 2;
            m19150a();
        }
        try {
            m19158a(0, "", str, strM19149a, false, this.f16598k, 11);
            if (this.f16612y > 0) {
                this.f16589b.postDelayed(new Runnable() { // from class: com.alibaba.wireless.security.open.middletier.fc.ui.ExtContainerActivity.2
                    @Override // java.lang.Runnable
                    public void run() {
                        ExtContainerActivity extContainerActivity = ExtContainerActivity.this;
                        if (extContainerActivity.f16609v) {
                            return;
                        }
                        extContainerActivity.f16583C = 3;
                        extContainerActivity.m19150a();
                        ExtContainerActivity extContainerActivity2 = ExtContainerActivity.this;
                        extContainerActivity2.f16600m = false;
                        extContainerActivity2.m19159a(extContainerActivity2.f16590c, IUIBridge.INTENT_ACTIVITY_RESULT, 8);
                        ExtContainerActivity extContainerActivity3 = ExtContainerActivity.this;
                        extContainerActivity3.m19158a(0, "", "Apitimeout", "onCreate", false, extContainerActivity3.f16598k, 18);
                    }
                }, this.f16612y);
            }
        } catch (Exception e14) {
            e = e14;
            str2 = str;
            this.f16598k = true;
            m19158a(SecExceptionCode.SEC_ERROR_MIDDLE_TIER_INIT_FAILED, "" + e.getMessage(), str2 + "|Exception", strM19149a, false, this.f16598k, 12);
            this.f16583C = 2;
            m19150a();
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        this.f16609v = true;
        super.onDestroy();
        IBXWebview iBXWebview = this.f16588a;
        if (iBXWebview != null) {
            try {
                iBXWebview.bxDestroy();
                this.f16588a = null;
            } catch (Exception unused) {
            }
        }
        if (this.f16607t) {
            try {
                if (this.f16584D != null) {
                    getApplication().unregisterReceiver(this.f16584D);
                }
            } catch (Exception unused2) {
            }
        }
        m19158a(0, "", "", "Ondestroy" + this.f16583C, this.f16583C == 0, true, 22);
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        m19158a(0, "", MessageID.onPause, MessageID.onPause, false, this.f16598k, 14);
        if ((this.f16610w & 1) == 1) {
            return;
        }
        this.f16589b.postDelayed(new Runnable() { // from class: com.alibaba.wireless.security.open.middletier.fc.ui.ExtContainerActivity.3
            @Override // java.lang.Runnable
            public void run() {
                ExtContainerActivity extContainerActivity = ExtContainerActivity.this;
                if (!extContainerActivity.f16609v && ExtContainerActivity.m19155b((Context) extContainerActivity)) {
                    ExtContainerActivity extContainerActivity2 = ExtContainerActivity.this;
                    extContainerActivity2.f16583C = 5;
                    extContainerActivity2.m19159a(extContainerActivity2.f16590c, IUIBridge.INTENT_ACTIVITY_RESULT, 1);
                    ExtContainerActivity.this.m19154b();
                    ExtContainerActivity extContainerActivity3 = ExtContainerActivity.this;
                    extContainerActivity3.m19158a(0, "", MessageID.onPause, "", false, extContainerActivity3.f16598k, 20);
                }
            }
        }, 1000L);
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i11, String[] strArr, int[] iArr) {
        int i12;
        if (i11 == 1139) {
            if (iArr.length > 0 && iArr[0] == 0) {
                m19153b(this.f16596i, this.f16597j);
                i12 = 1;
            } else if (AbstractC1528b.m6731z(this, "android.permission.WRITE_EXTERNAL_STORAGE")) {
                new AlertDialog.Builder(this).setMessage("应用更新需要授予存储权限，请到设置中开启存储权限").setPositiveButton("确定", (DialogInterface.OnClickListener) null).setNegativeButton("Cancel", (DialogInterface.OnClickListener) null).create().show();
                i12 = 2;
            } else {
                new AlertDialog.Builder(this).setMessage("应用更新需要授予存储权限，请到设置中开启存储权限").setPositiveButton("确定", (DialogInterface.OnClickListener) null).create().show();
                i12 = 3;
            }
            m19160a(this.f16598k, 0, "", 0L, "onRequestPermissionsResult", "" + i12);
        }
    }

    @Override // android.app.Activity
    public void onRestart() {
        super.onRestart();
        m19158a(0, "", "onRestart", "onRestart", false, this.f16598k, 25);
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        if (((this.f16610w >> 1) & 1) != 1) {
            m19159a(this.f16590c, IUIBridge.INTENT_ACTIVITY_CREATE, 1);
        }
        m19158a(0, "", "onResume", "onResume", false, this.f16598k, 13);
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        m19158a(0, "", "onStart", "onStart", false, this.f16598k, 24);
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        m19158a(0, "", MessageID.onStop, MessageID.onStop, false, this.f16598k, 26);
    }

    /* renamed from: b */
    private long m19153b(String str, String str2) {
        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str));
        request.allowScanningByMediaScanner();
        request.setNotificationVisibility(1);
        request.setVisibleInDownloadsUi(true);
        request.setAllowedOverRoaming(true);
        request.setAllowedNetworkTypes(2);
        request.setDestinationInExternalPublicDir(this.f16587G, URLUtil.guessFileName(str, str2, getMIMEType(str)));
        DownloadManager downloadManager = (DownloadManager) getSystemService("download");
        if (this.f16604q) {
            Toast.makeText(this, "开始下载更新包", 0).show();
        }
        long jEnqueue = downloadManager.enqueue(request);
        this.f16585E = jEnqueue;
        return jEnqueue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public int m19147a(String str, String str2) {
        if (this.f16586F >= 33) {
            return 1;
        }
        if (ContextCompat.m6897a(getApplication(), "android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
            m19153b(str, str2);
            return 1;
        }
        if (this.f16606s) {
            AbstractC1528b.m6729x(this, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 1139);
            return 2;
        }
        new AlertDialog.Builder(this).setMessage(C4557R.string.sg_permission_failed).setPositiveButton(C4557R.string.sg_dialog_ok, (DialogInterface.OnClickListener) null).create().show();
        return 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m19154b() {
        if (isFinishing()) {
            return;
        }
        finish();
    }

    /* renamed from: b */
    public void m19161b(boolean z11, int i11, String str, long j11, String str2, String str3) {
        if (z11) {
            UserTrackMethodJniBridge.addUtRecord(Integer.toString(100169), i11, 7, this.f16594g, j11, str, str2, str3, "" + this.f16590c, this.f16595h);
        }
    }

    /* renamed from: a */
    private String m19149a(String str) throws MalformedURLException {
        String query = new URL(str).getQuery();
        StringBuilder sb2 = new StringBuilder();
        if (TextUtils.isEmpty(query)) {
            sb2.append(str);
            if (!str.endsWith(WVUtils.URL_DATA_CHAR)) {
                sb2.append(WVUtils.URL_DATA_CHAR);
            }
            sb2.append("tmd_nc=1");
            return sb2.toString();
        }
        String str2 = null;
        for (String str3 : query.split("&")) {
            if (str3.startsWith("http_referer=")) {
                this.f16591d = str3.substring(13);
                str2 = str3;
            } else if (!str3.equalsIgnoreCase("native=1")) {
                sb2.append(str3);
                sb2.append("&");
            }
        }
        sb2.append("tmd_nc=1");
        if (str2 != null) {
            sb2.append("&");
            sb2.append(str2);
        }
        return str.replace(query, sb2.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static boolean m19155b(Context context) throws SecurityException {
        try {
            if (f16580H == null) {
                f16580H = (ActivityManager) context.getSystemService("activity");
            }
            ActivityManager activityManager = f16580H;
            if (activityManager != null) {
                String packageName = context.getPackageName();
                List<ActivityManager.RunningTaskInfo> runningTasks = activityManager.getRunningTasks(1);
                if (runningTasks != null && runningTasks.size() > 0) {
                    ComponentName componentName = runningTasks.get(0).topActivity;
                    if (!packageName.equals(componentName.getPackageName()) || !context.getPackageManager().getActivityInfo(componentName, 0).processName.equals(context.getApplicationInfo().processName)) {
                        return false;
                    }
                    if (!ExtContainerActivity.class.getName().equals(componentName.getClassName())) {
                        return true;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m19150a() {
        this.f16609v = true;
        if (isFinishing()) {
            return;
        }
        if (isTaskRoot()) {
            finishAndRemoveTask();
        } else {
            finish();
        }
    }

    /* renamed from: a */
    public void m19158a(int i11, String str, String str2, String str3, boolean z11, boolean z12, int i12) {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f16593f;
        if (z12) {
            m19160a(z12, 0, str, jCurrentTimeMillis, str2, str3);
        }
        String str4 = "{mn:100155,ec:" + i11 + ",msg:" + str + ",tc:" + jCurrentTimeMillis + ",cp:" + str2 + ",ext:" + str3 + ",sid:" + this.f16590c + ",bxuid:" + this.f16595h + "}";
        Intent intent = new Intent(IUIBridge.INTENT_SEND_LOG);
        intent.setPackage(getApplicationContext().getPackageName());
        intent.putExtra(IUIBridge.KEY_UI_LOG, str4);
        intent.putExtra(IUIBridge.KEY_UI_LOG_WAY, 6);
        intent.putExtra(IUIBridge.KEY_UI_LOG_SEND, z11);
        intent.putExtra(IUIBridge.KEY_UI_INFO, i12 + "&" + this.f16595h);
        intent.putExtra(IUIBridge.KEY_IS_SAMPLE, this.f16599l);
        LocalBroadcastManager.getInstance(this).sendBroadcast(intent);
    }

    /* renamed from: a */
    public void m19159a(long j11, String str, int i11) {
        Intent intent = new Intent(str);
        intent.setPackage(getApplicationContext().getPackageName());
        intent.putExtra(IUIBridge.KEY_SESSION_ID, j11);
        intent.putExtra(IUIBridge.KEY_UI_RESULT, i11);
        intent.putExtra(IUIBridge.KEY_IS_SAMPLE, this.f16599l);
        LocalBroadcastManager.getInstance(this).sendBroadcast(intent);
    }

    /* renamed from: a */
    public void m19160a(boolean z11, int i11, String str, long j11, String str2, String str3) {
        if (z11) {
            UserTrackMethodJniBridge.addUtRecord(Integer.toString(100155), i11, 7, this.f16594g, j11, str, str2, str3, "" + this.f16590c, this.f16595h);
        }
    }
}
