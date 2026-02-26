package k60;

import android.content.Context;
import android.content.pm.PackageManager;
import com.yandex.authsdk.internal.C13392e;
import com.yandex.authsdk.internal.strategy.LoginType;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import k60.C17689a;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: k60.c */
/* loaded from: classes5.dex */
public final class C17691c {

    /* renamed from: a */
    public final Context f52516a;

    /* renamed from: b */
    public final C13392e f52517b;

    /* renamed from: c */
    public final List f52518c;

    /* renamed from: k60.c$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f52519a;

        static {
            int[] iArr = new int[LoginType.values().length];
            try {
                iArr[LoginType.NATIVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LoginType.CHROME_TAB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LoginType.WEBVIEW.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f52519a = iArr;
        }
    }

    public C17691c(Context context, C13392e packageManagerHelper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(packageManagerHelper, "packageManagerHelper");
        this.f52516a = context;
        this.f52517b = packageManagerHelper;
        this.f52518c = CollectionsKt.listOf((Object[]) new LoginType[]{LoginType.NATIVE, LoginType.CHROME_TAB, LoginType.WEBVIEW});
    }

    /* renamed from: a */
    public final AbstractC17690b m57628a(LoginType preferredLoginType) {
        AbstractC17690b abstractC17690bM57632b;
        Intrinsics.checkNotNullParameter(preferredLoginType, "preferredLoginType");
        Integer numValueOf = Integer.valueOf(this.f52518c.indexOf(preferredLoginType));
        AbstractC17690b abstractC17690b = null;
        if (numValueOf.intValue() == -1) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
        List list = this.f52518c;
        Iterator it = list.subList(iIntValue, list.size()).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            int i11 = a.f52519a[((LoginType) it.next()).ordinal()];
            if (i11 == 1) {
                abstractC17690bM57632b = C17692d.f52520e.m57632b(this.f52517b);
            } else if (i11 == 2) {
                C17689a.a aVar = C17689a.f52509e;
                PackageManager packageManager = this.f52516a.getPackageManager();
                Intrinsics.checkNotNullExpressionValue(packageManager, "context.packageManager");
                abstractC17690bM57632b = aVar.m57621a(packageManager);
            } else {
                if (i11 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                abstractC17690bM57632b = C17693e.f52525d.m57635a();
            }
            if (abstractC17690bM57632b != null) {
                abstractC17690b = abstractC17690bM57632b;
                break;
            }
        }
        if (abstractC17690b != null) {
            return abstractC17690b;
        }
        throw new NoSuchElementException("No element of the collection was transformed to a non-null value.");
    }
}
