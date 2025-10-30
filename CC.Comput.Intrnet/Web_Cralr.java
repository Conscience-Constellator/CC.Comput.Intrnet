package CC.Encycloped.Abs.Org.Comput.Intrnet;

import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rflect.Clas_Rap;
import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Stat_Notif.*;
import static CC.Util.Fun.V.V;
import java.io.IOException;
//import org.jsoup.nodes.Document;
import java.net.URL;
import java.net.URLConnection;
import java.util.HashMap;

public class Web_Cralr
{
	public static final Clas_Rap Class=Init_StRt(Web_Cralr.class
		,Clas_Rap.class
	);/*Dep ?done*/

	public Web_Cralr(){}

	public HashMap<String,Page> Registry=new HashMap<>();
		public void Register(String Page){}
		public void Parse(String Page){}
		public boolean Registered(String Page){return false;}

	public void P(String U_R_L)
	{
		try
		{
			URL O=new URL(U_R_L);
			URLConnection Connection=O.openConnection();
		}
		catch(IOException Xeptin){Xeptin.printStackTrace();}
//		Connection connection=Jsoup.connect("http://www.example.com");
//		Document htmlDocument=connection.get();
//		Elements linksOnPage=htmlDocument.select("a[href]");
	}
	String P="Mozilla/5.0 (Windows NT 6.1; WOW64) AppleWebKit/535.1 (KHTML, like Gecko) Chrome/13.0.782.112 Safari/535.1";

	static
	{
		String[] Popup=V("shit-around");
		String[] Safe=V("www.youtube.com");
	}

	static{Init_Nd(Web_Cralr.class);}
}