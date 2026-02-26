package androidx.core.app;

import android.app.PendingIntent;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.drawable.IconCompat;
import androidx.versionedparcelable.VersionedParcel;
import java.lang.reflect.InvocationTargetException;

@RestrictTo
/* loaded from: classes3.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(VersionedParcel versionedParcel) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        remoteActionCompat.f6057a = (IconCompat) versionedParcel.m13418v(remoteActionCompat.f6057a, 1);
        remoteActionCompat.f6058b = versionedParcel.m13408l(remoteActionCompat.f6058b, 2);
        remoteActionCompat.f6059c = versionedParcel.m13408l(remoteActionCompat.f6059c, 3);
        remoteActionCompat.f6060d = (PendingIntent) versionedParcel.m13414r(remoteActionCompat.f6060d, 4);
        remoteActionCompat.f6061e = versionedParcel.m13404h(remoteActionCompat.f6061e, 5);
        remoteActionCompat.f6062f = versionedParcel.m13404h(remoteActionCompat.f6062f, 6);
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, VersionedParcel versionedParcel) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        versionedParcel.m13420x(false, false);
        versionedParcel.m13395M(remoteActionCompat.f6057a, 1);
        versionedParcel.m13386D(remoteActionCompat.f6058b, 2);
        versionedParcel.m13386D(remoteActionCompat.f6059c, 3);
        versionedParcel.m13390H(remoteActionCompat.f6060d, 4);
        versionedParcel.m13422z(remoteActionCompat.f6061e, 5);
        versionedParcel.m13422z(remoteActionCompat.f6062f, 6);
    }
}
