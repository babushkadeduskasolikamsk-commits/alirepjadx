package com.aliexpress.component.photopicker;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.aliexpress.service.utils.AbstractC8190i;
import com.aliexpress.service.utils.AbstractC8194m;
import java.io.File;
import java.util.HashMap;
import p436nq.AbstractC19500g;
import p436nq.AbstractC19501h;
import p754xq.AbstractC23029c;

/* renamed from: com.aliexpress.component.photopicker.b */
/* loaded from: classes4.dex */
public class C7898b extends AbstractC23029c {

    /* renamed from: N0 */
    public ImageView f24268N0;

    /* renamed from: O0 */
    public RelativeLayout f24269O0;

    /* renamed from: P0 */
    public RelativeLayout f24270P0;

    /* renamed from: Q0 */
    public RelativeLayout f24271Q0;

    /* renamed from: R0 */
    public Bitmap f24272R0;

    /* renamed from: S0 */
    public Matrix f24273S0;

    /* renamed from: U0 */
    public e f24275U0;

    /* renamed from: J0 */
    public String f24264J0 = "";

    /* renamed from: K0 */
    public float f24265K0 = 0.0f;

    /* renamed from: L0 */
    public int f24266L0 = 0;

    /* renamed from: M0 */
    public float f24267M0 = 90.0f;

    /* renamed from: T0 */
    public File f24274T0 = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES);

    /* renamed from: com.aliexpress.component.photopicker.b$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C7898b.this.m29664o5();
            if (C7898b.this.f24275U0 != null) {
                C7898b.this.f24275U0.mo29596h0();
            }
            C7898b.this.m29668v5("retakephoto");
        }
    }

    /* renamed from: com.aliexpress.component.photopicker.b$b */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            String strM29675y5;
            if (C7898b.this.f24275U0 != null) {
                C7898b c7898b = C7898b.this;
                if (c7898b.m29669n5(c7898b.f24266L0) != 0.0f) {
                    C7898b c7898b2 = C7898b.this;
                    strM29675y5 = c7898b2.m29675y5(c7898b2.f24272R0);
                    if (AbstractC8194m.m30883d(strM29675y5)) {
                        strM29675y5 = C7898b.this.f24264J0;
                    }
                } else {
                    strM29675y5 = C7898b.this.f24264J0;
                }
                C7898b.this.f24275U0.mo29598p(strM29675y5);
            }
            C7898b.this.m29664o5();
            C7898b.this.m29668v5("done");
        }
    }

    /* renamed from: com.aliexpress.component.photopicker.b$c */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C7898b.this.f24272R0 != null) {
                C7898b.this.f24266L0++;
                C7898b c7898b = C7898b.this;
                Bitmap bitmapM29673w5 = c7898b.m29673w5(c7898b.f24272R0);
                if (C7898b.this.f24272R0 != null) {
                    C7898b.this.f24272R0.recycle();
                    C7898b.this.f24272R0 = null;
                }
                C7898b.this.f24272R0 = bitmapM29673w5;
                C7898b.this.f24268N0.setImageBitmap(bitmapM29673w5);
                C7898b.this.f24268N0.setScaleType(ImageView.ScaleType.FIT_CENTER);
            }
            C7898b.this.m29668v5("rotatephoto");
        }
    }

    /* renamed from: com.aliexpress.component.photopicker.b$d */
    public class d implements MediaScannerConnection.OnScanCompletedListener {
        public d() {
        }

        @Override // android.media.MediaScannerConnection.OnScanCompletedListener
        public void onScanCompleted(String str, Uri uri) {
        }
    }

    /* renamed from: com.aliexpress.component.photopicker.b$e */
    public interface e {
        /* renamed from: h0 */
        void mo29596h0();

        /* renamed from: p */
        void mo29598p(String str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o5 */
    public void m29664o5() {
        Bitmap bitmap = this.f24272R0;
        if (bitmap != null) {
            bitmap.recycle();
            this.f24272R0 = null;
        }
    }

    /* renamed from: s5 */
    private void m29665s5() {
        Bitmap bitmapDecodeFile;
        this.f24272R0 = null;
        if (AbstractC8194m.m30883d(this.f24264J0)) {
            return;
        }
        try {
            try {
                bitmapDecodeFile = BitmapFactory.decodeFile(this.f24264J0);
            } catch (OutOfMemoryError unused) {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inSampleSize = 2;
                bitmapDecodeFile = BitmapFactory.decodeFile(this.f24264J0, options);
            }
        } catch (OutOfMemoryError unused2) {
            BitmapFactory.Options options2 = new BitmapFactory.Options();
            options2.inSampleSize = 4;
            bitmapDecodeFile = BitmapFactory.decodeFile(this.f24264J0, options2);
        }
        if (bitmapDecodeFile == null) {
            AbstractC8190i.m30865c("TakePhotoPreviewFragment", "bitmap decode failed", new Object[0]);
            return;
        }
        this.f24272R0 = bitmapDecodeFile;
        this.f24268N0.setImageBitmap(bitmapDecodeFile);
        this.f24268N0.setScaleType(ImageView.ScaleType.FIT_CENTER);
    }

    /* renamed from: t5 */
    private void m29666t5() {
        this.f24269O0.setOnClickListener(new a());
        this.f24271Q0.setOnClickListener(new b());
        this.f24270P0.setOnClickListener(new c());
    }

    /* renamed from: u5 */
    public static C7898b m29667u5(String str) {
        C7898b c7898b = new C7898b();
        Bundle bundle = new Bundle();
        bundle.putString("ARG_PHOTO_PATH", str);
        c7898b.m9642z4(bundle);
        return c7898b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v5 */
    public void m29668v5(String str) {
        try {
            TrackUtil.onUserClick(getPage(), str, new HashMap());
        } catch (Exception e11) {
            AbstractC8190i.m30866d("", e11, new Object[0]);
        }
    }

    @Override // p754xq.AbstractC23029c, com.aliexpress.service.app.C8162c, com.aliexpress.service.app.C8161b, androidx.fragment.app.Fragment
    /* renamed from: E3 */
    public void mo9515E3() throws Exception {
        super.mo9515E3();
    }

    @Override // p754xq.AbstractC23029c, p754xq.C23032f, com.aliexpress.service.app.C8162c, com.aliexpress.service.app.C8161b, androidx.fragment.app.Fragment
    /* renamed from: I3 */
    public void mo9527I3() {
        super.mo9527I3();
        m29672r5();
    }

    @Override // p754xq.AbstractC23029c
    /* renamed from: S4 */
    public String mo29645S4() {
        return "TakePhotoPreviewFragment";
    }

    @Override // p754xq.AbstractC23029c, com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    public String getPage() {
        return "TakePhotoPreview";
    }

    @Override // p754xq.AbstractC23029c, com.alibaba.aliexpress.masonry.track.InterfaceC4085d
    public String getSPM_B() {
        return "10821169";
    }

    @Override // p754xq.AbstractC23029c, androidx.fragment.app.Fragment
    /* renamed from: i3 */
    public void mo9592i3(Bundle bundle) {
        super.mo9592i3(bundle);
        if (m9576d2() == null || !(m9576d2() instanceof e)) {
            return;
        }
        this.f24275U0 = (e) m9576d2();
    }

    /* renamed from: n5 */
    public final float m29669n5(int i11) {
        return ((0.0f - (this.f24267M0 * i11)) + (i11 * 360)) % 360.0f;
    }

    @Override // p754xq.AbstractC23029c, com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    public boolean needTrack() {
        return true;
    }

    @Override // p754xq.AbstractC23029c, com.aliexpress.service.app.C8162c, com.aliexpress.service.app.C8161b, androidx.fragment.app.Fragment
    /* renamed from: o3 */
    public void mo791o3(Bundle bundle) {
        super.mo791o3(bundle);
        Bundle bundleM9588h2 = m9588h2();
        if (bundleM9588h2 != null) {
            this.f24264J0 = bundleM9588h2.getString("ARG_PHOTO_PATH", "");
        }
        Matrix matrix = new Matrix();
        this.f24273S0 = matrix;
        matrix.setRotate(270.0f);
    }

    /* renamed from: p5 */
    public void m29670p5() {
        m29664o5();
        e eVar = this.f24275U0;
        if (eVar != null) {
            eVar.mo29596h0();
        }
    }

    /* renamed from: q5 */
    public void m29671q5() {
    }

    /* renamed from: r5 */
    public void m29672r5() {
        m29665s5();
        m29666t5();
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: s3 */
    public View mo9621s3(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super.mo9621s3(layoutInflater, viewGroup, bundle);
        View viewInflate = layoutInflater.inflate(AbstractC19501h.f57266g, (ViewGroup) null);
        this.f24268N0 = (ImageView) viewInflate.findViewById(AbstractC19500g.f57224H);
        this.f24269O0 = (RelativeLayout) viewInflate.findViewById(AbstractC19500g.f57226J);
        this.f24270P0 = (RelativeLayout) viewInflate.findViewById(AbstractC19500g.f57227K);
        this.f24271Q0 = (RelativeLayout) viewInflate.findViewById(AbstractC19500g.f57225I);
        return viewInflate;
    }

    /* renamed from: w5 */
    public final Bitmap m29673w5(Bitmap bitmap) {
        try {
            return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), this.f24273S0, false);
        } catch (OutOfMemoryError unused) {
            return null;
        }
    }

    /* renamed from: x5 */
    public void m29674x5(String str) {
        this.f24264J0 = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0076 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r6v0, types: [android.graphics.Bitmap] */
    /* renamed from: y5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String m29675y5(android.graphics.Bitmap r6) throws java.lang.Throwable {
        /*
            r5 = this;
            r0 = 0
            if (r6 == 0) goto L7a
            boolean r1 = r6.isRecycled()
            if (r1 == 0) goto Lb
            goto L7a
        Lb:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "ae_"
            r1.append(r2)
            long r2 = java.lang.System.currentTimeMillis()
            r1.append(r2)
            java.lang.String r2 = ".jpg"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.io.File r2 = new java.io.File
            java.io.File r3 = r5.f24274T0
            r2.<init>(r3, r1)
            java.io.File r1 = r5.f24274T0     // Catch: java.lang.Throwable -> L53 java.io.IOException -> L55
            r1.mkdirs()     // Catch: java.lang.Throwable -> L53 java.io.IOException -> L55
            java.io.BufferedOutputStream r1 = new java.io.BufferedOutputStream     // Catch: java.lang.Throwable -> L53 java.io.IOException -> L55
            java.io.FileOutputStream r3 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L53 java.io.IOException -> L55
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L53 java.io.IOException -> L55
            r1.<init>(r3)     // Catch: java.lang.Throwable -> L53 java.io.IOException -> L55
            android.graphics.Bitmap$CompressFormat r3 = android.graphics.Bitmap.CompressFormat.JPEG     // Catch: java.lang.Throwable -> L50 java.io.IOException -> L56
            r4 = 100
            r6.compress(r3, r4, r1)     // Catch: java.lang.Throwable -> L50 java.io.IOException -> L56
            r1.flush()     // Catch: java.lang.Throwable -> L50 java.io.IOException -> L56
            r1.close()     // Catch: java.lang.Throwable -> L50 java.io.IOException -> L56
            java.lang.String r6 = r2.getAbsolutePath()     // Catch: java.lang.Throwable -> L50 java.io.IOException -> L56
            r1.close()     // Catch: java.lang.Throwable -> L5f
            goto L5f
        L50:
            r6 = move-exception
            r0 = r1
            goto L74
        L53:
            r6 = move-exception
            goto L74
        L55:
            r1 = r0
        L56:
            r2.toString()     // Catch: java.lang.Throwable -> L50
            if (r1 == 0) goto L5e
            r1.close()     // Catch: java.lang.Throwable -> L5e
        L5e:
            r6 = r0
        L5f:
            android.content.Context r1 = r5.m9594j2()
            java.lang.String r2 = r2.toString()
            java.lang.String[] r2 = new java.lang.String[]{r2}
            com.aliexpress.component.photopicker.b$d r3 = new com.aliexpress.component.photopicker.b$d
            r3.<init>()
            android.media.MediaScannerConnection.scanFile(r1, r2, r0, r3)
            return r6
        L74:
            if (r0 == 0) goto L79
            r0.close()     // Catch: java.lang.Throwable -> L79
        L79:
            throw r6
        L7a:
            r6 = 0
            java.lang.Object[] r6 = new java.lang.Object[r6]
            java.lang.String r1 = "TakePhotoPreviewFragment"
            java.lang.String r2 = "data can not be null"
            com.aliexpress.service.utils.AbstractC8190i.m30865c(r1, r2, r6)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.component.photopicker.C7898b.m29675y5(android.graphics.Bitmap):java.lang.String");
    }
}
