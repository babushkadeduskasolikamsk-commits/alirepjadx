package ru.aliexpress.mixer.experimental.viewModel;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.InterfaceC18448n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.aliexpress.mixer.data.MixerRequestMeta;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {1, 9, 0})
@DebugMetadata(m58028c = "ru.aliexpress.mixer.experimental.viewModel.NewMixerViewModel$reloadTemplate$4", m58029f = "NewMixerViewModel.kt", m58030i = {0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2}, m58031l = {372, 385, 390, 430}, m58032m = "invokeSuspend", m58033n = {"this_$iv", "preRenderTimesMillis", "layoutDownloaded", "this_$iv", "preRenderTimesMillis", "layoutDownloaded", "response", "templateLoadingSuccess", "needMoveTemplateLoadingCallbackAboveRendering", "this_$iv", "preRenderTimesMillis", "layoutDownloaded", "response", "templateLoadingSuccess", "needMoveTemplateLoadingCallbackAboveRendering"}, m58034s = {"L$0", "L$6", "L$7", "L$0", "L$5", "L$6", "L$7", "L$8", "Z$2", "L$0", "L$5", "L$6", "L$7", "L$8", "Z$1"})
@SourceDebugExtension({"SMAP\nNewMixerViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NewMixerViewModel.kt\nru/aliexpress/mixer/experimental/viewModel/NewMixerViewModel$reloadTemplate$4\n+ 2 NewMixerViewModel.kt\nru/aliexpress/mixer/experimental/viewModel/NewMixerViewModel\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 NewMixerViewModel.kt\nru/aliexpress/mixer/experimental/viewModel/NewMixerViewModel$withTrackRender$1\n*L\n1#1,847:1\n830#2,3:848\n459#2,8:851\n467#2,3:863\n480#2:866\n481#2:868\n471#2,3:869\n474#2,9:874\n834#2,3:883\n1855#3,2:859\n1855#3,2:861\n1855#3,2:872\n463#4:867\n*S KotlinDebug\n*F\n+ 1 NewMixerViewModel.kt\nru/aliexpress/mixer/experimental/viewModel/NewMixerViewModel$reloadTemplate$4\n*L\n366#1:848,3\n369#1:851,8\n369#1:863,3\n369#1:866\n369#1:868\n369#1:869,3\n369#1:874,9\n366#1:883,3\n377#1:859,2\n400#1:861,2\n419#1:872,2\n369#1:867\n*E\n"})
/* loaded from: classes3.dex */
public final class NewMixerViewModel$reloadTemplate$4 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isPullToRefresh;
    final /* synthetic */ Function0<Unit> $onPullToRefreshAnimationFinish;
    final /* synthetic */ Function1<Exception, Unit> $onReloadingError;
    final /* synthetic */ Function0<Unit> $onReloadingSuccess;
    final /* synthetic */ boolean $recreateControllers;
    final /* synthetic */ MixerRequestMeta $requestMeta;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    boolean Z$0;
    boolean Z$1;
    boolean Z$2;
    int label;
    final /* synthetic */ NewMixerViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public NewMixerViewModel$reloadTemplate$4(NewMixerViewModel newMixerViewModel, MixerRequestMeta mixerRequestMeta, boolean z11, Function0<Unit> function0, boolean z12, Function0<Unit> function02, Function1<? super Exception, Unit> function1, Continuation<? super NewMixerViewModel$reloadTemplate$4> continuation) {
        super(2, continuation);
        this.this$0 = newMixerViewModel;
        this.$requestMeta = mixerRequestMeta;
        this.$isPullToRefresh = z11;
        this.$onPullToRefreshAnimationFinish = function0;
        this.$recreateControllers = z12;
        this.$onReloadingSuccess = function02;
        this.$onReloadingError = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new NewMixerViewModel$reloadTemplate$4(this.this$0, this.$requestMeta, this.$isPullToRefresh, this.$onPullToRefreshAnimationFinish, this.$recreateControllers, this.$onReloadingSuccess, this.$onReloadingError, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x02de, code lost:
    
        if (r0.m67119x0(r1, r2, r19) == r8) goto L103;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0132 A[Catch: all -> 0x0050, Exception -> 0x013f, LOOP:2: B:37:0x012c->B:39:0x0132, LOOP_END, TryCatch #8 {all -> 0x0050, blocks: (B:12:0x004b, B:59:0x01f3, B:60:0x0200, B:62:0x0206, B:64:0x0212, B:65:0x0219, B:79:0x0244, B:82:0x024a, B:86:0x0252, B:87:0x0276, B:89:0x027c, B:90:0x028e, B:85:0x024f, B:26:0x00ba, B:36:0x0119, B:37:0x012c, B:39:0x0132, B:42:0x0146, B:44:0x014e, B:46:0x0157), top: B:120:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x014e A[Catch: all -> 0x0050, Exception -> 0x013f, TryCatch #8 {all -> 0x0050, blocks: (B:12:0x004b, B:59:0x01f3, B:60:0x0200, B:62:0x0206, B:64:0x0212, B:65:0x0219, B:79:0x0244, B:82:0x024a, B:86:0x0252, B:87:0x0276, B:89:0x027c, B:90:0x028e, B:85:0x024f, B:26:0x00ba, B:36:0x0119, B:37:0x012c, B:39:0x0132, B:42:0x0146, B:44:0x014e, B:46:0x0157), top: B:120:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0157 A[Catch: all -> 0x0050, Exception -> 0x013f, TRY_LEAVE, TryCatch #8 {all -> 0x0050, blocks: (B:12:0x004b, B:59:0x01f3, B:60:0x0200, B:62:0x0206, B:64:0x0212, B:65:0x0219, B:79:0x0244, B:82:0x024a, B:86:0x0252, B:87:0x0276, B:89:0x027c, B:90:0x028e, B:85:0x024f, B:26:0x00ba, B:36:0x0119, B:37:0x012c, B:39:0x0132, B:42:0x0146, B:44:0x014e, B:46:0x0157), top: B:120:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0206 A[Catch: all -> 0x0050, Exception -> 0x0053, LOOP:0: B:60:0x0200->B:62:0x0206, LOOP_END, TryCatch #7 {Exception -> 0x0053, blocks: (B:12:0x004b, B:59:0x01f3, B:60:0x0200, B:62:0x0206, B:64:0x0212, B:65:0x0219), top: B:118:0x004b }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0212 A[Catch: all -> 0x0050, Exception -> 0x0053, TryCatch #7 {Exception -> 0x0053, blocks: (B:12:0x004b, B:59:0x01f3, B:60:0x0200, B:62:0x0206, B:64:0x0212, B:65:0x0219), top: B:118:0x004b }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02bd  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 751
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.aliexpress.mixer.experimental.viewModel.NewMixerViewModel$reloadTemplate$4.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull InterfaceC18448n0 interfaceC18448n0, @Nullable Continuation<? super Unit> continuation) {
        return ((NewMixerViewModel$reloadTemplate$4) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
