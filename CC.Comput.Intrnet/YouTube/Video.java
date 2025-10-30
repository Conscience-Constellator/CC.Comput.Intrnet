package CC.Encycloped.Abs.Org.Comput.Intrnet.YouTube;

import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rflect.Clas_Rap;
import static java.lang.Math.max;
import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Stat_Notif.*;
import CC.Util.Link_Nod;

public class Video extends Link_Nod
{
	public static final Clas_Rap Class=Init_StRt(Video.class
		,Clas_Rap.class
		,Link_Nod.class
	);/*Dep ?done*/

	public Video(String ID){this.ID=ID;}
	public Video(String ID,Channel Chanl)
	{
		this.ID=ID;
		this.Chanl=Chanl;
	}
	public Video(){}

	public Channel Chanl;

	public String ID;

		public String Path(){return "https://www.youtube.com/watch?v="+ID;}

	public static String ID(String URL)
	{
		int Indx=URL.indexOf("v=")+2;
		return URL.substring(Indx,max(URL.length()-1,URL.indexOf("&",Indx)));
	}

	static{Init_Nd(Video.class);}
}