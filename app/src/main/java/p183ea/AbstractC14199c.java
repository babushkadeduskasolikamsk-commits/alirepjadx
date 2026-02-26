package p183ea;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.Display;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.p125uc.webview.export.extension.UCExtension;
import p620t9.AbstractC21814g;
import p620t9.AbstractC21816i;

/* renamed from: ea.c */
/* loaded from: classes4.dex */
public abstract class AbstractC14199c {

    /* renamed from: ea.c$a */
    public static class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ MenuItem f41971a;

        /* renamed from: b */
        public final /* synthetic */ Activity f41972b;

        public a(c cVar, MenuItem menuItem, Activity activity) {
            this.f41971a = menuItem;
            this.f41972b = activity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f41972b.onMenuItemSelected(0, this.f41971a);
        }
    }

    /* renamed from: ea.c$b */
    public static class b implements View.OnLongClickListener {

        /* renamed from: a */
        public final /* synthetic */ Activity f41973a;

        /* renamed from: b */
        public final /* synthetic */ MenuItem f41974b;

        public b(Activity activity, MenuItem menuItem) {
            this.f41973a = activity;
            this.f41974b = menuItem;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            Display defaultDisplay = this.f41973a.getWindowManager().getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getSize(point);
            int i11 = point.x;
            Toast toastMakeText = Toast.makeText(this.f41973a, this.f41974b.getTitle(), 0);
            toastMakeText.setGravity(48, i11 / 5, AbstractC14199c.m50224a(this.f41973a, 48.0f));
            toastMakeText.show();
            return true;
        }
    }

    /* renamed from: ea.c$c */
    public interface c {
    }

    /* renamed from: a */
    public static int m50224a(Context context, float f11) {
        return (int) TypedValue.applyDimension(1, f11, context.getResources().getDisplayMetrics());
    }

    /* renamed from: b */
    public static C14198b m50225b(int i11) {
        switch (i11) {
            case 1:
                return new C14198b(1, AbstractC21816i.f64454m, Color.parseColor("#e0e0e0"), Color.parseColor("#c7c7c7"), UCExtension.EXTEND_INPUT_TYPE_MASK);
            case 2:
                return new C14198b(1, AbstractC21816i.f64454m, Color.parseColor("#606060"), Color.parseColor("#3e3e3e"), -1);
            case 3:
                return new C14198b(1, AbstractC21816i.f64454m, Color.parseColor("#f2403b"), Color.parseColor("#f2403b"), -1);
            case 4:
                return new C14198b(1, AbstractC21816i.f64454m, Color.parseColor("#33B5E5"), Color.parseColor("#0099CC"), -1);
            case 5:
                return new C14198b(1, AbstractC21816i.f64454m, Color.parseColor("#99CC00"), Color.parseColor("#669900"), -1);
            case 6:
                return new C14198b(1, AbstractC21816i.f64454m, Color.parseColor("#AA66CC"), Color.parseColor("#9933CC"), -1);
            case 7:
                return new C14198b(1, AbstractC21816i.f64454m, Color.parseColor("#FF9800"), Color.parseColor("#FF9800"), -1);
            case 8:
                return new C14198b(2, AbstractC21816i.f64455n, Color.parseColor("#e0e0e0"), Color.parseColor("#c7c7c7"), UCExtension.EXTEND_INPUT_TYPE_MASK);
            case 9:
                return new C14198b(2, AbstractC21816i.f64455n, Color.parseColor("#606060"), Color.parseColor("#3e3e3e"), -1);
            case 10:
                return new C14198b(2, AbstractC21816i.f64455n, Color.parseColor("#FF4444"), Color.parseColor("#CC0000"), -1);
            case 11:
                return new C14198b(2, AbstractC21816i.f64455n, Color.parseColor("#33B5E5"), Color.parseColor("#0099CC"), -1);
            case 12:
                return new C14198b(2, AbstractC21816i.f64455n, Color.parseColor("#99CC00"), Color.parseColor("#669900"), -1);
            case 13:
                return new C14198b(2, AbstractC21816i.f64455n, Color.parseColor("#AA66CC"), Color.parseColor("#9933CC"), -1);
            case 14:
                return new C14198b(2, AbstractC21816i.f64455n, Color.parseColor("#FFBB33"), Color.parseColor("#FF8800"), -1);
            default:
                return new C14198b(1, AbstractC21816i.f64454m, Color.parseColor("#FF4444"), Color.parseColor("#CC0000"), -1);
        }
    }

    /* renamed from: c */
    public static void m50226c(View view, Drawable drawable) {
        view.setBackground(drawable);
    }

    /* renamed from: d */
    public static void m50227d(Activity activity, MenuItem menuItem, Drawable drawable, C14198b c14198b, int i11) {
        if (i11 == Integer.MIN_VALUE) {
            m50228e(activity, menuItem, drawable, c14198b, null);
        } else {
            m50228e(activity, menuItem, drawable, c14198b, String.valueOf(AbstractC14200d.m50230a(i11, true)));
        }
    }

    /* renamed from: e */
    public static void m50228e(Activity activity, MenuItem menuItem, Drawable drawable, C14198b c14198b, String str) {
        m50229f(activity, menuItem, drawable, c14198b, str, null);
    }

    /* renamed from: f */
    public static void m50229f(Activity activity, MenuItem menuItem, Drawable drawable, C14198b c14198b, String str, c cVar) {
        if (menuItem == null) {
            return;
        }
        FrameLayout frameLayout = c14198b == null ? (FrameLayout) menuItem.getActionView() : (FrameLayout) menuItem.setActionView(c14198b.m50221d()).getActionView();
        TextView textView = (TextView) frameLayout.findViewById(AbstractC21814g.f64439z);
        ImageView imageView = (ImageView) frameLayout.findViewById(AbstractC21814g.f64391A);
        if (imageView != null && drawable != null) {
            imageView.setImageDrawable(drawable);
        }
        if (activity != null) {
            frameLayout.setOnClickListener(new a(cVar, menuItem, activity));
            frameLayout.setOnLongClickListener(new b(activity, menuItem));
        }
        if (c14198b != null) {
            m50226c(textView, new C14197a().m50216d(c14198b.m50220c()).m50214b(c14198b.m50218a()).m50215c(c14198b.m50219b()).m50217e(c14198b.m50223f()).m50213a(activity));
            textView.setTextColor(c14198b.m50222e());
        }
        if (str == null) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            textView.setText(str);
        }
        menuItem.setVisible(true);
    }
}
