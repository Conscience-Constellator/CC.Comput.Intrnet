package CC.Encycloped.Abs.Org.Comput.Intrnet.YouTube;

import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rflect.Clas_Rap;
import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Stat_Notif.*;
import CC.Util.Link_Nod;

public class Comment extends Link_Nod
{
	public static final Clas_Rap Class=Init_StRt(Comment.class
		,Clas_Rap.class
	);/*Dep ?done*/

	public Comment(Video Video,String ID)
	{
		this.Video=Video;
		this.ID=ID;
	}

	public Video Video;
	public String ID;
		@Override public String AdrS(){return Video.Path()+"&lc="+ID;}

	static{Init_Nd(Comment.class);}
}