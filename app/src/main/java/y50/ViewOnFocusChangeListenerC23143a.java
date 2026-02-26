package y50;

import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import com.redmadrobot.inputmask.helper.AffinityCalculationStrategy;
import com.redmadrobot.inputmask.helper.C12763d;
import com.redmadrobot.inputmask.helper.Mask;
import com.redmadrobot.inputmask.model.CaretString;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: y50.a */
/* loaded from: classes5.dex */
public class ViewOnFocusChangeListenerC23143a implements TextWatcher, View.OnFocusChangeListener {

    /* renamed from: m */
    public static final a f68620m = new a(null);

    /* renamed from: a */
    public String f68621a;

    /* renamed from: b */
    public List f68622b;

    /* renamed from: c */
    public List f68623c;

    /* renamed from: d */
    public AffinityCalculationStrategy f68624d;

    /* renamed from: e */
    public boolean f68625e;

    /* renamed from: f */
    public boolean f68626f;

    /* renamed from: g */
    public TextWatcher f68627g;

    /* renamed from: h */
    public b f68628h;

    /* renamed from: i */
    public boolean f68629i;

    /* renamed from: j */
    public String f68630j;

    /* renamed from: k */
    public int f68631k;

    /* renamed from: l */
    public final WeakReference f68632l;

    /* renamed from: y50.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: b */
        public static /* synthetic */ ViewOnFocusChangeListenerC23143a m73305b(a aVar, EditText editText, String str, List list, List list2, AffinityCalculationStrategy affinityCalculationStrategy, boolean z11, boolean z12, TextWatcher textWatcher, b bVar, int i11, Object obj) {
            b bVar2;
            a aVar2;
            EditText editText2;
            String str2;
            if ((i11 & 4) != 0) {
                list = CollectionsKt.emptyList();
            }
            List list3 = list;
            List listEmptyList = (i11 & 8) != 0 ? CollectionsKt.emptyList() : list2;
            AffinityCalculationStrategy affinityCalculationStrategy2 = (i11 & 16) != 0 ? AffinityCalculationStrategy.WHOLE_STRING : affinityCalculationStrategy;
            boolean z13 = (i11 & 32) != 0 ? true : z11;
            boolean z14 = (i11 & 64) != 0 ? false : z12;
            TextWatcher textWatcher2 = (i11 & 128) != 0 ? null : textWatcher;
            if ((i11 & 256) != 0) {
                bVar2 = null;
                aVar2 = aVar;
                str2 = str;
                editText2 = editText;
            } else {
                bVar2 = bVar;
                aVar2 = aVar;
                editText2 = editText;
                str2 = str;
            }
            return aVar2.m73306a(editText2, str2, list3, listEmptyList, affinityCalculationStrategy2, z13, z14, textWatcher2, bVar2);
        }

        /* renamed from: a */
        public final ViewOnFocusChangeListenerC23143a m73306a(EditText editText, String primaryFormat, List affineFormats, List customNotations, AffinityCalculationStrategy affinityCalculationStrategy, boolean z11, boolean z12, TextWatcher textWatcher, b bVar) {
            Intrinsics.checkNotNullParameter(editText, "editText");
            Intrinsics.checkNotNullParameter(primaryFormat, "primaryFormat");
            Intrinsics.checkNotNullParameter(affineFormats, "affineFormats");
            Intrinsics.checkNotNullParameter(customNotations, "customNotations");
            Intrinsics.checkNotNullParameter(affinityCalculationStrategy, "affinityCalculationStrategy");
            ViewOnFocusChangeListenerC23143a viewOnFocusChangeListenerC23143a = new ViewOnFocusChangeListenerC23143a(primaryFormat, affineFormats, customNotations, affinityCalculationStrategy, z11, z12, editText, textWatcher, bVar, false, 512, null);
            editText.addTextChangedListener(viewOnFocusChangeListenerC23143a);
            editText.setOnFocusChangeListener(viewOnFocusChangeListenerC23143a);
            return viewOnFocusChangeListenerC23143a;
        }

        public a() {
        }
    }

    /* renamed from: y50.a$b */
    public interface b {
        /* renamed from: a */
        void mo64766a(boolean z11, String str, String str2);
    }

    /* renamed from: y50.a$c */
    public static final class c implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ComparisonsKt.compareValues(Integer.valueOf(((d) obj2).m73307a()), Integer.valueOf(((d) obj).m73307a()));
        }
    }

    /* renamed from: y50.a$d */
    public static final class d {

        /* renamed from: a */
        public final Mask f68633a;

        /* renamed from: b */
        public final int f68634b;

        public d(Mask mask, int i11) {
            Intrinsics.checkNotNullParameter(mask, "mask");
            this.f68633a = mask;
            this.f68634b = i11;
        }

        /* renamed from: a */
        public final int m73307a() {
            return this.f68634b;
        }

        /* renamed from: b */
        public final Mask m73308b() {
            return this.f68633a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return Intrinsics.areEqual(this.f68633a, dVar.f68633a) && this.f68634b == dVar.f68634b;
        }

        public int hashCode() {
            return (this.f68633a.hashCode() * 31) + this.f68634b;
        }

        public String toString() {
            return "MaskAffinity(mask=" + this.f68633a + ", affinity=" + this.f68634b + ')';
        }
    }

    public ViewOnFocusChangeListenerC23143a(String primaryFormat, List affineFormats, List customNotations, AffinityCalculationStrategy affinityCalculationStrategy, boolean z11, boolean z12, EditText field, TextWatcher textWatcher, b bVar, boolean z13) {
        Intrinsics.checkNotNullParameter(primaryFormat, "primaryFormat");
        Intrinsics.checkNotNullParameter(affineFormats, "affineFormats");
        Intrinsics.checkNotNullParameter(customNotations, "customNotations");
        Intrinsics.checkNotNullParameter(affinityCalculationStrategy, "affinityCalculationStrategy");
        Intrinsics.checkNotNullParameter(field, "field");
        this.f68621a = primaryFormat;
        this.f68622b = affineFormats;
        this.f68623c = customNotations;
        this.f68624d = affinityCalculationStrategy;
        this.f68625e = z11;
        this.f68626f = z12;
        this.f68627g = textWatcher;
        this.f68628h = bVar;
        this.f68629i = z13;
        this.f68630j = "";
        this.f68632l = new WeakReference(field);
    }

    /* renamed from: a */
    public final int m73300a(Mask mask, CaretString caretString) {
        return this.f68624d.calculateAffinityOfMask(mask, caretString);
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        EditText editText = (EditText) this.f68632l.get();
        if (editText != null) {
            editText.removeTextChangedListener(this);
        }
        if (editable != null) {
            editable.replace(0, editable.length(), this.f68630j);
        }
        try {
            EditText editText2 = (EditText) this.f68632l.get();
            if (editText2 != null) {
                editText2.setSelection(this.f68631k);
            }
        } catch (IndexOutOfBoundsException unused) {
            Log.e("input-mask-android", "\n                    \n                    WARNING! Your text field is not configured for the MaskedTextChangedListener! \n                    For more information please refer to \n                    \n                    InputMask vs. android:inputType and IndexOutOfBoundsException\n                    https://github.com/RedMadRobot/input-mask-android#inputmask-vs-androidinputtype-and-indexoutofboundsexception\n                    ");
        }
        EditText editText3 = (EditText) this.f68632l.get();
        if (editText3 != null) {
            editText3.addTextChangedListener(this);
        }
        TextWatcher textWatcher = this.f68627g;
        if (textWatcher == null) {
            return;
        }
        textWatcher.afterTextChanged(editable);
    }

    /* renamed from: b */
    public final String m73301b() {
        return this.f68621a;
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        TextWatcher textWatcher = this.f68627g;
        if (textWatcher == null) {
            return;
        }
        textWatcher.beforeTextChanged(charSequence, i11, i12, i13);
    }

    /* renamed from: c */
    public final Mask m73302c() {
        return m73303d(this.f68621a, this.f68623c);
    }

    /* renamed from: d */
    public final Mask m73303d(String str, List list) {
        return this.f68629i ? C12763d.f38492e.m46559a(str, list) : Mask.f38482c.m46541a(str, list);
    }

    /* renamed from: e */
    public final Mask m73304e(CaretString caretString) {
        if (this.f68622b.isEmpty()) {
            return m73302c();
        }
        int iM73300a = m73300a(m73302c(), caretString);
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f68622b.iterator();
        while (it.hasNext()) {
            Mask maskM73303d = m73303d((String) it.next(), this.f68623c);
            arrayList.add(new d(maskM73303d, m73300a(maskM73303d, caretString)));
        }
        if (arrayList.size() > 1) {
            CollectionsKt.sortWith(arrayList, new c());
        }
        Iterator it2 = arrayList.iterator();
        int i11 = 0;
        while (true) {
            if (!it2.hasNext()) {
                i11 = -1;
                break;
            }
            int i12 = i11 + 1;
            if (iM73300a >= ((d) it2.next()).m73307a()) {
                break;
            }
            i11 = i12;
        }
        if (i11 >= 0) {
            arrayList.add(i11, new d(m73302c(), iM73300a));
        } else {
            arrayList.add(new d(m73302c(), iM73300a));
        }
        return ((d) CollectionsKt.first((List) arrayList)).m73308b();
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z11) {
        String strValueOf;
        if (this.f68625e && z11) {
            EditText editText = (EditText) this.f68632l.get();
            Editable text = editText == null ? null : editText.getText();
            Intrinsics.checkNotNull(text);
            if (text.length() == 0) {
                strValueOf = "";
            } else {
                EditText editText2 = (EditText) this.f68632l.get();
                strValueOf = String.valueOf(editText2 != null ? editText2.getText() : null);
            }
            CaretString caretString = new CaretString(strValueOf, strValueOf.length(), new CaretString.CaretGravity.FORWARD(this.f68625e));
            Mask.C12759b c12759bMo46536b = m73304e(caretString).mo46536b(caretString);
            this.f68630j = c12759bMo46536b.m46546d().getString();
            this.f68631k = c12759bMo46536b.m46546d().getCaretPosition();
            EditText editText3 = (EditText) this.f68632l.get();
            if (editText3 != null) {
                editText3.setText(this.f68630j);
            }
            try {
                EditText editText4 = (EditText) this.f68632l.get();
                if (editText4 != null) {
                    editText4.setSelection(c12759bMo46536b.m46546d().getCaretPosition());
                }
            } catch (IndexOutOfBoundsException unused) {
                Log.e("input-mask-android", "\n                        \n                    WARNING! Your text field is not configured for the MaskedTextChangedListener! \n                    For more information please refer to \n                    \n                    InputMask vs. android:inputType and IndexOutOfBoundsException\n                    https://github.com/RedMadRobot/input-mask-android#inputmask-vs-androidinputtype-and-indexoutofboundsexception\n                    ");
            }
            b bVar = this.f68628h;
            if (bVar == null) {
                return;
            }
            bVar.mo64766a(c12759bMo46536b.m46544b(), c12759bMo46536b.m46545c(), this.f68630j);
        }
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence text, int i11, int i12, int i13) {
        Intrinsics.checkNotNullParameter(text, "text");
        boolean z11 = i12 > 0 && i13 == 0;
        CaretString.CaretGravity backward = z11 ? new CaretString.CaretGravity.BACKWARD(z11 ? this.f68626f : false) : new CaretString.CaretGravity.FORWARD(z11 ? false : this.f68625e);
        if (!z11) {
            i11 += i13;
        }
        CaretString caretString = new CaretString(text.toString(), i11, backward);
        Mask.C12759b c12759bMo46536b = m73304e(caretString).mo46536b(caretString);
        this.f68630j = c12759bMo46536b.m46546d().getString();
        this.f68631k = c12759bMo46536b.m46546d().getCaretPosition();
        b bVar = this.f68628h;
        if (bVar == null) {
            return;
        }
        bVar.mo64766a(c12759bMo46536b.m46544b(), c12759bMo46536b.m46545c(), this.f68630j);
    }

    public /* synthetic */ ViewOnFocusChangeListenerC23143a(String str, List list, List list2, AffinityCalculationStrategy affinityCalculationStrategy, boolean z11, boolean z12, EditText editText, TextWatcher textWatcher, b bVar, boolean z13, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i11 & 2) != 0 ? CollectionsKt.emptyList() : list, (i11 & 4) != 0 ? CollectionsKt.emptyList() : list2, (i11 & 8) != 0 ? AffinityCalculationStrategy.WHOLE_STRING : affinityCalculationStrategy, (i11 & 16) != 0 ? true : z11, (i11 & 32) != 0 ? false : z12, editText, (i11 & 128) != 0 ? null : textWatcher, (i11 & 256) != 0 ? null : bVar, (i11 & 512) != 0 ? false : z13);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ViewOnFocusChangeListenerC23143a(String format, boolean z11, EditText field, TextWatcher textWatcher, b bVar) {
        this(format, CollectionsKt.emptyList(), CollectionsKt.emptyList(), AffinityCalculationStrategy.WHOLE_STRING, z11, false, field, textWatcher, bVar, false, 512, null);
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(field, "field");
    }
}
