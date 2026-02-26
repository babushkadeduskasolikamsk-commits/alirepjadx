package p235g0;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.media.ExifInterface;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.taobao.windvane.connect.AbstractC0304b;
import android.taobao.windvane.connect.C0303a;
import android.taobao.windvane.connect.C0306d;
import android.util.AndroidRuntimeException;
import android.util.Base64;
import android.webkit.URLUtil;
import com.alibaba.wireless.security.SecExceptionCode;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/* renamed from: g0.g */
/* loaded from: classes3.dex */
public abstract class AbstractC14666g {

    /* renamed from: g0.g$a */
    public static class a extends AbstractC0304b {

        /* renamed from: a */
        public final /* synthetic */ Context f43543a;

        /* renamed from: b */
        public final /* synthetic */ c f43544b;

        public a(Context context, c cVar) {
            this.f43543a = context;
            this.f43544b = cVar;
        }

        @Override // android.taobao.windvane.connect.AbstractC0304b
        public void onError(int i11, String str) {
            c cVar = this.f43544b;
            if (cVar != null) {
                cVar.error("error get resource, code=[" + i11 + "],msg=[" + str + "]");
            }
        }

        @Override // android.taobao.windvane.connect.AbstractC0304b
        public void onFinish(C0306d c0306d, int i11) {
            try {
                if (c0306d.m991e() && "mounted".equals(Environment.getExternalStorageState())) {
                    if (AbstractC14666g.m51700d(this.f43543a, BitmapFactory.decodeStream(new ByteArrayInputStream(c0306d.m988b())))) {
                        c cVar = this.f43544b;
                        if (cVar != null) {
                            cVar.mo1074a();
                            return;
                        }
                        return;
                    }
                }
                c cVar2 = this.f43544b;
                if (cVar2 != null) {
                    cVar2.error("bad resource");
                }
            } catch (Exception e11) {
                c cVar3 = this.f43544b;
                if (cVar3 != null) {
                    cVar3.error(e11.getMessage());
                }
            } catch (OutOfMemoryError e12) {
                c cVar4 = this.f43544b;
                if (cVar4 != null) {
                    cVar4.error(e12.getMessage());
                }
            }
        }
    }

    /* renamed from: g0.g$b */
    public static class b implements c {

        /* renamed from: a */
        public final /* synthetic */ Handler f43545a;

        public b(Handler handler) {
            this.f43545a = handler;
        }

        @Override // p235g0.AbstractC14666g.c
        /* renamed from: a */
        public void mo1074a() {
            Handler handler = this.f43545a;
            if (handler != null) {
                handler.sendEmptyMessage(SecExceptionCode.SEC_ERROR_DYN_ENC_GET_DATA_FILE_KEY_FAILED);
            }
        }

        @Override // p235g0.AbstractC14666g.c
        public void error(String str) {
            Handler handler = this.f43545a;
            if (handler != null) {
                handler.sendEmptyMessage(SecExceptionCode.SEC_ERROR_DYN_ENC_GET_ENCRYPT_KEY_FAILED);
            }
        }
    }

    /* renamed from: g0.g$c */
    public interface c {
        /* renamed from: a */
        void mo1074a();

        void error(String str);
    }

    /* renamed from: a */
    public static int m51697a(String str) {
        if (str != null) {
            try {
                int attributeInt = new ExifInterface(str).getAttributeInt("Orientation", 1);
                if (attributeInt == 3) {
                    return 180;
                }
                if (attributeInt == 6) {
                    return 90;
                }
                if (attributeInt == 8) {
                    return 270;
                }
            } catch (IOException e11) {
                e11.printStackTrace();
                return 0;
            }
        }
        return 0;
    }

    /* renamed from: b */
    public static Bitmap m51698b(String str, int i11) {
        if (i11 > 10240) {
            i11 = 10240;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        int i12 = options.outHeight;
        int i13 = options.outWidth;
        if (i12 <= i13) {
            i12 = i13;
        }
        int iRound = Math.round(i12 / i11);
        options.inSampleSize = iRound >= 1 ? iRound : 1;
        options.inJustDecodeBounds = false;
        return BitmapFactory.decodeFile(str, options);
    }

    /* renamed from: c */
    public static Bitmap m51699c(Bitmap bitmap, int i11) {
        if (i11 != 0 && bitmap != null) {
            Matrix matrix = new Matrix();
            matrix.postRotate(i11);
            try {
                try {
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                    return bitmap != bitmapCreateBitmap ? bitmapCreateBitmap : bitmap;
                } catch (OutOfMemoryError unused) {
                    return bitmap;
                }
            } catch (OutOfMemoryError unused2) {
            }
        }
        return bitmap;
    }

    /* renamed from: d */
    public static boolean m51700d(Context context, Bitmap bitmap) throws IOException {
        if (Build.VERSION.SDK_INT >= 29) {
            if (m51701e(context, bitmap)) {
                return true;
            }
            AbstractC14671l.m51722d("ImageTool", "save image failed");
            return false;
        }
        File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), String.valueOf(System.currentTimeMillis()));
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
            fileOutputStream.close();
            MediaScannerConnection.scanFile(context, new String[]{file.getAbsolutePath()}, new String[]{"image/jpeg"}, null);
            return true;
        } catch (FileNotFoundException e11) {
            e11.printStackTrace();
            return false;
        } catch (IOException e12) {
            e12.printStackTrace();
            return false;
        }
    }

    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0098: MOVE (r5 I:??[OBJECT, ARRAY]) = (r7 I:??[OBJECT, ARRAY]) (LINE:153), block:B:21:0x0098 */
    /* renamed from: e */
    public static boolean m51701e(Context context, Bitmap bitmap) throws Throwable {
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        String str = Environment.DIRECTORY_PICTURES + File.separator + "wv_save_image";
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", String.valueOf(System.currentTimeMillis()));
        contentValues.put("mime_type", "image/jpeg");
        contentValues.put("is_pending", (Integer) 1);
        contentValues.put("relative_path", str);
        Uri contentUri = MediaStore.Images.Media.getContentUri("external_primary");
        ContentResolver contentResolver = context.getContentResolver();
        Uri uriInsert = contentResolver.insert(contentUri, contentValues);
        FileOutputStream fileOutputStream3 = null;
        try {
            try {
                if (uriInsert == null) {
                    new AndroidRuntimeException("android Q: save image error for uri is null").printStackTrace();
                    return false;
                }
                parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(uriInsert, "w", null);
                try {
                    fileOutputStream = new FileOutputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                } catch (IOException e11) {
                    e = e11;
                    fileOutputStream = null;
                } catch (Throwable th2) {
                    th = th2;
                    if (fileOutputStream3 != null) {
                        try {
                            fileOutputStream3.flush();
                            fileOutputStream3.close();
                        } catch (IOException e12) {
                            e12.printStackTrace();
                            throw th;
                        }
                    }
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    }
                    throw th;
                }
                try {
                    if (!bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream)) {
                        new AndroidRuntimeException("android Q: save image failed").printStackTrace();
                        try {
                            fileOutputStream.flush();
                            fileOutputStream.close();
                            parcelFileDescriptorOpenFileDescriptor.close();
                            return false;
                        } catch (IOException e13) {
                            e13.printStackTrace();
                            return false;
                        }
                    }
                    contentValues.clear();
                    contentValues.put("is_pending", (Integer) 0);
                    contentResolver.update(uriInsert, contentValues, null, null);
                    try {
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        parcelFileDescriptorOpenFileDescriptor.close();
                        return true;
                    } catch (IOException e14) {
                        e14.printStackTrace();
                        return true;
                    }
                } catch (IOException e15) {
                    e = e15;
                    e.printStackTrace();
                    contentResolver.delete(uriInsert, null, null);
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.flush();
                            fileOutputStream.close();
                        } catch (IOException e16) {
                            e16.printStackTrace();
                            return false;
                        }
                    }
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    }
                    return false;
                }
            } catch (IOException e17) {
                e = e17;
                parcelFileDescriptorOpenFileDescriptor = null;
                fileOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                parcelFileDescriptorOpenFileDescriptor = null;
            }
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream3 = fileOutputStream2;
        }
    }

    /* renamed from: f */
    public static void m51702f(Context context, String str, Handler handler) {
        m51703g(context, str, new b(handler));
    }

    /* renamed from: g */
    public static void m51703g(Context context, String str, c cVar) {
        if (URLUtil.isHttpUrl(str) || URLUtil.isHttpsUrl(str)) {
            C0303a.m971d().m972a(str, new a(context, cVar));
            return;
        }
        if (str.startsWith("data:")) {
            try {
                byte[] bArrDecode = Base64.decode(str.substring(str.indexOf(",") + 1).getBytes(), 0);
                if (!m51700d(context, BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length)) || cVar == null) {
                    return;
                }
                cVar.mo1074a();
            } catch (Throwable th2) {
                if (cVar != null) {
                    cVar.error(th2.getMessage());
                }
            }
        }
    }

    /* renamed from: h */
    public static Drawable m51704h(Resources resources, String str) {
        if (str == null) {
            return null;
        }
        try {
            try {
                return new BitmapDrawable(resources, BitmapFactory.decodeStream(new ByteArrayInputStream(Base64.decode(str, 0))));
            } catch (OutOfMemoryError e11) {
                e11.printStackTrace();
                return null;
            }
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    /* renamed from: i */
    public static Bitmap m51705i(Bitmap bitmap, int i11) {
        if (bitmap == null) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i12 = width > height ? width : height;
        if (i12 <= i11) {
            return bitmap;
        }
        float f11 = i11 / i12;
        Matrix matrix = new Matrix();
        matrix.postScale(f11, f11);
        return Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
    }

    /* renamed from: j */
    public static Bitmap m51706j(Bitmap bitmap, long j11, long j12) {
        int i11;
        int i12;
        if (bitmap == null) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width > height) {
            i12 = width;
            i11 = height;
        } else {
            i11 = width;
            i12 = height;
        }
        if (i12 <= j11 && i11 <= j12) {
            return bitmap;
        }
        float f11 = j11 / i12;
        float f12 = j12 / i11;
        if (f11 >= f12) {
            f11 = f12;
        }
        Matrix matrix = new Matrix();
        matrix.postScale(f11, f11);
        return Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
    }
}
