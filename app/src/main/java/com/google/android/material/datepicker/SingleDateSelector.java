package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.annotation.RestrictTo;
import com.google.android.material.internal.AbstractC10951i;
import com.google.android.material.textfield.TextInputLayout;
import d20.AbstractC13951b;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import k10.AbstractC17635c;
import k10.AbstractC17639g;
import k10.AbstractC17641i;
import k10.AbstractC17643k;

@RestrictTo
/* loaded from: classes5.dex */
public class SingleDateSelector implements DateSelector<Long> {
    public static final Parcelable.Creator<SingleDateSelector> CREATOR = new C10887b();

    /* renamed from: a */
    public CharSequence f33358a;

    /* renamed from: b */
    public Long f33359b;

    /* renamed from: c */
    public SimpleDateFormat f33360c;

    /* renamed from: com.google.android.material.datepicker.SingleDateSelector$a */
    public class C10886a extends AbstractC10892e {

        /* renamed from: i */
        public final /* synthetic */ AbstractC10902o f33361i;

        /* renamed from: j */
        public final /* synthetic */ TextInputLayout f33362j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10886a(String str, DateFormat dateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints, AbstractC10902o abstractC10902o, TextInputLayout textInputLayout2) {
            super(str, dateFormat, textInputLayout, calendarConstraints);
            this.f33361i = abstractC10902o;
            this.f33362j = textInputLayout2;
        }

        @Override // com.google.android.material.datepicker.AbstractC10892e
        /* renamed from: d */
        public void mo38679d() {
            SingleDateSelector.this.f33358a = this.f33362j.getError();
            this.f33361i.mo38653a();
        }

        @Override // com.google.android.material.datepicker.AbstractC10892e
        /* renamed from: e */
        public void mo38680e(Long l11) {
            if (l11 == null) {
                SingleDateSelector.this.m38686d();
            } else {
                SingleDateSelector.this.mo38584W1(l11.longValue());
            }
            SingleDateSelector.this.f33358a = null;
            this.f33361i.mo38654b(SingleDateSelector.this.mo38581N1());
        }
    }

    /* renamed from: com.google.android.material.datepicker.SingleDateSelector$b */
    public class C10887b implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SingleDateSelector createFromParcel(Parcel parcel) {
            SingleDateSelector singleDateSelector = new SingleDateSelector();
            singleDateSelector.f33359b = (Long) parcel.readValue(Long.class.getClassLoader());
            return singleDateSelector;
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SingleDateSelector[] newArray(int i11) {
            return new SingleDateSelector[i11];
        }
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* renamed from: D1 */
    public boolean mo38579D1() {
        return this.f33359b != null;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* renamed from: K1 */
    public Collection mo38580K1() {
        ArrayList arrayList = new ArrayList();
        Long l11 = this.f33359b;
        if (l11 != null) {
            arrayList.add(l11);
        }
        return arrayList;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* renamed from: T0 */
    public String mo38582T0(Context context) {
        Resources resources = context.getResources();
        Long l11 = this.f33359b;
        if (l11 == null) {
            return resources.getString(AbstractC17643k.f51154A);
        }
        return resources.getString(AbstractC17643k.f51204z, AbstractC10896i.m38715m(l11.longValue()));
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* renamed from: W0 */
    public Collection mo38583W0() {
        return new ArrayList();
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* renamed from: W1 */
    public void mo38584W1(long j11) {
        this.f33359b = Long.valueOf(j11);
    }

    /* renamed from: d */
    public final void m38686d() {
        this.f33359b = null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public Long mo38581N1() {
        return this.f33359b;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* renamed from: q0 */
    public String mo38585q0(Context context) {
        Resources resources = context.getResources();
        Long l11 = this.f33359b;
        return resources.getString(AbstractC17643k.f51202x, l11 == null ? resources.getString(AbstractC17643k.f51203y) : AbstractC10896i.m38715m(l11.longValue()));
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* renamed from: r1 */
    public View mo38586r1(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle, CalendarConstraints calendarConstraints, AbstractC10902o abstractC10902o) {
        View viewInflate = layoutInflater.inflate(AbstractC17641i.f51123G, viewGroup, false);
        TextInputLayout textInputLayout = (TextInputLayout) viewInflate.findViewById(AbstractC17639g.f51049K);
        EditText editText = textInputLayout.getEditText();
        if (AbstractC10951i.m39139b()) {
            editText.setInputType(17);
        }
        SimpleDateFormat simpleDateFormatM38758g = this.f33360c;
        boolean z11 = simpleDateFormatM38758g != null;
        if (!z11) {
            simpleDateFormatM38758g = AbstractC10907t.m38758g();
        }
        SimpleDateFormat simpleDateFormat = simpleDateFormatM38758g;
        String pattern = z11 ? simpleDateFormat.toPattern() : AbstractC10907t.m38759h(viewInflate.getResources(), simpleDateFormat);
        textInputLayout.setPlaceholderText(pattern);
        Long l11 = this.f33359b;
        if (l11 != null) {
            editText.setText(simpleDateFormat.format(l11));
        }
        editText.addTextChangedListener(new C10886a(pattern, simpleDateFormat, textInputLayout, calendarConstraints, abstractC10902o, textInputLayout));
        AbstractC10895h.m38702c(editText);
        return viewInflate;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* renamed from: t0 */
    public int mo38587t0(Context context) {
        return AbstractC13951b.m49394d(context, AbstractC17635c.f50839H, MaterialDatePicker.class.getCanonicalName());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeValue(this.f33359b);
    }
}
