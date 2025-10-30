package CC.Encycloped.Abs.Org.Comput.Intrnet;

import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rflect.Clas_Rap;
import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Stat_Notif.*;
import CC.Encycloped.Abs.Org.Syc.TXt.Reg_TXt;
import CC.Util.Reg.Reg_Abs.Registry;

public class Hashtag extends Reg_TXt
{
	public static final Clas_Rap Class=Init_StRt(Hashtag.class
		,Clas_Rap.class
		,Registry.class
		,Reg_TXt.class
	);/*Dep done*/

	public Hashtag(String Nam,String Txt,String Dat){super(Nam,Txt,Dat);}
	public Hashtag(String Nam,String Txt){super(Nam,Txt);}
	public Hashtag(){}

	public static final Registry<Hashtag> Registry=new Registry<>("Hashtag"
		,new Hashtag("","#istandwithyvonne")
		,new Hashtag("","#i2")
	);

	static{Init_Nd(Hashtag.class);}
}