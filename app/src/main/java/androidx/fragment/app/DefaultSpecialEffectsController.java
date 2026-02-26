package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.support.v4.media.AbstractC0272a;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.collection.C1377a;
import androidx.core.os.C1587e;
import androidx.core.view.AbstractC1677f0;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewTreeObserverOnPreDrawListenerC1710x;
import androidx.fragment.app.AbstractC2078q;
import androidx.fragment.app.DefaultSpecialEffectsController;
import androidx.fragment.app.SpecialEffectsController;
import androidx.view.BackEventCompat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p315j$.util.Objects;

/* loaded from: classes.dex */
public final class DefaultSpecialEffectsController extends SpecialEffectsController {

    /* loaded from: classes3.dex */
    public static final class TransitionEffect extends SpecialEffectsController.C2043b {

        /* renamed from: d */
        public final List f7189d;

        /* renamed from: e */
        public final SpecialEffectsController.Operation f7190e;

        /* renamed from: f */
        public final SpecialEffectsController.Operation f7191f;

        /* renamed from: g */
        public final AbstractC2081r0 f7192g;

        /* renamed from: h */
        public final Object f7193h;

        /* renamed from: i */
        public final ArrayList f7194i;

        /* renamed from: j */
        public final ArrayList f7195j;

        /* renamed from: k */
        public final C1377a f7196k;

        /* renamed from: l */
        public final ArrayList f7197l;

        /* renamed from: m */
        public final ArrayList f7198m;

        /* renamed from: n */
        public final C1377a f7199n;

        /* renamed from: o */
        public final C1377a f7200o;

        /* renamed from: p */
        public final boolean f7201p;

        /* renamed from: q */
        public final C1587e f7202q;

        /* renamed from: r */
        public Object f7203r;

        public TransitionEffect(List transitionInfos, SpecialEffectsController.Operation operation, SpecialEffectsController.Operation operation2, AbstractC2081r0 transitionImpl, Object obj, ArrayList sharedElementFirstOutViews, ArrayList sharedElementLastInViews, C1377a sharedElementNameMapping, ArrayList enteringNames, ArrayList exitingNames, C1377a firstOutViews, C1377a lastInViews, boolean z11) {
            Intrinsics.checkNotNullParameter(transitionInfos, "transitionInfos");
            Intrinsics.checkNotNullParameter(transitionImpl, "transitionImpl");
            Intrinsics.checkNotNullParameter(sharedElementFirstOutViews, "sharedElementFirstOutViews");
            Intrinsics.checkNotNullParameter(sharedElementLastInViews, "sharedElementLastInViews");
            Intrinsics.checkNotNullParameter(sharedElementNameMapping, "sharedElementNameMapping");
            Intrinsics.checkNotNullParameter(enteringNames, "enteringNames");
            Intrinsics.checkNotNullParameter(exitingNames, "exitingNames");
            Intrinsics.checkNotNullParameter(firstOutViews, "firstOutViews");
            Intrinsics.checkNotNullParameter(lastInViews, "lastInViews");
            this.f7189d = transitionInfos;
            this.f7190e = operation;
            this.f7191f = operation2;
            this.f7192g = transitionImpl;
            this.f7193h = obj;
            this.f7194i = sharedElementFirstOutViews;
            this.f7195j = sharedElementLastInViews;
            this.f7196k = sharedElementNameMapping;
            this.f7197l = enteringNames;
            this.f7198m = exitingNames;
            this.f7199n = firstOutViews;
            this.f7200o = lastInViews;
            this.f7201p = z11;
            this.f7202q = new C1587e();
        }

        /* renamed from: A */
        public static final void m9456A(SpecialEffectsController.Operation operation, TransitionEffect this$0) {
            Intrinsics.checkNotNullParameter(operation, "$operation");
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            if (FragmentManager.m9674T0(2)) {
                Objects.toString(operation);
            }
            operation.m9894f(this$0);
        }

        /* renamed from: p */
        public static final void m9463p(SpecialEffectsController.Operation operation, SpecialEffectsController.Operation operation2, TransitionEffect this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            C2077p0.m10029a(operation.m9897i(), operation2.m9897i(), this$0.f7201p, this$0.f7200o, false);
        }

        /* renamed from: q */
        public static final void m9464q(AbstractC2081r0 impl, View view, Rect lastInEpicenterRect) {
            Intrinsics.checkNotNullParameter(impl, "$impl");
            Intrinsics.checkNotNullParameter(lastInEpicenterRect, "$lastInEpicenterRect");
            impl.m10063k(view, lastInEpicenterRect);
        }

        /* renamed from: r */
        public static final void m9465r(ArrayList transitioningViews) {
            Intrinsics.checkNotNullParameter(transitioningViews, "$transitioningViews");
            C2077p0.m10031d(transitioningViews, 4);
        }

        /* renamed from: y */
        public static final void m9466y(SpecialEffectsController.Operation operation, TransitionEffect this$0) {
            Intrinsics.checkNotNullParameter(operation, "$operation");
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            if (FragmentManager.m9674T0(2)) {
                Objects.toString(operation);
            }
            operation.m9894f(this$0);
        }

        /* renamed from: z */
        public static final void m9467z(Ref.ObjectRef seekCancelLambda) {
            Intrinsics.checkNotNullParameter(seekCancelLambda, "$seekCancelLambda");
            Function0 function0 = (Function0) seekCancelLambda.element;
            if (function0 != null) {
                function0.invoke();
            }
        }

        /* renamed from: B */
        public final void m9468B(ArrayList arrayList, ViewGroup viewGroup, Function0 function0) {
            C2077p0.m10031d(arrayList, 4);
            ArrayList arrayListM10064q = this.f7192g.m10064q(this.f7195j);
            if (FragmentManager.m9674T0(2)) {
                Iterator it = this.f7194i.iterator();
                while (it.hasNext()) {
                    Object sharedElementFirstOutViews = it.next();
                    Intrinsics.checkNotNullExpressionValue(sharedElementFirstOutViews, "sharedElementFirstOutViews");
                    View view = (View) sharedElementFirstOutViews;
                    Objects.toString(view);
                    ViewCompat.m7229R(view);
                }
                Iterator it2 = this.f7195j.iterator();
                while (it2.hasNext()) {
                    Object sharedElementLastInViews = it2.next();
                    Intrinsics.checkNotNullExpressionValue(sharedElementLastInViews, "sharedElementLastInViews");
                    View view2 = (View) sharedElementLastInViews;
                    Objects.toString(view2);
                    ViewCompat.m7229R(view2);
                }
            }
            function0.invoke();
            this.f7192g.m10067y(viewGroup, this.f7194i, this.f7195j, arrayListM10064q, this.f7196k);
            C2077p0.m10031d(arrayList, 0);
            this.f7192g.mo10038A(this.f7193h, this.f7194i, this.f7195j);
        }

        /* renamed from: C */
        public final void m9469C(Object obj) {
            this.f7203r = obj;
        }

        @Override // androidx.fragment.app.SpecialEffectsController.C2043b
        /* renamed from: b */
        public boolean mo9470b() {
            if (!this.f7192g.mo10046m()) {
                return false;
            }
            List<C2000g> list = this.f7189d;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                for (C2000g c2000g : list) {
                    if (Build.VERSION.SDK_INT < 34 || c2000g.m9497f() == null || !this.f7192g.mo10047n(c2000g.m9497f())) {
                        return false;
                    }
                }
            }
            Object obj = this.f7193h;
            return obj == null || this.f7192g.mo10047n(obj);
        }

        @Override // androidx.fragment.app.SpecialEffectsController.C2043b
        /* renamed from: c */
        public void mo9471c(ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
            this.f7202q.m7069a();
        }

        @Override // androidx.fragment.app.SpecialEffectsController.C2043b
        /* renamed from: d */
        public void mo9472d(final ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
            if (!container.isLaidOut()) {
                for (C2000g c2000g : this.f7189d) {
                    SpecialEffectsController.Operation operationM9492a = c2000g.m9492a();
                    if (FragmentManager.m9674T0(2)) {
                        container.toString();
                        Objects.toString(operationM9492a);
                    }
                    c2000g.m9492a().m9894f(this);
                }
                return;
            }
            Object obj = this.f7203r;
            if (obj != null) {
                AbstractC2081r0 abstractC2081r0 = this.f7192g;
                Intrinsics.checkNotNull(obj);
                abstractC2081r0.m10060c(obj);
                if (FragmentManager.m9674T0(2)) {
                    Objects.toString(this.f7190e);
                    Objects.toString(this.f7191f);
                    return;
                }
                return;
            }
            Pair pairM9476o = m9476o(container, this.f7191f, this.f7190e);
            ArrayList arrayList = (ArrayList) pairM9476o.component1();
            final Object objComponent2 = pairM9476o.component2();
            List list = this.f7189d;
            ArrayList<SpecialEffectsController.Operation> arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(((C2000g) it.next()).m9492a());
            }
            for (final SpecialEffectsController.Operation operation : arrayList2) {
                this.f7192g.mo10054w(operation.m9897i(), objComponent2, this.f7202q, new Runnable() { // from class: androidx.fragment.app.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        DefaultSpecialEffectsController.TransitionEffect.m9466y(operation, this);
                    }
                });
            }
            m9468B(arrayList, container, new Function0<Unit>() { // from class: androidx.fragment.app.DefaultSpecialEffectsController$TransitionEffect$onCommit$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.this$0.m9480v().mo10043e(container, objComponent2);
                }
            });
            if (FragmentManager.m9674T0(2)) {
                Objects.toString(this.f7190e);
                Objects.toString(this.f7191f);
            }
        }

        @Override // androidx.fragment.app.SpecialEffectsController.C2043b
        /* renamed from: e */
        public void mo9473e(BackEventCompat backEvent, ViewGroup container) {
            Intrinsics.checkNotNullParameter(backEvent, "backEvent");
            Intrinsics.checkNotNullParameter(container, "container");
            Object obj = this.f7203r;
            if (obj != null) {
                this.f7192g.m10065t(obj, backEvent.m1120a());
            }
        }

        @Override // androidx.fragment.app.SpecialEffectsController.C2043b
        /* renamed from: f */
        public void mo9474f(final ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
            if (!container.isLaidOut()) {
                Iterator it = this.f7189d.iterator();
                while (it.hasNext()) {
                    SpecialEffectsController.Operation operationM9492a = ((C2000g) it.next()).m9492a();
                    if (FragmentManager.m9674T0(2)) {
                        container.toString();
                        Objects.toString(operationM9492a);
                    }
                }
                return;
            }
            if (m9482x() && this.f7193h != null && !mo9470b()) {
                Objects.toString(this.f7193h);
                Objects.toString(this.f7190e);
                Objects.toString(this.f7191f);
            }
            if (mo9470b() && m9482x()) {
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                Pair pairM9476o = m9476o(container, this.f7191f, this.f7190e);
                ArrayList arrayList = (ArrayList) pairM9476o.component1();
                final Object objComponent2 = pairM9476o.component2();
                List list = this.f7189d;
                ArrayList<SpecialEffectsController.Operation> arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((C2000g) it2.next()).m9492a());
                }
                for (final SpecialEffectsController.Operation operation : arrayList2) {
                    this.f7192g.m10066x(operation.m9897i(), objComponent2, this.f7202q, new Runnable() { // from class: androidx.fragment.app.d
                        @Override // java.lang.Runnable
                        public final void run() {
                            DefaultSpecialEffectsController.TransitionEffect.m9467z(objectRef);
                        }
                    }, new Runnable() { // from class: androidx.fragment.app.e
                        @Override // java.lang.Runnable
                        public final void run() {
                            DefaultSpecialEffectsController.TransitionEffect.m9456A(operation, this);
                        }
                    });
                }
                m9468B(arrayList, container, new Function0<Unit>() { // from class: androidx.fragment.app.DefaultSpecialEffectsController$TransitionEffect$onStart$4

                    @Metadata(m57990d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m57991d2 = {"<anonymous>", "", "invoke"}, m57992k = 3, m57993mv = {1, 8, 0}, m57995xi = 48)
                    @SourceDebugExtension({"SMAP\nDefaultSpecialEffectsController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultSpecialEffectsController.kt\nandroidx/fragment/app/DefaultSpecialEffectsController$TransitionEffect$onStart$4$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1129:1\n1855#2,2:1130\n*S KotlinDebug\n*F\n+ 1 DefaultSpecialEffectsController.kt\nandroidx/fragment/app/DefaultSpecialEffectsController$TransitionEffect$onStart$4$2\n*L\n799#1:1130,2\n*E\n"})
                    /* renamed from: androidx.fragment.app.DefaultSpecialEffectsController$TransitionEffect$onStart$4$2 */
                    public static final class C19932 extends Lambda implements Function0<Unit> {
                        final /* synthetic */ ViewGroup $container;
                        final /* synthetic */ DefaultSpecialEffectsController.TransitionEffect this$0;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C19932(DefaultSpecialEffectsController.TransitionEffect transitionEffect, ViewGroup viewGroup) {
                            super(0);
                            this.this$0 = transitionEffect;
                            this.$container = viewGroup;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final void invoke$lambda$1(DefaultSpecialEffectsController.TransitionEffect this$0, ViewGroup container) {
                            Intrinsics.checkNotNullParameter(this$0, "this$0");
                            Intrinsics.checkNotNullParameter(container, "$container");
                            Iterator it = this$0.m9481w().iterator();
                            while (it.hasNext()) {
                                SpecialEffectsController.Operation operationM9492a = ((DefaultSpecialEffectsController.C2000g) it.next()).m9492a();
                                View viewM9549S2 = operationM9492a.m9897i().m9549S2();
                                if (viewM9549S2 != null) {
                                    operationM9492a.m9896h().applyState(viewM9549S2, container);
                                }
                            }
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            FragmentManager.m9674T0(2);
                            AbstractC2081r0 abstractC2081r0M9480v = this.this$0.m9480v();
                            Object objM9477s = this.this$0.m9477s();
                            Intrinsics.checkNotNull(objM9477s);
                            final DefaultSpecialEffectsController.TransitionEffect transitionEffect = this.this$0;
                            final ViewGroup viewGroup = this.$container;
                            abstractC2081r0M9480v.m10061d(objM9477s, 
                            /*  JADX ERROR: Method code generation error
                                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x001c: INVOKE 
                                  (r0v2 'abstractC2081r0M9480v' androidx.fragment.app.r0)
                                  (r1v1 'objM9477s' java.lang.Object)
                                  (wrap:java.lang.Runnable:0x0019: CONSTRUCTOR 
                                  (r2v0 'transitionEffect' androidx.fragment.app.DefaultSpecialEffectsController$TransitionEffect A[DONT_INLINE])
                                  (r3v0 'viewGroup' android.view.ViewGroup A[DONT_INLINE])
                                 A[MD:(androidx.fragment.app.DefaultSpecialEffectsController$TransitionEffect, android.view.ViewGroup):void (m), WRAPPED] call: androidx.fragment.app.j.<init>(androidx.fragment.app.DefaultSpecialEffectsController$TransitionEffect, android.view.ViewGroup):void type: CONSTRUCTOR)
                                 VIRTUAL call: androidx.fragment.app.r0.d(java.lang.Object, java.lang.Runnable):void A[MD:(java.lang.Object, java.lang.Runnable):void (m)] in method: androidx.fragment.app.DefaultSpecialEffectsController$TransitionEffect$onStart$4.2.invoke():void, file: classes3.dex
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:298)
                                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:277)
                                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:410)
                                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
                                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:301)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                                	at java.base/java.util.ArrayList.forEach(Unknown Source)
                                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                                	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                                	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
                                	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
                                	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
                                	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
                                	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
                                	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:297)
                                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:286)
                                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:270)
                                	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:161)
                                	at jadx.core.codegen.ClassGen.addInnerClass(ClassGen.java:310)
                                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                                	at java.base/java.util.ArrayList.forEach(Unknown Source)
                                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                                	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                                	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
                                	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
                                	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
                                	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
                                	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
                                	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:297)
                                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:286)
                                	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:845)
                                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                                	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                                	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                                	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
                                	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:910)
                                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:298)
                                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:277)
                                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:410)
                                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
                                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:301)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                                	at java.base/java.util.ArrayList.forEach(Unknown Source)
                                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                                	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                                	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
                                	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
                                	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
                                	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
                                	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
                                	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:297)
                                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:286)
                                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:270)
                                	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:161)
                                	at jadx.core.codegen.ClassGen.addInnerClass(ClassGen.java:310)
                                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                                	at java.base/java.util.ArrayList.forEach(Unknown Source)
                                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                                	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                                	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
                                	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
                                	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
                                	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
                                	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
                                	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:297)
                                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:286)
                                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:270)
                                	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:161)
                                	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:103)
                                	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                                	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                                	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                                	at jadx.core.ProcessClass.process(ProcessClass.java:79)
                                	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
                                	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:403)
                                	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:391)
                                	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:311)
                                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: androidx.fragment.app.j, state: NOT_LOADED
                                	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                                	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                                	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                                	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                                	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
                                	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:910)
                                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                	... 115 more
                                */
                            /*
                                this = this;
                                r0 = 2
                                androidx.fragment.app.FragmentManager.m9674T0(r0)
                                androidx.fragment.app.DefaultSpecialEffectsController$TransitionEffect r0 = r5.this$0
                                androidx.fragment.app.r0 r0 = r0.m9480v()
                                androidx.fragment.app.DefaultSpecialEffectsController$TransitionEffect r1 = r5.this$0
                                java.lang.Object r1 = r1.m9477s()
                                kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
                                androidx.fragment.app.DefaultSpecialEffectsController$TransitionEffect r2 = r5.this$0
                                android.view.ViewGroup r3 = r5.$container
                                androidx.fragment.app.j r4 = new androidx.fragment.app.j
                                r4.<init>(r2, r3)
                                r0.m10061d(r1, r4)
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.DefaultSpecialEffectsController$TransitionEffect$onStart$4.C19932.invoke2():void");
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: Type inference failed for: r1v6, types: [T, androidx.fragment.app.DefaultSpecialEffectsController$TransitionEffect$onStart$4$2] */
                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        DefaultSpecialEffectsController.TransitionEffect transitionEffect = this.this$0;
                        transitionEffect.m9469C(transitionEffect.m9480v().m10062j(container, objComponent2));
                        boolean z11 = this.this$0.m9477s() != null;
                        Object obj = objComponent2;
                        ViewGroup viewGroup = container;
                        if (z11) {
                            objectRef.element = new C19932(this.this$0, viewGroup);
                            if (FragmentManager.m9674T0(2)) {
                                Objects.toString(this.this$0.m9478t());
                                Objects.toString(this.this$0.m9479u());
                                return;
                            }
                            return;
                        }
                        throw new IllegalStateException(("Unable to start transition " + obj + " for container " + viewGroup + '.').toString());
                    }
                });
            }
        }

        /* renamed from: n */
        public final void m9475n(ArrayList arrayList, View view) {
            if (!(view instanceof ViewGroup)) {
                if (arrayList.contains(view)) {
                    return;
                }
                arrayList.add(view);
                return;
            }
            ViewGroup viewGroup = (ViewGroup) view;
            if (AbstractC1677f0.m7587b(viewGroup)) {
                if (arrayList.contains(view)) {
                    return;
                }
                arrayList.add(view);
                return;
            }
            int childCount = viewGroup.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View child = viewGroup.getChildAt(i11);
                if (child.getVisibility() == 0) {
                    Intrinsics.checkNotNullExpressionValue(child, "child");
                    m9475n(arrayList, child);
                }
            }
        }

        /* renamed from: o */
        public final Pair m9476o(ViewGroup viewGroup, SpecialEffectsController.Operation operation, final SpecialEffectsController.Operation operation2) {
            final SpecialEffectsController.Operation operation3 = operation;
            View view = new View(viewGroup.getContext());
            final Rect rect = new Rect();
            Iterator it = this.f7189d.iterator();
            View view2 = null;
            boolean z11 = false;
            while (it.hasNext()) {
                if (((C2000g) it.next()).m9498g() && operation2 != null && operation3 != null && !this.f7196k.isEmpty() && this.f7193h != null) {
                    C2077p0.m10029a(operation3.m9897i(), operation2.m9897i(), this.f7201p, this.f7199n, true);
                    ViewTreeObserverOnPreDrawListenerC1710x.m7729a(viewGroup, new Runnable() { // from class: androidx.fragment.app.g
                        @Override // java.lang.Runnable
                        public final void run() {
                            DefaultSpecialEffectsController.TransitionEffect.m9463p(operation3, operation2, this);
                        }
                    });
                    this.f7194i.addAll(this.f7199n.values());
                    if (!this.f7198m.isEmpty()) {
                        Object obj = this.f7198m.get(0);
                        Intrinsics.checkNotNullExpressionValue(obj, "exitingNames[0]");
                        view2 = (View) this.f7199n.get((String) obj);
                        this.f7192g.mo10053v(this.f7193h, view2);
                    }
                    this.f7195j.addAll(this.f7200o.values());
                    if (!this.f7197l.isEmpty()) {
                        Object obj2 = this.f7197l.get(0);
                        Intrinsics.checkNotNullExpressionValue(obj2, "enteringNames[0]");
                        final View view3 = (View) this.f7200o.get((String) obj2);
                        if (view3 != null) {
                            final AbstractC2081r0 abstractC2081r0 = this.f7192g;
                            ViewTreeObserverOnPreDrawListenerC1710x.m7729a(viewGroup, new Runnable() { // from class: androidx.fragment.app.h
                                @Override // java.lang.Runnable
                                public final void run() {
                                    DefaultSpecialEffectsController.TransitionEffect.m9464q(abstractC2081r0, view3, rect);
                                }
                            });
                            z11 = true;
                        }
                    }
                    this.f7192g.mo10055z(this.f7193h, view, this.f7194i);
                    AbstractC2081r0 abstractC2081r02 = this.f7192g;
                    Object obj3 = this.f7193h;
                    abstractC2081r02.mo10051s(obj3, null, null, null, null, obj3, this.f7195j);
                }
            }
            ArrayList arrayList = new ArrayList();
            Iterator it2 = this.f7189d.iterator();
            Object objMo10049p = null;
            Object objMo10049p2 = null;
            while (it2.hasNext()) {
                C2000g c2000g = (C2000g) it2.next();
                SpecialEffectsController.Operation operationM9492a = c2000g.m9492a();
                Object objMo10045h = this.f7192g.mo10045h(c2000g.m9497f());
                if (objMo10045h != null) {
                    final ArrayList arrayList2 = new ArrayList();
                    boolean z12 = z11;
                    View view4 = operationM9492a.m9897i().f7235J;
                    Iterator it3 = it2;
                    Intrinsics.checkNotNullExpressionValue(view4, "operation.fragment.mView");
                    m9475n(arrayList2, view4);
                    if (this.f7193h != null && (operationM9492a == operation2 || operationM9492a == operation3)) {
                        if (operationM9492a == operation2) {
                            arrayList2.removeAll(CollectionsKt.toSet(this.f7194i));
                        } else {
                            arrayList2.removeAll(CollectionsKt.toSet(this.f7195j));
                        }
                    }
                    if (arrayList2.isEmpty()) {
                        this.f7192g.mo10041a(objMo10045h, view);
                    } else {
                        this.f7192g.mo10042b(objMo10045h, arrayList2);
                        this.f7192g.mo10051s(objMo10045h, objMo10045h, arrayList2, null, null, null, null);
                        if (operationM9492a.m9896h() == SpecialEffectsController.Operation.State.GONE) {
                            operationM9492a.m9906r(false);
                            ArrayList arrayList3 = new ArrayList(arrayList2);
                            arrayList3.remove(operationM9492a.m9897i().f7235J);
                            this.f7192g.mo10050r(objMo10045h, operationM9492a.m9897i().f7235J, arrayList3);
                            ViewTreeObserverOnPreDrawListenerC1710x.m7729a(viewGroup, new Runnable() { // from class: androidx.fragment.app.i
                                @Override // java.lang.Runnable
                                public final void run() {
                                    DefaultSpecialEffectsController.TransitionEffect.m9465r(arrayList2);
                                }
                            });
                        }
                    }
                    if (operationM9492a.m9896h() == SpecialEffectsController.Operation.State.VISIBLE) {
                        arrayList.addAll(arrayList2);
                        if (z12) {
                            this.f7192g.mo10052u(objMo10045h, rect);
                        }
                        if (FragmentManager.m9674T0(2)) {
                            objMo10045h.toString();
                            Iterator it4 = arrayList2.iterator();
                            while (it4.hasNext()) {
                                Object transitioningViews = it4.next();
                                Intrinsics.checkNotNullExpressionValue(transitioningViews, "transitioningViews");
                                Objects.toString((View) transitioningViews);
                            }
                        }
                    } else {
                        this.f7192g.mo10053v(objMo10045h, view2);
                        if (FragmentManager.m9674T0(2)) {
                            objMo10045h.toString();
                            Iterator it5 = arrayList2.iterator();
                            while (it5.hasNext()) {
                                Object transitioningViews2 = it5.next();
                                Intrinsics.checkNotNullExpressionValue(transitioningViews2, "transitioningViews");
                                Objects.toString((View) transitioningViews2);
                            }
                        }
                    }
                    if (c2000g.m9499h()) {
                        objMo10049p = this.f7192g.mo10049p(objMo10049p, objMo10045h, null);
                    } else {
                        objMo10049p2 = this.f7192g.mo10049p(objMo10049p2, objMo10045h, null);
                    }
                    operation3 = operation;
                    z11 = z12;
                    it2 = it3;
                } else {
                    operation3 = operation;
                }
            }
            Object objMo10048o = this.f7192g.mo10048o(objMo10049p, objMo10049p2, this.f7193h);
            if (FragmentManager.m9674T0(2)) {
                Objects.toString(objMo10048o);
            }
            return new Pair(arrayList, objMo10048o);
        }

        /* renamed from: s */
        public final Object m9477s() {
            return this.f7203r;
        }

        /* renamed from: t */
        public final SpecialEffectsController.Operation m9478t() {
            return this.f7190e;
        }

        /* renamed from: u */
        public final SpecialEffectsController.Operation m9479u() {
            return this.f7191f;
        }

        /* renamed from: v */
        public final AbstractC2081r0 m9480v() {
            return this.f7192g;
        }

        /* renamed from: w */
        public final List m9481w() {
            return this.f7189d;
        }

        /* renamed from: x */
        public final boolean m9482x() {
            List list = this.f7189d;
            if ((list instanceof Collection) && list.isEmpty()) {
                return true;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (!((C2000g) it.next()).m9492a().m9897i().f7265n) {
                    return false;
                }
            }
            return true;
        }
    }

    /* renamed from: androidx.fragment.app.DefaultSpecialEffectsController$a */
    /* loaded from: classes3.dex */
    public static final class C1994a extends SpecialEffectsController.C2043b {

        /* renamed from: d */
        public final C1995b f7204d;

        /* renamed from: androidx.fragment.app.DefaultSpecialEffectsController$a$a */
        public static final class a implements Animation.AnimationListener {

            /* renamed from: a */
            public final /* synthetic */ SpecialEffectsController.Operation f7205a;

            /* renamed from: b */
            public final /* synthetic */ ViewGroup f7206b;

            /* renamed from: c */
            public final /* synthetic */ View f7207c;

            /* renamed from: d */
            public final /* synthetic */ C1994a f7208d;

            public a(SpecialEffectsController.Operation operation, ViewGroup viewGroup, View view, C1994a c1994a) {
                this.f7205a = operation;
                this.f7206b = viewGroup;
                this.f7207c = view;
                this.f7208d = c1994a;
            }

            /* renamed from: b */
            public static final void m9486b(ViewGroup container, View view, C1994a this$0) {
                Intrinsics.checkNotNullParameter(container, "$container");
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                container.endViewTransition(view);
                this$0.m9484h().m9492a().m9894f(this$0);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                final ViewGroup viewGroup = this.f7206b;
                final View view = this.f7207c;
                final C1994a c1994a = this.f7208d;
                viewGroup.post(new Runnable() { // from class: androidx.fragment.app.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        DefaultSpecialEffectsController.C1994a.a.m9486b(viewGroup, view, c1994a);
                    }
                });
                if (FragmentManager.m9674T0(2)) {
                    Objects.toString(this.f7205a);
                }
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (FragmentManager.m9674T0(2)) {
                    Objects.toString(this.f7205a);
                }
            }
        }

        public C1994a(C1995b animationInfo) {
            Intrinsics.checkNotNullParameter(animationInfo, "animationInfo");
            this.f7204d = animationInfo;
        }

        @Override // androidx.fragment.app.SpecialEffectsController.C2043b
        /* renamed from: c */
        public void mo9471c(ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
            SpecialEffectsController.Operation operationM9492a = this.f7204d.m9492a();
            View view = operationM9492a.m9897i().f7235J;
            view.clearAnimation();
            container.endViewTransition(view);
            this.f7204d.m9492a().m9894f(this);
            if (FragmentManager.m9674T0(2)) {
                operationM9492a.toString();
            }
        }

        @Override // androidx.fragment.app.SpecialEffectsController.C2043b
        /* renamed from: d */
        public void mo9472d(ViewGroup container) throws Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(container, "container");
            if (this.f7204d.m9493b()) {
                this.f7204d.m9492a().m9894f(this);
                return;
            }
            Context context = container.getContext();
            SpecialEffectsController.Operation operationM9492a = this.f7204d.m9492a();
            View view = operationM9492a.m9897i().f7235J;
            C1995b c1995b = this.f7204d;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            AbstractC2078q.a aVarM9487c = c1995b.m9487c(context);
            if (aVarM9487c == null) {
                throw new IllegalStateException("Required value was null.");
            }
            Animation animation = aVarM9487c.f7559a;
            if (animation == null) {
                throw new IllegalStateException("Required value was null.");
            }
            if (operationM9492a.m9896h() != SpecialEffectsController.Operation.State.REMOVED) {
                view.startAnimation(animation);
                this.f7204d.m9492a().m9894f(this);
                return;
            }
            container.startViewTransition(view);
            AbstractC2078q.b bVar = new AbstractC2078q.b(animation, container, view);
            bVar.setAnimationListener(new a(operationM9492a, container, view, this));
            view.startAnimation(bVar);
            if (FragmentManager.m9674T0(2)) {
                operationM9492a.toString();
            }
        }

        /* renamed from: h */
        public final C1995b m9484h() {
            return this.f7204d;
        }
    }

    /* renamed from: androidx.fragment.app.DefaultSpecialEffectsController$b */
    /* loaded from: classes3.dex */
    public static final class C1995b extends C1999f {

        /* renamed from: b */
        public final boolean f7209b;

        /* renamed from: c */
        public boolean f7210c;

        /* renamed from: d */
        public AbstractC2078q.a f7211d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1995b(SpecialEffectsController.Operation operation, boolean z11) {
            super(operation);
            Intrinsics.checkNotNullParameter(operation, "operation");
            this.f7209b = z11;
        }

        /* renamed from: c */
        public final AbstractC2078q.a m9487c(Context context) throws Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(context, "context");
            if (this.f7210c) {
                return this.f7211d;
            }
            AbstractC2078q.a aVarM10034b = AbstractC2078q.m10034b(context, m9492a().m9897i(), m9492a().m9896h() == SpecialEffectsController.Operation.State.VISIBLE, this.f7209b);
            this.f7211d = aVarM10034b;
            this.f7210c = true;
            return aVarM10034b;
        }
    }

    /* renamed from: androidx.fragment.app.DefaultSpecialEffectsController$c */
    /* loaded from: classes3.dex */
    public static final class C1996c extends SpecialEffectsController.C2043b {

        /* renamed from: d */
        public final C1995b f7212d;

        /* renamed from: e */
        public AnimatorSet f7213e;

        /* renamed from: androidx.fragment.app.DefaultSpecialEffectsController$c$a */
        public static final class a extends AnimatorListenerAdapter {

            /* renamed from: a */
            public final /* synthetic */ ViewGroup f7214a;

            /* renamed from: b */
            public final /* synthetic */ View f7215b;

            /* renamed from: c */
            public final /* synthetic */ boolean f7216c;

            /* renamed from: d */
            public final /* synthetic */ SpecialEffectsController.Operation f7217d;

            /* renamed from: e */
            public final /* synthetic */ C1996c f7218e;

            public a(ViewGroup viewGroup, View view, boolean z11, SpecialEffectsController.Operation operation, C1996c c1996c) {
                this.f7214a = viewGroup;
                this.f7215b = view;
                this.f7216c = z11;
                this.f7217d = operation;
                this.f7218e = c1996c;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator anim) {
                Intrinsics.checkNotNullParameter(anim, "anim");
                this.f7214a.endViewTransition(this.f7215b);
                if (this.f7216c) {
                    SpecialEffectsController.Operation.State stateM9896h = this.f7217d.m9896h();
                    View viewToAnimate = this.f7215b;
                    Intrinsics.checkNotNullExpressionValue(viewToAnimate, "viewToAnimate");
                    stateM9896h.applyState(viewToAnimate, this.f7214a);
                }
                this.f7218e.m9488h().m9492a().m9894f(this.f7218e);
                if (FragmentManager.m9674T0(2)) {
                    Objects.toString(this.f7217d);
                }
            }
        }

        public C1996c(C1995b animatorInfo) {
            Intrinsics.checkNotNullParameter(animatorInfo, "animatorInfo");
            this.f7212d = animatorInfo;
        }

        @Override // androidx.fragment.app.SpecialEffectsController.C2043b
        /* renamed from: b */
        public boolean mo9470b() {
            return true;
        }

        @Override // androidx.fragment.app.SpecialEffectsController.C2043b
        /* renamed from: c */
        public void mo9471c(ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
            AnimatorSet animatorSet = this.f7213e;
            if (animatorSet == null) {
                this.f7212d.m9492a().m9894f(this);
                return;
            }
            SpecialEffectsController.Operation operationM9492a = this.f7212d.m9492a();
            if (!operationM9492a.m9902n()) {
                animatorSet.end();
            } else if (Build.VERSION.SDK_INT >= 26) {
                C1998e.f7220a.m9490a(animatorSet);
            }
            if (FragmentManager.m9674T0(2)) {
                operationM9492a.toString();
                operationM9492a.m9902n();
            }
        }

        @Override // androidx.fragment.app.SpecialEffectsController.C2043b
        /* renamed from: d */
        public void mo9472d(ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
            SpecialEffectsController.Operation operationM9492a = this.f7212d.m9492a();
            AnimatorSet animatorSet = this.f7213e;
            if (animatorSet == null) {
                this.f7212d.m9492a().m9894f(this);
                return;
            }
            animatorSet.start();
            if (FragmentManager.m9674T0(2)) {
                Objects.toString(operationM9492a);
            }
        }

        @Override // androidx.fragment.app.SpecialEffectsController.C2043b
        /* renamed from: e */
        public void mo9473e(BackEventCompat backEvent, ViewGroup container) {
            Intrinsics.checkNotNullParameter(backEvent, "backEvent");
            Intrinsics.checkNotNullParameter(container, "container");
            SpecialEffectsController.Operation operationM9492a = this.f7212d.m9492a();
            AnimatorSet animatorSet = this.f7213e;
            if (animatorSet == null) {
                this.f7212d.m9492a().m9894f(this);
                return;
            }
            if (Build.VERSION.SDK_INT < 34 || !operationM9492a.m9897i().f7265n) {
                return;
            }
            if (FragmentManager.m9674T0(2)) {
                operationM9492a.toString();
            }
            long jM9489a = C1997d.f7219a.m9489a(animatorSet);
            long jM1120a = (long) (backEvent.m1120a() * jM9489a);
            if (jM1120a == 0) {
                jM1120a = 1;
            }
            if (jM1120a == jM9489a) {
                jM1120a = jM9489a - 1;
            }
            if (FragmentManager.m9674T0(2)) {
                animatorSet.toString();
                operationM9492a.toString();
            }
            C1998e.f7220a.m9491b(animatorSet, jM1120a);
        }

        @Override // androidx.fragment.app.SpecialEffectsController.C2043b
        /* renamed from: f */
        public void mo9474f(ViewGroup container) throws Resources.NotFoundException {
            C1996c c1996c;
            Intrinsics.checkNotNullParameter(container, "container");
            if (this.f7212d.m9493b()) {
                return;
            }
            Context context = container.getContext();
            C1995b c1995b = this.f7212d;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            AbstractC2078q.a aVarM9487c = c1995b.m9487c(context);
            this.f7213e = aVarM9487c != null ? aVarM9487c.f7560b : null;
            SpecialEffectsController.Operation operationM9492a = this.f7212d.m9492a();
            Fragment fragmentM9897i = operationM9492a.m9897i();
            boolean z11 = operationM9492a.m9896h() == SpecialEffectsController.Operation.State.GONE;
            View view = fragmentM9897i.f7235J;
            container.startViewTransition(view);
            AnimatorSet animatorSet = this.f7213e;
            if (animatorSet != null) {
                c1996c = this;
                animatorSet.addListener(new a(container, view, z11, operationM9492a, c1996c));
            } else {
                c1996c = this;
            }
            AnimatorSet animatorSet2 = c1996c.f7213e;
            if (animatorSet2 != null) {
                animatorSet2.setTarget(view);
            }
        }

        /* renamed from: h */
        public final C1995b m9488h() {
            return this.f7212d;
        }
    }

    /* renamed from: androidx.fragment.app.DefaultSpecialEffectsController$d */
    /* loaded from: classes3.dex */
    public static final class C1997d {

        /* renamed from: a */
        public static final C1997d f7219a = new C1997d();

        /* renamed from: a */
        public final long m9489a(AnimatorSet animatorSet) {
            Intrinsics.checkNotNullParameter(animatorSet, "animatorSet");
            return animatorSet.getTotalDuration();
        }
    }

    /* renamed from: androidx.fragment.app.DefaultSpecialEffectsController$e */
    /* loaded from: classes3.dex */
    public static final class C1998e {

        /* renamed from: a */
        public static final C1998e f7220a = new C1998e();

        /* renamed from: a */
        public final void m9490a(AnimatorSet animatorSet) {
            Intrinsics.checkNotNullParameter(animatorSet, "animatorSet");
            animatorSet.reverse();
        }

        /* renamed from: b */
        public final void m9491b(AnimatorSet animatorSet, long j11) {
            Intrinsics.checkNotNullParameter(animatorSet, "animatorSet");
            animatorSet.setCurrentPlayTime(j11);
        }
    }

    /* renamed from: androidx.fragment.app.DefaultSpecialEffectsController$f */
    /* loaded from: classes3.dex */
    public static class C1999f {

        /* renamed from: a */
        public final SpecialEffectsController.Operation f7221a;

        public C1999f(SpecialEffectsController.Operation operation) {
            Intrinsics.checkNotNullParameter(operation, "operation");
            this.f7221a = operation;
        }

        /* renamed from: a */
        public final SpecialEffectsController.Operation m9492a() {
            return this.f7221a;
        }

        /* renamed from: b */
        public final boolean m9493b() {
            View view = this.f7221a.m9897i().f7235J;
            SpecialEffectsController.Operation.State stateM9907a = view != null ? SpecialEffectsController.Operation.State.INSTANCE.m9907a(view) : null;
            SpecialEffectsController.Operation.State stateM9896h = this.f7221a.m9896h();
            if (stateM9907a == stateM9896h) {
                return true;
            }
            SpecialEffectsController.Operation.State state = SpecialEffectsController.Operation.State.VISIBLE;
            return (stateM9907a == state || stateM9896h == state) ? false : true;
        }
    }

    /* renamed from: androidx.fragment.app.DefaultSpecialEffectsController$g */
    /* loaded from: classes3.dex */
    public static final class C2000g extends C1999f {

        /* renamed from: b */
        public final Object f7222b;

        /* renamed from: c */
        public final boolean f7223c;

        /* renamed from: d */
        public final Object f7224d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2000g(SpecialEffectsController.Operation operation, boolean z11, boolean z12) {
            Object objM9526I2;
            super(operation);
            Intrinsics.checkNotNullParameter(operation, "operation");
            SpecialEffectsController.Operation.State stateM9896h = operation.m9896h();
            SpecialEffectsController.Operation.State state = SpecialEffectsController.Operation.State.VISIBLE;
            if (stateM9896h == state) {
                Fragment fragmentM9897i = operation.m9897i();
                objM9526I2 = z11 ? fragmentM9897i.m9517F2() : fragmentM9897i.m9600l2();
            } else {
                Fragment fragmentM9897i2 = operation.m9897i();
                objM9526I2 = z11 ? fragmentM9897i2.m9526I2() : fragmentM9897i2.m9609o2();
            }
            this.f7222b = objM9526I2;
            this.f7223c = operation.m9896h() == state ? z11 ? operation.m9897i().m9582f2() : operation.m9897i().m9579e2() : true;
            this.f7224d = z12 ? z11 ? operation.m9897i().m9532K2() : operation.m9897i().m9529J2() : null;
        }

        /* renamed from: c */
        public final AbstractC2081r0 m9494c() {
            AbstractC2081r0 abstractC2081r0M9495d = m9495d(this.f7222b);
            AbstractC2081r0 abstractC2081r0M9495d2 = m9495d(this.f7224d);
            if (abstractC2081r0M9495d == null || abstractC2081r0M9495d2 == null || abstractC2081r0M9495d == abstractC2081r0M9495d2) {
                return abstractC2081r0M9495d == null ? abstractC2081r0M9495d2 : abstractC2081r0M9495d;
            }
            throw new IllegalArgumentException(("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + m9492a().m9897i() + " returned Transition " + this.f7222b + " which uses a different Transition  type than its shared element transition " + this.f7224d).toString());
        }

        /* renamed from: d */
        public final AbstractC2081r0 m9495d(Object obj) {
            if (obj == null) {
                return null;
            }
            AbstractC2081r0 abstractC2081r0 = C2077p0.f7557b;
            if (abstractC2081r0 != null && abstractC2081r0.mo10044g(obj)) {
                return abstractC2081r0;
            }
            AbstractC2081r0 abstractC2081r02 = C2077p0.f7558c;
            if (abstractC2081r02 != null && abstractC2081r02.mo10044g(obj)) {
                return abstractC2081r02;
            }
            throw new IllegalArgumentException("Transition " + obj + " for fragment " + m9492a().m9897i() + " is not a valid framework Transition or AndroidX Transition");
        }

        /* renamed from: e */
        public final Object m9496e() {
            return this.f7224d;
        }

        /* renamed from: f */
        public final Object m9497f() {
            return this.f7222b;
        }

        /* renamed from: g */
        public final boolean m9498g() {
            return this.f7224d != null;
        }

        /* renamed from: h */
        public final boolean m9499h() {
            return this.f7223c;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultSpecialEffectsController(ViewGroup container) {
        super(container);
        Intrinsics.checkNotNullParameter(container, "container");
    }

    /* renamed from: E */
    public static final void m9449E(DefaultSpecialEffectsController this$0, SpecialEffectsController.Operation operation) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(operation, "$operation");
        this$0.m9870c(operation);
    }

    /* renamed from: D */
    public final void m9450D(List list) throws Resources.NotFoundException {
        ArrayList<C1995b> arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CollectionsKt.addAll(arrayList2, ((C1995b) it.next()).m9492a().m9895g());
        }
        boolean zIsEmpty = arrayList2.isEmpty();
        Iterator it2 = list.iterator();
        boolean z11 = false;
        while (it2.hasNext()) {
            C1995b c1995b = (C1995b) it2.next();
            Context context = m9884t().getContext();
            SpecialEffectsController.Operation operationM9492a = c1995b.m9492a();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            AbstractC2078q.a aVarM9487c = c1995b.m9487c(context);
            if (aVarM9487c != null) {
                if (aVarM9487c.f7560b == null) {
                    arrayList.add(c1995b);
                } else {
                    Fragment fragmentM9897i = operationM9492a.m9897i();
                    if (operationM9492a.m9895g().isEmpty()) {
                        if (operationM9492a.m9896h() == SpecialEffectsController.Operation.State.GONE) {
                            operationM9492a.m9906r(false);
                        }
                        operationM9492a.m9890b(new C1996c(c1995b));
                        z11 = true;
                    } else if (FragmentManager.m9674T0(2)) {
                        Objects.toString(fragmentM9897i);
                    }
                }
            }
        }
        for (C1995b c1995b2 : arrayList) {
            SpecialEffectsController.Operation operationM9492a2 = c1995b2.m9492a();
            Fragment fragmentM9897i2 = operationM9492a2.m9897i();
            if (zIsEmpty) {
                if (!z11) {
                    operationM9492a2.m9890b(new C1994a(c1995b2));
                } else if (FragmentManager.m9674T0(2)) {
                    Objects.toString(fragmentM9897i2);
                }
            } else if (FragmentManager.m9674T0(2)) {
                Objects.toString(fragmentM9897i2);
            }
        }
    }

    /* renamed from: F */
    public final void m9451F(List list, boolean z11, SpecialEffectsController.Operation operation, SpecialEffectsController.Operation operation2) {
        Object objMo10039B;
        Pair pairM57998to;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!((C2000g) obj).m9493b()) {
                arrayList.add(obj);
            }
        }
        ArrayList<C2000g> arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (((C2000g) obj2).m9494c() != null) {
                arrayList2.add(obj2);
            }
        }
        AbstractC2081r0 abstractC2081r0 = null;
        for (C2000g c2000g : arrayList2) {
            AbstractC2081r0 abstractC2081r0M9494c = c2000g.m9494c();
            if (abstractC2081r0 != null && abstractC2081r0M9494c != abstractC2081r0) {
                throw new IllegalArgumentException(("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + c2000g.m9492a().m9897i() + " returned Transition " + c2000g.m9497f() + " which uses a different Transition type than other Fragments.").toString());
            }
            abstractC2081r0 = abstractC2081r0M9494c;
        }
        if (abstractC2081r0 == null) {
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        C1377a c1377a = new C1377a();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        C1377a c1377a2 = new C1377a();
        C1377a c1377a3 = new C1377a();
        ArrayList arrayListM9537M2 = arrayList5;
        ArrayList arrayListM9534L2 = arrayList6;
        loop3: while (true) {
            objMo10039B = null;
            for (C2000g c2000g2 : arrayList2) {
                if (c2000g2.m9498g() && operation != null && operation2 != null) {
                    objMo10039B = abstractC2081r0.mo10039B(abstractC2081r0.mo10045h(c2000g2.m9496e()));
                    arrayListM9534L2 = operation2.m9897i().m9534L2();
                    Intrinsics.checkNotNullExpressionValue(arrayListM9534L2, "lastIn.fragment.sharedElementSourceNames");
                    ArrayList arrayListM9534L22 = operation.m9897i().m9534L2();
                    Intrinsics.checkNotNullExpressionValue(arrayListM9534L22, "firstOut.fragment.sharedElementSourceNames");
                    ArrayList arrayListM9537M22 = operation.m9897i().m9537M2();
                    Intrinsics.checkNotNullExpressionValue(arrayListM9537M22, "firstOut.fragment.sharedElementTargetNames");
                    int size = arrayListM9537M22.size();
                    int i11 = 0;
                    while (i11 < size) {
                        int iIndexOf = arrayListM9534L2.indexOf(arrayListM9537M22.get(i11));
                        ArrayList arrayList7 = arrayListM9537M22;
                        if (iIndexOf != -1) {
                            arrayListM9534L2.set(iIndexOf, arrayListM9534L22.get(i11));
                        }
                        i11++;
                        arrayListM9537M22 = arrayList7;
                    }
                    arrayListM9537M2 = operation2.m9897i().m9537M2();
                    Intrinsics.checkNotNullExpressionValue(arrayListM9537M2, "lastIn.fragment.sharedElementTargetNames");
                    if (z11) {
                        operation.m9897i().m9603m2();
                        operation2.m9897i().m9611p2();
                        pairM57998to = TuplesKt.m57998to(null, null);
                    } else {
                        operation.m9897i().m9611p2();
                        operation2.m9897i().m9603m2();
                        pairM57998to = TuplesKt.m57998to(null, null);
                    }
                    AbstractC0272a.m854a(pairM57998to.component1());
                    AbstractC0272a.m854a(pairM57998to.component2());
                    int i12 = 0;
                    for (int size2 = arrayListM9534L2.size(); i12 < size2; size2 = size2) {
                        Object obj3 = arrayListM9534L2.get(i12);
                        Intrinsics.checkNotNullExpressionValue(obj3, "exitingNames[i]");
                        Object obj4 = arrayListM9537M2.get(i12);
                        Intrinsics.checkNotNullExpressionValue(obj4, "enteringNames[i]");
                        c1377a.put((String) obj3, (String) obj4);
                        i12++;
                    }
                    if (FragmentManager.m9674T0(2)) {
                        Iterator it = arrayListM9537M2.iterator();
                        while (it.hasNext()) {
                        }
                        Iterator it2 = arrayListM9534L2.iterator();
                        while (it2.hasNext()) {
                        }
                    }
                    View view = operation.m9897i().f7235J;
                    Intrinsics.checkNotNullExpressionValue(view, "firstOut.fragment.mView");
                    m9452G(c1377a2, view);
                    c1377a2.m5470n(arrayListM9534L2);
                    c1377a.m5470n(c1377a2.keySet());
                    View view2 = operation2.m9897i().f7235J;
                    Intrinsics.checkNotNullExpressionValue(view2, "lastIn.fragment.mView");
                    m9452G(c1377a3, view2);
                    c1377a3.m5470n(arrayListM9537M2);
                    c1377a3.m5470n(c1377a.values());
                    C2077p0.m10030c(c1377a, c1377a3);
                    Collection collectionKeySet = c1377a.keySet();
                    Intrinsics.checkNotNullExpressionValue(collectionKeySet, "sharedElementNameMapping.keys");
                    m9453H(c1377a2, collectionKeySet);
                    Collection collectionValues = c1377a.values();
                    Intrinsics.checkNotNullExpressionValue(collectionValues, "sharedElementNameMapping.values");
                    m9453H(c1377a3, collectionValues);
                    if (c1377a.isEmpty()) {
                        break;
                    }
                }
            }
            Objects.toString(objMo10039B);
            operation.toString();
            operation2.toString();
            arrayList3.clear();
            arrayList4.clear();
        }
        if (objMo10039B == null) {
            if (arrayList2.isEmpty()) {
                return;
            }
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                if (((C2000g) it3.next()).m9497f() == null) {
                }
            }
            return;
        }
        TransitionEffect transitionEffect = new TransitionEffect(arrayList2, operation, operation2, abstractC2081r0, objMo10039B, arrayList3, arrayList4, c1377a, arrayListM9537M2, arrayListM9534L2, c1377a2, c1377a3, z11);
        Iterator it4 = arrayList2.iterator();
        while (it4.hasNext()) {
            ((C2000g) it4.next()).m9492a().m9890b(transitionEffect);
        }
    }

    /* renamed from: G */
    public final void m9452G(Map map, View view) {
        String strM7229R = ViewCompat.m7229R(view);
        if (strM7229R != null) {
            map.put(strM7229R, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View child = viewGroup.getChildAt(i11);
                if (child.getVisibility() == 0) {
                    Intrinsics.checkNotNullExpressionValue(child, "child");
                    m9452G(map, child);
                }
            }
        }
    }

    /* renamed from: H */
    public final void m9453H(C1377a c1377a, final Collection collection) {
        Set entries = c1377a.entrySet();
        Intrinsics.checkNotNullExpressionValue(entries, "entries");
        CollectionsKt.retainAll(entries, new Function1<Map.Entry<String, View>, Boolean>() { // from class: androidx.fragment.app.DefaultSpecialEffectsController$retainMatchingViews$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull Map.Entry<String, View> entry) {
                Intrinsics.checkNotNullParameter(entry, "entry");
                return Boolean.valueOf(CollectionsKt.contains(collection, ViewCompat.m7229R(entry.getValue())));
            }
        });
    }

    /* renamed from: I */
    public final void m9454I(List list) {
        Fragment fragmentM9897i = ((SpecialEffectsController.Operation) CollectionsKt.last(list)).m9897i();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            SpecialEffectsController.Operation operation = (SpecialEffectsController.Operation) it.next();
            operation.m9897i().f7238M.f7300c = fragmentM9897i.f7238M.f7300c;
            operation.m9897i().f7238M.f7301d = fragmentM9897i.f7238M.f7301d;
            operation.m9897i().f7238M.f7302e = fragmentM9897i.f7238M.f7302e;
            operation.m9897i().f7238M.f7303f = fragmentM9897i.f7238M.f7303f;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00a4  */
    @Override // androidx.fragment.app.SpecialEffectsController
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo9455d(java.util.List r9, boolean r10) throws android.content.res.Resources.NotFoundException {
        /*
            r8 = this;
            java.lang.String r0 = "operations"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r0 = r9
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        Lc:
            boolean r1 = r0.hasNext()
            r2 = 0
            java.lang.String r3 = "operation.fragment.mView"
            if (r1 == 0) goto L36
            java.lang.Object r1 = r0.next()
            r4 = r1
            androidx.fragment.app.SpecialEffectsController$Operation r4 = (androidx.fragment.app.SpecialEffectsController.Operation) r4
            androidx.fragment.app.SpecialEffectsController$Operation$State$a r5 = androidx.fragment.app.SpecialEffectsController.Operation.State.INSTANCE
            androidx.fragment.app.Fragment r6 = r4.m9897i()
            android.view.View r6 = r6.f7235J
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r3)
            androidx.fragment.app.SpecialEffectsController$Operation$State r5 = r5.m9907a(r6)
            androidx.fragment.app.SpecialEffectsController$Operation$State r6 = androidx.fragment.app.SpecialEffectsController.Operation.State.VISIBLE
            if (r5 != r6) goto Lc
            androidx.fragment.app.SpecialEffectsController$Operation$State r4 = r4.m9896h()
            if (r4 == r6) goto Lc
            goto L37
        L36:
            r1 = r2
        L37:
            androidx.fragment.app.SpecialEffectsController$Operation r1 = (androidx.fragment.app.SpecialEffectsController.Operation) r1
            int r0 = r9.size()
            java.util.ListIterator r0 = r9.listIterator(r0)
        L41:
            boolean r4 = r0.hasPrevious()
            if (r4 == 0) goto L68
            java.lang.Object r4 = r0.previous()
            r5 = r4
            androidx.fragment.app.SpecialEffectsController$Operation r5 = (androidx.fragment.app.SpecialEffectsController.Operation) r5
            androidx.fragment.app.SpecialEffectsController$Operation$State$a r6 = androidx.fragment.app.SpecialEffectsController.Operation.State.INSTANCE
            androidx.fragment.app.Fragment r7 = r5.m9897i()
            android.view.View r7 = r7.f7235J
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r3)
            androidx.fragment.app.SpecialEffectsController$Operation$State r6 = r6.m9907a(r7)
            androidx.fragment.app.SpecialEffectsController$Operation$State r7 = androidx.fragment.app.SpecialEffectsController.Operation.State.VISIBLE
            if (r6 == r7) goto L41
            androidx.fragment.app.SpecialEffectsController$Operation$State r5 = r5.m9896h()
            if (r5 != r7) goto L41
            r2 = r4
        L68:
            androidx.fragment.app.SpecialEffectsController$Operation r2 = (androidx.fragment.app.SpecialEffectsController.Operation) r2
            r0 = 2
            boolean r0 = androidx.fragment.app.FragmentManager.m9674T0(r0)
            if (r0 == 0) goto L77
            p315j$.util.Objects.toString(r1)
            p315j$.util.Objects.toString(r2)
        L77:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r8.m9454I(r9)
            java.util.Iterator r9 = r9.iterator()
        L88:
            boolean r4 = r9.hasNext()
            if (r4 == 0) goto Lb8
            java.lang.Object r4 = r9.next()
            androidx.fragment.app.SpecialEffectsController$Operation r4 = (androidx.fragment.app.SpecialEffectsController.Operation) r4
            androidx.fragment.app.DefaultSpecialEffectsController$b r5 = new androidx.fragment.app.DefaultSpecialEffectsController$b
            r5.<init>(r4, r10)
            r0.add(r5)
            androidx.fragment.app.DefaultSpecialEffectsController$g r5 = new androidx.fragment.app.DefaultSpecialEffectsController$g
            r6 = 0
            r7 = 1
            if (r10 == 0) goto La6
            if (r4 != r1) goto La9
        La4:
            r6 = 1
            goto La9
        La6:
            if (r4 != r2) goto La9
            goto La4
        La9:
            r5.<init>(r4, r10, r6)
            r3.add(r5)
            androidx.fragment.app.b r5 = new androidx.fragment.app.b
            r5.<init>()
            r4.m9889a(r5)
            goto L88
        Lb8:
            r8.m9451F(r3, r10, r1, r2)
            r8.m9450D(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.DefaultSpecialEffectsController.mo9455d(java.util.List, boolean):void");
    }
}
