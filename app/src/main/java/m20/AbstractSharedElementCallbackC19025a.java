package m20;

import android.app.Activity;
import android.app.SharedElementCallback;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Parcelable;
import android.view.View;
import android.view.Window;
import com.google.android.material.internal.AbstractC10941c;
import com.google.android.material.shape.C11020a;
import com.p125uc.webview.export.extension.UCCore;
import g20.InterfaceC14705n;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import k10.AbstractC17639g;

/* renamed from: m20.a */
/* loaded from: classes.dex */
public abstract class AbstractSharedElementCallbackC19025a extends SharedElementCallback {

    /* renamed from: f */
    public static WeakReference f55428f;

    /* renamed from: d */
    public Rect f55432d;

    /* renamed from: a */
    public boolean f55429a = true;

    /* renamed from: b */
    public boolean f55430b = true;

    /* renamed from: c */
    public boolean f55431c = false;

    /* renamed from: e */
    public a f55433e = new b();

    /* renamed from: m20.a$a */
    public interface a {
        /* renamed from: a */
        C11020a mo61019a(View view);
    }

    /* renamed from: m20.a$b */
    public static class b implements a {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // m20.AbstractSharedElementCallbackC19025a.a
        /* renamed from: a */
        public C11020a mo61019a(View view) {
            if (view instanceof InterfaceC14705n) {
                return ((InterfaceC14705n) view).getShapeAppearanceModel();
            }
            return null;
        }
    }

    /* renamed from: a */
    public final void m61017a(Window window) {
        window.getSharedElementEnterTransition();
    }

    /* renamed from: b */
    public final void m61018b(Activity activity, Window window) {
        window.getSharedElementReturnTransition();
    }

    @Override // android.app.SharedElementCallback
    public Parcelable onCaptureSharedElementSnapshot(View view, Matrix matrix, RectF rectF) {
        f55428f = new WeakReference(view);
        return super.onCaptureSharedElementSnapshot(view, matrix, rectF);
    }

    @Override // android.app.SharedElementCallback
    public View onCreateSnapshotView(Context context, Parcelable parcelable) {
        WeakReference weakReference;
        View view;
        C11020a c11020aMo61019a;
        View viewOnCreateSnapshotView = super.onCreateSnapshotView(context, parcelable);
        if (viewOnCreateSnapshotView != null && (weakReference = f55428f) != null && this.f55433e != null && (view = (View) weakReference.get()) != null && (c11020aMo61019a = this.f55433e.mo61019a(view)) != null) {
            viewOnCreateSnapshotView.setTag(AbstractC17639g.f51046H, c11020aMo61019a);
        }
        return viewOnCreateSnapshotView;
    }

    @Override // android.app.SharedElementCallback
    public void onMapSharedElements(List list, Map map) {
        View view;
        Activity activityM39104a;
        if (list.isEmpty() || map.isEmpty() || (view = (View) map.get(list.get(0))) == null || (activityM39104a = AbstractC10941c.m39104a(view.getContext())) == null) {
            return;
        }
        Window window = activityM39104a.getWindow();
        if (this.f55429a) {
            m61017a(window);
        } else {
            m61018b(activityM39104a, window);
        }
    }

    @Override // android.app.SharedElementCallback
    public void onSharedElementEnd(List list, List list2, List list3) {
        if (!list2.isEmpty() && (((View) list2.get(0)).getTag(AbstractC17639g.f51046H) instanceof View)) {
            ((View) list2.get(0)).setTag(AbstractC17639g.f51046H, null);
        }
        if (!this.f55429a && !list2.isEmpty()) {
            this.f55432d = AbstractC19026b.m61020a((View) list2.get(0));
        }
        this.f55429a = false;
    }

    @Override // android.app.SharedElementCallback
    public void onSharedElementStart(List list, List list2, List list3) {
        if (!list2.isEmpty() && !list3.isEmpty()) {
            ((View) list2.get(0)).setTag(AbstractC17639g.f51046H, list3.get(0));
        }
        if (this.f55429a || list2.isEmpty() || this.f55432d == null) {
            return;
        }
        View view = (View) list2.get(0);
        view.measure(View.MeasureSpec.makeMeasureSpec(this.f55432d.width(), UCCore.VERIFY_POLICY_QUICK), View.MeasureSpec.makeMeasureSpec(this.f55432d.height(), UCCore.VERIFY_POLICY_QUICK));
        Rect rect = this.f55432d;
        view.layout(rect.left, rect.top, rect.right, rect.bottom);
    }
}
