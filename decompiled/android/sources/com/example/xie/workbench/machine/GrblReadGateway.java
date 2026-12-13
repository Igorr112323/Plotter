package com.example.xie.workbench.machine;

import androidx.core.app.NotificationCompat;
import com.example.xie.workbench.machine.WritePermitVerifier;
import com.example.xie.workbench.writing.TrialWritePolicy;
import com.google.android.gms.actions.SearchIntents;
import java.io.Closeable;
import java.io.IOException;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.UByte;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;

/* compiled from: GrblProtocol.kt */
@Metadata(m443d1 = {"\u0000ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010#\n\u0002\b\u0014\n\u0002\u0010\u0012\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u0005\n\u0002\b\u001c\b\u0001\u0018\u0000 \u009a\u00022\u00020\u0001:\f\u0095\u0002\u0096\u0002\u0097\u0002\u0098\u0002\u0099\u0002\u009a\u0002Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007\u0012:\b\u0002\u0010\t\u001a4\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\n¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010M\u001a\u0004\u0018\u00010N2\u0006\u0010O\u001a\u00020\u001eH\u0000¢\u0006\u0002\bPJ\u000f\u0010y\u001a\u0004\u0018\u00010NH\u0000¢\u0006\u0002\bzJ\b\u0010{\u001a\u00020\u0011H\u0002J\r\u0010|\u001a\u00020\u0011H\u0000¢\u0006\u0002\b}J\u0019\u0010\u0086\u0001\u001a\u00020\u00112\r\u0010\u0087\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0007H\u0082\bJ\u001b\u0010\u0088\u0001\u001a\u00020\u00112\u0007\u0010\u0089\u0001\u001a\u00020\u000f2\u0007\u0010\u0087\u0001\u001a\u00020\u000fH\u0002J\u0012\u0010\u008a\u0001\u001a\u00020\u000f2\t\b\u0002\u0010\u008b\u0001\u001a\u00020,J\u000f\u0010\u008f\u0001\u001a\u00020\u00112\u0006\u00100\u001a\u00020\u000bJ0\u0010\u0090\u0001\u001a\u00020\u00112\r\u0010\u0091\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0\"2\r\u0010\u0092\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0\"2\t\b\u0002\u0010\u0093\u0001\u001a\u00020\u000bJ\u000f\u0010\u0096\u0001\u001a\u00020\u00112\u0006\u00100\u001a\u00020\u000bJ\u0016\u0010\u0097\u0001\u001a\u00020\u00112\r\u0010\u0092\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0\"J\u0012\u0010\u0098\u0001\u001a\u0004\u0018\u00010X2\u0007\u0010\u0099\u0001\u001a\u00020\u000fJ\u0007\u0010\u009a\u0001\u001a\u00020\u000bJ\u0012\u0010\u009b\u0001\u001a\u00020\u00112\u0007\u0010\u009c\u0001\u001a\u00020XH\u0002J\u0012\u0010\u009d\u0001\u001a\u00020\u000b2\u0007\u0010\u0099\u0001\u001a\u00020\u000fH\u0002J\u0012\u0010\u009e\u0001\u001a\u00020\u000b2\u0007\u0010\u0099\u0001\u001a\u00020\u000fH\u0002J\t\u0010\u009f\u0001\u001a\u00020\u0011H\u0002J\u001c\u0010 \u0001\u001a\u00020\u00112\b\u0010¡\u0001\u001a\u00030¢\u00012\u0007\u0010£\u0001\u001a\u00020,H\u0002J\t\u0010¤\u0001\u001a\u00020\u0011H\u0002J\u0019\u0010¥\u0001\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\u001c\u0010¦\u0001\u001a\u00020,2\b\u0010¡\u0001\u001a\u00030¢\u00012\u0007\u0010§\u0001\u001a\u00020,H\u0002J\u001c\u0010¨\u0001\u001a\u00020\u00112\b\u0010©\u0001\u001a\u00030¢\u00012\u0007\u0010§\u0001\u001a\u00020,H\u0002J+\u0010ª\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0\"2\b\u0010ª\u0001\u001a\u00030«\u00012\t\b\u0002\u0010§\u0001\u001a\u00020\bH\u0086@¢\u0006\u0003\u0010¬\u0001J.\u0010\u00ad\u0001\u001a\u00030®\u00012\r\u0010¯\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00072\t\b\u0002\u0010§\u0001\u001a\u00020\bH\u0080@¢\u0006\u0006\b°\u0001\u0010±\u0001J\u0013\u0010²\u0001\u001a\u00020\u000b2\b\u0010O\u001a\u0004\u0018\u00010\u001eH\u0002JL\u0010³\u0001\u001a\u00020o2\u0007\u0010´\u0001\u001a\u00020\u000b2\r\u0010¯\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00072\u000b\b\u0002\u0010µ\u0001\u001a\u0004\u0018\u00010\u001e2\u0015\b\u0002\u0010¶\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00110DH\u0086@¢\u0006\u0003\u0010·\u0001J\u001f\u0010¸\u0001\u001a\u00020X2\r\u0010¯\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007H\u0086@¢\u0006\u0003\u0010¹\u0001J\u0019\u0010º\u0001\u001a\u00020X2\u0007\u0010»\u0001\u001a\u00020\u001eH\u0086@¢\u0006\u0003\u0010¼\u0001J\u008a\u0001\u0010½\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0\"2\n\u0010ª\u0001\u001a\u0005\u0018\u00010«\u00012\t\b\u0002\u0010§\u0001\u001a\u00020\b2\u000b\b\u0002\u0010¾\u0001\u001a\u0004\u0018\u00010\u000f2\u000f\b\u0002\u0010¯\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00072\t\b\u0002\u0010¿\u0001\u001a\u00020\u000b2\u000b\b\u0002\u0010µ\u0001\u001a\u0004\u0018\u00010\u001e2\u000b\b\u0002\u0010À\u0001\u001a\u0004\u0018\u00010\u000f2\u000b\b\u0002\u0010Á\u0001\u001a\u0004\u0018\u00010\u001e2\u000b\b\u0002\u0010Â\u0001\u001a\u0004\u0018\u00010\u001eH\u0082@¢\u0006\u0003\u0010Ã\u0001J*\u0010Ä\u0001\u001a\u00020\u000b2\r\u0010¯\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00072\t\b\u0002\u0010§\u0001\u001a\u00020\bH\u0086@¢\u0006\u0003\u0010±\u0001J(\u0010Å\u0001\u001a\u00020\u00112\u0007\u0010Æ\u0001\u001a\u00020\u000b2\r\u0010¯\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007H\u0086@¢\u0006\u0003\u0010Ç\u0001J&\u0010È\u0001\u001a\t\u0012\u0005\u0012\u00030É\u00010\"2\r\u0010¯\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007H\u0086@¢\u0006\u0003\u0010¹\u0001JL\u0010Ê\u0001\u001a\t\u0012\u0005\u0012\u00030É\u00010\"2\u000e\u0010Ë\u0001\u001a\t\u0012\u0005\u0012\u00030É\u00010\"2\u0014\u0010Ì\u0001\u001a\u000f\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u000f0Í\u00012\r\u0010¯\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007H\u0086@¢\u0006\u0003\u0010Î\u0001JN\u0010Ï\u0001\u001a\t\u0012\u0005\u0012\u00030É\u00010\"2\u0010\u0010Ë\u0001\u001a\u000b\u0012\u0005\u0012\u00030É\u0001\u0018\u00010\"2\u0014\u0010Ì\u0001\u001a\u000f\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u000f0Í\u00012\r\u0010¯\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007H\u0082@¢\u0006\u0003\u0010Î\u0001J(\u0010Ð\u0001\u001a\u00020\u00112\u0007\u0010Ñ\u0001\u001a\u00020\u001e2\u0007\u0010Ò\u0001\u001a\u0002052\r\u0010Ó\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007J\u001f\u0010Ô\u0001\u001a\u00020\u00112\u0007\u0010Ñ\u0001\u001a\u00020\u001e2\r\u0010Ó\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007J\u001f\u0010Õ\u0001\u001a\u00020\u00112\u0007\u0010Ñ\u0001\u001a\u00020\u001e2\r\u0010Ó\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007J\u0019\u0010Ö\u0001\u001a\u00020\u00112\u0007\u0010»\u0001\u001a\u00020\u001e2\u0007\u0010Ò\u0001\u001a\u000205J\t\u0010×\u0001\u001a\u00020\u0011H\u0002J\t\u0010Ü\u0001\u001a\u00020\u0011H\u0002J\u0013\u0010Ý\u0001\u001a\u00020\u00112\b\u0010©\u0001\u001a\u00030¢\u0001H\u0002J\u0013\u0010Þ\u0001\u001a\u00030¢\u00012\u0007\u0010ß\u0001\u001a\u00020\u000fH\u0002Jj\u0010à\u0001\u001a\u00020\u000b2\t\b\u0002\u0010§\u0001\u001a\u00020\b2\u000b\b\u0002\u0010á\u0001\u001a\u0004\u0018\u00010,2+\b\u0002\u0010â\u0001\u001a$\b\u0001\u0012\u0004\u0012\u00020\u001e\u0012\u000e\u0012\f\u0012\u0007\u0012\u0005\u0018\u00010ä\u00010ã\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0018\u00010\n2\u0013\u0010å\u0001\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u00110DH\u0086@¢\u0006\u0003\u0010æ\u0001J0\u0010ç\u0001\u001a\u00020\u000b2\t\b\u0002\u0010§\u0001\u001a\u00020\b2\u0013\u0010å\u0001\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u00110DH\u0086@¢\u0006\u0003\u0010è\u0001J4\u0010é\u0001\u001a\u00020\u00112\u0007\u0010ê\u0001\u001a\u00020\u001e2\u0007\u0010ë\u0001\u001a\u00020\b2\u0007\u0010ì\u0001\u001a\u00020,2\u0007\u0010§\u0001\u001a\u00020\bH\u0082@¢\u0006\u0003\u0010í\u0001Jo\u0010î\u0001\u001a\u00020\u000b2\u0007\u0010§\u0001\u001a\u00020\b2\t\u0010á\u0001\u001a\u0004\u0018\u00010,2\u0007\u0010ï\u0001\u001a\u00020\u000b2\u0013\u0010å\u0001\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u00110D2+\b\u0002\u0010â\u0001\u001a$\b\u0001\u0012\u0004\u0012\u00020\u001e\u0012\u000e\u0012\f\u0012\u0007\u0012\u0005\u0018\u00010ä\u00010ã\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0018\u00010\nH\u0082@¢\u0006\u0003\u0010ð\u0001J$\u0010ñ\u0001\u001a\u00020\u00112\u0007\u0010ò\u0001\u001a\u00020,2\t\b\u0002\u0010§\u0001\u001a\u00020\bH\u0086@¢\u0006\u0003\u0010ó\u0001J\u0007\u0010ô\u0001\u001a\u00020\u0011J\u0007\u0010õ\u0001\u001a\u00020\u0011J\u0010\u0010ö\u0001\u001a\u00020\u0011H\u0086@¢\u0006\u0003\u0010÷\u0001J_\u0010ø\u0001\u001a\u00020\u000b2\t\b\u0002\u0010ù\u0001\u001a\u00020,2\u0015\b\u0002\u0010å\u0001\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u00110D2+\b\u0002\u0010â\u0001\u001a$\b\u0001\u0012\u0004\u0012\u00020\u001e\u0012\u000e\u0012\f\u0012\u0007\u0012\u0005\u0018\u00010ä\u00010ã\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0018\u00010\nH\u0082@¢\u0006\u0003\u0010ú\u0001J\u0007\u0010û\u0001\u001a\u00020\u0011J\u0007\u0010ü\u0001\u001a\u00020\u0017J\t\u0010ý\u0001\u001a\u00020\u000bH\u0002J\u001b\u0010þ\u0001\u001a\u00020\u00112\u0007\u00100\u001a\u00030ÿ\u00012\u0007\u0010\u0080\u0002\u001a\u00020\u000fH\u0002J\u0007\u0010\u0081\u0002\u001a\u00020\u000bJ\u0019\u0010\u0082\u0002\u001a\u00020X2\u0007\u0010§\u0001\u001a\u00020\bH\u0082@¢\u0006\u0003\u0010\u0083\u0002J\"\u0010\u0084\u0002\u001a\u00020\u00112\u0007\u0010§\u0001\u001a\u00020\b2\u0007\u0010ë\u0001\u001a\u00020\bH\u0082@¢\u0006\u0003\u0010\u0085\u0002J\u001b\u0010\u0086\u0002\u001a\u00020\u000b2\t\b\u0002\u0010§\u0001\u001a\u00020\bH\u0086@¢\u0006\u0003\u0010\u0083\u0002J\u0013\u0010\u0087\u0002\u001a\u00020\u000b2\b\u0010O\u001a\u0004\u0018\u00010\u001eH\u0002J'\u0010\u0088\u0002\u001a\u00020\u00112\u0006\u0010O\u001a\u00020\u001e2\r\u0010¯\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007H\u0086@¢\u0006\u0003\u0010\u0089\u0002J\u0018\u0010\u008a\u0002\u001a\u0004\u0018\u00010\u00112\u0007\u0010\u008b\u0002\u001a\u00020N¢\u0006\u0003\u0010\u008c\u0002J \u0010\u008d\u0002\u001a\u0004\u0018\u00010\u00112\r\u0010\u008e\u0002\u001a\b\u0012\u0004\u0012\u00020#0\"H\u0002¢\u0006\u0003\u0010\u008f\u0002J'\u0010\u0090\u0002\u001a\u00020\u00112\u0006\u0010O\u001a\u00020\u001e2\u0007\u0010\u008b\u0002\u001a\u00020N2\r\u0010¯\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007J%\u0010\u0091\u0002\u001a\u00020\u00112\u0007\u0010Ñ\u0001\u001a\u00020\u001e2\u0006\u0010O\u001a\u00020\u001e2\t\u0010Ò\u0001\u001a\u0004\u0018\u000105H\u0002J2\u0010\u0092\u0002\u001a\u00020\u00112\u0007\u0010Ñ\u0001\u001a\u00020\u001e2\u0006\u0010O\u001a\u00020\u001e2\t\u0010Ò\u0001\u001a\u0004\u0018\u0001052\r\u0010Ó\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007J\u0007\u0010\u0093\u0002\u001a\u00020\u0011J\t\u0010\u0094\u0002\u001a\u00020\u0011H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R@\u0010\t\u001a4\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0018\u001a\u00060\u0019j\u0002`\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010!\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010$\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010%R\u0016\u0010&\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010(\u001a\u0004\u0018\u00010\u000f8F¢\u0006\u0006\u001a\u0004\b)\u0010*R\u000e\u0010+\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010.\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u00101\u001a\u00020\u000b2\u0006\u00100\u001a\u00020\u000b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0010\u00104\u001a\u0004\u0018\u000105X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u00106\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u00109\u001a\u00020\u000b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b:\u00103R\u000e\u0010;\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010<\u001a\u00020\u000b2\u0006\u00100\u001a\u00020\u000b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b=\u00103R\u000e\u0010>\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010C\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0011\u0018\u00010DX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\u0010\u0010I\u001a\u0004\u0018\u00010JX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010K\u001a\u0004\u0018\u00010LX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010T\u001a\u00020S2\u0006\u00100\u001a\u00020S@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bU\u0010VR(\u0010W\u001a\u0010\u0012\u0004\u0012\u00020X\u0012\u0004\u0012\u00020\u0011\u0018\u00010DX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010F\"\u0004\bZ\u0010HR\u000e\u0010[\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010]\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b^\u00103R\u0011\u0010_\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b`\u00103R\u0011\u0010a\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\bb\u00103R\u000e\u0010c\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010d\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010eR\u0016\u0010f\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010g\u001a\u00020\b2\u0006\u00100\u001a\u00020\b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bh\u0010iR\u001c\u0010j\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\"8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bk\u0010lR\u0016\u0010m\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010n\u001a\u0004\u0018\u00010oX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010p\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010q\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010r\u001a\u00020\b2\u0006\u00100\u001a\u00020\b@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\bs\u0010iR\u001c\u0010t\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\"8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bu\u0010lR\u0016\u0010v\u001a\u0004\u0018\u00010o8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bw\u0010xR\u000e\u0010~\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0080\u0001\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010%R\u0011\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0082\u0001\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0083\u0001\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0084\u0001\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0085\u0001\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u008c\u0001\u001a\t\u0012\u0004\u0012\u00020\u000f0\u008d\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u008e\u0001\u001a\t\u0012\u0004\u0012\u00020\u000f0\u008d\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0094\u0001\u001a\u00020\u000f8F¢\u0006\u0007\u001a\u0005\b\u0095\u0001\u0010*R\u0013\u0010Ø\u0001\u001a\u00020\u000b8F¢\u0006\u0007\u001a\u0005\bÙ\u0001\u00103R\u0016\u0010Ú\u0001\u001a\u00020\u000b8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\bÛ\u0001\u00103¨\u0006\u009b\u0002"}, m444d2 = {"Lcom/example/xie/workbench/machine/GrblReadGateway;", "Ljava/io/Closeable;", "serial", "Lcom/example/xie/workbench/machine/SerialBytes;", NotificationCompat.CATEGORY_TRANSPORT, "Lcom/example/xie/workbench/machine/DeviceTransport;", "diagnosticSession", "Lkotlin/Function0;", "", "wireLog", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "outgoing", "", "message", "", "<init>", "(Lcom/example/xie/workbench/machine/SerialBytes;Lcom/example/xie/workbench/machine/DeviceTransport;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;)V", "gate", "Lkotlinx/coroutines/sync/Mutex;", "writeLock", "", "pending", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "lines", "Lkotlin/collections/ArrayDeque;", "plan", "Lcom/example/xie/workbench/machine/MotionPlan;", "maintenanceActive", "stoppedPlan", "stoppedMachinePosition", "", "", "stoppedResetGeneration", "Ljava/lang/Long;", "stoppedResetFirmware", "stopRecoveryFault", "stopRecoveryBlockReason", "getStopRecoveryBlockReason", "()Ljava/lang/String;", "pendingMotionAcks", "", "motionWriteFailed", "armedStopRecoveryId", "boundaryStopping", "value", "stoppedAtCommandBoundary", "getStoppedAtCommandBoundary", "()Z", "permit", "Lcom/example/xie/workbench/machine/WritePermitVerifier$VerifiedPlan;", "valid", "nextLine", "pageStarted", "hasDispatchedWriting", "getHasDispatchedWriting$app", "stopped", "paused", "getPaused", "holdRequested", "queuedPause", "queuedResume", "pauseSequence", "pauseRequestedAt", "onPauseDiagnostic", "Lkotlin/Function1;", "getOnPauseDiagnostic$app", "()Lkotlin/jvm/functions/Function1;", "setOnPauseDiagnostic$app", "(Lkotlin/jvm/functions/Function1;)V", "pausedPosition", "Lcom/example/xie/workbench/machine/GrblReadGateway$PausedPosition;", "plannedPauseEndpoint", "Lcom/example/xie/workbench/machine/GrblReadGateway$PlannedPauseEndpoint;", "plannedStopReturnFrame", "Lcom/example/xie/workbench/machine/MachineFrame;", "parent", "plannedStopReturnFrame$app", "resumeDeadline", "realtimeStatusVersion", "Lcom/example/xie/workbench/machine/ControllerDialect;", "dialect", "getDialect", "()Lcom/example/xie/workbench/machine/ControllerDialect;", "onStatus", "Lcom/example/xie/workbench/machine/GrblStatus;", "getOnStatus", "setOnStatus", "reportInches", "fixedMillimetreReports", "requiresCommandBoundaryStop", "getRequiresCommandBoundaryStop", "supportsReliablePause", "getSupportsReliablePause", "supportsQueuedPause", "getSupportsQueuedPause", "assumeMachineIsWork", "hardLimitsEnabled", "Ljava/lang/Boolean;", "firmwareInformation", "controllerGeneration", "getControllerGeneration", "()J", "cachedFirmwareInformation", "getCachedFirmwareInformation$app", "()Ljava/util/List;", "settingsSnapshot", "modalSnapshot", "Lcom/example/xie/workbench/machine/GrblMotionModal;", "statusReceivedAt", "lastCompleteIdleRaw", "lastStatusQueryStartedAt", "getLastStatusQueryStartedAt$app", "cachedManualSettings", "getCachedManualSettings$app", "cachedManualModal", "getCachedManualModal$app", "()Lcom/example/xie/workbench/machine/GrblMotionModal;", "recentManualFrame", "recentManualFrame$app", "invalidateInspection", "invalidateIdleObservation", "invalidateIdleObservation$app", "diagnosticLock", "recentCommunication", "traceSession", "tracedStatus", "lastMotionSent", "lastMotionAck", "latestRawStatus", "nextWritingStatus", "trace", "detail", "recordPauseDiagnostic", "stage", "diagnosticSnapshot", "recentLines", "usedPermits", "", "usedLocalJobs", "setReportInches", "configureStatusReporting", "firmware", "settings", "requireUnits", "statusUnitDescription", "getStatusUnitDescription", "setAssumeMachineIsWork", "readLimitConfiguration", "parseStatus", "line", "isReportingInches", "checkMotionStatus", NotificationCompat.CATEGORY_STATUS, "acceptStatus", "matchesRequestedRealtimeState", "clearMotionBoundary", "appendBytes", "buffer", "", "count", "enqueuePending", "observeWire", "readSerial", "timeoutMs", "writeSerial", "bytes", SearchIntents.EXTRA_QUERY, "Lcom/example/xie/workbench/machine/GrblReadGateway$Query;", "(Lcom/example/xie/workbench/machine/GrblReadGateway$Query;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readMotionConfiguration", "Lcom/example/xie/workbench/machine/GrblReadGateway$MotionConfiguration;", "stillCurrent", "readMotionConfiguration$app", "(Lkotlin/jvm/functions/Function0;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "allowsStoppedSetup", "prepareMotionModal", "synchronize", "stoppedParent", "observed", "(ZLkotlin/jvm/functions/Function0;Lcom/example/xie/workbench/machine/MotionPlan;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "confirmStationary", "(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryCompletionStatus", "expected", "(Lcom/example/xie/workbench/machine/MotionPlan;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "exchange", "maintenanceCommand", "allowUnsupportedScale", "requiredReplyPrefix", "pausedInputBoundary", "completionInputBoundary", "(Lcom/example/xie/workbench/machine/GrblReadGateway$Query;JLjava/lang/String;Lkotlin/jvm/functions/Function0;ZLcom/example/xie/workbench/machine/MotionPlan;Ljava/lang/String;Lcom/example/xie/workbench/machine/MotionPlan;Lcom/example/xie/workbench/machine/MotionPlan;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unlockAlarm", "synchronizeMode", "laser", "(ZLkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readBoardSettings", "Lcom/example/xie/workbench/machine/BoardParameter;", "saveBoardSettings", "original", "edited", "", "(Ljava/util/List;Ljava/util/Map;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "boardSettingsTransaction", "arm", "candidate", "verified", "stillValid", "armTrial", "armLocalControl", "renewPermit", "checkAuthority", "supportsBufferedWriting", "getSupportsBufferedWriting", "supportsQueuedStopReturn", "getSupportsQueuedStopReturn$app", "resetMotionAckTracking", "writeMotionBytes", "checkedMotionBytes", "command", "sendWritingBuffered", "endExclusive", "stopReturn", "Lkotlin/coroutines/Continuation;", "Lcom/example/xie/workbench/machine/GrblReadGateway$QueuedStopReturn;", "onAcknowledged", "(JLjava/lang/Integer;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendStopRecoveryBuffered", "(JLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reconcileBufferedCompletion", "active", "generation", "missing", "(Lcom/example/xie/workbench/machine/MotionPlan;JIJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendBuffered", "stopRecovery", "(JLjava/lang/Integer;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendNext", "index", "(IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestHold", "requestQueuedPause", "awaitQueuedResume", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "serveQueuedPause", "acceptedThrough", "(ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hold", "resumeVerified", "latchStop", "writeStopByte", "", AnnotatedPrivateKey.LABEL, "abort", "freshStopStatus", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "confirmStoppedInputBoundary", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "stopAfterHold", "allowsStoppedResetUnlock", "recoverStoppedResetAlarm", "(Lcom/example/xie/workbench/machine/MotionPlan;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "verifyStoppedPosition", "frame", "(Lcom/example/xie/workbench/machine/MachineFrame;)Lkotlin/Unit;", "verifyStoppedMachinePosition", "current", "(Ljava/util/List;)Lkotlin/Unit;", "finishStopInPlace", "validateStopRecovery", "armStopRecovery", "finish", "close", "PausedPosition", "PlannedPauseEndpoint", "Query", "MotionConfiguration", "QueuedStopReturn", "Companion", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class GrblReadGateway implements Closeable {
    private String armedStopRecoveryId;
    private volatile boolean assumeMachineIsWork;
    private volatile boolean boundaryStopping;
    private volatile long controllerGeneration;
    private final Object diagnosticLock;
    private final Function0<Long> diagnosticSession;
    private volatile ControllerDialect dialect;
    private volatile List<String> firmwareInformation;
    private volatile boolean fixedMillimetreReports;
    private final Mutex gate;
    private volatile Boolean hardLimitsEnabled;
    private volatile boolean holdRequested;
    private volatile String lastCompleteIdleRaw;
    private volatile int lastMotionAck;
    private volatile String lastMotionSent;
    private volatile long lastStatusQueryStartedAt;
    private volatile String latestRawStatus;
    private final ArrayDeque<String> lines;
    private boolean maintenanceActive;
    private volatile GrblMotionModal modalSnapshot;
    private boolean motionWriteFailed;
    private int nextLine;
    private long nextWritingStatus;
    private volatile Function1<? super String, Unit> onPauseDiagnostic;
    private volatile Function1<? super GrblStatus, Unit> onStatus;
    private volatile boolean pageStarted;
    private long pauseRequestedAt;
    private int pauseSequence;
    private volatile boolean paused;
    private volatile PausedPosition pausedPosition;
    private final StringBuilder pending;
    private volatile int pendingMotionAcks;
    private WritePermitVerifier.VerifiedPlan permit;
    private MotionPlan plan;
    private volatile PlannedPauseEndpoint plannedPauseEndpoint;
    private volatile boolean queuedPause;
    private volatile boolean queuedResume;
    private volatile long realtimeStatusVersion;
    private final ArrayDeque<String> recentCommunication;
    private volatile boolean reportInches;
    private volatile long resumeDeadline;
    private final SerialBytes serial;
    private volatile List<String> settingsSnapshot;
    private volatile long statusReceivedAt;
    private volatile String stopRecoveryFault;
    private volatile boolean stopped;
    private volatile boolean stoppedAtCommandBoundary;
    private List<Double> stoppedMachinePosition;
    private MotionPlan stoppedPlan;
    private List<String> stoppedResetFirmware;
    private Long stoppedResetGeneration;
    private Long traceSession;
    private String tracedStatus;
    private final DeviceTransport transport;
    private final Set<String> usedLocalJobs;
    private final Set<String> usedPermits;
    private Function0<Boolean> valid;
    private final Function2<Boolean, String, Unit> wireLog;
    private final Object writeLock;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final Regex motionCoordinateWords = new Regex(" ([XYZ])(-?[0-9.]+)");
    private static final Set<String> readOnlyCommands = SetsKt.setOf((Object[]) new String[]{"$$", "$I", "$G", "$#"});
    private static final Set<String> modalCommands = SetsKt.setOf((Object[]) new String[]{"G21", "G54", "G90", "G94"});

    static final boolean exchange$lambda$80() {
        return true;
    }

    static final boolean finish$lambda$267$lambda$266() {
        return false;
    }

    static final boolean latchStop$lambda$216() {
        return false;
    }

    static final boolean serveQueuedPause$stationary$196$lambda$191$lambda$189() {
        return false;
    }

    static final boolean valid$lambda$0() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GrblReadGateway(SerialBytes serial, DeviceTransport transport, Function0<Long> diagnosticSession, Function2<? super Boolean, ? super String, Unit> function2) {
        Intrinsics.checkNotNullParameter(serial, "serial");
        Intrinsics.checkNotNullParameter(transport, "transport");
        Intrinsics.checkNotNullParameter(diagnosticSession, "diagnosticSession");
        this.serial = serial;
        this.transport = transport;
        this.diagnosticSession = diagnosticSession;
        this.wireLog = function2;
        this.gate = MutexKt.Mutex$default(false, 1, null);
        this.writeLock = new Object();
        this.pending = new StringBuilder();
        this.lines = new ArrayDeque<>();
        this.valid = new Function0() { // from class: com.example.xie.workbench.machine.GrblReadGateway$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(GrblReadGateway.valid$lambda$0());
            }
        };
        this.dialect = ControllerDialect.GRBL;
        this.diagnosticLock = new Object();
        this.recentCommunication = new ArrayDeque<>();
        this.lastMotionSent = "未发送";
        this.lastMotionAck = -1;
        this.latestRawStatus = "未收到";
        this.usedPermits = new LinkedHashSet();
        this.usedLocalJobs = new LinkedHashSet();
    }

    public /* synthetic */ GrblReadGateway(SerialBytes serialBytes, DeviceTransport deviceTransport, C13641 c13641, Function2 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(serialBytes, (i & 2) != 0 ? DeviceTransport.USB : deviceTransport, (i & 4) != 0 ? new Function0() { // from class: com.example.xie.workbench.machine.GrblReadGateway.1
            @Override // kotlin.jvm.functions.Function0
            public final Void invoke() {
                return null;
            }
        } : c13641, (i & 8) != 0 ? null : function2);
    }

    /* renamed from: getStopRecoveryBlockReason, reason: from getter */
    public final String getStopRecoveryFault() {
        return this.stopRecoveryFault;
    }

    public final boolean getStoppedAtCommandBoundary() {
        return this.stoppedAtCommandBoundary;
    }

    /* renamed from: getHasDispatchedWriting$app, reason: from getter */
    public final boolean getPageStarted() {
        return this.pageStarted;
    }

    public final boolean getPaused() {
        return this.paused;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: GrblProtocol.kt */
    @Metadata(m443d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0006\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J7\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000f¨\u0006\u001f"}, m444d2 = {"Lcom/example/xie/workbench/machine/GrblReadGateway$PausedPosition;", "", "plan", "Lcom/example/xie/workbench/machine/MotionPlan;", "generation", "", "machine", "", "", "observedAt", "<init>", "(Lcom/example/xie/workbench/machine/MotionPlan;JLjava/util/List;J)V", "getPlan", "()Lcom/example/xie/workbench/machine/MotionPlan;", "getGeneration", "()J", "getMachine", "()Ljava/util/List;", "getObservedAt", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    static final /* data */ class PausedPosition {
        private final long generation;
        private final List<Double> machine;
        private final long observedAt;
        private final MotionPlan plan;

        public static /* synthetic */ PausedPosition copy$default(PausedPosition pausedPosition, MotionPlan motionPlan, long j, List list, long j2, int i, Object obj) {
            if ((i & 1) != 0) {
                motionPlan = pausedPosition.plan;
            }
            if ((i & 2) != 0) {
                j = pausedPosition.generation;
            }
            if ((i & 4) != 0) {
                list = pausedPosition.machine;
            }
            if ((i & 8) != 0) {
                j2 = pausedPosition.observedAt;
            }
            List list2 = list;
            return pausedPosition.copy(motionPlan, j, list2, j2);
        }

        /* renamed from: component1, reason: from getter */
        public final MotionPlan getPlan() {
            return this.plan;
        }

        /* renamed from: component2, reason: from getter */
        public final long getGeneration() {
            return this.generation;
        }

        public final List<Double> component3() {
            return this.machine;
        }

        /* renamed from: component4, reason: from getter */
        public final long getObservedAt() {
            return this.observedAt;
        }

        public final PausedPosition copy(MotionPlan plan, long generation, List<Double> machine, long observedAt) {
            Intrinsics.checkNotNullParameter(plan, "plan");
            Intrinsics.checkNotNullParameter(machine, "machine");
            return new PausedPosition(plan, generation, machine, observedAt);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PausedPosition)) {
                return false;
            }
            PausedPosition pausedPosition = (PausedPosition) other;
            return Intrinsics.areEqual(this.plan, pausedPosition.plan) && this.generation == pausedPosition.generation && Intrinsics.areEqual(this.machine, pausedPosition.machine) && this.observedAt == pausedPosition.observedAt;
        }

        public int hashCode() {
            return (((((this.plan.hashCode() * 31) + Long.hashCode(this.generation)) * 31) + this.machine.hashCode()) * 31) + Long.hashCode(this.observedAt);
        }

        public String toString() {
            return "PausedPosition(plan=" + this.plan + ", generation=" + this.generation + ", machine=" + this.machine + ", observedAt=" + this.observedAt + ")";
        }

        public PausedPosition(MotionPlan plan, long j, List<Double> machine, long j2) {
            Intrinsics.checkNotNullParameter(plan, "plan");
            Intrinsics.checkNotNullParameter(machine, "machine");
            this.plan = plan;
            this.generation = j;
            this.machine = machine;
            this.observedAt = j2;
        }

        public final long getGeneration() {
            return this.generation;
        }

        public final List<Double> getMachine() {
            return this.machine;
        }

        public final long getObservedAt() {
            return this.observedAt;
        }

        public final MotionPlan getPlan() {
            return this.plan;
        }
    }

    public final Function1<String, Unit> getOnPauseDiagnostic$app() {
        return this.onPauseDiagnostic;
    }

    public final void setOnPauseDiagnostic$app(Function1<? super String, Unit> function1) {
        this.onPauseDiagnostic = function1;
    }

    /* compiled from: GrblProtocol.kt */
    @Metadata(m443d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, m444d2 = {"Lcom/example/xie/workbench/machine/GrblReadGateway$PlannedPauseEndpoint;", "", "plan", "Lcom/example/xie/workbench/machine/MotionPlan;", "generation", "", "frame", "Lcom/example/xie/workbench/machine/MachineFrame;", "<init>", "(Lcom/example/xie/workbench/machine/MotionPlan;JLcom/example/xie/workbench/machine/MachineFrame;)V", "getPlan", "()Lcom/example/xie/workbench/machine/MotionPlan;", "getGeneration", "()J", "getFrame", "()Lcom/example/xie/workbench/machine/MachineFrame;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    private static final /* data */ class PlannedPauseEndpoint {
        private final MachineFrame frame;
        private final long generation;
        private final MotionPlan plan;

        public static /* synthetic */ PlannedPauseEndpoint copy$default(PlannedPauseEndpoint plannedPauseEndpoint, MotionPlan motionPlan, long j, MachineFrame machineFrame, int i, Object obj) {
            if ((i & 1) != 0) {
                motionPlan = plannedPauseEndpoint.plan;
            }
            if ((i & 2) != 0) {
                j = plannedPauseEndpoint.generation;
            }
            if ((i & 4) != 0) {
                machineFrame = plannedPauseEndpoint.frame;
            }
            return plannedPauseEndpoint.copy(motionPlan, j, machineFrame);
        }

        /* renamed from: component1, reason: from getter */
        public final MotionPlan getPlan() {
            return this.plan;
        }

        /* renamed from: component2, reason: from getter */
        public final long getGeneration() {
            return this.generation;
        }

        /* renamed from: component3, reason: from getter */
        public final MachineFrame getFrame() {
            return this.frame;
        }

        public final PlannedPauseEndpoint copy(MotionPlan plan, long generation, MachineFrame frame) {
            Intrinsics.checkNotNullParameter(plan, "plan");
            Intrinsics.checkNotNullParameter(frame, "frame");
            return new PlannedPauseEndpoint(plan, generation, frame);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PlannedPauseEndpoint)) {
                return false;
            }
            PlannedPauseEndpoint plannedPauseEndpoint = (PlannedPauseEndpoint) other;
            return Intrinsics.areEqual(this.plan, plannedPauseEndpoint.plan) && this.generation == plannedPauseEndpoint.generation && Intrinsics.areEqual(this.frame, plannedPauseEndpoint.frame);
        }

        public int hashCode() {
            return (((this.plan.hashCode() * 31) + Long.hashCode(this.generation)) * 31) + this.frame.hashCode();
        }

        public String toString() {
            return "PlannedPauseEndpoint(plan=" + this.plan + ", generation=" + this.generation + ", frame=" + this.frame + ")";
        }

        public PlannedPauseEndpoint(MotionPlan plan, long j, MachineFrame frame) {
            Intrinsics.checkNotNullParameter(plan, "plan");
            Intrinsics.checkNotNullParameter(frame, "frame");
            this.plan = plan;
            this.generation = j;
            this.frame = frame;
        }

        public final MachineFrame getFrame() {
            return this.frame;
        }

        public final long getGeneration() {
            return this.generation;
        }

        public final MotionPlan getPlan() {
            return this.plan;
        }
    }

    public final MachineFrame plannedStopReturnFrame$app(MotionPlan parent) {
        MachineFrame machineFrame;
        Intrinsics.checkNotNullParameter(parent, "parent");
        synchronized (this.writeLock) {
            PlannedPauseEndpoint plannedPauseEndpoint = this.plannedPauseEndpoint;
            machineFrame = null;
            if (plannedPauseEndpoint != null) {
                if (!getRequiresCommandBoundaryStop() || this.plan != parent || !this.queuedPause || this.queuedResume || this.stopped || plannedPauseEndpoint.getPlan() != parent || plannedPauseEndpoint.getGeneration() != this.controllerGeneration) {
                    plannedPauseEndpoint = null;
                }
                if (plannedPauseEndpoint != null) {
                    machineFrame = plannedPauseEndpoint.getFrame();
                }
            }
        }
        return machineFrame;
    }

    public final ControllerDialect getDialect() {
        return this.dialect;
    }

    public final Function1<GrblStatus, Unit> getOnStatus() {
        return this.onStatus;
    }

    public final void setOnStatus(Function1<? super GrblStatus, Unit> function1) {
        this.onStatus = function1;
    }

    public final boolean getRequiresCommandBoundaryStop() {
        return this.fixedMillimetreReports && this.dialect == ControllerDialect.GRBL;
    }

    public final boolean getSupportsReliablePause() {
        return this.dialect.getSupportsRealtimeControl() && !getRequiresCommandBoundaryStop();
    }

    public final boolean getSupportsQueuedPause() {
        boolean z;
        synchronized (this.writeLock) {
            MotionPlan motionPlan = this.plan;
            z = false;
            if (motionPlan != null && !StringsKt.isBlank(motionPlan.getPathHash()) && motionPlan.getRecoveryFor() == null) {
                if (!motionPlan.getSafety().getMode().getLaser()) {
                    z = true;
                }
            }
        }
        return z;
    }

    public final long getControllerGeneration() {
        return this.controllerGeneration;
    }

    public final List<String> getCachedFirmwareInformation$app() {
        return this.firmwareInformation;
    }

    /* renamed from: getLastStatusQueryStartedAt$app, reason: from getter */
    public final long getLastStatusQueryStartedAt() {
        return this.lastStatusQueryStartedAt;
    }

    public final List<String> getCachedManualSettings$app() {
        return this.settingsSnapshot;
    }

    public final GrblMotionModal getCachedManualModal$app() {
        GrblMotionModal grblMotionModal = this.modalSnapshot;
        if (grblMotionModal == null || !grblMotionModal.setupCommands().isEmpty()) {
            return null;
        }
        return grblMotionModal;
    }

    public final MachineFrame recentManualFrame$app() {
        GrblStatus parseStatus;
        String str;
        GrblStatus parseStatus2;
        MachineFrame fromCompleteOrNull;
        long j = this.statusReceivedAt;
        if (j == 0 || System.nanoTime() - j > 500000000 || (parseStatus = parseStatus(this.latestRawStatus)) == null || parseStatus.getIdleBlockReason() != null) {
            return null;
        }
        MachineFrame fromCompleteOrNull2 = MachineFrame.INSTANCE.fromCompleteOrNull(parseStatus, isReportingInches());
        if (fromCompleteOrNull2 != null) {
            return fromCompleteOrNull2;
        }
        if (parseStatus.getMachinePosition() == null || parseStatus.getWorkPosition() != null || parseStatus.getWorkOffset() != null || StringsKt.contains$default((CharSequence) this.latestRawStatus, (CharSequence) "|WCO:", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) this.latestRawStatus, (CharSequence) "|WPos:", false, 2, (Object) null) || (str = this.lastCompleteIdleRaw) == null || (parseStatus2 = parseStatus(str)) == null || (fromCompleteOrNull = MachineFrame.INSTANCE.fromCompleteOrNull(parseStatus2, isReportingInches())) == null) {
            return null;
        }
        return MachineFrame.INSTANCE.fromCompleteOrNull(GrblStatus.copy$default(parseStatus, null, null, null, fromCompleteOrNull.getOffset(), null, null, null, null, 247, null), isReportingInches());
    }

    private final void invalidateInspection() {
        this.settingsSnapshot = null;
        this.modalSnapshot = null;
        this.statusReceivedAt = 0L;
        this.lastCompleteIdleRaw = null;
    }

    public final void invalidateIdleObservation$app() {
        synchronized (this.writeLock) {
            if (this.plan != null || this.maintenanceActive) {
                throw new IllegalStateException("请先结束当前操作".toString());
            }
            invalidateInspection();
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0039, code lost:
    
        if (r3.longValue() != r0) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void trace(kotlin.jvm.functions.Function0<java.lang.String> r6) {
        /*
            r5 = this;
            kotlin.jvm.functions.Function0 r0 = access$getDiagnosticSession$p(r5)
            java.lang.Object r0 = r0.invoke()
            java.lang.Long r0 = (java.lang.Long) r0
            if (r0 == 0) goto L97
            long r0 = r0.longValue()
            java.lang.Object r2 = access$getDiagnosticLock$p(r5)
            monitor-enter(r2)
            kotlin.jvm.functions.Function0 r3 = access$getDiagnosticSession$p(r5)     // Catch: java.lang.Throwable -> L94
            java.lang.Object r3 = r3.invoke()     // Catch: java.lang.Throwable -> L94
            java.lang.Long r3 = (java.lang.Long) r3     // Catch: java.lang.Throwable -> L94
            if (r3 != 0) goto L22
            goto L2a
        L22:
            long r3 = r3.longValue()     // Catch: java.lang.Throwable -> L94
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 == 0) goto L2c
        L2a:
            monitor-exit(r2)
            return
        L2c:
            java.lang.Long r3 = access$getTraceSession$p(r5)     // Catch: java.lang.Throwable -> L94
            if (r3 != 0) goto L33
            goto L3b
        L33:
            long r3 = r3.longValue()     // Catch: java.lang.Throwable -> L94
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 == 0) goto L53
        L3b:
            java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Throwable -> L94
            access$setTraceSession$p(r5, r0)     // Catch: java.lang.Throwable -> L94
            kotlin.collections.ArrayDeque r0 = access$getRecentCommunication$p(r5)     // Catch: java.lang.Throwable -> L94
            r0.clear()     // Catch: java.lang.Throwable -> L94
            java.lang.String r0 = "未发送"
            access$setLastMotionSent$p(r5, r0)     // Catch: java.lang.Throwable -> L94
            r0 = 0
            access$setTracedStatus$p(r5, r0)     // Catch: java.lang.Throwable -> L94
        L53:
            kotlin.collections.ArrayDeque r0 = access$getRecentCommunication$p(r5)     // Catch: java.lang.Throwable -> L94
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L94
            r1 = 64
            if (r0 != r1) goto L66
            kotlin.collections.ArrayDeque r0 = access$getRecentCommunication$p(r5)     // Catch: java.lang.Throwable -> L94
            r0.removeFirst()     // Catch: java.lang.Throwable -> L94
        L66:
            kotlin.collections.ArrayDeque r5 = access$getRecentCommunication$p(r5)     // Catch: java.lang.Throwable -> L94
            long r0 = java.lang.System.nanoTime()     // Catch: java.lang.Throwable -> L94
            r3 = 1000000(0xf4240, double:4.940656E-318)
            long r0 = r0 / r3
            java.lang.Object r6 = r6.invoke()     // Catch: java.lang.Throwable -> L94
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L94
            r3.<init>()     // Catch: java.lang.Throwable -> L94
            java.lang.StringBuilder r0 = r3.append(r0)     // Catch: java.lang.Throwable -> L94
            java.lang.String r1 = "ms "
            java.lang.StringBuilder r0 = r0.append(r1)     // Catch: java.lang.Throwable -> L94
            java.lang.StringBuilder r6 = r0.append(r6)     // Catch: java.lang.Throwable -> L94
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L94
            r5.addLast(r6)     // Catch: java.lang.Throwable -> L94
            kotlin.Unit r5 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L94
            monitor-exit(r2)
            return
        L94:
            r5 = move-exception
            monitor-exit(r2)
            throw r5
        L97:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.GrblReadGateway.trace(kotlin.jvm.functions.Function0):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a6, code lost:
    
        if (r1.longValue() != r3) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void recordPauseDiagnostic(java.lang.String r11, java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.GrblReadGateway.recordPauseDiagnostic(java.lang.String, java.lang.String):void");
    }

    public static /* synthetic */ String diagnosticSnapshot$default(GrblReadGateway grblReadGateway, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 64;
        }
        return grblReadGateway.diagnosticSnapshot(i);
    }

    public final String diagnosticSnapshot(int recentLines) {
        String str;
        synchronized (this.diagnosticLock) {
            Long invoke = this.diagnosticSession.invoke();
            if (invoke != null) {
                long longValue = invoke.longValue();
                Long l = this.traceSession;
                if (l != null && longValue == l.longValue()) {
                    String str2 = this.lastMotionSent;
                    int i = this.lastMotionAck + 1;
                    int i2 = this.pendingMotionAcks;
                    String str3 = this.tracedStatus;
                    if (str3 == null) {
                        str3 = "未记录";
                    }
                    str = "最后发送=" + str2 + "；最后确认第" + i + "行；尚缺运动应答=" + i2 + "；最新原始状态=" + str3 + "；最近通信=" + CollectionsKt.joinToString$default(CollectionsKt.takeLast(CollectionsKt.toList(this.recentCommunication), RangesKt.coerceIn(recentLines, 0, 64)), " | ", null, null, 0, null, null, 62, null);
                }
            }
            str = "";
        }
        return str;
    }

    public final void setReportInches(boolean value) {
        synchronized (this.writeLock) {
            if (this.plan != null) {
                throw new IllegalStateException("运动期间不能改变坐标回报单位".toString());
            }
            this.reportInches = value;
            Unit unit = Unit.INSTANCE;
        }
    }

    public static /* synthetic */ void configureStatusReporting$default(GrblReadGateway grblReadGateway, List list, List list2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        grblReadGateway.configureStatusReporting(list, list2, z);
    }

    public final void configureStatusReporting(List<String> firmware, List<String> settings, boolean requireUnits) {
        String substringAfter$default;
        String obj;
        String substringBefore$default;
        Intrinsics.checkNotNullParameter(firmware, "firmware");
        Intrinsics.checkNotNullParameter(settings, "settings");
        synchronized (this.writeLock) {
            if (this.plan != null) {
                throw new IllegalStateException("运动期间不能改变坐标回报单位".toString());
            }
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = firmware.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                String str = (String) next;
                if (StringsKt.startsWith$default(str, "[VER:", false, 2, (Object) null) && StringsKt.endsWith$default((CharSequence) str, ']', false, 2, (Object) null)) {
                    arrayList.add(next);
                }
            }
            ArrayList arrayList2 = arrayList;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                arrayList3.add(StringsKt.removeSuffix(StringsKt.substringBefore$default(StringsKt.removePrefix((String) it2.next(), (CharSequence) "[VER:"), ':', (String) null, 2, (Object) null), (CharSequence) "]"));
            }
            boolean areEqual = Intrinsics.areEqual(CollectionsKt.singleOrNull((List) arrayList3), "1.1f.20240527");
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : settings) {
                if (StringsKt.startsWith$default((String) obj2, "$13=", false, 2, (Object) null)) {
                    arrayList4.add(obj2);
                }
            }
            ArrayList arrayList5 = arrayList4;
            String str2 = (String) CollectionsKt.singleOrNull((List) arrayList5);
            Double doubleOrNull = (str2 == null || (substringAfter$default = StringsKt.substringAfter$default(str2, '=', (String) null, 2, (Object) null)) == null || (obj = StringsKt.trim((CharSequence) substringAfter$default).toString()) == null || (substringBefore$default = StringsKt.substringBefore$default(obj, ' ', (String) null, 2, (Object) null)) == null) ? null : StringsKt.toDoubleOrNull(substringBefore$default);
            if ((requireUnits || !arrayList5.isEmpty()) && !Intrinsics.areEqual(doubleOrNull, 0.0d) && !Intrinsics.areEqual(doubleOrNull, 1.0d)) {
                throw new IllegalArgumentException("控制器$13返回异常，无法确认坐标单位".toString());
            }
            this.fixedMillimetreReports = areEqual;
            this.reportInches = Intrinsics.areEqual(doubleOrNull, 1.0d);
            if (!Boolean.valueOf(!firmware.isEmpty()).booleanValue()) {
                firmware = null;
            }
            this.firmwareInformation = firmware != null ? CollectionsKt.toList(firmware) : null;
            Unit unit = Unit.INSTANCE;
        }
    }

    public final String getStatusUnitDescription() {
        boolean z = this.fixedMillimetreReports;
        boolean z2 = this.reportInches;
        if (z) {
            return "坐标回报=毫米（1.1f.20240527兼容，$13=" + (z2 ? 1 : 0) + "不换算）";
        }
        if (z2) {
            return "坐标回报=英寸（$13=1，×25.4转毫米）";
        }
        return "坐标回报=毫米";
    }

    public final void setAssumeMachineIsWork(boolean value) {
        this.assumeMachineIsWork = value;
    }

    public final void readLimitConfiguration(List<String> settings) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(settings, "settings");
        synchronized (this.writeLock) {
            if (this.plan != null) {
                throw new IllegalStateException("运动期间不能改变限位判断依据".toString());
            }
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = settings.iterator();
            while (true) {
                bool = null;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (StringsKt.startsWith$default((String) next, "$21=", false, 2, (Object) null)) {
                    arrayList.add(next);
                }
            }
            ArrayList arrayList2 = arrayList;
            if (arrayList2.size() == 1) {
                Double doubleOrNull = StringsKt.toDoubleOrNull(StringsKt.substringBefore$default(StringsKt.trim((CharSequence) StringsKt.substringAfter$default((String) CollectionsKt.single((List) arrayList2), '=', (String) null, 2, (Object) null)).toString(), ' ', (String) null, 2, (Object) null));
                if (Intrinsics.areEqual(doubleOrNull, 0.0d)) {
                    bool = false;
                } else if (Intrinsics.areEqual(doubleOrNull, 1.0d)) {
                    bool = true;
                }
            }
            this.hardLimitsEnabled = bool;
            Unit unit = Unit.INSTANCE;
        }
    }

    public final GrblStatus parseStatus(String line) {
        Intrinsics.checkNotNullParameter(line, "line");
        return GrblStatus.INSTANCE.parse(line, isReportingInches() ? 25.4d : 1.0d, this.assumeMachineIsWork, this.hardLimitsEnabled);
    }

    public final boolean isReportingInches() {
        return this.reportInches && !this.fixedMillimetreReports;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkMotionStatus(GrblStatus status) {
        MotionPlan motionPlan = this.plan;
        if (motionPlan == null) {
            return;
        }
        String inputBlockReason = status.getInputBlockReason();
        if (inputBlockReason != null) {
            throw new IOException(inputBlockReason);
        }
        ArrayList arrayList = null;
        String substringBefore$default = StringsKt.substringBefore$default(status.getState(), ':', (String) null, 2, (Object) null);
        if (this.resumeDeadline != 0) {
            if (System.nanoTime() > this.resumeDeadline) {
                throw new IOException("控制器未确认继续运行");
            }
            if (CollectionsKt.listOf((Object[]) new String[]{"Idle", "Run"}).contains(substringBefore$default)) {
                this.paused = false;
                this.resumeDeadline = 0L;
            }
        }
        if (!CollectionsKt.listOf((Object[]) new String[]{"Idle", "Run", "Hold"}).contains(substringBefore$default) || (Intrinsics.areEqual(substringBefore$default, "Hold") && !this.paused)) {
            String idleBlockReason = status.getIdleBlockReason();
            if (idleBlockReason == null) {
                idleBlockReason = "控制器出现外部暂停/异常状态：" + status.getState();
            }
            throw new IOException(idleBlockReason);
        }
        List<Double> machinePosition = status.getMachinePosition();
        if (machinePosition != null && !motionPlan.getSafety().contains(machinePosition)) {
            throw new IOException("实时机器坐标超出确认范围：XYZ=" + CollectionsKt.joinToString$default(machinePosition, null, null, null, 0, null, new Function1() { // from class: com.example.xie.workbench.machine.GrblReadGateway$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    CharSequence format;
                    format = MotionPlan.INSTANCE.format(((Double) obj).doubleValue());
                    return format;
                }
            }, 31, null) + " mm；" + getStatusUnitDescription());
        }
        List<Double> workOffset = status.getWorkOffset();
        if (workOffset != null) {
            arrayList = workOffset;
        } else if (status.getMachinePosition() != null && status.getWorkPosition() != null && status.getMachinePosition().size() == status.getWorkPosition().size()) {
            List<Double> machinePosition2 = status.getMachinePosition();
            List<Double> workPosition = status.getWorkPosition();
            Iterator<T> it = machinePosition2.iterator();
            Iterator<T> it2 = workPosition.iterator();
            ArrayList arrayList2 = new ArrayList(Math.min(CollectionsKt.collectionSizeOrDefault(machinePosition2, 10), CollectionsKt.collectionSizeOrDefault(workPosition, 10)));
            while (it.hasNext() && it2.hasNext()) {
                arrayList2.add(Double.valueOf(((Number) it.next()).doubleValue() - ((Number) it2.next()).doubleValue()));
            }
            arrayList = arrayList2;
        }
        if (arrayList != null) {
            if (arrayList.size() == 3) {
                List<Pair> zip = CollectionsKt.zip(arrayList, motionPlan.getFrame().getOffset());
                if ((zip instanceof Collection) && zip.isEmpty()) {
                    return;
                }
                for (Pair pair : zip) {
                    if (Math.abs(((Number) pair.getFirst()).doubleValue() - ((Number) pair.getSecond()).doubleValue()) <= 0.01d) {
                    }
                }
                return;
            }
            throw new IOException("运动期间工作坐标偏移改变");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean acceptStatus(String line) {
        GrblStatus parseStatus = parseStatus(line);
        if (parseStatus == null) {
            return false;
        }
        checkMotionStatus(parseStatus);
        Function1<? super GrblStatus, Unit> function1 = this.onStatus;
        if (function1 == null) {
            return true;
        }
        function1.invoke(parseStatus);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean matchesRequestedRealtimeState(String line) {
        if (this.resumeDeadline != 0) {
            return false;
        }
        return (this.paused ? CollectionsKt.listOf((Object[]) new String[]{"Hold:0", "Idle"}) : CollectionsKt.listOf((Object[]) new String[]{"Run", "Idle"})).contains(StringsKt.substringBefore$default(StringsKt.substringBefore$default(StringsKt.substringAfter$default(line, Typography.less, (String) null, 2, (Object) null), '|', (String) null, 2, (Object) null), Typography.greater, (String) null, 2, (Object) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void clearMotionBoundary() {
        long nanoTime = System.nanoTime() + 500000000;
        byte[] bArr = new byte[2048];
        while (true) {
            if (this.lines.isEmpty()) {
                if (this.pending.length() == 0) {
                    return;
                }
                if (System.nanoTime() > nanoTime) {
                    throw new IOException("指令边界存在不完整回复，停止发送");
                }
                appendBytes(bArr, readSerial(bArr, 100));
            } else if (!acceptStatus(this.lines.removeFirst())) {
                throw new IOException("指令边界出现多余应答，停止发送");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void appendBytes(byte[] buffer, int count) {
        for (int i = 0; i < count; i++) {
            char c = (char) (buffer[i] & UByte.MAX_VALUE);
            if (c == '\n') {
                enqueuePending();
            } else if (c != '\r') {
                this.pending.append(c);
            }
            if (this.pending.length() > 4096 || this.lines.size() > 128) {
                throw new IOException("控制器回复异常");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0068, code lost:
    
        if (r9.longValue() != r7) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void enqueuePending() {
        /*
            Method dump skipped, instructions count: 471
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.GrblReadGateway.enqueuePending():void");
    }

    private final void observeWire(boolean outgoing, String message) {
        Unit unit;
        if (this.diagnosticSession.invoke() == null) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            GrblReadGateway grblReadGateway = this;
            Function2<Boolean, String, Unit> function2 = this.wireLog;
            if (function2 != null) {
                function2.invoke(Boolean.valueOf(outgoing), message);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m8696constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m8696constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int readSerial(byte[] buffer, int timeoutMs) {
        try {
            int read = this.serial.read(buffer, timeoutMs);
            if (read >= 0) {
                return read;
            }
            observeWire(false, "SERIAL_ERROR 串口断线");
            throw new IOException("串口断线");
        } catch (IOException e) {
            observeWire(false, "SERIAL_EXCEPTION " + e.getMessage());
            throw e;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void writeSerial(byte[] bytes, int timeoutMs) {
        GrblMotionModal grblMotionModal;
        Set<String> words;
        String trimEnd = StringsKt.trimEnd(new String(bytes, Charsets.US_ASCII), '\r', '\n');
        String str = trimEnd;
        if ((StringsKt.startsWith$default((CharSequence) str, Typography.dollar, false, 2, (Object) null) && !readOnlyCommands.contains(trimEnd)) || Intrinsics.areEqual(trimEnd, "\u0018")) {
            invalidateInspection();
        }
        if (StringsKt.startsWith$default((CharSequence) str, 'G', false, 2, (Object) null) || Intrinsics.areEqual(trimEnd, "~")) {
            this.statusReceivedAt = 0L;
        }
        if (modalCommands.contains(trimEnd) && ((grblMotionModal = this.modalSnapshot) == null || (words = grblMotionModal.getWords()) == null || !words.contains(trimEnd))) {
            this.modalSnapshot = null;
            this.lastCompleteIdleRaw = null;
        }
        try {
            this.serial.write(bytes, timeoutMs);
            if (this.wireLog == null || this.diagnosticSession.invoke() == null) {
                return;
            }
            StringBuilder sb = new StringBuilder(trimEnd.length());
            int length = trimEnd.length();
            for (int i = 0; i < length; i++) {
                char charAt = trimEnd.charAt(i);
                if (charAt < 0 || charAt >= ' ') {
                    sb.append(charAt);
                } else {
                    String num = Integer.toString(charAt, CharsKt.checkRadix(16));
                    Intrinsics.checkNotNullExpressionValue(num, "toString(...)");
                    sb.append("<0x" + StringsKt.padStart(num, 2, '0') + ">");
                }
            }
            observeWire(true, sb.toString());
        } catch (IOException e) {
            observeWire(false, "SERIAL_EXCEPTION " + e.getMessage());
            throw e;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: GrblProtocol.kt */
    @Metadata(m443d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0012\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\r"}, m444d2 = {"Lcom/example/xie/workbench/machine/GrblReadGateway$Query;", "", "command", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "STATUS", "INFORMATION", "SETTINGS", "MODAL", "PARAMETERS", "bytes", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final class Query {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Query[] $VALUES;
        private final String command;
        public static final Query STATUS = new Query("STATUS", 0, "?");
        public static final Query INFORMATION = new Query("INFORMATION", 1, "$I\n");
        public static final Query SETTINGS = new Query("SETTINGS", 2, "$$\n");
        public static final Query MODAL = new Query("MODAL", 3, "$G\n");
        public static final Query PARAMETERS = new Query("PARAMETERS", 4, "$#\n");

        private static final /* synthetic */ Query[] $values() {
            return new Query[]{STATUS, INFORMATION, SETTINGS, MODAL, PARAMETERS};
        }

        public static EnumEntries<Query> getEntries() {
            return $ENTRIES;
        }

        public static Query valueOf(String str) {
            return (Query) Enum.valueOf(Query.class, str);
        }

        public static Query[] values() {
            return (Query[]) $VALUES.clone();
        }

        private Query(String str, int i, String str2) {
            this.command = str2;
        }

        static {
            Query[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        public final byte[] bytes() {
            byte[] bytes = this.command.getBytes(Charsets.US_ASCII);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            return bytes;
        }
    }

    /* compiled from: GrblProtocol.kt */
    @Metadata(m443d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, m444d2 = {"Lcom/example/xie/workbench/machine/GrblReadGateway$MotionConfiguration;", "", "settings", "", "", "firmware", "modal", "Lcom/example/xie/workbench/machine/GrblMotionModal;", "<init>", "(Ljava/util/List;Ljava/util/List;Lcom/example/xie/workbench/machine/GrblMotionModal;)V", "getSettings", "()Ljava/util/List;", "getFirmware", "getModal", "()Lcom/example/xie/workbench/machine/GrblMotionModal;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* data */ class MotionConfiguration {
        public static final int $stable = 8;
        private final List<String> firmware;
        private final GrblMotionModal modal;
        private final List<String> settings;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MotionConfiguration copy$default(MotionConfiguration motionConfiguration, List list, List list2, GrblMotionModal grblMotionModal, int i, Object obj) {
            if ((i & 1) != 0) {
                list = motionConfiguration.settings;
            }
            if ((i & 2) != 0) {
                list2 = motionConfiguration.firmware;
            }
            if ((i & 4) != 0) {
                grblMotionModal = motionConfiguration.modal;
            }
            return motionConfiguration.copy(list, list2, grblMotionModal);
        }

        public final List<String> component1() {
            return this.settings;
        }

        public final List<String> component2() {
            return this.firmware;
        }

        /* renamed from: component3, reason: from getter */
        public final GrblMotionModal getModal() {
            return this.modal;
        }

        public final MotionConfiguration copy(List<String> settings, List<String> firmware, GrblMotionModal modal) {
            Intrinsics.checkNotNullParameter(settings, "settings");
            Intrinsics.checkNotNullParameter(firmware, "firmware");
            Intrinsics.checkNotNullParameter(modal, "modal");
            return new MotionConfiguration(settings, firmware, modal);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MotionConfiguration)) {
                return false;
            }
            MotionConfiguration motionConfiguration = (MotionConfiguration) other;
            return Intrinsics.areEqual(this.settings, motionConfiguration.settings) && Intrinsics.areEqual(this.firmware, motionConfiguration.firmware) && Intrinsics.areEqual(this.modal, motionConfiguration.modal);
        }

        public int hashCode() {
            return (((this.settings.hashCode() * 31) + this.firmware.hashCode()) * 31) + this.modal.hashCode();
        }

        public String toString() {
            return "MotionConfiguration(settings=" + this.settings + ", firmware=" + this.firmware + ", modal=" + this.modal + ")";
        }

        public MotionConfiguration(List<String> settings, List<String> firmware, GrblMotionModal modal) {
            Intrinsics.checkNotNullParameter(settings, "settings");
            Intrinsics.checkNotNullParameter(firmware, "firmware");
            Intrinsics.checkNotNullParameter(modal, "modal");
            this.settings = settings;
            this.firmware = firmware;
            this.modal = modal;
        }

        public final List<String> getFirmware() {
            return this.firmware;
        }

        public final GrblMotionModal getModal() {
            return this.modal;
        }

        public final List<String> getSettings() {
            return this.settings;
        }
    }

    public static /* synthetic */ Object query$default(GrblReadGateway grblReadGateway, Query query, long j, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 2500;
        }
        return grblReadGateway.query(query, j, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object query(com.example.xie.workbench.machine.GrblReadGateway.Query r18, long r19, kotlin.coroutines.Continuation<? super java.util.List<java.lang.String>> r21) {
        /*
            Method dump skipped, instructions count: 191
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.GrblReadGateway.query(com.example.xie.workbench.machine.GrblReadGateway$Query, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object readMotionConfiguration$app$default(GrblReadGateway grblReadGateway, Function0 function0, long j, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 2500;
        }
        return grblReadGateway.readMotionConfiguration$app(function0, j, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object readMotionConfiguration$app(kotlin.jvm.functions.Function0<java.lang.Boolean> r15, long r16, kotlin.coroutines.Continuation<? super com.example.xie.workbench.machine.GrblReadGateway.MotionConfiguration> r18) {
        /*
            r14 = this;
            r0 = r18
            boolean r1 = r0 instanceof com.example.xie.workbench.machine.GrblReadGateway$readMotionConfiguration$1
            if (r1 == 0) goto L16
            r1 = r0
            com.example.xie.workbench.machine.GrblReadGateway$readMotionConfiguration$1 r1 = (com.example.xie.workbench.machine.GrblReadGateway$readMotionConfiguration$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 & r3
            if (r2 == 0) goto L16
            int r0 = r1.label
            int r0 = r0 - r3
            r1.label = r0
            goto L1b
        L16:
            com.example.xie.workbench.machine.GrblReadGateway$readMotionConfiguration$1 r1 = new com.example.xie.workbench.machine.GrblReadGateway$readMotionConfiguration$1
            r1.<init>(r14, r0)
        L1b:
            java.lang.Object r0 = r1.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r1.label
            r4 = 0
            r5 = 2
            r6 = 1
            r7 = 0
            if (r3 == 0) goto L5c
            if (r3 == r6) goto L4b
            if (r3 != r5) goto L43
            int r14 = r1.I$1
            int r14 = r1.I$0
            long r14 = r1.J$0
            java.lang.Object r14 = r1.L$1
            kotlinx.coroutines.sync.Mutex r14 = (kotlinx.coroutines.sync.Mutex) r14
            java.lang.Object r15 = r1.L$0
            kotlin.jvm.functions.Function0 r15 = (kotlin.jvm.functions.Function0) r15
            kotlin.ResultKt.throwOnFailure(r0)     // Catch: java.lang.Throwable -> L3f
            goto L9f
        L3f:
            r0 = move-exception
            r15 = r0
            goto La8
        L43:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L4b:
            int r15 = r1.I$0
            long r8 = r1.J$0
            java.lang.Object r3 = r1.L$1
            kotlinx.coroutines.sync.Mutex r3 = (kotlinx.coroutines.sync.Mutex) r3
            java.lang.Object r6 = r1.L$0
            kotlin.jvm.functions.Function0 r6 = (kotlin.jvm.functions.Function0) r6
            kotlin.ResultKt.throwOnFailure(r0)
            r12 = r6
            goto L77
        L5c:
            kotlin.ResultKt.throwOnFailure(r0)
            kotlinx.coroutines.sync.Mutex r0 = r14.gate
            r1.L$0 = r15
            r1.L$1 = r0
            r8 = r16
            r1.J$0 = r8
            r1.I$0 = r4
            r1.label = r6
            java.lang.Object r3 = r0.lock(r7, r1)
            if (r3 != r2) goto L74
            goto L9d
        L74:
            r12 = r15
            r3 = r0
            r15 = r4
        L77:
            r10 = r8
            kotlinx.coroutines.CoroutineDispatcher r0 = kotlinx.coroutines.Dispatchers.getIO()     // Catch: java.lang.Throwable -> La5
            kotlin.coroutines.CoroutineContext r0 = (kotlin.coroutines.CoroutineContext) r0     // Catch: java.lang.Throwable -> La5
            com.example.xie.workbench.machine.GrblReadGateway$readMotionConfiguration$2$1 r8 = new com.example.xie.workbench.machine.GrblReadGateway$readMotionConfiguration$2$1     // Catch: java.lang.Throwable -> La5
            r13 = 0
            r9 = r14
            r8.<init>(r9, r10, r12, r13)     // Catch: java.lang.Throwable -> La5
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8     // Catch: java.lang.Throwable -> La5
            java.lang.Object r14 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r12)     // Catch: java.lang.Throwable -> La5
            r1.L$0 = r14     // Catch: java.lang.Throwable -> La5
            r1.L$1 = r3     // Catch: java.lang.Throwable -> La5
            r1.J$0 = r10     // Catch: java.lang.Throwable -> La5
            r1.I$0 = r15     // Catch: java.lang.Throwable -> La5
            r1.I$1 = r4     // Catch: java.lang.Throwable -> La5
            r1.label = r5     // Catch: java.lang.Throwable -> La5
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r0, r8, r1)     // Catch: java.lang.Throwable -> La5
            if (r0 != r2) goto L9e
        L9d:
            return r2
        L9e:
            r14 = r3
        L9f:
            com.example.xie.workbench.machine.GrblReadGateway$MotionConfiguration r0 = (com.example.xie.workbench.machine.GrblReadGateway.MotionConfiguration) r0     // Catch: java.lang.Throwable -> L3f
            r14.unlock(r7)
            return r0
        La5:
            r0 = move-exception
            r15 = r0
            r14 = r3
        La8:
            r14.unlock(r7)
            throw r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.GrblReadGateway.readMotionConfiguration$app(kotlin.jvm.functions.Function0, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean allowsStoppedSetup(MotionPlan parent) {
        return parent != null && this.stopped && this.stoppedPlan == parent && this.stoppedMachinePosition != null && this.stopRecoveryFault == null && parent.getSafety().getReturnHome() && !StringsKt.isBlank(parent.getPathHash()) && parent.getRecoveryFor() == null;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(4:(2:3|(4:5|6|7|8))|7|8|(2:(0)|(1:216))) */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x0101, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x0102, code lost:
    
        r5 = r1;
        r3 = r12;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 12, insn: 0x0103: MOVE (r3 I:??[OBJECT, ARRAY]) = (r12 I:??[OBJECT, ARRAY]), block:B:227:0x0102 */
    /* JADX WARN: Removed duplicated region for block: B:101:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01d7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0181 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x03ef A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0357 A[Catch: all -> 0x03b0, TRY_LEAVE, TryCatch #12 {all -> 0x03b0, blocks: (B:47:0x034b, B:49:0x0357), top: B:46:0x034b }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0242 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002a  */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:92:0x02dc -> B:66:0x02f3). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object prepareMotionModal(boolean r28, kotlin.jvm.functions.Function0<java.lang.Boolean> r29, com.example.xie.workbench.machine.MotionPlan r30, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r31, kotlin.coroutines.Continuation<? super com.example.xie.workbench.machine.GrblMotionModal> r32) {
        /*
            Method dump skipped, instructions count: 1066
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.GrblReadGateway.prepareMotionModal(boolean, kotlin.jvm.functions.Function0, com.example.xie.workbench.machine.MotionPlan, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object prepareMotionModal$default(GrblReadGateway grblReadGateway, boolean z, Function0 function0, MotionPlan motionPlan, Function1 function1, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            motionPlan = null;
        }
        MotionPlan motionPlan2 = motionPlan;
        if ((i & 8) != 0) {
            function1 = new Function1() { // from class: com.example.xie.workbench.machine.GrblReadGateway$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return GrblReadGateway.prepareMotionModal$lambda$41((String) obj2);
                }
            };
        }
        return grblReadGateway.prepareMotionModal(z, function0, motionPlan2, function1, continuation);
    }

    static final Unit prepareMotionModal$lambda$41(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean prepareMotionModal$lambda$55$current(Function0<Boolean> function0, GrblReadGateway grblReadGateway, long j) {
        return function0.invoke().booleanValue() && grblReadGateway.controllerGeneration == j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object prepareMotionModal$lambda$55$modal(com.example.xie.workbench.machine.GrblReadGateway r16, kotlin.jvm.functions.Function0<java.lang.Boolean> r17, long r18, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r20, kotlin.coroutines.Continuation<? super com.example.xie.workbench.machine.GrblMotionModal> r21) {
        /*
            r0 = r16
            r1 = r17
            r2 = r18
            r4 = r21
            boolean r5 = r4 instanceof com.example.xie.workbench.machine.GrblReadGateway$prepareMotionModal$3$modal$1
            if (r5 == 0) goto L1c
            r5 = r4
            com.example.xie.workbench.machine.GrblReadGateway$prepareMotionModal$3$modal$1 r5 = (com.example.xie.workbench.machine.GrblReadGateway$prepareMotionModal$3$modal$1) r5
            int r6 = r5.label
            r7 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r6 & r7
            if (r6 == 0) goto L1c
            int r4 = r5.label
            int r4 = r4 - r7
            r5.label = r4
            goto L21
        L1c:
            com.example.xie.workbench.machine.GrblReadGateway$prepareMotionModal$3$modal$1 r5 = new com.example.xie.workbench.machine.GrblReadGateway$prepareMotionModal$3$modal$1
            r5.<init>(r4)
        L21:
            r11 = r5
            java.lang.Object r4 = r11.result
            java.lang.Object r14 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r5 = r11.label
            r6 = 1
            if (r5 == 0) goto L4d
            if (r5 != r6) goto L45
            long r0 = r11.J$0
            java.lang.Object r0 = r11.L$3
            com.example.xie.workbench.machine.GrblMotionModal$Companion r0 = (com.example.xie.workbench.machine.GrblMotionModal.Companion) r0
            java.lang.Object r1 = r11.L$2
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            java.lang.Object r2 = r11.L$1
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            java.lang.Object r2 = r11.L$0
            com.example.xie.workbench.machine.GrblReadGateway r2 = (com.example.xie.workbench.machine.GrblReadGateway) r2
            kotlin.ResultKt.throwOnFailure(r4)
            goto L8d
        L45:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L4d:
            kotlin.ResultKt.throwOnFailure(r4)
            boolean r4 = prepareMotionModal$lambda$55$current(r1, r0, r2)
            if (r4 == 0) goto L9b
            com.example.xie.workbench.machine.GrblMotionModal$Companion r15 = com.example.xie.workbench.machine.GrblMotionModal.INSTANCE
            com.example.xie.workbench.machine.GrblReadGateway$Query r4 = com.example.xie.workbench.machine.GrblReadGateway.Query.MODAL
            com.example.xie.workbench.machine.GrblReadGateway$prepareMotionModal$3$modal$3 r5 = new com.example.xie.workbench.machine.GrblReadGateway$prepareMotionModal$3$modal$3
            r5.<init>(r1, r0, r2)
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r11.L$0 = r7
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r11.L$1 = r1
            r1 = r20
            r11.L$2 = r1
            r11.L$3 = r15
            r11.J$0 = r2
            r11.label = r6
            r2 = 0
            r1 = r4
            r4 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r12 = 502(0x1f6, float:7.03E-43)
            r13 = 0
            java.lang.Object r4 = exchange$default(r0, r1, r2, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            if (r4 != r14) goto L8a
            return r14
        L8a:
            r1 = r20
            r0 = r15
        L8d:
            java.util.List r4 = (java.util.List) r4
            com.example.xie.workbench.machine.GrblMotionModal r0 = r0.parse(r4)
            java.lang.String r2 = r0.getRaw()
            r1.invoke(r2)
            return r0
        L9b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "设备连接或主板状态已改变，请重新连接"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.GrblReadGateway.prepareMotionModal$lambda$55$modal(com.example.xie.workbench.machine.GrblReadGateway, kotlin.jvm.functions.Function0, long, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object prepareMotionModal$lambda$55$stationary(com.example.xie.workbench.machine.GrblReadGateway r17, kotlin.jvm.functions.Function0<java.lang.Boolean> r18, long r19, kotlin.coroutines.Continuation<? super kotlin.Unit> r21) {
        /*
            Method dump skipped, instructions count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.GrblReadGateway.prepareMotionModal$lambda$55$stationary(com.example.xie.workbench.machine.GrblReadGateway, kotlin.jvm.functions.Function0, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:0|1|(2:3|(4:5|6|7|8))|234|6|7|8|(2:(0)|(1:218))) */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x011c, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x011d, code lost:
    
        r3 = r5;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x011d: MOVE (r3 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]), block:B:233:0x011d */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0432 A[Catch: all -> 0x044c, TRY_ENTER, TRY_LEAVE, TryCatch #6 {all -> 0x044c, blocks: (B:95:0x023b, B:101:0x0432), top: B:94:0x023b }] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x038c A[Catch: all -> 0x0426, TryCatch #1 {all -> 0x0426, blocks: (B:17:0x02d9, B:19:0x02e1, B:21:0x02e7, B:23:0x02ed, B:25:0x02f8, B:27:0x02fe, B:28:0x0323, B:30:0x0329, B:32:0x032f, B:34:0x034d, B:36:0x036a, B:38:0x0371, B:40:0x0378, B:43:0x03a4, B:45:0x03aa, B:47:0x03b9, B:50:0x0404, B:51:0x03c3, B:52:0x03c7, B:54:0x03cd, B:58:0x03f7, B:59:0x0403, B:61:0x0406, B:63:0x040a, B:64:0x040c, B:115:0x0382, B:116:0x0386, B:118:0x038c, B:123:0x0419, B:124:0x0425, B:126:0x0350, B:127:0x0357), top: B:16:0x02d9 }] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0157 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x02e1 A[Catch: all -> 0x0426, TryCatch #1 {all -> 0x0426, blocks: (B:17:0x02d9, B:19:0x02e1, B:21:0x02e7, B:23:0x02ed, B:25:0x02f8, B:27:0x02fe, B:28:0x0323, B:30:0x0329, B:32:0x032f, B:34:0x034d, B:36:0x036a, B:38:0x0371, B:40:0x0378, B:43:0x03a4, B:45:0x03aa, B:47:0x03b9, B:50:0x0404, B:51:0x03c3, B:52:0x03c7, B:54:0x03cd, B:58:0x03f7, B:59:0x0403, B:61:0x0406, B:63:0x040a, B:64:0x040c, B:115:0x0382, B:116:0x0386, B:118:0x038c, B:123:0x0419, B:124:0x0425, B:126:0x0350, B:127:0x0357), top: B:16:0x02d9 }] */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x03aa A[Catch: all -> 0x0426, TryCatch #1 {all -> 0x0426, blocks: (B:17:0x02d9, B:19:0x02e1, B:21:0x02e7, B:23:0x02ed, B:25:0x02f8, B:27:0x02fe, B:28:0x0323, B:30:0x0329, B:32:0x032f, B:34:0x034d, B:36:0x036a, B:38:0x0371, B:40:0x0378, B:43:0x03a4, B:45:0x03aa, B:47:0x03b9, B:50:0x0404, B:51:0x03c3, B:52:0x03c7, B:54:0x03cd, B:58:0x03f7, B:59:0x0403, B:61:0x0406, B:63:0x040a, B:64:0x040c, B:115:0x0382, B:116:0x0386, B:118:0x038c, B:123:0x0419, B:124:0x0425, B:126:0x0350, B:127:0x0357), top: B:16:0x02d9 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x040a A[Catch: all -> 0x0426, TryCatch #1 {all -> 0x0426, blocks: (B:17:0x02d9, B:19:0x02e1, B:21:0x02e7, B:23:0x02ed, B:25:0x02f8, B:27:0x02fe, B:28:0x0323, B:30:0x0329, B:32:0x032f, B:34:0x034d, B:36:0x036a, B:38:0x0371, B:40:0x0378, B:43:0x03a4, B:45:0x03aa, B:47:0x03b9, B:50:0x0404, B:51:0x03c3, B:52:0x03c7, B:54:0x03cd, B:58:0x03f7, B:59:0x0403, B:61:0x0406, B:63:0x040a, B:64:0x040c, B:115:0x0382, B:116:0x0386, B:118:0x038c, B:123:0x0419, B:124:0x0425, B:126:0x0350, B:127:0x0357), top: B:16:0x02d9 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x046d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0029  */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v46 */
    /* JADX WARN: Type inference failed for: r0v57 */
    /* JADX WARN: Type inference failed for: r0v59, types: [T, com.example.xie.workbench.machine.GrblStatus] */
    /* JADX WARN: Type inference failed for: r2v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v37, types: [java.lang.Object, kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r3v40 */
    /* JADX WARN: Type inference failed for: r3v41, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v42 */
    /* JADX WARN: Type inference failed for: r3v43 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v52 */
    /* JADX WARN: Type inference failed for: r3v53 */
    /* JADX WARN: Type inference failed for: r3v55 */
    /* JADX WARN: Type inference failed for: r3v56 */
    /* JADX WARN: Type inference failed for: r3v57 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:72:0x02cd -> B:16:0x02d9). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object confirmStationary(kotlin.jvm.functions.Function0<java.lang.Boolean> r31, kotlin.coroutines.Continuation<? super com.example.xie.workbench.machine.GrblStatus> r32) {
        /*
            Method dump skipped, instructions count: 1198
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.GrblReadGateway.confirmStationary(kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void confirmStationary$lambda$75$current$60(Function0<Boolean> function0, GrblReadGateway grblReadGateway, long j) {
        if (!function0.invoke().booleanValue()) {
            throw new IllegalStateException("账号或连接已改变，请重新确认停稳".toString());
        }
        if (grblReadGateway.controllerGeneration != j) {
            throw new IllegalStateException("核对停稳期间主板已重启，请重新连接".toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object confirmStationary$lambda$75$fresh(com.example.xie.workbench.machine.GrblReadGateway r21, kotlin.jvm.functions.Function0<java.lang.Boolean> r22, long r23, kotlin.coroutines.Continuation<? super com.example.xie.workbench.machine.GrblStatus> r25) {
        /*
            Method dump skipped, instructions count: 379
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.GrblReadGateway.confirmStationary$lambda$75$fresh(com.example.xie.workbench.machine.GrblReadGateway, kotlin.jvm.functions.Function0, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    static final boolean confirmStationary$lambda$75$fresh$lambda$61(Function0 function0, GrblReadGateway grblReadGateway, long j) {
        confirmStationary$lambda$75$current$60(function0, grblReadGateway, j);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object queryCompletionStatus(com.example.xie.workbench.machine.MotionPlan r19, kotlin.coroutines.Continuation<? super com.example.xie.workbench.machine.GrblStatus> r20) {
        /*
            Method dump skipped, instructions count: 205
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.GrblReadGateway.queryCompletionStatus(com.example.xie.workbench.machine.MotionPlan, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private static final void queryCompletionStatus$lambda$79$checkAccepted(GrblReadGateway grblReadGateway, MotionPlan motionPlan) {
        synchronized (grblReadGateway.writeLock) {
            if (grblReadGateway.stopped || grblReadGateway.plan != motionPlan || grblReadGateway.nextLine != motionPlan.getLines().size()) {
                throw new IllegalStateException("任务尚未全部确认或已失效，不能确认完成".toString());
            }
            if (!motionPlan.getIsTrialWrite() && !motionPlan.isLocalControl() && grblReadGateway.permit == null) {
                throw new IllegalStateException("任务未取得已验证许可".toString());
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    static /* synthetic */ Object exchange$default(GrblReadGateway grblReadGateway, Query query, long j, String str, Function0 function0, boolean z, MotionPlan motionPlan, String str2, MotionPlan motionPlan2, MotionPlan motionPlan3, Continuation continuation, int i, Object obj) {
        return grblReadGateway.exchange(query, (i & 2) != 0 ? 2500L : j, (i & 4) != 0 ? null : str, (i & 8) != 0 ? new Function0() { // from class: com.example.xie.workbench.machine.GrblReadGateway$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(GrblReadGateway.exchange$lambda$80());
            }
        } : function0, (i & 16) != 0 ? false : z, (i & 32) != 0 ? null : motionPlan, (i & 64) != 0 ? null : str2, (i & 128) != 0 ? null : motionPlan2, (i & 256) != 0 ? null : motionPlan3, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object exchange(Query query, long j, String str, Function0<Boolean> function0, boolean z, MotionPlan motionPlan, String str2, MotionPlan motionPlan2, MotionPlan motionPlan3, Continuation<? super List<String>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new GrblReadGateway$exchange$3(motionPlan2, this, query, str2, motionPlan3, j, function0, z, str, motionPlan, null), continuation);
    }

    public static /* synthetic */ Object unlockAlarm$default(GrblReadGateway grblReadGateway, Function0 function0, long j, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 2500;
        }
        return grblReadGateway.unlockAlarm(function0, j, continuation);
    }

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:96)
        */
    public final java.lang.Object unlockAlarm(kotlin.jvm.functions.Function0<java.lang.Boolean> r27, long r28, kotlin.coroutines.Continuation<? super java.lang.Boolean> r30) {
        /*
            Method dump skipped, instructions count: 966
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.GrblReadGateway.unlockAlarm(kotlin.jvm.functions.Function0, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private static final void unlockAlarm$lambda$91$current$84(Function0<Boolean> function0) {
        if (!function0.invoke().booleanValue()) {
            throw new IllegalStateException("设备连接已改变，请重新连接".toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object unlockAlarm$lambda$91$readStatus(com.example.xie.workbench.machine.GrblReadGateway r16, long r17, kotlin.jvm.functions.Function0<java.lang.Boolean> r19, kotlin.coroutines.Continuation<? super com.example.xie.workbench.machine.GrblStatus> r20) {
        /*
            r0 = r20
            boolean r1 = r0 instanceof com.example.xie.workbench.machine.GrblReadGateway$unlockAlarm$2$readStatus$1
            if (r1 == 0) goto L16
            r1 = r0
            com.example.xie.workbench.machine.GrblReadGateway$unlockAlarm$2$readStatus$1 r1 = (com.example.xie.workbench.machine.GrblReadGateway$unlockAlarm$2$readStatus$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 & r3
            if (r2 == 0) goto L16
            int r0 = r1.label
            int r0 = r0 - r3
            r1.label = r0
            goto L1b
        L16:
            com.example.xie.workbench.machine.GrblReadGateway$unlockAlarm$2$readStatus$1 r1 = new com.example.xie.workbench.machine.GrblReadGateway$unlockAlarm$2$readStatus$1
            r1.<init>(r0)
        L1b:
            r13 = r1
            java.lang.Object r0 = r13.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r13.label
            r3 = 1
            if (r2 == 0) goto L43
            if (r2 != r3) goto L3b
            long r1 = r13.J$0
            java.lang.Object r1 = r13.L$2
            com.example.xie.workbench.machine.GrblReadGateway r1 = (com.example.xie.workbench.machine.GrblReadGateway) r1
            java.lang.Object r2 = r13.L$1
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            java.lang.Object r3 = r13.L$0
            com.example.xie.workbench.machine.GrblReadGateway r3 = (com.example.xie.workbench.machine.GrblReadGateway) r3
            kotlin.ResultKt.throwOnFailure(r0)
            goto L74
        L3b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L43:
            kotlin.ResultKt.throwOnFailure(r0)
            unlockAlarm$lambda$91$current$84(r19)
            com.example.xie.workbench.machine.GrblReadGateway$Query r0 = com.example.xie.workbench.machine.GrblReadGateway.Query.STATUS
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r16)
            r13.L$0 = r2
            r7 = r19
            r13.L$1 = r7
            r2 = r16
            r13.L$2 = r2
            r4 = r17
            r13.J$0 = r4
            r13.label = r3
            r6 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r14 = 500(0x1f4, float:7.0E-43)
            r15 = 0
            r3 = r0
            java.lang.Object r0 = exchange$default(r2, r3, r4, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            if (r0 != r1) goto L70
            return r1
        L70:
            r1 = r16
            r2 = r19
        L74:
            java.util.List r0 = (java.util.List) r0
            java.lang.Object r0 = kotlin.collections.CollectionsKt.single(r0)
            java.lang.String r0 = (java.lang.String) r0
            com.example.xie.workbench.machine.GrblStatus r0 = r1.parseStatus(r0)
            if (r0 == 0) goto L86
            unlockAlarm$lambda$91$current$84(r2)
            return r0
        L86:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Required value was null."
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.GrblReadGateway.unlockAlarm$lambda$91$readStatus(com.example.xie.workbench.machine.GrblReadGateway, long, kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:152:0x01a1, code lost:
    
        if (synchronizeMode$lambda$103$write$default(r22, r2, r3, r4, false, r6, 16, null) == r15) goto L126;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x00e5: MOVE (r2 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]), block:B:205:0x00e5 */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x009d: MOVE (r2 I:??[OBJECT, ARRAY]) = (r7 I:??[OBJECT, ARRAY]), block:B:208:0x009d */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01d1 A[Catch: all -> 0x021e, TryCatch #19 {all -> 0x021e, blocks: (B:118:0x01f0, B:128:0x01c5, B:130:0x01d1, B:138:0x01a7, B:149:0x0189, B:173:0x0155), top: B:172:0x0155 }] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x011d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0330 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x02e3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002c  */
    /* JADX WARN: Type inference failed for: r0v31, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v39, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r2v47 */
    /* JADX WARN: Type inference failed for: r2v48, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v56, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r2v59 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object synchronizeMode(boolean r23, kotlin.jvm.functions.Function0<java.lang.Boolean> r24, kotlin.coroutines.Continuation<? super kotlin.Unit> r25) {
        /*
            Method dump skipped, instructions count: 878
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.GrblReadGateway.synchronizeMode(boolean, kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object synchronizeMode$lambda$103$stationary$98(kotlin.jvm.functions.Function0<java.lang.Boolean> r16, com.example.xie.workbench.machine.GrblReadGateway r17, boolean r18, kotlin.coroutines.Continuation<? super kotlin.Unit> r19) {
        /*
            r0 = r17
            r1 = r19
            boolean r2 = r1 instanceof com.example.xie.workbench.machine.GrblReadGateway$synchronizeMode$2$stationary$1
            if (r2 == 0) goto L18
            r2 = r1
            com.example.xie.workbench.machine.GrblReadGateway$synchronizeMode$2$stationary$1 r2 = (com.example.xie.workbench.machine.GrblReadGateway$synchronizeMode$2$stationary$1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r3 & r4
            if (r3 == 0) goto L18
            int r1 = r2.label
            int r1 = r1 - r4
            r2.label = r1
            goto L1d
        L18:
            com.example.xie.workbench.machine.GrblReadGateway$synchronizeMode$2$stationary$1 r2 = new com.example.xie.workbench.machine.GrblReadGateway$synchronizeMode$2$stationary$1
            r2.<init>(r1)
        L1d:
            r11 = r2
            java.lang.Object r1 = r11.result
            java.lang.Object r14 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r11.label
            r3 = 1
            if (r2 == 0) goto L46
            if (r2 != r3) goto L3e
            boolean r0 = r11.Z$0
            java.lang.Object r2 = r11.L$2
            com.example.xie.workbench.machine.GrblReadGateway r2 = (com.example.xie.workbench.machine.GrblReadGateway) r2
            java.lang.Object r3 = r11.L$1
            com.example.xie.workbench.machine.GrblReadGateway r3 = (com.example.xie.workbench.machine.GrblReadGateway) r3
            java.lang.Object r4 = r11.L$0
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            kotlin.ResultKt.throwOnFailure(r1)
            r15 = r0
            goto L7e
        L3e:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L46:
            kotlin.ResultKt.throwOnFailure(r1)
            java.lang.Object r1 = r16.invoke()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto Lc8
            com.example.xie.workbench.machine.GrblReadGateway$Query r1 = com.example.xie.workbench.machine.GrblReadGateway.Query.STATUS
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r16)
            r11.L$0 = r2
            r11.L$1 = r0
            r11.L$2 = r0
            r15 = r18
            r11.Z$0 = r15
            r11.label = r3
            r2 = 0
            r4 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r12 = 502(0x1f6, float:7.03E-43)
            r13 = 0
            r5 = r16
            java.lang.Object r1 = exchange$default(r0, r1, r2, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            if (r1 != r14) goto L7b
            return r14
        L7b:
            r2 = r17
            r3 = r2
        L7e:
            java.util.List r1 = (java.util.List) r1
            java.lang.Object r0 = kotlin.collections.CollectionsKt.single(r1)
            java.lang.String r0 = (java.lang.String) r0
            com.example.xie.workbench.machine.GrblStatus r0 = r2.parseStatus(r0)
            if (r0 == 0) goto Lbc
            if (r15 == 0) goto La2
            com.example.xie.workbench.machine.ControllerDialect r1 = r3.dialect
            com.example.xie.workbench.machine.ControllerDialect r2 = com.example.xie.workbench.machine.ControllerDialect.GRBL
            if (r1 != r2) goto L95
            goto La2
        L95:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "当前固件不支持激光控制"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        La2:
            java.lang.String r1 = r0.getIdleBlockReason()
            if (r1 != 0) goto Lab
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lab:
            java.lang.String r0 = r0.getIdleBlockReason()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        Lbc:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Required value was null."
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        Lc8:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "设备连接已改变"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.GrblReadGateway.synchronizeMode$lambda$103$stationary$98(kotlin.jvm.functions.Function0, com.example.xie.workbench.machine.GrblReadGateway, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00b5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object synchronizeMode$lambda$103$write(com.example.xie.workbench.machine.GrblReadGateway r19, kotlin.jvm.functions.Function0<java.lang.Boolean> r20, boolean r21, java.lang.String r22, boolean r23, kotlin.coroutines.Continuation<? super java.util.List<java.lang.String>> r24) {
        /*
            r0 = r19
            r1 = r20
            r2 = r21
            r3 = r24
            boolean r4 = r3 instanceof com.example.xie.workbench.machine.GrblReadGateway$synchronizeMode$2$write$1
            if (r4 == 0) goto L1c
            r4 = r3
            com.example.xie.workbench.machine.GrblReadGateway$synchronizeMode$2$write$1 r4 = (com.example.xie.workbench.machine.GrblReadGateway$synchronizeMode$2$write$1) r4
            int r5 = r4.label
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r5 & r6
            if (r5 == 0) goto L1c
            int r3 = r4.label
            int r3 = r3 - r6
            r4.label = r3
            goto L21
        L1c:
            com.example.xie.workbench.machine.GrblReadGateway$synchronizeMode$2$write$1 r4 = new com.example.xie.workbench.machine.GrblReadGateway$synchronizeMode$2$write$1
            r4.<init>(r3)
        L21:
            java.lang.Object r3 = r4.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r6 = r4.label
            r7 = 2
            r8 = 1
            if (r6 == 0) goto L65
            if (r6 == r8) goto L4d
            if (r6 != r7) goto L45
            boolean r0 = r4.Z$1
            boolean r0 = r4.Z$0
            java.lang.Object r0 = r4.L$2
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r0 = r4.L$1
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            java.lang.Object r0 = r4.L$0
            com.example.xie.workbench.machine.GrblReadGateway r0 = (com.example.xie.workbench.machine.GrblReadGateway) r0
            kotlin.ResultKt.throwOnFailure(r3)
            return r3
        L45:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L4d:
            boolean r0 = r4.Z$1
            boolean r1 = r4.Z$0
            java.lang.Object r2 = r4.L$2
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r6 = r4.L$1
            kotlin.jvm.functions.Function0 r6 = (kotlin.jvm.functions.Function0) r6
            java.lang.Object r8 = r4.L$0
            com.example.xie.workbench.machine.GrblReadGateway r8 = (com.example.xie.workbench.machine.GrblReadGateway) r8
            kotlin.ResultKt.throwOnFailure(r3)
            r11 = r0
            r9 = r2
            r10 = r6
            r0 = r8
            goto L84
        L65:
            kotlin.ResultKt.throwOnFailure(r3)
            r4.L$0 = r0
            r4.L$1 = r1
            r3 = r22
            r4.L$2 = r3
            r4.Z$0 = r2
            r6 = r23
            r4.Z$1 = r6
            r4.label = r8
            java.lang.Object r8 = synchronizeMode$lambda$103$stationary$98(r1, r0, r2, r4)
            if (r8 != r5) goto L80
            r0 = r5
            goto Lb4
        L80:
            r10 = r1
            r1 = r2
            r9 = r3
            r11 = r6
        L84:
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r4.L$0 = r2
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
            r4.L$1 = r2
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r4.L$2 = r2
            r4.Z$0 = r1
            r4.Z$1 = r11
            r4.label = r7
            r6 = 0
            r7 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r17 = 482(0x1e2, float:6.75E-43)
            r18 = 0
            r16 = r5
            r5 = r0
            r0 = r16
            r16 = r4
            java.lang.Object r1 = exchange$default(r5, r6, r7, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            if (r1 != r0) goto Lb5
        Lb4:
            return r0
        Lb5:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.GrblReadGateway.synchronizeMode$lambda$103$write(com.example.xie.workbench.machine.GrblReadGateway, kotlin.jvm.functions.Function0, boolean, java.lang.String, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    static /* synthetic */ Object synchronizeMode$lambda$103$write$default(GrblReadGateway grblReadGateway, Function0 function0, boolean z, String str, boolean z2, Continuation continuation, int i, Object obj) {
        if ((i & 16) != 0) {
            z2 = false;
        }
        return synchronizeMode$lambda$103$write(grblReadGateway, function0, z, str, z2, continuation);
    }

    private static final Double synchronizeMode$lambda$103$value(List<String> list, String str) {
        Object obj;
        String substringAfter$default;
        String substringBefore$default;
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (StringsKt.startsWith$default((String) obj, "$" + str + "=", false, 2, (Object) null)) {
                break;
            }
        }
        String str2 = (String) obj;
        if (str2 == null || (substringAfter$default = StringsKt.substringAfter$default(str2, '=', (String) null, 2, (Object) null)) == null || (substringBefore$default = StringsKt.substringBefore$default(substringAfter$default, ' ', (String) null, 2, (Object) null)) == null) {
            return null;
        }
        return StringsKt.toDoubleOrNull(substringBefore$default);
    }

    public final Object readBoardSettings(Function0<Boolean> function0, Continuation<? super List<BoardParameter>> continuation) {
        return boardSettingsTransaction(null, MapsKt.emptyMap(), function0, continuation);
    }

    public final Object saveBoardSettings(List<BoardParameter> list, Map<Integer, String> map, Function0<Boolean> function0, Continuation<? super List<BoardParameter>> continuation) {
        return boardSettingsTransaction(list, map, function0, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x04e0  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0507  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x05fd  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0209 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0637 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:208:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x01a8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:255:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x065d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x056c A[Catch: all -> 0x05d6, LOOP:0: B:47:0x0566->B:49:0x056c, LOOP_END, TryCatch #14 {all -> 0x05d6, blocks: (B:46:0x0548, B:47:0x0566, B:49:0x056c, B:51:0x058f, B:70:0x0598, B:71:0x05a0, B:73:0x05a6, B:77:0x05c7, B:78:0x05cf), top: B:45:0x0548 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0597  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x062f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0598 A[Catch: all -> 0x05d6, TryCatch #14 {all -> 0x05d6, blocks: (B:46:0x0548, B:47:0x0566, B:49:0x056c, B:51:0x058f, B:70:0x0598, B:71:0x05a0, B:73:0x05a6, B:77:0x05c7, B:78:0x05cf), top: B:45:0x0548 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x03f6 A[Catch: all -> 0x05da, TRY_LEAVE, TryCatch #17 {all -> 0x05da, blocks: (B:93:0x03f0, B:95:0x03f6, B:112:0x050d), top: B:92:0x03f0 }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    /* JADX WARN: Type inference failed for: r10v7, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r12v29, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v45 */
    /* JADX WARN: Type inference failed for: r4v46 */
    /* JADX WARN: Type inference failed for: r4v49 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v51, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r4v54 */
    /* JADX WARN: Type inference failed for: r4v55 */
    /* JADX WARN: Type inference failed for: r4v56 */
    /* JADX WARN: Type inference failed for: r4v57 */
    /* JADX WARN: Type inference failed for: r4v58 */
    /* JADX WARN: Type inference failed for: r4v59 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:101:0x04e0 -> B:88:0x04f9). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object boardSettingsTransaction(java.util.List<com.example.xie.workbench.machine.BoardParameter> r31, java.util.Map<java.lang.Integer, java.lang.String> r32, kotlin.jvm.functions.Function0<java.lang.Boolean> r33, kotlin.coroutines.Continuation<? super java.util.List<com.example.xie.workbench.machine.BoardParameter>> r34) {
        /*
            Method dump skipped, instructions count: 1684
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.GrblReadGateway.boardSettingsTransaction(java.util.List, java.util.Map, kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private static final void boardSettingsTransaction$lambda$124$current$107(Function0<Boolean> function0) {
        if (!function0.invoke().booleanValue()) {
            throw new IllegalStateException("设备连接已改变，请重新读取参数".toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object boardSettingsTransaction$lambda$124$status(com.example.xie.workbench.machine.GrblReadGateway r17, kotlin.jvm.functions.Function0<java.lang.Boolean> r18, boolean r19, kotlin.coroutines.Continuation<? super kotlin.Unit> r20) {
        /*
            Method dump skipped, instructions count: 224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.GrblReadGateway.boardSettingsTransaction$lambda$124$status(com.example.xie.workbench.machine.GrblReadGateway, kotlin.jvm.functions.Function0, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:13:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object boardSettingsTransaction$lambda$124$read(com.example.xie.workbench.machine.GrblReadGateway r17, kotlin.jvm.functions.Function0<java.lang.Boolean> r18, kotlin.coroutines.Continuation<? super java.util.List<com.example.xie.workbench.machine.BoardParameter>> r19) {
        /*
            Method dump skipped, instructions count: 193
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.GrblReadGateway.boardSettingsTransaction$lambda$124$read(com.example.xie.workbench.machine.GrblReadGateway, kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void arm(MotionPlan candidate, WritePermitVerifier.VerifiedPlan verified, Function0<Boolean> stillValid) {
        Intrinsics.checkNotNullParameter(candidate, "candidate");
        Intrinsics.checkNotNullParameter(verified, "verified");
        Intrinsics.checkNotNullParameter(stillValid, "stillValid");
        synchronized (this.writeLock) {
            if (candidate.getIsTrialWrite()) {
                throw new IllegalStateException("试写任务不能冒用服务器许可通道".toString());
            }
            if (this.stopped || this.plan != null || this.maintenanceActive || !stillValid.invoke().booleanValue()) {
                throw new IllegalStateException("连接或授权状态无效".toString());
            }
            if (!Intrinsics.areEqual(verified.getBinding().getJobId(), candidate.getId()) || !Intrinsics.areEqual(verified.getBinding().getSource(), candidate.getSource()) || !Intrinsics.areEqual(verified.getLines(), candidate.getLines()) || !Intrinsics.areEqual(verified.getProgramSha256(), candidate.getHash())) {
                throw new IllegalStateException("已验签内容与落盘任务不一致".toString());
            }
            if (!verified.executionValid()) {
                throw new IllegalStateException("书写许可已过期，请重新申请".toString());
            }
            if (verified.getPageScoped() && (!candidate.isPageWrite() || !verified.startValid())) {
                throw new IllegalStateException("整页许可超过开始时限或任务类型不符".toString());
            }
            if (!this.usedPermits.add(verified.getPermitId())) {
                throw new IllegalStateException("许可不能重放".toString());
            }
            resetMotionAckTracking();
            this.plan = candidate;
            this.permit = verified;
            this.valid = stillValid;
            this.nextLine = 0;
            this.pageStarted = false;
            this.paused = false;
            this.holdRequested = false;
            this.resumeDeadline = 0L;
            this.lastMotionSent = "未发送";
            this.lastMotionAck = -1;
            this.nextWritingStatus = 0L;
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void armTrial(MotionPlan candidate, Function0<Boolean> stillValid) {
        Intrinsics.checkNotNullParameter(candidate, "candidate");
        Intrinsics.checkNotNullParameter(stillValid, "stillValid");
        synchronized (this.writeLock) {
            if (!candidate.getIsTrialWrite() || !Intrinsics.areEqual(candidate.getSourceTextSha256(), TrialWritePolicy.INSTANCE.getTextSha256()) || StringsKt.isBlank(candidate.getPathHash())) {
                throw new IllegalStateException("本地任务不是固定内容试写".toString());
            }
            if (this.stopped || this.plan != null || this.maintenanceActive || !stillValid.invoke().booleanValue()) {
                throw new IllegalStateException("连接或试写任务状态无效".toString());
            }
            if (!this.usedLocalJobs.add(candidate.getId())) {
                throw new IllegalStateException("试写任务不能重放".toString());
            }
            resetMotionAckTracking();
            this.plan = candidate;
            this.permit = null;
            this.valid = stillValid;
            this.nextLine = 0;
            this.paused = false;
            this.holdRequested = false;
            this.resumeDeadline = 0L;
            this.lastMotionSent = "未发送";
            this.lastMotionAck = -1;
            this.nextWritingStatus = 0L;
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void armLocalControl(MotionPlan candidate, Function0<Boolean> stillValid) {
        Intrinsics.checkNotNullParameter(candidate, "candidate");
        Intrinsics.checkNotNullParameter(stillValid, "stillValid");
        synchronized (this.writeLock) {
            if (!candidate.isLocalControl()) {
                throw new IllegalStateException("本机控制仅支持点动和抬落笔".toString());
            }
            if (this.stopped || this.plan != null || this.maintenanceActive || !stillValid.invoke().booleanValue()) {
                throw new IllegalStateException("设备连接或手动任务状态无效".toString());
            }
            if (!this.usedLocalJobs.add(candidate.getId())) {
                throw new IllegalStateException("手动任务不能重放".toString());
            }
            resetMotionAckTracking();
            this.plan = candidate;
            this.permit = null;
            this.valid = stillValid;
            this.nextLine = 0;
            this.pageStarted = false;
            this.paused = false;
            this.holdRequested = false;
            this.resumeDeadline = 0L;
            this.lastMotionSent = "未发送";
            this.lastMotionAck = -1;
            this.nextWritingStatus = 0L;
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void renewPermit(MotionPlan expected, WritePermitVerifier.VerifiedPlan verified) {
        Intrinsics.checkNotNullParameter(expected, "expected");
        Intrinsics.checkNotNullParameter(verified, "verified");
        synchronized (this.writeLock) {
            checkAuthority();
            WritePermitVerifier.VerifiedPlan verifiedPlan = this.permit;
            if (verifiedPlan == null) {
                throw new IllegalStateException("固定内容试写不需要续期".toString());
            }
            if (verifiedPlan.getPageScoped() || verified.getPageScoped()) {
                throw new IllegalStateException("整页授权不能续期或转换许可类型".toString());
            }
            if (this.plan != expected || expected.getIsTrialWrite() || StringsKt.isBlank(expected.getPathHash()) || expected.getRecoveryFor() != null) {
                throw new IllegalStateException("续期任务与当前书写任务不一致".toString());
            }
            if (!Intrinsics.areEqual(verified.getBinding(), verifiedPlan.getBinding()) || !Intrinsics.areEqual(verified.getLines(), expected.getLines()) || !Intrinsics.areEqual(verified.getProgramSha256(), expected.getHash())) {
                throw new IllegalStateException("续期许可与原任务、账号或设备不匹配".toString());
            }
            if (verified.getExpiresAt().compareTo(verifiedPlan.getExpiresAt()) <= 0 || Instant.now().compareTo(verified.getExpiresAt()) >= 0) {
                throw new IllegalStateException("续期许可没有延长有效时间".toString());
            }
            if (!this.usedPermits.add(verified.getPermitId())) {
                throw new IllegalStateException("许可不能重放".toString());
            }
            this.permit = verified;
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkAuthority() {
        MotionPlan motionPlan = this.plan;
        if (this.stopped || motionPlan == null || !this.valid.invoke().booleanValue()) {
            throw new IllegalStateException("设备连接或登录会话已失效，停止继续发送".toString());
        }
        if (motionPlan.getIsTrialWrite() || (motionPlan.isLocalControl() && this.permit == null)) {
            if (this.permit != null) {
                throw new IllegalStateException("本机任务授权类型无效".toString());
            }
            return;
        }
        WritePermitVerifier.VerifiedPlan verifiedPlan = this.permit;
        if (verifiedPlan == null || !verifiedPlan.executionValid()) {
            throw new IllegalStateException("本次书写许可执行时间已到期，停止继续发送".toString());
        }
        WritePermitVerifier.VerifiedPlan verifiedPlan2 = this.permit;
        if (verifiedPlan2 == null || !verifiedPlan2.getPageScoped() || this.pageStarted) {
            return;
        }
        WritePermitVerifier.VerifiedPlan verifiedPlan3 = this.permit;
        Intrinsics.checkNotNull(verifiedPlan3);
        if (!verifiedPlan3.startValid()) {
            throw new IllegalStateException("本页许可超过开始时限，请重新准备".toString());
        }
    }

    public final boolean getSupportsBufferedWriting() {
        return this.dialect == ControllerDialect.GRBL;
    }

    /* compiled from: GrblProtocol.kt */
    @Metadata(m443d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J/\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, m444d2 = {"Lcom/example/xie/workbench/machine/GrblReadGateway$QueuedStopReturn;", "", "plan", "Lcom/example/xie/workbench/machine/MotionPlan;", "permit", "Lcom/example/xie/workbench/machine/WritePermitVerifier$VerifiedPlan;", "valid", "Lkotlin/Function0;", "", "<init>", "(Lcom/example/xie/workbench/machine/MotionPlan;Lcom/example/xie/workbench/machine/WritePermitVerifier$VerifiedPlan;Lkotlin/jvm/functions/Function0;)V", "getPlan", "()Lcom/example/xie/workbench/machine/MotionPlan;", "getPermit", "()Lcom/example/xie/workbench/machine/WritePermitVerifier$VerifiedPlan;", "getValid", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* data */ class QueuedStopReturn {
        public static final int $stable = 8;
        private final WritePermitVerifier.VerifiedPlan permit;
        private final MotionPlan plan;
        private final Function0<Boolean> valid;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ QueuedStopReturn copy$default(QueuedStopReturn queuedStopReturn, MotionPlan motionPlan, WritePermitVerifier.VerifiedPlan verifiedPlan, Function0 function0, int i, Object obj) {
            if ((i & 1) != 0) {
                motionPlan = queuedStopReturn.plan;
            }
            if ((i & 2) != 0) {
                verifiedPlan = queuedStopReturn.permit;
            }
            if ((i & 4) != 0) {
                function0 = queuedStopReturn.valid;
            }
            return queuedStopReturn.copy(motionPlan, verifiedPlan, function0);
        }

        /* renamed from: component1, reason: from getter */
        public final MotionPlan getPlan() {
            return this.plan;
        }

        /* renamed from: component2, reason: from getter */
        public final WritePermitVerifier.VerifiedPlan getPermit() {
            return this.permit;
        }

        public final Function0<Boolean> component3() {
            return this.valid;
        }

        public final QueuedStopReturn copy(MotionPlan plan, WritePermitVerifier.VerifiedPlan permit, Function0<Boolean> valid) {
            Intrinsics.checkNotNullParameter(plan, "plan");
            Intrinsics.checkNotNullParameter(valid, "valid");
            return new QueuedStopReturn(plan, permit, valid);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof QueuedStopReturn)) {
                return false;
            }
            QueuedStopReturn queuedStopReturn = (QueuedStopReturn) other;
            return Intrinsics.areEqual(this.plan, queuedStopReturn.plan) && Intrinsics.areEqual(this.permit, queuedStopReturn.permit) && Intrinsics.areEqual(this.valid, queuedStopReturn.valid);
        }

        public int hashCode() {
            int hashCode = this.plan.hashCode() * 31;
            WritePermitVerifier.VerifiedPlan verifiedPlan = this.permit;
            return ((hashCode + (verifiedPlan == null ? 0 : verifiedPlan.hashCode())) * 31) + this.valid.hashCode();
        }

        public String toString() {
            return "QueuedStopReturn(plan=" + this.plan + ", permit=" + this.permit + ", valid=" + this.valid + ")";
        }

        public QueuedStopReturn(MotionPlan plan, WritePermitVerifier.VerifiedPlan verifiedPlan, Function0<Boolean> valid) {
            Intrinsics.checkNotNullParameter(plan, "plan");
            Intrinsics.checkNotNullParameter(valid, "valid");
            this.plan = plan;
            this.permit = verifiedPlan;
            this.valid = valid;
        }

        public final WritePermitVerifier.VerifiedPlan getPermit() {
            return this.permit;
        }

        public final MotionPlan getPlan() {
            return this.plan;
        }

        public final Function0<Boolean> getValid() {
            return this.valid;
        }
    }

    public final boolean getSupportsQueuedStopReturn$app() {
        return getRequiresCommandBoundaryStop() && this.transport == DeviceTransport.BLUETOOTH;
    }

    private final void resetMotionAckTracking() {
        this.pendingMotionAcks = 0;
        this.motionWriteFailed = false;
        this.armedStopRecoveryId = null;
        this.boundaryStopping = false;
        this.stoppedAtCommandBoundary = false;
        this.queuedPause = false;
        this.queuedResume = false;
        this.pausedPosition = null;
        this.plannedPauseEndpoint = null;
        this.pauseSequence = 0;
        this.pauseRequestedAt = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void writeMotionBytes(byte[] bytes) {
        this.pendingMotionAcks++;
        try {
            writeSerial(bytes, 1000);
        } catch (Exception e) {
            this.motionWriteFailed = true;
            throw e;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0070, code lost:
    
        if (new kotlin.text.Regex("G[01] X-?[0-9]+(?:\\.[0-9]{1,3})? Y-?[0-9]+(?:\\.[0-9]{1,3})? F[0-9]+(?:\\.[0-9]{1,3})?").matches(r7) == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00a7, code lost:
    
        throw new java.lang.IllegalStateException("任务指令超出受控输出白名单".toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0098, code lost:
    
        if (new kotlin.text.Regex("G1(?: [XYZF]-?[0-9]+(?:\\.[0-9]{1,3})?){2,4}").matches(r7) == false) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final byte[] checkedMotionBytes(java.lang.String r7) {
        /*
            r6 = this;
            com.example.xie.workbench.machine.MotionPlan r6 = r6.plan
            if (r6 == 0) goto Lf
            com.example.xie.workbench.machine.MachineSafety r6 = r6.getSafety()
            if (r6 == 0) goto Lf
            com.example.xie.workbench.ModePreferences r6 = r6.getMode()
            goto L10
        Lf:
            r6 = 0
        L10:
            r0 = 2
            r1 = 0
            java.lang.String r2 = "G90"
            r3 = 1
            if (r6 == 0) goto L73
            boolean r4 = r6.getLaser()
            if (r4 != r3) goto L73
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r2)
            if (r2 != 0) goto La8
            java.lang.String r2 = "M5 S0"
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r2)
            if (r2 != 0) goto La8
            java.lang.String[] r0 = new java.lang.String[r0]
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            int r2 = r6.getEngravingPower()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "M4 S"
            r4.<init>(r5)
            java.lang.StringBuilder r2 = r4.append(r2)
            java.lang.String r2 = r2.toString()
            r0[r1] = r2
            int r6 = r6.getBoundaryPower()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r5)
            java.lang.StringBuilder r6 = r1.append(r6)
            java.lang.String r6 = r6.toString()
            r0[r3] = r6
            java.util.List r6 = kotlin.collections.CollectionsKt.listOf(r0)
            boolean r6 = r6.contains(r7)
            if (r6 != 0) goto La8
            kotlin.text.Regex r6 = new kotlin.text.Regex
            java.lang.String r0 = "G[01] X-?[0-9]+(?:\\.[0-9]{1,3})? Y-?[0-9]+(?:\\.[0-9]{1,3})? F[0-9]+(?:\\.[0-9]{1,3})?"
            r6.<init>(r0)
            r0 = r7
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            boolean r6 = r6.matches(r0)
            if (r6 == 0) goto L9b
            goto La8
        L73:
            r6 = 3
            java.lang.String[] r6 = new java.lang.String[r6]
            java.lang.String r4 = "G21"
            r6[r1] = r4
            r6[r3] = r2
            java.lang.String r1 = "G94"
            r6[r0] = r1
            java.util.List r6 = kotlin.collections.CollectionsKt.listOf(r6)
            boolean r6 = r6.contains(r7)
            if (r6 != 0) goto La8
            kotlin.text.Regex r6 = new kotlin.text.Regex
            java.lang.String r0 = "G1(?: [XYZF]-?[0-9]+(?:\\.[0-9]{1,3})?){2,4}"
            r6.<init>(r0)
            r0 = r7
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            boolean r6 = r6.matches(r0)
            if (r6 == 0) goto L9b
            goto La8
        L9b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "任务指令超出受控输出白名单"
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            throw r6
        La8:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.String r7 = "\n"
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.String r6 = r6.toString()
            java.nio.charset.Charset r7 = kotlin.text.Charsets.US_ASCII
            byte[] r6 = r6.getBytes(r7)
            java.lang.String r7 = "getBytes(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r7)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.GrblReadGateway.checkedMotionBytes(java.lang.String):byte[]");
    }

    public static /* synthetic */ Object sendWritingBuffered$default(GrblReadGateway grblReadGateway, long j, Integer num, Function2 function2, Function1 function1, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 8000;
        }
        return grblReadGateway.sendWritingBuffered(j, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : function2, function1, continuation);
    }

    public final Object sendWritingBuffered(long j, Integer num, Function2<? super MotionPlan, ? super Continuation<? super QueuedStopReturn>, ? extends Object> function2, Function1<? super Integer, Unit> function1, Continuation<? super Boolean> continuation) {
        return sendBuffered(j, num, false, function1, function2, continuation);
    }

    public static /* synthetic */ Object sendStopRecoveryBuffered$default(GrblReadGateway grblReadGateway, long j, Function1 function1, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 8000;
        }
        return grblReadGateway.sendStopRecoveryBuffered(j, function1, continuation);
    }

    public final Object sendStopRecoveryBuffered(long j, Function1<? super Integer, Unit> function1, Continuation<? super Boolean> continuation) {
        return sendBuffered$default(this, j, null, true, function1, null, continuation, 16, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0389, code lost:
    
        if (r4.longValue() != r1) goto L116;
     */
    /* JADX WARN: Removed duplicated region for block: B:105:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x012a A[Catch: all -> 0x016c, TryCatch #2 {, blocks: (B:110:0x00dd, B:114:0x00ea, B:117:0x00f5, B:120:0x0104, B:121:0x011e, B:123:0x012a, B:124:0x0131, B:132:0x00fc), top: B:109:0x00dd }] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01e0  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x02d9 -> B:12:0x02ea). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object reconcileBufferedCompletion(com.example.xie.workbench.machine.MotionPlan r34, long r35, int r37, long r38, kotlin.coroutines.Continuation<? super kotlin.Unit> r40) {
        /*
            Method dump skipped, instructions count: 1028
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.GrblReadGateway.reconcileBufferedCompletion(com.example.xie.workbench.machine.MotionPlan, long, int, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean reconcileBufferedCompletion$current$154(GrblReadGateway grblReadGateway, MotionPlan motionPlan, long j) {
        synchronized (grblReadGateway.writeLock) {
            grblReadGateway.checkAuthority();
            if (grblReadGateway.plan != motionPlan || !grblReadGateway.getRequiresCommandBoundaryStop() || grblReadGateway.controllerGeneration != j || grblReadGateway.motionWriteFailed || grblReadGateway.paused || grblReadGateway.holdRequested || motionPlan.getSafety().getMode().getLaser()) {
                throw new IllegalStateException("完成核验期间任务或主板状态改变".toString());
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object sendBuffered(long r19, java.lang.Integer r21, boolean r22, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r23, kotlin.jvm.functions.Function2<? super com.example.xie.workbench.machine.MotionPlan, ? super kotlin.coroutines.Continuation<? super com.example.xie.workbench.machine.GrblReadGateway.QueuedStopReturn>, ? extends java.lang.Object> r24, kotlin.coroutines.Continuation<? super java.lang.Boolean> r25) {
        /*
            Method dump skipped, instructions count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.GrblReadGateway.sendBuffered(long, java.lang.Integer, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    static /* synthetic */ Object sendBuffered$default(GrblReadGateway grblReadGateway, long j, Integer num, boolean z, Function1 function1, Function2 function2, Continuation continuation, int i, Object obj) {
        if ((i & 16) != 0) {
            function2 = null;
        }
        return grblReadGateway.sendBuffered(j, num, z, function1, function2, continuation);
    }

    public static /* synthetic */ Object sendNext$default(GrblReadGateway grblReadGateway, int i, long j, Continuation continuation, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            j = 8000;
        }
        return grblReadGateway.sendNext(i, j, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object sendNext(int r15, long r16, kotlin.coroutines.Continuation<? super kotlin.Unit> r18) {
        /*
            r14 = this;
            r0 = r18
            boolean r1 = r0 instanceof com.example.xie.workbench.machine.GrblReadGateway$sendNext$1
            if (r1 == 0) goto L16
            r1 = r0
            com.example.xie.workbench.machine.GrblReadGateway$sendNext$1 r1 = (com.example.xie.workbench.machine.GrblReadGateway$sendNext$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 & r3
            if (r2 == 0) goto L16
            int r0 = r1.label
            int r0 = r0 - r3
            r1.label = r0
            goto L1b
        L16:
            com.example.xie.workbench.machine.GrblReadGateway$sendNext$1 r1 = new com.example.xie.workbench.machine.GrblReadGateway$sendNext$1
            r1.<init>(r14, r0)
        L1b:
            java.lang.Object r0 = r1.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r1.label
            r4 = 0
            r5 = 2
            r6 = 1
            r7 = 0
            if (r3 == 0) goto L57
            if (r3 == r6) goto L48
            if (r3 != r5) goto L40
            int r14 = r1.I$2
            int r14 = r1.I$1
            long r14 = r1.J$0
            int r14 = r1.I$0
            java.lang.Object r14 = r1.L$0
            kotlinx.coroutines.sync.Mutex r14 = (kotlinx.coroutines.sync.Mutex) r14
            kotlin.ResultKt.throwOnFailure(r0)     // Catch: java.lang.Throwable -> L3d
            goto L96
        L3d:
            r0 = move-exception
            r15 = r0
            goto L9f
        L40:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L48:
            int r15 = r1.I$1
            long r8 = r1.J$0
            int r3 = r1.I$0
            java.lang.Object r6 = r1.L$0
            kotlinx.coroutines.sync.Mutex r6 = (kotlinx.coroutines.sync.Mutex) r6
            kotlin.ResultKt.throwOnFailure(r0)
            r12 = r3
            goto L72
        L57:
            kotlin.ResultKt.throwOnFailure(r0)
            kotlinx.coroutines.sync.Mutex r0 = r14.gate
            r1.L$0 = r0
            r1.I$0 = r15
            r8 = r16
            r1.J$0 = r8
            r1.I$1 = r4
            r1.label = r6
            java.lang.Object r3 = r0.lock(r7, r1)
            if (r3 != r2) goto L6f
            goto L94
        L6f:
            r12 = r15
            r6 = r0
            r15 = r4
        L72:
            r10 = r8
            kotlinx.coroutines.CoroutineDispatcher r0 = kotlinx.coroutines.Dispatchers.getIO()     // Catch: java.lang.Throwable -> L9c
            kotlin.coroutines.CoroutineContext r0 = (kotlin.coroutines.CoroutineContext) r0     // Catch: java.lang.Throwable -> L9c
            com.example.xie.workbench.machine.GrblReadGateway$sendNext$2$1 r8 = new com.example.xie.workbench.machine.GrblReadGateway$sendNext$2$1     // Catch: java.lang.Throwable -> L9c
            r13 = 0
            r9 = r14
            r8.<init>(r9, r10, r12, r13)     // Catch: java.lang.Throwable -> L9c
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8     // Catch: java.lang.Throwable -> L9c
            r1.L$0 = r6     // Catch: java.lang.Throwable -> L9c
            r1.I$0 = r12     // Catch: java.lang.Throwable -> L9c
            r1.J$0 = r10     // Catch: java.lang.Throwable -> L9c
            r1.I$1 = r15     // Catch: java.lang.Throwable -> L9c
            r1.I$2 = r4     // Catch: java.lang.Throwable -> L9c
            r1.label = r5     // Catch: java.lang.Throwable -> L9c
            java.lang.Object r14 = kotlinx.coroutines.BuildersKt.withContext(r0, r8, r1)     // Catch: java.lang.Throwable -> L9c
            if (r14 != r2) goto L95
        L94:
            return r2
        L95:
            r14 = r6
        L96:
            kotlin.Unit r15 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L3d
            r14.unlock(r7)
            return r15
        L9c:
            r0 = move-exception
            r15 = r0
            r14 = r6
        L9f:
            r14.unlock(r7)
            throw r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.GrblReadGateway.sendNext(int, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void requestHold() {
        this.holdRequested = true;
    }

    public final void requestQueuedPause() {
        synchronized (this.writeLock) {
            if (!getSupportsQueuedPause()) {
                throw new IllegalStateException("Check failed.");
            }
            if (!this.queuedPause) {
                this.pauseSequence++;
                this.pauseRequestedAt = System.nanoTime();
            }
            this.holdRequested = true;
            this.queuedPause = true;
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0077, code lost:
    
        if (serveQueuedPause$default(r10, 0, null, null, r5, 7, null) == r0) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0065 A[Catch: all -> 0x0081, TRY_LEAVE, TryCatch #0 {all -> 0x0081, blocks: (B:26:0x0061, B:28:0x0065), top: B:25:0x0061 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object awaitQueuedResume(kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof com.example.xie.workbench.machine.GrblReadGateway$awaitQueuedResume$1
            if (r0 == 0) goto L14
            r0 = r11
            com.example.xie.workbench.machine.GrblReadGateway$awaitQueuedResume$1 r0 = (com.example.xie.workbench.machine.GrblReadGateway$awaitQueuedResume$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r11 = r0.label
            int r11 = r11 - r2
            r0.label = r11
            goto L19
        L14:
            com.example.xie.workbench.machine.GrblReadGateway$awaitQueuedResume$1 r0 = new com.example.xie.workbench.machine.GrblReadGateway$awaitQueuedResume$1
            r0.<init>(r10, r11)
        L19:
            r5 = r0
            java.lang.Object r11 = r5.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 0
            r3 = 2
            r4 = 1
            r8 = 0
            if (r1 == 0) goto L4e
            if (r1 == r4) goto L43
            if (r1 != r3) goto L3b
            int r10 = r5.I$1
            int r10 = r5.I$0
            java.lang.Object r10 = r5.L$0
            kotlinx.coroutines.sync.Mutex r10 = (kotlinx.coroutines.sync.Mutex) r10
            kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Throwable -> L38
            goto L7b
        L38:
            r0 = move-exception
            r11 = r0
            goto L86
        L3b:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L43:
            int r1 = r5.I$0
            java.lang.Object r4 = r5.L$0
            kotlinx.coroutines.sync.Mutex r4 = (kotlinx.coroutines.sync.Mutex) r4
            kotlin.ResultKt.throwOnFailure(r11)
            r11 = r4
            goto L61
        L4e:
            kotlin.ResultKt.throwOnFailure(r11)
            kotlinx.coroutines.sync.Mutex r11 = r10.gate
            r5.L$0 = r11
            r5.I$0 = r2
            r5.label = r4
            java.lang.Object r1 = r11.lock(r8, r5)
            if (r1 != r0) goto L60
            goto L79
        L60:
            r1 = r2
        L61:
            boolean r4 = r10.queuedPause     // Catch: java.lang.Throwable -> L81
            if (r4 == 0) goto L7a
            r5.L$0 = r11     // Catch: java.lang.Throwable -> L81
            r5.I$0 = r1     // Catch: java.lang.Throwable -> L81
            r5.I$1 = r2     // Catch: java.lang.Throwable -> L81
            r5.label = r3     // Catch: java.lang.Throwable -> L81
            r2 = 0
            r3 = 0
            r4 = 0
            r6 = 7
            r7 = 0
            r1 = r10
            java.lang.Object r10 = serveQueuedPause$default(r1, r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L81
            if (r10 != r0) goto L7a
        L79:
            return r0
        L7a:
            r10 = r11
        L7b:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L38
            r10.unlock(r8)
            return r11
        L81:
            r0 = move-exception
            r10 = r0
            r9 = r11
            r11 = r10
            r10 = r9
        L86:
            r10.unlock(r8)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.GrblReadGateway.awaitQueuedResume(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0908, code lost:
    
        if (r12.longValue() != r2) goto L258;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x0568, code lost:
    
        if (r4.longValue() != r13) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:234:0x0665, code lost:
    
        if (r22.longValue() != r5) goto L189;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0842  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x04b7  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0c68 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0603  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0731  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x07ac  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x07f4  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0734  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x06e7  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x05da  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0b8e  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0400 A[Catch: all -> 0x044b, TryCatch #5 {, blocks: (B:319:0x03b3, B:323:0x03c0, B:326:0x03cb, B:329:0x03da, B:330:0x03f4, B:332:0x0400, B:333:0x0407, B:336:0x03d2), top: B:318:0x03b3 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0c0c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0c60  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0c91  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x099e  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0b19  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x084f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0854  */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v65 */
    /* JADX WARN: Type inference failed for: r2v66, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v79 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:72:0x0aef -> B:48:0x0aff). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object serveQueuedPause(int r46, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r47, kotlin.jvm.functions.Function2<? super com.example.xie.workbench.machine.MotionPlan, ? super kotlin.coroutines.Continuation<? super com.example.xie.workbench.machine.GrblReadGateway.QueuedStopReturn>, ? extends java.lang.Object> r48, kotlin.coroutines.Continuation<? super java.lang.Boolean> r49) {
        /*
            Method dump skipped, instructions count: 3292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.GrblReadGateway.serveQueuedPause(int, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object serveQueuedPause$default(GrblReadGateway grblReadGateway, int i, Function1 function1, Function2 function2, Continuation continuation, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = grblReadGateway.nextLine;
        }
        if ((i2 & 2) != 0) {
            function1 = new Function1() { // from class: com.example.xie.workbench.machine.GrblReadGateway$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    Unit unit;
                    ((Integer) obj2).intValue();
                    unit = Unit.INSTANCE;
                    return unit;
                }
            };
        }
        if ((i2 & 4) != 0) {
            function2 = null;
        }
        return grblReadGateway.serveQueuedPause(i, function1, function2, continuation);
    }

    private static final void serveQueuedPause$current$172(GrblReadGateway grblReadGateway, MotionPlan motionPlan, long j) {
        grblReadGateway.checkAuthority();
        if (grblReadGateway.plan != motionPlan || !grblReadGateway.queuedPause || grblReadGateway.controllerGeneration != j) {
            throw new IllegalStateException("暂停任务或主板状态已改变".toString());
        }
    }

    static final boolean serveQueuedPause$lambda$178(GrblReadGateway grblReadGateway, MotionPlan motionPlan, long j) {
        serveQueuedPause$current$172(grblReadGateway, motionPlan, j);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x04b3, code lost:
    
        if (r0.longValue() != r2) goto L101;
     */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0542  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x054f  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0583  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x067a  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x06b0  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0592  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x06c5  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:140:0x06a9 -> B:14:0x06ad). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:141:0x06b0 -> B:15:0x0191). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object serveQueuedPause$stationary$196(com.example.xie.workbench.machine.GrblReadGateway r40, kotlin.jvm.functions.Function2<? super com.example.xie.workbench.machine.MotionPlan, ? super kotlin.coroutines.Continuation<? super com.example.xie.workbench.machine.GrblReadGateway.QueuedStopReturn>, ? extends java.lang.Object> r41, com.example.xie.workbench.machine.MotionPlan r42, long r43, java.util.List<java.lang.Double> r45, boolean r46, kotlin.coroutines.Continuation<? super com.example.xie.workbench.machine.GrblStatus> r47) {
        /*
            Method dump skipped, instructions count: 1748
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.GrblReadGateway.serveQueuedPause$stationary$196(com.example.xie.workbench.machine.GrblReadGateway, kotlin.jvm.functions.Function2, com.example.xie.workbench.machine.MotionPlan, long, java.util.List, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    static /* synthetic */ Object serveQueuedPause$stationary$196$default(GrblReadGateway grblReadGateway, Function2 function2, MotionPlan motionPlan, long j, List list, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 32) != 0) {
            z = false;
        }
        return serveQueuedPause$stationary$196(grblReadGateway, function2, motionPlan, j, list, z, continuation);
    }

    static final boolean serveQueuedPause$stationary$196$lambda$185(QueuedStopReturn queuedStopReturn, GrblReadGateway grblReadGateway, MotionPlan motionPlan, long j) {
        serveQueuedPause$current$172(grblReadGateway, motionPlan, j);
        return queuedStopReturn.getValid().invoke().booleanValue();
    }

    static final boolean serveQueuedPause$stationary$196$lambda$187(QueuedStopReturn queuedStopReturn, GrblReadGateway grblReadGateway, MotionPlan motionPlan, long j) {
        serveQueuedPause$current$172(grblReadGateway, motionPlan, j);
        return queuedStopReturn.getValid().invoke().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0103, code lost:
    
        if (r14.longValue() != r11) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object serveQueuedPause$movePen(com.example.xie.workbench.machine.MotionPlan r18, java.util.List<java.lang.Double> r19, com.example.xie.workbench.machine.GrblReadGateway r20, long r21, double r23, kotlin.coroutines.Continuation<? super kotlin.Unit> r25) {
        /*
            Method dump skipped, instructions count: 527
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.GrblReadGateway.serveQueuedPause$movePen(com.example.xie.workbench.machine.MotionPlan, java.util.List, com.example.xie.workbench.machine.GrblReadGateway, long, double, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void hold() {
        requestHold();
        synchronized (this.writeLock) {
            if (this.queuedPause) {
                return;
            }
            if (!getSupportsReliablePause()) {
                throw new IllegalStateException("当前固件不支持可靠暂停，请使用停止并等待当前命令结束".toString());
            }
            if (this.plan != null && !this.stopped) {
                this.paused = true;
                this.resumeDeadline = 0L;
                writeSerial(new byte[]{33}, 1000);
                this.realtimeStatusVersion++;
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final Object resumeVerified() {
        Object valueOf;
        synchronized (this.writeLock) {
            checkAuthority();
            if (!this.paused) {
                throw new IllegalStateException("Check failed.");
            }
            if (this.queuedPause) {
                this.queuedResume = true;
                valueOf = Unit.INSTANCE;
            } else {
                this.resumeDeadline = System.nanoTime() + 8000000000L;
                writeSerial(new byte[]{126}, 1000);
                this.holdRequested = false;
                long j = this.realtimeStatusVersion;
                this.realtimeStatusVersion = 1 + j;
                valueOf = Long.valueOf(j);
            }
        }
        return valueOf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean latchStop() {
        boolean z = this.plan != null;
        this.stopped = true;
        this.paused = true;
        this.resumeDeadline = 0L;
        this.pausedPosition = null;
        this.plannedPauseEndpoint = null;
        this.stoppedMachinePosition = null;
        this.boundaryStopping = false;
        this.stoppedAtCommandBoundary = false;
        this.stoppedResetGeneration = null;
        this.stoppedResetFirmware = null;
        this.stopRecoveryFault = null;
        MotionPlan motionPlan = this.plan;
        if (motionPlan != null) {
            this.stoppedPlan = motionPlan;
        }
        this.plan = null;
        this.permit = null;
        this.valid = new Function0() { // from class: com.example.xie.workbench.machine.GrblReadGateway$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(GrblReadGateway.latchStop$lambda$216());
            }
        };
        return z;
    }

    public final boolean abort() {
        boolean z;
        Object m8696constructorimpl;
        Object m8696constructorimpl2;
        synchronized (this.writeLock) {
            z = true;
            if (latchStop() && this.dialect.getSupportsRealtimeControl()) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    GrblReadGateway grblReadGateway = this;
                    writeStopByte((byte) 33, "紧急保持");
                    m8696constructorimpl = Result.m8696constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    m8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
                }
                boolean m8703isSuccessimpl = Result.m8703isSuccessimpl(m8696constructorimpl);
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    GrblReadGateway grblReadGateway2 = this;
                    writeStopByte((byte) 24, "紧急软复位");
                    m8696constructorimpl2 = Result.m8696constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.INSTANCE;
                    m8696constructorimpl2 = Result.m8696constructorimpl(ResultKt.createFailure(th2));
                }
                boolean m8703isSuccessimpl2 = Result.m8703isSuccessimpl(m8696constructorimpl2);
                if (!m8703isSuccessimpl || !m8703isSuccessimpl2) {
                    z = false;
                }
            }
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object freshStopStatus(long r10, kotlin.coroutines.Continuation<? super com.example.xie.workbench.machine.GrblStatus> r12) {
        /*
            r9 = this;
            boolean r0 = r12 instanceof com.example.xie.workbench.machine.GrblReadGateway$freshStopStatus$1
            if (r0 == 0) goto L14
            r0 = r12
            com.example.xie.workbench.machine.GrblReadGateway$freshStopStatus$1 r0 = (com.example.xie.workbench.machine.GrblReadGateway$freshStopStatus$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r12 = r0.label
            int r12 = r12 - r2
            r0.label = r12
            goto L19
        L14:
            com.example.xie.workbench.machine.GrblReadGateway$freshStopStatus$1 r0 = new com.example.xie.workbench.machine.GrblReadGateway$freshStopStatus$1
            r0.<init>(r9, r12)
        L19:
            java.lang.Object r12 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L4f
            if (r2 == r5) goto L43
            if (r2 != r4) goto L3b
            int r9 = r0.I$1
            int r9 = r0.I$0
            long r9 = r0.J$0
            java.lang.Object r9 = r0.L$0
            kotlinx.coroutines.sync.Mutex r9 = (kotlinx.coroutines.sync.Mutex) r9
            kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.lang.Throwable -> L39
            goto L85
        L39:
            r10 = move-exception
            goto L8d
        L3b:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L43:
            int r10 = r0.I$0
            long r7 = r0.J$0
            java.lang.Object r11 = r0.L$0
            kotlinx.coroutines.sync.Mutex r11 = (kotlinx.coroutines.sync.Mutex) r11
            kotlin.ResultKt.throwOnFailure(r12)
            goto L66
        L4f:
            kotlin.ResultKt.throwOnFailure(r12)
            kotlinx.coroutines.sync.Mutex r12 = r9.gate
            r0.L$0 = r12
            r0.J$0 = r10
            r0.I$0 = r3
            r0.label = r5
            java.lang.Object r2 = r12.lock(r6, r0)
            if (r2 != r1) goto L63
            goto L83
        L63:
            r7 = r10
            r11 = r12
            r10 = r3
        L66:
            kotlinx.coroutines.CoroutineDispatcher r12 = kotlinx.coroutines.Dispatchers.getIO()     // Catch: java.lang.Throwable -> L8b
            kotlin.coroutines.CoroutineContext r12 = (kotlin.coroutines.CoroutineContext) r12     // Catch: java.lang.Throwable -> L8b
            com.example.xie.workbench.machine.GrblReadGateway$freshStopStatus$2$1 r2 = new com.example.xie.workbench.machine.GrblReadGateway$freshStopStatus$2$1     // Catch: java.lang.Throwable -> L8b
            r2.<init>(r7, r9, r6)     // Catch: java.lang.Throwable -> L8b
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2     // Catch: java.lang.Throwable -> L8b
            r0.L$0 = r11     // Catch: java.lang.Throwable -> L8b
            r0.J$0 = r7     // Catch: java.lang.Throwable -> L8b
            r0.I$0 = r10     // Catch: java.lang.Throwable -> L8b
            r0.I$1 = r3     // Catch: java.lang.Throwable -> L8b
            r0.label = r4     // Catch: java.lang.Throwable -> L8b
            java.lang.Object r12 = kotlinx.coroutines.BuildersKt.withContext(r12, r2, r0)     // Catch: java.lang.Throwable -> L8b
            if (r12 != r1) goto L84
        L83:
            return r1
        L84:
            r9 = r11
        L85:
            com.example.xie.workbench.machine.GrblStatus r12 = (com.example.xie.workbench.machine.GrblStatus) r12     // Catch: java.lang.Throwable -> L39
            r9.unlock(r6)
            return r12
        L8b:
            r10 = move-exception
            r9 = r11
        L8d:
            r9.unlock(r6)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.GrblReadGateway.freshStopStatus(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x014e, code lost:
    
        r2 = com.example.xie.workbench.machine.GrblReadGateway.Query.MODAL;
        r5 = new com.example.xie.workbench.machine.GrblReadGateway$confirmStoppedInputBoundary$2$response$1(r28, r0, r13);
        r12.L$0 = r6;
        r12.L$1 = r0;
        r10 = r29;
        r12.J$0 = r10;
        r12.J$1 = r13;
        r12.I$0 = r4;
        r12.I$1 = 0;
        r12.label = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x016b, code lost:
    
        r7 = r6;
        r24 = r13;
        r19 = "ms 停止边界核验：收到新模式标记及其应答，仍须重新确认位置与停稳";
        r15 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x018b, code lost:
    
        r2 = exchange$default(r28, r2, r10, null, r5, false, null, "[GC:", null, null, r12, org.opencv.videoio.Videoio.CAP_PROP_XI_SHUTTER_TYPE, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x018f, code lost:
    
        if (r2 != r3) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x0192, code lost:
    
        r0 = r2;
        r4 = r0;
        r6 = r7;
        r2 = r24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:?, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x028d, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x028e, code lost:
    
        r2 = 0;
        r4 = 1;
        r6 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x0293, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x00d7, code lost:
    
        if (r22.longValue() != r19) goto L45;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0095 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0217 A[Catch: all -> 0x0242, TryCatch #4 {all -> 0x0242, blocks: (B:45:0x0206, B:46:0x020b, B:48:0x0217, B:49:0x021e), top: B:44:0x0206 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x029a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0036  */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23, types: [long] */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9, types: [com.example.xie.workbench.machine.MotionPlan] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r6v16, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v2, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object confirmStoppedInputBoundary(long r29, long r31, kotlin.coroutines.Continuation<? super kotlin.Unit> r33) {
        /*
            Method dump skipped, instructions count: 718
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.GrblReadGateway.confirmStoppedInputBoundary(long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean confirmStoppedInputBoundary$lambda$231$current$222(GrblReadGateway grblReadGateway, MotionPlan motionPlan, long j) {
        return grblReadGateway.stopped && grblReadGateway.plan == null && motionPlan != null && grblReadGateway.stoppedPlan == motionPlan && grblReadGateway.getRequiresCommandBoundaryStop() && grblReadGateway.controllerGeneration == j && !grblReadGateway.motionWriteFailed && grblReadGateway.stopRecoveryFault == null;
    }

    public static /* synthetic */ Object stopAfterHold$default(GrblReadGateway grblReadGateway, long j, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 4000;
        }
        return grblReadGateway.stopAfterHold(j, continuation);
    }

    public final Object stopAfterHold(long j, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new GrblReadGateway$stopAfterHold$2(this, j, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean allowsStoppedResetUnlock(MotionPlan parent) {
        Long l;
        return parent != null && this.stopped && this.plan == null && this.stoppedPlan == parent && this.stoppedMachinePosition != null && (l = this.stoppedResetGeneration) != null && l.longValue() + 1 == this.controllerGeneration && this.stopRecoveryFault == null && !StringsKt.isBlank(parent.getPathHash()) && parent.getRecoveryFor() == null && !parent.getSafety().getMode().getLaser();
    }

    /* JADX WARN: Code restructure failed: missing block: B:268:0x0248, code lost:
    
        r0 = r1.stoppedResetFirmware;
     */
    /* JADX WARN: Code restructure failed: missing block: B:269:0x024a, code lost:
    
        if (r0 == null) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:270:0x0285, code lost:
    
        r14 = null;
        r11 = null;
        r1 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:272:0x0287, code lost:
    
        if (r11 == null) goto L255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:275:0x06ff, code lost:
    
        throw new java.lang.IllegalStateException("无法核对停止前的设备信息，请重新连接".toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:278:0x028e, code lost:
    
        if (r11.size() != 1) goto L255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:279:0x0290, code lost:
    
        r18 = com.example.xie.workbench.machine.GrblReadGateway.Query.INFORMATION;
     */
    /* JADX WARN: Code restructure failed: missing block: B:280:0x0294, code lost:
    
        r1 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:283:0x029b, code lost:
    
        r3 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:284:0x02a2, code lost:
    
        r4 = new com.example.xie.workbench.machine.GrblReadGateway$recoverStoppedResetAlarm$2$firmware$1(r1, r33, r9, r5);
        r12.L$0 = r3;
        r12.L$1 = r1;
        r12.L$2 = r7;
        r12.L$3 = r11;
        r12.I$0 = r6;
        r12.I$1 = 0;
        r12.J$0 = r9;
        r12.label = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:285:0x02b5, code lost:
    
        r19 = r6;
        r20 = r7;
        r24 = r11;
        r0 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:286:0x02df, code lost:
    
        r2 = exchange$default(r33, r18, 0, null, r4, false, null, null, null, null, r12, 502, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:287:0x02e3, code lost:
    
        if (r2 != r15) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:288:0x02e7, code lost:
    
        r3 = r9;
        r1 = r1;
        r6 = r19;
        r9 = r20;
        r5 = r3;
        r7 = r24;
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:293:0x06e8, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:294:0x06e9, code lost:
    
        r1 = r33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:295:0x0703, code lost:
    
        r20 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:296:0x06eb, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:297:0x06ec, code lost:
    
        r1 = r33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:298:0x0700, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:300:0x024c, code lost:
    
        r2 = new java.util.ArrayList();
        r0 = r0.iterator();
        r1 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:302:0x025d, code lost:
    
        if (r0.hasNext() == false) goto L358;
     */
    /* JADX WARN: Code restructure failed: missing block: B:303:0x025f, code lost:
    
        r4 = r0.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:304:0x0268, code lost:
    
        r14 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:307:0x026e, code lost:
    
        if (kotlin.text.StringsKt.startsWith$default((java.lang.String) r4, "[VER:", false, 2, (java.lang.Object) null) == false) goto L360;
     */
    /* JADX WARN: Code restructure failed: missing block: B:308:0x0270, code lost:
    
        r2.add(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:310:0x0273, code lost:
    
        r1 = r33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:312:0x027c, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:313:0x0280, code lost:
    
        r1 = r33;
        r11 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:315:0x0276, code lost:
    
        r14 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:316:0x027a, code lost:
    
        r11 = r2;
        r1 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:319:0x027e, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:320:0x027f, code lost:
    
        r14 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:322:0x0702, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x055d A[Catch: all -> 0x0594, TryCatch #29 {all -> 0x0594, blocks: (B:92:0x050e, B:96:0x051b, B:99:0x0525, B:105:0x0549, B:106:0x0551, B:108:0x055d, B:109:0x0564, B:120:0x052c), top: B:91:0x050e }] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x05b8  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x048e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0473  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0441  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x05cd  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x03da A[Catch: all -> 0x06bf, TRY_LEAVE, TryCatch #20 {all -> 0x06bf, blocks: (B:190:0x03c3, B:192:0x03da, B:195:0x06b2, B:196:0x06be), top: B:189:0x03c3 }] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x06b2 A[Catch: all -> 0x06bf, TRY_ENTER, TryCatch #20 {all -> 0x06bf, blocks: (B:190:0x03c3, B:192:0x03da, B:195:0x06b2, B:196:0x06be), top: B:189:0x03c3 }] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x022c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x066a  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0709  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0682  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0505 A[Catch: all -> 0x05a6, TryCatch #2 {all -> 0x05a6, blocks: (B:87:0x04f9, B:89:0x0505, B:90:0x050d, B:110:0x0592, B:118:0x0595, B:119:0x0596), top: B:86:0x04f9 }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002a  */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.example.xie.workbench.machine.GrblReadGateway] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v22, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v36, types: [com.example.xie.workbench.machine.GrblReadGateway] */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v45 */
    /* JADX WARN: Type inference failed for: r1v46 */
    /* JADX WARN: Type inference failed for: r1v47, types: [com.example.xie.workbench.machine.GrblReadGateway] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v50 */
    /* JADX WARN: Type inference failed for: r1v52 */
    /* JADX WARN: Type inference failed for: r1v81 */
    /* JADX WARN: Type inference failed for: r1v82 */
    /* JADX WARN: Type inference failed for: r7v0, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v37 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x066a -> B:15:0x0674). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object recoverStoppedResetAlarm(com.example.xie.workbench.machine.MotionPlan r34, kotlin.jvm.functions.Function0<java.lang.Boolean> r35, kotlin.coroutines.Continuation<? super kotlin.Unit> r36) {
        /*
            Method dump skipped, instructions count: 1878
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.GrblReadGateway.recoverStoppedResetAlarm(com.example.xie.workbench.machine.MotionPlan, kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean recoverStoppedResetAlarm$lambda$254$current$234(Function0<Boolean> function0, GrblReadGateway grblReadGateway, long j, MotionPlan motionPlan) {
        return function0.invoke().booleanValue() && grblReadGateway.controllerGeneration == j && grblReadGateway.allowsStoppedResetUnlock(motionPlan);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object recoverStoppedResetAlarm$lambda$254$stationary$250(com.example.xie.workbench.machine.GrblReadGateway r16, com.example.xie.workbench.machine.MotionPlan r17, kotlin.jvm.functions.Function0<java.lang.Boolean> r18, long r19, boolean r21, kotlin.coroutines.Continuation<? super com.example.xie.workbench.machine.GrblStatus> r22) {
        /*
            Method dump skipped, instructions count: 528
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.GrblReadGateway.recoverStoppedResetAlarm$lambda$254$stationary$250(com.example.xie.workbench.machine.GrblReadGateway, com.example.xie.workbench.machine.MotionPlan, kotlin.jvm.functions.Function0, long, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Unit verifyStoppedPosition(MachineFrame frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        return verifyStoppedMachinePosition(frame.getMachine());
    }

    private final Unit verifyStoppedMachinePosition(List<Double> current) {
        Unit unit;
        synchronized (this.writeLock) {
            if (this.stopRecoveryFault != null) {
                String str = this.stopRecoveryFault;
                Intrinsics.checkNotNull(str);
                throw new IllegalStateException(str.toString());
            }
            List<Double> list = this.stoppedMachinePosition;
            if (list != null) {
                if (list.size() == current.size()) {
                    List<Pair> zip = CollectionsKt.zip(list, current);
                    if (!(zip instanceof Collection) || !zip.isEmpty()) {
                        for (Pair pair : zip) {
                            if (Math.abs(((Number) pair.getFirst()).doubleValue() - ((Number) pair.getSecond()).doubleValue()) <= 0.03d) {
                            }
                        }
                    }
                    unit = Unit.INSTANCE;
                }
                throw new IllegalStateException("停止后机器坐标改变，请重新核对笔位".toString());
            }
            unit = null;
        }
        return unit;
    }

    public final void finishStopInPlace(MotionPlan parent, MachineFrame frame, Function0<Boolean> stillCurrent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(frame, "frame");
        Intrinsics.checkNotNullParameter(stillCurrent, "stillCurrent");
        synchronized (this.writeLock) {
            if (!this.stopped || this.plan != null || this.stoppedPlan != parent || this.stoppedMachinePosition == null || !stillCurrent.invoke().booleanValue()) {
                throw new IllegalStateException("停止任务或连接已失效".toString());
            }
            if (parent.getSafety().getReturnHome() || StringsKt.isBlank(parent.getPathHash())) {
                throw new IllegalStateException("Check failed.");
            }
            List<Pair> zip = CollectionsKt.zip(frame.getOffset(), parent.getFrame().getOffset());
            if (!(zip instanceof Collection) || !zip.isEmpty()) {
                for (Pair pair : zip) {
                    if (Math.abs(((Number) pair.getFirst()).doubleValue() - ((Number) pair.getSecond()).doubleValue()) > 0.01d) {
                        throw new IllegalStateException("停止后工作坐标偏移改变，请重新核对笔位".toString());
                    }
                }
            }
            if (!parent.getSafety().contains(frame.getMachine())) {
                throw new IllegalStateException("停止位置超出任务范围".toString());
            }
            verifyStoppedPosition(frame);
            this.stoppedPlan = null;
            this.stoppedMachinePosition = null;
            this.stopped = false;
            this.paused = false;
            this.resumeDeadline = 0L;
            Unit unit = Unit.INSTANCE;
        }
    }

    private final void validateStopRecovery(MotionPlan candidate, MotionPlan parent, WritePermitVerifier.VerifiedPlan verified) {
        if (!Intrinsics.areEqual(candidate.getRecoveryFor(), parent.getId()) || !Intrinsics.areEqual(candidate.getConnectionKey(), parent.getConnectionKey()) || !Intrinsics.areEqual(candidate.getSafety(), parent.getSafety()) || candidate.getIsTrialWrite() != parent.getIsTrialWrite() || !parent.getSafety().getReturnHome()) {
            throw new IllegalStateException("Check failed.");
        }
        MotionPlan stopRecovery$app = MotionPlan.INSTANCE.stopRecovery$app(parent, candidate.getFrame());
        if (!Intrinsics.areEqual(candidate.getLines(), stopRecovery$app.getLines()) || !Intrinsics.areEqual(candidate.getFinalWork(), stopRecovery$app.getFinalWork())) {
            throw new IllegalStateException("Check failed.");
        }
        if (candidate.getIsTrialWrite()) {
            if (verified != null || !Intrinsics.areEqual(candidate.getSourceTextSha256(), TrialWritePolicy.INSTANCE.getTextSha256())) {
                throw new IllegalStateException("Check failed.");
            }
        } else if (verified == null || !Intrinsics.areEqual(verified.getLines(), candidate.getLines()) || !Intrinsics.areEqual(verified.getBinding().getJobId(), candidate.getId()) || !Intrinsics.areEqual(verified.getBinding().getSource(), candidate.getSource()) || !Intrinsics.areEqual(verified.getProgramSha256(), candidate.getHash()) || Instant.now().compareTo(verified.getExpiresAt()) >= 0) {
            throw new IllegalStateException("Check failed.");
        }
    }

    public final void armStopRecovery(MotionPlan candidate, MotionPlan parent, WritePermitVerifier.VerifiedPlan verified, Function0<Boolean> stillValid) {
        Intrinsics.checkNotNullParameter(candidate, "candidate");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(stillValid, "stillValid");
        synchronized (this.writeLock) {
            if (!this.stopped || this.plan != null || this.stoppedPlan != parent || this.stoppedMachinePosition == null || !stillValid.invoke().booleanValue()) {
                throw new IllegalStateException("Check failed.");
            }
            verifyStoppedPosition(candidate.getFrame());
            validateStopRecovery(candidate, parent, verified);
            this.stopped = false;
            try {
                if (candidate.getIsTrialWrite()) {
                    armTrial(candidate, stillValid);
                } else {
                    Intrinsics.checkNotNull(verified);
                    arm(candidate, verified, stillValid);
                }
                this.armedStopRecoveryId = candidate.getId();
                this.stoppedPlan = null;
                this.stoppedMachinePosition = null;
                Unit unit = Unit.INSTANCE;
            } catch (Exception e) {
                this.stopped = true;
                throw e;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
    
        if (r3.permit == null) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void finish() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.writeLock
            monitor-enter(r0)
            boolean r1 = r3.stopped     // Catch: java.lang.Throwable -> L51
            if (r1 != 0) goto L49
            com.example.xie.workbench.machine.MotionPlan r1 = r3.plan     // Catch: java.lang.Throwable -> L51
            if (r1 == 0) goto L49
            int r2 = r3.nextLine     // Catch: java.lang.Throwable -> L51
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)     // Catch: java.lang.Throwable -> L51
            java.util.List r1 = r1.getLines()     // Catch: java.lang.Throwable -> L51
            int r1 = r1.size()     // Catch: java.lang.Throwable -> L51
            if (r2 != r1) goto L49
            com.example.xie.workbench.machine.MotionPlan r1 = r3.plan     // Catch: java.lang.Throwable -> L51
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)     // Catch: java.lang.Throwable -> L51
            boolean r1 = r1.getIsTrialWrite()     // Catch: java.lang.Throwable -> L51
            if (r1 != 0) goto L34
            com.example.xie.workbench.machine.MotionPlan r1 = r3.plan     // Catch: java.lang.Throwable -> L51
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)     // Catch: java.lang.Throwable -> L51
            boolean r1 = r1.isLocalControl()     // Catch: java.lang.Throwable -> L51
            if (r1 != 0) goto L34
            com.example.xie.workbench.machine.WritePermitVerifier$VerifiedPlan r1 = r3.permit     // Catch: java.lang.Throwable -> L51
            if (r1 == 0) goto L49
        L34:
            r1 = 0
            r3.plan = r1     // Catch: java.lang.Throwable -> L51
            r3.permit = r1     // Catch: java.lang.Throwable -> L51
            com.example.xie.workbench.machine.GrblReadGateway$$ExternalSyntheticLambda5 r1 = new com.example.xie.workbench.machine.GrblReadGateway$$ExternalSyntheticLambda5     // Catch: java.lang.Throwable -> L51
            r1.<init>()     // Catch: java.lang.Throwable -> L51
            r3.valid = r1     // Catch: java.lang.Throwable -> L51
            r1 = 0
            r3.paused = r1     // Catch: java.lang.Throwable -> L51
            r3.holdRequested = r1     // Catch: java.lang.Throwable -> L51
            kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L51
            monitor-exit(r0)
            return
        L49:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L51
            java.lang.String r1 = "Check failed."
            r3.<init>(r1)     // Catch: java.lang.Throwable -> L51
            throw r3     // Catch: java.lang.Throwable -> L51
        L51:
            r3 = move-exception
            monitor-exit(r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.GrblReadGateway.finish():void");
    }

    /* compiled from: GrblProtocol.kt */
    @Metadata(m443d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f¨\u0006\u000f"}, m444d2 = {"Lcom/example/xie/workbench/machine/GrblReadGateway$Companion;", "", "<init>", "()V", "motionCoordinateWords", "Lkotlin/text/Regex;", "getMotionCoordinateWords", "()Lkotlin/text/Regex;", "readOnlyCommands", "", "", "getReadOnlyCommands", "()Ljava/util/Set;", "modalCommands", "getModalCommands", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Regex getMotionCoordinateWords() {
            return GrblReadGateway.motionCoordinateWords;
        }

        public final Set<String> getReadOnlyCommands() {
            return GrblReadGateway.readOnlyCommands;
        }

        public final Set<String> getModalCommands() {
            return GrblReadGateway.modalCommands;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        invalidateInspection();
        this.serial.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0039, code lost:
    
        if (r3.longValue() != r0) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void writeStopByte(byte r8, java.lang.String r9) {
        /*
            r7 = this;
            kotlin.jvm.functions.Function0 r0 = access$getDiagnosticSession$p(r7)
            java.lang.Object r0 = r0.invoke()
            java.lang.Long r0 = (java.lang.Long) r0
            if (r0 == 0) goto L93
            long r0 = r0.longValue()
            java.lang.Object r2 = access$getDiagnosticLock$p(r7)
            monitor-enter(r2)
            kotlin.jvm.functions.Function0 r3 = access$getDiagnosticSession$p(r7)     // Catch: java.lang.Throwable -> L90
            java.lang.Object r3 = r3.invoke()     // Catch: java.lang.Throwable -> L90
            java.lang.Long r3 = (java.lang.Long) r3     // Catch: java.lang.Throwable -> L90
            if (r3 != 0) goto L22
            goto L2a
        L22:
            long r3 = r3.longValue()     // Catch: java.lang.Throwable -> L90
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 == 0) goto L2c
        L2a:
            monitor-exit(r2)
            goto L93
        L2c:
            java.lang.Long r3 = access$getTraceSession$p(r7)     // Catch: java.lang.Throwable -> L90
            if (r3 != 0) goto L33
            goto L3b
        L33:
            long r3 = r3.longValue()     // Catch: java.lang.Throwable -> L90
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 == 0) goto L53
        L3b:
            java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Throwable -> L90
            access$setTraceSession$p(r7, r0)     // Catch: java.lang.Throwable -> L90
            kotlin.collections.ArrayDeque r0 = access$getRecentCommunication$p(r7)     // Catch: java.lang.Throwable -> L90
            r0.clear()     // Catch: java.lang.Throwable -> L90
            java.lang.String r0 = "未发送"
            access$setLastMotionSent$p(r7, r0)     // Catch: java.lang.Throwable -> L90
            r0 = 0
            access$setTracedStatus$p(r7, r0)     // Catch: java.lang.Throwable -> L90
        L53:
            kotlin.collections.ArrayDeque r0 = access$getRecentCommunication$p(r7)     // Catch: java.lang.Throwable -> L90
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L90
            r1 = 64
            if (r0 != r1) goto L66
            kotlin.collections.ArrayDeque r0 = access$getRecentCommunication$p(r7)     // Catch: java.lang.Throwable -> L90
            r0.removeFirst()     // Catch: java.lang.Throwable -> L90
        L66:
            kotlin.collections.ArrayDeque r0 = access$getRecentCommunication$p(r7)     // Catch: java.lang.Throwable -> L90
            long r3 = java.lang.System.nanoTime()     // Catch: java.lang.Throwable -> L90
            r5 = 1000000(0xf4240, double:4.940656E-318)
            long r3 = r3 / r5
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L90
            r1.<init>()     // Catch: java.lang.Throwable -> L90
            java.lang.StringBuilder r1 = r1.append(r3)     // Catch: java.lang.Throwable -> L90
            java.lang.String r3 = "ms "
            java.lang.StringBuilder r1 = r1.append(r3)     // Catch: java.lang.Throwable -> L90
            java.lang.StringBuilder r9 = r1.append(r9)     // Catch: java.lang.Throwable -> L90
            java.lang.String r9 = r9.toString()     // Catch: java.lang.Throwable -> L90
            r0.addLast(r9)     // Catch: java.lang.Throwable -> L90
            kotlin.Unit r9 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L90
            monitor-exit(r2)
            goto L93
        L90:
            r7 = move-exception
            monitor-exit(r2)
            throw r7
        L93:
            r9 = 1
            byte[] r9 = new byte[r9]
            r0 = 0
            r9[r0] = r8
            r8 = 500(0x1f4, float:7.0E-43)
            r7.writeSerial(r9, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.GrblReadGateway.writeStopByte(byte, java.lang.String):void");
    }
}
