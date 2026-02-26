package p665v2;

import android.location.Location;
import android.os.Bundle;
import java.util.List;

/* renamed from: v2.a */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC22331a {
    /* renamed from: b */
    public static void m71232b(InterfaceC22332b interfaceC22332b, List list) {
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            interfaceC22332b.onLocationChanged((Location) list.get(i11));
        }
    }

    /* renamed from: a */
    public static void m71231a(InterfaceC22332b interfaceC22332b, int i11) {
    }

    /* renamed from: c */
    public static void m71233c(InterfaceC22332b interfaceC22332b, String str) {
    }

    /* renamed from: d */
    public static void m71234d(InterfaceC22332b interfaceC22332b, String str) {
    }

    /* renamed from: e */
    public static void m71235e(InterfaceC22332b interfaceC22332b, String str, int i11, Bundle bundle) {
    }
}
