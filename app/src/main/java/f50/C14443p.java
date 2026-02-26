package f50;

import android.content.Context;
import com.adjust.sdk.Constants;
import com.google.firebase.remoteconfig.internal.C12249b;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: f50.p */
/* loaded from: classes.dex */
public class C14443p {

    /* renamed from: c */
    public static final Map f42745c = new HashMap();

    /* renamed from: a */
    public final Context f42746a;

    /* renamed from: b */
    public final String f42747b;

    public C14443p(Context context, String str) {
        this.f42746a = context;
        this.f42747b = str;
    }

    /* renamed from: c */
    public static synchronized C14443p m50858c(Context context, String str) {
        Map map;
        try {
            map = f42745c;
            if (!map.containsKey(str)) {
                map.put(str, new C14443p(context, str));
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return (C14443p) map.get(str);
    }

    /* renamed from: a */
    public synchronized Void m50859a() {
        this.f42746a.deleteFile(this.f42747b);
        return null;
    }

    /* renamed from: b */
    public String m50860b() {
        return this.f42747b;
    }

    /* renamed from: d */
    public synchronized C12249b m50861d() {
        FileInputStream fileInputStreamOpenFileInput;
        Throwable th2;
        try {
            fileInputStreamOpenFileInput = this.f42746a.openFileInput(this.f42747b);
            try {
                int iAvailable = fileInputStreamOpenFileInput.available();
                byte[] bArr = new byte[iAvailable];
                fileInputStreamOpenFileInput.read(bArr, 0, iAvailable);
                C12249b c12249bM44198b = C12249b.m44198b(new JSONObject(new String(bArr, Constants.ENCODING)));
                fileInputStreamOpenFileInput.close();
                return c12249bM44198b;
            } catch (FileNotFoundException | JSONException unused) {
                if (fileInputStreamOpenFileInput != null) {
                    fileInputStreamOpenFileInput.close();
                }
                return null;
            } catch (Throwable th3) {
                th2 = th3;
                if (fileInputStreamOpenFileInput != null) {
                    fileInputStreamOpenFileInput.close();
                }
                throw th2;
            }
        } catch (FileNotFoundException | JSONException unused2) {
            fileInputStreamOpenFileInput = null;
        } catch (Throwable th4) {
            fileInputStreamOpenFileInput = null;
            th2 = th4;
        }
    }

    /* renamed from: e */
    public synchronized Void m50862e(C12249b c12249b) {
        FileOutputStream fileOutputStreamOpenFileOutput = this.f42746a.openFileOutput(this.f42747b, 0);
        try {
            fileOutputStreamOpenFileOutput.write(c12249b.toString().getBytes(Constants.ENCODING));
        } finally {
            fileOutputStreamOpenFileOutput.close();
        }
        return null;
    }
}
