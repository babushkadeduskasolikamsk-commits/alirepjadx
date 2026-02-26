package com.google.android.material.datepicker;

import android.content.Context;
import android.util.DisplayMetrics;
import androidx.recyclerview.widget.C2606m;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: com.google.android.material.datepicker.q */
/* loaded from: classes5.dex */
public abstract class AbstractC10904q extends LinearLayoutManager {

    /* renamed from: com.google.android.material.datepicker.q$a */
    public class a extends C2606m {
        public a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.C2606m
        /* renamed from: v */
        public float mo12424v(DisplayMetrics displayMetrics) {
            return 100.0f / displayMetrics.densityDpi;
        }
    }

    public AbstractC10904q(Context context, int i11, boolean z11) {
        super(context, i11, z11);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.C2581w c2581w, int i11) {
        a aVar = new a(recyclerView.getContext());
        aVar.m12064p(i11);
        startSmoothScroll(aVar);
    }
}
