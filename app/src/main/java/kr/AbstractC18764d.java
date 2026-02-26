package kr;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Environment;
import android.provider.Settings;
import android.util.Log;
import android.widget.Toast;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.utils.AbstractC8190i;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import p315j$.util.Objects;
import p532qu.AbstractC20523e;
import p532qu.AbstractC20524f;
import p532qu.InterfaceC20519a;
import p532qu.InterfaceC20520b;
import p563rq.AbstractC20861f;

/* renamed from: kr.d */
/* loaded from: classes4.dex */
public abstract class AbstractC18764d {

    /* renamed from: a */
    public static File f54344a = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES);

    /* renamed from: b */
    public static final int[] f54345b = new int[0];

    /* renamed from: kr.d$a */
    public class a implements AbstractC20524f.a {

        /* renamed from: a */
        public final /* synthetic */ String f54346a;

        public a(String str) {
            this.f54346a = str;
        }

        @Override // p532qu.AbstractC20524f.a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Boolean mo552a(AbstractC20524f.b bVar) {
            try {
                return Boolean.valueOf(AbstractC18764d.m60385b(this.f54346a));
            } catch (IOException e11) {
                AbstractC8190i.m30866d("", e11, new Object[0]);
                return Boolean.FALSE;
            }
        }
    }

    /* renamed from: kr.d$c */
    public class c implements MediaScannerConnection.OnScanCompletedListener {
        @Override // android.media.MediaScannerConnection.OnScanCompletedListener
        public void onScanCompleted(String str, Uri uri) {
            Objects.toString(uri);
        }
    }

    /* renamed from: b */
    public static boolean m60385b(String str) throws IOException {
        byte[] bArrM60388e;
        if (m60389f(str)) {
            Log.e("Util", "url can not be null!");
            return false;
        }
        try {
            bArrM60388e = m60388e(str);
        } catch (Exception e11) {
            e11.printStackTrace();
            try {
                bArrM60388e = m60388e(str);
            } catch (Exception e12) {
                e12.printStackTrace();
                bArrM60388e = null;
            }
        }
        if (bArrM60388e == null || bArrM60388e.length == 0) {
            Log.e("Util", "data  null!");
            return false;
        }
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrM60388e, 0, bArrM60388e.length);
        if (bitmapDecodeByteArray == null) {
            Log.e("Util", "bitmap decode failed");
            return false;
        }
        File file = new File(f54344a, "ae_" + System.currentTimeMillis() + ".jpg");
        try {
            f54344a.mkdirs();
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
            bitmapDecodeByteArray.compress(Bitmap.CompressFormat.JPEG, 100, bufferedOutputStream);
            bufferedOutputStream.flush();
            bufferedOutputStream.close();
            MediaScannerConnection.scanFile(AbstractC8160a.m30717b(), new String[]{file.toString()}, null, new c());
            return true;
        } catch (IOException unused) {
            file.toString();
            return false;
        }
    }

    /* renamed from: c */
    public static int m60386c(Context context, float f11) {
        return (int) ((f11 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: d */
    public static String m60387d(Context context) {
        int length;
        StringBuffer stringBuffer = new StringBuffer();
        String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
        if (string != null) {
            length = string.length();
        } else {
            length = 0;
            string = "";
        }
        int i11 = 29 - length;
        String strValueOf = String.valueOf(System.currentTimeMillis());
        if (i11 > 0 && strValueOf.length() > i11) {
            strValueOf = strValueOf.substring(strValueOf.length() - i11, strValueOf.length());
        }
        stringBuffer.append(string);
        stringBuffer.append(strValueOf);
        stringBuffer.append(".jpg");
        return stringBuffer.toString();
    }

    /* renamed from: e */
    public static byte[] m60388e(String str) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(str).openConnection()));
        httpURLConnection.setConnectTimeout(5000);
        httpURLConnection.setRequestMethod("GET");
        httpURLConnection.setDoOutput(false);
        httpURLConnection.setDoInput(true);
        InputStream inputStream = httpURLConnection.getInputStream();
        if (httpURLConnection.getResponseCode() == 200) {
            return m60390g(inputStream);
        }
        return null;
    }

    /* renamed from: f */
    public static boolean m60389f(String str) {
        return str == null || str.length() <= 0;
    }

    /* renamed from: g */
    public static byte[] m60390g(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int i11 = inputStream.read(bArr);
            if (i11 == -1) {
                byteArrayOutputStream.close();
                inputStream.close();
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i11);
        }
    }

    /* renamed from: h */
    public static void m60391h(String str) {
        AbstractC20523e.m65574b().mo65567b(new a(str), new b(), true);
    }

    /* renamed from: kr.d$b */
    public class b implements InterfaceC20520b {
        @Override // p532qu.InterfaceC20520b
        /* renamed from: b */
        public void mo29985b(InterfaceC20519a interfaceC20519a) {
            if (((Boolean) interfaceC20519a.get()).booleanValue()) {
                Toast.makeText(AbstractC8160a.m30717b(), AbstractC8160a.m30717b().getString(AbstractC20861f.f61766d), 0).show();
            } else {
                Toast.makeText(AbstractC8160a.m30717b(), AbstractC8160a.m30717b().getString(AbstractC20861f.f61765c), 0).show();
            }
        }

        @Override // p532qu.InterfaceC20520b
        /* renamed from: a */
        public void mo29984a(InterfaceC20519a interfaceC20519a) {
        }
    }
}
