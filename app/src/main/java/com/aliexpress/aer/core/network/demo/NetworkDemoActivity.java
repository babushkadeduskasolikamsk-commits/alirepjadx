package com.aliexpress.aer.core.network.demo;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.view.AbstractC2180w;
import androidx.view.C2169q0;
import androidx.view.C2177u0;
import androidx.view.ViewModelLazy;
import com.aliexpress.aer.core.network.model.request.AerInterceptor;
import com.aliexpress.aer.core.network.model.request.Request;
import com.aliexpress.aer.core.network.model.request.parts.DataType;
import com.aliexpress.aer.core.network.model.request.parts.Options;
import com.aliexpress.aer.core.network.model.request.parts.Protocol;
import com.google.android.material.textfield.MaterialAutoCompleteTextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.flow.InterfaceC18297e;
import kotlinx.coroutines.flow.InterfaceC18367v0;
import org.jetbrains.annotations.NotNull;
import p483p3.AbstractC20042a;
import p502q.InterfaceC20330q;
import p519qh.AbstractC20482e;
import rd0.AbstractC20765e;
import ug.C22239a;

@Metadata(m57990d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0015¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u0004\u0018\u00010\n*\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u0004\u0018\u00010\n*\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\fJ\u0015\u0010\u000e\u001a\u0004\u0018\u00010\n*\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u0006*\u00020\t2\n\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u000fH\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0015\u001a\u00020\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/demo/NetworkDemoActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Lug/a;", "", "w2", "(Lug/a;)Ljava/lang/CharSequence;", "p2", "x2", "Lcom/aliexpress/aer/core/network/model/request/Request;", "request", "v2", "(Lug/a;Lcom/aliexpress/aer/core/network/model/request/Request;)V", "C", "Lug/a;", "binding", "Lcom/aliexpress/aer/core/network/demo/NetworkDemoViewModel;", "D", "Lkotlin/Lazy;", "o2", "()Lcom/aliexpress/aer/core/network/demo/NetworkDemoViewModel;", "viewModel", "core-network-demo_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nNetworkDemoActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NetworkDemoActivity.kt\ncom/aliexpress/aer/core/network/demo/NetworkDemoActivity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,126:1\n75#2,13:127\n260#3:140\n260#3:141\n260#3:142\n260#3,4:150\n260#3,4:154\n260#3,4:158\n1563#4:143\n1634#4,3:144\n295#4,2:148\n1#5:147\n*S KotlinDebug\n*F\n+ 1 NetworkDemoActivity.kt\ncom/aliexpress/aer/core/network/demo/NetworkDemoActivity\n*L\n20#1:127,13\n85#1:140\n91#1:141\n97#1:142\n48#1:150,4\n53#1:154,4\n58#1:158,4\n117#1:143\n117#1:144,3\n44#1:148,2\n*E\n"})
/* loaded from: classes4.dex */
public final class NetworkDemoActivity extends AppCompatActivity {

    /* renamed from: C, reason: from kotlin metadata */
    public C22239a binding;

    /* renamed from: D, reason: from kotlin metadata */
    public final Lazy viewModel;

    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
    @DebugMetadata(m58028c = "com.aliexpress.aer.core.network.demo.NetworkDemoActivity$onCreate$2", m58029f = "NetworkDemoActivity.kt", m58030i = {}, m58031l = {64}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: com.aliexpress.aer.core.network.demo.NetworkDemoActivity$onCreate$2 */
    public static final class C51832 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
        int label;

        /* renamed from: com.aliexpress.aer.core.network.demo.NetworkDemoActivity$onCreate$2$a */
        public static final class a implements InterfaceC18297e {

            /* renamed from: a */
            public final /* synthetic */ NetworkDemoActivity f18001a;

            public a(NetworkDemoActivity networkDemoActivity) {
                this.f18001a = networkDemoActivity;
            }

            @Override // kotlinx.coroutines.flow.InterfaceC18297e
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(String str, Continuation continuation) {
                C22239a c22239a = this.f18001a.binding;
                C22239a c22239a2 = null;
                if (c22239a == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    c22239a = null;
                }
                c22239a.f65951j.setText("Response:\n" + str);
                C22239a c22239a3 = this.f18001a.binding;
                if (c22239a3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    c22239a2 = c22239a3;
                }
                c22239a2.f65947f.setText("Request");
                return Unit.INSTANCE;
            }
        }

        public C51832(Continuation<? super C51832> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NetworkDemoActivity.this.new C51832(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                InterfaceC18367v0 interfaceC18367v0M21157V = NetworkDemoActivity.this.m21146o2().m21157V();
                a aVar = new a(NetworkDemoActivity.this);
                this.label = 1;
                if (interfaceC18367v0M21157V.mo7947a(aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
            return ((C51832) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
    @DebugMetadata(m58028c = "com.aliexpress.aer.core.network.demo.NetworkDemoActivity$onCreate$3", m58029f = "NetworkDemoActivity.kt", m58030i = {}, m58031l = {InterfaceC20330q.FROM_UC_WEBVIEW_PAGECACHE}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: com.aliexpress.aer.core.network.demo.NetworkDemoActivity$onCreate$3 */
    public static final class C51843 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
        int label;

        /* renamed from: com.aliexpress.aer.core.network.demo.NetworkDemoActivity$onCreate$3$a */
        public static final class a implements InterfaceC18297e {

            /* renamed from: a */
            public final /* synthetic */ NetworkDemoActivity f18002a;

            public a(NetworkDemoActivity networkDemoActivity) {
                this.f18002a = networkDemoActivity;
            }

            @Override // kotlinx.coroutines.flow.InterfaceC18297e
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(String str, Continuation continuation) {
                C22239a c22239a = this.f18002a.binding;
                if (c22239a == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    c22239a = null;
                }
                c22239a.f65946e.setText(str);
                return Unit.INSTANCE;
            }
        }

        public C51843(Continuation<? super C51843> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NetworkDemoActivity.this.new C51843(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                InterfaceC18367v0 interfaceC18367v0M21156U = NetworkDemoActivity.this.m21146o2().m21156U();
                a aVar = new a(NetworkDemoActivity.this);
                this.label = 1;
                if (interfaceC18367v0M21156U.mo7947a(aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
            return ((C51843) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public NetworkDemoActivity() {
        final Function0 function0 = null;
        this.viewModel = new ViewModelLazy(Reflection.getOrCreateKotlinClass(NetworkDemoViewModel.class), new Function0<C2177u0>() { // from class: com.aliexpress.aer.core.network.demo.NetworkDemoActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C2177u0 invoke() {
                C2177u0 viewModelStore = this.mo1134W();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "viewModelStore");
                return viewModelStore;
            }
        }, new Function0<C2169q0.b>() { // from class: com.aliexpress.aer.core.network.demo.NetworkDemoActivity$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C2169q0.b invoke() {
                C2169q0.b defaultViewModelProviderFactory = this.mo1136b1();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        }, new Function0<AbstractC20042a>() { // from class: com.aliexpress.aer.core.network.demo.NetworkDemoActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC20042a invoke() {
                AbstractC20042a abstractC20042a;
                Function0 function02 = function0;
                if (function02 != null && (abstractC20042a = (AbstractC20042a) function02.invoke()) != null) {
                    return abstractC20042a;
                }
                AbstractC20042a abstractC20042aMo1137c1 = this.mo1137c1();
                Intrinsics.checkNotNullExpressionValue(abstractC20042aMo1137c1, "this.defaultViewModelCreationExtras");
                return abstractC20042aMo1137c1;
            }
        });
    }

    /* renamed from: q2 */
    public static final void m21141q2(NetworkDemoActivity networkDemoActivity, C22239a c22239a, AdapterView adapterView, View view, int i11, long j11) {
        Request request = (Request) CollectionsKt.getOrNull(networkDemoActivity.m21146o2().m21158W(), i11);
        if (request != null) {
            networkDemoActivity.m21148v2(c22239a, request);
        }
    }

    /* renamed from: r2 */
    public static final void m21142r2(C22239a c22239a, NetworkDemoActivity networkDemoActivity, View view) {
        Object obj;
        c22239a.f65947f.setText("Running...");
        NetworkDemoViewModel networkDemoViewModelM21146o2 = networkDemoActivity.m21146o2();
        Iterator it = networkDemoActivity.m21146o2().m21158W().iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (StringsKt.contains$default((CharSequence) AbstractC20482e.m65484a((Request) next), (CharSequence) c22239a.f65943b.getText().toString(), false, 2, (Object) null)) {
                obj = next;
                break;
            }
        }
        networkDemoViewModelM21146o2.m21155T((Request) obj);
    }

    /* renamed from: s2 */
    public static final void m21143s2(C22239a c22239a, NetworkDemoActivity networkDemoActivity, View view) {
        TextView requestString = c22239a.f65949h;
        Intrinsics.checkNotNullExpressionValue(requestString, "requestString");
        TextView requestString2 = c22239a.f65949h;
        Intrinsics.checkNotNullExpressionValue(requestString2, "requestString");
        requestString.setVisibility(requestString2.getVisibility() == 0 ? 8 : 0);
        c22239a.f65948g.setText(networkDemoActivity.m21149w2(c22239a));
    }

    /* renamed from: t2 */
    public static final void m21144t2(C22239a c22239a, NetworkDemoActivity networkDemoActivity, View view) {
        TextView okhttpRequestString = c22239a.f65946e;
        Intrinsics.checkNotNullExpressionValue(okhttpRequestString, "okhttpRequestString");
        TextView okhttpRequestString2 = c22239a.f65946e;
        Intrinsics.checkNotNullExpressionValue(okhttpRequestString2, "okhttpRequestString");
        okhttpRequestString.setVisibility(okhttpRequestString2.getVisibility() == 0 ? 8 : 0);
        c22239a.f65945d.setText(networkDemoActivity.m21147p2(c22239a));
    }

    /* renamed from: u2 */
    public static final void m21145u2(C22239a c22239a, NetworkDemoActivity networkDemoActivity, View view) {
        TextView responseString = c22239a.f65951j;
        Intrinsics.checkNotNullExpressionValue(responseString, "responseString");
        TextView responseString2 = c22239a.f65951j;
        Intrinsics.checkNotNullExpressionValue(responseString2, "responseString");
        responseString.setVisibility(responseString2.getVisibility() == 0 ? 8 : 0);
        c22239a.f65950i.setText(networkDemoActivity.m21150x2(c22239a));
    }

    /* renamed from: o2 */
    public final NetworkDemoViewModel m21146o2() {
        return (NetworkDemoViewModel) this.viewModel.getValue();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        C22239a c22239aM70877c = C22239a.m70877c(getLayoutInflater());
        this.binding = c22239aM70877c;
        C22239a c22239a = null;
        if (c22239aM70877c == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c22239aM70877c = null;
        }
        setContentView(c22239aM70877c.getRoot());
        final C22239a c22239a2 = this.binding;
        if (c22239a2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c22239a2 = null;
        }
        c22239a2.f65948g.setText(m21149w2(c22239a2));
        c22239a2.f65945d.setText(m21147p2(c22239a2));
        c22239a2.f65950i.setText(m21150x2(c22239a2));
        c22239a2.f65947f.setText("Request");
        EditText editText = c22239a2.f65944c.getEditText();
        MaterialAutoCompleteTextView materialAutoCompleteTextView = editText instanceof MaterialAutoCompleteTextView ? (MaterialAutoCompleteTextView) editText : null;
        if (materialAutoCompleteTextView != null) {
            materialAutoCompleteTextView.setSimpleItems(m21146o2().m21159X());
        }
        c22239a2.f65943b.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.aliexpress.aer.core.network.demo.b
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i11, long j11) {
                NetworkDemoActivity.m21141q2(this.f18017a, c22239a2, adapterView, view, i11, j11);
            }
        });
        c22239a2.f65947f.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.core.network.demo.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NetworkDemoActivity.m21142r2(c22239a2, this, view);
            }
        });
        c22239a2.f65948g.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.core.network.demo.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NetworkDemoActivity.m21143s2(c22239a2, this, view);
            }
        });
        c22239a2.f65945d.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.core.network.demo.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NetworkDemoActivity.m21144t2(c22239a2, this, view);
            }
        });
        c22239a2.f65950i.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.core.network.demo.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NetworkDemoActivity.m21145u2(c22239a2, this, view);
            }
        });
        AbstractC18431j.m59116d(AbstractC2180w.m10425a(this), null, null, new C51832(null), 3, null);
        AbstractC18431j.m59116d(AbstractC2180w.m10425a(this), null, null, new C51843(null), 3, null);
        C22239a c22239a3 = this.binding;
        if (c22239a3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c22239a3 = null;
        }
        LinearLayout root = c22239a3.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        C22239a c22239a4 = this.binding;
        if (c22239a4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c22239a4 = null;
        }
        LinearLayout root2 = c22239a4.getRoot();
        C22239a c22239a5 = this.binding;
        if (c22239a5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            c22239a = c22239a5;
        }
        AbstractC20765e.m66493b(root, root2, c22239a.getRoot());
    }

    /* renamed from: p2 */
    public final CharSequence m21147p2(C22239a c22239a) {
        TextView okhttpRequestString = c22239a.f65946e;
        Intrinsics.checkNotNullExpressionValue(okhttpRequestString, "okhttpRequestString");
        boolean z11 = okhttpRequestString.getVisibility() == 0;
        if (z11) {
            return "hide okhttp request";
        }
        if (z11) {
            throw new NoWhenBranchMatchedException();
        }
        return "show okhttp request";
    }

    /* renamed from: v2 */
    public final void m21148v2(C22239a c22239a, Request request) {
        TextView textView = c22239a.f65949h;
        String strM65484a = AbstractC20482e.m65484a(request);
        Protocol protocol = request.getProtocol();
        String domain = request.getDomain();
        String path = request.getPath();
        Map<String, String> queryParams = request.getQueryParams();
        Map<String, String> headers = request.getHeaders();
        Set<Options> options = request.getOptions();
        String simpleName = request.getTask().getClass().getSimpleName();
        DataType data = request.getTask().getData();
        Set<AerInterceptor> interceptors = request.getInterceptors();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(interceptors, 10));
        Iterator<T> it = interceptors.iterator();
        while (it.hasNext()) {
            arrayList.add(((AerInterceptor) it.next()).getClass().getSimpleName());
        }
        textView.setText(StringsKt.trimIndent("\n            Request:\n            id: " + strM65484a + ",\n            protocol: " + protocol + "\n            domain: " + domain + "\n            path: " + path + "\n            params: " + queryParams + "\n            headers: " + headers + "\n            options: " + options + "\n            task: {\n            >>>> method: " + simpleName + "\n            >>>> dataType: " + data + "\n            },\n            requestInterceptors: " + arrayList + "\n            isResultRequired: " + AbstractC20482e.m65486c(request) + "\n            configuration: " + request.getConfiguration().getKey() + "\n            timeout: " + request.getTimeout() + "\n            cachePolicy: " + request.getCachePolicy() + "\n            retryPolicy: " + request.getRetryPolicy().getClass().getSimpleName() + "\n            "));
    }

    /* renamed from: w2 */
    public final CharSequence m21149w2(C22239a c22239a) {
        TextView requestString = c22239a.f65949h;
        Intrinsics.checkNotNullExpressionValue(requestString, "requestString");
        boolean z11 = requestString.getVisibility() == 0;
        if (z11) {
            return "hide request";
        }
        if (z11) {
            throw new NoWhenBranchMatchedException();
        }
        return "show request";
    }

    /* renamed from: x2 */
    public final CharSequence m21150x2(C22239a c22239a) {
        TextView responseString = c22239a.f65951j;
        Intrinsics.checkNotNullExpressionValue(responseString, "responseString");
        boolean z11 = responseString.getVisibility() == 0;
        if (z11) {
            return "hide response";
        }
        if (z11) {
            throw new NoWhenBranchMatchedException();
        }
        return "show response";
    }
}
