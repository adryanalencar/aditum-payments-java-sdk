/*    */ package br.com.aditum.data.v2.model.payment;
/*    */ 
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ @Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\000L\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\000\n\002\020\016\n\000\n\002\030\002\n\002\b\002\n\002\020 \n\002\030\002\n\002\b\032\n\002\020\b\n\000\n\002\020\013\n\000\n\002\020\000\n\002\b\003\n\002\020\002\n\000\n\002\030\002\n\002\b\002\b\b\030\0002\0020\001BG\022\n\b\002\020\002\032\004\030\0010\003\022\n\b\002\020\004\032\004\030\0010\005\022\n\b\002\020\006\032\004\030\0010\007\022\n\b\002\020\b\032\004\030\0010\005\022\020\b\002\020\t\032\n\022\004\022\0020\013\030\0010\n¢\006\002\020\fJ\013\020\037\032\004\030\0010\003HÆ\003J\013\020 \032\004\030\0010\005HÆ\003J\013\020!\032\004\030\0010\007HÆ\003J\013\020\"\032\004\030\0010\005HÆ\003J\021\020#\032\n\022\004\022\0020\013\030\0010\nHÆ\003JK\020$\032\0020\0002\n\b\002\020\002\032\004\030\0010\0032\n\b\002\020\004\032\004\030\0010\0052\n\b\002\020\006\032\004\030\0010\0072\n\b\002\020\b\032\004\030\0010\0052\020\b\002\020\t\032\n\022\004\022\0020\013\030\0010\nHÆ\001J\t\020%\032\0020&HÖ\001J\023\020'\032\0020(2\b\020)\032\004\030\0010*HÖ\003J\t\020+\032\0020&HÖ\001J\t\020,\032\0020\005HÖ\001J\031\020-\032\0020.2\006\020/\032\002002\006\0201\032\0020&HÖ\001R\034\020\002\032\004\030\0010\003X\016¢\006\016\n\000\032\004\b\r\020\016\"\004\b\017\020\020R\034\020\004\032\004\030\0010\005X\016¢\006\016\n\000\032\004\b\021\020\022\"\004\b\023\020\024R\034\020\006\032\004\030\0010\007X\016¢\006\016\n\000\032\004\b\025\020\026\"\004\b\027\020\030R\"\020\t\032\n\022\004\022\0020\013\030\0010\nX\016¢\006\016\n\000\032\004\b\031\020\032\"\004\b\033\020\034R\034\020\b\032\004\030\0010\005X\016¢\006\016\n\000\032\004\b\035\020\022\"\004\b\036\020\024¨\0062"}, d2 = {"Lbr/com/aditum/data/v2/model/payment/PaymentScheme;", "Landroid/os/Parcelable;", "acquirer", "Lbr/com/aditum/data/v2/enums/Acquirer;", "name", "", "paymentType", "Lbr/com/aditum/data/v2/enums/PaymentType;", "scheme", "paymentTypeRestriction", "", "Lbr/com/aditum/data/v2/model/payment/PaymentTypeRestriction;", "(Lbr/com/aditum/data/v2/enums/Acquirer;Ljava/lang/String;Lbr/com/aditum/data/v2/enums/PaymentType;Ljava/lang/String;Ljava/util/List;)V", "getAcquirer", "()Lbr/com/aditum/data/v2/enums/Acquirer;", "setAcquirer", "(Lbr/com/aditum/data/v2/enums/Acquirer;)V", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "getPaymentType", "()Lbr/com/aditum/data/v2/enums/PaymentType;", "setPaymentType", "(Lbr/com/aditum/data/v2/enums/PaymentType;)V", "getPaymentTypeRestriction", "()Ljava/util/List;", "setPaymentTypeRestriction", "(Ljava/util/List;)V", "getScheme", "setScheme", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "AditumSdkIntegration-2.3.7-App2App.763915_release"})
/*    */ @Parcelize
/*    */ public final class PaymentScheme implements Parcelable {
/*    */   @Nullable
/*    */   private Acquirer acquirer;
/*    */   @Nullable
/*    */   private String name;
/*    */   @Nullable
/*    */   private PaymentType paymentType;
/*    */   @Nullable
/*    */   private String scheme;
/*    */   @Nullable
/*    */   private List<PaymentTypeRestriction> paymentTypeRestriction;
/*    */   @NotNull
/*    */   public static final Parcelable.Creator<PaymentScheme> CREATOR = new Creator();
/*    */   
/* 21 */   public PaymentScheme(@Nullable Acquirer acquirer, @Nullable String name, @Nullable PaymentType paymentType, @Nullable String scheme, @Nullable List<PaymentTypeRestriction> paymentTypeRestriction) { this.acquirer = acquirer;
/* 22 */     this.name = name;
/* 23 */     this.paymentType = paymentType;
/* 24 */     this.scheme = scheme;
/* 25 */     this.paymentTypeRestriction = paymentTypeRestriction; } @Nullable public final Acquirer getAcquirer() { return this.acquirer; } public final void setAcquirer(@Nullable Acquirer <set-?>) { this.acquirer = <set-?>; } @Nullable public final String getName() { return this.name; } public final void setName(@Nullable String <set-?>) { this.name = <set-?>; } @Nullable public final List<PaymentTypeRestriction> getPaymentTypeRestriction() { return this.paymentTypeRestriction; } @Nullable public final PaymentType getPaymentType() { return this.paymentType; } public final void setPaymentType(@Nullable PaymentType <set-?>) { this.paymentType = <set-?>; } @Nullable public final String getScheme() { return this.scheme; } public final void setScheme(@Nullable String <set-?>) { this.scheme = <set-?>; } public final void setPaymentTypeRestriction(@Nullable List<PaymentTypeRestriction> <set-?>) { this.paymentTypeRestriction = <set-?>; }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public final Acquirer component1() {
/*    */     return this.acquirer;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public final String component2() {
/*    */     return this.name;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public final PaymentType component3() {
/*    */     return this.paymentType;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public final String component4() {
/*    */     return this.scheme;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public final List<PaymentTypeRestriction> component5() {
/*    */     return this.paymentTypeRestriction;
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public final PaymentScheme copy(@Nullable Acquirer acquirer, @Nullable String name, @Nullable PaymentType paymentType, @Nullable String scheme, @Nullable List<PaymentTypeRestriction> paymentTypeRestriction) {
/*    */     return new PaymentScheme(acquirer, name, paymentType, scheme, paymentTypeRestriction);
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public String toString() {
/*    */     return "PaymentScheme(acquirer=" + this.acquirer + ", name=" + this.name + ", paymentType=" + this.paymentType + ", scheme=" + this.scheme + ", paymentTypeRestriction=" + this.paymentTypeRestriction + ")";
/*    */   }
/*    */   
/*    */   public int hashCode() {
/*    */     result = (this.acquirer == null) ? 0 : this.acquirer.hashCode();
/*    */     result = result * 31 + ((this.name == null) ? 0 : this.name.hashCode());
/*    */     result = result * 31 + ((this.paymentType == null) ? 0 : this.paymentType.hashCode());
/*    */     result = result * 31 + ((this.scheme == null) ? 0 : this.scheme.hashCode());
/*    */     return result * 31 + ((this.paymentTypeRestriction == null) ? 0 : this.paymentTypeRestriction.hashCode());
/*    */   }
/*    */   
/*    */   public boolean equals(@Nullable Object other) {
/*    */     if (this == other)
/*    */       return true; 
/*    */     if (!(other instanceof PaymentScheme))
/*    */       return false; 
/*    */     PaymentScheme paymentScheme = (PaymentScheme)other;
/*    */     return (this.acquirer != paymentScheme.acquirer) ? false : (!Intrinsics.areEqual(this.name, paymentScheme.name) ? false : ((this.paymentType != paymentScheme.paymentType) ? false : (!Intrinsics.areEqual(this.scheme, paymentScheme.scheme) ? false : (!!Intrinsics.areEqual(this.paymentTypeRestriction, paymentScheme.paymentTypeRestriction)))));
/*    */   }
/*    */   
/*    */   public int describeContents() {
/*    */     return 0;
/*    */   }
/*    */   
/*    */   public void writeToParcel(@NotNull Parcel out, int flags) {
/*    */     Intrinsics.checkNotNullParameter(out, "out");
/*    */     Acquirer acquirer = this.acquirer;
/*    */     if (acquirer == null) {
/*    */       out.writeInt(0);
/*    */     } else {
/*    */       out.writeInt(1);
/*    */       acquirer.writeToParcel(out, flags);
/*    */     } 
/*    */     out.writeString(this.name);
/*    */     PaymentType paymentType = this.paymentType;
/*    */     if (paymentType == null) {
/*    */       out.writeInt(0);
/*    */     } else {
/*    */       out.writeInt(1);
/*    */       paymentType.writeToParcel(out, flags);
/*    */     } 
/*    */     out.writeString(this.scheme);
/*    */     List<PaymentTypeRestriction> list = this.paymentTypeRestriction;
/*    */     if (list == null) {
/*    */       out.writeInt(0);
/*    */     } else {
/*    */       out.writeInt(1);
/*    */       out.writeInt(list.size());
/*    */       Iterator<PaymentTypeRestriction> iterator = list.iterator();
/*    */       while (iterator.hasNext())
/*    */         ((PaymentTypeRestriction)iterator.next()).writeToParcel(out, flags); 
/*    */     } 
/*    */   }
/*    */   
/*    */   public PaymentScheme() {
/*    */     this(null, null, null, null, null, 31, null);
/*    */   }
/*    */   
/*    */   @Metadata(mv = {1, 8, 0}, k = 3, xi = 48)
/*    */   public static final class Creator implements Parcelable.Creator<PaymentScheme> {
/*    */     @NotNull
/*    */     public final PaymentScheme[] newArray(int size) {
/*    */       return new PaymentScheme[size];
/*    */     }
/*    */     
/*    */     @NotNull
/*    */     public final PaymentScheme createFromParcel(@NotNull Parcel parcel) {
/*    */       Intrinsics.checkNotNullParameter(parcel, "parcel");
/*    */       int i = parcel.readInt();
/*    */       ArrayList<Object> arrayList1 = new ArrayList(i);
/*    */       int j = 0;
/*    */       String str2 = parcel.readString();
/*    */       PaymentType paymentType1 = (parcel.readInt() == 0) ? null : (PaymentType)PaymentType.CREATOR.createFromParcel(parcel);
/*    */       String str1 = parcel.readString();
/*    */       Acquirer acquirer1 = (parcel.readInt() == 0) ? null : (Acquirer)Acquirer.CREATOR.createFromParcel(parcel);
/*    */       while (j != i) {
/*    */         arrayList1.add(PaymentTypeRestriction.CREATOR.createFromParcel(parcel));
/*    */         j++;
/*    */       } 
/*    */       ArrayList<Object> arrayList2 = (parcel.readInt() == 0) ? null : arrayList1;
/*    */       String str3 = str2;
/*    */       PaymentType paymentType2 = paymentType1;
/*    */       String str4 = str1;
/*    */       Acquirer acquirer2 = acquirer1;
/*    */       return new PaymentScheme(acquirer2, str4, paymentType2, str3, arrayList2);
/*    */     }
/*    */   }
/*    */ }


/* Location:              /Users/adryanalencar/Downloads/AditumSdkIntegration-2.3.7-App2App.763915-release/classes.jar!/br/com/aditum/data/v2/model/payment/PaymentScheme.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */