package p525qn;

import android.content.Context;
import android.os.Build;
import androidx.core.app.AbstractC1528b;
import androidx.core.app.C1529c;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.view.result.AbstractC0467d;
import com.aliexpress.aer.core.analytics.C4777h;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p252h.AbstractC14982b;

/* renamed from: qn.i */
/* loaded from: classes4.dex */
public final class C20505i {

    /* renamed from: f */
    public static final a f60287f = new a(0 == true ? 1 : 0);

    /* renamed from: g */
    public static final String[] f60288g;

    /* renamed from: h */
    public static final String[] f60289h;

    /* renamed from: a */
    public final Context f60290a;

    /* renamed from: b */
    public final C4777h f60291b;

    /* renamed from: c */
    public final AbstractC0467d f60292c;

    /* renamed from: d */
    public boolean f60293d;

    /* renamed from: e */
    public boolean f60294e;

    /* renamed from: qn.i$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final String[] m65547a() {
            return C20505i.f60289h;
        }

        /* renamed from: b */
        public final String[] m65548b() {
            return C20505i.f60288g;
        }

        public a() {
        }
    }

    static {
        int i11 = Build.VERSION.SDK_INT;
        f60288g = i11 >= 34 ? (String[]) CollectionsKt.listOf((Object[]) new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VISUAL_USER_SELECTED"}).toArray(new String[0]) : i11 >= 33 ? (String[]) CollectionsKt.listOf("android.permission.READ_MEDIA_IMAGES").toArray(new String[0]) : (String[]) CollectionsKt.listOf("android.permission.READ_EXTERNAL_STORAGE").toArray(new String[0]);
        f60289h = (String[]) CollectionsKt.listOfNotNull((Object[]) new String[]{i11 <= 32 ? "android.permission.WRITE_EXTERNAL_STORAGE" : null, i11 < 33 ? null : "android.permission.READ_MEDIA_IMAGES", i11 >= 34 ? "android.permission.READ_MEDIA_VISUAL_USER_SELECTED" : null}).toArray(new String[0]);
    }

    public C20505i(Context context, C4777h analytics, AbstractC0467d permissionRequestResultLauncher) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(permissionRequestResultLauncher, "permissionRequestResultLauncher");
        this.f60290a = context;
        this.f60291b = analytics;
        this.f60292c = permissionRequestResultLauncher;
    }

    /* renamed from: n */
    public static /* synthetic */ void m65534n(C20505i c20505i, String[] strArr, C1529c c1529c, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            c1529c = null;
        }
        c20505i.m65545m(strArr, c1529c);
    }

    /* renamed from: c */
    public final boolean m65535c() {
        String[] strArr = f60288g;
        int length = strArr.length;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                break;
            }
            if (!m65542j(strArr[i11])) {
                i11++;
            } else if (m65542j("android.permission.CAMERA")) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: d */
    public final void m65536d(Map permissions, Function0 onCameraGranted, Function0 onGalleryGranted, Function2 onAllDenied) {
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(onCameraGranted, "onCameraGranted");
        Intrinsics.checkNotNullParameter(onGalleryGranted, "onGalleryGranted");
        Intrinsics.checkNotNullParameter(onAllDenied, "onAllDenied");
        boolean z15 = false;
        this.f60294e = false;
        Set setEntrySet = permissions.entrySet();
        if (AbstractC14982b.m52392a(setEntrySet) && setEntrySet.isEmpty()) {
            z11 = false;
        } else {
            Iterator it = setEntrySet.iterator();
            while (it.hasNext()) {
                if (ArraysKt.contains(f60289h, ((Map.Entry) it.next()).getKey())) {
                    z11 = true;
                    break;
                }
            }
            z11 = false;
        }
        Set<Map.Entry> setEntrySet2 = permissions.entrySet();
        if (AbstractC14982b.m52392a(setEntrySet2) && setEntrySet2.isEmpty()) {
            z12 = false;
        } else {
            for (Map.Entry entry : setEntrySet2) {
                if (ArraysKt.contains(f60289h, entry.getKey()) && ((Boolean) entry.getValue()).booleanValue()) {
                    z12 = true;
                    break;
                }
            }
            z12 = false;
        }
        Set setEntrySet3 = permissions.entrySet();
        if (AbstractC14982b.m52392a(setEntrySet3) && setEntrySet3.isEmpty()) {
            z13 = false;
        } else {
            Iterator it2 = setEntrySet3.iterator();
            while (it2.hasNext()) {
                if (ArraysKt.contains(new String[]{"android.permission.CAMERA"}, ((Map.Entry) it2.next()).getKey())) {
                    z13 = true;
                    break;
                }
            }
            z13 = false;
        }
        Set<Map.Entry> setEntrySet4 = permissions.entrySet();
        if (AbstractC14982b.m52392a(setEntrySet4) && setEntrySet4.isEmpty()) {
            z14 = false;
        } else {
            for (Map.Entry entry2 : setEntrySet4) {
                if (ArraysKt.contains(new String[]{"android.permission.CAMERA"}, entry2.getKey()) && ((Boolean) entry2.getValue()).booleanValue()) {
                    z14 = true;
                    break;
                }
            }
            z14 = false;
        }
        boolean z16 = z13 && !z14;
        if (z11 && !z12) {
            z15 = true;
        }
        if (z16 || z15) {
            onAllDenied.invoke(Boolean.valueOf(z16), Boolean.valueOf(z15));
        } else if (z14) {
            onCameraGranted.invoke();
        } else if (z12) {
            onGalleryGranted.invoke();
        }
    }

    /* renamed from: e */
    public final void m65537e(Map permissions, Function0 onAllGranted, Function0 onFailed) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(onAllGranted, "onAllGranted");
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        Set<Map.Entry> setEntrySet = permissions.entrySet();
        if (!AbstractC14982b.m52392a(setEntrySet) || !setEntrySet.isEmpty()) {
            for (Map.Entry entry : setEntrySet) {
                if (ArraysKt.contains(f60288g, entry.getKey()) && ((Boolean) entry.getValue()).booleanValue()) {
                    onAllGranted.invoke();
                    return;
                }
            }
        }
        onFailed.invoke();
    }

    /* renamed from: f */
    public final boolean m65538f() {
        return this.f60293d;
    }

    /* renamed from: g */
    public final boolean m65539g() {
        return m65542j("android.permission.CAMERA");
    }

    /* renamed from: h */
    public final boolean m65540h() {
        for (String str : f60289h) {
            if (m65542j(str)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: i */
    public final boolean m65541i() {
        return Build.VERSION.SDK_INT >= 34 && m65542j("android.permission.READ_MEDIA_VISUAL_USER_SELECTED") && !m65542j("android.permission.READ_MEDIA_IMAGES");
    }

    /* renamed from: j */
    public final boolean m65542j(String str) {
        return ContextCompat.m6897a(this.f60290a, str) == 0;
    }

    /* renamed from: k */
    public final boolean m65543k() {
        return this.f60294e;
    }

    /* renamed from: l */
    public final boolean m65544l() {
        return m65540h() && m65539g();
    }

    /* renamed from: m */
    public final void m65545m(String[] permissions, C1529c c1529c) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        this.f60291b.mo19494G(false);
        this.f60294e = true;
        this.f60292c.mo1242b(permissions, c1529c);
    }

    /* renamed from: o */
    public final boolean m65546o(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!m65540h()) {
            for (String str : f60289h) {
                if (AbstractC1528b.m6731z(activity, str)) {
                    return true;
                }
            }
        }
        return false;
    }
}
