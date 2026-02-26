package androidx.appcompat.widget;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import io.appmetrica.analytics.coreutils.internal.system.ConstantDeviceInfo;
import p378l0.AbstractC18818d;
import p378l0.AbstractC18820f;
import p378l0.AbstractC18821g;
import p378l0.AbstractC18823i;

/* renamed from: androidx.appcompat.widget.x0 */
/* loaded from: classes3.dex */
public class C0681x0 {

    /* renamed from: a */
    public final Context f2507a;

    /* renamed from: b */
    public final View f2508b;

    /* renamed from: c */
    public final TextView f2509c;

    /* renamed from: d */
    public final WindowManager.LayoutParams f2510d;

    /* renamed from: e */
    public final Rect f2511e;

    /* renamed from: f */
    public final int[] f2512f;

    /* renamed from: g */
    public final int[] f2513g;

    public C0681x0(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.f2510d = layoutParams;
        this.f2511e = new Rect();
        this.f2512f = new int[2];
        this.f2513g = new int[2];
        this.f2507a = context;
        View viewInflate = LayoutInflater.from(context).inflate(AbstractC18821g.f54621u, (ViewGroup) null);
        this.f2508b = viewInflate;
        this.f2509c = (TextView) viewInflate.findViewById(AbstractC18820f.f54599y);
        layoutParams.setTitle(getClass().getSimpleName());
        layoutParams.packageName = context.getPackageName();
        layoutParams.type = 1002;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = AbstractC18823i.f54638a;
        layoutParams.flags = 24;
    }

    /* renamed from: b */
    public static View m2490b(View view) {
        View rootView = view.getRootView();
        ViewGroup.LayoutParams layoutParams = rootView.getLayoutParams();
        if (!(layoutParams instanceof WindowManager.LayoutParams) || ((WindowManager.LayoutParams) layoutParams).type != 2) {
            for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
                if (context instanceof Activity) {
                    return ((Activity) context).getWindow().getDecorView();
                }
            }
        }
        return rootView;
    }

    /* renamed from: a */
    public final void m2491a(View view, int i11, int i12, boolean z11, WindowManager.LayoutParams layoutParams) throws Resources.NotFoundException {
        int height;
        int i13;
        layoutParams.token = view.getApplicationWindowToken();
        int dimensionPixelOffset = this.f2507a.getResources().getDimensionPixelOffset(AbstractC18818d.f54505k);
        if (view.getWidth() < dimensionPixelOffset) {
            i11 = view.getWidth() / 2;
        }
        if (view.getHeight() >= dimensionPixelOffset) {
            int dimensionPixelOffset2 = this.f2507a.getResources().getDimensionPixelOffset(AbstractC18818d.f54504j);
            height = i12 + dimensionPixelOffset2;
            i13 = i12 - dimensionPixelOffset2;
        } else {
            height = view.getHeight();
            i13 = 0;
        }
        layoutParams.gravity = 49;
        int dimensionPixelOffset3 = this.f2507a.getResources().getDimensionPixelOffset(z11 ? AbstractC18818d.f54507m : AbstractC18818d.f54506l);
        View viewM2490b = m2490b(view);
        if (viewM2490b == null) {
            Log.e("TooltipPopup", "Cannot find app view");
            return;
        }
        viewM2490b.getWindowVisibleDisplayFrame(this.f2511e);
        Rect rect = this.f2511e;
        if (rect.left < 0 && rect.top < 0) {
            Resources resources = this.f2507a.getResources();
            int identifier = resources.getIdentifier("status_bar_height", "dimen", ConstantDeviceInfo.APP_PLATFORM);
            int dimensionPixelSize = identifier != 0 ? resources.getDimensionPixelSize(identifier) : 0;
            DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            this.f2511e.set(0, dimensionPixelSize, displayMetrics.widthPixels, displayMetrics.heightPixels);
        }
        viewM2490b.getLocationOnScreen(this.f2513g);
        view.getLocationOnScreen(this.f2512f);
        int[] iArr = this.f2512f;
        int i14 = iArr[0];
        int[] iArr2 = this.f2513g;
        int i15 = i14 - iArr2[0];
        iArr[0] = i15;
        iArr[1] = iArr[1] - iArr2[1];
        layoutParams.x = (i15 + i11) - (viewM2490b.getWidth() / 2);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.f2508b.measure(iMakeMeasureSpec, iMakeMeasureSpec);
        int measuredHeight = this.f2508b.getMeasuredHeight();
        int i16 = this.f2512f[1];
        int i17 = ((i13 + i16) - dimensionPixelOffset3) - measuredHeight;
        int i18 = i16 + height + dimensionPixelOffset3;
        if (z11) {
            if (i17 >= 0) {
                layoutParams.y = i17;
                return;
            } else {
                layoutParams.y = i18;
                return;
            }
        }
        if (measuredHeight + i18 <= this.f2511e.height()) {
            layoutParams.y = i18;
        } else {
            layoutParams.y = i17;
        }
    }

    /* renamed from: c */
    public void m2492c() {
        if (m2493d()) {
            ((WindowManager) this.f2507a.getSystemService("window")).removeView(this.f2508b);
        }
    }

    /* renamed from: d */
    public boolean m2493d() {
        return this.f2508b.getParent() != null;
    }

    /* renamed from: e */
    public void m2494e(View view, int i11, int i12, boolean z11, CharSequence charSequence) throws Resources.NotFoundException {
        if (m2493d()) {
            m2492c();
        }
        this.f2509c.setText(charSequence);
        m2491a(view, i11, i12, z11, this.f2510d);
        ((WindowManager) this.f2507a.getSystemService("window")).addView(this.f2508b, this.f2510d);
    }
}
