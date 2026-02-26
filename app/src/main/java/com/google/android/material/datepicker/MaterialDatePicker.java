package com.google.android.material.datepicker;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.support.v4.media.AbstractC0272a;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.RestrictTo;
import androidx.core.view.InterfaceC1706u;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.AbstractC2075o0;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k;
import com.google.android.material.datepicker.CalendarConstraints;
import com.google.android.material.internal.AbstractC10945e;
import com.google.android.material.internal.AbstractC10946e0;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.shape.MaterialShapeDrawable;
import d20.AbstractC13951b;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Iterator;
import java.util.LinkedHashSet;
import k10.AbstractC17635c;
import k10.AbstractC17637e;
import k10.AbstractC17638f;
import k10.AbstractC17639g;
import k10.AbstractC17641i;
import k10.AbstractC17643k;
import k10.AbstractC17644l;
import k10.AbstractC17645m;
import p404m0.AbstractC19008a;
import u10.ViewOnTouchListenerC21971a;

/* loaded from: classes5.dex */
public final class MaterialDatePicker<S> extends DialogInterfaceOnCancelListenerC2066k {

    /* renamed from: n1 */
    public static final Object f33295n1 = "CONFIRM_BUTTON_TAG";

    /* renamed from: o1 */
    public static final Object f33296o1 = "CANCEL_BUTTON_TAG";

    /* renamed from: p1 */
    public static final Object f33297p1 = "TOGGLE_BUTTON_TAG";

    /* renamed from: J0 */
    public final LinkedHashSet f33298J0 = new LinkedHashSet();

    /* renamed from: K0 */
    public final LinkedHashSet f33299K0 = new LinkedHashSet();

    /* renamed from: L0 */
    public final LinkedHashSet f33300L0 = new LinkedHashSet();

    /* renamed from: M0 */
    public final LinkedHashSet f33301M0 = new LinkedHashSet();

    /* renamed from: N0 */
    public int f33302N0;

    /* renamed from: O0 */
    public DateSelector f33303O0;

    /* renamed from: P0 */
    public AbstractC10903p f33304P0;

    /* renamed from: Q0 */
    public CalendarConstraints f33305Q0;

    /* renamed from: R0 */
    public DayViewDecorator f33306R0;

    /* renamed from: S0 */
    public MaterialCalendar f33307S0;

    /* renamed from: T0 */
    public int f33308T0;

    /* renamed from: U0 */
    public CharSequence f33309U0;

    /* renamed from: V0 */
    public boolean f33310V0;

    /* renamed from: W0 */
    public int f33311W0;

    /* renamed from: X0 */
    public int f33312X0;

    /* renamed from: Y0 */
    public CharSequence f33313Y0;

    /* renamed from: Z0 */
    public int f33314Z0;

    /* renamed from: a1 */
    public CharSequence f33315a1;

    /* renamed from: b1 */
    public int f33316b1;

    /* renamed from: c1 */
    public CharSequence f33317c1;

    /* renamed from: d1 */
    public int f33318d1;

    /* renamed from: e1 */
    public CharSequence f33319e1;

    /* renamed from: f1 */
    public TextView f33320f1;

    /* renamed from: g1 */
    public TextView f33321g1;

    /* renamed from: h1 */
    public CheckableImageButton f33322h1;

    /* renamed from: i1 */
    public MaterialShapeDrawable f33323i1;

    /* renamed from: j1 */
    public Button f33324j1;

    /* renamed from: k1 */
    public boolean f33325k1;

    /* renamed from: l1 */
    public CharSequence f33326l1;

    /* renamed from: m1 */
    public CharSequence f33327m1;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface InputMode {
    }

    /* renamed from: com.google.android.material.datepicker.MaterialDatePicker$a */
    public class ViewOnClickListenerC10878a implements View.OnClickListener {
        public ViewOnClickListenerC10878a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator it = MaterialDatePicker.this.f33298J0.iterator();
            if (!it.hasNext()) {
                MaterialDatePicker.this.mo9955P4();
            } else {
                AbstractC0272a.m854a(it.next());
                MaterialDatePicker.this.m38647q5();
                throw null;
            }
        }
    }

    /* renamed from: com.google.android.material.datepicker.MaterialDatePicker$b */
    public class ViewOnClickListenerC10879b implements View.OnClickListener {
        public ViewOnClickListenerC10879b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator it = MaterialDatePicker.this.f33299K0.iterator();
            while (it.hasNext()) {
                ((View.OnClickListener) it.next()).onClick(view);
            }
            MaterialDatePicker.this.mo9955P4();
        }
    }

    /* renamed from: com.google.android.material.datepicker.MaterialDatePicker$c */
    public class C10880c implements InterfaceC1706u {

        /* renamed from: a */
        public final /* synthetic */ int f33330a;

        /* renamed from: b */
        public final /* synthetic */ View f33331b;

        /* renamed from: c */
        public final /* synthetic */ int f33332c;

        public C10880c(int i11, View view, int i12) {
            this.f33330a = i11;
            this.f33331b = view;
            this.f33332c = i12;
        }

        @Override // androidx.core.view.InterfaceC1706u
        /* renamed from: x0 */
        public WindowInsetsCompat mo1472x0(View view, WindowInsetsCompat windowInsetsCompat) {
            int i11 = windowInsetsCompat.m7460f(WindowInsetsCompat.Type.m7483g()).f63317b;
            if (this.f33330a >= 0) {
                this.f33331b.getLayoutParams().height = this.f33330a + i11;
                View view2 = this.f33331b;
                view2.setLayoutParams(view2.getLayoutParams());
            }
            View view3 = this.f33331b;
            view3.setPadding(view3.getPaddingLeft(), this.f33332c + i11, this.f33331b.getPaddingRight(), this.f33331b.getPaddingBottom());
            return windowInsetsCompat;
        }
    }

    /* renamed from: com.google.android.material.datepicker.MaterialDatePicker$d */
    public class C10881d extends AbstractC10902o {
        public C10881d() {
        }

        @Override // com.google.android.material.datepicker.AbstractC10902o
        /* renamed from: a */
        public void mo38653a() {
            MaterialDatePicker.this.f33324j1.setEnabled(false);
        }

        @Override // com.google.android.material.datepicker.AbstractC10902o
        /* renamed from: b */
        public void mo38654b(Object obj) {
            MaterialDatePicker materialDatePicker = MaterialDatePicker.this;
            materialDatePicker.m38651y5(materialDatePicker.m38646o5());
            MaterialDatePicker.this.f33324j1.setEnabled(MaterialDatePicker.this.m38636l5().mo38579D1());
        }
    }

    /* renamed from: e5 */
    public static /* synthetic */ void m38630e5(MaterialDatePicker materialDatePicker, View view) {
        materialDatePicker.f33324j1.setEnabled(materialDatePicker.m38636l5().mo38579D1());
        materialDatePicker.f33322h1.toggle();
        materialDatePicker.f33311W0 = materialDatePicker.f33311W0 == 1 ? 0 : 1;
        materialDatePicker.m38643A5(materialDatePicker.f33322h1);
        materialDatePicker.m38650x5();
    }

    /* renamed from: j5 */
    public static Drawable m38635j5(Context context) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_checked}, AbstractC19008a.m60966b(context, AbstractC17638f.f51029d));
        stateListDrawable.addState(new int[0], AbstractC19008a.m60966b(context, AbstractC17638f.f51030e));
        return stateListDrawable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l5 */
    public DateSelector m38636l5() {
        if (this.f33303O0 == null) {
            this.f33303O0 = (DateSelector) m9588h2().getParcelable("DATE_SELECTOR_KEY");
        }
        return this.f33303O0;
    }

    /* renamed from: m5 */
    public static CharSequence m38637m5(CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        String[] strArrSplit = TextUtils.split(String.valueOf(charSequence), "\n");
        return strArrSplit.length > 1 ? strArrSplit[0] : charSequence;
    }

    /* renamed from: p5 */
    public static int m38638p5(Context context) throws Resources.NotFoundException {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(AbstractC17637e.f51009r0);
        int i11 = Month.m38657e().f33338d;
        return (dimensionPixelOffset * 2) + (resources.getDimensionPixelSize(AbstractC17637e.f51013t0) * i11) + ((i11 - 1) * resources.getDimensionPixelOffset(AbstractC17637e.f51021x0));
    }

    /* renamed from: t5 */
    public static boolean m38639t5(Context context) {
        return m38642w5(context, R.attr.windowFullscreen);
    }

    /* renamed from: u5 */
    private boolean m38640u5() {
        return m9520G2().getConfiguration().orientation == 2;
    }

    /* renamed from: v5 */
    public static boolean m38641v5(Context context) {
        return m38642w5(context, AbstractC17635c.f50859a0);
    }

    /* renamed from: w5 */
    public static boolean m38642w5(Context context, int i11) throws Resources.NotFoundException {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(AbstractC13951b.m49394d(context, AbstractC17635c.f50838G, MaterialCalendar.class.getCanonicalName()), new int[]{i11});
        boolean z11 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        return z11;
    }

    /* renamed from: A5 */
    public final void m38643A5(CheckableImageButton checkableImageButton) {
        this.f33322h1.setContentDescription(this.f33311W0 == 1 ? checkableImageButton.getContext().getString(AbstractC17643k.f51173T) : checkableImageButton.getContext().getString(AbstractC17643k.f51175V));
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k, androidx.fragment.app.Fragment
    /* renamed from: J3 */
    public final void mo9530J3(Bundle bundle) {
        super.mo9530J3(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.f33302N0);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f33303O0);
        CalendarConstraints.C10858b c10858b = new CalendarConstraints.C10858b(this.f33305Q0);
        MaterialCalendar materialCalendar = this.f33307S0;
        Month monthM38616Z4 = materialCalendar == null ? null : materialCalendar.m38616Z4();
        if (monthM38616Z4 != null) {
            c10858b.m38573b(monthM38616Z4.f33340f);
        }
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", c10858b.m38572a());
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", this.f33306R0);
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.f33308T0);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.f33309U0);
        bundle.putInt("INPUT_MODE_KEY", this.f33311W0);
        bundle.putInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY", this.f33312X0);
        bundle.putCharSequence("POSITIVE_BUTTON_TEXT_KEY", this.f33313Y0);
        bundle.putInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.f33314Z0);
        bundle.putCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.f33315a1);
        bundle.putInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY", this.f33316b1);
        bundle.putCharSequence("NEGATIVE_BUTTON_TEXT_KEY", this.f33317c1);
        bundle.putInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.f33318d1);
        bundle.putCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.f33319e1);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k, androidx.fragment.app.Fragment
    /* renamed from: K3 */
    public void mo788K3() throws Resources.NotFoundException {
        super.mo788K3();
        Window window = m9964Z4().getWindow();
        if (this.f33310V0) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.f33323i1);
            m38644k5(window);
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = m9520G2().getDimensionPixelOffset(AbstractC17637e.f51017v0);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.f33323i1, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            window.getDecorView().setOnTouchListener(new ViewOnTouchListenerC21971a(m9964Z4(), rect));
        }
        m38650x5();
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k, androidx.fragment.app.Fragment
    /* renamed from: L3 */
    public void mo9535L3() {
        this.f33304P0.m38747N4();
        super.mo9535L3();
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k
    /* renamed from: V4 */
    public final Dialog mo74V4(Bundle bundle) {
        Dialog dialog = new Dialog(m9619r4(), m38648r5(m9619r4()));
        Context context = dialog.getContext();
        this.f33310V0 = m38639t5(context);
        this.f33323i1 = new MaterialShapeDrawable(context, null, AbstractC17635c.f50838G, AbstractC17644l.f51215K);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, AbstractC17645m.f51656d5, AbstractC17635c.f50838G, AbstractC17644l.f51215K);
        int color = typedArrayObtainStyledAttributes.getColor(AbstractC17645m.f51670e5, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.f33323i1.m39485v(context);
        this.f33323i1.setFillColor(ColorStateList.valueOf(color));
        this.f33323i1.setElevation(ViewCompat.m7197B(dialog.getWindow().getDecorView()));
        return dialog;
    }

    /* renamed from: k5 */
    public final void m38644k5(Window window) {
        if (this.f33325k1) {
            return;
        }
        View viewFindViewById = m9628u4().findViewById(AbstractC17639g.f51081i);
        AbstractC10945e.m39108a(window, true, AbstractC10946e0.m39121h(viewFindViewById), null);
        ViewCompat.m7230R0(viewFindViewById, new C10880c(viewFindViewById.getLayoutParams().height, viewFindViewById, viewFindViewById.getPaddingTop()));
        this.f33325k1 = true;
    }

    /* renamed from: n5 */
    public final String m38645n5() {
        return m38636l5().mo38585q0(m9619r4());
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k, androidx.fragment.app.Fragment
    /* renamed from: o3 */
    public final void mo791o3(Bundle bundle) throws Resources.NotFoundException {
        super.mo791o3(bundle);
        if (bundle == null) {
            bundle = m9588h2();
        }
        this.f33302N0 = bundle.getInt("OVERRIDE_THEME_RES_ID");
        this.f33303O0 = (DateSelector) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f33305Q0 = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f33306R0 = (DayViewDecorator) bundle.getParcelable("DAY_VIEW_DECORATOR_KEY");
        this.f33308T0 = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.f33309U0 = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.f33311W0 = bundle.getInt("INPUT_MODE_KEY");
        this.f33312X0 = bundle.getInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY");
        this.f33313Y0 = bundle.getCharSequence("POSITIVE_BUTTON_TEXT_KEY");
        this.f33314Z0 = bundle.getInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.f33315a1 = bundle.getCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        this.f33316b1 = bundle.getInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY");
        this.f33317c1 = bundle.getCharSequence("NEGATIVE_BUTTON_TEXT_KEY");
        this.f33318d1 = bundle.getInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.f33319e1 = bundle.getCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        CharSequence text = this.f33309U0;
        if (text == null) {
            text = m9619r4().getResources().getText(this.f33308T0);
        }
        this.f33326l1 = text;
        this.f33327m1 = m38637m5(text);
    }

    /* renamed from: o5 */
    public String m38646o5() {
        return m38636l5().mo38582T0(m9594j2());
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator it = this.f33300L0.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnCancelListener) it.next()).onCancel(dialogInterface);
        }
        super.onCancel(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator it = this.f33301M0.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnDismissListener) it.next()).onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) m9549S2();
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    /* renamed from: q5 */
    public final Object m38647q5() {
        return m38636l5().mo38581N1();
    }

    /* renamed from: r5 */
    public final int m38648r5(Context context) {
        int i11 = this.f33302N0;
        return i11 != 0 ? i11 : m38636l5().mo38587t0(context);
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: s3 */
    public final View mo9621s3(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(this.f33310V0 ? AbstractC17641i.f51122F : AbstractC17641i.f51121E, viewGroup);
        Context context = viewInflate.getContext();
        DayViewDecorator dayViewDecorator = this.f33306R0;
        if (dayViewDecorator != null) {
            dayViewDecorator.m38600h(context);
        }
        if (this.f33310V0) {
            viewInflate.findViewById(AbstractC17639g.f51039A).setLayoutParams(new LinearLayout.LayoutParams(m38638p5(context), -2));
        } else {
            viewInflate.findViewById(AbstractC17639g.f51040B).setLayoutParams(new LinearLayout.LayoutParams(m38638p5(context), -1));
        }
        TextView textView = (TextView) viewInflate.findViewById(AbstractC17639g.f51047I);
        this.f33321g1 = textView;
        ViewCompat.m7200C0(textView, 1);
        this.f33322h1 = (CheckableImageButton) viewInflate.findViewById(AbstractC17639g.f51048J);
        this.f33320f1 = (TextView) viewInflate.findViewById(AbstractC17639g.f51052N);
        m38649s5(context);
        this.f33324j1 = (Button) viewInflate.findViewById(AbstractC17639g.f51071d);
        if (m38636l5().mo38579D1()) {
            this.f33324j1.setEnabled(true);
        } else {
            this.f33324j1.setEnabled(false);
        }
        this.f33324j1.setTag(f33295n1);
        CharSequence charSequence = this.f33313Y0;
        if (charSequence != null) {
            this.f33324j1.setText(charSequence);
        } else {
            int i11 = this.f33312X0;
            if (i11 != 0) {
                this.f33324j1.setText(i11);
            }
        }
        CharSequence charSequence2 = this.f33315a1;
        if (charSequence2 != null) {
            this.f33324j1.setContentDescription(charSequence2);
        } else if (this.f33314Z0 != 0) {
            this.f33324j1.setContentDescription(m9594j2().getResources().getText(this.f33314Z0));
        }
        this.f33324j1.setOnClickListener(new ViewOnClickListenerC10878a());
        Button button = (Button) viewInflate.findViewById(AbstractC17639g.f51065a);
        button.setTag(f33296o1);
        CharSequence charSequence3 = this.f33317c1;
        if (charSequence3 != null) {
            button.setText(charSequence3);
        } else {
            int i12 = this.f33316b1;
            if (i12 != 0) {
                button.setText(i12);
            }
        }
        CharSequence charSequence4 = this.f33319e1;
        if (charSequence4 != null) {
            button.setContentDescription(charSequence4);
        } else if (this.f33318d1 != 0) {
            button.setContentDescription(m9594j2().getResources().getText(this.f33318d1));
        }
        button.setOnClickListener(new ViewOnClickListenerC10879b());
        return viewInflate;
    }

    /* renamed from: s5 */
    public final void m38649s5(Context context) {
        this.f33322h1.setTag(f33297p1);
        this.f33322h1.setImageDrawable(m38635j5(context));
        this.f33322h1.setChecked(this.f33311W0 != 0);
        ViewCompat.m7196A0(this.f33322h1, null);
        m38643A5(this.f33322h1);
        this.f33322h1.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.datepicker.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MaterialDatePicker.m38630e5(this.f33396a, view);
            }
        });
    }

    /* renamed from: x5 */
    public final void m38650x5() {
        int iM38648r5 = m38648r5(m9619r4());
        MaterialCalendar materialCalendarM38610e5 = MaterialCalendar.m38610e5(m38636l5(), iM38648r5, this.f33305Q0, this.f33306R0);
        this.f33307S0 = materialCalendarM38610e5;
        AbstractC10903p abstractC10903pM38722O4 = materialCalendarM38610e5;
        if (this.f33311W0 == 1) {
            abstractC10903pM38722O4 = C10899l.m38722O4(m38636l5(), iM38648r5, this.f33305Q0);
        }
        this.f33304P0 = abstractC10903pM38722O4;
        m38652z5();
        m38651y5(m38646o5());
        AbstractC2075o0 abstractC2075o0M9794r = m9591i2().m9794r();
        abstractC2075o0M9794r.m10024p(AbstractC17639g.f51039A, this.f33304P0);
        abstractC2075o0M9794r.mo9921j();
        this.f33304P0.mo38611M4(new C10881d());
    }

    /* renamed from: y5 */
    public void m38651y5(String str) {
        this.f33321g1.setContentDescription(m38645n5());
        this.f33321g1.setText(str);
    }

    /* renamed from: z5 */
    public final void m38652z5() {
        this.f33320f1.setText((this.f33311W0 == 1 && m38640u5()) ? this.f33327m1 : this.f33326l1);
    }
}
