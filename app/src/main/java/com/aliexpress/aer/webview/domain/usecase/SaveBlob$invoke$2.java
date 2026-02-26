package com.aliexpress.aer.webview.domain.usecase;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "Ljava/io/File;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Ljava/io/File;"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.webview.domain.usecase.SaveBlob$invoke$2", m58029f = "SaveBlob.kt", m58030i = {}, m58031l = {}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class SaveBlob$invoke$2 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super File>, Object> {
    final /* synthetic */ byte[] $data;
    final /* synthetic */ File $file;
    int label;
    final /* synthetic */ SaveBlob this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SaveBlob$invoke$2(File file, byte[] bArr, SaveBlob saveBlob, Continuation<? super SaveBlob$invoke$2> continuation) {
        super(2, continuation);
        this.$file = file;
        this.$data = bArr;
        this.this$0 = saveBlob;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SaveBlob$invoke$2(this.$file, this.$data, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        FileOutputStream fileOutputStream = new FileOutputStream(this.$file);
        try {
            try {
                fileOutputStream.write(this.$data);
                fileOutputStream.flush();
            } catch (Exception e11) {
                this.this$0.f23387a.m52292c("loadFile: Can not save file - " + this.$file, e11);
            }
            if (this.$file.exists()) {
                return this.$file;
            }
            return null;
        } finally {
            fileOutputStream.close();
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super File> continuation) {
        return ((SaveBlob$invoke$2) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
