package ru.aliexpress.mixer.experimental.viewModel;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.InterfaceC18448n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.aliexpress.mixer.data.MixerRequestMeta;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {1, 9, 0})
@DebugMetadata(m58028c = "ru.aliexpress.mixer.experimental.viewModel.NewMixerViewModel$loadTemplate$1", m58029f = "NewMixerViewModel.kt", m58030i = {0, 1, 1, 2, 2, 2, 2, 2}, m58031l = {563, 574, 586, 620}, m58032m = "invokeSuspend", m58033n = {"this_$iv", "this_$iv", "preRenderTimesMillis", "this_$iv", "preRenderTimesMillis", "response", "templateLoadingSuccess", "needMoveTemplateLoadingCallbackAboveRendering"}, m58034s = {"L$0", "L$0", "L$3", "L$0", "L$3", "L$4", "L$5", "Z$0"})
@SourceDebugExtension({"SMAP\nNewMixerViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NewMixerViewModel.kt\nru/aliexpress/mixer/experimental/viewModel/NewMixerViewModel$loadTemplate$1\n+ 2 NewMixerViewModel.kt\nru/aliexpress/mixer/experimental/viewModel/NewMixerViewModel\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 NewMixerViewModel.kt\nru/aliexpress/mixer/experimental/viewModel/NewMixerViewModel$withTrackRender$1\n*L\n1#1,847:1\n830#2,3:848\n459#2,8:852\n467#2,3:864\n480#2:867\n481#2:869\n471#2,3:870\n474#2,9:875\n834#2,3:884\n1#3:851\n1855#4,2:860\n1855#4,2:862\n1855#4,2:873\n463#5:868\n*S KotlinDebug\n*F\n+ 1 NewMixerViewModel.kt\nru/aliexpress/mixer/experimental/viewModel/NewMixerViewModel$loadTemplate$1\n*L\n562#1:848,3\n571#1:852,8\n571#1:864,3\n571#1:867\n571#1:869\n571#1:870,3\n571#1:875,9\n562#1:884,3\n579#1:860,2\n594#1:862,2\n609#1:873,2\n571#1:868\n*E\n"})
/* loaded from: classes3.dex */
public final class NewMixerViewModel$loadTemplate$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ MixerRequestMeta $requestMeta;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    boolean Z$0;
    int label;
    final /* synthetic */ NewMixerViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewMixerViewModel$loadTemplate$1(NewMixerViewModel newMixerViewModel, MixerRequestMeta mixerRequestMeta, Continuation<? super NewMixerViewModel$loadTemplate$1> continuation) {
        super(2, continuation);
        this.this$0 = newMixerViewModel;
        this.$requestMeta = mixerRequestMeta;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new NewMixerViewModel$loadTemplate$1(this.this$0, this.$requestMeta, continuation);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:(1:111)|(1:(1:(1:(1:(3:8|102|103)(2:9|10))(14:11|12|69|(2:72|70)|118|(1:74)|75|90|(1:92)(1:93)|94|(1:96)(1:97)|(1:99)|102|103))(16:18|19|20|21|107|51|(3:116|54|52)|119|60|(1:62)|63|64|109|65|(13:68|69|(1:70)|118|(0)|75|90|(0)(0)|94|(0)(0)|(0)|102|103)|101))(2:22|23))(3:27|28|(9:37|38|(1:40)(1:43)|(1:45)|46|114|47|(13:50|21|107|51|(1:52)|119|60|(0)|63|64|109|65|(0))|101)(3:32|(1:35)|101))|36|38|(0)(0)|(0)|46|114|47|(0)|101) */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x020b, code lost:
    
        if (r1.m67119x0(r2, r0, r16) == r8) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0182, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0183, code lost:
    
        r3 = r2;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x00c6: MOVE (r4 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]) (LINE:199), block:B:42:0x00c6 */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0103 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c0 A[Catch: all -> 0x00c5, TryCatch #3 {all -> 0x00c5, blocks: (B:104:0x0211, B:38:0x00b6, B:40:0x00c0, B:45:0x00cc, B:46:0x00cf), top: B:111:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00cc A[Catch: all -> 0x00c5, TryCatch #3 {all -> 0x00c5, blocks: (B:104:0x0211, B:38:0x00b6, B:40:0x00c0, B:45:0x00cc, B:46:0x00cf), top: B:111:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x011f A[Catch: all -> 0x010d, Exception -> 0x0111, TRY_ENTER, TRY_LEAVE, TryCatch #6 {all -> 0x010d, blocks: (B:51:0x00ea, B:52:0x00fd, B:54:0x0103, B:60:0x0117, B:62:0x011f, B:63:0x0126, B:65:0x0142), top: B:107:0x00ea }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0161 A[Catch: all -> 0x0044, Exception -> 0x0047, LOOP:0: B:70:0x015b->B:72:0x0161, LOOP_END, TryCatch #2 {all -> 0x0044, blocks: (B:12:0x003f, B:69:0x0151, B:70:0x015b, B:72:0x0161, B:74:0x016d, B:75:0x0174, B:83:0x0184, B:85:0x0188, B:86:0x01ac, B:88:0x01b2, B:89:0x01c4, B:19:0x005e, B:47:0x00d4), top: B:111:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x016d A[Catch: all -> 0x0044, Exception -> 0x0047, TryCatch #2 {all -> 0x0044, blocks: (B:12:0x003f, B:69:0x0151, B:70:0x015b, B:72:0x0161, B:74:0x016d, B:75:0x0174, B:83:0x0184, B:85:0x0188, B:86:0x01ac, B:88:0x01b2, B:89:0x01c4, B:19:0x005e, B:47:0x00d4), top: B:111:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0188 A[Catch: all -> 0x0044, TryCatch #2 {all -> 0x0044, blocks: (B:12:0x003f, B:69:0x0151, B:70:0x015b, B:72:0x0161, B:74:0x016d, B:75:0x0174, B:83:0x0184, B:85:0x0188, B:86:0x01ac, B:88:0x01b2, B:89:0x01c4, B:19:0x005e, B:47:0x00d4), top: B:111:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01f5  */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r0v42, types: [ru.aliexpress.mixer.e] */
    /* JADX WARN: Type inference failed for: r0v45, types: [ru.aliexpress.mixer.data.MixerRequestMeta] */
    /* JADX WARN: Type inference failed for: r1v3, types: [ru.aliexpress.mixer.e] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13, types: [java.lang.Object, ru.aliexpress.mixer.data.MixerRequestMeta] */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v4, types: [ru.aliexpress.mixer.data.MixerRequestMeta] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r17) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 534
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.aliexpress.mixer.experimental.viewModel.NewMixerViewModel$loadTemplate$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull InterfaceC18448n0 interfaceC18448n0, @Nullable Continuation<? super Unit> continuation) {
        return ((NewMixerViewModel$loadTemplate$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
