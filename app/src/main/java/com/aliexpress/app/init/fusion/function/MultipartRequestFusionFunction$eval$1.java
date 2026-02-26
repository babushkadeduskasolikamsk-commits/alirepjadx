package com.aliexpress.app.init.fusion.function;

import com.aliexpress.aer.aernetwork.businessresult.AERBusinessResult;
import com.aliexpress.app.init.fusion.function.MultipartRequestFusionFunction;
import com.fusion.functions.InterfaceC8684c;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.InterfaceC18448n0;
import kw.C18800j;
import p185ed.InterfaceC14221a;
import p502q.InterfaceC20330q;
import s30.C21415i;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.app.init.fusion.function.MultipartRequestFusionFunction$eval$1", m58029f = "MultipartRequestFusionFunction.kt", m58030i = {0, 0, 1}, m58031l = {48, InterfaceC20330q.FROM_UC_WEBVIEW_E}, m58032m = "invokeSuspend", m58033n = {"url", "file", "file"}, m58034s = {"L$0", "L$1", "L$0"})
/* loaded from: classes4.dex */
public final class MultipartRequestFusionFunction$eval$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ InterfaceC8684c.a $args;
    final /* synthetic */ InterfaceC8684c.b $uiController;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ MultipartRequestFusionFunction this$0;

    /* renamed from: com.aliexpress.app.init.fusion.function.MultipartRequestFusionFunction$eval$1$a */
    public static final class C7703a implements InterfaceC14221a {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC8684c.a f23772a;

        /* renamed from: b */
        public final /* synthetic */ Ref.ObjectRef f23773b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC8684c.b f23774c;

        public C7703a(InterfaceC8684c.a aVar, Ref.ObjectRef objectRef, InterfaceC8684c.b bVar) {
            this.f23772a = aVar;
            this.f23773b = objectRef;
            this.f23774c = bVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p185ed.InterfaceC14221a
        /* renamed from: a */
        public void mo17466a(AERBusinessResult result) {
            String message;
            Intrinsics.checkNotNullParameter(result, "result");
            Object data = result.getData();
            if (data instanceof MultipartRequestFusionFunction.NetworkResponse) {
                this.f23772a.m32885d(3, new C18800j(((MultipartRequestFusionFunction.NetworkResponse) data).getUrl()));
            } else {
                InterfaceC8684c.a aVar = this.f23772a;
                Exception exception = result.getException();
                if (exception == null || (message = exception.getMessage()) == null) {
                    message = "";
                }
                aVar.m32885d(5, new C18800j(message));
            }
            if (!((File) this.f23773b.element).delete()) {
                C21415i c21415iM68740b = C21415i.m68740b();
                String path = ((File) this.f23773b.element).getPath();
                Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                c21415iM68740b.m68743e(new MultipartRequestFusionFunction.CannotDeleteSelectedImageFileException(path));
            }
            this.f23774c.m32888a();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultipartRequestFusionFunction$eval$1(InterfaceC8684c.a aVar, MultipartRequestFusionFunction multipartRequestFusionFunction, InterfaceC8684c.b bVar, Continuation<? super MultipartRequestFusionFunction$eval$1> continuation) {
        super(2, continuation);
        this.$args = aVar;
        this.this$0 = multipartRequestFusionFunction;
        this.$uiController = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MultipartRequestFusionFunction$eval$1(this.$args, this.this$0, this.$uiController, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c6 A[Catch: Exception -> 0x001a, TryCatch #0 {Exception -> 0x001a, blocks: (B:7:0x0015, B:53:0x012f, B:55:0x0139, B:85:0x01b4, B:87:0x01be, B:88:0x01d7, B:56:0x0152, B:59:0x0158, B:61:0x0162, B:64:0x0168, B:84:0x01aa, B:66:0x016f, B:68:0x0173, B:70:0x017b, B:71:0x0180, B:73:0x0184, B:74:0x018f, B:77:0x019a, B:14:0x002d, B:38:0x0091, B:40:0x0095, B:42:0x00ae, B:43:0x00b0, B:45:0x00c6, B:47:0x00ce, B:49:0x0112, B:89:0x01dd, B:17:0x0034, B:19:0x003f, B:22:0x0045, B:25:0x004d, B:27:0x0057, B:30:0x005d, B:33:0x0065, B:35:0x0079, B:90:0x01f5, B:92:0x01f8), top: B:97:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0112 A[Catch: Exception -> 0x001a, TryCatch #0 {Exception -> 0x001a, blocks: (B:7:0x0015, B:53:0x012f, B:55:0x0139, B:85:0x01b4, B:87:0x01be, B:88:0x01d7, B:56:0x0152, B:59:0x0158, B:61:0x0162, B:64:0x0168, B:84:0x01aa, B:66:0x016f, B:68:0x0173, B:70:0x017b, B:71:0x0180, B:73:0x0184, B:74:0x018f, B:77:0x019a, B:14:0x002d, B:38:0x0091, B:40:0x0095, B:42:0x00ae, B:43:0x00b0, B:45:0x00c6, B:47:0x00ce, B:49:0x0112, B:89:0x01dd, B:17:0x0034, B:19:0x003f, B:22:0x0045, B:25:0x004d, B:27:0x0057, B:30:0x005d, B:33:0x0065, B:35:0x0079, B:90:0x01f5, B:92:0x01f8), top: B:97:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0139 A[Catch: Exception -> 0x001a, TryCatch #0 {Exception -> 0x001a, blocks: (B:7:0x0015, B:53:0x012f, B:55:0x0139, B:85:0x01b4, B:87:0x01be, B:88:0x01d7, B:56:0x0152, B:59:0x0158, B:61:0x0162, B:64:0x0168, B:84:0x01aa, B:66:0x016f, B:68:0x0173, B:70:0x017b, B:71:0x0180, B:73:0x0184, B:74:0x018f, B:77:0x019a, B:14:0x002d, B:38:0x0091, B:40:0x0095, B:42:0x00ae, B:43:0x00b0, B:45:0x00c6, B:47:0x00ce, B:49:0x0112, B:89:0x01dd, B:17:0x0034, B:19:0x003f, B:22:0x0045, B:25:0x004d, B:27:0x0057, B:30:0x005d, B:33:0x0065, B:35:0x0079, B:90:0x01f5, B:92:0x01f8), top: B:97:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0152 A[Catch: Exception -> 0x001a, TRY_LEAVE, TryCatch #0 {Exception -> 0x001a, blocks: (B:7:0x0015, B:53:0x012f, B:55:0x0139, B:85:0x01b4, B:87:0x01be, B:88:0x01d7, B:56:0x0152, B:59:0x0158, B:61:0x0162, B:64:0x0168, B:84:0x01aa, B:66:0x016f, B:68:0x0173, B:70:0x017b, B:71:0x0180, B:73:0x0184, B:74:0x018f, B:77:0x019a, B:14:0x002d, B:38:0x0091, B:40:0x0095, B:42:0x00ae, B:43:0x00b0, B:45:0x00c6, B:47:0x00ce, B:49:0x0112, B:89:0x01dd, B:17:0x0034, B:19:0x003f, B:22:0x0045, B:25:0x004d, B:27:0x0057, B:30:0x005d, B:33:0x0065, B:35:0x0079, B:90:0x01f5, B:92:0x01f8), top: B:97:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01be A[Catch: Exception -> 0x001a, TryCatch #0 {Exception -> 0x001a, blocks: (B:7:0x0015, B:53:0x012f, B:55:0x0139, B:85:0x01b4, B:87:0x01be, B:88:0x01d7, B:56:0x0152, B:59:0x0158, B:61:0x0162, B:64:0x0168, B:84:0x01aa, B:66:0x016f, B:68:0x0173, B:70:0x017b, B:71:0x0180, B:73:0x0184, B:74:0x018f, B:77:0x019a, B:14:0x002d, B:38:0x0091, B:40:0x0095, B:42:0x00ae, B:43:0x00b0, B:45:0x00c6, B:47:0x00ce, B:49:0x0112, B:89:0x01dd, B:17:0x0034, B:19:0x003f, B:22:0x0045, B:25:0x004d, B:27:0x0057, B:30:0x005d, B:33:0x0065, B:35:0x0079, B:90:0x01f5, B:92:0x01f8), top: B:97:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01dd A[Catch: Exception -> 0x001a, TryCatch #0 {Exception -> 0x001a, blocks: (B:7:0x0015, B:53:0x012f, B:55:0x0139, B:85:0x01b4, B:87:0x01be, B:88:0x01d7, B:56:0x0152, B:59:0x0158, B:61:0x0162, B:64:0x0168, B:84:0x01aa, B:66:0x016f, B:68:0x0173, B:70:0x017b, B:71:0x0180, B:73:0x0184, B:74:0x018f, B:77:0x019a, B:14:0x002d, B:38:0x0091, B:40:0x0095, B:42:0x00ae, B:43:0x00b0, B:45:0x00c6, B:47:0x00ce, B:49:0x0112, B:89:0x01dd, B:17:0x0034, B:19:0x003f, B:22:0x0045, B:25:0x004d, B:27:0x0057, B:30:0x005d, B:33:0x0065, B:35:0x0079, B:90:0x01f5, B:92:0x01f8), top: B:97:0x000b }] */
    /* JADX WARN: Type inference failed for: r14v38, types: [T, java.io.File] */
    /* JADX WARN: Type inference failed for: r8v0, types: [T, java.io.File] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 532
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.app.init.fusion.function.MultipartRequestFusionFunction$eval$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((MultipartRequestFusionFunction$eval$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
