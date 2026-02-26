package androidx.core.app;

import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import androidx.core.graphics.drawable.IconCompat;
import com.aliexpress.module.share.service.ShareConstants;

/* renamed from: androidx.core.app.p */
/* loaded from: classes3.dex */
public abstract class AbstractC1542p {

    /* renamed from: a */
    public static final Object f6124a = new Object();

    /* renamed from: b */
    public static final Object f6125b = new Object();

    /* renamed from: a */
    public static Bundle m6860a(NotificationCompat.Action action) {
        Bundle bundle = new Bundle();
        IconCompat iconCompatM6606d = action.m6606d();
        bundle.putInt("icon", iconCompatM6606d != null ? iconCompatM6606d.m7032f() : 0);
        bundle.putCharSequence(ShareConstants.SHARE_TITLE, action.m6610h());
        bundle.putParcelable("actionIntent", action.m6603a());
        Bundle bundle2 = action.m6605c() != null ? new Bundle(action.m6605c()) : new Bundle();
        bundle2.putBoolean("android.support.allowGeneratedReplies", action.m6604b());
        bundle.putBundle("extras", bundle2);
        bundle.putParcelableArray("remoteInputs", m6862c(action.m6607e()));
        bundle.putBoolean("showsUserInterface", action.m6609g());
        bundle.putInt("semanticAction", action.m6608f());
        return bundle;
    }

    /* renamed from: b */
    public static Bundle m6861b(RemoteInput remoteInput) {
        new Bundle();
        throw null;
    }

    /* renamed from: c */
    public static Bundle[] m6862c(RemoteInput[] remoteInputArr) {
        if (remoteInputArr == null) {
            return null;
        }
        Bundle[] bundleArr = new Bundle[remoteInputArr.length];
        for (int i11 = 0; i11 < remoteInputArr.length; i11++) {
            RemoteInput remoteInput = remoteInputArr[i11];
            bundleArr[i11] = m6861b(null);
        }
        return bundleArr;
    }
}
