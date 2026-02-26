package p145d3;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: d3.c */
/* loaded from: classes3.dex */
public abstract class AbstractC13960c extends AbstractC13958a {

    /* renamed from: i */
    public int f41419i;

    /* renamed from: j */
    public int f41420j;

    /* renamed from: k */
    public LayoutInflater f41421k;

    public AbstractC13960c(Context context, int i11, Cursor cursor, boolean z11) {
        super(context, cursor, z11);
        this.f41420j = i11;
        this.f41419i = i11;
        this.f41421k = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // p145d3.AbstractC13958a
    /* renamed from: f */
    public View mo49430f(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f41421k.inflate(this.f41420j, viewGroup, false);
    }

    @Override // p145d3.AbstractC13958a
    /* renamed from: g */
    public View mo2290g(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f41421k.inflate(this.f41419i, viewGroup, false);
    }
}
