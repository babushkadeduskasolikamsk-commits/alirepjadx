package u10;

import android.R;
import android.app.Dialog;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* renamed from: u10.a */
/* loaded from: classes5.dex */
public class ViewOnTouchListenerC21971a implements View.OnTouchListener {

    /* renamed from: a */
    public final Dialog f65386a;

    /* renamed from: b */
    public final int f65387b;

    /* renamed from: c */
    public final int f65388c;

    /* renamed from: d */
    public final int f65389d;

    public ViewOnTouchListenerC21971a(Dialog dialog, Rect rect) {
        this.f65386a = dialog;
        this.f65387b = rect.left;
        this.f65388c = rect.top;
        this.f65389d = ViewConfiguration.get(dialog.getContext()).getScaledWindowTouchSlop();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        View viewFindViewById = view.findViewById(R.id.content);
        int left = this.f65387b + viewFindViewById.getLeft();
        int width = viewFindViewById.getWidth() + left;
        if (new RectF(left, this.f65388c + viewFindViewById.getTop(), width, viewFindViewById.getHeight() + r3).contains(motionEvent.getX(), motionEvent.getY())) {
            return false;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        if (motionEvent.getAction() == 1) {
            motionEventObtain.setAction(4);
        }
        if (Build.VERSION.SDK_INT < 28) {
            motionEventObtain.setAction(0);
            int i11 = this.f65389d;
            motionEventObtain.setLocation((-i11) - 1, (-i11) - 1);
        }
        view.performClick();
        return this.f65386a.onTouchEvent(motionEventObtain);
    }
}
