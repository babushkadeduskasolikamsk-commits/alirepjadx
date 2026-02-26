package android.taobao.windvane.view;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import p235g0.AbstractC14664e;

/* loaded from: classes3.dex */
public class WebWaitingView extends RelativeLayout {
    public WebWaitingView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m1098a(context);
    }

    /* renamed from: a */
    public final void m1098a(Context context) {
        float f11 = context.getResources().getDisplayMetrics().density;
        float f12 = 20.0f * f11;
        View view = new View(context);
        view.setId(101);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(f12);
        gradientDrawable.setColor(-12303292);
        gradientDrawable.setAlpha(150);
        view.setBackground(gradientDrawable);
        int i11 = (int) (f11 * 120.0f);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i11, i11);
        layoutParams.addRule(13);
        addView(view, layoutParams);
        View progressBar = new ProgressBar(context);
        progressBar.setId(102);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(14);
        layoutParams2.addRule(6, 101);
        layoutParams2.topMargin = ((int) f12) + 10;
        addView(progressBar, layoutParams2);
        TextView textView = new TextView(context);
        textView.setText(AbstractC14664e.m51692c() ? "正在加载" : "Loading");
        textView.setTextColor(-1);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.addRule(14);
        layoutParams3.addRule(3, 102);
        addView(textView, layoutParams3);
    }

    public WebWaitingView(Context context) {
        super(context);
        m1098a(context);
    }
}
