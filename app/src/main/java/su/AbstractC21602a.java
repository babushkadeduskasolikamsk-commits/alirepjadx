package su;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.util.Log;
import androidx.appcompat.app.DialogInterfaceC0516c;
import androidx.core.app.AbstractC1528b;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.aliexpress.service.utils.permission.AfterPermissionGranted;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: su.a */
/* loaded from: classes4.dex */
public abstract class AbstractC21602a {

    /* renamed from: su.a$a */
    public class a implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Object f63967a;

        /* renamed from: b */
        public final /* synthetic */ String[] f63968b;

        /* renamed from: c */
        public final /* synthetic */ int f63969c;

        public a(Object obj, String[] strArr, int i11) {
            this.f63967a = obj;
            this.f63968b = strArr;
            this.f63969c = i11;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            AbstractC21602a.m69282b(this.f63967a, this.f63968b, this.f63969c);
        }
    }

    /* renamed from: su.a$b */
    /* loaded from: classes.dex */
    public interface b extends AbstractC1528b.h {
        /* renamed from: E1 */
        void mo17646E1(int i11, List list);

        /* renamed from: L */
        void mo17657L(int i11, List list);
    }

    /* renamed from: a */
    public static void m69281a(Object obj) {
        if (!(obj instanceof Fragment) && !(obj instanceof Activity)) {
            throw new IllegalArgumentException("Caller must be an Activity or a Fragment.");
        }
        if (!(obj instanceof b)) {
            throw new IllegalArgumentException("Caller must implement PermissionCallbacks.");
        }
    }

    /* renamed from: b */
    public static void m69282b(Object obj, String[] strArr, int i11) {
        m69281a(obj);
        if (obj instanceof Activity) {
            AbstractC1528b.m6729x((Activity) obj, strArr, i11);
        } else if (obj instanceof Fragment) {
            try {
                ((Fragment) obj).m9610o4(strArr, i11);
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: c */
    public static Activity m69283c(Object obj) {
        if (obj instanceof Activity) {
            return (Activity) obj;
        }
        if (obj instanceof Fragment) {
            return ((Fragment) obj).m9576d2();
        }
        return null;
    }

    /* renamed from: d */
    public static boolean m69284d(Context context, String... strArr) {
        if (Build.VERSION.SDK_INT < 23) {
            return true;
        }
        for (String str : strArr) {
            if (ContextCompat.m6897a(context, str) != 0) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: e */
    public static void m69285e(int i11, String[] strArr, int[] iArr, Object obj) throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        m69281a(obj);
        b bVar = (b) obj;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i12 = 0; i12 < strArr.length; i12++) {
            String str = strArr[i12];
            if (iArr[i12] == 0) {
                arrayList.add(str);
            } else {
                arrayList2.add(str);
            }
        }
        if (!arrayList.isEmpty()) {
            bVar.mo17646E1(i11, arrayList);
        }
        if (!arrayList2.isEmpty()) {
            bVar.mo17657L(i11, arrayList2);
        }
        if (arrayList.isEmpty() || !arrayList2.isEmpty()) {
            return;
        }
        m69289i(obj, i11);
    }

    /* renamed from: f */
    public static boolean m69286f(Object obj, String str) {
        return !m69290j(obj, str);
    }

    /* renamed from: g */
    public static void m69287g(Object obj, String str, int i11, int i12, int i13, String... strArr) {
        m69281a(obj);
        boolean z11 = false;
        for (String str2 : strArr) {
            z11 = z11 || m69290j(obj, str2);
        }
        if (z11) {
            new DialogInterfaceC0516c.a(m69283c(obj)).m1524j(str).m1518d(false).m1530p(i11, new a(obj, strArr, i13)).m1515a().show();
        } else {
            m69282b(obj, strArr, i13);
        }
    }

    /* renamed from: h */
    public static void m69288h(Object obj, String str, int i11, String... strArr) {
        m69287g(obj, str, R.string.ok, R.string.cancel, i11, strArr);
    }

    /* renamed from: i */
    public static void m69289i(Object obj, int i11) throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        for (Method method : obj.getClass().getDeclaredMethods()) {
            if (method.isAnnotationPresent(AfterPermissionGranted.class) && ((AfterPermissionGranted) method.getAnnotation(AfterPermissionGranted.class)).value() == i11) {
                if (method.getParameterTypes().length > 0) {
                    throw new RuntimeException("Cannot execute non-void method " + method.getName());
                }
                try {
                    if (!method.isAccessible()) {
                        method.setAccessible(true);
                    }
                    method.invoke(obj, null);
                } catch (IllegalAccessException e11) {
                    Log.e("EasyPermissions", "runDefaultMethod:IllegalAccessException", e11);
                } catch (InvocationTargetException e12) {
                    Log.e("EasyPermissions", "runDefaultMethod:InvocationTargetException", e12);
                }
            }
        }
    }

    /* renamed from: j */
    public static boolean m69290j(Object obj, String str) {
        if (obj instanceof Activity) {
            return AbstractC1528b.m6731z((Activity) obj, str);
        }
        if (obj instanceof Fragment) {
            return ((Fragment) obj).m9522G4(str);
        }
        return false;
    }

    /* renamed from: k */
    public static boolean m69291k(Object obj, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (m69286f(obj, (String) it.next())) {
                return true;
            }
        }
        return false;
    }
}
