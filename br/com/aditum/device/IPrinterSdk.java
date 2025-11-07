/*     */ package br.com.aditum.device;
/*     */ 
/*     */ import android.graphics.Bitmap;
/*     */ import android.os.Binder;
/*     */ import android.os.IBinder;
/*     */ import android.os.IInterface;
/*     */ import android.os.Parcel;
/*     */ import android.os.RemoteException;
/*     */ import br.com.aditum.device.callbacks.IPrintStatusCallback;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public interface IPrinterSdk
/*     */   extends IInterface
/*     */ {
/*     */   void print(Bitmap paramBitmap, IPrintStatusCallback paramIPrintStatusCallback) throws RemoteException;
/*     */   
/*     */   public static class Default
/*     */     implements IPrinterSdk
/*     */   {
/*     */     public void print(Bitmap bitmap, IPrintStatusCallback finished) throws RemoteException {}
/*     */     
/*     */     public IBinder asBinder() {
/*  26 */       return null;
/*     */     }
/*     */   }
/*     */   
/*     */   public static abstract class Stub
/*     */     extends Binder implements IPrinterSdk {
/*     */     private static final String DESCRIPTOR = "br.com.aditum.device.IPrinterSdk";
/*     */     static final int TRANSACTION_print = 1;
/*     */     
/*     */     public Stub() {
/*  36 */       attachInterface(this, "br.com.aditum.device.IPrinterSdk");
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public static IPrinterSdk asInterface(IBinder obj) {
/*  44 */       if (obj == null) {
/*  45 */         return null;
/*     */       }
/*  47 */       IInterface iin = obj.queryLocalInterface("br.com.aditum.device.IPrinterSdk");
/*  48 */       if (iin != null && iin instanceof IPrinterSdk) {
/*  49 */         return (IPrinterSdk)iin;
/*     */       }
/*  51 */       return new Proxy(obj);
/*     */     }
/*     */     
/*     */     public IBinder asBinder() {
/*  55 */       return (IBinder)this;
/*     */     } public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
/*     */       Bitmap _arg0;
/*     */       IPrintStatusCallback _arg1;
/*  59 */       String descriptor = "br.com.aditum.device.IPrinterSdk";
/*  60 */       switch (code) {
/*     */ 
/*     */         
/*     */         case 1598968902:
/*  64 */           reply.writeString(descriptor);
/*  65 */           return true;
/*     */ 
/*     */         
/*     */         case 1:
/*  69 */           data.enforceInterface(descriptor);
/*     */           
/*  71 */           if (0 != data.readInt()) {
/*  72 */             _arg0 = (Bitmap)Bitmap.CREATOR.createFromParcel(data);
/*     */           } else {
/*     */             
/*  75 */             _arg0 = null;
/*     */           } 
/*     */           
/*  78 */           _arg1 = IPrintStatusCallback.Stub.asInterface(data.readStrongBinder());
/*  79 */           print(_arg0, _arg1);
/*  80 */           reply.writeNoException();
/*  81 */           return true;
/*     */       } 
/*     */ 
/*     */       
/*  85 */       return super.onTransact(code, data, reply, flags);
/*     */     }
/*     */     
/*     */     private static class Proxy
/*     */       implements IPrinterSdk {
/*     */       private IBinder mRemote;
/*     */       public static IPrinterSdk sDefaultImpl;
/*     */       
/*     */       Proxy(IBinder remote) {
/*  94 */         this.mRemote = remote;
/*     */       }
/*     */       
/*     */       public IBinder asBinder() {
/*  98 */         return this.mRemote;
/*     */       }
/*     */       
/*     */       public String getInterfaceDescriptor() {
/* 102 */         return "br.com.aditum.device.IPrinterSdk";
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       public void print(Bitmap bitmap, IPrintStatusCallback finished) throws RemoteException {
/* 112 */         Parcel _data = Parcel.obtain();
/* 113 */         Parcel _reply = Parcel.obtain();
/*     */         try {
/* 115 */           _data.writeInterfaceToken("br.com.aditum.device.IPrinterSdk");
/* 116 */           if (bitmap != null) {
/* 117 */             _data.writeInt(1);
/* 118 */             bitmap.writeToParcel(_data, 0);
/*     */           } else {
/*     */             
/* 121 */             _data.writeInt(0);
/*     */           } 
/* 123 */           _data.writeStrongBinder((finished != null) ? finished.asBinder() : null);
/* 124 */           boolean _status = this.mRemote.transact(1, _data, _reply, 0);
/* 125 */           if (!_status && IPrinterSdk.Stub.getDefaultImpl() != null) {
/* 126 */             IPrinterSdk.Stub.getDefaultImpl().print(bitmap, finished);
/*     */             return;
/*     */           } 
/* 129 */           _reply.readException();
/*     */         } finally {
/*     */           
/* 132 */           _reply.recycle();
/* 133 */           _data.recycle();
/*     */         } 
/*     */       }
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public static boolean setDefaultImpl(IPrinterSdk impl) {
/* 143 */       if (Proxy.sDefaultImpl != null) {
/* 144 */         throw new IllegalStateException("setDefaultImpl() called twice");
/*     */       }
/* 146 */       if (impl != null) {
/* 147 */         Proxy.sDefaultImpl = impl;
/* 148 */         return true;
/*     */       } 
/* 150 */       return false;
/*     */     }
/*     */     public static IPrinterSdk getDefaultImpl() {
/* 153 */       return Proxy.sDefaultImpl;
/*     */     }
/*     */   }
/*     */   
/*     */   private static class Proxy implements IPrinterSdk {
/*     */     private IBinder mRemote;
/*     */     public static IPrinterSdk sDefaultImpl;
/*     */     
/*     */     Proxy(IBinder remote) {
/*     */       this.mRemote = remote;
/*     */     }
/*     */     
/*     */     public IBinder asBinder() {
/*     */       return this.mRemote;
/*     */     }
/*     */     
/*     */     public String getInterfaceDescriptor() {
/*     */       return "br.com.aditum.device.IPrinterSdk";
/*     */     }
/*     */     
/*     */     public void print(Bitmap bitmap, IPrintStatusCallback finished) throws RemoteException {
/*     */       Parcel _data = Parcel.obtain();
/*     */       Parcel _reply = Parcel.obtain();
/*     */       try {
/*     */         _data.writeInterfaceToken("br.com.aditum.device.IPrinterSdk");
/*     */         if (bitmap != null) {
/*     */           _data.writeInt(1);
/*     */           bitmap.writeToParcel(_data, 0);
/*     */         } else {
/*     */           _data.writeInt(0);
/*     */         } 
/*     */         _data.writeStrongBinder((finished != null) ? finished.asBinder() : null);
/*     */         boolean _status = this.mRemote.transact(1, _data, _reply, 0);
/*     */         if (!_status && IPrinterSdk.Stub.getDefaultImpl() != null) {
/*     */           IPrinterSdk.Stub.getDefaultImpl().print(bitmap, finished);
/*     */           return;
/*     */         } 
/*     */         _reply.readException();
/*     */       } finally {
/*     */         _reply.recycle();
/*     */         _data.recycle();
/*     */       } 
/*     */     }
/*     */   }
/*     */ }


/* Location:              /Users/adryanalencar/Downloads/AditumSdkIntegration-2.3.7-App2App.763915-release/classes.jar!/br/com/aditum/device/IPrinterSdk.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */