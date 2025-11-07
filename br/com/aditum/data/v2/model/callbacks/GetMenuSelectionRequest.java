/*    */ package br.com.aditum.data.v2.model.callbacks;
/*    */ 
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ @Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\000:\n\002\030\002\n\002\030\002\n\000\n\002\020\016\n\000\n\002\020 \n\000\n\002\020\b\n\002\b\025\n\002\020\013\n\000\n\002\020\000\n\002\b\003\n\002\020\002\n\000\n\002\030\002\n\002\b\002\b\b\030\0002\0020\001B/\022\n\b\002\020\002\032\004\030\0010\003\022\020\b\002\020\004\032\n\022\004\022\0020\003\030\0010\005\022\n\b\002\020\006\032\004\030\0010\007¢\006\002\020\bJ\013\020\026\032\004\030\0010\003HÆ\003J\021\020\027\032\n\022\004\022\0020\003\030\0010\005HÆ\003J\020\020\030\032\004\030\0010\007HÆ\003¢\006\002\020\016J8\020\031\032\0020\0002\n\b\002\020\002\032\004\030\0010\0032\020\b\002\020\004\032\n\022\004\022\0020\003\030\0010\0052\n\b\002\020\006\032\004\030\0010\007HÆ\001¢\006\002\020\032J\t\020\033\032\0020\007HÖ\001J\023\020\034\032\0020\0352\b\020\036\032\004\030\0010\037HÖ\003J\t\020 \032\0020\007HÖ\001J\t\020!\032\0020\003HÖ\001J\031\020\"\032\0020#2\006\020$\032\0020%2\006\020&\032\0020\007HÖ\001R\"\020\004\032\n\022\004\022\0020\003\030\0010\005X\016¢\006\016\n\000\032\004\b\t\020\n\"\004\b\013\020\fR\036\020\006\032\004\030\0010\007X\016¢\006\020\n\002\020\021\032\004\b\r\020\016\"\004\b\017\020\020R\034\020\002\032\004\030\0010\003X\016¢\006\016\n\000\032\004\b\022\020\023\"\004\b\024\020\025¨\006'"}, d2 = {"Lbr/com/aditum/data/v2/model/callbacks/GetMenuSelectionRequest;", "Landroid/os/Parcelable;", "title", "", "optionList", "", "timeout", "", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;)V", "getOptionList", "()Ljava/util/List;", "setOptionList", "(Ljava/util/List;)V", "getTimeout", "()Ljava/lang/Integer;", "setTimeout", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;)Lbr/com/aditum/data/v2/model/callbacks/GetMenuSelectionRequest;", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "AditumSdkIntegration-2.3.7-App2App.763915_release"})
/*    */ @Parcelize
/*    */ public final class GetMenuSelectionRequest implements Parcelable {
/*    */   @Nullable
/*    */   private String title;
/*    */   @Nullable
/*    */   private List<String> optionList;
/*    */   @Nullable
/*    */   private Integer timeout;
/*    */   @NotNull
/*    */   public static final Parcelable.Creator<GetMenuSelectionRequest> CREATOR = new Creator();
/*    */   
/* 17 */   public GetMenuSelectionRequest(@Nullable String title, @Nullable List<String> optionList, @Nullable Integer timeout) { this.title = title;
/* 18 */     this.optionList = optionList;
/* 19 */     this.timeout = timeout; } @Nullable public final String getTitle() { return this.title; } public final void setTitle(@Nullable String <set-?>) { this.title = <set-?>; } @Nullable public final Integer getTimeout() { return this.timeout; } @Nullable public final List<String> getOptionList() { return this.optionList; } public final void setOptionList(@Nullable List<String> <set-?>) { this.optionList = <set-?>; } public final void setTimeout(@Nullable Integer <set-?>) { this.timeout = <set-?>; }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public final String component1() {
/*    */     return this.title;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public final List<String> component2() {
/*    */     return this.optionList;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public final Integer component3() {
/*    */     return this.timeout;
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public final GetMenuSelectionRequest copy(@Nullable String title, @Nullable List<String> optionList, @Nullable Integer timeout) {
/*    */     return new GetMenuSelectionRequest(title, optionList, timeout);
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public String toString() {
/*    */     return "GetMenuSelectionRequest(title=" + this.title + ", optionList=" + this.optionList + ", timeout=" + this.timeout + ")";
/*    */   }
/*    */   
/*    */   public int hashCode() {
/*    */     result = (this.title == null) ? 0 : this.title.hashCode();
/*    */     result = result * 31 + ((this.optionList == null) ? 0 : this.optionList.hashCode());
/*    */     return result * 31 + ((this.timeout == null) ? 0 : this.timeout.hashCode());
/*    */   }
/*    */   
/*    */   public boolean equals(@Nullable Object other) {
/*    */     if (this == other)
/*    */       return true; 
/*    */     if (!(other instanceof GetMenuSelectionRequest))
/*    */       return false; 
/*    */     GetMenuSelectionRequest getMenuSelectionRequest = (GetMenuSelectionRequest)other;
/*    */     return !Intrinsics.areEqual(this.title, getMenuSelectionRequest.title) ? false : (!Intrinsics.areEqual(this.optionList, getMenuSelectionRequest.optionList) ? false : (!!Intrinsics.areEqual(this.timeout, getMenuSelectionRequest.timeout)));
/*    */   }
/*    */   
/*    */   public int describeContents() {
/*    */     return 0;
/*    */   }
/*    */   
/*    */   public void writeToParcel(@NotNull Parcel out, int flags) {
/*    */     Intrinsics.checkNotNullParameter(out, "out");
/*    */     out.writeString(this.title);
/*    */     out.writeStringList(this.optionList);
/*    */     Integer integer = this.timeout;
/*    */     if (integer == null) {
/*    */       out.writeInt(0);
/*    */     } else {
/*    */       out.writeInt(1);
/*    */       out.writeInt(integer.intValue());
/*    */     } 
/*    */   }
/*    */   
/*    */   public GetMenuSelectionRequest() {
/*    */     this(null, null, null, 7, null);
/*    */   }
/*    */   
/*    */   @Metadata(mv = {1, 8, 0}, k = 3, xi = 48)
/*    */   public static final class Creator implements Parcelable.Creator<GetMenuSelectionRequest> {
/*    */     @NotNull
/*    */     public final GetMenuSelectionRequest[] newArray(int size) {
/*    */       return new GetMenuSelectionRequest[size];
/*    */     }
/*    */     
/*    */     @NotNull
/*    */     public final GetMenuSelectionRequest createFromParcel(@NotNull Parcel parcel) {
/*    */       Intrinsics.checkNotNullParameter(parcel, "parcel");
/*    */       return new GetMenuSelectionRequest(parcel.readString(), parcel.createStringArrayList(), (parcel.readInt() == 0) ? null : Integer.valueOf(parcel.readInt()));
/*    */     }
/*    */   }
/*    */ }


/* Location:              /Users/adryanalencar/Downloads/AditumSdkIntegration-2.3.7-App2App.763915-release/classes.jar!/br/com/aditum/data/v2/model/callbacks/GetMenuSelectionRequest.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */