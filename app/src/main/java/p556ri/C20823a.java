package p556ri;

import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import com.aliexpress.aer.kernel.design.buttons.AerButton;
import com.aliexpress.aer.kernel.design.input.SlidingHintAerInput;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p520qi.AbstractC20486a;

/* renamed from: ri.a */
/* loaded from: classes4.dex */
public final class C20823a implements InterfaceC17429a {

    /* renamed from: a */
    public final ConstraintLayout f61586a;

    /* renamed from: b */
    public final SlidingHintAerInput f61587b;

    /* renamed from: c */
    public final SlidingHintAerInput f61588c;

    /* renamed from: d */
    public final RecyclerView f61589d;

    /* renamed from: e */
    public final AerButton f61590e;

    /* renamed from: f */
    public final Group f61591f;

    /* renamed from: g */
    public final Barrier f61592g;

    /* renamed from: h */
    public final AerButton f61593h;

    /* renamed from: i */
    public final ImageView f61594i;

    /* renamed from: j */
    public final Toolbar f61595j;

    public C20823a(ConstraintLayout constraintLayout, SlidingHintAerInput slidingHintAerInput, SlidingHintAerInput slidingHintAerInput2, RecyclerView recyclerView, AerButton aerButton, Group group, Barrier barrier, AerButton aerButton2, ImageView imageView, Toolbar toolbar) {
        this.f61586a = constraintLayout;
        this.f61587b = slidingHintAerInput;
        this.f61588c = slidingHintAerInput2;
        this.f61589d = recyclerView;
        this.f61590e = aerButton;
        this.f61591f = group;
        this.f61592g = barrier;
        this.f61593h = aerButton2;
        this.f61594i = imageView;
        this.f61595j = toolbar;
    }

    /* renamed from: a */
    public static C20823a m66679a(View view) {
        int i11 = AbstractC20486a.f60225a;
        SlidingHintAerInput slidingHintAerInput = (SlidingHintAerInput) AbstractC17430b.m56959a(view, i11);
        if (slidingHintAerInput != null) {
            i11 = AbstractC20486a.f60227c;
            SlidingHintAerInput slidingHintAerInput2 = (SlidingHintAerInput) AbstractC17430b.m56959a(view, i11);
            if (slidingHintAerInput2 != null) {
                i11 = AbstractC20486a.f60232h;
                RecyclerView recyclerView = (RecyclerView) AbstractC17430b.m56959a(view, i11);
                if (recyclerView != null) {
                    i11 = AbstractC20486a.f60233i;
                    AerButton aerButton = (AerButton) AbstractC17430b.m56959a(view, i11);
                    if (aerButton != null) {
                        i11 = AbstractC20486a.f60234j;
                        Group group = (Group) AbstractC17430b.m56959a(view, i11);
                        if (group != null) {
                            i11 = AbstractC20486a.f60235k;
                            Barrier barrier = (Barrier) AbstractC17430b.m56959a(view, i11);
                            if (barrier != null) {
                                i11 = AbstractC20486a.f60236l;
                                AerButton aerButton2 = (AerButton) AbstractC17430b.m56959a(view, i11);
                                if (aerButton2 != null) {
                                    i11 = AbstractC20486a.f60238n;
                                    ImageView imageView = (ImageView) AbstractC17430b.m56959a(view, i11);
                                    if (imageView != null) {
                                        i11 = AbstractC20486a.f60239o;
                                        Toolbar toolbar = (Toolbar) AbstractC17430b.m56959a(view, i11);
                                        if (toolbar != null) {
                                            return new C20823a((ConstraintLayout) view, slidingHintAerInput, slidingHintAerInput2, recyclerView, aerButton, group, barrier, aerButton2, imageView, toolbar);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f61586a;
    }
}
