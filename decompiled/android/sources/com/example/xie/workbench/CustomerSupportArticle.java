package com.example.xie.workbench;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.bouncycastle.i18n.TextBundle;

/* JADX INFO: compiled from: CustomerSupportChat.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012 \b\u0002\u0010\f\u001a\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000e0\r¢\u0006\u0004\b\u000f\u0010\u0010J*\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u00032\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030!J\"\u0010\"\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u00032\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030!J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0007HÆ\u0003J\u000f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\t\u0010*\u001a\u00020\u000bHÆ\u0003J!\u0010+\u001a\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000e0\rHÆ\u0003Jm\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2 \b\u0002\u0010\f\u001a\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000e0\rHÆ\u0001J\u0013\u0010-\u001a\u00020\u000b2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u000200HÖ\u0001J\t\u00101\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR)\u0010\f\u001a\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u00062"}, m444d2 = {"Lcom/example/xie/workbench/CustomerSupportArticle;", "", "id", "", "question", "answer", "pattern", "Lkotlin/text/Regex;", "aliases", "", "suggested", "", "translations", "", "Lkotlin/Pair;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/text/Regex;Ljava/util/List;ZLjava/util/Map;)V", "getId", "()Ljava/lang/String;", "getQuestion", "getAnswer", "getPattern", "()Lkotlin/text/Regex;", "getAliases", "()Ljava/util/List;", "getSuggested", "()Z", "getTranslations", "()Ljava/util/Map;", "localize", TextBundle.TEXT_ENTRY, "language", "fallback", "Lkotlin/Function1;", "matches", "normalized", "translate", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final /* data */ class CustomerSupportArticle {
    public static final int $stable = 8;
    private final List<String> aliases;
    private final String answer;
    private final String id;
    private final Regex pattern;
    private final String question;
    private final boolean suggested;
    private final Map<String, Pair<String, String>> translations;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CustomerSupportArticle copy$default(CustomerSupportArticle customerSupportArticle, String str, String str2, String str3, Regex regex, List list, boolean z, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = customerSupportArticle.id;
        }
        if ((i & 2) != 0) {
            str2 = customerSupportArticle.question;
        }
        if ((i & 4) != 0) {
            str3 = customerSupportArticle.answer;
        }
        if ((i & 8) != 0) {
            regex = customerSupportArticle.pattern;
        }
        if ((i & 16) != 0) {
            list = customerSupportArticle.aliases;
        }
        if ((i & 32) != 0) {
            z = customerSupportArticle.suggested;
        }
        if ((i & 64) != 0) {
            map = customerSupportArticle.translations;
        }
        boolean z2 = z;
        Map map2 = map;
        List list2 = list;
        String str4 = str3;
        return customerSupportArticle.copy(str, str2, str4, regex, list2, z2, map2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getQuestion() {
        return this.question;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAnswer() {
        return this.answer;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Regex getPattern() {
        return this.pattern;
    }

    public final List<String> component5() {
        return this.aliases;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getSuggested() {
        return this.suggested;
    }

    public final Map<String, Pair<String, String>> component7() {
        return this.translations;
    }

    public final CustomerSupportArticle copy(String id, String question, String answer, Regex pattern, List<String> aliases, boolean suggested, Map<String, Pair<String, String>> translations) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(question, "question");
        Intrinsics.checkNotNullParameter(answer, "answer");
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        Intrinsics.checkNotNullParameter(aliases, "aliases");
        Intrinsics.checkNotNullParameter(translations, "translations");
        return new CustomerSupportArticle(id, question, answer, pattern, aliases, suggested, translations);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomerSupportArticle)) {
            return false;
        }
        CustomerSupportArticle customerSupportArticle = (CustomerSupportArticle) other;
        return Intrinsics.areEqual(this.id, customerSupportArticle.id) && Intrinsics.areEqual(this.question, customerSupportArticle.question) && Intrinsics.areEqual(this.answer, customerSupportArticle.answer) && Intrinsics.areEqual(this.pattern, customerSupportArticle.pattern) && Intrinsics.areEqual(this.aliases, customerSupportArticle.aliases) && this.suggested == customerSupportArticle.suggested && Intrinsics.areEqual(this.translations, customerSupportArticle.translations);
    }

    public int hashCode() {
        return (((((((((((this.id.hashCode() * 31) + this.question.hashCode()) * 31) + this.answer.hashCode()) * 31) + this.pattern.hashCode()) * 31) + this.aliases.hashCode()) * 31) + Boolean.hashCode(this.suggested)) * 31) + this.translations.hashCode();
    }

    public String toString() {
        return "CustomerSupportArticle(id=" + this.id + ", question=" + this.question + ", answer=" + this.answer + ", pattern=" + this.pattern + ", aliases=" + this.aliases + ", suggested=" + this.suggested + ", translations=" + this.translations + ")";
    }

    public CustomerSupportArticle(String id, String question, String answer, Regex pattern, List<String> aliases, boolean z, Map<String, Pair<String, String>> translations) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(question, "question");
        Intrinsics.checkNotNullParameter(answer, "answer");
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        Intrinsics.checkNotNullParameter(aliases, "aliases");
        Intrinsics.checkNotNullParameter(translations, "translations");
        this.id = id;
        this.question = question;
        this.answer = answer;
        this.pattern = pattern;
        this.aliases = aliases;
        this.suggested = z;
        this.translations = translations;
    }

    public final String getId() {
        return this.id;
    }

    public final String getQuestion() {
        return this.question;
    }

    public final String getAnswer() {
        return this.answer;
    }

    public final Regex getPattern() {
        return this.pattern;
    }

    public /* synthetic */ CustomerSupportArticle(String str, String str2, String str3, Regex regex, List list, boolean z, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, regex, (i & 16) != 0 ? CollectionsKt.emptyList() : list, (i & 32) != 0 ? true : z, (i & 64) != 0 ? MapsKt.emptyMap() : map);
    }

    public final List<String> getAliases() {
        return this.aliases;
    }

    public final boolean getSuggested() {
        return this.suggested;
    }

    public final Map<String, Pair<String, String>> getTranslations() {
        return this.translations;
    }

    public final String localize(String text, String language, Function1<? super String, String> fallback) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(language, "language");
        Intrinsics.checkNotNullParameter(fallback, "fallback");
        Pair<String, String> pair = this.translations.get(language);
        if (pair == null) {
            return fallback.invoke(text);
        }
        if (Intrinsics.areEqual(text, this.question)) {
            return pair.getFirst();
        }
        return Intrinsics.areEqual(text, this.answer) ? pair.getSecond() : fallback.invoke(text);
    }

    public final boolean matches(String normalized, Function1<? super String, String> translate) {
        Intrinsics.checkNotNullParameter(normalized, "normalized");
        Intrinsics.checkNotNullParameter(translate, "translate");
        if (Intrinsics.areEqual(CustomerSupportKnowledge.INSTANCE.normalize(this.question), normalized) || Intrinsics.areEqual(CustomerSupportKnowledge.INSTANCE.normalize(translate.invoke(this.question)), normalized)) {
            return true;
        }
        List<String> list = this.aliases;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(CustomerSupportKnowledge.INSTANCE.normalize((String) it.next()), normalized)) {
                    return true;
                }
            }
        }
        return this.pattern.matches(normalized);
    }
}
