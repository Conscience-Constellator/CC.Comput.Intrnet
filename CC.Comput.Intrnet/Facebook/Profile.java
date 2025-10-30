package CC.Encycloped.Abs.Org.Comput.Intrnet.Facebook;

import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rflect.Clas_Rap;
import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Stat_Notif.*;

public class Profile
{
	public static final Clas_Rap Class=Init_StRt(Profile.class
		,Clas_Rap.class
	);/*Dep ?done*/

	public String ID;
	public String Nam_1st;
	public String Nam_Mid;
	public String Nam_Last;

	public String[] Post_List;

	public String[] Frend_List;

	static{Init_Nd(Profile.class);}
}