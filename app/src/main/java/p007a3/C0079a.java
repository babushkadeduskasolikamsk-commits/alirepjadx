package p007a3;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* renamed from: a3.a */
/* loaded from: classes3.dex */
public final class C0079a extends ClickableSpan {

    /* renamed from: a */
    public final int f145a;

    /* renamed from: b */
    public final C0105y f146b;

    /* renamed from: c */
    public final int f147c;

    public C0079a(int i11, C0105y c0105y, int i12) {
        this.f145a = i11;
        this.f146b = c0105y;
        this.f147c = i12;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f145a);
        this.f146b.m310d0(this.f147c, bundle);
    }
}
