package com.alibaba.felin.optional.preferencecompat;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import p549ra.AbstractC20717g;
import p549ra.AbstractC20718h;

/* loaded from: classes4.dex */
public class PreferenceCategory extends android.preference.PreferenceCategory {

    /* renamed from: a */
    public int f15914a;

    public PreferenceCategory(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m18783a();
    }

    /* renamed from: a */
    public final void m18783a() {
        this.f15914a = AbstractC4474b.m18796b(getContext());
    }

    @Override // android.preference.Preference
    public void onBindView(View view) {
        super.onBindView(view);
        CharSequence title = getTitle();
        TextView textView = (TextView) view.findViewById(AbstractC20717g.f61049x);
        textView.setText(title);
        textView.setTextColor(this.f15914a);
        textView.setVisibility(!TextUtils.isEmpty(title) ? 0 : 8);
        textView.setTypeface(AbstractC4473a.m18793a(getContext()));
    }

    @Override // android.preference.Preference
    public View onCreateView(ViewGroup viewGroup) {
        return ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(AbstractC20718h.f61062k, viewGroup, false);
    }
}
