package Intrnet;

import static java.lang.String.join;

public class URL
{
	public static String Slash="/";
		public static String Join(String... Branchg)
		{return join(Slash,Branchg);}

	public static String
		Utub="youtube.com";
	public static String MAk_Edit_URL(String ID)
	{return "studio."+Utub+"/video/"+ID+"/edit";}
	public static String Wach_Prefx=Join(Utub,"watch?=");
	public static String MAk_Wach_URL(String ID)
	{return Wach_Prefx+ID;}
	public static String Shorts_Prefx=Join(Utub,"shorts");
	public static String MAk_Shorts_URL(String ID)
	{return Join(Shorts_Prefx+ID);}
	public static String PPP(String ID)
	{return "youtu.be/"+ID;}
}