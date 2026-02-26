package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

@RestrictTo
/* loaded from: classes.dex */
public class ContentFrameLayout extends FrameLayout {

    /* renamed from: a */
    public TypedValue f2031a;

    /* renamed from: b */
    public TypedValue f2032b;

    /* renamed from: c */
    public TypedValue f2033c;

    /* renamed from: d */
    public TypedValue f2034d;

    /* renamed from: e */
    public TypedValue f2035e;

    /* renamed from: f */
    public TypedValue f2036f;

    /* renamed from: g */
    public final Rect f2037g;

    /* renamed from: h */
    public InterfaceC0593a f2038h;

    /* renamed from: androidx.appcompat.widget.ContentFrameLayout$a */
    public interface InterfaceC0593a {
        /* renamed from: a */
        void mo1473a();

        void onDetachedFromWindow();
    }

    public ContentFrameLayout(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public void m1962a(int i11, int i12, int i13, int i14) {
        this.f2037g.set(i11, i12, i13, i14);
        if (isLaidOut()) {
            requestLayout();
        }
    }

    public TypedValue getFixedHeightMajor() {
        if (this.f2035e == null) {
            this.f2035e = new TypedValue();
        }
        return this.f2035e;
    }

    public TypedValue getFixedHeightMinor() {
        if (this.f2036f == null) {
            this.f2036f = new TypedValue();
        }
        return this.f2036f;
    }

    public TypedValue getFixedWidthMajor() {
        if (this.f2033c == null) {
            this.f2033c = new TypedValue();
        }
        return this.f2033c;
    }

    public TypedValue getFixedWidthMinor() {
        if (this.f2034d == null) {
            this.f2034d = new TypedValue();
        }
        return this.f2034d;
    }

    public TypedValue getMinWidthMajor() {
        if (this.f2031a == null) {
            this.f2031a = new TypedValue();
        }
        return this.f2031a;
    }

    public TypedValue getMinWidthMinor() {
        if (this.f2032b == null) {
            this.f2032b = new TypedValue();
        }
        return this.f2032b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        InterfaceC0593a interfaceC0593a = this.f2038h;
        if (interfaceC0593a != null) {
            interfaceC0593a.mo1473a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InterfaceC0593a interfaceC0593a = this.f2038h;
        if (interfaceC0593a != null) {
            interfaceC0593a.onDetachedFromWindow();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00db  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(int r14, int r15) {
        /*
            Method dump skipped, instructions count: 226
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ContentFrameLayout.onMeasure(int, int):void");
    }

    public void setAttachListener(InterfaceC0593a interfaceC0593a) {
        this.f2038h = interfaceC0593a;
    }

    public ContentFrameLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ContentFrameLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f2037g = new Rect();
    }
}
