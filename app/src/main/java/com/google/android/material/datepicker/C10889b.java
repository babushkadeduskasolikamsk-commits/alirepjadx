package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Paint;
import d20.AbstractC13951b;
import d20.AbstractC13952c;
import k10.AbstractC17635c;
import k10.AbstractC17645m;

/* renamed from: com.google.android.material.datepicker.b */
/* loaded from: classes5.dex */
public final class C10889b {

    /* renamed from: a */
    public final C10888a f33370a;

    /* renamed from: b */
    public final C10888a f33371b;

    /* renamed from: c */
    public final C10888a f33372c;

    /* renamed from: d */
    public final C10888a f33373d;

    /* renamed from: e */
    public final C10888a f33374e;

    /* renamed from: f */
    public final C10888a f33375f;

    /* renamed from: g */
    public final C10888a f33376g;

    /* renamed from: h */
    public final Paint f33377h;

    public C10889b(Context context) throws Resources.NotFoundException {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(AbstractC13951b.m49394d(context, AbstractC17635c.f50838G, MaterialCalendar.class.getCanonicalName()), AbstractC17645m.f51656d5);
        this.f33370a = C10888a.m38690a(context, typedArrayObtainStyledAttributes.getResourceId(AbstractC17645m.f51712h5, 0));
        this.f33376g = C10888a.m38690a(context, typedArrayObtainStyledAttributes.getResourceId(AbstractC17645m.f51684f5, 0));
        this.f33371b = C10888a.m38690a(context, typedArrayObtainStyledAttributes.getResourceId(AbstractC17645m.f51698g5, 0));
        this.f33372c = C10888a.m38690a(context, typedArrayObtainStyledAttributes.getResourceId(AbstractC17645m.f51726i5, 0));
        ColorStateList colorStateListM49397a = AbstractC13952c.m49397a(context, typedArrayObtainStyledAttributes, AbstractC17645m.f51740j5);
        this.f33373d = C10888a.m38690a(context, typedArrayObtainStyledAttributes.getResourceId(AbstractC17645m.f51768l5, 0));
        this.f33374e = C10888a.m38690a(context, typedArrayObtainStyledAttributes.getResourceId(AbstractC17645m.f51754k5, 0));
        this.f33375f = C10888a.m38690a(context, typedArrayObtainStyledAttributes.getResourceId(AbstractC17645m.f51782m5, 0));
        Paint paint = new Paint();
        this.f33377h = paint;
        paint.setColor(colorStateListM49397a.getDefaultColor());
        typedArrayObtainStyledAttributes.recycle();
    }
}
