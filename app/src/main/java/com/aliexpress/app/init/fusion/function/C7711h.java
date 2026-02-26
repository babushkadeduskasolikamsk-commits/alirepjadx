package com.aliexpress.app.init.fusion.function;

import android.app.Activity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.aliexpress.aer.core.mixer.experimental.view.AerMixerBottomSheetActivity;
import com.aliexpress.aer.core.mixer.experimental.view.AerMixerBottomSheetFragment;
import com.aliexpress.service.app.BaseApplication;
import com.fusion.functions.InterfaceC8684c;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kw.InterfaceC18801k;

/* renamed from: com.aliexpress.app.init.fusion.function.h */
/* loaded from: classes.dex */
public final class C7711h implements InterfaceC8684c {

    /* renamed from: a */
    public final String f23784a = "hideKeyboard";

    @Override // com.fusion.functions.InterfaceC8684c
    /* renamed from: a */
    public InterfaceC18801k mo20860a(InterfaceC8684c.a args, InterfaceC8684c.b uiController) {
        Object objPrevious;
        View viewM9549S2;
        View rootView;
        View viewM9549S22;
        View rootView2;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(uiController, "uiController");
        List listM30689f = BaseApplication.m30689f();
        Intrinsics.checkNotNullExpressionValue(listM30689f, "allActivities(...)");
        Activity activity = (Activity) CollectionsKt.lastOrNull(listM30689f);
        if (activity == null) {
            return null;
        }
        Object systemService = activity.getSystemService("input_method");
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        if (inputMethodManager == null) {
            return null;
        }
        View currentFocus = activity.getCurrentFocus();
        if (currentFocus != null) {
            inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
            currentFocus.clearFocus();
        } else if (activity instanceof AerMixerBottomSheetActivity) {
            AerMixerBottomSheetFragment aerMixerBottomSheetFragmentM20598q2 = ((AerMixerBottomSheetActivity) activity).getBottomSheetDialog();
            if (aerMixerBottomSheetFragmentM20598q2 == null || (viewM9549S22 = aerMixerBottomSheetFragmentM20598q2.m9549S2()) == null || (rootView2 = viewM9549S22.getRootView()) == null) {
                return null;
            }
            inputMethodManager.hideSoftInputFromWindow(rootView2.getWindowToken(), 0);
            rootView2.clearFocus();
        } else if (activity instanceof FragmentActivity) {
            List listM9705F0 = ((FragmentActivity) activity).m9661l1().m9705F0();
            Intrinsics.checkNotNullExpressionValue(listM9705F0, "getFragments(...)");
            ListIterator listIterator = listM9705F0.listIterator(listM9705F0.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
                if (((Fragment) objPrevious).m9586g3()) {
                    break;
                }
            }
            Fragment fragment = (Fragment) objPrevious;
            if (fragment != null && (viewM9549S2 = fragment.m9549S2()) != null && (rootView = viewM9549S2.getRootView()) != null) {
                inputMethodManager.hideSoftInputFromWindow(rootView.getWindowToken(), 0);
                rootView.clearFocus();
            }
        }
        return null;
    }

    @Override // com.fusion.functions.InterfaceC8684c
    public String getName() {
        return this.f23784a;
    }
}
