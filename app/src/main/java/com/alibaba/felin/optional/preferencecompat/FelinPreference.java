package com.alibaba.felin.optional.preferencecompat;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.preference.Preference;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import p549ra.AbstractC20717g;
import p549ra.AbstractC20718h;

/* loaded from: classes4.dex */
public class FelinPreference extends Preference {

    /* renamed from: a */
    public TextView f15907a;

    /* renamed from: b */
    public TextView f15908b;

    /* renamed from: c */
    public ImageView f15909c;

    /* renamed from: d */
    public View f15910d;

    /* renamed from: e */
    public int f15911e;

    /* renamed from: f */
    public Drawable f15912f;

    public FelinPreference(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m18781a(context, attributeSet, i11, 0);
    }

    /* renamed from: a */
    private void m18781a(Context context, AttributeSet attributeSet, int i11, int i12) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.icon}, i11, i12);
        this.f15911e = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.preference.Preference
    public void onBindView(View view) {
        super.onBindView(view);
        CharSequence title = getTitle();
        TextView textView = (TextView) view.findViewById(AbstractC20717g.f61049x);
        this.f15907a = textView;
        textView.setText(title);
        this.f15907a.setVisibility(!TextUtils.isEmpty(title) ? 0 : 8);
        this.f15907a.setTypeface(AbstractC4473a.m18794b(getContext()));
        CharSequence summary = getSummary();
        TextView textView2 = (TextView) view.findViewById(AbstractC20717g.f61047v);
        this.f15908b = textView2;
        textView2.setText(summary);
        this.f15908b.setVisibility(!TextUtils.isEmpty(summary) ? 0 : 8);
        this.f15908b.setTypeface(AbstractC4473a.m18794b(getContext()));
        if (this.f15912f == null && this.f15911e > 0) {
            this.f15912f = getContext().getResources().getDrawable(this.f15911e);
        }
        ImageView imageView = (ImageView) view.findViewById(AbstractC20717g.f61035j);
        this.f15909c = imageView;
        imageView.setImageDrawable(this.f15912f);
        this.f15909c.setVisibility(this.f15912f != null ? 0 : 8);
        View viewFindViewById = view.findViewById(AbstractC20717g.f61036k);
        this.f15910d = viewFindViewById;
        viewFindViewById.setVisibility(this.f15912f != null ? 0 : 8);
    }

    @Override // android.preference.Preference
    public View onCreateView(ViewGroup viewGroup) {
        LayoutInflater layoutInflater = (LayoutInflater) getContext().getSystemService("layout_inflater");
        View viewInflate = layoutInflater.inflate(AbstractC20718h.f61063l, viewGroup, false);
        ViewGroup viewGroup2 = (ViewGroup) viewInflate.findViewById(AbstractC20717g.f61051z);
        int widgetLayoutResource = getWidgetLayoutResource();
        if (widgetLayoutResource != 0) {
            layoutInflater.inflate(widgetLayoutResource, viewGroup2);
        }
        viewGroup2.setVisibility(widgetLayoutResource == 0 ? 8 : 0);
        return viewInflate;
    }

    @Override // android.preference.Preference
    public void setIcon(int i11) {
        super.setIcon(i11);
        this.f15911e = i11;
    }

    @Override // android.preference.Preference
    public void setIcon(Drawable drawable) {
        super.setIcon(drawable);
        this.f15912f = drawable;
    }
}
