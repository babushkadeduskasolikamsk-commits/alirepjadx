package com.aliexpress.component.photopicker.crop;

import android.content.ContentResolver;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.opengl.GLES10;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.aliexpress.component.photopicker.crop.AbstractActivityC7911d;
import com.aliexpress.component.photopicker.crop.ImageViewTouchBase;
import com.aliexpress.service.utils.AbstractC8190i;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.CountDownLatch;
import p436nq.AbstractC19500g;
import p436nq.AbstractC19501h;
import p436nq.AbstractC19502i;
import p563rq.AbstractC20861f;
import p599s3.C21406a;

/* loaded from: classes4.dex */
public class CropActivity extends AbstractActivityC7911d {

    /* renamed from: F */
    public int f24281F;

    /* renamed from: G */
    public int f24282G;

    /* renamed from: H */
    public int f24283H;

    /* renamed from: I */
    public int f24284I;

    /* renamed from: J */
    public int f24285J;

    /* renamed from: K */
    public Uri f24286K;

    /* renamed from: L */
    public Uri f24287L;

    /* renamed from: M */
    public String f24288M;

    /* renamed from: N */
    public boolean f24289N;

    /* renamed from: O */
    public boolean f24290O;

    /* renamed from: P */
    public int f24291P;

    /* renamed from: Q */
    public C7912e f24292Q;

    /* renamed from: R */
    public CropImageView f24293R;

    /* renamed from: S */
    public HighlightView f24294S;

    /* renamed from: V */
    public boolean f24295V;

    /* renamed from: W */
    public Rect f24296W;

    /* renamed from: X */
    public TextView f24297X;

    /* renamed from: E */
    public final Handler f24280E = new Handler();

    /* renamed from: Y */
    public int f24298Y = 1;

    /* renamed from: com.aliexpress.component.photopicker.crop.CropActivity$a */
    public class C7899a implements ImageViewTouchBase.InterfaceC7907b {
        public C7899a() {
        }

        @Override // com.aliexpress.component.photopicker.crop.ImageViewTouchBase.InterfaceC7907b
        /* renamed from: a */
        public void mo29707a(Bitmap bitmap) {
            bitmap.recycle();
        }
    }

    /* renamed from: com.aliexpress.component.photopicker.crop.CropActivity$b */
    public class ViewOnClickListenerC7900b implements View.OnClickListener {
        public ViewOnClickListenerC7900b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CropActivity.this.m29691D2();
        }
    }

    /* renamed from: com.aliexpress.component.photopicker.crop.CropActivity$c */
    public class ViewOnClickListenerC7901c implements View.OnClickListener {
        public ViewOnClickListenerC7901c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            CropActivity.this.m29692E2();
        }
    }

    /* renamed from: com.aliexpress.component.photopicker.crop.CropActivity$d */
    public class RunnableC7902d implements Runnable {

        /* renamed from: com.aliexpress.component.photopicker.crop.CropActivity$d$a */
        public class a implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ CountDownLatch f24303a;

            public a(CountDownLatch countDownLatch) {
                this.f24303a = countDownLatch;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (CropActivity.this.f24293R.getScale() == 1.0f) {
                    CropActivity.this.f24293R.m29738b();
                }
                this.f24303a.countDown();
            }
        }

        public RunnableC7902d() {
        }

        @Override // java.lang.Runnable
        public void run() throws InterruptedException {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            CropActivity.this.f24280E.post(new a(countDownLatch));
            try {
                countDownLatch.await();
                new C7905g().m29709b();
            } catch (InterruptedException e11) {
                throw new RuntimeException(e11);
            }
        }
    }

    /* renamed from: com.aliexpress.component.photopicker.crop.CropActivity$e */
    public class RunnableC7903e implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Bitmap f24305a;

        /* renamed from: b */
        public final /* synthetic */ Uri f24306b;

        public RunnableC7903e(Bitmap bitmap, Uri uri) {
            this.f24305a = bitmap;
            this.f24306b = uri;
        }

        @Override // java.lang.Runnable
        public void run() throws IOException {
            CropActivity.this.m29694G2(this.f24305a, this.f24306b);
        }
    }

    /* renamed from: com.aliexpress.component.photopicker.crop.CropActivity$f */
    public class RunnableC7904f implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Bitmap f24308a;

        public RunnableC7904f(Bitmap bitmap) {
            this.f24308a = bitmap;
        }

        @Override // java.lang.Runnable
        public void run() {
            CropActivity.this.f24293R.mo29711e();
            this.f24308a.recycle();
        }
    }

    /* renamed from: com.aliexpress.component.photopicker.crop.CropActivity$g */
    public class C7905g {

        /* renamed from: com.aliexpress.component.photopicker.crop.CropActivity$g$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C7905g.this.m29710c();
                CropActivity.this.f24293R.invalidate();
                if (CropActivity.this.f24293R.f24312l.size() == 1) {
                    CropActivity cropActivity = CropActivity.this;
                    cropActivity.f24294S = (HighlightView) cropActivity.f24293R.f24312l.get(0);
                    CropActivity.this.f24294S.m29734r(true);
                }
            }
        }

        /* renamed from: b */
        public void m29709b() {
            CropActivity.this.f24280E.post(new a());
        }

        /* renamed from: c */
        public final void m29710c() {
            int i11;
            RectF rectF;
            if (CropActivity.this.f24292Q == null) {
                return;
            }
            HighlightView highlightView = new HighlightView(CropActivity.this.f24293R);
            int iM29768e = CropActivity.this.f24292Q.m29768e();
            int iM29765b = CropActivity.this.f24292Q.m29765b();
            boolean z11 = false;
            Rect rect = new Rect(0, 0, iM29768e, iM29765b);
            if (CropActivity.this.f24296W != null) {
                rectF = new RectF(CropActivity.this.f24296W.left / CropActivity.this.f24291P, CropActivity.this.f24296W.top / CropActivity.this.f24291P, CropActivity.this.f24296W.right / CropActivity.this.f24291P, CropActivity.this.f24296W.bottom / CropActivity.this.f24291P);
            } else {
                int iMin = (Math.min(iM29768e, iM29765b) * 4) / 5;
                if (CropActivity.this.f24281F == 0 || CropActivity.this.f24282G == 0) {
                    i11 = iMin;
                } else if (CropActivity.this.f24281F > CropActivity.this.f24282G) {
                    i11 = (CropActivity.this.f24282G * iMin) / CropActivity.this.f24281F;
                } else {
                    i11 = iMin;
                    iMin = (CropActivity.this.f24281F * iMin) / CropActivity.this.f24282G;
                }
                rectF = new RectF((iM29768e - iMin) / 2, (iM29765b - i11) / 2, r1 + iMin, r2 + i11);
            }
            Matrix unrotatedMatrix = CropActivity.this.f24293R.getUnrotatedMatrix();
            if (CropActivity.this.f24281F != 0 && CropActivity.this.f24282G != 0) {
                z11 = true;
            }
            highlightView.m29736t(unrotatedMatrix, rect, rectF, z11);
            CropActivity.this.f24293R.m29716p(highlightView);
        }

        public C7905g() {
        }
    }

    /* renamed from: A2 */
    public final int m29688A2() {
        int[] iArr = new int[1];
        GLES10.glGetIntegerv(3379, iArr, 0);
        return iArr[0];
    }

    /* renamed from: B2 */
    public boolean m29689B2() {
        return this.f24290O;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.net.Uri] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.io.Closeable] */
    /* renamed from: C2 */
    public final void m29690C2() throws Throwable {
        Throwable th2;
        InputStream inputStreamOpenInputStream;
        OutOfMemoryError e11;
        IOException e12;
        Intent intent = getIntent();
        Bundle extras = intent.getExtras();
        if (extras != null) {
            this.f24281F = extras.getInt("aspect_x");
            this.f24282G = extras.getInt("aspect_y");
            this.f24283H = extras.getInt("max_x");
            this.f24284I = extras.getInt("max_y");
            this.f24287L = (Uri) extras.getParcelable("output");
            this.f24296W = (Rect) extras.getParcelable("crop_pos");
            this.f24295V = extras.getBoolean("justCropPos");
            this.f24288M = extras.getString("title tip");
            this.f24289N = extras.getBoolean("resume to take photo", false);
        }
        Uri data = intent.getData();
        this.f24286K = data;
        if (data != null) {
            ContentResolver contentResolver = getContentResolver();
            ?? r12 = this.f24286K;
            this.f24285J = AbstractC7910c.m29754c(AbstractC7910c.m29755d(this, contentResolver, r12));
            try {
                try {
                    this.f24291P = m29703w2(this.f24286K);
                    inputStreamOpenInputStream = getContentResolver().openInputStream(this.f24286K);
                } catch (IOException e13) {
                    inputStreamOpenInputStream = null;
                    e12 = e13;
                } catch (OutOfMemoryError e14) {
                    inputStreamOpenInputStream = null;
                    e11 = e14;
                } catch (Throwable th3) {
                    r12 = 0;
                    th2 = th3;
                    AbstractC7910c.m29752a(r12);
                    throw th2;
                }
                try {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inSampleSize = this.f24291P;
                    this.f24292Q = new C7912e(BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options), this.f24285J);
                    AbstractC7910c.m29752a(inputStreamOpenInputStream);
                } catch (IOException e15) {
                    e12 = e15;
                    AbstractC8190i.m30866d("Error reading image: " + e12.getMessage(), e12, new Object[0]);
                    AbstractC7910c.m29752a(inputStreamOpenInputStream);
                } catch (OutOfMemoryError e16) {
                    e11 = e16;
                    AbstractC8190i.m30866d("OOM reading image: " + e11.getMessage(), e11, new Object[0]);
                    m29695H2(e11);
                    AbstractC7910c.m29752a(inputStreamOpenInputStream);
                }
            } catch (Throwable th4) {
                th2 = th4;
                AbstractC7910c.m29752a(r12);
                throw th2;
            }
        }
    }

    /* renamed from: D2 */
    public final void m29691D2() {
        if (!this.f24289N) {
            Intent intent = new Intent();
            intent.setAction("crop.action.cancel");
            setResult(0);
            C21406a.m68717b(getApplicationContext()).m68720d(intent);
            finish();
            return;
        }
        Intent intent2 = new Intent();
        intent2.putExtra("resume to take photo", true);
        intent2.setAction("crop.action.ok");
        setResult(-1, intent2);
        C21406a.m68717b(getApplicationContext()).m68720d(intent2);
        finish();
    }

    /* renamed from: E2 */
    public final void m29692E2() throws Throwable {
        int i11;
        HighlightView highlightView = this.f24294S;
        if (highlightView == null || this.f24290O) {
            return;
        }
        this.f24290O = true;
        Rect rectM29725i = highlightView.m29725i(this.f24291P);
        if (this.f24295V) {
            setResult(-1, new Intent().putExtra("outputRect", rectM29725i));
            finish();
            return;
        }
        int iWidth = rectM29725i.width();
        int iHeight = rectM29725i.height();
        int i12 = this.f24283H;
        if (i12 > 0 && (i11 = this.f24284I) > 0 && (iWidth > i12 || iHeight > i11)) {
            float f11 = iWidth / iHeight;
            if (i12 / i11 > f11) {
                iWidth = (int) ((i11 * f11) + 0.5f);
                iHeight = i11;
            } else {
                iHeight = (int) ((i12 / f11) + 0.5f);
                iWidth = i12;
            }
        }
        try {
            Bitmap bitmapM29705y2 = m29705y2(rectM29725i, iWidth, iHeight);
            if (bitmapM29705y2 != null) {
                this.f24293R.mo29714m(new C7912e(bitmapM29705y2, this.f24285J), true);
                this.f24293R.m29738b();
                this.f24293R.f24312l.clear();
            }
            m29693F2(bitmapM29705y2, this.f24287L);
        } catch (IllegalArgumentException e11) {
            m29695H2(e11);
            finish();
        }
    }

    /* renamed from: F2 */
    public final void m29693F2(Bitmap bitmap, Uri uri) {
        if (bitmap != null) {
            AbstractC7910c.m29758g(this, null, getResources().getString(AbstractC20861f.f61784v), new RunnableC7903e(bitmap, uri), this.f24280E);
        } else {
            finish();
        }
    }

    /* renamed from: G2 */
    public final void m29694G2(Bitmap bitmap, Uri uri) throws IOException {
        if (uri != null) {
            OutputStream outputStreamOpenOutputStream = null;
            try {
                try {
                    outputStreamOpenOutputStream = getContentResolver().openOutputStream(uri);
                    if (outputStreamOpenOutputStream != null) {
                        bitmap.compress(Bitmap.CompressFormat.JPEG, 90, outputStreamOpenOutputStream);
                    }
                } catch (IOException e11) {
                    m29695H2(e11);
                    AbstractC8190i.m30866d("Cannot open file: " + uri, e11, new Object[0]);
                }
                AbstractC7910c.m29753b(AbstractC7910c.m29755d(this, getContentResolver(), this.f24286K), AbstractC7910c.m29755d(this, getContentResolver(), uri));
                m29696I2(uri);
                finish();
                synchronized (this) {
                    try {
                        int i11 = this.f24298Y + 1;
                        this.f24298Y = i11;
                        if (i11 == 2) {
                            this.f24280E.post(new RunnableC7904f(bitmap));
                        }
                    } finally {
                    }
                }
            } finally {
                AbstractC7910c.m29752a(outputStreamOpenOutputStream);
            }
        }
    }

    /* renamed from: H2 */
    public final void m29695H2(Throwable th2) {
        Intent intent = new Intent();
        intent.putExtra("error", th2);
        intent.setAction("crop.action.error");
        setResult(-1, intent);
        C21406a.m68717b(getApplicationContext()).m68720d(intent);
    }

    /* renamed from: I2 */
    public final void m29696I2(Uri uri) {
        Intent intent = new Intent();
        intent.putExtra("outputRect", uri);
        intent.setAction("crop.action.ok");
        setResult(-1, intent);
        C21406a.m68717b(getApplicationContext()).m68720d(intent);
    }

    /* renamed from: J2 */
    public final void m29697J2() {
        setContentView(AbstractC19501h.f57260a);
        this.f24297X = (TextView) findViewById(AbstractC19500g.f57232P);
        CropImageView cropImageView = (CropImageView) findViewById(AbstractC19500g.f57243j);
        this.f24293R = cropImageView;
        cropImageView.f24314n = this;
        cropImageView.setRecycler(new C7899a());
        findViewById(AbstractC19500g.f57240g).setOnClickListener(new ViewOnClickListenerC7900b());
        findViewById(AbstractC19500g.f57241h).setOnClickListener(new ViewOnClickListenerC7901c());
    }

    /* renamed from: K2 */
    public final void m29698K2() {
        requestWindowFeature(1);
        getWindow().clearFlags(67108864);
    }

    /* renamed from: L2 */
    public final void m29699L2() {
        if (isFinishing()) {
            return;
        }
        this.f24293R.mo29714m(this.f24292Q, true);
        AbstractC7910c.m29758g(this, null, " ", new RunnableC7902d(), this.f24280E);
    }

    @Override // com.aliexpress.component.photopicker.crop.AbstractActivityC7911d
    /* renamed from: h2 */
    public /* bridge */ /* synthetic */ void mo29700h2(AbstractActivityC7911d.b bVar) {
        super.mo29700h2(bVar);
    }

    @Override // com.aliexpress.component.photopicker.crop.AbstractActivityC7911d
    /* renamed from: i2 */
    public /* bridge */ /* synthetic */ void mo29701i2(AbstractActivityC7911d.b bVar) {
        super.mo29701i2(bVar);
    }

    @Override // com.aliexpress.component.photopicker.crop.AbstractActivityC7911d, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Throwable {
        super.onCreate(bundle);
        m29698K2();
        m29697J2();
        m29690C2();
        m29702v2();
        if (this.f24292Q == null) {
            finish();
        } else {
            m29699L2();
        }
    }

    @Override // com.aliexpress.component.photopicker.crop.AbstractActivityC7911d, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C7912e c7912e = this.f24292Q;
        if (c7912e != null) {
            c7912e.m29770g();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onSearchRequested() {
        return false;
    }

    /* renamed from: v2 */
    public final void m29702v2() {
        if (!TextUtils.isEmpty(this.f24288M)) {
            this.f24297X.setText(this.f24288M);
        }
        if (this.f24289N) {
            ((TextView) findViewById(AbstractC19500g.f57231O)).setText(AbstractC19502i.f57272e);
        }
    }

    /* renamed from: w2 */
    public final int m29703w2(Uri uri) throws Throwable {
        InputStream inputStreamOpenInputStream;
        BitmapFactory.Options options = new BitmapFactory.Options();
        int i11 = 1;
        options.inJustDecodeBounds = true;
        InputStream inputStream = null;
        try {
            inputStreamOpenInputStream = getContentResolver().openInputStream(uri);
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
            AbstractC7910c.m29752a(inputStreamOpenInputStream);
            int iM29706z2 = m29706z2();
            while (true) {
                if (options.outHeight / i11 <= iM29706z2 && options.outWidth / i11 <= iM29706z2) {
                    return i11;
                }
                i11 <<= 1;
            }
        } catch (Throwable th3) {
            th = th3;
            inputStream = inputStreamOpenInputStream;
            AbstractC7910c.m29752a(inputStream);
            throw th;
        }
    }

    /* renamed from: x2 */
    public final void m29704x2() {
        this.f24293R.mo29711e();
        C7912e c7912e = this.f24292Q;
        if (c7912e != null) {
            c7912e.m29770g();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: y2 */
    public final Bitmap m29705y2(Rect rect, int i11, int i12) throws Throwable {
        InputStream inputStream;
        InputStream inputStream2;
        Bitmap bitmap;
        InputStream inputStreamOpenInputStream;
        InputStream inputStream3;
        InputStream inputStream4;
        Rect rect2;
        m29704x2();
        InputStream inputStream5 = null;
        try {
            try {
                inputStreamOpenInputStream = getContentResolver().openInputStream(this.f24286K);
            } catch (IOException e11) {
                e = e11;
                inputStream2 = null;
            } catch (OutOfMemoryError e12) {
                e = e12;
                inputStream = null;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            try {
                BitmapRegionDecoder bitmapRegionDecoderNewInstance = BitmapRegionDecoder.newInstance(inputStreamOpenInputStream, false);
                int width = bitmapRegionDecoderNewInstance.getWidth();
                int height = bitmapRegionDecoderNewInstance.getHeight();
                if (this.f24285J != 0) {
                    Matrix matrix = new Matrix();
                    matrix.setRotate(-this.f24285J);
                    RectF rectF = new RectF();
                    matrix.mapRect(rectF, new RectF(rect));
                    rectF.offset(rectF.left < 0.0f ? width : 0.0f, rectF.top < 0.0f ? height : 0.0f);
                    rect2 = new Rect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                } else {
                    rect2 = rect;
                }
                try {
                    Bitmap bitmapDecodeRegion = bitmapRegionDecoderNewInstance.decodeRegion(rect2, new BitmapFactory.Options());
                    Bitmap bitmapCreateBitmap = bitmapDecodeRegion;
                    if (bitmapDecodeRegion != 0) {
                        try {
                            if (rect2.width() <= i11) {
                                bitmapCreateBitmap = bitmapDecodeRegion;
                                if (rect2.height() > i12) {
                                    Matrix matrix2 = new Matrix();
                                    matrix2.setRotate(this.f24285J);
                                    matrix2.postScale(i11 / rect2.width(), i12 / rect2.height());
                                    bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeRegion, 0, 0, bitmapDecodeRegion.getWidth(), bitmapDecodeRegion.getHeight(), matrix2, true);
                                }
                            } else {
                                Matrix matrix22 = new Matrix();
                                matrix22.setRotate(this.f24285J);
                                matrix22.postScale(i11 / rect2.width(), i12 / rect2.height());
                                bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeRegion, 0, 0, bitmapDecodeRegion.getWidth(), bitmapDecodeRegion.getHeight(), matrix22, true);
                            }
                        } catch (IOException e13) {
                            e = e13;
                            inputStream4 = bitmapDecodeRegion;
                            inputStream5 = inputStreamOpenInputStream;
                            inputStream2 = inputStream4;
                            AbstractC8190i.m30866d("Error cropping image: " + e.getMessage(), e, new Object[0]);
                            m29695H2(e);
                            bitmap = inputStream2;
                            AbstractC7910c.m29752a(inputStream5);
                            return bitmap;
                        } catch (IllegalArgumentException e14) {
                            e = e14;
                            inputStream5 = bitmapDecodeRegion;
                            throw new IllegalArgumentException("Rectangle " + rect2 + " is outside of the image (" + width + "," + height + "," + this.f24285J + ")", e);
                        } catch (OutOfMemoryError e15) {
                            e = e15;
                            inputStream3 = bitmapDecodeRegion;
                            inputStream5 = inputStreamOpenInputStream;
                            inputStream = inputStream3;
                            AbstractC8190i.m30866d("OOM cropping image: " + e.getMessage(), e, new Object[0]);
                            m29695H2(e);
                            bitmap = inputStream;
                            AbstractC7910c.m29752a(inputStream5);
                            return bitmap;
                        }
                    }
                    AbstractC7910c.m29752a(inputStreamOpenInputStream);
                    return bitmapCreateBitmap;
                } catch (IllegalArgumentException e16) {
                    e = e16;
                }
            } catch (IOException e17) {
                e = e17;
                inputStream4 = inputStream5;
            } catch (OutOfMemoryError e18) {
                e = e18;
                inputStream3 = inputStream5;
            }
        } catch (Throwable th3) {
            th = th3;
            inputStream5 = inputStreamOpenInputStream;
            AbstractC7910c.m29752a(inputStream5);
            throw th;
        }
    }

    /* renamed from: z2 */
    public final int m29706z2() {
        int iM29688A2 = m29688A2();
        if (iM29688A2 == 0) {
            return 2048;
        }
        return Math.min(iM29688A2, 4096);
    }
}
