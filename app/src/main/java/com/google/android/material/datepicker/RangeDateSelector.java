package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.annotation.RestrictTo;
import androidx.core.util.C1610e;
import com.google.android.material.internal.AbstractC10951i;
import com.google.android.material.textfield.TextInputLayout;
import d20.AbstractC13951b;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import k10.AbstractC17635c;
import k10.AbstractC17637e;
import k10.AbstractC17639g;
import k10.AbstractC17641i;
import k10.AbstractC17643k;

@RestrictTo
/* loaded from: classes5.dex */
public class RangeDateSelector implements DateSelector<C1610e> {
    public static final Parcelable.Creator<RangeDateSelector> CREATOR = new C10885c();

    /* renamed from: a */
    public CharSequence f33342a;

    /* renamed from: b */
    public String f33343b;

    /* renamed from: c */
    public final String f33344c = " ";

    /* renamed from: d */
    public Long f33345d = null;

    /* renamed from: e */
    public Long f33346e = null;

    /* renamed from: f */
    public Long f33347f = null;

    /* renamed from: g */
    public Long f33348g = null;

    /* renamed from: h */
    public SimpleDateFormat f33349h;

    /* renamed from: com.google.android.material.datepicker.RangeDateSelector$a */
    public class C10883a extends AbstractC10892e {

        /* renamed from: i */
        public final /* synthetic */ TextInputLayout f33350i;

        /* renamed from: j */
        public final /* synthetic */ TextInputLayout f33351j;

        /* renamed from: k */
        public final /* synthetic */ AbstractC10902o f33352k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10883a(String str, DateFormat dateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints, TextInputLayout textInputLayout2, TextInputLayout textInputLayout3, AbstractC10902o abstractC10902o) {
            super(str, dateFormat, textInputLayout, calendarConstraints);
            this.f33350i = textInputLayout2;
            this.f33351j = textInputLayout3;
            this.f33352k = abstractC10902o;
        }

        @Override // com.google.android.material.datepicker.AbstractC10892e
        /* renamed from: d */
        public void mo38679d() {
            RangeDateSelector.this.f33347f = null;
            RangeDateSelector.this.m38678k(this.f33350i, this.f33351j, this.f33352k);
        }

        @Override // com.google.android.material.datepicker.AbstractC10892e
        /* renamed from: e */
        public void mo38680e(Long l11) {
            RangeDateSelector.this.f33347f = l11;
            RangeDateSelector.this.m38678k(this.f33350i, this.f33351j, this.f33352k);
        }
    }

    /* renamed from: com.google.android.material.datepicker.RangeDateSelector$b */
    public class C10884b extends AbstractC10892e {

        /* renamed from: i */
        public final /* synthetic */ TextInputLayout f33354i;

        /* renamed from: j */
        public final /* synthetic */ TextInputLayout f33355j;

        /* renamed from: k */
        public final /* synthetic */ AbstractC10902o f33356k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10884b(String str, DateFormat dateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints, TextInputLayout textInputLayout2, TextInputLayout textInputLayout3, AbstractC10902o abstractC10902o) {
            super(str, dateFormat, textInputLayout, calendarConstraints);
            this.f33354i = textInputLayout2;
            this.f33355j = textInputLayout3;
            this.f33356k = abstractC10902o;
        }

        @Override // com.google.android.material.datepicker.AbstractC10892e
        /* renamed from: d */
        public void mo38679d() {
            RangeDateSelector.this.f33348g = null;
            RangeDateSelector.this.m38678k(this.f33354i, this.f33355j, this.f33356k);
        }

        @Override // com.google.android.material.datepicker.AbstractC10892e
        /* renamed from: e */
        public void mo38680e(Long l11) {
            RangeDateSelector.this.f33348g = l11;
            RangeDateSelector.this.m38678k(this.f33354i, this.f33355j, this.f33356k);
        }
    }

    /* renamed from: com.google.android.material.datepicker.RangeDateSelector$c */
    public class C10885c implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RangeDateSelector createFromParcel(Parcel parcel) {
            RangeDateSelector rangeDateSelector = new RangeDateSelector();
            rangeDateSelector.f33345d = (Long) parcel.readValue(Long.class.getClassLoader());
            rangeDateSelector.f33346e = (Long) parcel.readValue(Long.class.getClassLoader());
            return rangeDateSelector;
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public RangeDateSelector[] newArray(int i11) {
            return new RangeDateSelector[i11];
        }
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* renamed from: D1 */
    public boolean mo38579D1() {
        Long l11 = this.f33345d;
        return (l11 == null || this.f33346e == null || !m38675h(l11.longValue(), this.f33346e.longValue())) ? false : true;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* renamed from: K1 */
    public Collection mo38580K1() {
        ArrayList arrayList = new ArrayList();
        Long l11 = this.f33345d;
        if (l11 != null) {
            arrayList.add(l11);
        }
        Long l12 = this.f33346e;
        if (l12 != null) {
            arrayList.add(l12);
        }
        return arrayList;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* renamed from: T0 */
    public String mo38582T0(Context context) {
        Resources resources = context.getResources();
        Long l11 = this.f33345d;
        if (l11 == null && this.f33346e == null) {
            return resources.getString(AbstractC17643k.f51167N);
        }
        Long l12 = this.f33346e;
        if (l12 == null) {
            return resources.getString(AbstractC17643k.f51165L, AbstractC10896i.m38705c(l11.longValue()));
        }
        if (l11 == null) {
            return resources.getString(AbstractC17643k.f51164K, AbstractC10896i.m38705c(l12.longValue()));
        }
        C1610e c1610eM38703a = AbstractC10896i.m38703a(l11, l12);
        return resources.getString(AbstractC17643k.f51166M, c1610eM38703a.f6275a, c1610eM38703a.f6276b);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* renamed from: W0 */
    public Collection mo38583W0() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C1610e(this.f33345d, this.f33346e));
        return arrayList;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* renamed from: W1 */
    public void mo38584W1(long j11) {
        Long l11 = this.f33345d;
        if (l11 == null) {
            this.f33345d = Long.valueOf(j11);
        } else if (this.f33346e == null && m38675h(l11.longValue(), j11)) {
            this.f33346e = Long.valueOf(j11);
        } else {
            this.f33346e = null;
            this.f33345d = Long.valueOf(j11);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* renamed from: f */
    public final void m38673f(TextInputLayout textInputLayout, TextInputLayout textInputLayout2) {
        if (textInputLayout.getError() != null && this.f33343b.contentEquals(textInputLayout.getError())) {
            textInputLayout.setError(null);
        }
        if (textInputLayout2.getError() == null || !" ".contentEquals(textInputLayout2.getError())) {
            return;
        }
        textInputLayout2.setError(null);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public C1610e mo38581N1() {
        return new C1610e(this.f33345d, this.f33346e);
    }

    /* renamed from: h */
    public final boolean m38675h(long j11, long j12) {
        return j11 <= j12;
    }

    /* renamed from: i */
    public final void m38676i(TextInputLayout textInputLayout, TextInputLayout textInputLayout2) {
        textInputLayout.setError(this.f33343b);
        textInputLayout2.setError(" ");
    }

    /* renamed from: j */
    public final void m38677j(TextInputLayout textInputLayout, TextInputLayout textInputLayout2) {
        if (!TextUtils.isEmpty(textInputLayout.getError())) {
            this.f33342a = textInputLayout.getError();
        } else if (TextUtils.isEmpty(textInputLayout2.getError())) {
            this.f33342a = null;
        } else {
            this.f33342a = textInputLayout2.getError();
        }
    }

    /* renamed from: k */
    public final void m38678k(TextInputLayout textInputLayout, TextInputLayout textInputLayout2, AbstractC10902o abstractC10902o) {
        Long l11 = this.f33347f;
        if (l11 == null || this.f33348g == null) {
            m38673f(textInputLayout, textInputLayout2);
            abstractC10902o.mo38653a();
        } else if (m38675h(l11.longValue(), this.f33348g.longValue())) {
            this.f33345d = this.f33347f;
            this.f33346e = this.f33348g;
            abstractC10902o.mo38654b(mo38581N1());
        } else {
            m38676i(textInputLayout, textInputLayout2);
            abstractC10902o.mo38653a();
        }
        m38677j(textInputLayout, textInputLayout2);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* renamed from: q0 */
    public String mo38585q0(Context context) {
        Resources resources = context.getResources();
        C1610e c1610eM38703a = AbstractC10896i.m38703a(this.f33345d, this.f33346e);
        Object obj = c1610eM38703a.f6275a;
        String string = obj == null ? resources.getString(AbstractC17643k.f51203y) : (String) obj;
        Object obj2 = c1610eM38703a.f6276b;
        return resources.getString(AbstractC17643k.f51201w, string, obj2 == null ? resources.getString(AbstractC17643k.f51203y) : (String) obj2);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* renamed from: r1 */
    public View mo38586r1(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle, CalendarConstraints calendarConstraints, AbstractC10902o abstractC10902o) {
        View viewInflate = layoutInflater.inflate(AbstractC17641i.f51124H, viewGroup, false);
        TextInputLayout textInputLayout = (TextInputLayout) viewInflate.findViewById(AbstractC17639g.f51051M);
        TextInputLayout textInputLayout2 = (TextInputLayout) viewInflate.findViewById(AbstractC17639g.f51050L);
        EditText editText = textInputLayout.getEditText();
        EditText editText2 = textInputLayout2.getEditText();
        if (AbstractC10951i.m39139b()) {
            editText.setInputType(17);
            editText2.setInputType(17);
        }
        this.f33343b = viewInflate.getResources().getString(AbstractC17643k.f51160G);
        SimpleDateFormat simpleDateFormatM38758g = this.f33349h;
        boolean z11 = simpleDateFormatM38758g != null;
        if (!z11) {
            simpleDateFormatM38758g = AbstractC10907t.m38758g();
        }
        SimpleDateFormat simpleDateFormat = simpleDateFormatM38758g;
        Long l11 = this.f33345d;
        if (l11 != null) {
            editText.setText(simpleDateFormat.format(l11));
            this.f33347f = this.f33345d;
        }
        Long l12 = this.f33346e;
        if (l12 != null) {
            editText2.setText(simpleDateFormat.format(l12));
            this.f33348g = this.f33346e;
        }
        String pattern = z11 ? simpleDateFormat.toPattern() : AbstractC10907t.m38759h(viewInflate.getResources(), simpleDateFormat);
        textInputLayout.setPlaceholderText(pattern);
        textInputLayout2.setPlaceholderText(pattern);
        editText.addTextChangedListener(new C10883a(pattern, simpleDateFormat, textInputLayout, calendarConstraints, textInputLayout, textInputLayout2, abstractC10902o));
        editText2.addTextChangedListener(new C10884b(pattern, simpleDateFormat, textInputLayout2, calendarConstraints, textInputLayout, textInputLayout2, abstractC10902o));
        AbstractC10895h.m38702c(editText, editText2);
        return viewInflate;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* renamed from: t0 */
    public int mo38587t0(Context context) {
        Resources resources = context.getResources();
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        return AbstractC13951b.m49394d(context, Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels) > resources.getDimensionPixelSize(AbstractC17637e.f51019w0) ? AbstractC17635c.f50839H : AbstractC17635c.f50837F, MaterialDatePicker.class.getCanonicalName());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeValue(this.f33345d);
        parcel.writeValue(this.f33346e);
    }
}
