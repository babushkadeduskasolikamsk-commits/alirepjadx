package com.alibaba.widget;

import android.content.Context;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.EditText;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes4.dex */
public class ExtendedEditText extends EditText {

    /* renamed from: a */
    public ArrayList f16349a;

    public ExtendedEditText(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f16349a = null;
    }

    /* renamed from: a */
    public void m18958a() {
        ArrayList arrayList = this.f16349a;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                super.removeTextChangedListener((TextWatcher) it.next());
            }
            this.f16349a.clear();
            this.f16349a = null;
        }
    }

    @Override // android.widget.TextView
    public void addTextChangedListener(TextWatcher textWatcher) {
        if (this.f16349a == null) {
            this.f16349a = new ArrayList();
        }
        this.f16349a.add(textWatcher);
        super.addTextChangedListener(textWatcher);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        m18958a();
        super.onDetachedFromWindow();
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        getParent().requestDisallowInterceptTouchEvent(true);
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.TextView
    public void removeTextChangedListener(TextWatcher textWatcher) {
        int iIndexOf;
        ArrayList arrayList = this.f16349a;
        if (arrayList != null && (iIndexOf = arrayList.indexOf(textWatcher)) >= 0) {
            this.f16349a.remove(iIndexOf);
        }
        super.removeTextChangedListener(textWatcher);
    }
}
