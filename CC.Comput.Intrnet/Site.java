package CC.Encycloped.Abs.Org.Comput.Intrnet;

import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rflect.Clas_Rap;
import static CC.Encycloped.Abs.Org.Syc.TXt.Cond.Strt_Of_Sub.Count;
import static java.lang.System.out;
import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Stat_Notif.*;
import CC.IO.Fil_Nod_Havr;
import CC.IO.Fil_Nod;
import CC.Util.Link_Nod;
import CC.Util.Reg.Reg_Abs.Registry;

public class Site extends Link_Nod implements Fil_Nod_Havr
{
	public static final Clas_Rap Class=Init_StRt(Site.class
		,Clas_Rap.class
	);/*Dep !done*/
	public Fil_Nod Sit_Fil=new Fil_Nod(Link_Nod.List_Fil,"Website");

	public Site(String Scem,String Sub,String SLD,String TLD,String Nam)
	{
		Set_Sub(Sub);
		Set_SLD(SLD);
		Set_TLD(TLD);
		Set_Scem(Scem);

		Set_Nam(Nam);

		Set_Fil(new Fil_Nod(Sit_Fil,this.AdrS()));
			out.println("Site:"+Fil.AdrS());

		Register();
	}
	public Site(String Scem,String Sub,String SLD,String TLD){this(Scem,Sub,SLD,TLD,SLD);}
	public Site(String URL)
	{
		int P=URL.indexOf(Scheme.Post);
		String Scem=URL.substring(0,P);
		Count(URL,".");
		//this(Scem,Sub,SLD,TLD,SLD);
	}
	public Site(){}

	public String Sub,SLD,TLD,Scem;
	public void Set_Sub(String Sub){this.Sub=Sub;}
		public void Set_SLD(String SLD){this.SLD=SLD;}
		public void Set_TLD(String TLD){this.TLD=TLD;}
		public void Set_Scem(String Scem){this.Scem=Scem;}

		@Override public String AdrS(){return Scem+"://"+Sub+'.'+SLD+'.'+TLD;}

	public String Nam;
		@Override public void Set_Nam(String Nam){this.Nam=Nam;}
		@Override public String Nam(){return Nam;}

	public Fil_Nod Fil;
		@Override public void Set_Fil(Fil_Nod Fil){this.Fil=Fil;}
			public void Set_Fil(String URL){Set_Fil(Fil_Nod.Get(URL));}
		@Override public Fil_Nod Fil(){return Fil;}

	@Override public String toString(){return this.AdrS();}

	public static Registry<Site> Registry=new Registry<>();
		static
		{
			new Site("https","www","Minds","com");
			new Site("https","www","Facebook","com");
			new Site("https","www","Gab","com");
			new Site("https","www","Parler","com");
			new Site("https","www","Twitter","com");
			new Site("https","www","YouTube","com");
			new Site("https","www","Vimeo","com");
			new Site("https","www","Yukou","com");
			new Site("https","www","randomarchive","com");
			new Site("https","www","thebarchive","com");
			new Site("https","www","chaturbate","com");/*/honey_sunshine/?join_overlay=1&disable_sound=1&tour=ZmU7&campaign=XrjPJ*/
			new Site("https","syndication","realsrv","com");/*/splash.php?cat=&idzone=3027716&type=8&p=https%3A%2F%2Fthebarchive.com%2Fb%2Fthread%2F669032979&sub=&block=1&el=&tags=&cookieconsent=true&scr_info=aW5saW5lfHBvcE1hZ2ljfDEuMC4w*/
		}
		public static Site Get(String URL){return Registry.Get(URL);}

	static{Init_Nd(Site.class);}
}