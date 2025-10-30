package CC.Encycloped.Abs.Org.Comput.Intrnet.EMal;

import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rflect.Clas_Rap;
import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Stat_Notif.*;
import CC.IO.Fil_Nod;

class From_Adrs_Includ implements Condition
{
	public static final Clas_Rap Class=Init_StRt(From_Adrs_Includ.class
		,Clas_Rap.class
	);/*Dep ?done*/

	public From_Adrs_Includ(String Contain){Contain=(String)Contain;}

	public String Contain;
	@Override public boolean Chek(Fil_Nod File,String Data){return EMail.From_Adres(Data).contains(Contain);}

	static
	{
//		Cond_List.put("Sender_Adres_Includ",From_Adres_Includ.class);
		Init_Nd(From_Adrs_Includ.class);
	}
}