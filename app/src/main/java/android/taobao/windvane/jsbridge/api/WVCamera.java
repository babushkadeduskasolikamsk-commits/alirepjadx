package android.taobao.windvane.jsbridge.api;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.hardware.Camera;
import android.net.Uri;
import android.provider.MediaStore;
import android.taobao.windvane.cache.C0288a;
import android.taobao.windvane.cache.C0291d;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.taobao.accs.common.Constants;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p028b0.AbstractC3127a;
import p202f.C14319a;
import p235g0.AbstractC14663d;
import p235g0.AbstractC14664e;
import p235g0.AbstractC14666g;
import p235g0.AbstractC14671l;
import p284i0.C15233a;
import p418n.AbstractC19260a;
import p418n.AbstractC19262c;
import p599s3.C21406a;

/* loaded from: classes.dex */
public class WVCamera extends WVApiPlugin {
    public static final String LOCAL_IMAGE = "//127.0.0.1/wvcache/photo.jpg?_wvcrc=1&t=";
    private static final String TAG = "WVCamera";
    private static ICameraI18nInfo cameraI18nInfo = null;
    public static int maxLength = 1024;
    private static String multiActivityClass;
    private static String uploadServiceClass;
    private UploadParams mParams;
    private C15233a mPopupController;
    private WVUploadService uploadService;
    private WVCallBackContext mCallback = null;
    private String mLocalPath = null;
    private long lastAccess = 0;
    private boolean useCN = false;
    private String[] mPopupMenuTags = {"拍照", "从相册选择"};
    protected View.OnClickListener popupClickListener = new ViewOnClickListenerC0370c();

    public interface ICameraI18nInfo {
        String getCancelI18n();

        String getChooseAlbumI18n();

        String getTakePictureI18n();
    }

    /* renamed from: android.taobao.windvane.jsbridge.api.WVCamera$a */
    /* loaded from: classes3.dex */
    public class RunnableC0368a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ WVCallBackContext f990a;

        public RunnableC0368a(WVCallBackContext wVCallBackContext) {
            this.f990a = wVCallBackContext;
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            WVResult wVResult = new WVResult();
            wVResult.addData("msg", "NO_PERMISSION");
            this.f990a.error(wVResult);
        }
    }

    /* renamed from: android.taobao.windvane.jsbridge.api.WVCamera$b */
    /* loaded from: classes3.dex */
    public class RunnableC0369b implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ WVCallBackContext f992a;

        /* renamed from: b */
        public final /* synthetic */ String f993b;

        public RunnableC0369b(WVCallBackContext wVCallBackContext, String str) {
            this.f992a = wVCallBackContext;
            this.f993b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            ((WVApiPlugin) WVCamera.this).isAlive = true;
            WVCamera.this.takePhoto(this.f992a, this.f993b);
        }
    }

    /* renamed from: android.taobao.windvane.jsbridge.api.WVCamera$c */
    /* loaded from: classes3.dex */
    public class ViewOnClickListenerC0370c implements View.OnClickListener {
        public ViewOnClickListenerC0370c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws JSONException {
            WVCamera.this.mPopupController.m53096f();
            WVResult wVResult = new WVResult();
            if (WVCamera.this.mPopupMenuTags[0].equals(view.getTag())) {
                WVCamera.this.openCamara();
            } else {
                if (WVCamera.this.mPopupMenuTags[1].equals(view.getTag())) {
                    WVCamera.this.chosePhoto();
                    return;
                }
                wVResult.addData("msg", "CANCELED_BY_USER");
                AbstractC14671l.m51739u("WVCamera", "take photo cancel, and callback.");
                WVCamera.this.mCallback.error(wVResult);
            }
        }
    }

    /* renamed from: android.taobao.windvane.jsbridge.api.WVCamera$d */
    /* loaded from: classes3.dex */
    public class RunnableC0371d implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Bitmap f996a;

        /* renamed from: b */
        public final /* synthetic */ C0291d f997b;

        /* renamed from: c */
        public final /* synthetic */ String f998c;

        /* renamed from: d */
        public final /* synthetic */ UploadParams f999d;

        public RunnableC0371d(Bitmap bitmap, C0291d c0291d, String str, UploadParams uploadParams) {
            this.f996a = bitmap;
            this.f997b = c0291d;
            this.f998c = str;
            this.f999d = uploadParams;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            WVResult wVResult = new WVResult();
            if (this.f996a != null) {
                C0288a.m914c().m919f(this.f997b, new byte[]{0});
                FileOutputStream fileOutputStream = null;
                try {
                    try {
                        FileOutputStream fileOutputStream2 = new FileOutputStream(new File(C0288a.m914c().m916b(true), this.f997b.f725c));
                        try {
                            this.f996a.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream2);
                            Bitmap bitmap = this.f996a;
                            if (bitmap != null && !bitmap.isRecycled()) {
                                this.f996a.recycle();
                            }
                            try {
                                fileOutputStream2.close();
                            } catch (Exception unused) {
                            }
                        } catch (Exception unused2) {
                            fileOutputStream = fileOutputStream2;
                            AbstractC14671l.m51722d("WVCamera", "fail to create bitmap file");
                            wVResult.addData("msg", "fail to create bitmap file");
                            wVResult.setResult("CREATE_BITMAP_ERROR");
                            WVCamera.this.mCallback.error(wVResult);
                            Bitmap bitmap2 = this.f996a;
                            if (bitmap2 != null && !bitmap2.isRecycled()) {
                                this.f996a.recycle();
                            }
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                    return;
                                } catch (Exception unused3) {
                                    return;
                                }
                            }
                            return;
                        } catch (Throwable th2) {
                            th = th2;
                            fileOutputStream = fileOutputStream2;
                            Bitmap bitmap3 = this.f996a;
                            if (bitmap3 != null && !bitmap3.isRecycled()) {
                                this.f996a.recycle();
                            }
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (Exception unused4) {
                                }
                            }
                            throw th;
                        }
                    } catch (Exception unused5) {
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
            WVCamera.this.takePhotoSuccess(this.f998c, this.f999d);
            wVResult.setSuccess();
            wVResult.addData("url", this.f999d.localUrl);
            wVResult.addData("localPath", this.f998c);
            AbstractC14671l.m51719a("WVCamera", "url:" + this.f999d.localUrl + " localPath:" + this.f998c);
            WVCamera.this.mCallback.fireEvent("WVPhoto.Event.takePhotoSuccess", wVResult.toJsonString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void chosePhoto() throws JSONException {
        Intent intent;
        int i11;
        AbstractC14671l.m51719a("WVCamera", "start to pick photo from system album.");
        if (!"1".equals(this.mParams.mutipleSelection)) {
            intent = new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
            i11 = WVApiPlugin.REQUEST_PICK_PHOTO;
        } else if (!this.mContext.getPackageName().equals("com.taobao.taobao")) {
            WVResult wVResult = new WVResult();
            wVResult.addData("msg", "mutipleSelection only support in taobao!");
            this.mCallback.error(wVResult);
            return;
        } else {
            intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.setData(Uri.parse("taobao://go/ImgFileListActivity"));
            intent.putExtra("maxSelect", this.mParams.maxSelect);
            i11 = 4003;
        }
        Context context = this.mContext;
        if (context instanceof Activity) {
            try {
                ((Activity) context).startActivityForResult(intent, i11);
                Intent intent2 = new Intent("WVCameraFilter");
                intent2.putExtra("from-webview-id", this.mWebView.hashCode());
                C21406a.m68717b(C14319a.f42267y).m68720d(intent2);
            } catch (Throwable th2) {
                th2.printStackTrace();
                WVResult wVResult2 = new WVResult();
                wVResult2.setResult("ERROR_STARTACTIVITY");
                wVResult2.addData("msg", "ERROR_STARTACTIVITY");
                this.mCallback.error(wVResult2);
            }
        }
    }

    private void initTakePhoto(WVCallBackContext wVCallBackContext, String str) throws JSONException {
        if (this.isAlive) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j11 = jCurrentTimeMillis - this.lastAccess;
            this.lastAccess = jCurrentTimeMillis;
            if (j11 < 1000) {
                AbstractC14671l.m51739u("WVCamera", "takePhoto, call this method too frequent,  " + j11);
                return;
            }
            this.mCallback = wVCallBackContext;
            this.mParams = new UploadParams();
            try {
                JSONObject jSONObject = new JSONObject(str);
                this.mParams.type = jSONObject.optInt("type", 1);
                this.mParams.mode = jSONObject.optString(Constants.KEY_MODE);
                this.mParams.f989v = jSONObject.optString(MtopJSBridge.MtopJSParam.f38572V);
                this.mParams.bizCode = jSONObject.optString("bizCode");
                this.mParams.extraData = jSONObject.optString("extraData");
                this.mParams.extraInfo = jSONObject.optJSONObject("extraInfo");
                this.mParams.identifier = jSONObject.optString("identifier");
                this.mParams.maxSelect = jSONObject.optInt("maxSelect");
                this.mParams.mutipleSelection = jSONObject.optString("mutipleSelection");
                this.mParams.needZoom = jSONObject.optBoolean("needZoom", true);
                UploadParams uploadParams = this.mParams;
                uploadParams.isLastPic = true;
                uploadParams.needLogin = jSONObject.optBoolean("needLogin", false);
                this.mParams.needBase64 = jSONObject.optBoolean("needBase64", false);
                maxLength = jSONObject.optInt("maxLength", 1024);
                this.useCN = jSONObject.optBoolean("lang", false);
                if (jSONObject.has("localUrl")) {
                    this.mParams.localUrl = jSONObject.optString("localUrl");
                }
            } catch (Exception unused) {
                AbstractC14671l.m51722d("WVCamera", "takePhoto fail, params: " + str);
                WVResult wVResult = new WVResult();
                wVResult.setResult("HY_PARAM_ERR");
                wVResult.addData("msg", "PHOTO_INIT_ERROR ,params:" + str);
                this.mCallback.error(wVResult);
            }
        }
    }

    private boolean isHasCamaraPermission() {
        try {
            Camera.open().release();
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openCamara() throws JSONException {
        if (!isHasCamaraPermission()) {
            if (this.mCallback != null) {
                WVResult wVResult = new WVResult();
                wVResult.addData("msg", "NO_PERMISSION");
                this.mCallback.error(wVResult);
                return;
            }
            return;
        }
        AbstractC14671l.m51719a("WVCamera", "start to open system camera.");
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        this.mParams.localUrl = "//127.0.0.1/wvcache/photo.jpg?_wvcrc=1&t=" + System.currentTimeMillis();
        String strM916b = C0288a.m914c().m916b(true);
        if (strM916b == null) {
            if (this.mCallback != null) {
                WVResult wVResult2 = new WVResult();
                wVResult2.addData("msg", "NO_CACHEDIR");
                wVResult2.setResult("CAMERA_OPEN_ERROR");
                this.mCallback.error(wVResult2);
                return;
            }
            return;
        }
        File file = new File(strM916b);
        if (!file.exists()) {
            file.mkdirs();
        }
        this.mLocalPath = strM916b + File.separator + AbstractC14663d.m51687c(this.mParams.localUrl);
        Uri uriM61834c = AbstractC19262c.m61834c(this.mContext, new File(this.mLocalPath));
        if (uriM61834c == null) {
            WVResult wVResult3 = new WVResult();
            wVResult3.addData("msg", "image uri is null,check provider auth");
            wVResult3.setResult("CAMERA_OPEN_ERROR");
            this.mCallback.error(wVResult3);
            return;
        }
        intent.putExtra("output", uriM61834c);
        intent.putExtra("from", this.mWebView.hashCode());
        Context context = this.mContext;
        if (context instanceof Activity) {
            ((Activity) context).startActivityForResult(intent, WVApiPlugin.REQUEST_TAKE_PHOTO);
        }
        Intent intent2 = new Intent("WVCameraFilter");
        intent2.putExtra("from-webview-id", this.mWebView.hashCode());
        C21406a.m68717b(C14319a.f42267y).m68720d(intent2);
    }

    public static void registerMultiActivity(Class<? extends Activity> cls) {
        if (cls != null) {
            multiActivityClass = cls.getName();
        }
    }

    public static void registerMultiActivityName(String str) {
        if (str != null) {
            multiActivityClass = str;
        }
    }

    public static void registerUploadService(Class<? extends WVUploadService> cls) {
        if (cls != null) {
            uploadServiceClass = cls.getName();
        }
    }

    public static void setCameraI18nInfo(ICameraI18nInfo iCameraI18nInfo) {
        cameraI18nInfo = iCameraI18nInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void takePhotoSuccess(String str, UploadParams uploadParams) throws JSONException, ClassNotFoundException {
        Bitmap bitmapM51698b;
        Bitmap bitmapM51698b2;
        if (uploadParams.type == 1) {
            String strM916b = C0288a.m914c().m916b(true);
            if (str != null && strM916b != null && str.startsWith(strM916b)) {
                uploadParams.filePath = str;
                upload(uploadParams);
                return;
            } else {
                WVResult wVResult = new WVResult();
                wVResult.setResult("PIC_PATH_ERROR");
                wVResult.addData("msg", "PIC_PATH_ERROR");
                this.mCallback.error(wVResult);
                return;
            }
        }
        WVResult wVResult2 = new WVResult();
        wVResult2.setSuccess();
        if (!"1".equals(uploadParams.mutipleSelection)) {
            wVResult2.addData("url", uploadParams.localUrl);
            wVResult2.addData("localPath", str);
            if (uploadParams.needBase64 && (bitmapM51698b = AbstractC14666g.m51698b(str, 1024)) != null) {
                wVResult2.addData("base64Data", WVUtils.bitmapToBase64(bitmapM51698b));
            }
            AbstractC14671l.m51719a("WVCamera", "url:" + uploadParams.localUrl + " localPath:" + str);
            this.mCallback.success(wVResult2);
        } else {
            if (!uploadParams.isLastPic) {
                return;
            }
            JSONArray jSONArray = uploadParams.images;
            if (jSONArray == null) {
                wVResult2.addData("url", uploadParams.localUrl);
                wVResult2.addData("localPath", str);
                if (uploadParams.needBase64 && (bitmapM51698b2 = AbstractC14666g.m51698b(str, 1024)) != null) {
                    wVResult2.addData("base64Data", WVUtils.bitmapToBase64(bitmapM51698b2));
                }
            } else {
                wVResult2.addData("images", jSONArray);
            }
            this.mCallback.success(wVResult2);
        }
        if (AbstractC14671l.m51726h()) {
            AbstractC14671l.m51719a("WVCamera", "pic not upload and call success, retString: " + wVResult2.toJsonString());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    @android.annotation.SuppressLint({"NewApi"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void zoomPicAndCallback(java.lang.String r10, java.lang.String r11, android.taobao.windvane.jsbridge.api.WVCamera.UploadParams r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 301
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.taobao.windvane.jsbridge.api.WVCamera.zoomPicAndCallback(java.lang.String, java.lang.String, android.taobao.windvane.jsbridge.api.WVCamera$UploadParams):void");
    }

    public synchronized void confirmUploadPhoto(WVCallBackContext wVCallBackContext, String str) {
        try {
            this.mCallback = wVCallBackContext;
            UploadParams uploadParams = new UploadParams();
            try {
                JSONObject jSONObject = new JSONObject(str);
                String string = jSONObject.getString("path");
                uploadParams.identifier = jSONObject.optString("identifier");
                uploadParams.f989v = jSONObject.optString(MtopJSBridge.MtopJSParam.f38572V);
                uploadParams.bizCode = jSONObject.optString("bizCode");
                uploadParams.extraInfo = jSONObject.optJSONObject("extraInfo");
                String strM916b = C0288a.m914c().m916b(true);
                if (string == null || strM916b == null || !string.startsWith(strM916b)) {
                    wVCallBackContext.error(new WVResult("HY_PARAM_ERR"));
                } else {
                    uploadParams.filePath = string;
                    upload(uploadParams);
                }
            } catch (Exception e11) {
                AbstractC14671l.m51722d("WVCamera", "confirmUploadPhoto fail, params: " + str);
                WVResult wVResult = new WVResult();
                wVResult.setResult("HY_PARAM_ERR");
                wVResult.addData("msg", "PARAM_ERROR :" + e11.getMessage());
                wVCallBackContext.error(wVResult);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        if ("takePhoto".equals(str)) {
            try {
                AbstractC3127a.m14571b(this.mContext, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE", "android.permission.CAMERA"}).m14582h(new RunnableC0369b(wVCallBackContext, str2)).m14581g(new RunnableC0368a(wVCallBackContext)).m14578d();
                return true;
            } catch (Exception unused) {
                return true;
            }
        }
        if (!"confirmUploadPhoto".equals(str)) {
            return false;
        }
        confirmUploadPhoto(wVCallBackContext, str2);
        return true;
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public void onActivityResult(int i11, int i12, Intent intent) throws Throwable {
        String path;
        if (AbstractC14671l.m51726h()) {
            AbstractC14671l.m51719a("WVCamera", "takePhoto callback, requestCode: " + i11 + ";resultCode: " + i12);
        }
        WVResult wVResult = new WVResult();
        switch (i11) {
            case WVApiPlugin.REQUEST_TAKE_PHOTO /* 4001 */:
                if (i12 == -1) {
                    String str = this.mLocalPath;
                    zoomPicAndCallback(str, str, this.mParams);
                    break;
                } else {
                    AbstractC14671l.m51739u("WVCamera", "call takePhoto fail. resultCode: " + i12);
                    wVResult.addData("msg", "CANCELED_BY_USER");
                    this.mCallback.error(wVResult);
                    break;
                }
            case WVApiPlugin.REQUEST_PICK_PHOTO /* 4002 */:
                if (i12 != -1 || intent == null) {
                    AbstractC14671l.m51739u("WVCamera", "call pick photo fail. resultCode: " + i12);
                    wVResult.addData("msg", "CANCELED_BY_USER");
                    this.mCallback.error(wVResult);
                    break;
                } else {
                    Uri data = intent.getData();
                    if (data == null) {
                        path = null;
                    } else if ("file".equalsIgnoreCase(data.getScheme())) {
                        path = data.getPath();
                    } else {
                        String[] strArr = {"_data"};
                        Cursor cursorQuery = this.mContext.getContentResolver().query(data, strArr, null, null, null);
                        if (cursorQuery == null || !cursorQuery.moveToFirst()) {
                            AbstractC14671l.m51739u("WVCamera", "pick photo fail, Cursor is empty, imageUri: " + data.toString());
                            path = null;
                        } else {
                            String string = cursorQuery.getString(cursorQuery.getColumnIndex(strArr[0]));
                            cursorQuery.close();
                            path = string;
                        }
                    }
                    if (AbstractC19260a.m61816d(path)) {
                        UploadParams uploadParams = new UploadParams(this.mParams);
                        uploadParams.localUrl = "//127.0.0.1/wvcache/photo.jpg?_wvcrc=1&t=" + System.currentTimeMillis();
                        zoomPicAndCallback(path, C0288a.m914c().m916b(true) + File.separator + AbstractC14663d.m51687c(uploadParams.localUrl), uploadParams);
                        break;
                    } else {
                        AbstractC14671l.m51739u("WVCamera", "pick photo fail, picture not exist, picturePath: " + path);
                        break;
                    }
                }
                break;
            case 4003:
                if (intent != null && intent.getExtras() != null && intent.getExtras().get("fileList") != null) {
                    ArrayList arrayList = (ArrayList) intent.getExtras().get("fileList");
                    int size = arrayList.size();
                    if (size == 0) {
                        wVResult.addData("msg", "CANCELED_BY_USER");
                        this.mCallback.error(wVResult);
                        break;
                    } else {
                        JSONArray jSONArray = new JSONArray();
                        for (int i13 = 0; i13 < size; i13++) {
                            String str2 = (String) arrayList.get(i13);
                            if (AbstractC19260a.m61816d(str2)) {
                                UploadParams uploadParams2 = new UploadParams(this.mParams);
                                uploadParams2.localUrl = "//127.0.0.1/wvcache/photo.jpg?_wvcrc=1&t=" + System.currentTimeMillis();
                                String str3 = C0288a.m914c().m916b(true) + File.separator + AbstractC14663d.m51687c(uploadParams2.localUrl);
                                JSONObject jSONObject = new JSONObject();
                                try {
                                    jSONObject.put("url", uploadParams2.localUrl);
                                    jSONObject.put("localPath", str3);
                                    jSONArray.put(jSONObject);
                                    AbstractC14671l.m51719a("WVCamera", "url:" + uploadParams2.localUrl + " localPath:" + str3);
                                } catch (Exception e11) {
                                    e11.printStackTrace();
                                }
                                if (i13 == size - 1) {
                                    uploadParams2.images = jSONArray;
                                } else {
                                    uploadParams2.isLastPic = false;
                                }
                                zoomPicAndCallback(str2, str3, uploadParams2);
                                try {
                                    Thread.sleep(100L);
                                } catch (Exception e12) {
                                    e12.printStackTrace();
                                }
                            } else {
                                AbstractC14671l.m51739u("WVCamera", "pick photo fail, picture not exist, picturePath: " + str2);
                            }
                        }
                        break;
                    }
                } else {
                    wVResult.addData("msg", "CANCELED_BY_USER");
                    this.mCallback.error(wVResult);
                    break;
                }
                break;
        }
    }

    public synchronized void takePhoto(WVCallBackContext wVCallBackContext, String str) {
        View viewPeekDecorView;
        try {
            initTakePhoto(wVCallBackContext, str);
            Context context = this.mContext;
            if ((context instanceof Activity) && (viewPeekDecorView = ((Activity) context).getWindow().peekDecorView()) != null) {
                ((InputMethodManager) this.mContext.getSystemService("input_method")).hideSoftInputFromWindow(viewPeekDecorView.getWindowToken(), 0);
            }
            if ("camera".equals(this.mParams.mode)) {
                openCamara();
            } else if ("photo".equals(this.mParams.mode)) {
                chosePhoto();
            } else {
                try {
                    ICameraI18nInfo iCameraI18nInfo = cameraI18nInfo;
                    if (iCameraI18nInfo != null) {
                        this.mPopupMenuTags[0] = iCameraI18nInfo.getTakePictureI18n();
                        this.mPopupMenuTags[1] = cameraI18nInfo.getChooseAlbumI18n();
                    } else if (!AbstractC14664e.m51692c() && !this.useCN) {
                        String[] strArr = this.mPopupMenuTags;
                        strArr[0] = "Take pictures";
                        strArr[1] = "Select from album";
                    }
                    ICameraI18nInfo iCameraI18nInfo2 = cameraI18nInfo;
                    C15233a c15233a = new C15233a(this.mContext, this.mWebView.getView(), null, this.mPopupMenuTags, this.popupClickListener, iCameraI18nInfo2 != null ? iCameraI18nInfo2.getCancelI18n() : "");
                    this.mPopupController = c15233a;
                    c15233a.m53099i();
                } catch (Exception e11) {
                    AbstractC14671l.m51739u("WVCamera", e11.getMessage());
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public void takePhotoPlus(WVCallBackContext wVCallBackContext, String str, String str2) throws Throwable {
        if (wVCallBackContext == null || str == null || str2 == null) {
            AbstractC14671l.m51722d("WVCamera", "takePhotoPlus fail, params error");
            return;
        }
        initTakePhoto(wVCallBackContext, str2);
        this.mLocalPath = str;
        zoomPicAndCallback(str, str, this.mParams);
    }

    public void upload(UploadParams uploadParams) throws ClassNotFoundException {
        String str;
        if (this.uploadService == null && (str = uploadServiceClass) != null) {
            try {
                Class<?> cls = Class.forName(str);
                if (WVUploadService.class.isAssignableFrom(cls)) {
                    WVUploadService wVUploadService = (WVUploadService) cls.newInstance();
                    this.uploadService = wVUploadService;
                    wVUploadService.initialize(this.mContext, this.mWebView);
                }
            } catch (Exception e11) {
                AbstractC14671l.m51722d("WVCamera", "create upload service error: " + uploadServiceClass + ". " + e11.getMessage());
            }
        }
        WVUploadService wVUploadService2 = this.uploadService;
        if (wVUploadService2 != null) {
            wVUploadService2.doUpload(uploadParams, this.mCallback);
        }
    }

    /* loaded from: classes3.dex */
    public class UploadParams {
        public String bizCode;
        public String extraData;
        public JSONObject extraInfo;
        public String filePath;
        public String identifier;
        public JSONArray images;
        public boolean isLastPic;
        public String localUrl;
        public int maxSelect;
        public String mode;
        public String mutipleSelection;
        public boolean needBase64;
        public boolean needLogin;
        public boolean needZoom;
        public int type;

        /* renamed from: v */
        public String f989v;

        public UploadParams() {
            this.identifier = "";
            this.mode = "both";
            this.mutipleSelection = "0";
            this.maxSelect = 9;
            this.isLastPic = true;
            this.needZoom = true;
            this.needLogin = false;
            this.images = null;
            this.needBase64 = false;
        }

        public UploadParams(UploadParams uploadParams) {
            this.identifier = "";
            this.mode = "both";
            this.mutipleSelection = "0";
            this.maxSelect = 9;
            this.isLastPic = true;
            this.needZoom = true;
            this.needLogin = false;
            this.images = null;
            this.needBase64 = false;
            this.filePath = uploadParams.filePath;
            this.localUrl = uploadParams.localUrl;
            this.type = uploadParams.type;
            this.f989v = uploadParams.f989v;
            this.bizCode = uploadParams.bizCode;
            this.extraData = uploadParams.extraData;
            this.identifier = uploadParams.identifier;
            this.mode = uploadParams.mode;
            this.mutipleSelection = uploadParams.mutipleSelection;
            this.maxSelect = uploadParams.maxSelect;
            this.isLastPic = uploadParams.isLastPic;
            this.images = uploadParams.images;
            this.needZoom = uploadParams.needZoom;
            this.needLogin = uploadParams.needLogin;
            this.needBase64 = uploadParams.needBase64;
        }
    }
}
