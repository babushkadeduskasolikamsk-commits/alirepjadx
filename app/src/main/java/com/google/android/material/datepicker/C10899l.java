package com.google.android.material.datepicker;

import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.RestrictTo;
import java.util.Iterator;

@RestrictTo
/* renamed from: com.google.android.material.datepicker.l */
/* loaded from: classes5.dex */
public final class C10899l<S> extends AbstractC10903p {

    /* renamed from: u0 */
    public int f33397u0;

    /* renamed from: v0 */
    public DateSelector f33398v0;

    /* renamed from: w0 */
    public CalendarConstraints f33399w0;

    /* renamed from: com.google.android.material.datepicker.l$a */
    public class a extends AbstractC10902o {
        public a() {
        }

        @Override // com.google.android.material.datepicker.AbstractC10902o
        /* renamed from: a */
        public void mo38653a() {
            Iterator it = C10899l.this.f33418t0.iterator();
            while (it.hasNext()) {
                ((AbstractC10902o) it.next()).mo38653a();
            }
        }

        @Override // com.google.android.material.datepicker.AbstractC10902o
        /* renamed from: b */
        public void mo38654b(Object obj) {
            Iterator it = C10899l.this.f33418t0.iterator();
            while (it.hasNext()) {
                ((AbstractC10902o) it.next()).mo38654b(obj);
            }
        }
    }

    /* renamed from: O4 */
    public static C10899l m38722O4(DateSelector dateSelector, int i11, CalendarConstraints calendarConstraints) {
        C10899l c10899l = new C10899l();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i11);
        bundle.putParcelable("DATE_SELECTOR_KEY", dateSelector);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", calendarConstraints);
        c10899l.m9642z4(bundle);
        return c10899l;
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: J3 */
    public void mo9530J3(Bundle bundle) {
        super.mo9530J3(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f33397u0);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f33398v0);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f33399w0);
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: o3 */
    public void mo791o3(Bundle bundle) {
        super.mo791o3(bundle);
        if (bundle == null) {
            bundle = m9588h2();
        }
        this.f33397u0 = bundle.getInt("THEME_RES_ID_KEY");
        this.f33398v0 = (DateSelector) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f33399w0 = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: s3 */
    public View mo9621s3(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return this.f33398v0.mo38586r1(layoutInflater.cloneInContext(new ContextThemeWrapper(m9594j2(), this.f33397u0)), viewGroup, bundle, this.f33399w0, new a());
    }
}
