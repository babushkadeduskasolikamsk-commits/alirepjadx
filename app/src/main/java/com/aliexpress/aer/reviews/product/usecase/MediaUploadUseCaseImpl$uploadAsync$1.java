package com.aliexpress.aer.reviews.product.usecase;

import com.aliexpress.aer.reviews.product.usecase.InterfaceC7356a;
import com.aliexpress.aer.reviews.product.viewmodel.model.Photo;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.flow.InterfaceC18294d;
import kotlinx.coroutines.flow.InterfaceC18297e;
import p222fn.AbstractC14516e;
import p764y.C23082f;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.reviews.product.usecase.MediaUploadUseCaseImpl$uploadAsync$1", m58029f = "MediaUploadUseCaseImpl.kt", m58030i = {}, m58031l = {54}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
@SourceDebugExtension({"SMAP\nMediaUploadUseCaseImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaUploadUseCaseImpl.kt\ncom/aliexpress/aer/reviews/product/usecase/MediaUploadUseCaseImpl$uploadAsync$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,66:1\n49#2:67\n51#2:71\n49#2:72\n51#2:76\n46#3:68\n51#3:70\n46#3:73\n51#3:75\n105#4:69\n105#4:74\n*S KotlinDebug\n*F\n+ 1 MediaUploadUseCaseImpl.kt\ncom/aliexpress/aer/reviews/product/usecase/MediaUploadUseCaseImpl$uploadAsync$1\n*L\n52#1:67\n52#1:71\n53#1:72\n53#1:76\n52#1:68\n52#1:70\n53#1:73\n53#1:75\n52#1:69\n53#1:74\n*E\n"})
/* loaded from: classes4.dex */
public final class MediaUploadUseCaseImpl$uploadAsync$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Photo $photo;
    int label;
    final /* synthetic */ MediaUploadUseCaseImpl this$0;

    /* renamed from: com.aliexpress.aer.reviews.product.usecase.MediaUploadUseCaseImpl$uploadAsync$1$a */
    public static final class C7355a implements InterfaceC18297e {

        /* renamed from: a */
        public final /* synthetic */ MediaUploadUseCaseImpl f22941a;

        public C7355a(MediaUploadUseCaseImpl mediaUploadUseCaseImpl) {
            this.f22941a = mediaUploadUseCaseImpl;
        }

        @Override // kotlinx.coroutines.flow.InterfaceC18297e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(InterfaceC7356a.g.d dVar, Continuation continuation) {
            this.f22941a.m27889f().invoke(dVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaUploadUseCaseImpl$uploadAsync$1(MediaUploadUseCaseImpl mediaUploadUseCaseImpl, Photo photo, Continuation<? super MediaUploadUseCaseImpl$uploadAsync$1> continuation) {
        super(2, continuation);
        this.this$0 = mediaUploadUseCaseImpl;
        this.$photo = photo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MediaUploadUseCaseImpl$uploadAsync$1(this.this$0, this.$photo, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            final InterfaceC18294d interfaceC18294dMo27568a = this.this$0.f22927c.mo27568a(AbstractC14516e.m51077b(this.$photo));
            final MediaUploadUseCaseImpl mediaUploadUseCaseImpl = this.this$0;
            final Photo photo = this.$photo;
            final InterfaceC18294d interfaceC18294d = new InterfaceC18294d() { // from class: com.aliexpress.aer.reviews.product.usecase.MediaUploadUseCaseImpl$uploadAsync$1$invokeSuspend$$inlined$map$1

                /* renamed from: com.aliexpress.aer.reviews.product.usecase.MediaUploadUseCaseImpl$uploadAsync$1$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                public static final class AnonymousClass2 implements InterfaceC18297e {

                    /* renamed from: a */
                    public final /* synthetic */ InterfaceC18297e f22932a;

                    /* renamed from: b */
                    public final /* synthetic */ MediaUploadUseCaseImpl f22933b;

                    /* renamed from: c */
                    public final /* synthetic */ Photo f22934c;

                    @Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
                    @DebugMetadata(m58028c = "com.aliexpress.aer.reviews.product.usecase.MediaUploadUseCaseImpl$uploadAsync$1$invokeSuspend$$inlined$map$1$2", m58029f = "MediaUploadUseCaseImpl.kt", m58030i = {}, m58031l = {C23082f.MEDIUM_LIMITED_APP_NUM}, m58032m = "emit", m58033n = {}, m58034s = {})
                    /* renamed from: com.aliexpress.aer.reviews.product.usecase.MediaUploadUseCaseImpl$uploadAsync$1$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends ContinuationImpl {
                        Object L$0;
                        int label;
                        /* synthetic */ Object result;

                        public AnonymousClass1(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            this.result = obj;
                            this.label |= Integer.MIN_VALUE;
                            return AnonymousClass2.this.emit(null, this);
                        }
                    }

                    public AnonymousClass2(InterfaceC18297e interfaceC18297e, MediaUploadUseCaseImpl mediaUploadUseCaseImpl, Photo photo) {
                        this.f22932a = interfaceC18297e;
                        this.f22933b = mediaUploadUseCaseImpl;
                        this.f22934c = photo;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                    @Override // kotlinx.coroutines.flow.InterfaceC18297e
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                    */
                    public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                        /*
                            r5 = this;
                            boolean r0 = r7 instanceof com.aliexpress.aer.reviews.product.usecase.C7352xc7898c9a.AnonymousClass2.AnonymousClass1
                            if (r0 == 0) goto L13
                            r0 = r7
                            com.aliexpress.aer.reviews.product.usecase.MediaUploadUseCaseImpl$uploadAsync$1$invokeSuspend$$inlined$map$1$2$1 r0 = (com.aliexpress.aer.reviews.product.usecase.C7352xc7898c9a.AnonymousClass2.AnonymousClass1) r0
                            int r1 = r0.label
                            r2 = -2147483648(0xffffffff80000000, float:-0.0)
                            r3 = r1 & r2
                            if (r3 == 0) goto L13
                            int r1 = r1 - r2
                            r0.label = r1
                            goto L18
                        L13:
                            com.aliexpress.aer.reviews.product.usecase.MediaUploadUseCaseImpl$uploadAsync$1$invokeSuspend$$inlined$map$1$2$1 r0 = new com.aliexpress.aer.reviews.product.usecase.MediaUploadUseCaseImpl$uploadAsync$1$invokeSuspend$$inlined$map$1$2$1
                            r0.<init>(r7)
                        L18:
                            java.lang.Object r7 = r0.result
                            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                            int r2 = r0.label
                            r3 = 1
                            if (r2 == 0) goto L31
                            if (r2 != r3) goto L29
                            kotlin.ResultKt.throwOnFailure(r7)
                            goto L49
                        L29:
                            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                            r6.<init>(r7)
                            throw r6
                        L31:
                            kotlin.ResultKt.throwOnFailure(r7)
                            kotlinx.coroutines.flow.e r7 = r5.f22932a
                            xm.a r6 = (p750xm.AbstractC23018a) r6
                            com.aliexpress.aer.reviews.product.usecase.MediaUploadUseCaseImpl r2 = r5.f22933b
                            com.aliexpress.aer.reviews.product.viewmodel.model.Photo r4 = r5.f22934c
                            com.aliexpress.aer.reviews.product.viewmodel.model.Photo r6 = com.aliexpress.aer.reviews.product.usecase.MediaUploadUseCaseImpl.m27885d(r2, r6, r4)
                            r0.label = r3
                            java.lang.Object r6 = r7.emit(r6, r0)
                            if (r6 != r1) goto L49
                            return r1
                        L49:
                            kotlin.Unit r6 = kotlin.Unit.INSTANCE
                            return r6
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.reviews.product.usecase.C7352xc7898c9a.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                    }
                }

                @Override // kotlinx.coroutines.flow.InterfaceC18294d
                /* renamed from: a */
                public Object mo7947a(InterfaceC18297e interfaceC18297e, Continuation continuation) {
                    Object objMo7947a = interfaceC18294dMo27568a.mo7947a(new AnonymousClass2(interfaceC18297e, mediaUploadUseCaseImpl, photo), continuation);
                    return objMo7947a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo7947a : Unit.INSTANCE;
                }
            };
            InterfaceC18294d interfaceC18294d2 = new InterfaceC18294d() { // from class: com.aliexpress.aer.reviews.product.usecase.MediaUploadUseCaseImpl$uploadAsync$1$invokeSuspend$$inlined$map$2

                /* renamed from: com.aliexpress.aer.reviews.product.usecase.MediaUploadUseCaseImpl$uploadAsync$1$invokeSuspend$$inlined$map$2$2, reason: invalid class name */
                public static final class AnonymousClass2 implements InterfaceC18297e {

                    /* renamed from: a */
                    public final /* synthetic */ InterfaceC18297e f22936a;

                    @Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
                    @DebugMetadata(m58028c = "com.aliexpress.aer.reviews.product.usecase.MediaUploadUseCaseImpl$uploadAsync$1$invokeSuspend$$inlined$map$2$2", m58029f = "MediaUploadUseCaseImpl.kt", m58030i = {}, m58031l = {C23082f.MEDIUM_LIMITED_APP_NUM}, m58032m = "emit", m58033n = {}, m58034s = {})
                    /* renamed from: com.aliexpress.aer.reviews.product.usecase.MediaUploadUseCaseImpl$uploadAsync$1$invokeSuspend$$inlined$map$2$2$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends ContinuationImpl {
                        Object L$0;
                        int label;
                        /* synthetic */ Object result;

                        public AnonymousClass1(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            this.result = obj;
                            this.label |= Integer.MIN_VALUE;
                            return AnonymousClass2.this.emit(null, this);
                        }
                    }

                    public AnonymousClass2(InterfaceC18297e interfaceC18297e) {
                        this.f22936a = interfaceC18297e;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                    @Override // kotlinx.coroutines.flow.InterfaceC18297e
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                    */
                    public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                        /*
                            r4 = this;
                            boolean r0 = r6 instanceof com.aliexpress.aer.reviews.product.usecase.C7353xc7898c9b.AnonymousClass2.AnonymousClass1
                            if (r0 == 0) goto L13
                            r0 = r6
                            com.aliexpress.aer.reviews.product.usecase.MediaUploadUseCaseImpl$uploadAsync$1$invokeSuspend$$inlined$map$2$2$1 r0 = (com.aliexpress.aer.reviews.product.usecase.C7353xc7898c9b.AnonymousClass2.AnonymousClass1) r0
                            int r1 = r0.label
                            r2 = -2147483648(0xffffffff80000000, float:-0.0)
                            r3 = r1 & r2
                            if (r3 == 0) goto L13
                            int r1 = r1 - r2
                            r0.label = r1
                            goto L18
                        L13:
                            com.aliexpress.aer.reviews.product.usecase.MediaUploadUseCaseImpl$uploadAsync$1$invokeSuspend$$inlined$map$2$2$1 r0 = new com.aliexpress.aer.reviews.product.usecase.MediaUploadUseCaseImpl$uploadAsync$1$invokeSuspend$$inlined$map$2$2$1
                            r0.<init>(r6)
                        L18:
                            java.lang.Object r6 = r0.result
                            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                            int r2 = r0.label
                            r3 = 1
                            if (r2 == 0) goto L31
                            if (r2 != r3) goto L29
                            kotlin.ResultKt.throwOnFailure(r6)
                            goto L46
                        L29:
                            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                            r5.<init>(r6)
                            throw r5
                        L31:
                            kotlin.ResultKt.throwOnFailure(r6)
                            kotlinx.coroutines.flow.e r6 = r4.f22936a
                            com.aliexpress.aer.reviews.product.viewmodel.model.Photo r5 = (com.aliexpress.aer.reviews.product.viewmodel.model.Photo) r5
                            com.aliexpress.aer.reviews.product.usecase.a$g$d r2 = new com.aliexpress.aer.reviews.product.usecase.a$g$d
                            r2.<init>(r5)
                            r0.label = r3
                            java.lang.Object r5 = r6.emit(r2, r0)
                            if (r5 != r1) goto L46
                            return r1
                        L46:
                            kotlin.Unit r5 = kotlin.Unit.INSTANCE
                            return r5
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.reviews.product.usecase.C7353xc7898c9b.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                    }
                }

                @Override // kotlinx.coroutines.flow.InterfaceC18294d
                /* renamed from: a */
                public Object mo7947a(InterfaceC18297e interfaceC18297e, Continuation continuation) {
                    Object objMo7947a = interfaceC18294d.mo7947a(new AnonymousClass2(interfaceC18297e), continuation);
                    return objMo7947a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo7947a : Unit.INSTANCE;
                }
            };
            C7355a c7355a = new C7355a(this.this$0);
            this.label = 1;
            if (interfaceC18294d2.mo7947a(c7355a, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((MediaUploadUseCaseImpl$uploadAsync$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
