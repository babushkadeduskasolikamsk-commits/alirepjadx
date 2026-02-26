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
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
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

/* loaded from: classes.dex */
public class ContainerActivity extends Activity {

    /* renamed from: H */
    private static ActivityManager f16538H;

    /* renamed from: C */
    private IntentFilter f16541C;

    /* renamed from: f */
    long f16551f;

    /* renamed from: a */
    IBXWebview f16546a = null;

    /* renamed from: b */
    Handler f16547b = null;

    /* renamed from: c */
    long f16548c = 0;

    /* renamed from: d */
    String f16549d = "";

    /* renamed from: e */
    String f16550e = "?action=close";

    /* renamed from: g */
    String f16552g = "";

    /* renamed from: h */
    String f16553h = "";

    /* renamed from: i */
    String f16554i = null;

    /* renamed from: j */
    String f16555j = null;

    /* renamed from: k */
    boolean f16556k = false;

    /* renamed from: l */
    boolean f16557l = false;

    /* renamed from: m */
    boolean f16558m = false;

    /* renamed from: n */
    boolean f16559n = true;

    /* renamed from: o */
    boolean f16560o = false;

    /* renamed from: p */
    boolean f16561p = false;

    /* renamed from: q */
    boolean f16562q = true;

    /* renamed from: r */
    boolean f16563r = false;

    /* renamed from: s */
    boolean f16564s = true;

    /* renamed from: t */
    boolean f16565t = true;

    /* renamed from: u */
    boolean f16566u = false;

    /* renamed from: v */
    boolean f16567v = false;

    /* renamed from: w */
    int f16568w = 0;

    /* renamed from: x */
    int f16569x = 0;

    /* renamed from: y */
    volatile int f16570y = 0;

    /* renamed from: z */
    volatile int f16571z = 0;

    /* renamed from: A */
    volatile int f16539A = 0;

    /* renamed from: B */
    volatile int f16540B = 0;

    /* renamed from: D */
    private DownloadCompleteReceiver f16542D = null;

    /* renamed from: E */
    private long f16543E = -1;

    /* renamed from: F */
    private int f16544F = 0;

    /* renamed from: G */
    private String f16545G = null;

    /* loaded from: classes4.dex */
    public class DownloadCompleteReceiver extends BroadcastReceiver {
        private DownloadCompleteReceiver() {
        }

        /* renamed from: a */
        private File m19144a(Context context, long j11) {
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
                    if (longExtra == ContainerActivity.this.f16543E && "android.intent.action.DOWNLOAD_COMPLETE".equals(intent.getAction())) {
                        ContainerActivity containerActivity = ContainerActivity.this;
                        if (containerActivity.f16563r) {
                            containerActivity.startActivity(new Intent("android.intent.action.VIEW_DOWNLOADS"));
                        } else if (containerActivity.f16566u) {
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
                                uriFromFile = Uri.fromFile(m19144a(context, longExtra));
                            } else {
                                ContainerActivity.this.startActivity(new Intent("android.intent.action.VIEW_DOWNLOADS"));
                                uriFromFile = null;
                            }
                            if (uriFromFile != null) {
                                intent2.setDataAndType(uriFromFile, mimeTypeForDownloadedFile);
                                ContainerActivity.this.startActivity(intent2);
                            }
                        }
                    }
                } catch (Exception e11) {
                    ContainerActivity.this.m19143a(true, 2305, "", 0L, e11.getMessage(), "");
                }
            }
            ContainerActivity containerActivity2 = ContainerActivity.this;
            containerActivity2.m19143a(containerActivity2.f16556k, 0, "", 0L, "onReceive", "" + ContainerActivity.this.f16543E);
        }
    }

    /* loaded from: classes4.dex */
    public class DownloadSerice implements IBXWebview.IBXDownloadService {
        private DownloadSerice() {
        }

        @Override // com.alibaba.wireless.security.open.middletier.fc.ui.IBXWebview.IBXDownloadService
        public long startDownload(String str, String str2) {
            Exception exc;
            int size;
            int iM19130a;
            String absolutePath;
            ContainerActivity containerActivity;
            ContainerActivity containerActivity2;
            AlertDialog.Builder positiveButton;
            int i11 = 0;
            try {
                Context applicationContext = ContainerActivity.this.getApplicationContext();
                ContainerActivity containerActivity3 = ContainerActivity.this;
                containerActivity3.f16554i = str;
                containerActivity3.f16555j = str2;
                containerActivity3.f16544F = applicationContext.getApplicationInfo().targetSdkVersion;
                if (ContainerActivity.this.f16544F < 33) {
                    containerActivity = ContainerActivity.this;
                    absolutePath = Environment.DIRECTORY_DOWNLOADS;
                } else {
                    File externalCacheDir = applicationContext.getExternalCacheDir();
                    ContainerActivity containerActivity4 = ContainerActivity.this;
                    absolutePath = externalCacheDir.getAbsolutePath();
                    containerActivity = containerActivity4;
                }
                containerActivity.f16545G = absolutePath;
                containerActivity2 = ContainerActivity.this;
            } catch (Exception e11) {
                exc = e11;
                size = 0;
            }
            if (!containerActivity2.f16559n) {
                if (containerActivity2.f16560o) {
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.addCategory("android.intent.category.BROWSABLE");
                    intent.setData(Uri.parse(str));
                    ContainerActivity.this.startActivity(intent);
                } else if (containerActivity2.f16561p) {
                    size = 0;
                }
                iM19130a = 0;
                ContainerActivity containerActivity5 = ContainerActivity.this;
                containerActivity5.m19143a(containerActivity5.f16556k, 0, "", 0L, "startDownload", ContainerActivity.this.f16543E + "|" + i11 + "|" + iM19130a + "|" + ContainerActivity.this.f16559n + "|" + ContainerActivity.this.f16560o + "|" + ContainerActivity.this.f16561p);
                return ContainerActivity.this.f16543E;
            }
            final HashMap<String, String> installedMarketPackageName = AppStoreUtils.getInstalledMarketPackageName(containerActivity2);
            size = installedMarketPackageName.size();
            try {
            } catch (Exception e12) {
                exc = e12;
                ContainerActivity.this.m19143a(true, SecExceptionCode.SEC_ERROR_MIDDLE_TIER_UNSUPPORT_BINARY_DATA_YET, "", 0L, exc.getMessage(), "");
                i11 = size;
                iM19130a = 0;
                ContainerActivity containerActivity52 = ContainerActivity.this;
                containerActivity52.m19143a(containerActivity52.f16556k, 0, "", 0L, "startDownload", ContainerActivity.this.f16543E + "|" + i11 + "|" + iM19130a + "|" + ContainerActivity.this.f16559n + "|" + ContainerActivity.this.f16560o + "|" + ContainerActivity.this.f16561p);
                return ContainerActivity.this.f16543E;
            }
            if (installedMarketPackageName.size() > 1) {
                final String[] strArr = new String[installedMarketPackageName.size()];
                Iterator<String> it = installedMarketPackageName.keySet().iterator();
                int i12 = 0;
                while (it.hasNext()) {
                    strArr[i12] = it.next();
                    i12++;
                }
                positiveButton = new AlertDialog.Builder(ContainerActivity.this).setTitle(C4557R.string.sg_app_store_select).setItems(strArr, new DialogInterface.OnClickListener() { // from class: com.alibaba.wireless.security.open.middletier.fc.ui.ContainerActivity.DownloadSerice.1
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i13) {
                        ContainerActivity containerActivity6 = ContainerActivity.this;
                        AppStoreUtils.toMarket(containerActivity6, ContainerActivity.getPackageNameWrapper(containerActivity6), (String) installedMarketPackageName.get(strArr[i13]));
                    }
                });
            } else {
                if (installedMarketPackageName.size() == 1) {
                    ContainerActivity containerActivity6 = ContainerActivity.this;
                    AppStoreUtils.toMarket(containerActivity6, ContainerActivity.getPackageNameWrapper(containerActivity6), installedMarketPackageName.get(installedMarketPackageName.keySet().iterator().next()));
                    i11 = size;
                    iM19130a = 0;
                    ContainerActivity containerActivity522 = ContainerActivity.this;
                    containerActivity522.m19143a(containerActivity522.f16556k, 0, "", 0L, "startDownload", ContainerActivity.this.f16543E + "|" + i11 + "|" + iM19130a + "|" + ContainerActivity.this.f16559n + "|" + ContainerActivity.this.f16560o + "|" + ContainerActivity.this.f16561p);
                    return ContainerActivity.this.f16543E;
                }
                containerActivity2 = ContainerActivity.this;
                if (!containerActivity2.f16561p) {
                    positiveButton = new AlertDialog.Builder(ContainerActivity.this).setMessage(C4557R.string.sg_app_store_not_exist).setPositiveButton(C4557R.string.sg_dialog_ok, (DialogInterface.OnClickListener) null);
                }
            }
            positiveButton.create().show();
            i11 = size;
            iM19130a = 0;
            ContainerActivity containerActivity5222 = ContainerActivity.this;
            containerActivity5222.m19143a(containerActivity5222.f16556k, 0, "", 0L, "startDownload", ContainerActivity.this.f16543E + "|" + i11 + "|" + iM19130a + "|" + ContainerActivity.this.f16559n + "|" + ContainerActivity.this.f16560o + "|" + ContainerActivity.this.f16561p);
            return ContainerActivity.this.f16543E;
            iM19130a = containerActivity2.m19130a(str, str2);
            i11 = size;
            ContainerActivity containerActivity52222 = ContainerActivity.this;
            containerActivity52222.m19143a(containerActivity52222.f16556k, 0, "", 0L, "startDownload", ContainerActivity.this.f16543E + "|" + i11 + "|" + iM19130a + "|" + ContainerActivity.this.f16559n + "|" + ContainerActivity.this.f16560o + "|" + ContainerActivity.this.f16561p);
            return ContainerActivity.this.f16543E;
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
        if (this.f16557l && this.f16571z == 0) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action == 2 && this.f16539A == 0) {
                        this.f16539A = 1;
                    }
                } else if (this.f16571z == 0) {
                    this.f16571z = 1;
                    m19141a(0, "", "Dispatchtouchevent", "" + this.f16570y + "" + this.f16539A + "" + this.f16571z, false, true, 21);
                }
            } else if (this.f16570y == 0) {
                this.f16570y = 1;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (this.f16558m) {
            return;
        }
        super.onBackPressed();
        this.f16540B = 4;
        m19133a();
        m19142a(this.f16548c, IUIBridge.INTENT_ACTIVITY_RESULT, 4);
        m19141a(0, "", "Onbackpressed", "" + this.f16558m, false, this.f16556k, 19);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        String strM19132a;
        IBXWebview bXWebview;
        String str;
        super.onCreate(bundle);
        setRequestedOrientation(1);
        this.f16551f = System.currentTimeMillis();
        this.f16567v = false;
        String str2 = "Oncreate";
        this.f16547b = new Handler(Looper.getMainLooper());
        try {
            Intent intent = getIntent();
            this.f16556k = intent.getBooleanExtra("needUT", false);
            this.f16557l = intent.getBooleanExtra("isSample", false);
            this.f16548c = intent.getLongExtra("sessionId", 0L);
            this.f16552g = intent.getStringExtra("pluginVersion");
            this.f16553h = intent.getStringExtra("bxUUID");
            this.f16558m = intent.getBooleanExtra("hideCloseBtn", false);
            this.f16569x = intent.getIntExtra("apiTimeOut", 0);
            this.f16568w = intent.getIntExtra("closeOverLaySw", 0);
            String[] strArrSplit = intent.getStringExtra("downloadConfig").split("\\|", -1);
            if (strArrSplit.length >= 7) {
                this.f16559n = Integer.valueOf(strArrSplit[0]).intValue() > 0;
                this.f16560o = Integer.valueOf(strArrSplit[1]).intValue() > 0;
                this.f16561p = Integer.valueOf(strArrSplit[2]).intValue() > 0;
                this.f16562q = Integer.valueOf(strArrSplit[3]).intValue() > 0;
                this.f16563r = Integer.valueOf(strArrSplit[4]).intValue() > 0;
                this.f16566u = Integer.valueOf(strArrSplit[5]).intValue() > 0;
                this.f16564s = Integer.valueOf(strArrSplit[6]).intValue() > 0;
            }
            if (strArrSplit.length >= 8) {
                this.f16565t = Integer.valueOf(strArrSplit[7]).intValue() > 0;
            }
            strM19132a = m19132a(intent.getStringExtra("location"));
            try {
                LinearLayout linearLayout = new LinearLayout(this);
                linearLayout.setOrientation(1);
                linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
                setContentView(linearLayout);
                try {
                    String str3 = WVUCWebView.WINDVANE;
                    bXWebview = new BXWVWebview(this, strM19132a);
                } catch (Exception unused) {
                    bXWebview = new BXWebview(this, strM19132a);
                }
                this.f16546a = bXWebview;
                linearLayout.addView((View) this.f16546a, new ViewGroup.LayoutParams(-1, -1));
                this.f16542D = new DownloadCompleteReceiver();
                IntentFilter intentFilter = new IntentFilter();
                this.f16541C = intentFilter;
                intentFilter.addAction("android.intent.action.DOWNLOAD_COMPLETE");
                getApplication().registerReceiver(this.f16542D, this.f16541C);
                this.f16546a.bxSetUp(this, new IUrlVerifyCallback() { // from class: com.alibaba.wireless.security.open.middletier.fc.ui.ContainerActivity.1
                    /* JADX WARN: Code restructure failed: missing block: B:15:0x0046, code lost:
                    
                        if (r11.equalsIgnoreCase(r10.f16572a.f16549d + r10.f16572a.f16550e) != false) goto L16;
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
                            com.alibaba.wireless.security.open.middletier.fc.ui.ContainerActivity r0 = com.alibaba.wireless.security.open.middletier.p066fc.p067ui.ContainerActivity.this
                            java.lang.String r0 = r0.f16549d
                            boolean r0 = r11.equalsIgnoreCase(r0)
                            if (r0 != 0) goto L48
                            java.lang.StringBuilder r0 = new java.lang.StringBuilder
                            r0.<init>()
                            com.alibaba.wireless.security.open.middletier.fc.ui.ContainerActivity r3 = com.alibaba.wireless.security.open.middletier.p066fc.p067ui.ContainerActivity.this
                            java.lang.String r3 = r3.f16549d
                            r0.append(r3)
                            com.alibaba.wireless.security.open.middletier.fc.ui.ContainerActivity r3 = com.alibaba.wireless.security.open.middletier.p066fc.p067ui.ContainerActivity.this
                            java.lang.String r3 = r3.f16550e
                            r0.append(r3)
                            java.lang.String r0 = r0.toString()
                            boolean r0 = r11.equalsIgnoreCase(r0)
                            if (r0 == 0) goto L9e
                        L48:
                            com.alibaba.wireless.security.open.middletier.fc.ui.ContainerActivity r0 = com.alibaba.wireless.security.open.middletier.p066fc.p067ui.ContainerActivity.this
                            java.lang.String r0 = r0.f16549d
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
                            com.alibaba.wireless.security.open.middletier.fc.ui.ContainerActivity r11 = com.alibaba.wireless.security.open.middletier.p066fc.p067ui.ContainerActivity.this
                            r11.f16540B = r0
                            com.alibaba.wireless.security.open.middletier.p066fc.p067ui.ContainerActivity.m19139c(r11)
                            com.alibaba.wireless.security.open.middletier.fc.ui.ContainerActivity r11 = com.alibaba.wireless.security.open.middletier.p066fc.p067ui.ContainerActivity.this
                            long r2 = r11.f16548c
                            java.lang.String r4 = "com.alibaba.wireless.security.open.middletier.fc.ui.BXIntentResult4323"
                            r11.m19142a(r2, r4, r1)
                            com.alibaba.wireless.security.open.middletier.fc.ui.ContainerActivity r2 = com.alibaba.wireless.security.open.middletier.p066fc.p067ui.ContainerActivity.this
                            boolean r8 = r2.f16556k
                            java.lang.String r4 = ""
                            r7 = 0
                            r3 = 0
                            r2.m19141a(r3, r4, r5, r6, r7, r8, r9)
                            return r0
                        L9e:
                            java.lang.StringBuilder r11 = new java.lang.StringBuilder
                            r11.<init>()
                            r11.append(r2)
                            java.lang.String r0 = "|Uifail"
                            r11.append(r0)
                            java.lang.String r5 = r11.toString()
                            com.alibaba.wireless.security.open.middletier.fc.ui.ContainerActivity r2 = com.alibaba.wireless.security.open.middletier.p066fc.p067ui.ContainerActivity.this
                            boolean r8 = r2.f16556k
                            r7 = 0
                            r9 = 17
                            r3 = 0
                            java.lang.String r4 = ""
                            r2.m19141a(r3, r4, r5, r6, r7, r8, r9)
                            return r1
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.wireless.security.open.middletier.p066fc.p067ui.ContainerActivity.C45621.shouldOverrideUrlLoading(java.lang.String):boolean");
                    }
                }, new DownloadSerice());
                this.f16546a.bxLoadUrl(strM19132a);
                str = "Oncreate|Loadurl";
            } catch (Exception e11) {
                e = e11;
                this.f16556k = true;
                m19141a(SecExceptionCode.SEC_ERROR_MIDDLE_TIER_INIT_FAILED, "" + e.getMessage(), str2 + "|Exception", strM19132a, false, this.f16556k, 12);
                this.f16540B = 2;
                m19133a();
            }
        } catch (Exception e12) {
            e = e12;
            strM19132a = "";
        }
        try {
            m19141a(0, "", str, strM19132a, false, this.f16556k, 11);
            if (this.f16569x > 0) {
                this.f16547b.postDelayed(new Runnable() { // from class: com.alibaba.wireless.security.open.middletier.fc.ui.ContainerActivity.2
                    @Override // java.lang.Runnable
                    public void run() {
                        ContainerActivity containerActivity = ContainerActivity.this;
                        if (containerActivity.f16567v) {
                            return;
                        }
                        containerActivity.f16540B = 3;
                        containerActivity.m19133a();
                        ContainerActivity containerActivity2 = ContainerActivity.this;
                        containerActivity2.f16558m = false;
                        containerActivity2.m19142a(containerActivity2.f16548c, IUIBridge.INTENT_ACTIVITY_RESULT, 8);
                        ContainerActivity containerActivity3 = ContainerActivity.this;
                        containerActivity3.m19141a(0, "", "Apitimeout", "onCreate", false, containerActivity3.f16556k, 18);
                    }
                }, this.f16569x);
            }
        } catch (Exception e13) {
            e = e13;
            str2 = str;
            this.f16556k = true;
            m19141a(SecExceptionCode.SEC_ERROR_MIDDLE_TIER_INIT_FAILED, "" + e.getMessage(), str2 + "|Exception", strM19132a, false, this.f16556k, 12);
            this.f16540B = 2;
            m19133a();
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        this.f16567v = true;
        super.onDestroy();
        IBXWebview iBXWebview = this.f16546a;
        if (iBXWebview != null) {
            try {
                iBXWebview.bxDestroy();
                this.f16546a = null;
            } catch (Exception unused) {
            }
        }
        if (this.f16565t) {
            try {
                if (this.f16542D != null) {
                    getApplication().unregisterReceiver(this.f16542D);
                }
            } catch (Exception unused2) {
            }
        }
        m19141a(0, "", "", "Ondestroy" + this.f16540B, this.f16540B == 0, true, 22);
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        m19141a(0, "", MessageID.onPause, MessageID.onPause, false, this.f16556k, 14);
        if ((this.f16568w & 1) == 1) {
            return;
        }
        this.f16547b.postDelayed(new Runnable() { // from class: com.alibaba.wireless.security.open.middletier.fc.ui.ContainerActivity.3
            @Override // java.lang.Runnable
            public void run() {
                ContainerActivity containerActivity = ContainerActivity.this;
                if (!containerActivity.f16567v && ContainerActivity.m19138b((Context) containerActivity)) {
                    ContainerActivity containerActivity2 = ContainerActivity.this;
                    containerActivity2.f16540B = 5;
                    containerActivity2.m19142a(containerActivity2.f16548c, IUIBridge.INTENT_ACTIVITY_RESULT, 1);
                    ContainerActivity.this.m19137b();
                    ContainerActivity containerActivity3 = ContainerActivity.this;
                    containerActivity3.m19141a(0, "", MessageID.onPause, "", false, containerActivity3.f16556k, 20);
                }
            }
        }, 1000L);
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i11, String[] strArr, int[] iArr) {
        int i12;
        if (i11 == 1139) {
            if (iArr.length > 0 && iArr[0] == 0) {
                m19136b(this.f16554i, this.f16555j);
                i12 = 1;
            } else if (AbstractC1528b.m6731z(this, "android.permission.WRITE_EXTERNAL_STORAGE")) {
                new AlertDialog.Builder(this).setMessage("应用更新需要授予存储权限，请到设置中开启存储权限").setPositiveButton("确定", (DialogInterface.OnClickListener) null).setNegativeButton("Cancel", (DialogInterface.OnClickListener) null).create().show();
                i12 = 2;
            } else {
                new AlertDialog.Builder(this).setMessage("应用更新需要授予存储权限，请到设置中开启存储权限").setPositiveButton("确定", (DialogInterface.OnClickListener) null).create().show();
                i12 = 3;
            }
            m19143a(this.f16556k, 0, "", 0L, "onRequestPermissionsResult", "" + i12);
        }
    }

    @Override // android.app.Activity
    public void onRestart() {
        super.onRestart();
        m19141a(0, "", "onRestart", "onRestart", false, this.f16556k, 25);
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        if (((this.f16568w >> 1) & 1) != 1) {
            m19142a(this.f16548c, IUIBridge.INTENT_ACTIVITY_CREATE, 1);
        }
        m19141a(0, "", "onResume", "onResume", false, this.f16556k, 13);
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        m19141a(0, "", "onStart", "onStart", false, this.f16556k, 24);
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        m19141a(0, "", MessageID.onStop, MessageID.onStop, false, this.f16556k, 26);
    }

    /* renamed from: b */
    private long m19136b(String str, String str2) {
        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str));
        request.allowScanningByMediaScanner();
        request.setNotificationVisibility(1);
        request.setVisibleInDownloadsUi(true);
        request.setAllowedOverRoaming(true);
        request.setAllowedNetworkTypes(2);
        request.setDestinationInExternalPublicDir(this.f16545G, URLUtil.guessFileName(str, str2, getMIMEType(str)));
        DownloadManager downloadManager = (DownloadManager) getSystemService("download");
        if (this.f16562q) {
            Toast.makeText(this, "开始下载更新包", 0).show();
        }
        long jEnqueue = downloadManager.enqueue(request);
        this.f16543E = jEnqueue;
        return jEnqueue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m19137b() {
        if (isFinishing()) {
            return;
        }
        m19141a(0, "", "finishCurrentActivity", "", false, this.f16556k, 23);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public int m19130a(String str, String str2) {
        if (this.f16544F >= 33) {
            m19136b(str, str2);
            return 1;
        }
        if (ContextCompat.m6897a(getApplication(), "android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
            m19136b(str, str2);
            return 1;
        }
        if (this.f16564s) {
            AbstractC1528b.m6729x(this, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 1139);
            return 2;
        }
        new AlertDialog.Builder(this).setMessage(C4557R.string.sg_permission_failed).setPositiveButton(C4557R.string.sg_dialog_ok, (DialogInterface.OnClickListener) null).create().show();
        return 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static boolean m19138b(Context context) throws SecurityException {
        try {
            if (f16538H == null) {
                f16538H = (ActivityManager) context.getSystemService("activity");
            }
            ActivityManager activityManager = f16538H;
            if (activityManager != null) {
                String packageName = context.getPackageName();
                List<ActivityManager.RunningTaskInfo> runningTasks = activityManager.getRunningTasks(1);
                if (runningTasks != null && runningTasks.size() > 0) {
                    ComponentName componentName = runningTasks.get(0).topActivity;
                    if (!packageName.equals(componentName.getPackageName()) || !context.getPackageManager().getActivityInfo(componentName, 0).processName.equals(context.getApplicationInfo().processName)) {
                        return false;
                    }
                    if (!ContainerActivity.class.getName().equals(componentName.getClassName())) {
                        return true;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* renamed from: a */
    private String m19132a(String str) throws MalformedURLException {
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
                this.f16549d = str3.substring(13);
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
    /* renamed from: a */
    public void m19133a() {
        this.f16567v = true;
        if (isFinishing()) {
            return;
        }
        m19141a(0, "", "finishActivity", "", false, this.f16556k, 23);
        if (isTaskRoot()) {
            finishAndRemoveTask();
        } else {
            finish();
        }
    }

    /* renamed from: a */
    public void m19141a(int i11, String str, String str2, String str3, boolean z11, boolean z12, int i12) {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f16551f;
        if (z12) {
            m19143a(z12, 0, str, jCurrentTimeMillis, str2, str3);
        }
        String str4 = "{mn:100155,ec:" + i11 + ",msg:" + str + ",tc:" + jCurrentTimeMillis + ",cp:" + str2 + ",ext:" + str3 + ",sid:" + this.f16548c + ",bxuid:" + this.f16553h + "}";
        Intent intent = new Intent(IUIBridge.INTENT_SEND_LOG);
        intent.setPackage(getApplicationContext().getPackageName());
        intent.putExtra(IUIBridge.KEY_UI_LOG, str4);
        intent.putExtra(IUIBridge.KEY_UI_LOG_WAY, 6);
        intent.putExtra(IUIBridge.KEY_UI_LOG_SEND, z11);
        intent.putExtra(IUIBridge.KEY_UI_INFO, i12 + "&" + this.f16553h);
        intent.putExtra(IUIBridge.KEY_IS_SAMPLE, this.f16557l);
        LocalBroadcastManager.getInstance(this).sendBroadcast(intent);
    }

    /* renamed from: a */
    public void m19142a(long j11, String str, int i11) {
        Intent intent = new Intent(str);
        intent.setPackage(getApplicationContext().getPackageName());
        intent.putExtra(IUIBridge.KEY_SESSION_ID, j11);
        intent.putExtra(IUIBridge.KEY_UI_RESULT, i11);
        intent.putExtra(IUIBridge.KEY_IS_SAMPLE, this.f16557l);
        LocalBroadcastManager.getInstance(this).sendBroadcast(intent);
    }

    /* renamed from: a */
    public void m19143a(boolean z11, int i11, String str, long j11, String str2, String str3) {
        if (z11) {
            UserTrackMethodJniBridge.addUtRecord(Integer.toString(100155), i11, 7, this.f16552g, j11, str, str2, str3, "" + this.f16548c, this.f16553h);
        }
    }
}
