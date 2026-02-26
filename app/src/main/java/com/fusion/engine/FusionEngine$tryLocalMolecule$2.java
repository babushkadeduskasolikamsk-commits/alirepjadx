package com.fusion.engine;

import java.io.File;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.p369io.FilesKt;
import kotlinx.coroutines.InterfaceC18448n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import py.C20302a;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "Lpy/a;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Lpy/a;"}, m57992k = 3, m57993mv = {1, 9, 0})
@DebugMetadata(m58028c = "com.fusion.engine.FusionEngine$tryLocalMolecule$2", m58029f = "FusionEngine.kt", m58030i = {}, m58031l = {}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class FusionEngine$tryLocalMolecule$2 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super C20302a>, Object> {
    final /* synthetic */ File $file;
    final /* synthetic */ String $name;
    int label;
    final /* synthetic */ FusionEngine this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FusionEngine$tryLocalMolecule$2(FusionEngine fusionEngine, String str, File file, Continuation<? super FusionEngine$tryLocalMolecule$2> continuation) {
        super(2, continuation);
        this.this$0 = fusionEngine;
        this.$name = str;
        this.$file = file;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new FusionEngine$tryLocalMolecule$2(this.this$0, this.$name, this.$file, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        FusionEngine fusionEngine = this.this$0;
        String str = this.$name;
        final File file = this.$file;
        return fusionEngine.m32549A(str, new Function0<byte[]>() { // from class: com.fusion.engine.FusionEngine$tryLocalMolecule$2.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final byte[] invoke() {
                return FilesKt.readBytes(file);
            }
        });
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull InterfaceC18448n0 interfaceC18448n0, @Nullable Continuation<? super C20302a> continuation) {
        return ((FusionEngine$tryLocalMolecule$2) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
