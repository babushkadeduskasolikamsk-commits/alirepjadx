package kg;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import androidx.view.Lifecycle;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d;
import com.aliexpress.service.app.BaseApplication;
import com.fusion.functions.InterfaceC8684c;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kw.InterfaceC18801k;
import p364kf.C17759a;

/* renamed from: kg.c */
/* loaded from: classes.dex */
public final class C17766c implements InterfaceC8684c {

    /* renamed from: a */
    public final WeakReference f52756a;

    /* renamed from: b */
    public final String f52757b;

    public C17766c(WeakReference presenter) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        this.f52756a = presenter;
        this.f52757b = "navbar_navigate_back";
    }

    @Override // com.fusion.functions.InterfaceC8684c
    /* renamed from: a */
    public InterfaceC18801k mo20860a(InterfaceC8684c.a args, InterfaceC8684c.b uiController) {
        Object next;
        Lifecycle lifecycleMo1133U1;
        Lifecycle.State stateMo10258b;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(uiController, "uiController");
        if (C17759a.m57808F0()) {
            InterfaceC5141d interfaceC5141d = (InterfaceC5141d) this.f52756a.get();
            if (interfaceC5141d != null && !interfaceC5141d.mo21005n()) {
                interfaceC5141d.mo20995d();
            }
        } else {
            List listM30689f = BaseApplication.m30689f();
            Intrinsics.checkNotNullExpressionValue(listM30689f, "allActivities(...)");
            Iterator it = listM30689f.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                Activity activity = (Activity) next;
                AppCompatActivity appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
                if ((appCompatActivity == null || (lifecycleMo1133U1 = appCompatActivity.mo1133U1()) == null || (stateMo10258b = lifecycleMo1133U1.mo10258b()) == null) ? false : stateMo10258b.isAtLeast(Lifecycle.State.RESUMED)) {
                    break;
                }
            }
            Activity activity2 = (Activity) next;
            if (activity2 != null) {
                activity2.onBackPressed();
            }
        }
        return null;
    }

    @Override // com.fusion.functions.InterfaceC8684c
    public String getName() {
        return this.f52757b;
    }
}
