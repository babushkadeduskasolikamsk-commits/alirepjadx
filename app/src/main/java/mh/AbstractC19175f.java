package mh;

import android.content.Context;
import android.util.Log;
import com.p129ut.device.UTDevice;
import java.util.UUID;

/* renamed from: mh.f */
/* loaded from: classes.dex */
public abstract class AbstractC19175f {

    /* renamed from: a */
    public static String f55907a;

    /* renamed from: a */
    public static String m61474a(Context context) {
        String string;
        if (f55907a == null) {
            try {
                string = UTDevice.getUtdid(context);
            } catch (Exception e11) {
                Log.e("", e11.toString());
                string = null;
            }
            if (string == null) {
                synchronized (AbstractC19175f.class) {
                    string = UUID.randomUUID().toString();
                }
            }
            f55907a = string;
        }
        return f55907a;
    }
}
