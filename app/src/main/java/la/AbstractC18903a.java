package la;

import android.R;
import android.app.Activity;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import com.google.android.material.snackbar.Snackbar;
import p620t9.AbstractC21814g;
import p672v9.C22438a;

/* renamed from: la.a */
/* loaded from: classes4.dex */
public abstract class AbstractC18903a {
    /* renamed from: a */
    public static void m60764a(Snackbar snackbar) {
        TextView textView = (TextView) snackbar.m39797G().findViewById(AbstractC21814g.f64397G);
        if (textView != null) {
            textView.setMaxLines(3);
        }
    }

    /* renamed from: b */
    public static void m60765b(Activity activity, String str, int i11, String str2, View.OnClickListener onClickListener) {
        if (activity == null) {
            activity = C22438a.m71626h().m71627f();
        }
        if (activity != null) {
            View viewFindViewById = activity.findViewById(R.id.content);
            if (viewFindViewById == null) {
                viewFindViewById = activity.getWindow().getDecorView();
            }
            m60767d(viewFindViewById, str, i11, str2, onClickListener);
        }
    }

    /* renamed from: c */
    public static void m60766c(View view, String str, int i11) {
        Snackbar snackbarM39842k0;
        try {
            snackbarM39842k0 = Snackbar.m39842k0(view, str, i11);
        } catch (Exception unused) {
            snackbarM39842k0 = null;
        }
        if (snackbarM39842k0 != null) {
            m60764a(snackbarM39842k0);
            snackbarM39842k0.mo39813W();
        } else {
            if (view == null || view.getContext() == null) {
                return;
            }
            Toast.makeText(view.getContext(), str, i11).show();
        }
    }

    /* renamed from: d */
    public static void m60767d(View view, String str, int i11, String str2, View.OnClickListener onClickListener) {
        Snackbar snackbarM39842k0;
        try {
            snackbarM39842k0 = Snackbar.m39842k0(view, str, i11);
        } catch (Exception unused) {
            snackbarM39842k0 = null;
        }
        if (snackbarM39842k0 != null) {
            snackbarM39842k0.m39847m0(str2, onClickListener);
            m60764a(snackbarM39842k0);
            snackbarM39842k0.mo39813W();
        } else {
            if (view == null || view.getContext() == null) {
                return;
            }
            Toast.makeText(view.getContext(), str, i11).show();
        }
    }

    /* renamed from: e */
    public static void m60768e(String str, int i11) {
        Activity activityM71627f = C22438a.m71626h().m71627f();
        if (activityM71627f != null) {
            View viewFindViewById = activityM71627f.findViewById(R.id.content);
            if (viewFindViewById == null) {
                viewFindViewById = activityM71627f.getWindow().getDecorView();
            }
            m60766c(viewFindViewById, str, i11);
        }
    }
}
