package p284i0;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.p125uc.webview.export.extension.UCExtension;
import java.util.concurrent.atomic.AtomicBoolean;
import p235g0.AbstractC14664e;

/* renamed from: i0.a */
/* loaded from: classes3.dex */
public class C15233a {

    /* renamed from: a */
    public Context f45115a;

    /* renamed from: b */
    public View f45116b;

    /* renamed from: c */
    public AtomicBoolean f45117c;

    /* renamed from: d */
    public PopupWindow f45118d;

    /* renamed from: e */
    public FrameLayout f45119e;

    /* renamed from: f */
    public LinearLayout f45120f;

    /* renamed from: g */
    public Animation f45121g;

    /* renamed from: h */
    public boolean f45122h;

    /* renamed from: i */
    public int f45123i;

    /* renamed from: j */
    public String f45124j;

    /* renamed from: i0.a$a */
    public class a implements PopupWindow.OnDismissListener {
        public a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            if (!C15233a.this.f45122h) {
                C15233a.this.f45122h = true;
                return;
            }
            View childAt = C15233a.this.f45120f.getChildAt(C15233a.this.f45123i);
            if (childAt != null) {
                childAt.performClick();
            }
        }
    }

    /* renamed from: i0.a$b */
    public class b implements View.OnTouchListener {

        /* renamed from: a */
        public final /* synthetic */ Button f45126a;

        public b(Button button) {
            this.f45126a = button;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int top = C15233a.this.f45120f.getTop();
            int y11 = (int) motionEvent.getY();
            if (motionEvent.getAction() == 1 && y11 < top) {
                this.f45126a.performClick();
            }
            return true;
        }
    }

    public C15233a(Context context, View view, String[] strArr, View.OnClickListener onClickListener) {
        this(context, view, null, strArr, onClickListener);
    }

    /* renamed from: f */
    public void m53096f() {
        if (this.f45117c.get()) {
            this.f45122h = false;
            this.f45118d.dismiss();
            if (this.f45118d.isShowing()) {
                return;
            }
            this.f45117c.compareAndSet(true, false);
        }
    }

    /* renamed from: g */
    public final void m53097g(String str, String[] strArr, View.OnClickListener onClickListener) {
        FrameLayout frameLayout = new FrameLayout(this.f45115a);
        this.f45119e = frameLayout;
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        LinearLayout linearLayout = new LinearLayout(this.f45115a);
        this.f45120f = linearLayout;
        linearLayout.setOrientation(1);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 80;
        this.f45120f.setLayoutParams(layoutParams);
        this.f45120f.setBackgroundColor(-7829368);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        if (!TextUtils.isEmpty(str)) {
            Button button = new Button(this.f45115a);
            button.setText(str);
            button.setBackgroundColor(-657931);
            button.setTextColor(-7829368);
            button.setLayoutParams(layoutParams2);
            this.f45120f.addView(button);
            TextView textView = new TextView(this.f45115a);
            textView.setHeight(4);
            this.f45120f.addView(textView);
        }
        if (strArr != null) {
            for (String str2 : strArr) {
                Button button2 = new Button(this.f45115a);
                button2.setText(str2);
                button2.setTag(str2);
                button2.setBackgroundColor(-657931);
                button2.setTextColor(UCExtension.EXTEND_INPUT_TYPE_MASK);
                button2.setLayoutParams(layoutParams2);
                button2.setOnClickListener(onClickListener);
                this.f45120f.addView(button2);
                TextView textView2 = new TextView(this.f45115a);
                textView2.setHeight(2);
                this.f45120f.addView(textView2);
            }
        }
        Button button3 = new Button(this.f45115a);
        button3.setText(!TextUtils.isEmpty(this.f45124j) ? this.f45124j : AbstractC14664e.m51692c() ? "取消" : "Cancel");
        button3.setBackgroundColor(-657931);
        button3.setTextColor(-7829368);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = 4;
        button3.setLayoutParams(layoutParams3);
        this.f45120f.addView(button3);
        this.f45119e.addView(this.f45120f);
        button3.setOnClickListener(onClickListener);
        this.f45119e.setOnTouchListener(new b(button3));
    }

    /* renamed from: h */
    public final void m53098h() {
        PopupWindow popupWindow = new PopupWindow(this.f45115a);
        this.f45118d = popupWindow;
        popupWindow.setContentView(this.f45119e);
        this.f45118d.setWidth(-1);
        this.f45118d.setHeight(-1);
        this.f45118d.setFocusable(true);
        this.f45118d.setOutsideTouchable(true);
        this.f45118d.setBackgroundDrawable(new ColorDrawable(2130706432));
        m53095e(this.f45118d);
        this.f45118d.setOnDismissListener(new a());
    }

    /* renamed from: i */
    public void m53099i() {
        if (this.f45117c.compareAndSet(false, true)) {
            try {
                this.f45118d.showAtLocation(this.f45116b, 81, 0, 0);
                this.f45120f.startAnimation(this.f45121g);
                this.f45118d.update();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    public C15233a(Context context, View view, String str, String[] strArr, View.OnClickListener onClickListener) {
        this(context, view, str, strArr, onClickListener, null);
    }

    public C15233a(Context context, View view, String str, String[] strArr, View.OnClickListener onClickListener, String str2) {
        this.f45117c = new AtomicBoolean(false);
        this.f45122h = true;
        this.f45123i = 4;
        this.f45115a = context;
        this.f45116b = view;
        this.f45124j = str2;
        m53097g(str, strArr, onClickListener);
        m53098h();
        TranslateAnimation translateAnimation = new TranslateAnimation(2, 0.0f, 2, 0.0f, 1, 1.0f, 1, 0.0f);
        this.f45121g = translateAnimation;
        translateAnimation.setDuration(250L);
    }

    /* renamed from: e */
    public final void m53095e(PopupWindow popupWindow) {
    }
}
