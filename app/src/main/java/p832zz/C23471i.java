package p832zz;

import android.os.Build;
import android.util.Log;
import com.google.android.gms.cloudmessaging.zzd;
import p315j$.util.Objects;

/* renamed from: zz.i */
/* loaded from: classes5.dex */
public final class C23471i extends ClassLoader {
    @Override // java.lang.ClassLoader
    public final Class loadClass(String str, boolean z11) {
        if (!Objects.equals(str, "com.google.android.gms.iid.MessengerCompat")) {
            return super.loadClass(str, z11);
        }
        if (Log.isLoggable("CloudMessengerCompat", 3) || Build.VERSION.SDK_INT != 23) {
            return zzd.class;
        }
        Log.isLoggable("CloudMessengerCompat", 3);
        return zzd.class;
    }
}
