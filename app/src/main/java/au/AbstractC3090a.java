package au;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import ca.DialogC3636a;
import p720wt.AbstractC22820a;
import p720wt.AbstractC22821b;
import p720wt.AbstractC22822c;

/* renamed from: au.a */
/* loaded from: classes4.dex */
public abstract class AbstractC3090a {

    /* renamed from: au.a$a */
    public class a implements View.OnTouchListener {

        /* renamed from: a */
        public final /* synthetic */ DialogC3636a f11276a;

        public a(DialogC3636a dialogC3636a) {
            this.f11276a = dialogC3636a;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            this.f11276a.cancel();
            return true;
        }
    }

    /* renamed from: a */
    public static DialogC3636a m14450a(Activity activity, String str, View view, View view2) throws Resources.NotFoundException {
        if (activity == null || view == null) {
            return null;
        }
        View viewInflate = ((LayoutInflater) activity.getSystemService("layout_inflater")).inflate(AbstractC22822c.f67743f, (ViewGroup) null);
        View viewFindViewById = viewInflate.findViewById(AbstractC22821b.f67727e);
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        view.getLocationOnScreen(iArr);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) viewFindViewById.getLayoutParams();
        Drawable drawable = activity.getResources().getDrawable(AbstractC22820a.f67721a, null);
        int minimumWidth = drawable.getMinimumWidth();
        int minimumHeight = drawable.getMinimumHeight();
        layoutParams.leftMargin = (iArr[0] + (view.getWidth() / 2)) - (minimumWidth / 2);
        layoutParams.topMargin = iArr[1] - (minimumHeight / 2);
        DialogC3636a dialogC3636a = (DialogC3636a) DialogC3636a.m15820g(activity, str, new DialogC3636a.a(viewInflate, 0, 0), view2, activity.getWindow());
        if (dialogC3636a != null) {
            dialogC3636a.m15822e(new a(dialogC3636a));
        }
        return dialogC3636a;
    }
}
