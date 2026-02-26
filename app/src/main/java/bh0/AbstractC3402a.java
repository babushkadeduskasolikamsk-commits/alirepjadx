package bh0;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.util.LongSparseArray;
import androidx.core.content.ContextCompat;
import hh0.AbstractC15131a;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import ru.mail.libverify.utils.permissions.ShadowActivity;

/* renamed from: bh0.a */
/* loaded from: classes6.dex */
public abstract class AbstractC3402a {

    /* renamed from: a */
    public static final AtomicInteger f11957a = new AtomicInteger(0);

    /* renamed from: b */
    public static final LongSparseArray f11958b = new LongSparseArray();

    /* renamed from: bh0.a$a */
    public interface a {
        /* renamed from: a */
        void mo15235a(String str);

        /* renamed from: a */
        void mo15236a(boolean z11);

        /* renamed from: b */
        void mo15237b(String str);
    }

    /* renamed from: a */
    public static void m15233a(int i11, String[] strArr, int[] iArr) {
        a aVar;
        synchronized (AbstractC3402a.class) {
            try {
                LongSparseArray longSparseArray = f11958b;
                long j11 = i11;
                aVar = (a) longSparseArray.get(j11);
                if (aVar != null) {
                    longSparseArray.remove(j11);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (aVar != null) {
            int i12 = 0;
            for (int i13 = 0; i13 < strArr.length; i13++) {
                if (iArr[i13] == 0) {
                    aVar.mo15235a(strArr[i13]);
                    i12++;
                } else {
                    aVar.mo15237b(strArr[i13]);
                }
            }
            aVar.mo15236a(i12 == strArr.length);
        }
    }

    /* renamed from: b */
    public static void m15234b(Context context, String[] strArr, a aVar) {
        AbstractC15131a.m52863l("PermissionRequester", "income permissions %s", Arrays.toString(strArr));
        if (Build.VERSION.SDK_INT < 23) {
            for (String str : strArr) {
                aVar.mo15235a(str);
            }
            aVar.mo15236a(true);
            return;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str2 : strArr) {
            if (ContextCompat.m6897a(context, str2) == 0) {
                AbstractC15131a.m52863l("PermissionRequester", "permission granted %s", str2);
                aVar.mo15235a(str2);
            } else {
                arrayList.add(str2);
            }
        }
        if (arrayList.isEmpty()) {
            AbstractC15131a.m52861j("PermissionRequester", "no permissions to request");
            aVar.mo15236a(true);
            return;
        }
        AbstractC15131a.m52863l("PermissionRequester", "permissions to request %s", arrayList);
        Intent intent = new Intent(context, (Class<?>) ShadowActivity.class);
        int andIncrement = f11957a.getAndIncrement();
        synchronized (AbstractC3402a.class) {
            f11958b.put(andIncrement, aVar);
        }
        intent.setFlags(268435456);
        intent.putExtra(CommonUrlParts.REQUEST_ID, andIncrement);
        intent.putExtra("permissions", (String[]) arrayList.toArray(new String[arrayList.size()]));
        context.startActivity(intent);
    }
}
