package com.example.xie.workbench;

import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import org.bouncycastle.i18n.TextBundle;

/* compiled from: CustomerSupportChat.kt */
@Metadata(m443d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007H\u0002J$\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0015J\u000e\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011¨\u0006\u0018"}, m444d2 = {"Lcom/example/xie/workbench/CustomerSupportKnowledge;", "", "<init>", "()V", "MAX_QUESTION_LENGTH", "", "FALLBACK", "", "article", "Lcom/example/xie/workbench/CustomerSupportArticle;", "id", "question", "answer", "pattern", "articles", "", "getArticles", "()Ljava/util/List;", "suggestions", "getSuggestions", "translate", "Lkotlin/Function1;", "normalize", TextBundle.TEXT_ENTRY, "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class CustomerSupportKnowledge {
    public static final int $stable;
    public static final String FALLBACK = "实在抱歉，这个问题小金还没遇到过，请您联系咱们的人工客服解决。";
    public static final CustomerSupportKnowledge INSTANCE;
    public static final int MAX_QUESTION_LENGTH = 1000;
    private static final List<CustomerSupportArticle> articles;
    private static final List<CustomerSupportArticle> suggestions;

    static final String answer$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    private CustomerSupportKnowledge() {
    }

    private final CustomerSupportArticle article(String id, String question, String answer, String pattern) {
        return new CustomerSupportArticle(id, question, answer, new Regex(pattern, RegexOption.IGNORE_CASE), null, false, null, 112, null);
    }

    public final List<CustomerSupportArticle> getArticles() {
        return articles;
    }

    static {
        CustomerSupportKnowledge customerSupportKnowledge = new CustomerSupportKnowledge();
        INSTANCE = customerSupportKnowledge;
        List<CustomerSupportArticle> listOf = CollectionsKt.listOf((Object[]) new CustomerSupportArticle[]{customerSupportKnowledge.article("connect", "机器连接不上怎么办？", "1. 确认写字机已接通电源。\n2. 打开底部“机器”，点击“搜索设备”。\n3. 蓝牙连接：打开手机蓝牙并允许相关权限，再选择设备连接。\n4. USB连接：确认手机支持USB主机模式，接好数据线和OTG转接头，并允许USB访问。\n\n仍无法连接时，请在“我的 → 反馈问题”提交具体提示。", "(?:(?:写字机|机器|设备|串口|usb|蓝牙)(?:一直|总是|怎么都|为什么)?(?:连接不上|连不上|连接失败|无法连接|不能连接|未连接|没连接|无法识别|识别不了|找不到)(?:了)?(?:怎么办|怎么解决)?|(?:连接不上|连不上)(?:写字机|机器|设备)(?:怎么办)?|(?:怎么|如何)(?:连接|连上)(?:写字机|机器|设备|蓝牙|usb)|(?:写字机|机器|设备|蓝牙|usb)(?:怎么|如何)连接|搜索设备(?:失败|找不到设备|没有找到设备)(?:怎么办)?)"), customerSupportKnowledge.article("start", "怎么开始书写？", "1. 在“创作”选择笔记、格子或翻糖雕刻。\n2. 输入或导入内容，设置页面参数并选择字体。\n3. 点击“更新”，核对预览。\n4. 打开“机器”，搜索并连接设备。\n5. 返回创作页，确认笔尖位置和书写权限，再点击“书写”。\n\n需要逐步指引时，打开创作页右上角菜单中的“操作演示”。", "(?:(?:第一次使用|刚开始用|新手)?(?:怎么|如何)(?:使用金干书写|使用这个软件|使用软件|开始书写|开始写字|让机器写字)|(?:金干书写|软件)(?:怎么用|如何使用)|开始书写的步骤)"), customerSupportKnowledge.article("font-import", "怎么导入自己的字体？", "1. 在创作页打开“选择字体”，点击“导入字体”。\n2. 选择手机中的字体文件，等待导入完成。\n3. 勾选需要的字体并确认。\n4. 回到创作页点击“更新”，检查预览。", "(?:(?:怎么|如何|在哪|在哪里|怎样)(?:导入|添加|安装)(?:自己的|本地的|本地|自己写的)?字体|(?:自己的|本地)?字体(?:怎么|如何)(?:导入|添加|安装))"), customerSupportKnowledge.article("area", "书写区域怎么设置？", "1. 在笔记或格子创作页打开“页面参数”。\n2. 按纸张实测值设置书写区域，单位是毫米，不包含四周空白。\n3. 笔记设置宽、高和行数；格子还需设置列数。\n4. 确认后点击“更新”，检查内容位置。\n\n请使用实际尺寸，不要照搬演示数值。", "(?:(?:怎么|如何|怎样)(?:设置|测量|调整)(?:书写区域|纸张尺寸|页面尺寸|本子尺寸)|(?:书写区域|纸张尺寸|页面尺寸|本子尺寸)(?:的尺寸)?(?:怎么|如何)(?:设置|测量|调整)|书写区域(?:是什么单位|用什么单位|包括空白边缘吗)|(?:横线本|笔记|作文格|格子)(?:的)?(?:行数|列数|宽高)(?:怎么|如何)设置)"), customerSupportKnowledge.article(OptionalModuleUtils.OCR, "怎么导入图片文字？", "1. 在笔记或格子创作页打开“输入内容”。\n2. 点击“图片 / PDF”，选择图片或PDF进行文字识别。\n3. 校对识别结果并确认。\n4. 回到创作页点击“更新”，检查预览。", "(?:(?:怎么|如何|怎样)(?:把)?(?:图片|照片|pdf)(?:里|中|里面)?(?:的)?文字(?:导入|识别|提取)|(?:怎么|如何|怎样)(?:导入|识别|提取)(?:图片|照片|pdf)(?:里|中)?(?:的)?文字|(?:图片|照片|pdf)(?:里|中)?(?:的)?文字(?:怎么|如何)(?:导入|识别|提取)|(?:怎么|如何)(?:识别图片文字|使用ocr))"), customerSupportKnowledge.article("preview", "修改内容后预览没变化？", "1. 在“输入内容”中修改后，先确认提交。\n2. 回到创作页点击“更新”，重新生成预览。\n3. 修改字体或页面参数后，也请更新并核对内容、位置和尺寸。", "(?:(?:修改|改了|修改了|更改)(?:内容|文字|字体|尺寸)(?:后)?预览(?:没变化|没有变化|没变|不更新)(?:怎么办)?|预览(?:没变化|没有变化|没变|不更新|没有更新)(?:怎么办)?|(?:怎么|如何)(?:更新|刷新|生成)(?:书写)?预览|(?:更新|刷新)预览)"), customerSupportKnowledge.article("text-import", "怎么导入 Word 或 TXT 文档？", "1. 在笔记或格子创作页打开“输入内容”。\n2. 点击“导入文档”，选择TXT、DOC或DOCX文件。\n3. 检查文字、换行和需要校对的公式，确认导入。\n4. 回到创作页点击“更新”，检查预览。", "(?:(?:怎么|如何|怎样)(?:导入|打开)(?:word|txt|docx|doc|文字|文本)(?:文档|文件|内容)?|(?:word|txt|docx|doc)(?:文档|文件)?(?:怎么|如何)导入|导入文档支持哪些格式)"), customerSupportKnowledge.article("font-select", "怎么选择或混合多种字体？", "1. 在创作页打开“选择字体”。\n2. 搜索并勾选需要的字体，最多可选择5种。\n3. 确认后点击“更新”，检查预览再书写。", "(?:(?:怎么|如何)(?:选择|更换|切换)(?:书写)?字体|(?:怎么|如何)(?:混合|混用|使用多种)字体|(?:最多|可以)混合几种字体|字体(?:怎么|如何)(?:选择|切换|更换|混合))"), customerSupportKnowledge.article("tutorial", "在哪里看操作演示？", "1. 打开“创作”页右上角菜单。\n2. 点击“操作演示”。\n3. 选择“笔记操作演示”。\n\n演示使用独立示例，不会覆盖你的内容，也不会驱动机器。", "(?:(?:在哪|在哪里|哪里|怎么|如何)(?:看|打开|找到)?(?:操作演示|新手指引|使用教程|操作教程|教程)|(?:操作演示|新手指引|使用教程|操作教程|教程)(?:在哪|在哪里|怎么打开)|(?:有没有|有)(?:操作演示|使用教程|新手教程))"), customerSupportKnowledge.article("feedback", "怎么反馈问题？", "1. 打开底部“我的”。\n2. 点击“反馈问题”，填写具体问题。\n3. 可选填手机、QQ或邮箱，方便联系。\n4. 点击“提交”，等待提交成功提示。\n\n请勿填写密码或短信验证码。", "(?:(?:怎么|如何|在哪|在哪里)(?:反馈问题|提交反馈|反馈故障|提建议)|(?:问题反馈|反馈入口)(?:在哪|在哪里)|(?:怎么|如何)反馈)"), customerSupportKnowledge.article("update", "怎么检查软件更新？", "1. 打开“我的 → 版本”。\n2. 点击“检测新版本”。\n3. 有新版本时，按提示下载并安装。\n\n请先结束书写任务，再进行升级。", "(?:(?:怎么|如何|在哪|在哪里)(?:检查更新|更新软件|升级软件|更新版本|升级版本)|(?:软件更新|检查更新|更新入口)(?:在哪|在哪里)|(?:怎么|如何)(?:更新|升级)(?:金干书写|软件))"), customerSupportKnowledge.article("language", "怎么切换语言？", "1. 打开底部“设置”。\n2. 点击“坐标系”下方的“语言”。\n3. 选择需要的界面语言。", "(?:(?:怎么|如何|在哪|在哪里)(?:切换|设置|更换)(?:界面)?语言|(?:语言|界面语言)(?:怎么|如何)(?:切换|设置|更换))")});
        articles = listOf;
        suggestions = CollectionsKt.take(listOf, 6);
        $stable = 8;
    }

    public final List<CustomerSupportArticle> getSuggestions() {
        return suggestions;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ String answer$default(CustomerSupportKnowledge customerSupportKnowledge, String str, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = new Function1() { // from class: com.example.xie.workbench.CustomerSupportKnowledge$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return CustomerSupportKnowledge.answer$lambda$0((String) obj2);
                }
            };
        }
        return customerSupportKnowledge.answer(str, function1);
    }

    public final String answer(String question, Function1<? super String, String> translate) {
        String answer;
        Intrinsics.checkNotNullParameter(question, "question");
        Intrinsics.checkNotNullParameter(translate, "translate");
        if (!StringsKt.isBlank(question) && question.length() <= 1000) {
            String normalize = normalize(question);
            List<CustomerSupportArticle> list = articles;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((CustomerSupportArticle) obj).matches(normalize, translate)) {
                    arrayList.add(obj);
                }
            }
            CustomerSupportArticle customerSupportArticle = (CustomerSupportArticle) CollectionsKt.singleOrNull((List) arrayList);
            if (customerSupportArticle != null && (answer = customerSupportArticle.getAnswer()) != null) {
                return answer;
            }
        }
        return FALLBACK;
    }

    public final String normalize(String text) {
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(text, "text");
        String str = text;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (!CharsKt.isWhitespace(charAt) && !StringsKt.contains$default((CharSequence) "，。？！?!,.“”\"'：:；;", charAt, false, 2, (Object) null)) {
                sb.append(charAt);
            }
        }
        String sb2 = sb.toString();
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = sb2.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        List listOf = CollectionsKt.listOf((Object[]) new String[]{"您好", "你好", "小金", "请问一下", "请问", "麻烦", "我想知道", "我想问一下", "我想问", "我想", "请教一下", "我的", "我", "目前", "现在"});
        List listOf2 = CollectionsKt.listOf((Object[]) new String[]{"谢谢您", "谢谢你", "谢谢", "一下", "呢", "呀", "啊"});
        while (true) {
            Iterator it = listOf.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (StringsKt.startsWith$default(lowerCase, (String) obj, false, 2, (Object) null)) {
                    break;
                }
            }
            String str2 = (String) obj;
            if (str2 == null) {
                break;
            }
            lowerCase = StringsKt.removePrefix(lowerCase, (CharSequence) str2);
        }
        while (true) {
            Iterator it2 = listOf2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj2 = null;
                    break;
                }
                obj2 = it2.next();
                if (StringsKt.endsWith$default(lowerCase, (String) obj2, false, 2, (Object) null)) {
                    break;
                }
            }
            String str3 = (String) obj2;
            if (str3 == null) {
                return lowerCase;
            }
            lowerCase = StringsKt.removeSuffix(lowerCase, (CharSequence) str3);
        }
    }
}
