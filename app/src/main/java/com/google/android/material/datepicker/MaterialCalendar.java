package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.annotation.RestrictTo;
import androidx.core.util.C1610e;
import androidx.core.view.C1665a;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.C2613t;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.Calendar;
import java.util.Iterator;
import k10.AbstractC17637e;
import k10.AbstractC17639g;
import k10.AbstractC17640h;
import k10.AbstractC17641i;
import k10.AbstractC17643k;
import p007a3.C0105y;

@RestrictTo
/* loaded from: classes5.dex */
public final class MaterialCalendar<S> extends AbstractC10903p {

    /* renamed from: H0 */
    public static final Object f33256H0 = "MONTHS_VIEW_GROUP_TAG";

    /* renamed from: I0 */
    public static final Object f33257I0 = "NAVIGATION_PREV_TAG";

    /* renamed from: J0 */
    public static final Object f33258J0 = "NAVIGATION_NEXT_TAG";

    /* renamed from: K0 */
    public static final Object f33259K0 = "SELECTOR_TOGGLE_TAG";

    /* renamed from: A0 */
    public C10889b f33260A0;

    /* renamed from: B0 */
    public RecyclerView f33261B0;

    /* renamed from: C0 */
    public RecyclerView f33262C0;

    /* renamed from: D0 */
    public View f33263D0;

    /* renamed from: E0 */
    public View f33264E0;

    /* renamed from: F0 */
    public View f33265F0;

    /* renamed from: G0 */
    public View f33266G0;

    /* renamed from: u0 */
    public int f33267u0;

    /* renamed from: v0 */
    public DateSelector f33268v0;

    /* renamed from: w0 */
    public CalendarConstraints f33269w0;

    /* renamed from: x0 */
    public DayViewDecorator f33270x0;

    /* renamed from: y0 */
    public Month f33271y0;

    /* renamed from: z0 */
    public CalendarSelector f33272z0;

    public enum CalendarSelector {
        DAY,
        YEAR
    }

    /* renamed from: com.google.android.material.datepicker.MaterialCalendar$a */
    public class ViewOnClickListenerC10865a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ C10901n f33273a;

        public ViewOnClickListenerC10865a(C10901n c10901n) {
            this.f33273a = c10901n;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int iFindLastVisibleItemPosition = MaterialCalendar.this.m38618d5().findLastVisibleItemPosition() - 1;
            if (iFindLastVisibleItemPosition >= 0) {
                MaterialCalendar.this.m38620g5(this.f33273a.m38742K(iFindLastVisibleItemPosition));
            }
        }
    }

    /* renamed from: com.google.android.material.datepicker.MaterialCalendar$b */
    public class RunnableC10866b implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ int f33275a;

        public RunnableC10866b(int i11) {
            this.f33275a = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            MaterialCalendar.this.f33262C0.m11758B1(this.f33275a);
        }
    }

    /* renamed from: com.google.android.material.datepicker.MaterialCalendar$c */
    public class C10867c extends C1665a {
        public C10867c() {
        }

        @Override // androidx.core.view.C1665a
        /* renamed from: g */
        public void mo7531g(View view, C0105y c0105y) {
            super.mo7531g(view, c0105y);
            c0105y.m335q0(null);
        }
    }

    /* renamed from: com.google.android.material.datepicker.MaterialCalendar$d */
    public class C10868d extends AbstractC10904q {

        /* renamed from: a */
        public final /* synthetic */ int f33278a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10868d(Context context, int i11, boolean z11, int i12) {
            super(context, i11, z11);
            this.f33278a = i12;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        public void calculateExtraLayoutSpace(RecyclerView.C2581w c2581w, int[] iArr) {
            if (this.f33278a == 0) {
                iArr[0] = MaterialCalendar.this.f33262C0.getWidth();
                iArr[1] = MaterialCalendar.this.f33262C0.getWidth();
            } else {
                iArr[0] = MaterialCalendar.this.f33262C0.getHeight();
                iArr[1] = MaterialCalendar.this.f33262C0.getHeight();
            }
        }
    }

    /* renamed from: com.google.android.material.datepicker.MaterialCalendar$e */
    public class C10869e implements InterfaceC10876l {
        public C10869e() {
        }

        @Override // com.google.android.material.datepicker.MaterialCalendar.InterfaceC10876l
        /* renamed from: a */
        public void mo38624a(long j11) {
            if (MaterialCalendar.this.f33269w0.m38561g().mo38569v0(j11)) {
                MaterialCalendar.this.f33268v0.mo38584W1(j11);
                Iterator it = MaterialCalendar.this.f33418t0.iterator();
                while (it.hasNext()) {
                    ((AbstractC10902o) it.next()).mo38654b(MaterialCalendar.this.f33268v0.mo38581N1());
                }
                MaterialCalendar.this.f33262C0.getAdapter().m11887m();
                if (MaterialCalendar.this.f33261B0 != null) {
                    MaterialCalendar.this.f33261B0.getAdapter().m11887m();
                }
            }
        }
    }

    /* renamed from: com.google.android.material.datepicker.MaterialCalendar$f */
    public class C10870f extends C1665a {
        public C10870f() {
        }

        @Override // androidx.core.view.C1665a
        /* renamed from: g */
        public void mo7531g(View view, C0105y c0105y) {
            super.mo7531g(view, c0105y);
            c0105y.m281L0(false);
        }
    }

    /* renamed from: com.google.android.material.datepicker.MaterialCalendar$g */
    public class C10871g extends RecyclerView.AbstractC2570l {

        /* renamed from: a */
        public final Calendar f33282a = AbstractC10907t.m38769r();

        /* renamed from: b */
        public final Calendar f33283b = AbstractC10907t.m38769r();

        public C10871g() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2570l
        /* renamed from: g */
        public void mo11981g(Canvas canvas, RecyclerView recyclerView, RecyclerView.C2581w c2581w) {
            if ((recyclerView.getAdapter() instanceof C10908u) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
                C10908u c10908u = (C10908u) recyclerView.getAdapter();
                GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
                for (C1610e c1610e : MaterialCalendar.this.f33268v0.mo38583W0()) {
                    Object obj = c1610e.f6275a;
                    if (obj != null && c1610e.f6276b != null) {
                        this.f33282a.setTimeInMillis(((Long) obj).longValue());
                        this.f33283b.setTimeInMillis(((Long) c1610e.f6276b).longValue());
                        int iM38777L = c10908u.m38777L(this.f33282a.get(1));
                        int iM38777L2 = c10908u.m38777L(this.f33283b.get(1));
                        View viewFindViewByPosition = gridLayoutManager.findViewByPosition(iM38777L);
                        View viewFindViewByPosition2 = gridLayoutManager.findViewByPosition(iM38777L2);
                        int iM11686c0 = iM38777L / gridLayoutManager.m11686c0();
                        int iM11686c02 = iM38777L2 / gridLayoutManager.m11686c0();
                        int i11 = iM11686c0;
                        while (i11 <= iM11686c02) {
                            if (gridLayoutManager.findViewByPosition(gridLayoutManager.m11686c0() * i11) != null) {
                                canvas.drawRect((i11 != iM11686c0 || viewFindViewByPosition == null) ? 0 : viewFindViewByPosition.getLeft() + (viewFindViewByPosition.getWidth() / 2), r9.getTop() + MaterialCalendar.this.f33260A0.f33373d.m38692c(), (i11 != iM11686c02 || viewFindViewByPosition2 == null) ? recyclerView.getWidth() : viewFindViewByPosition2.getLeft() + (viewFindViewByPosition2.getWidth() / 2), r9.getBottom() - MaterialCalendar.this.f33260A0.f33373d.m38691b(), MaterialCalendar.this.f33260A0.f33377h);
                            }
                            i11++;
                        }
                    }
                }
            }
        }
    }

    /* renamed from: com.google.android.material.datepicker.MaterialCalendar$h */
    public class C10872h extends C1665a {
        public C10872h() {
        }

        @Override // androidx.core.view.C1665a
        /* renamed from: g */
        public void mo7531g(View view, C0105y c0105y) {
            super.mo7531g(view, c0105y);
            c0105y.m352z0(MaterialCalendar.this.f33266G0.getVisibility() == 0 ? MaterialCalendar.this.m9539N2(AbstractC17643k.f51176W) : MaterialCalendar.this.m9539N2(AbstractC17643k.f51174U));
        }
    }

    /* renamed from: com.google.android.material.datepicker.MaterialCalendar$i */
    public class C10873i extends RecyclerView.AbstractC2575q {

        /* renamed from: a */
        public final /* synthetic */ C10901n f33286a;

        /* renamed from: b */
        public final /* synthetic */ MaterialButton f33287b;

        public C10873i(C10901n c10901n, MaterialButton materialButton) {
            this.f33286a = c10901n;
            this.f33287b = materialButton;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2575q
        /* renamed from: a */
        public void mo11995a(RecyclerView recyclerView, int i11) {
            if (i11 == 0) {
                recyclerView.announceForAccessibility(this.f33287b.getText());
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2575q
        /* renamed from: b */
        public void mo11996b(RecyclerView recyclerView, int i11, int i12) {
            int iFindFirstVisibleItemPosition = i11 < 0 ? MaterialCalendar.this.m38618d5().findFirstVisibleItemPosition() : MaterialCalendar.this.m38618d5().findLastVisibleItemPosition();
            MaterialCalendar.this.f33271y0 = this.f33286a.m38742K(iFindFirstVisibleItemPosition);
            this.f33287b.setText(this.f33286a.m38743L(iFindFirstVisibleItemPosition));
        }
    }

    /* renamed from: com.google.android.material.datepicker.MaterialCalendar$j */
    public class ViewOnClickListenerC10874j implements View.OnClickListener {
        public ViewOnClickListenerC10874j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MaterialCalendar.this.m38623j5();
        }
    }

    /* renamed from: com.google.android.material.datepicker.MaterialCalendar$k */
    public class ViewOnClickListenerC10875k implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ C10901n f33290a;

        public ViewOnClickListenerC10875k(C10901n c10901n) {
            this.f33290a = c10901n;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int iFindFirstVisibleItemPosition = MaterialCalendar.this.m38618d5().findFirstVisibleItemPosition() + 1;
            if (iFindFirstVisibleItemPosition < MaterialCalendar.this.f33262C0.getAdapter().mo11122g()) {
                MaterialCalendar.this.m38620g5(this.f33290a.m38742K(iFindFirstVisibleItemPosition));
            }
        }
    }

    /* renamed from: com.google.android.material.datepicker.MaterialCalendar$l */
    public interface InterfaceC10876l {
        /* renamed from: a */
        void mo38624a(long j11);
    }

    /* renamed from: b5 */
    public static int m38608b5(Context context) {
        return context.getResources().getDimensionPixelSize(AbstractC17637e.f51011s0);
    }

    /* renamed from: c5 */
    public static int m38609c5(Context context) throws Resources.NotFoundException {
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(AbstractC17637e.f50922A0) + resources.getDimensionPixelOffset(AbstractC17637e.f50924B0) + resources.getDimensionPixelOffset(AbstractC17637e.f51025z0);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(AbstractC17637e.f51015u0);
        int i11 = C10900m.f33401g;
        return dimensionPixelSize + dimensionPixelSize2 + (resources.getDimensionPixelSize(AbstractC17637e.f51011s0) * i11) + ((i11 - 1) * resources.getDimensionPixelOffset(AbstractC17637e.f51023y0)) + resources.getDimensionPixelOffset(AbstractC17637e.f51007q0);
    }

    /* renamed from: e5 */
    public static MaterialCalendar m38610e5(DateSelector dateSelector, int i11, CalendarConstraints calendarConstraints, DayViewDecorator dayViewDecorator) {
        MaterialCalendar materialCalendar = new MaterialCalendar();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i11);
        bundle.putParcelable("GRID_SELECTOR_KEY", dateSelector);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", calendarConstraints);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", dayViewDecorator);
        bundle.putParcelable("CURRENT_MONTH_KEY", calendarConstraints.m38565k());
        materialCalendar.m9642z4(bundle);
        return materialCalendar;
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: J3 */
    public void mo9530J3(Bundle bundle) {
        super.mo9530J3(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f33267u0);
        bundle.putParcelable("GRID_SELECTOR_KEY", this.f33268v0);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f33269w0);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", this.f33270x0);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.f33271y0);
    }

    @Override // com.google.android.material.datepicker.AbstractC10903p
    /* renamed from: M4 */
    public boolean mo38611M4(AbstractC10902o abstractC10902o) {
        return super.mo38611M4(abstractC10902o);
    }

    /* renamed from: V4 */
    public final void m38612V4(View view, C10901n c10901n) {
        MaterialButton materialButton = (MaterialButton) view.findViewById(AbstractC17639g.f51103t);
        materialButton.setTag(f33259K0);
        ViewCompat.m7196A0(materialButton, new C10872h());
        View viewFindViewById = view.findViewById(AbstractC17639g.f51107v);
        this.f33263D0 = viewFindViewById;
        viewFindViewById.setTag(f33257I0);
        View viewFindViewById2 = view.findViewById(AbstractC17639g.f51105u);
        this.f33264E0 = viewFindViewById2;
        viewFindViewById2.setTag(f33258J0);
        this.f33265F0 = view.findViewById(AbstractC17639g.f51042D);
        this.f33266G0 = view.findViewById(AbstractC17639g.f51112y);
        m38621h5(CalendarSelector.DAY);
        materialButton.setText(this.f33271y0.m38662l());
        this.f33262C0.m11849q(new C10873i(c10901n, materialButton));
        materialButton.setOnClickListener(new ViewOnClickListenerC10874j());
        this.f33264E0.setOnClickListener(new ViewOnClickListenerC10875k(c10901n));
        this.f33263D0.setOnClickListener(new ViewOnClickListenerC10865a(c10901n));
    }

    /* renamed from: W4 */
    public final RecyclerView.AbstractC2570l m38613W4() {
        return new C10871g();
    }

    /* renamed from: X4 */
    public CalendarConstraints m38614X4() {
        return this.f33269w0;
    }

    /* renamed from: Y4 */
    public C10889b m38615Y4() {
        return this.f33260A0;
    }

    /* renamed from: Z4 */
    public Month m38616Z4() {
        return this.f33271y0;
    }

    /* renamed from: a5 */
    public DateSelector m38617a5() {
        return this.f33268v0;
    }

    /* renamed from: d5 */
    public LinearLayoutManager m38618d5() {
        return (LinearLayoutManager) this.f33262C0.getLayoutManager();
    }

    /* renamed from: f5 */
    public final void m38619f5(int i11) {
        this.f33262C0.post(new RunnableC10866b(i11));
    }

    /* renamed from: g5 */
    public void m38620g5(Month month) {
        C10901n c10901n = (C10901n) this.f33262C0.getAdapter();
        int iM38744M = c10901n.m38744M(month);
        int iM38744M2 = iM38744M - c10901n.m38744M(this.f33271y0);
        boolean z11 = Math.abs(iM38744M2) > 3;
        boolean z12 = iM38744M2 > 0;
        this.f33271y0 = month;
        if (z11 && z12) {
            this.f33262C0.m11860t1(iM38744M - 3);
            m38619f5(iM38744M);
        } else if (!z11) {
            m38619f5(iM38744M);
        } else {
            this.f33262C0.m11860t1(iM38744M + 3);
            m38619f5(iM38744M);
        }
    }

    /* renamed from: h5 */
    public void m38621h5(CalendarSelector calendarSelector) {
        this.f33272z0 = calendarSelector;
        if (calendarSelector == CalendarSelector.YEAR) {
            this.f33261B0.getLayoutManager().scrollToPosition(((C10908u) this.f33261B0.getAdapter()).m38777L(this.f33271y0.f33337c));
            this.f33265F0.setVisibility(0);
            this.f33266G0.setVisibility(8);
            this.f33263D0.setVisibility(8);
            this.f33264E0.setVisibility(8);
            return;
        }
        if (calendarSelector == CalendarSelector.DAY) {
            this.f33265F0.setVisibility(8);
            this.f33266G0.setVisibility(0);
            this.f33263D0.setVisibility(0);
            this.f33264E0.setVisibility(0);
            m38620g5(this.f33271y0);
        }
    }

    /* renamed from: i5 */
    public final void m38622i5() {
        ViewCompat.m7196A0(this.f33262C0, new C10870f());
    }

    /* renamed from: j5 */
    public void m38623j5() {
        CalendarSelector calendarSelector = this.f33272z0;
        CalendarSelector calendarSelector2 = CalendarSelector.YEAR;
        if (calendarSelector == calendarSelector2) {
            m38621h5(CalendarSelector.DAY);
        } else if (calendarSelector == CalendarSelector.DAY) {
            m38621h5(calendarSelector2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: o3 */
    public void mo791o3(Bundle bundle) {
        super.mo791o3(bundle);
        if (bundle == null) {
            bundle = m9588h2();
        }
        this.f33267u0 = bundle.getInt("THEME_RES_ID_KEY");
        this.f33268v0 = (DateSelector) bundle.getParcelable("GRID_SELECTOR_KEY");
        this.f33269w0 = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f33270x0 = (DayViewDecorator) bundle.getParcelable("DAY_VIEW_DECORATOR_KEY");
        this.f33271y0 = (Month) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: s3 */
    public View mo9621s3(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Resources.NotFoundException {
        int i11;
        int i12;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(m9594j2(), this.f33267u0);
        this.f33260A0 = new C10889b(contextThemeWrapper);
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        Month monthM38566l = this.f33269w0.m38566l();
        if (MaterialDatePicker.m38639t5(contextThemeWrapper)) {
            i11 = AbstractC17641i.f51152z;
            i12 = 1;
        } else {
            i11 = AbstractC17641i.f51150x;
            i12 = 0;
        }
        View viewInflate = layoutInflaterCloneInContext.inflate(i11, viewGroup, false);
        viewInflate.setMinimumHeight(m38609c5(m9619r4()));
        GridView gridView = (GridView) viewInflate.findViewById(AbstractC17639g.f51113z);
        ViewCompat.m7196A0(gridView, new C10867c());
        int iM38563i = this.f33269w0.m38563i();
        gridView.setAdapter((ListAdapter) (iM38563i > 0 ? new C10897j(iM38563i) : new C10897j()));
        gridView.setNumColumns(monthM38566l.f33338d);
        gridView.setEnabled(false);
        this.f33262C0 = (RecyclerView) viewInflate.findViewById(AbstractC17639g.f51041C);
        this.f33262C0.setLayoutManager(new C10868d(m9594j2(), i12, false, i12));
        this.f33262C0.setTag(f33256H0);
        C10901n c10901n = new C10901n(contextThemeWrapper, this.f33268v0, this.f33269w0, this.f33270x0, new C10869e());
        this.f33262C0.setAdapter(c10901n);
        int integer = contextThemeWrapper.getResources().getInteger(AbstractC17640h.f51116c);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(AbstractC17639g.f51042D);
        this.f33261B0 = recyclerView;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
            this.f33261B0.setLayoutManager(new GridLayoutManager((Context) contextThemeWrapper, integer, 1, false));
            this.f33261B0.setAdapter(new C10908u(this));
            this.f33261B0.m11829h(m38613W4());
        }
        if (viewInflate.findViewById(AbstractC17639g.f51103t) != null) {
            m38612V4(viewInflate, c10901n);
        }
        if (!MaterialDatePicker.m38639t5(contextThemeWrapper)) {
            new C2613t().mo12503b(this.f33262C0);
        }
        this.f33262C0.m11860t1(c10901n.m38744M(this.f33271y0));
        m38622i5();
        return viewInflate;
    }
}
