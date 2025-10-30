package CC.Encycloped.Abs.Org.Comput.Intrnet;

import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rflect.Clas_Rap;
import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Stat_Notif.*;
import CC.Util.Reg.Reg_Nam_Abs.Reg_Nam;
import CC.Util.Reg.Reg_Abs.Registry;

public class Scheme extends Reg_Nam
{
	public static final Clas_Rap Class=Init_StRt(Scheme.class
		,Clas_Rap.class
		,Reg_Nam.class
		,Registry.class
	);/*Dep ?done*/

	public Scheme(String Txt){this.Txt=Txt;}
	public Scheme(){}

	public String Txt;
	public static String Post="://";

	public static final Registry<Scheme> Registry=new Registry<>("Scheme"
		,new Scheme("http")
		,new Scheme("https")
		,new Scheme("mailto")
		,new Scheme("ftp")
	);

	@Override public String toString(){return Txt;}

	static{Init_Nd(Scheme.class);}
}