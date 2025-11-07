/*     */ package br.com.aditum.data.v2.enums;
/*     */ 
/*     */ import android.os.Parcel;
/*     */ import android.os.Parcelable;
/*     */ import kotlin.Metadata;
/*     */ import kotlin.jvm.JvmField;
/*     */ import kotlin.jvm.JvmStatic;
/*     */ import kotlin.jvm.internal.DefaultConstructorMarker;
/*     */ import kotlin.jvm.internal.Intrinsics;
/*     */ import kotlin.jvm.internal.SourceDebugExtension;
/*     */ import org.jetbrains.annotations.NotNull;
/*     */ 
/*     */ @Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\000$\n\002\030\002\n\002\020\020\n\002\030\002\n\000\n\002\020\b\n\002\b\006\n\002\020\002\n\000\n\002\030\002\n\002\b3\b\001\030\000 ?2\b\022\004\022\0020\0000\0012\0020\002:\001?B\017\b\002\022\006\020\003\032\0020\004¢\006\002\020\005J\b\020\b\032\0020\004H\026J\006\020\t\032\0020\004J\030\020\n\032\0020\0132\006\020\f\032\0020\r2\006\020\016\032\0020\004H\026R\021\020\003\032\0020\004¢\006\b\n\000\032\004\b\006\020\007j\002\b\017j\002\b\020j\002\b\021j\002\b\022j\002\b\023j\002\b\024j\002\b\025j\002\b\026j\002\b\027j\002\b\030j\002\b\031j\002\b\032j\002\b\033j\002\b\034j\002\b\035j\002\b\036j\002\b\037j\002\b j\002\b!j\002\b\"j\002\b#j\002\b$j\002\b%j\002\b&j\002\b'j\002\b(j\002\b)j\002\b*j\002\b+j\002\b,j\002\b-j\002\b.j\002\b/j\002\b0j\002\b1j\002\b2j\002\b3j\002\b4j\002\b5j\002\b6j\002\b7j\002\b8j\002\b9j\002\b:j\002\b;j\002\b<j\002\b=j\002\b>¨\006@"}, d2 = {"Lbr/com/aditum/data/v2/enums/CardBrand;", "", "Landroid/os/Parcelable;", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "describeContents", "toInt", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Undefined", "Visa", "Mastercard", "Amex", "Elo", "Aura", "Jcb", "Diners", "Discover", "Hipercard", "Maestro", "Enroute", "Ticket", "Sodexo", "Vr", "Alelo", "Setra", "Hiper", "Vero", "Sorocred", "Greencard", "Cabal", "Banescard", "Verdecard", "Valecard", "UnionPay", "Up", "Tricard", "Bigcard", "Ben", "RedeCompras", "SafraPayDigital", "BamexBenefits", "Cdc", "SindCredit", "IdealCard", "NutriCash", "BiqCard", "PersonalCard", "EuCard", "Planvale", "LiberCard", "MaxxCard", "VsCard", "CooperCard", "Megavalecard", "Abrapetite", "QRCodeGeneric", "Companion", "AditumSdkIntegration-2.3.7-App2App.763915_release"})
/*     */ public enum CardBrand
/*     */   implements Parcelable
/*     */ {
/*  17 */   Undefined(0),
/*     */ 
/*     */ 
/*     */   
/*  21 */   Visa(1),
/*     */ 
/*     */ 
/*     */   
/*  25 */   Mastercard(2),
/*     */ 
/*     */ 
/*     */   
/*  29 */   Amex(3),
/*     */ 
/*     */ 
/*     */   
/*  33 */   Elo(4),
/*     */ 
/*     */ 
/*     */   
/*  37 */   Aura(5),
/*     */ 
/*     */ 
/*     */   
/*  41 */   Jcb(6),
/*     */ 
/*     */ 
/*     */   
/*  45 */   Diners(7),
/*     */ 
/*     */ 
/*     */   
/*  49 */   Discover(8),
/*     */ 
/*     */ 
/*     */   
/*  53 */   Hipercard(9),
/*     */ 
/*     */ 
/*     */   
/*  57 */   Maestro(10),
/*     */ 
/*     */ 
/*     */   
/*  61 */   Enroute(11),
/*     */ 
/*     */ 
/*     */   
/*  65 */   Ticket(12),
/*     */ 
/*     */ 
/*     */   
/*  69 */   Sodexo(13),
/*     */ 
/*     */ 
/*     */   
/*  73 */   Vr(14),
/*     */ 
/*     */ 
/*     */   
/*  77 */   Alelo(15),
/*     */ 
/*     */ 
/*     */   
/*  81 */   Setra(16),
/*     */ 
/*     */ 
/*     */   
/*  85 */   Hiper(17),
/*     */ 
/*     */ 
/*     */   
/*  89 */   Vero(18),
/*     */ 
/*     */ 
/*     */   
/*  93 */   Sorocred(19),
/*     */ 
/*     */ 
/*     */   
/*  97 */   Greencard(20),
/*     */ 
/*     */ 
/*     */   
/* 101 */   Cabal(21),
/*     */ 
/*     */ 
/*     */   
/* 105 */   Banescard(22),
/*     */ 
/*     */ 
/*     */   
/* 109 */   Verdecard(23),
/*     */ 
/*     */ 
/*     */   
/* 113 */   Valecard(24),
/*     */ 
/*     */ 
/*     */   
/* 117 */   UnionPay(25),
/*     */ 
/*     */ 
/*     */   
/* 121 */   Up(26),
/*     */ 
/*     */ 
/*     */   
/* 125 */   Tricard(27),
/*     */ 
/*     */ 
/*     */   
/* 129 */   Bigcard(28),
/*     */ 
/*     */ 
/*     */   
/* 133 */   Ben(29),
/*     */ 
/*     */ 
/*     */   
/* 137 */   RedeCompras(30),
/*     */ 
/*     */ 
/*     */   
/* 141 */   SafraPayDigital(31),
/*     */ 
/*     */ 
/*     */   
/* 145 */   BamexBenefits(32),
/*     */ 
/*     */ 
/*     */   
/* 149 */   Cdc(33),
/*     */ 
/*     */ 
/*     */   
/* 153 */   SindCredit(34),
/*     */ 
/*     */ 
/*     */   
/* 157 */   IdealCard(35),
/*     */ 
/*     */ 
/*     */   
/* 161 */   NutriCash(36),
/*     */ 
/*     */ 
/*     */   
/* 165 */   BiqCard(37),
/*     */ 
/*     */ 
/*     */   
/* 169 */   PersonalCard(38),
/*     */ 
/*     */ 
/*     */   
/* 173 */   EuCard(39),
/*     */ 
/*     */ 
/*     */   
/* 177 */   Planvale(40),
/*     */ 
/*     */ 
/*     */   
/* 181 */   LiberCard(41),
/*     */ 
/*     */ 
/*     */   
/* 185 */   MaxxCard(42),
/*     */ 
/*     */ 
/*     */   
/* 189 */   VsCard(43),
/*     */ 
/*     */ 
/*     */   
/* 193 */   CooperCard(44),
/*     */ 
/*     */ 
/*     */   
/* 197 */   Megavalecard(45),
/*     */ 
/*     */ 
/*     */   
/* 201 */   Abrapetite(46),
/*     */ 
/*     */ 
/*     */   
/* 205 */   QRCodeGeneric(47); @NotNull public static final Companion Companion; private final int value; @JvmField @NotNull public static final Parcelable.Creator<CardBrand> CREATOR; CardBrand(int value) { this.value = value; } public final int getValue() { return this.value; } public void writeToParcel(@NotNull Parcel dest, int flags) { Intrinsics.checkNotNullParameter(dest, "dest"); dest.writeInt(ordinal()); } public int describeContents() { return 0; } public final int toInt() { return ordinal(); } static { Companion = new Companion(null);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 233 */     CREATOR = new CardBrand$Companion$CREATOR$1(); } @JvmStatic @NotNull public static final CardBrand fromInt(int value) { return Companion.fromInt(value); } @Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\000\036\n\002\030\002\n\002\020\000\n\002\b\002\n\002\030\002\n\002\030\002\n\002\b\002\n\002\020\b\n\000\b\003\030\0002\0020\001B\007\b\002¢\006\002\020\002J\020\020\006\032\0020\0052\006\020\007\032\0020\bH\007R\026\020\003\032\b\022\004\022\0020\0050\0048\006X\004¢\006\002\n\000¨\006\t"}, d2 = {"Lbr/com/aditum/data/v2/enums/CardBrand$Companion;", "", "()V", "CREATOR", "Landroid/os/Parcelable$Creator;", "Lbr/com/aditum/data/v2/enums/CardBrand;", "fromInt", "value", "", "AditumSdkIntegration-2.3.7-App2App.763915_release"}) @SourceDebugExtension({"SMAP\nCardBrand.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardBrand.kt\nbr/com/aditum/data/v2/enums/CardBrand$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,244:1\n1282#2,2:245\n*S KotlinDebug\n*F\n+ 1 CardBrand.kt\nbr/com/aditum/data/v2/enums/CardBrand$Companion\n*L\n229#1:245,2\n*E\n"}) public static final class Companion {
/*     */     private Companion() {} @JvmStatic @NotNull public final CardBrand fromInt(int value) { // Byte code:
/*     */       //   0: invokestatic values : ()[Lbr/com/aditum/data/v2/enums/CardBrand;
/*     */       //   3: astore_2
/*     */       //   4: iconst_0
/*     */       //   5: istore_3
/*     */       //   6: iconst_0
/*     */       //   7: istore #4
/*     */       //   9: aload_2
/*     */       //   10: arraylength
/*     */       //   11: istore #5
/*     */       //   13: iload #4
/*     */       //   15: iload #5
/*     */       //   17: if_icmpge -> 61
/*     */       //   20: aload_2
/*     */       //   21: iload #4
/*     */       //   23: aaload
/*     */       //   24: astore #6
/*     */       //   26: aload #6
/*     */       //   28: astore #7
/*     */       //   30: iconst_0
/*     */       //   31: istore #8
/*     */       //   33: aload #7
/*     */       //   35: invokevirtual ordinal : ()I
/*     */       //   38: iload_1
/*     */       //   39: if_icmpne -> 46
/*     */       //   42: iconst_1
/*     */       //   43: goto -> 47
/*     */       //   46: iconst_0
/*     */       //   47: ifeq -> 55
/*     */       //   50: aload #6
/*     */       //   52: goto -> 62
/*     */       //   55: iinc #4, 1
/*     */       //   58: goto -> 13
/*     */       //   61: aconst_null
/*     */       //   62: dup
/*     */       //   63: ifnonnull -> 70
/*     */       //   66: pop
/*     */       //   67: getstatic br/com/aditum/data/v2/enums/CardBrand.Undefined : Lbr/com/aditum/data/v2/enums/CardBrand;
/*     */       //   70: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #229	-> 0
/*     */       //   #245	-> 6
/*     */       //   #229	-> 33
/*     */       //   #245	-> 47
/*     */       //   #246	-> 61
/*     */       //   #229	-> 62
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   33	14	8	$i$a$-firstOrNull-CardBrand$Companion$fromInt$1	I
/*     */       //   30	17	7	it	Lbr/com/aditum/data/v2/enums/CardBrand;
/*     */       //   26	29	6	element$iv	Ljava/lang/Object;
/*     */       //   6	56	3	$i$f$firstOrNull	I
/*     */       //   4	58	2	$this$firstOrNull$iv	[Ljava/lang/Object;
/*     */       //   0	71	0	this	Lbr/com/aditum/data/v2/enums/CardBrand$Companion;
/*     */       //   0	71	1	value	I } } @Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\000%\n\000\n\002\030\002\n\002\030\002\n\002\b\002\n\002\030\002\n\000\n\002\020\021\n\000\n\002\020\b\n\002\b\002*\001\000\b\n\030\0002\b\022\004\022\0020\0020\001J\020\020\003\032\0020\0022\006\020\004\032\0020\005H\026J\035\020\006\032\n\022\006\022\004\030\0010\0020\0072\006\020\b\032\0020\tH\026¢\006\002\020\n¨\006\013"}, d2 = {"br/com/aditum/data/v2/enums/CardBrand$Companion$CREATOR$1", "Landroid/os/Parcelable$Creator;", "Lbr/com/aditum/data/v2/enums/CardBrand;", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lbr/com/aditum/data/v2/enums/CardBrand;", "AditumSdkIntegration-2.3.7-App2App.763915_release"}) public static final class CardBrand$Companion$CREATOR$1 implements Parcelable.Creator<CardBrand> {
/* 235 */     @NotNull public CardBrand createFromParcel(@NotNull Parcel parcel) { Intrinsics.checkNotNullParameter(parcel, "parcel"); return CardBrand.values()[parcel.readInt()]; }
/*     */     
/*     */     @NotNull
/*     */     public CardBrand[] newArray(int size) {
/* 239 */       return new CardBrand[size];
/*     */     }
/*     */   }
/*     */ }


/* Location:              /Users/adryanalencar/Downloads/AditumSdkIntegration-2.3.7-App2App.763915-release/classes.jar!/br/com/aditum/data/v2/enums/CardBrand.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */