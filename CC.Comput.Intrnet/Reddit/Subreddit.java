package CC.Encycloped.Abs.Org.Comput.Intrnet.Reddit;

import CC.Encycloped.Abs.Org.Comput.Intrnet.Site;
import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rflect.Clas_Rap;
import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Stat_Notif.*;
import CC.Util.Link_Nod;

public class Subreddit extends Link_Nod
{
	public static final Clas_Rap Class=Init_StRt(Subreddit.class
		,Clas_Rap.class
	);/*Dep ?done*/
	public static String U_R_L=Site.Get("www.reddit.com").AdrS()+"/r";

	public Subreddit(String Name){this.Name=Name;}

	public String Name;
	@Override public String AdrS(){return U_R_L+'/'+Name;}

	static{Init_Nd(Subreddit.class);}
}