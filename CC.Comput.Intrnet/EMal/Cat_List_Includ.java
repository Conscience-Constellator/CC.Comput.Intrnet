package CC.Encycloped.Abs.Org.Comput.Intrnet.EMal;

import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rflect.Clas_Rap;
import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Stat_Notif.*;
import CC.IO.Fil_Nod;

class Cat_List_Includ implements Condition
{
	public static final Clas_Rap Class=Init_StRt(Cat_List_Includ.class
		,Clas_Rap.class
	);/*Dep ?done*/

	public Cat_List_Includ(String Category){Category=(String)Category;}

	public String Category;
	@Override public boolean Chek(Fil_Nod File,String Data){return EMail.From_Adres(Data).contains(Category);}

	static
	{
//		Cond_List.put("Cat_List_Includ",Cat_List_Includ.class);
		Init_Nd(Cat_List_Includ.class);
	}
}