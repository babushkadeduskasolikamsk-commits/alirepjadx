package p007a3;

import android.os.Build;
import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.ArrayList;
import java.util.List;

/* renamed from: a3.z */
/* loaded from: classes3.dex */
public class C0106z {

    /* renamed from: a */
    public final Object f204a;

    /* renamed from: a3.z$a */
    public static class a extends AccessibilityNodeProvider {

        /* renamed from: a */
        public final C0106z f205a;

        public a(C0106z c0106z) {
            this.f205a = c0106z;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo createAccessibilityNodeInfo(int i11) {
            C0105y c0105yMo370b = this.f205a.mo370b(i11);
            if (c0105yMo370b == null) {
                return null;
            }
            return c0105yMo370b.m301V0();
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public List findAccessibilityNodeInfosByText(String str, int i11) {
            List listM371c = this.f205a.m371c(str, i11);
            if (listM371c == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int size = listM371c.size();
            for (int i12 = 0; i12 < size; i12++) {
                arrayList.add(((C0105y) listM371c.get(i12)).m301V0());
            }
            return arrayList;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public boolean performAction(int i11, int i12, Bundle bundle) {
            return this.f205a.mo374f(i11, i12, bundle);
        }
    }

    /* renamed from: a3.z$b */
    public static class b extends a {
        public b(C0106z c0106z) {
            super(c0106z);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo findFocus(int i11) {
            C0105y c0105yMo372d = this.f205a.mo372d(i11);
            if (c0105yMo372d == null) {
                return null;
            }
            return c0105yMo372d.m301V0();
        }
    }

    /* renamed from: a3.z$c */
    public static class c extends b {
        public c(C0106z c0106z) {
            super(c0106z);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public void addExtraDataToAccessibilityNodeInfo(int i11, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
            this.f205a.m369a(i11, C0105y.m252W0(accessibilityNodeInfo), str, bundle);
        }
    }

    public C0106z() {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f204a = new c(this);
        } else {
            this.f204a = new b(this);
        }
    }

    /* renamed from: b */
    public C0105y mo370b(int i11) {
        return null;
    }

    /* renamed from: c */
    public List m371c(String str, int i11) {
        return null;
    }

    /* renamed from: d */
    public C0105y mo372d(int i11) {
        return null;
    }

    /* renamed from: e */
    public Object m373e() {
        return this.f204a;
    }

    /* renamed from: f */
    public boolean mo374f(int i11, int i12, Bundle bundle) {
        return false;
    }

    public C0106z(Object obj) {
        this.f204a = obj;
    }

    /* renamed from: a */
    public void m369a(int i11, C0105y c0105y, String str, Bundle bundle) {
    }
}
