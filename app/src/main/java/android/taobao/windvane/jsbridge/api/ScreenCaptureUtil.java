package android.taobao.windvane.jsbridge.api;

import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.taobao.windvane.cache.C0288a;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.view.View;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import p235g0.AbstractC14666g;

/* loaded from: classes3.dex */
public final class ScreenCaptureUtil {
    private static final int IMAGE_SAVE_REQUEST_CODE = 1553;

    public static final class BackFragment extends Fragment {
        private Bitmap bmp;

        public BackFragment() {
        }

        @Override // android.app.Fragment
        public void onActivityResult(int i11, int i12, Intent intent) {
            super.onActivityResult(i11, i12, intent);
            if (i11 == ScreenCaptureUtil.IMAGE_SAVE_REQUEST_CODE && i12 == -1) {
                try {
                    if (this.bmp == null) {
                        return;
                    }
                    ScreenCaptureUtil.saveBitmapToPath(getActivity(), this.bmp, intent.getData());
                    ScreenCaptureUtil.notifyNewMedia(intent.getData(), getActivity());
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }

        public void updateBitmap(Bitmap bitmap) {
            this.bmp = bitmap;
        }

        public BackFragment(Bitmap bitmap) {
            this.bmp = bitmap;
        }
    }

    private ScreenCaptureUtil() {
    }

    public static long capture(View view, boolean z11, long j11, long j12, long j13, boolean z12) throws Throwable {
        Bitmap bitmapFromView = getBitmapFromView(view);
        if (bitmapFromView == null) {
            throw new RuntimeException("can't get bitmap from the view");
        }
        C0288a.m914c().m916b(true);
        long jSaveBitmapToCache = WVUtils.saveBitmapToCache(z12 ? AbstractC14666g.m51706j(bitmapFromView, j12, j13) : bitmapFromView);
        if (!z11) {
            return jSaveBitmapToCache;
        }
        AbstractC14666g.m51700d(view.getContext(), bitmapFromView);
        return jSaveBitmapToCache;
    }

    public static long captureByActivty(Activity activity, boolean z11, long j11, long j12, long j13, boolean z12) throws Throwable {
        activity.getWindow().getDecorView().setDrawingCacheEnabled(true);
        Bitmap drawingCache = activity.getWindow().getDecorView().getDrawingCache();
        if (drawingCache == null) {
            throw new RuntimeException("can't get bitmap from the view");
        }
        C0288a.m914c().m916b(true);
        if (z12) {
            drawingCache = AbstractC14666g.m51706j(drawingCache, j12, j13);
        }
        long jSaveBitmapToCache = WVUtils.saveBitmapToCache(drawingCache);
        if (!z11) {
            return jSaveBitmapToCache;
        }
        AbstractC14666g.m51700d(activity, drawingCache);
        return jSaveBitmapToCache;
    }

    private static String generateFileName() {
        return "SHOUTAO_" + new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss", Locale.US).format(new Date()) + ".jpg";
    }

    private static Bitmap getBitmapFromView(View view) {
        view.setDrawingCacheEnabled(true);
        view.destroyDrawingCache();
        view.buildDrawingCache();
        return view.getDrawingCache();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void notifyNewMedia(Uri uri, Context context) {
        Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
        intent.setData(uri);
        context.sendBroadcast(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void saveBitmapToPath(Context context, Bitmap bitmap, Uri uri) throws IOException {
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "w");
            try {
                fileOutputStream = new FileOutputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            parcelFileDescriptorOpenFileDescriptor = null;
        }
        try {
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            parcelFileDescriptorOpenFileDescriptor.close();
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream2 = fileOutputStream;
            try {
                th.printStackTrace();
            } finally {
                if (fileOutputStream2 != null) {
                    fileOutputStream2.flush();
                    fileOutputStream2.close();
                }
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                }
            }
        }
    }
}
