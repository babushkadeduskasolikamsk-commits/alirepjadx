package coil.size;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import coil.size.AbstractC3809c;
import coil.size.ViewSizeResolver;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.C18451o;
import kotlinx.coroutines.InterfaceC18443m;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes3.dex */
public interface ViewSizeResolver extends InterfaceC3814h {

    public static final class DefaultImpls {

        /* renamed from: coil.size.ViewSizeResolver$DefaultImpls$a */
        public static final class ViewTreeObserverOnPreDrawListenerC3806a implements ViewTreeObserver.OnPreDrawListener {

            /* renamed from: a */
            public boolean f13087a;

            /* renamed from: b */
            public final /* synthetic */ ViewSizeResolver f13088b;

            /* renamed from: c */
            public final /* synthetic */ ViewTreeObserver f13089c;

            /* renamed from: d */
            public final /* synthetic */ InterfaceC18443m f13090d;

            public ViewTreeObserverOnPreDrawListenerC3806a(ViewSizeResolver viewSizeResolver, ViewTreeObserver viewTreeObserver, InterfaceC18443m interfaceC18443m) {
                this.f13088b = viewSizeResolver;
                this.f13089c = viewTreeObserver;
                this.f13090d = interfaceC18443m;
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                C3813g c3813gM16481e = DefaultImpls.m16481e(this.f13088b);
                if (c3813gM16481e != null) {
                    DefaultImpls.m16483g(this.f13088b, this.f13089c, this);
                    if (!this.f13087a) {
                        this.f13087a = true;
                        this.f13090d.resumeWith(Result.m74317constructorimpl(c3813gM16481e));
                    }
                }
                return true;
            }
        }

        /* renamed from: c */
        public static AbstractC3809c m16479c(ViewSizeResolver viewSizeResolver, int i11, int i12, int i13) {
            if (i11 == -2) {
                return AbstractC3809c.b.f13092a;
            }
            int i14 = i11 - i13;
            if (i14 > 0) {
                return AbstractC3807a.m16485a(i14);
            }
            int i15 = i12 - i13;
            if (i15 > 0) {
                return AbstractC3807a.m16485a(i15);
            }
            return null;
        }

        /* renamed from: d */
        public static AbstractC3809c m16480d(ViewSizeResolver viewSizeResolver) {
            ViewGroup.LayoutParams layoutParams = viewSizeResolver.getView().getLayoutParams();
            return m16479c(viewSizeResolver, layoutParams != null ? layoutParams.height : -1, viewSizeResolver.getView().getHeight(), viewSizeResolver.mo16476a() ? viewSizeResolver.getView().getPaddingTop() + viewSizeResolver.getView().getPaddingBottom() : 0);
        }

        /* renamed from: e */
        public static C3813g m16481e(ViewSizeResolver viewSizeResolver) {
            AbstractC3809c abstractC3809cM16480d;
            AbstractC3809c abstractC3809cM16482f = m16482f(viewSizeResolver);
            if (abstractC3809cM16482f == null || (abstractC3809cM16480d = m16480d(viewSizeResolver)) == null) {
                return null;
            }
            return new C3813g(abstractC3809cM16482f, abstractC3809cM16480d);
        }

        /* renamed from: f */
        public static AbstractC3809c m16482f(ViewSizeResolver viewSizeResolver) {
            ViewGroup.LayoutParams layoutParams = viewSizeResolver.getView().getLayoutParams();
            return m16479c(viewSizeResolver, layoutParams != null ? layoutParams.width : -1, viewSizeResolver.getView().getWidth(), viewSizeResolver.mo16476a() ? viewSizeResolver.getView().getPaddingLeft() + viewSizeResolver.getView().getPaddingRight() : 0);
        }

        /* renamed from: g */
        public static void m16483g(ViewSizeResolver viewSizeResolver, ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnPreDrawListener onPreDrawListener) {
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
            } else {
                viewSizeResolver.getView().getViewTreeObserver().removeOnPreDrawListener(onPreDrawListener);
            }
        }

        /* renamed from: h */
        public static Object m16484h(final ViewSizeResolver viewSizeResolver, Continuation continuation) {
            C3813g c3813gM16481e = m16481e(viewSizeResolver);
            if (c3813gM16481e != null) {
                return c3813gM16481e;
            }
            C18451o c18451o = new C18451o(IntrinsicsKt.intercepted(continuation), 1);
            c18451o.m59156I();
            final ViewTreeObserver viewTreeObserver = viewSizeResolver.getView().getViewTreeObserver();
            final ViewTreeObserverOnPreDrawListenerC3806a viewTreeObserverOnPreDrawListenerC3806a = new ViewTreeObserverOnPreDrawListenerC3806a(viewSizeResolver, viewTreeObserver, c18451o);
            viewTreeObserver.addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC3806a);
            c18451o.mo59129l(new Function1<Throwable, Unit>() { // from class: coil.size.ViewSizeResolver$size$3$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
                    invoke2(th2);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@Nullable Throwable th2) {
                    ViewSizeResolver.DefaultImpls.m16483g(viewSizeResolver, viewTreeObserver, viewTreeObserverOnPreDrawListenerC3806a);
                }
            });
            Object objM59153B = c18451o.m59153B();
            if (objM59153B == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuation);
            }
            return objM59153B;
        }
    }

    /* renamed from: a */
    boolean mo16476a();

    View getView();
}
