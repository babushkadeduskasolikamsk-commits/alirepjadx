package androidx.core.app;

import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes3.dex */
public abstract class RemoteInput {

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface EditChoicesBeforeSending {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface Source {
    }

    /* renamed from: androidx.core.app.RemoteInput$a */
    public static class C1525a {
        /* renamed from: a */
        public static android.app.RemoteInput m6720a(RemoteInput remoteInput) {
            throw null;
        }
    }

    /* renamed from: a */
    public static android.app.RemoteInput m6718a(RemoteInput remoteInput) {
        return C1525a.m6720a(remoteInput);
    }

    /* renamed from: b */
    public static android.app.RemoteInput[] m6719b(RemoteInput[] remoteInputArr) {
        if (remoteInputArr == null) {
            return null;
        }
        android.app.RemoteInput[] remoteInputArr2 = new android.app.RemoteInput[remoteInputArr.length];
        for (int i11 = 0; i11 < remoteInputArr.length; i11++) {
            RemoteInput remoteInput = remoteInputArr[i11];
            remoteInputArr2[i11] = m6718a(null);
        }
        return remoteInputArr2;
    }
}
