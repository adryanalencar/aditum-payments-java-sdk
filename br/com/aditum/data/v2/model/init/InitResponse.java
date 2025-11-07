/*    */ package br.com.aditum.data.v2.model.init;
/*    */ 
/*    */ import android.os.Parcel;
/*    */ import br.com.aditum.data.v2.enums.CardBrand;
/*    */ import br.com.aditum.data.v2.model.ErrorMessage;
/*    */ import br.com.aditum.data.v2.model.TerminalInfo;
/*    */ import java.util.List;
/*    */ 
/*    */ @Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\000L\n\002\030\002\n\002\030\002\n\000\n\002\020\013\n\000\n\002\030\002\n\000\n\002\020 \n\002\030\002\n\000\n\002\030\002\n\002\b\025\n\002\020\b\n\002\b\002\n\002\020\000\n\002\b\002\n\002\020\016\n\000\n\002\020\002\n\000\n\002\030\002\n\002\b\002\b\b\030\0002\0020\001B?\022\b\b\002\020\002\032\0020\003\022\n\b\002\020\004\032\004\030\0010\005\022\020\b\002\020\006\032\n\022\004\022\0020\b\030\0010\007\022\020\b\002\020\t\032\n\022\004\022\0020\n\030\0010\007¢\006\002\020\013J\t\020\032\032\0020\003HÆ\003J\013\020\033\032\004\030\0010\005HÆ\003J\021\020\034\032\n\022\004\022\0020\b\030\0010\007HÆ\003J\021\020\035\032\n\022\004\022\0020\n\030\0010\007HÆ\003JC\020\036\032\0020\0002\b\b\002\020\002\032\0020\0032\n\b\002\020\004\032\004\030\0010\0052\020\b\002\020\006\032\n\022\004\022\0020\b\030\0010\0072\020\b\002\020\t\032\n\022\004\022\0020\n\030\0010\007HÆ\001J\t\020\037\032\0020 HÖ\001J\023\020!\032\0020\0032\b\020\"\032\004\030\0010#HÖ\003J\t\020$\032\0020 HÖ\001J\t\020%\032\0020&HÖ\001J\031\020'\032\0020(2\006\020)\032\0020*2\006\020+\032\0020 HÖ\001R\"\020\006\032\n\022\004\022\0020\b\030\0010\007X\016¢\006\016\n\000\032\004\b\f\020\r\"\004\b\016\020\017R\"\020\t\032\n\022\004\022\0020\n\030\0010\007X\016¢\006\016\n\000\032\004\b\020\020\r\"\004\b\021\020\017R\032\020\002\032\0020\003X\016¢\006\016\n\000\032\004\b\022\020\023\"\004\b\024\020\025R\034\020\004\032\004\030\0010\005X\016¢\006\016\n\000\032\004\b\026\020\027\"\004\b\030\020\031¨\006,"}, d2 = {"Lbr/com/aditum/data/v2/model/init/InitResponse;", "Landroid/os/Parcelable;", "initialized", "", "terminalInfo", "Lbr/com/aditum/data/v2/model/TerminalInfo;", "availableBrands", "", "Lbr/com/aditum/data/v2/enums/CardBrand;", "errors", "Lbr/com/aditum/data/v2/model/ErrorMessage;", "(ZLbr/com/aditum/data/v2/model/TerminalInfo;Ljava/util/List;Ljava/util/List;)V", "getAvailableBrands", "()Ljava/util/List;", "setAvailableBrands", "(Ljava/util/List;)V", "getErrors", "setErrors", "getInitialized", "()Z", "setInitialized", "(Z)V", "getTerminalInfo", "()Lbr/com/aditum/data/v2/model/TerminalInfo;", "setTerminalInfo", "(Lbr/com/aditum/data/v2/model/TerminalInfo;)V", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "AditumSdkIntegration-2.3.7-App2App.763915_release"})
/*    */ @Parcelize
/*    */ public final class InitResponse implements Parcelable {
/*    */   private boolean initialized;
/*    */   @Nullable
/*    */   private TerminalInfo terminalInfo;
/*    */   @Nullable
/*    */   private List<? extends CardBrand> availableBrands;
/*    */   @Nullable
/*    */   private List<ErrorMessage> errors;
/*    */   @NotNull
/*    */   public static final Parcelable.Creator<InitResponse> CREATOR = new Creator();
/*    */   
/* 22 */   public InitResponse(boolean initialized, @Nullable TerminalInfo terminalInfo, @Nullable List<? extends CardBrand> availableBrands, @Nullable List<ErrorMessage> errors) { this.initialized = initialized;
/* 23 */     this.terminalInfo = terminalInfo;
/* 24 */     this.availableBrands = availableBrands;
/* 25 */     this.errors = errors; } public final boolean getInitialized() { return this.initialized; } public final void setInitialized(boolean <set-?>) { this.initialized = <set-?>; } @Nullable public final TerminalInfo getTerminalInfo() { return this.terminalInfo; } @Nullable public final List<ErrorMessage> getErrors() { return this.errors; } public final void setTerminalInfo(@Nullable TerminalInfo <set-?>) { this.terminalInfo = <set-?>; } @Nullable public final List<CardBrand> getAvailableBrands() { return (List)this.availableBrands; } public final void setAvailableBrands(@Nullable List<? extends CardBrand> <set-?>) { this.availableBrands = <set-?>; } public final void setErrors(@Nullable List<ErrorMessage> <set-?>) { this.errors = <set-?>; }
/*    */ 
/*    */   
/*    */   public final boolean component1() {
/*    */     return this.initialized;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public final TerminalInfo component2() {
/*    */     return this.terminalInfo;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public final List<CardBrand> component3() {
/*    */     return (List)this.availableBrands;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public final List<ErrorMessage> component4() {
/*    */     return this.errors;
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public final InitResponse copy(boolean initialized, @Nullable TerminalInfo terminalInfo, @Nullable List<? extends CardBrand> availableBrands, @Nullable List<ErrorMessage> errors) {
/*    */     return new InitResponse(initialized, terminalInfo, availableBrands, errors);
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public String toString() {
/*    */     return "InitResponse(initialized=" + this.initialized + ", terminalInfo=" + this.terminalInfo + ", availableBrands=" + this.availableBrands + ", errors=" + this.errors + ")";
/*    */   }
/*    */   
/*    */   public int hashCode() {
/*    */     if (this.initialized);
/*    */     result = 1;
/*    */     result = result * 31 + ((this.terminalInfo == null) ? 0 : this.terminalInfo.hashCode());
/*    */     result = result * 31 + ((this.availableBrands == null) ? 0 : this.availableBrands.hashCode());
/*    */     return result * 31 + ((this.errors == null) ? 0 : this.errors.hashCode());
/*    */   }
/*    */   
/*    */   public boolean equals(@Nullable Object other) {
/*    */     if (this == other)
/*    */       return true; 
/*    */     if (!(other instanceof InitResponse))
/*    */       return false; 
/*    */     InitResponse initResponse = (InitResponse)other;
/*    */     return (this.initialized != initResponse.initialized) ? false : (!Intrinsics.areEqual(this.terminalInfo, initResponse.terminalInfo) ? false : (!Intrinsics.areEqual(this.availableBrands, initResponse.availableBrands) ? false : (!!Intrinsics.areEqual(this.errors, initResponse.errors))));
/*    */   }
/*    */   
/*    */   public int describeContents() {
/*    */     return 0;
/*    */   }
/*    */   
/*    */   public void writeToParcel(@NotNull Parcel out, int flags) {
/*    */     Intrinsics.checkNotNullParameter(out, "out");
/*    */     out.writeInt(this.initialized ? 1 : 0);
/*    */     TerminalInfo terminalInfo = this.terminalInfo;
/*    */     if (terminalInfo == null) {
/*    */       out.writeInt(0);
/*    */     } else {
/*    */       out.writeInt(1);
/*    */       terminalInfo.writeToParcel(out, flags);
/*    */     } 
/*    */     List<? extends CardBrand> list1 = this.availableBrands;
/*    */     if (list1 == null) {
/*    */       out.writeInt(0);
/*    */     } else {
/*    */       out.writeInt(1);
/*    */       out.writeInt(list1.size());
/*    */       Iterator<? extends CardBrand> iterator = list1.iterator();
/*    */       while (iterator.hasNext())
/*    */         ((CardBrand)iterator.next()).writeToParcel(out, flags); 
/*    */     } 
/*    */     List<ErrorMessage> list = this.errors;
/*    */     if (list == null) {
/*    */       out.writeInt(0);
/*    */     } else {
/*    */       out.writeInt(1);
/*    */       out.writeInt(list.size());
/*    */       Iterator<ErrorMessage> iterator = list.iterator();
/*    */       while (iterator.hasNext())
/*    */         ((ErrorMessage)iterator.next()).writeToParcel(out, flags); 
/*    */     } 
/*    */   }
/*    */   
/*    */   public InitResponse() {
/*    */     this(false, null, null, null, 15, null);
/*    */   }
/*    */   
/*    */   @Metadata(mv = {1, 8, 0}, k = 3, xi = 48)
/*    */   public static final class Creator implements Parcelable.Creator<InitResponse> {
/*    */     @NotNull
/*    */     public final InitResponse[] newArray(int size) {
/*    */       return new InitResponse[size];
/*    */     }
/*    */     
/*    */     @NotNull
/*    */     public final InitResponse createFromParcel(@NotNull Parcel parcel) {
/*    */       Intrinsics.checkNotNullParameter(parcel, "parcel");
/*    */       int i = parcel.readInt();
/*    */       ArrayList<Object> arrayList1 = new ArrayList(i);
/*    */       int j = 0;
/*    */       TerminalInfo terminalInfo1 = (parcel.readInt() == 0) ? null : (TerminalInfo)TerminalInfo.CREATOR.createFromParcel(parcel);
/*    */       boolean bool1 = (parcel.readInt() != 0) ? true : false;
/*    */       while (j != i) {
/*    */         arrayList1.add(CardBrand.CREATOR.createFromParcel(parcel));
/*    */         j++;
/*    */       } 
/*    */       i = parcel.readInt();
/*    */       arrayList1 = new ArrayList(i);
/*    */       j = 0;
/*    */       ArrayList<Object> arrayList2 = (parcel.readInt() == 0) ? null : arrayList1;
/*    */       terminalInfo1 = terminalInfo1;
/*    */       bool1 = bool1;
/*    */       while (j != i) {
/*    */         arrayList1.add(ErrorMessage.CREATOR.createFromParcel(parcel));
/*    */         j++;
/*    */       } 
/*    */       ArrayList<Object> arrayList3 = (parcel.readInt() == 0) ? null : arrayList1;
/*    */       ArrayList<Object> arrayList4 = arrayList2;
/*    */       TerminalInfo terminalInfo2 = terminalInfo1;
/*    */       boolean bool2 = bool1;
/*    */       return new InitResponse(bool2, terminalInfo2, arrayList4, arrayList3);
/*    */     }
/*    */   }
/*    */ }


/* Location:              /Users/adryanalencar/Downloads/AditumSdkIntegration-2.3.7-App2App.763915-release/classes.jar!/br/com/aditum/data/v2/model/init/InitResponse.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */