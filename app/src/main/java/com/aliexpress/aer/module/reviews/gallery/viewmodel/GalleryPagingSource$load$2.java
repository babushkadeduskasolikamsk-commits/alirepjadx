package com.aliexpress.aer.module.reviews.gallery.viewmodel;

import androidx.paging.AbstractC2345b1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "Landroidx/paging/b1$b;", "", "Lcom/aliexpress/aer/module/reviews/gallery/ui/model/GalleryItem;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Landroidx/paging/b1$b;"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.module.reviews.gallery.viewmodel.GalleryPagingSource$load$2", m58029f = "GalleryPagingSource.kt", m58030i = {0, 0, 1, 2}, m58031l = {40, 44, 56}, m58032m = "invokeSuspend", m58033n = {"$this$withContext", "currentPage", "currentPage", "currentPage"}, m58034s = {"L$0", "I$0", "I$0", "I$0"})
@SourceDebugExtension({"SMAP\nGalleryPagingSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GalleryPagingSource.kt\ncom/aliexpress/aer/module/reviews/gallery/viewmodel/GalleryPagingSource$load$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,146:1\n1617#2,9:147\n1869#2:156\n1870#2:158\n1626#2:159\n1573#2:161\n1604#2,4:162\n1573#2:166\n1604#2,4:167\n1573#2:171\n1604#2,4:172\n1#3:157\n1#3:160\n*S KotlinDebug\n*F\n+ 1 GalleryPagingSource.kt\ncom/aliexpress/aer/module/reviews/gallery/viewmodel/GalleryPagingSource$load$2\n*L\n43#1:147,9\n43#1:156\n43#1:158\n43#1:159\n47#1:161\n47#1:162,4\n51#1:166\n51#1:167,4\n59#1:171\n59#1:172,4\n43#1:157\n*E\n"})
/* loaded from: classes4.dex */
public final class GalleryPagingSource$load$2 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super AbstractC2345b1.b>, Object> {
    final /* synthetic */ AbstractC2345b1.a $params;
    int I$0;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ GalleryPagingSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GalleryPagingSource$load$2(AbstractC2345b1.a aVar, GalleryPagingSource galleryPagingSource, Continuation<? super GalleryPagingSource$load$2> continuation) {
        super(2, continuation);
        this.$params = aVar;
        this.this$0 = galleryPagingSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        GalleryPagingSource$load$2 galleryPagingSource$load$2 = new GalleryPagingSource$load$2(this.$params, this.this$0, continuation);
        galleryPagingSource$load$2.L$0 = obj;
        return galleryPagingSource$load$2;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0195  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 513
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.module.reviews.gallery.viewmodel.GalleryPagingSource$load$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super AbstractC2345b1.b> continuation) {
        return ((GalleryPagingSource$load$2) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
