package CC.Encycloped.Abs.Org.Comput.Intrnet.YouTube;

import CC.Encycloped.Abs.Org.Comput.Intrnet.Site;
import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rflect.Clas_Rap;
import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Stat_Notif.*;
import CC.Encycloped.Abs.Org.Syc.TXt.Text;
import CC.IO.Fil_Nod;
import CC.Encycloped.Abs.Org.Syc.TXt.Rit.Serbl;
import CC.Util.Link_Nod;
import CC.Util.Prim.Int_Havr_Abs;
import CC.Util.Unusd;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import javax.swing.table.TableColumnModel;

import static CC.Encycloped.Abs.Org.Syc.TXt.Text.Find;
import static CC.IO.Fil_Fun.Try_Red_String;
import static java.lang.System.out;
import static javax.swing.JSplitPane.HORIZONTAL_SPLIT;
import static javax.swing.JSplitPane.VERTICAL_SPLIT;
import java.awt.event.ActionEvent;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Account extends Link_Nod implements Serbl
{
	public static Clas_Rap Class=Init_StRt(Account.class
		,Clas_Rap.class
	);/*Dep ?done*/
	public static Fil_Nod Fil_Clas=new Fil_Nod(Site.Get("www.YouTube.com").Fil(),"Account_List");

	public Account(String ID){this.ID=ID;}
	public Account(){}
	@Override public void Red_Othr_Dispach(Object[] Contxt,String Par,Int_Havr_Abs Indx)
	{
//		int Indx_2=Strt+22;
//		Set_ID(Par.substring(Strt,Indx_2));
//		Indx_2+=1;
//		Strt=Find(Par,'|',Indx_2,Nd);
//		Set_Rat(Par.substring(Indx_2,Strt));
//		Strt+=1;
//		Indx_2=Find(Par,'|',Strt,Nd);
//		Set_Nam(Par.substring(Strt,Indx_2));
//		Indx_2+=1;
//		Strt=Find(Par,'.',Indx_2,Nd);
//		Chan_List.addAll(asList(Par.substring(Indx_2,Strt).split(",")));
//		Strt+=1;
//		Indx_2=Find(Par,'.',Strt,Nd);
//		Subscriptin_List.addAll(asList(Par.substring(Strt,Indx_2).split(",")));
//		Indx_2+=1;
//		Strt=Find(Par,'|',Indx_2,Nd);
//		Subscribr_List.addAll(asList(Par.substring(Indx_2,Strt).split(",")));
	}

	public String ID;
		public void Set_ID(String ID){this.ID=ID;}
		public String ID(){return ID;}
		@Override public String AdrS(){return "YouTube.com/channel/"+ID;}

	public String Nam;
		public void Set_Nam(String Nam){this.Nam=Nam;}
		public String Nam(){return Nam;}

	public ArrayList<String> Chan_List=new ArrayList<>();

	public ArrayList<String> Subscriptin_List=new ArrayList<>();

	public ArrayList<String> Subscribr_List=new ArrayList<>();

	public Fil_Nod File;
		public void Updat_Fil()
		{
			try
			{
				RandomAccessFile Fil=new RandomAccessFile(this.File.AdrS(),"r");
				String Ser=Serbl.Rit_Othr(this,null);
				Fil.setLength(Ser.length());
				Fil.writeBytes(Ser);
			}
			catch(IOException Xeptin){Xeptin.printStackTrace();}
		}

	@Override public void Rit_Othr_Dispach(@Unusd Map<Object,Integer> Inst_Ke,StringBuilder Bildr)
	{
		Bildr.append(ID());
		Bildr.append('|');
		Bildr.append(Rat());
		Bildr.append('|');
		Bildr.append(Nam());
		Bildr.append('|');
		Text.List_To_String(Chan_List,",",Bildr);
		Bildr.append('.');
		Text.List_To_String(Subscriptin_List,",",Bildr);
		Bildr.append('.');
		Text.List_To_String(Subscribr_List,",",Bildr);
		Bildr.append('|');
	}
	public JTabbedPane Component()
	{
		Account Account=this;
		return new JTabbedPane()
		{
			public static void Update(JTable List,ArrayList<String> ID_List)
			{
				DefaultTableModel Model=new DefaultTableModel();
				Model.setRowCount(0);
				for(String I_D:ID_List){Ad_Ro(I_D,List);}
			}
			public void Updat_Chan_List(){Update((JTable)getTabComponentAt(0),Chan_List);}
				{
					addTab("Channel",new JList<String>());
						Updat_Chan_List();
				}
			public void Updat_Subscriptin_List(){Update((JTable)getTabComponentAt(1),Subscriptin_List);}
				{
					addTab("Subscription",new JList<String>());
						Updat_Subscriptin_List();
				}
			public void Updat_Subscribr_List(){Update((JTable)getTabComponentAt(1),Subscribr_List);}
				{
					addTab("Subscriber",new JList<String>());
						Updat_Subscribr_List();
				}
			{
				addChangeListener((Event)->
				{
					switch(getSelectedIndex())
					{
						case 0->{Updat_Chan_List();}
						case 1->{Updat_Subscriptin_List();}
						case 2->{Updat_Subscribr_List();}
					}
				});
			}
		};
	}

	public static HashMap<String,Account> Registry=new HashMap<>();
		public static JTable Registry_UI=new JTable();
			public static DefaultTableModel Model=new DefaultTableModel();
			static
			{
				TableColumnModel Column_Model=Registry_UI.getColumnModel();
				Column_Model.addColumn(new TableColumn());
				Column_Model.addColumn(new TableColumn());
				Column_Model.getColumn(0).setIdentifier("I_D");
				Column_Model.getColumn(1).setIdentifier("Name");
				Registry_UI.addColumn(new TableColumn(0));
				for(Account Account:Registry.values()){Ad_Ro(Account.ID);}
				Registry_UI.addMouseListener(new MouseListener()
				{
					@Override public void mousePressed(MouseEvent e){}
					@Override public void mouseReleased(MouseEvent e){}
					@Override public void mouseClicked(MouseEvent Event){if(Event.getClickCount()>1){Desktop.add(Get((String)Model.getValueAt(Registry_UI.getSelectedRow(),0)).Component());}}
					@Override public void mouseEntered(MouseEvent e){}
					@Override public void mouseExited(MouseEvent e){}
				}
			);}
			public static void Ad_Ro(String ID,JTable List)
			{
				Account Account=Get(ID);
				((DefaultTableModel)List.getModel()).addRow(new Object[]{Account.AdrS(),Account.Nam()});
			}
			public static void Ad_Ro(String ID){Ad_Ro(ID,Registry_UI);}
		public void Register()
		{
			if(!Registry.containsKey(ID))
			{
				Registry.put(ID,this);
				Ad_Ro(ID);
				out.println("Register YouTube account:"+ID);
			}
		}
			public static void Register(String ID){new Account(ID).Register();}
				static
				{
					java.io.File[] List=Fil_Clas.Fil_Rap.listFiles();
					if(List!=null)
					{
						Object[] Contxt=null;
						for(java.io.File Fil:List)
						{
							Account Account=new Account();
							String Par=Try_Red_String(Fil);
							Account.Red_Othr_Dispach(Contxt,Par,new Int_Havr_Abs.Int());
							Account.Register();
						}
					}
				}
				public static JTextField ID_Box=new JTextField(24);
				public static JButton Register=new JButton(new AbstractAction()
				{
					@Override public void actionPerformed(ActionEvent Event)
					{
						Account Account=new Account(ID_Box.getText());
						Account.Register();
						Account.Updat_Fil();
					}
				});
					static
					{
						Register.setText("Register");
						Register.setEnabled(true);
					}
		public static Account Get(String ID){return Registry.getOrDefault(ID,null);}

	public static JSplitPane Pane=new JSplitPane(HORIZONTAL_SPLIT);
		static{Ad_Win_Link(Pane,"Account");}
		public static JSplitPane Registration=new JSplitPane(VERTICAL_SPLIT);
			public static JPanel Reg_UI=new JPanel();
				static
				{
					Reg_UI.add(ID_Box);
					Reg_UI.add(Register);
					Registration.setBottomComponent(Reg_UI);
				}
			static
			{
				Registration.setTopComponent(Registry_UI);
				Registration.setDividerLocation(.9);
				Pane.setLeftComponent(Registration);
			}
		public static JDesktopPane Desktop=new JDesktopPane();
			static
			{
				Desktop.setVisible(true);
				Pane.setRightComponent(Desktop);
			}

	static{Init_Nd(Account.class);}
}