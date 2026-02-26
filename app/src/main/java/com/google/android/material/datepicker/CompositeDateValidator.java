package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.util.AbstractC1614i;
import com.google.android.material.datepicker.CalendarConstraints;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes5.dex */
public final class CompositeDateValidator implements CalendarConstraints.DateValidator {

    /* renamed from: a */
    public final InterfaceC10862d f33252a;

    /* renamed from: b */
    public final List f33253b;

    /* renamed from: c */
    public static final InterfaceC10862d f33250c = new C10859a();

    /* renamed from: d */
    public static final InterfaceC10862d f33251d = new C10860b();
    public static final Parcelable.Creator<CompositeDateValidator> CREATOR = new C10861c();

    /* renamed from: com.google.android.material.datepicker.CompositeDateValidator$a */
    public class C10859a implements InterfaceC10862d {
        @Override // com.google.android.material.datepicker.CompositeDateValidator.InterfaceC10862d
        /* renamed from: a */
        public boolean mo38576a(List list, long j11) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                CalendarConstraints.DateValidator dateValidator = (CalendarConstraints.DateValidator) it.next();
                if (dateValidator != null && dateValidator.mo38569v0(j11)) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.android.material.datepicker.CompositeDateValidator.InterfaceC10862d
        public int getId() {
            return 1;
        }
    }

    /* renamed from: com.google.android.material.datepicker.CompositeDateValidator$b */
    public class C10860b implements InterfaceC10862d {
        @Override // com.google.android.material.datepicker.CompositeDateValidator.InterfaceC10862d
        /* renamed from: a */
        public boolean mo38576a(List list, long j11) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                CalendarConstraints.DateValidator dateValidator = (CalendarConstraints.DateValidator) it.next();
                if (dateValidator != null && !dateValidator.mo38569v0(j11)) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.google.android.material.datepicker.CompositeDateValidator.InterfaceC10862d
        public int getId() {
            return 2;
        }
    }

    /* renamed from: com.google.android.material.datepicker.CompositeDateValidator$c */
    public class C10861c implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CompositeDateValidator createFromParcel(Parcel parcel) {
            ArrayList arrayList = parcel.readArrayList(CalendarConstraints.DateValidator.class.getClassLoader());
            int i11 = parcel.readInt();
            InterfaceC10862d interfaceC10862d = (i11 != 2 && i11 == 1) ? CompositeDateValidator.f33250c : CompositeDateValidator.f33251d;
            return new CompositeDateValidator((List) AbstractC1614i.m7168g(arrayList), interfaceC10862d, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CompositeDateValidator[] newArray(int i11) {
            return new CompositeDateValidator[i11];
        }
    }

    /* renamed from: com.google.android.material.datepicker.CompositeDateValidator$d */
    public interface InterfaceC10862d {
        /* renamed from: a */
        boolean mo38576a(List list, long j11);

        int getId();
    }

    public /* synthetic */ CompositeDateValidator(List list, InterfaceC10862d interfaceC10862d, C10859a c10859a) {
        this(list, interfaceC10862d);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CompositeDateValidator)) {
            return false;
        }
        CompositeDateValidator compositeDateValidator = (CompositeDateValidator) obj;
        return this.f33253b.equals(compositeDateValidator.f33253b) && this.f33252a.getId() == compositeDateValidator.f33252a.getId();
    }

    public int hashCode() {
        return this.f33253b.hashCode();
    }

    @Override // com.google.android.material.datepicker.CalendarConstraints.DateValidator
    /* renamed from: v0 */
    public boolean mo38569v0(long j11) {
        return this.f33252a.mo38576a(this.f33253b, j11);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeList(this.f33253b);
        parcel.writeInt(this.f33252a.getId());
    }

    public CompositeDateValidator(List list, InterfaceC10862d interfaceC10862d) {
        this.f33253b = list;
        this.f33252a = interfaceC10862d;
    }
}
