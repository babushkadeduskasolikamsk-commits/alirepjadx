package com.aliexpress.framework.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Point;
import android.hardware.Camera;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Environment;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.WindowManager;
import com.aliexpress.service.utils.AbstractC8190i;
import com.taobao.tao.log.TLogConstant;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kr.AbstractC18764d;
import p315j$.util.Objects;
import p532qu.AbstractC20523e;
import p532qu.AbstractC20524f;
import p532qu.InterfaceC20519a;
import p532qu.InterfaceC20520b;
import p563rq.AbstractC20858c;

/* loaded from: classes4.dex */
public class CameraView extends SurfaceView implements SurfaceHolder.Callback {

    /* renamed from: a */
    public SurfaceHolder f24517a;

    /* renamed from: b */
    public Point f24518b;

    /* renamed from: c */
    public Point f24519c;

    /* renamed from: d */
    public Camera f24520d;

    /* renamed from: e */
    public Point f24521e;

    /* renamed from: f */
    public int f24522f;

    /* renamed from: g */
    public int f24523g;

    /* renamed from: h */
    public int f24524h;

    /* renamed from: i */
    public int f24525i;

    /* renamed from: j */
    public int f24526j;

    /* renamed from: k */
    public File f24527k;

    /* renamed from: l */
    public InterfaceC7957i f24528l;

    /* renamed from: m */
    public InterfaceC7956h f24529m;

    /* renamed from: n */
    public String f24530n;

    /* renamed from: o */
    public int f24531o;

    /* renamed from: p */
    public boolean f24532p;

    /* renamed from: q */
    public boolean f24533q;

    /* renamed from: r */
    public byte[] f24534r;

    /* renamed from: s */
    public Camera.PictureCallback f24535s;

    /* renamed from: t */
    public C7958j f24536t;

    /* renamed from: com.aliexpress.framework.widget.CameraView$a */
    public class C7949a implements Camera.PictureCallback {
        public C7949a() {
        }

        @Override // android.hardware.Camera.PictureCallback
        public void onPictureTaken(byte[] bArr, Camera camera) {
            (bArr == null ? "empty" : Integer.valueOf(bArr.length)).toString();
            CameraView.this.f24532p = false;
            CameraView.this.m29973r(bArr);
        }
    }

    /* renamed from: com.aliexpress.framework.widget.CameraView$b */
    public class C7950b implements C7958j.a {
        public C7950b() {
        }

        @Override // com.aliexpress.framework.widget.CameraView.C7958j.a
        /* renamed from: a */
        public void mo29982a() {
            CameraView.this.m29967l();
        }
    }

    /* renamed from: com.aliexpress.framework.widget.CameraView$c */
    public class C7951c implements AbstractC20524f.a {

        /* renamed from: a */
        public final /* synthetic */ byte[] f24539a;

        public C7951c(byte[] bArr) {
            this.f24539a = bArr;
        }

        @Override // p532qu.AbstractC20524f.a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public String mo552a(AbstractC20524f.b bVar) {
            return CameraView.this.m29961C(this.f24539a);
        }
    }

    /* renamed from: com.aliexpress.framework.widget.CameraView$d */
    public class C7952d implements InterfaceC20520b {
        public C7952d() {
        }

        @Override // p532qu.InterfaceC20520b
        /* renamed from: a */
        public void mo29984a(InterfaceC20519a interfaceC20519a) {
            CameraView.this.m29960B();
        }

        @Override // p532qu.InterfaceC20520b
        /* renamed from: b */
        public void mo29985b(InterfaceC20519a interfaceC20519a) {
            CameraView.this.m29959A();
            if (CameraView.this.f24528l != null) {
                CameraView.this.f24528l.mo29650a(interfaceC20519a == null ? null : (String) interfaceC20519a.get());
            }
        }
    }

    /* renamed from: com.aliexpress.framework.widget.CameraView$e */
    public class C7953e implements MediaScannerConnection.OnScanCompletedListener {
        public C7953e() {
        }

        @Override // android.media.MediaScannerConnection.OnScanCompletedListener
        public void onScanCompleted(String str, Uri uri) {
            Objects.toString(uri);
        }
    }

    /* renamed from: com.aliexpress.framework.widget.CameraView$f */
    public class C7954f implements Camera.AutoFocusCallback {

        /* renamed from: a */
        public final /* synthetic */ float f24543a;

        /* renamed from: b */
        public final /* synthetic */ float f24544b;

        public C7954f(float f11, float f12) {
            this.f24543a = f11;
            this.f24544b = f12;
        }

        @Override // android.hardware.Camera.AutoFocusCallback
        public void onAutoFocus(boolean z11, Camera camera) {
            if (CameraView.this.f24529m != null) {
                CameraView.this.f24529m.mo29651a(z11, (int) this.f24543a, (int) this.f24544b);
                CameraView.this.f24536t.m29989c();
            }
        }
    }

    /* renamed from: com.aliexpress.framework.widget.CameraView$g */
    public class C7955g implements Comparator {
        public C7955g() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Camera.Size size, Camera.Size size2) {
            int i11 = size.height * size.width;
            int i12 = size2.height * size2.width;
            if (i12 < i11) {
                return -1;
            }
            return i12 > i11 ? 1 : 0;
        }
    }

    /* renamed from: com.aliexpress.framework.widget.CameraView$h */
    public interface InterfaceC7956h {
        /* renamed from: a */
        void mo29651a(boolean z11, int i11, int i12);
    }

    /* renamed from: com.aliexpress.framework.widget.CameraView$i */
    public interface InterfaceC7957i {
        /* renamed from: a */
        void mo29650a(String str);
    }

    /* renamed from: com.aliexpress.framework.widget.CameraView$j */
    public static class C7958j implements SensorEventListener {

        /* renamed from: a */
        public SensorManager f24547a;

        /* renamed from: b */
        public Sensor f24548b;

        /* renamed from: c */
        public int f24549c;

        /* renamed from: d */
        public int f24550d;

        /* renamed from: e */
        public int f24551e;

        /* renamed from: f */
        public long f24552f;

        /* renamed from: g */
        public boolean f24553g;

        /* renamed from: h */
        public boolean f24554h;

        /* renamed from: i */
        public int f24555i;

        /* renamed from: j */
        public a f24556j;

        /* renamed from: com.aliexpress.framework.widget.CameraView$j$a */
        public interface a {
            /* renamed from: a */
            void mo29982a();
        }

        /* renamed from: a */
        public void m29987a() {
            Sensor sensor;
            if (this.f24556j == null || (sensor = this.f24548b) == null) {
                return;
            }
            this.f24554h = true;
            this.f24553g = false;
            this.f24555i = 1;
            this.f24549c = 0;
            this.f24550d = 0;
            this.f24551e = 0;
            this.f24547a.registerListener(this, sensor, 3);
        }

        /* renamed from: b */
        public void m29988b() {
            Sensor sensor;
            if (this.f24556j == null || (sensor = this.f24548b) == null) {
                return;
            }
            this.f24547a.unregisterListener(this, sensor);
            this.f24554h = false;
            this.f24553g = false;
        }

        /* renamed from: c */
        public void m29989c() {
            this.f24553g = false;
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i11) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            Sensor sensor = sensorEvent.sensor;
            if (sensor == null || this.f24553g || sensor.getType() != 1) {
                return;
            }
            float[] fArr = sensorEvent.values;
            int i11 = (int) fArr[0];
            int i12 = (int) fArr[1];
            int i13 = (int) fArr[2];
            long jCurrentTimeMillis = System.currentTimeMillis();
            int iAbs = Math.abs(this.f24549c - i11);
            int iAbs2 = Math.abs(this.f24550d - i12);
            int iAbs3 = Math.abs(this.f24551e - i13);
            if (Math.sqrt((iAbs * iAbs) + (iAbs2 * iAbs2) + (iAbs3 * iAbs3)) > 1.4d) {
                this.f24555i = 2;
                this.f24552f = jCurrentTimeMillis;
            } else if (this.f24555i == 2 && jCurrentTimeMillis - this.f24552f > 500 && !this.f24553g) {
                this.f24553g = true;
                this.f24556j.mo29982a();
                this.f24555i = 1;
            }
            this.f24549c = i11;
            this.f24550d = i12;
            this.f24551e = i13;
        }

        public C7958j(Context context, a aVar) {
            this.f24552f = 0L;
            this.f24553g = false;
            this.f24554h = false;
            this.f24555i = 1;
            SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
            this.f24547a = sensorManager;
            if (sensorManager != null) {
                this.f24548b = sensorManager.getDefaultSensor(1);
                this.f24556j = aVar;
            }
        }
    }

    public CameraView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f24522f = 0;
        this.f24523g = 90;
        this.f24527k = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES);
        this.f24528l = null;
        this.f24529m = null;
        this.f24530n = TLogConstant.TLOG_MODULE_OFF;
        this.f24531o = 0;
        this.f24532p = false;
        this.f24533q = false;
        this.f24534r = new byte[0];
        this.f24535s = new C7949a();
        this.f24536t = new C7958j(getContext(), new C7950b());
        m29965j(context);
    }

    private Camera.Parameters getCameraParam() {
        Camera camera;
        try {
            synchronized (this.f24534r) {
                try {
                    if (!this.f24533q || (camera = this.f24520d) == null) {
                        return null;
                    }
                    return camera.getParameters();
                } finally {
                }
            }
        } catch (Exception e11) {
            AbstractC8190i.m30866d("", e11, new Object[0]);
            return null;
        }
    }

    private int getDisplayDeviceRotateDegree() {
        int i11 = this.f24522f;
        if (i11 == 0) {
            return 0;
        }
        if (i11 == 1) {
            return 90;
        }
        if (i11 != 2) {
            return i11 != 3 ? 0 : 270;
        }
        return 180;
    }

    /* renamed from: A */
    public final void m29959A() {
        Camera camera = this.f24520d;
        if (camera != null) {
            try {
                camera.startPreview();
                this.f24536t.m29987a();
            } catch (Exception e11) {
                AbstractC8190i.m30866d("", e11, new Object[0]);
            }
        }
    }

    /* renamed from: B */
    public final void m29960B() {
        Camera camera = this.f24520d;
        if (camera != null) {
            try {
                camera.stopPreview();
                this.f24536t.m29988b();
            } catch (Exception e11) {
                AbstractC8190i.m30866d("", e11, new Object[0]);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* renamed from: C */
    public final String m29961C(byte[] bArr) throws IOException {
        if (bArr == 0 || bArr.length == 0) {
            Log.e("CameraView", "data can not be null");
            return null;
        }
        try {
            try {
                if (bArr.length > 1920000) {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inSampleSize = 2;
                    bArr = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
                } else {
                    bArr = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
                }
            } catch (OutOfMemoryError unused) {
                BitmapFactory.Options options2 = new BitmapFactory.Options();
                options2.inSampleSize = 4;
                bArr = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options2);
            }
        } catch (OutOfMemoryError unused2) {
            BitmapFactory.Options options3 = new BitmapFactory.Options();
            options3.inSampleSize = 2;
            bArr = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options3);
        }
        if (bArr == 0) {
            Log.e("CameraView", "bitmap decode failed");
            return null;
        }
        Bitmap bitmapM29977v = m29977v(bArr, this.f24523g);
        if (bitmapM29977v == null) {
            Log.e("CameraView", "rotation bitmap failed");
            return null;
        }
        if (getFacing() == 1 && (bitmapM29977v = m29978w(bitmapM29977v, -1.0f, 1.0f)) == null) {
            Log.e("CameraView", "scale bitmap failed");
            return null;
        }
        File file = new File(this.f24527k, "ae_" + System.currentTimeMillis() + ".jpg");
        try {
            this.f24527k.mkdirs();
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
            bitmapM29977v.compress(Bitmap.CompressFormat.JPEG, 100, bufferedOutputStream);
            bufferedOutputStream.flush();
            bufferedOutputStream.close();
            MediaScannerConnection.scanFile(getContext(), new String[]{file.toString()}, null, new C7953e());
        } catch (IOException unused3) {
            file.toString();
        }
        return file.getAbsolutePath();
    }

    /* renamed from: D */
    public void m29962D() throws IOException {
        if (this.f24524h < 2) {
            return;
        }
        m29976u();
        Camera cameraOpen = Camera.open((this.f24525i + 1) % this.f24524h);
        this.f24520d = cameraOpen;
        this.f24525i = (this.f24525i + 1) % this.f24524h;
        try {
            cameraOpen.setPreviewDisplay(this.f24517a);
        } catch (IOException e11) {
            Log.e("CameraView", "IOException caused by setPreviewDisplay()", e11);
        }
        m29980y();
        Camera.Parameters cameraParam = getCameraParam();
        if (cameraParam == null) {
            return;
        }
        cameraParam.setFlashMode(this.f24530n);
        m29964F(cameraParam);
        Point point = this.f24518b;
        if (point != null) {
            cameraParam.setPreviewSize(point.x, point.y);
        }
        Point point2 = this.f24519c;
        if (point2 != null) {
            cameraParam.setPictureSize(point2.x, point2.y);
        }
        cameraParam.setPictureFormat(256);
        m29979x(this.f24525i, this.f24520d);
        m29981z(this.f24520d, cameraParam);
        m29959A();
    }

    /* renamed from: E */
    public void m29963E() {
        if (this.f24520d == null) {
            Log.e("CameraView", "mCamera null");
            return;
        }
        try {
            if (this.f24532p) {
                Log.e("CameraView", "camera busy..");
            } else {
                this.f24532p = true;
                this.f24520d.takePicture(null, null, this.f24535s);
            }
        } catch (Exception unused) {
            this.f24532p = false;
        }
    }

    /* renamed from: F */
    public final void m29964F(Camera.Parameters parameters) {
        this.f24518b = m29972q(parameters, this.f24521e);
        this.f24519c = m29971p(parameters, this.f24521e);
    }

    public Camera getCamera() {
        return this.f24520d;
    }

    public int getFacing() {
        return this.f24531o;
    }

    public String getFlashMode() {
        return this.f24530n;
    }

    public int getFlashRes() {
        return this.f24530n.equals("on") ? AbstractC20858c.f61741i : this.f24530n.equals(TLogConstant.TLOG_MODULE_OFF) ? AbstractC20858c.f61740h : this.f24530n.equals("auto") ? AbstractC20858c.f61739g : AbstractC20858c.f61740h;
    }

    public int getNumberOfCameras() {
        return this.f24524h;
    }

    /* renamed from: j */
    public final void m29965j(Context context) {
        SurfaceHolder holder = getHolder();
        this.f24517a = holder;
        holder.setType(3);
        this.f24517a.addCallback(this);
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        this.f24521e = new Point(defaultDisplay.getWidth(), defaultDisplay.getHeight());
        this.f24522f = defaultDisplay.getRotation();
        this.f24524h = Camera.getNumberOfCameras();
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        for (int i11 = 0; i11 < this.f24524h; i11++) {
            Camera.getCameraInfo(i11, cameraInfo);
            if (cameraInfo.facing == 0) {
                this.f24526j = i11;
            }
        }
    }

    /* renamed from: k */
    public void m29966k(float f11, float f12) {
        Camera camera = this.f24520d;
        if (camera == null) {
            Log.e("CameraView", "mCamera null");
            return;
        }
        try {
            camera.cancelAutoFocus();
            this.f24520d.autoFocus(new C7954f(f11, f12));
        } catch (Exception e11) {
            AbstractC8190i.m30866d("", e11, new Object[0]);
        }
    }

    /* renamed from: l */
    public final void m29967l() {
        if (getResources() == null || getResources().getDisplayMetrics() == null) {
            return;
        }
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        m29966k(displayMetrics.widthPixels / 2, displayMetrics.heightPixels / 2);
    }

    /* renamed from: m */
    public final Point m29968m(Camera.Parameters parameters, Point point) {
        Point pointM29969n = m29969n(new ArrayList(parameters.getSupportedPictureSizes()), point);
        if (pointM29969n == null) {
            Camera.Size pictureSize = parameters.getPictureSize();
            pointM29969n = new Point(pictureSize.width, pictureSize.height);
            pointM29969n.toString();
        }
        pointM29969n.toString();
        return pointM29969n;
    }

    /* renamed from: n */
    public final Point m29969n(List list, Point point) {
        Collections.sort(list, new C7955g());
        int i11 = point.x;
        int i12 = point.y;
        float f11 = i11 / i12;
        int i13 = i11 * i12;
        Iterator it = list.iterator();
        Point point2 = null;
        float f12 = Float.POSITIVE_INFINITY;
        int i14 = Integer.MAX_VALUE;
        while (it.hasNext()) {
            Camera.Size size = (Camera.Size) it.next();
            int i15 = size.width;
            int i16 = size.height;
            int i17 = i15 * i16;
            if (i17 >= 150400 && i17 <= 2073600 && i17 <= i13) {
                boolean z11 = i15 > i16;
                int i18 = z11 ? i16 : i15;
                int i19 = z11 ? i15 : i16;
                if (i18 == point.x && i19 == point.y) {
                    Point point3 = new Point(i15, i16);
                    point3.toString();
                    return point3;
                }
                float fAbs = Math.abs((i18 / i19) - f11);
                int iAbs = Math.abs(i18 - point.x) + Math.abs(i19 - point.y);
                if (fAbs < f12 || (fAbs == f12 && iAbs < i14)) {
                    point2 = new Point(i15, i16);
                    i14 = iAbs;
                    f12 = fAbs;
                }
            }
        }
        Objects.toString(point2);
        return point2;
    }

    /* renamed from: o */
    public final Point m29970o(Camera.Parameters parameters, Point point) {
        Point pointM29969n = m29969n(new ArrayList(parameters.getSupportedPreviewSizes()), point);
        if (pointM29969n == null) {
            Camera.Size previewSize = parameters.getPreviewSize();
            pointM29969n = new Point(previewSize.width, previewSize.height);
            pointM29969n.toString();
        }
        pointM29969n.toString();
        return pointM29969n;
    }

    /* renamed from: p */
    public final Point m29971p(Camera.Parameters parameters, Point point) {
        Point pointM29968m = m29968m(parameters, point);
        return pointM29968m == null ? new Point((point.x >> 3) << 3, (point.y >> 3) << 3) : pointM29968m;
    }

    /* renamed from: q */
    public final Point m29972q(Camera.Parameters parameters, Point point) {
        String str = parameters.get("preview-size-values");
        if (str == null) {
            str = parameters.get("preview-size-value");
        }
        Point pointM29970o = str != null ? m29970o(parameters, point) : null;
        return pointM29970o == null ? new Point((point.x >> 3) << 3, (point.y >> 3) << 3) : pointM29970o;
    }

    /* renamed from: r */
    public final void m29973r(byte[] bArr) {
        AbstractC20523e.m65574b().mo65567b(new C7951c(bArr), new C7952d(), true);
    }

    /* renamed from: s */
    public void m29974s() {
        if (AbstractC18764d.m60389f(this.f24530n)) {
            return;
        }
        if (this.f24530n.equals(TLogConstant.TLOG_MODULE_OFF)) {
            setFlashMode("on");
        } else if (this.f24530n.equals("on")) {
            setFlashMode("auto");
        } else if (this.f24530n.equals("auto")) {
            setFlashMode(TLogConstant.TLOG_MODULE_OFF);
        }
    }

    public void setFlashMode(String str) {
        Camera.Parameters cameraParam;
        if (AbstractC18764d.m60389f(str) || this.f24520d == null || (cameraParam = getCameraParam()) == null) {
            return;
        }
        List<String> supportedFlashModes = cameraParam.getSupportedFlashModes();
        String flashMode = cameraParam.getFlashMode();
        if (supportedFlashModes == null) {
            return;
        }
        supportedFlashModes.toString();
        if (!str.equals(flashMode)) {
            if (supportedFlashModes.contains(str)) {
                cameraParam.setFlashMode(str);
                m29981z(this.f24520d, cameraParam);
            } else {
                Log.e("CameraView", "FLASH_MODE_OFF not supported");
            }
        }
        this.f24530n = str;
    }

    public void setOnAutoFocusListener(InterfaceC7956h interfaceC7956h) {
        this.f24529m = interfaceC7956h;
    }

    public void setOnTakePhotoListener(InterfaceC7957i interfaceC7957i) {
        this.f24528l = interfaceC7957i;
    }

    public void setOrientation(Context context) {
        this.f24522f = ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRotation();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i11, int i12, int i13) throws IOException {
        Camera camera = this.f24520d;
        if (camera == null) {
            Log.e("CameraView", "camera not ready!");
            return;
        }
        try {
            camera.setPreviewDisplay(this.f24517a);
        } catch (Exception e11) {
            AbstractC8190i.m30866d("", e11, new Object[0]);
        }
        Camera.Parameters cameraParam = getCameraParam();
        if (cameraParam == null) {
            return;
        }
        m29964F(cameraParam);
        Point point = this.f24518b;
        cameraParam.setPreviewSize(point.x, point.y);
        Point point2 = this.f24519c;
        cameraParam.setPictureSize(point2.x, point2.y);
        cameraParam.setPictureFormat(256);
        cameraParam.setFlashMode(this.f24530n);
        m29979x(this.f24526j, this.f24520d);
        m29981z(this.f24520d, cameraParam);
        try {
            this.f24520d.startPreview();
            this.f24536t.m29987a();
        } catch (Throwable th2) {
            AbstractC8190i.m30866d("", th2, new Object[0]);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        m29960B();
    }

    /* renamed from: t */
    public void m29975t() {
        m29976u();
        try {
            this.f24520d = Camera.open(this.f24526j);
            m29980y();
        } catch (Exception unused) {
            Log.e("CameraView", "camera open failed");
        }
        this.f24525i = this.f24526j;
    }

    /* renamed from: u */
    public void m29976u() {
        synchronized (this.f24534r) {
            try {
                this.f24533q = false;
                this.f24531o = 0;
                if (this.f24520d != null) {
                    m29960B();
                    this.f24520d.release();
                    this.f24520d = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: v */
    public final Bitmap m29977v(Bitmap bitmap, int i11) {
        Matrix matrix = new Matrix();
        matrix.setRotate(i11, bitmap.getWidth(), bitmap.getHeight());
        try {
            return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, false);
        } catch (OutOfMemoryError unused) {
            return null;
        }
    }

    /* renamed from: w */
    public final Bitmap m29978w(Bitmap bitmap, float f11, float f12) {
        Matrix matrix = new Matrix();
        matrix.setScale(f11, f12);
        try {
            return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        } catch (OutOfMemoryError unused) {
            return null;
        }
    }

    /* renamed from: x */
    public final void m29979x(int i11, Camera camera) {
        int i12;
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        Camera.getCameraInfo(i11, cameraInfo);
        int displayDeviceRotateDegree = getDisplayDeviceRotateDegree();
        if (cameraInfo.facing == 1) {
            int i13 = (cameraInfo.orientation + displayDeviceRotateDegree) % 360;
            this.f24523g = i13;
            i12 = (360 - i13) % 360;
        } else {
            i12 = ((cameraInfo.orientation - displayDeviceRotateDegree) + 360) % 360;
            this.f24523g = i12;
        }
        try {
            camera.setDisplayOrientation(i12);
        } catch (Exception unused) {
        }
        this.f24531o = cameraInfo.facing;
    }

    /* renamed from: y */
    public final void m29980y() {
        synchronized (this.f24534r) {
            this.f24533q = true;
        }
    }

    /* renamed from: z */
    public final void m29981z(Camera camera, Camera.Parameters parameters) {
        try {
            camera.setParameters(parameters);
        } catch (Exception e11) {
            AbstractC8190i.m30866d("", e11, new Object[0]);
        }
    }

    public CameraView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f24522f = 0;
        this.f24523g = 90;
        this.f24527k = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES);
        this.f24528l = null;
        this.f24529m = null;
        this.f24530n = TLogConstant.TLOG_MODULE_OFF;
        this.f24531o = 0;
        this.f24532p = false;
        this.f24533q = false;
        this.f24534r = new byte[0];
        this.f24535s = new C7949a();
        this.f24536t = new C7958j(getContext(), new C7950b());
        m29965j(context);
    }
}
