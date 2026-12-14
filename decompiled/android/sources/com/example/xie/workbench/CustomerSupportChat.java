package com.example.xie.workbench;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.i18n.TextBundle;

/* JADX INFO: compiled from: CustomerSupportChat.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001:\u0001)B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u001c\u001a\u00020\u001d2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0000¢\u0006\u0002\b\u001fJ*\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u00052\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050$J2\u0010%\u001a\u00020\u001d2\b\b\u0002\u0010&\u001a\u00020\u00052\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00132\u0014\b\u0002\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050$R+\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R7\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0019\u0010\f\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0016¨\u0006*"}, m444d2 = {"Lcom/example/xie/workbench/CustomerSupportChat;", "", "<init>", "()V", "<set-?>", "", "draft", "getDraft", "()Ljava/lang/String;", "setDraft", "(Ljava/lang/String;)V", "draft$delegate", "Landroidx/compose/runtime/MutableState;", "exchanges", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "Lcom/example/xie/workbench/CustomerSupportChat$Exchange;", "getExchanges", "()Landroidx/compose/runtime/snapshots/SnapshotStateList;", "", "Lcom/example/xie/workbench/CustomerSupportArticle;", "articles", "getArticles", "()Ljava/util/List;", "setArticles", "(Ljava/util/List;)V", "articles$delegate", "suggestions", "getSuggestions", "applyArticles", "", "value", "applyArticles$app", "localize", TextBundle.TEXT_ENTRY, "language", "fallback", "Lkotlin/Function1;", "send", "question", "article", "translate", "Exchange", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class CustomerSupportChat {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: draft$delegate, reason: from kotlin metadata */
    private final MutableState draft = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
    private final SnapshotStateList<Exchange> exchanges = SnapshotStateKt.mutableStateListOf();

    /* JADX INFO: renamed from: articles$delegate, reason: from kotlin metadata */
    private final MutableState articles = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CustomerSupportKnowledge.INSTANCE.getArticles(), null, 2, null);

    static final String send$lambda$1(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    /* JADX INFO: compiled from: CustomerSupportChat.kt */
    @Metadata(m443d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ*\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00032\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0014J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\bHÂ\u0003J3\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, m444d2 = {"Lcom/example/xie/workbench/CustomerSupportChat$Exchange;", "", "question", "", "answer", "localizeQuestion", "", "sourceArticle", "Lcom/example/xie/workbench/CustomerSupportArticle;", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLcom/example/xie/workbench/CustomerSupportArticle;)V", "getQuestion", "()Ljava/lang/String;", "getAnswer", "getLocalizeQuestion", "()Z", "localize", TextBundle.TEXT_ENTRY, "language", "fallback", "Lkotlin/Function1;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* data */ class Exchange {
        public static final int $stable = 8;
        private final String answer;
        private final boolean localizeQuestion;
        private final String question;
        private final CustomerSupportArticle sourceArticle;

        /* JADX INFO: renamed from: component4, reason: from getter */
        private final CustomerSupportArticle getSourceArticle() {
            return this.sourceArticle;
        }

        public static /* synthetic */ Exchange copy$default(Exchange exchange, String str, String str2, boolean z, CustomerSupportArticle customerSupportArticle, int i, Object obj) {
            if ((i & 1) != 0) {
                str = exchange.question;
            }
            if ((i & 2) != 0) {
                str2 = exchange.answer;
            }
            if ((i & 4) != 0) {
                z = exchange.localizeQuestion;
            }
            if ((i & 8) != 0) {
                customerSupportArticle = exchange.sourceArticle;
            }
            return exchange.copy(str, str2, z, customerSupportArticle);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getQuestion() {
            return this.question;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAnswer() {
            return this.answer;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getLocalizeQuestion() {
            return this.localizeQuestion;
        }

        public final Exchange copy(String question, String answer, boolean localizeQuestion, CustomerSupportArticle sourceArticle) {
            Intrinsics.checkNotNullParameter(question, "question");
            Intrinsics.checkNotNullParameter(answer, "answer");
            return new Exchange(question, answer, localizeQuestion, sourceArticle);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Exchange)) {
                return false;
            }
            Exchange exchange = (Exchange) other;
            return Intrinsics.areEqual(this.question, exchange.question) && Intrinsics.areEqual(this.answer, exchange.answer) && this.localizeQuestion == exchange.localizeQuestion && Intrinsics.areEqual(this.sourceArticle, exchange.sourceArticle);
        }

        public int hashCode() {
            int iHashCode = ((((this.question.hashCode() * 31) + this.answer.hashCode()) * 31) + Boolean.hashCode(this.localizeQuestion)) * 31;
            CustomerSupportArticle customerSupportArticle = this.sourceArticle;
            return iHashCode + (customerSupportArticle == null ? 0 : customerSupportArticle.hashCode());
        }

        public String toString() {
            return "Exchange(question=" + this.question + ", answer=" + this.answer + ", localizeQuestion=" + this.localizeQuestion + ", sourceArticle=" + this.sourceArticle + ")";
        }

        public Exchange(String question, String answer, boolean z, CustomerSupportArticle customerSupportArticle) {
            Intrinsics.checkNotNullParameter(question, "question");
            Intrinsics.checkNotNullParameter(answer, "answer");
            this.question = question;
            this.answer = answer;
            this.localizeQuestion = z;
            this.sourceArticle = customerSupportArticle;
        }

        public /* synthetic */ Exchange(String str, String str2, boolean z, CustomerSupportArticle customerSupportArticle, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i & 4) != 0 ? false : z, (i & 8) != 0 ? null : customerSupportArticle);
        }

        public final String getAnswer() {
            return this.answer;
        }

        public final boolean getLocalizeQuestion() {
            return this.localizeQuestion;
        }

        public final String getQuestion() {
            return this.question;
        }

        public final String localize(String text, String language, Function1<? super String, String> fallback) {
            String strLocalize;
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(language, "language");
            Intrinsics.checkNotNullParameter(fallback, "fallback");
            CustomerSupportArticle customerSupportArticle = this.sourceArticle;
            return (customerSupportArticle == null || (strLocalize = customerSupportArticle.localize(text, language, fallback)) == null) ? fallback.invoke(text) : strLocalize;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getDraft() {
        return (String) this.draft.getValue();
    }

    public final void setDraft(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.draft.setValue(str);
    }

    public final SnapshotStateList<Exchange> getExchanges() {
        return this.exchanges;
    }

    private final void setArticles(List<CustomerSupportArticle> list) {
        this.articles.setValue(list);
    }

    public final List<CustomerSupportArticle> getArticles() {
        return (List) this.articles.getValue();
    }

    public final List<CustomerSupportArticle> getSuggestions() {
        List<CustomerSupportArticle> articles = getArticles();
        ArrayList arrayList = new ArrayList();
        for (Object obj : articles) {
            if (((CustomerSupportArticle) obj).getSuggested()) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.take(arrayList, 6);
    }

    public final void applyArticles$app(List<CustomerSupportArticle> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setArticles(value);
    }

    public final String localize(String text, String language, Function1<? super String, String> fallback) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(language, "language");
        Intrinsics.checkNotNullParameter(fallback, "fallback");
        for (CustomerSupportArticle customerSupportArticle : getArticles()) {
            if (Intrinsics.areEqual(text, customerSupportArticle.getQuestion()) || Intrinsics.areEqual(text, customerSupportArticle.getAnswer())) {
                return customerSupportArticle.localize(text, language, fallback);
            }
        }
        return fallback.invoke(text);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void send$default(CustomerSupportChat customerSupportChat, String str, CustomerSupportArticle customerSupportArticle, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            str = customerSupportChat.getDraft();
        }
        if ((i & 2) != 0) {
            customerSupportArticle = null;
        }
        if ((i & 4) != 0) {
            function1 = new Function1() { // from class: com.example.xie.workbench.CustomerSupportChat$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return CustomerSupportChat.send$lambda$1((String) obj2);
                }
            };
        }
        customerSupportChat.send(str, customerSupportArticle, function1);
    }

    public final void send(String question, CustomerSupportArticle article, Function1<? super String, String> translate) {
        CustomerSupportArticle customerSupportArticle;
        String answer;
        Intrinsics.checkNotNullParameter(question, "question");
        Intrinsics.checkNotNullParameter(translate, "translate");
        String string = StringsKt.trim((CharSequence) question).toString();
        if (string.length() != 0 && question.length() <= 1000) {
            String strNormalize = CustomerSupportKnowledge.INSTANCE.normalize(string);
            if (article == null) {
                List<CustomerSupportArticle> articles = getArticles();
                ArrayList arrayList = new ArrayList();
                for (Object obj : articles) {
                    if (((CustomerSupportArticle) obj).matches(strNormalize, translate)) {
                        arrayList.add(obj);
                    }
                }
                customerSupportArticle = (CustomerSupportArticle) CollectionsKt.singleOrNull((List) arrayList);
            } else {
                customerSupportArticle = article;
            }
            SnapshotStateList<Exchange> snapshotStateList = this.exchanges;
            if (customerSupportArticle == null || (answer = customerSupportArticle.getAnswer()) == null) {
                answer = CustomerSupportKnowledge.FALLBACK;
            }
            snapshotStateList.add(new Exchange(string, answer, article != null, customerSupportArticle));
            if (this.exchanges.size() > 100) {
                this.exchanges.remove(0);
            }
            if (article == null) {
                setDraft("");
            }
        }
    }
}
