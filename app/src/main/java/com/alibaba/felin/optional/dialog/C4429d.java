package com.alibaba.felin.optional.dialog;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import com.alibaba.felin.optional.dialog.MaterialDialog;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import p549ra.AbstractC20717g;
import p621ta.AbstractC21824b;

/* renamed from: com.alibaba.felin.optional.dialog.d */
/* loaded from: classes4.dex */
public class C4429d extends ArrayAdapter {

    /* renamed from: a */
    public final MaterialDialog f15571a;

    /* renamed from: b */
    public final GravityEnum f15572b;

    /* renamed from: com.alibaba.felin.optional.dialog.d$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f15573a;

        static {
            int[] iArr = new int[MaterialDialog.ListType.values().length];
            f15573a = iArr;
            try {
                iArr[MaterialDialog.ListType.SINGLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15573a[MaterialDialog.ListType.MULTI.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public C4429d(MaterialDialog materialDialog, int i11, int i12, CharSequence[] charSequenceArr) {
        super(materialDialog.f15453c.f15503a, i11, i12, charSequenceArr);
        this.f15571a = materialDialog;
        this.f15572b = materialDialog.f15453c.f15513f;
    }

    /* renamed from: a */
    public final boolean m18570a() {
        return getContext().getResources().getConfiguration().getLayoutDirection() == 1;
    }

    /* renamed from: b */
    public final void m18571b(ViewGroup viewGroup) {
        ((LinearLayout) viewGroup).setGravity(this.f15572b.getGravityInt() | 16);
        if (viewGroup.getChildCount() == 2) {
            if (this.f15572b == GravityEnum.END && !m18570a() && (viewGroup.getChildAt(0) instanceof CompoundButton)) {
                View view = (CompoundButton) viewGroup.getChildAt(0);
                viewGroup.removeView(view);
                TextView textView = (TextView) viewGroup.getChildAt(0);
                viewGroup.removeView(textView);
                textView.setPadding(textView.getPaddingRight(), textView.getPaddingTop(), textView.getPaddingLeft(), textView.getPaddingBottom());
                viewGroup.addView(textView);
                viewGroup.addView(view);
                return;
            }
            if (this.f15572b == GravityEnum.START && m18570a() && (viewGroup.getChildAt(1) instanceof CompoundButton)) {
                View view2 = (CompoundButton) viewGroup.getChildAt(1);
                viewGroup.removeView(view2);
                TextView textView2 = (TextView) viewGroup.getChildAt(0);
                viewGroup.removeView(textView2);
                textView2.setPadding(textView2.getPaddingRight(), textView2.getPaddingTop(), textView2.getPaddingRight(), textView2.getPaddingBottom());
                viewGroup.addView(view2);
                viewGroup.addView(textView2);
            }
        }
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public long getItemId(int i11) {
        return i11;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int i11, View view, ViewGroup viewGroup) {
        View view2 = super.getView(i11, view, viewGroup);
        TextView textView = (TextView) view2.findViewById(AbstractC20717g.f61049x);
        int i12 = a.f15573a[this.f15571a.f15468r.ordinal()];
        if (i12 == 1) {
            RadioButton radioButton = (RadioButton) view2.findViewById(AbstractC20717g.f61031f);
            MaterialDialog.C4417d c4417d = this.f15571a.f15453c;
            boolean z11 = c4417d.f15480D == i11;
            AbstractC21824b.m69742d(radioButton, c4417d.f15533p);
            radioButton.setChecked(z11);
        } else if (i12 == 2) {
            CheckBox checkBox = (CheckBox) view2.findViewById(AbstractC20717g.f61031f);
            boolean zContains = this.f15571a.f15469s.contains(Integer.valueOf(i11));
            AbstractC21824b.m69739a(checkBox, this.f15571a.f15453c.f15533p);
            checkBox.setChecked(zContains);
        }
        textView.setText(this.f15571a.f15453c.f15523k[i11]);
        textView.setTextColor(this.f15571a.f15453c.f15498V);
        MaterialDialog materialDialog = this.f15571a;
        materialDialog.m18503m(textView, materialDialog.f15453c.f15483G);
        view2.setTag(i11 + StringUtils.PROCESS_POSTFIX_DELIMITER + ((Object) this.f15571a.f15453c.f15523k[i11]));
        ViewGroup viewGroup2 = (ViewGroup) view2;
        m18571b(viewGroup2);
        if (viewGroup2.getChildCount() == 2) {
            if (viewGroup2.getChildAt(0) instanceof CompoundButton) {
                viewGroup2.getChildAt(0).setBackground(null);
                return view2;
            }
            if (viewGroup2.getChildAt(1) instanceof CompoundButton) {
                viewGroup2.getChildAt(1).setBackground(null);
            }
        }
        return view2;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }
}
