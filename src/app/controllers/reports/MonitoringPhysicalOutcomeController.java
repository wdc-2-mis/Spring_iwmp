package app.controllers.reports;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.Font.FontFamily;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;

import app.bean.PrayasAchievementBean;
import app.common.CommonFunctions;
import app.model.IwmpMMonth;
import app.service.StateMasterService;
import app.service.UserService;
import app.service.master.OutcomeMasterServices;
import app.service.reports.TargetAchievementQuarterService;


@Controller("MonitoringPhysicalOutcomeController")
public class MonitoringPhysicalOutcomeController {
	
	@Autowired(required = true)
	public TargetAchievementQuarterService ser;
	
	@Autowired(required = true)
	OutcomeMasterServices outcomeserv;
	
	@Autowired
	StateMasterService stateMasterService;
	
	private Map<String, String> districtList;
	
	@Autowired(required = true)
	public UserService userService;
	
	@RequestMapping(value="/getPhysicalOutcome", method = RequestMethod.GET)
	public ModelAndView getPhysicalOutcome(HttpServletRequest request, HttpServletResponse response)
	{
		String stcode= request.getParameter("states");
		String year= request.getParameter("year");
		String monthdtl = request.getParameter("monthdtl");
		String level =request.getParameter("option");
		List<IwmpMMonth> month = null;
		ModelAndView mav = new ModelAndView();
		mav = new ModelAndView("reports/monitoringPhysicalOutcome");
		
		mav.addObject("stateList",stateMasterService.getAllState());
		mav.addObject("financialYear", ser.getYearonward22());
		
		
		if(year!=null && !year.equals("") && !year.equals("0")) {
			month = outcomeserv.getAllMonths();
			mav.addObject("months", month);
		}
		mav.addObject("stcode", stcode);
		mav.addObject("year", year);
		mav.addObject("monthdtl", monthdtl);
		mav.addObject("level", level);
		return mav;
	}
	
	@RequestMapping(value="/getPhysicalOutcome", method = RequestMethod.POST)
	public ModelAndView getPhysicalOutcomePost(HttpServletRequest request, HttpServletResponse response)
	{
	
		ModelAndView mav = new ModelAndView();
		
		Integer stcode= Integer.parseInt(request.getParameter("states"));
		String level =request.getParameter("option");
		Integer finCode = Integer.parseInt(request.getParameter("year"));
		Integer month = Integer.parseInt(request.getParameter("monthdtl"));
		
		String stName= request.getParameter("stName");
		String finName= request.getParameter("finName");
		String monthname=request.getParameter("month");
		
		String data[] = null;
		int i=1;
		String levels =null;
		List<String[]> dataList = new ArrayList<String[]>();
		ArrayList dataListNetTotal = new ArrayList();
		List<PrayasAchievementBean> list=new  ArrayList<PrayasAchievementBean>();
		mav = new ModelAndView("reports/monitoringPhysicalOutcome");
		String[] dataArrNetTotalStr = null;
		Integer[] dataArrNetTotal = null;
		
	//	BigDecimal [] dataArrNetTotalBD = {BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO,BigDecimal.ZERO, BigDecimal.ZERO,BigDecimal.ZERO,
	//			BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO,BigDecimal.ZERO, BigDecimal.ZERO,BigDecimal.ZERO,
	//			BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO,BigDecimal.ZERO, BigDecimal.ZERO,BigDecimal.ZERO,BigDecimal.ZERO};
		
		list=ser.getPhysicalOutcome(stcode, level, finCode, month);
		
		dataArrNetTotalStr = new String[] { "", "", "", "", "", "", ""};
		if(list != null) 
		{
			for(PrayasAchievementBean bean : list) 
			{
				  data = new String[27]; 
				  if(bean.getSt_name()!=null) {
						
						data[0] = String.valueOf(i); // serial no
						if(level.equals("state")) {
					  		data[1] = bean.getSt_code().toString();
							data[2] = bean.getSt_name();
							data[3] =null;
							data[4] =null;
						}
						if(level.equals("district")) {
					  		data[1] = bean.getDcode().toString();
					  		data[2] = bean.getSt_name();
							data[3] = bean.getDist_name();
							data[4] =null;
						}
						if(level.equals("project")) {
					  		data[1] = bean.getProj_id().toString();
							data[2] = bean.getSt_name();
							data[3] = bean.getDist_name();
							data[4] = bean.getProj_name();
						}
						
						// degraded_rainfed
						if(bean.getDegraded_rainfed_target()==null)
							data[5]="0.00";
						else
							data[5]=bean.getDegraded_rainfed_target().toString();
						if(bean.getDegraded_rainfed_achie()==null)
							data[6]="0.00";
						else
							data[6]=bean.getDegraded_rainfed_achie().toString();
						if(bean.getDegradedper()==null)
							data[7]="0.00";
						else
							data[7]=bean.getDegradedper().toString();
						
						// soilmoisture
						if(bean.getSoilmoisture_target()==null)
							data[8]="0.00";
						else
							data[8]=bean.getSoilmoisture_target().toString();
						if(bean.getSoilmoisture_achie()==null)
							data[9]="0.00";
						else
							data[9]=bean.getSoilmoisture_achie().toString();
						if(bean.getSoilmoisture_per()==null)
							data[10]="0.00";
						else
							data[10]=bean.getSoilmoisture_per().toString();
						
						// afforestation_horticulture
						if(bean.getAfforestation_horticulture_target()==null)
							data[11]="0.00";
						else
							data[11]=bean.getAfforestation_horticulture_target().toString();
						if(bean.getAfforestation_horticulture_achie()==null)
							data[12]="0.00";
						else
							data[12]=bean.getAfforestation_horticulture_achie().toString();
						if(bean.getAfforestation_horticulture_per()==null)
							data[13]="0.00";
						else
							data[13]=bean.getAfforestation_horticulture_per().toString();
						
						// water_harvest
						if(bean.getWater_harvest_target()==null)
							data[14]="0";
						else
							data[14]=bean.getWater_harvest_target().toString();
						if(bean.getWater_harvest_achie()==null)
							data[15]="0";
						else
							data[15]=bean.getWater_harvest_achie().toString();
						if(bean.getWater_harvest_per()==null)
							data[16]="0";
						else
							data[16]=bean.getWater_harvest_per().toString();
						
						// farmer_benefitte
						if(bean.getFarmer_benefitte_target()==null)
							data[17]="0";
						else
							data[17]=bean.getFarmer_benefitte_target().toString();
						if(bean.getFarmer_benefitte_achie()==null)
							data[18]="0";
						else
							data[18]=bean.getFarmer_benefitte_achie().toString();
						if(bean.getFarmer_benefitte_per()==null)
							data[19]="0";
						else
							data[19]=bean.getFarmer_benefitte_per().toString();
						
						// protective_irrigation
						if(bean.getProtective_irrigation_target()==null)
							data[20]="0.00";
						else
							data[20]=bean.getProtective_irrigation_target().toString();
						if(bean.getProtective_irrigation_achie()==null)
							data[21]="0.00";
						else
							data[21]=bean.getProtective_irrigation_achie().toString();
						if(bean.getProtective_irrigation_per()==null)
							data[22]="0.00";
						else
							data[22]=bean.getProtective_irrigation_per().toString();
						
						// mandays_generated
						if(bean.getMandays_generated_target()==null)
							data[23]="0";
						else
							data[23]=bean.getMandays_generated_target().toString();
						if(bean.getMandays_generated_achie()==null)
							data[24]="0";
						else
							data[24]=bean.getMandays_generated_achie().toString();
						if(bean.getMandays_generated_per()==null)
							data[25]="0";
						else
							data[25]=bean.getMandays_generated_per().toString();
						
						// Avg Total
						if(bean.getTotal_per()==null)
							data[26]="0";
						else
							data[26]=bean.getTotal_per().toString();
						
						
						
						
						
						
						i++;
						
					//	dataArrNetTotalBD[0] = dataArrNetTotalBD[0].add(BigDecimal.valueOf(Double.valueOf(data[9])));
					//	dataArrNetTotalBD[1] = dataArrNetTotalBD[1].add(BigDecimal.valueOf(Double.valueOf(data[3])));
					//	dataArrNetTotalBD[2] = dataArrNetTotalBD[2].add(BigDecimal.valueOf(Double.valueOf(data[4])));
					//	dataArrNetTotalBD[3] = dataArrNetTotalBD[3].add(BigDecimal.valueOf(Double.valueOf(data[5])));
					//	dataArrNetTotalBD[4] = dataArrNetTotalBD[4].add(BigDecimal.valueOf(Double.valueOf(data[8])));
					//	dataArrNetTotalBD[5] = dataArrNetTotalBD[5].add(BigDecimal.valueOf(Double.valueOf(data[6])));
					//	dataArrNetTotalBD[6] = dataArrNetTotalBD[6].add(BigDecimal.valueOf(Double.valueOf(data[7])));
						
				  }
				  dataList.add(data);	
			}
			dataListNetTotal = new ArrayList();
		//	dataArrNetTotalStr[0] = dataArrNetTotalBD[0].toString();
		//	dataArrNetTotalStr[1] = dataArrNetTotalBD[1].toString();
		//	dataArrNetTotalStr[2] = dataArrNetTotalBD[2].toString();
		//	dataArrNetTotalStr[3] = dataArrNetTotalBD[3].toString();
		//	dataArrNetTotalStr[4] = dataArrNetTotalBD[4].toString();
		//	dataArrNetTotalStr[5] = dataArrNetTotalBD[5].toString();
		//	dataArrNetTotalStr[6] = dataArrNetTotalBD[6].toString();
		//	dataListNetTotal.add(dataArrNetTotalStr);
			mav.addObject("dataListNetTotal", dataListNetTotal);
		}
		if(level.equals("state"))
			levels="State";
		if(level.equals("district"))
			levels="District";
		if(level.equals("project"))
			levels="Project";
		
		
		mav.addObject("dataList", dataList);
		mav.addObject("dataListsize", dataList.size());
		mav.addObject("stateList",stateMasterService.getAllState());
		mav.addObject("months", outcomeserv.getAllMonths());
		mav.addObject("financialYear", ser.getYearonward22());
		
		mav.addObject("stcode", stcode);
		mav.addObject("monthdtl", month);
		mav.addObject("year", finCode);
		mav.addObject("level", level);
		mav.addObject("stName", stName);
		mav.addObject("finName", finName);
		mav.addObject("monthname", monthname);
		mav.addObject("levels", levels);
		
		return mav;
	}
	
	@RequestMapping(value = "/downloadPhysicalOutcomePDF", method = RequestMethod.POST)
	public ModelAndView downloadPhysicalOutcomePDF(HttpServletRequest request, HttpServletResponse response) 
	{
		//WDC-PMKSY-0001113
		String finName= request.getParameter("finName");
		String monthname= request.getParameter("monthname");
		Integer stcode = 0;
		Integer month= Integer.parseInt(request.getParameter("monthdtl"));
		Integer finCode= Integer.parseInt(request.getParameter("year"));
		//String level =request.getParameter("option");
		String level1 =request.getParameter("level1");
		List<PrayasAchievementBean> list=new  ArrayList<PrayasAchievementBean>();
		
		
		try {
			
			
			Rectangle layout = new Rectangle(PageSize.A4.rotate());
			layout.setBackgroundColor(new BaseColor(255, 255, 255));
			Document document = new Document(layout, 25, 10, 10, 0);
			document.addTitle("monitoringPhysicalOutcome");
			document.addCreationDate();
			ByteArrayOutputStream baos = new ByteArrayOutputStream();
			 PdfWriter writer=PdfWriter.getInstance(document, baos);
			
			document.open(); 
	       
			Font f1 = new Font(FontFamily.HELVETICA, 11.0f, Font.BOLDITALIC );
			Font f3 = new Font(FontFamily.HELVETICA, 13.0f, Font.BOLD );
			Font bf8 = new Font(FontFamily.HELVETICA, 8);
			Font bf8Bold = new Font(FontFamily.HELVETICA, 8, Font.BOLD, new BaseColor(255, 255, 240));
			Font bf10Bold = new Font(FontFamily.HELVETICA, 8.0f, Font.BOLD);

			PdfPTable table = null;
			document.newPage();
			Paragraph paragraph3 = null; 
			Paragraph paragraph2 = new Paragraph("Department of Land Resources, Ministry of Rural Development\n", f1);
			
			int m=finCode;
			
			 if(finCode==0) {
				paragraph3 = new Paragraph("Report ME11- Monitoring of Physical and Outcome Indicator", f3);
			 }
			 else {
				 paragraph3 = new Paragraph("Report ME11- Monitoring of Physical and Outcome Indicator", f3);
			 }
			paragraph2.setAlignment(Element.ALIGN_CENTER);
			paragraph3.setAlignment(Element.ALIGN_CENTER);
			paragraph2.setSpacingAfter(10);
			paragraph3.setSpacingAfter(10);
			CommonFunctions.addHeader(document);
			document.add(paragraph2);
			document.add(paragraph3);
			if(level1.equals("state")) {
				table = new PdfPTable(24);
				table.setWidths(new int[] { 2, 8, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5});
			}
			if(level1.equals("district")) {
				table = new PdfPTable(25);
				table.setWidths(new int[] { 2, 8, 8, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5});
			}
			if(level1.equals("project")) {
				table = new PdfPTable(26);
				table.setWidths(new int[] { 2, 8, 8, 8, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5});
			}
				table.setWidthPercentage(100);
				table.setSpacingBefore(0f);
				table.setSpacingAfter(0f);
				table.setHeaderRows(3);
				
			/*	BigDecimal areaof_Rainfed_degraded= BigDecimal.valueOf(0);
				BigDecimal areaof_getCroppedarea= BigDecimal.valueOf(0);
				BigDecimal areaof_getIncome= BigDecimal.valueOf(0);
				BigDecimal areaof_getArea_soilmoisture_activities_achie= BigDecimal.valueOf(0);
				BigDecimal areaof_getArea_afforestation_horticulture_achie= BigDecimal.valueOf(0);
				BigDecimal areaof_getWater_created_renovated_achie= BigDecimal.valueOf(0);
				BigDecimal areaof_getFarmer_benefitted_achie= BigDecimal.valueOf(0);
				BigDecimal areaof_getProtective_irrigation_achie= BigDecimal.valueOf(0);
				BigDecimal areaof_getMandays_generated_achie= BigDecimal.valueOf(0);    */
				
				list=ser.getPhysicalOutcome(stcode, level1, finCode, month);
				
				if(level1.equals("state"))
					CommonFunctions.insertCellHeader(table, "Level : State, "+ "Year : "+finName+" , Month : "+monthname, Element.ALIGN_LEFT, 24, 1, bf8Bold);
				if(level1.equals("district"))
					CommonFunctions.insertCellHeader(table, "Level : District, "+"Year : "+finName+" , Month : "+monthname, Element.ALIGN_LEFT, 25, 1, bf8Bold);
				if(level1.equals("project"))	
					CommonFunctions.insertCellHeader(table, "Level : Project, "+"Year : "+finName+" , Month : "+monthname, Element.ALIGN_LEFT, 26, 1, bf8Bold);
					
					
				//CommonFunctions.insertCellHeader(table, "", Element.ALIGN_RIGHT, 8, 1, bf8Bold);
				CommonFunctions.insertCellHeader(table, "S.No.", Element.ALIGN_CENTER, 1, 2, bf8Bold);
				CommonFunctions.insertCellHeader(table, "State Name ", Element.ALIGN_CENTER, 1, 2, bf8Bold);
				if(level1.equals("district"))
				CommonFunctions.insertCellHeader(table, "District Name ", Element.ALIGN_CENTER, 1, 2, bf8Bold);
				if(level1.equals("project")) {
				CommonFunctions.insertCellHeader(table, "District Name ", Element.ALIGN_CENTER, 1, 2, bf8Bold);
				CommonFunctions.insertCellHeader(table, "Project Name ", Element.ALIGN_CENTER, 1, 2, bf8Bold);
				}
				CommonFunctions.insertCellHeader(table, "Area of degraded land covered and Rainfed area developed (in ha.) ", Element.ALIGN_CENTER, 3, 1, bf8Bold);
				CommonFunctions.insertCellHeader(table, "Area covered with Soil and Moisture conservation activities (in ha.)", Element.ALIGN_CENTER, 3, 1, bf8Bold);
				CommonFunctions.insertCellHeader(table, "Area brought under Plantation Horticulture and Afforestation (in ha.)", Element.ALIGN_CENTER, 3, 1, bf8Bold);
				CommonFunctions.insertCellHeader(table, "Water Harvesting Structures newly created and rejuvenated (in no.)", Element.ALIGN_CENTER, 3, 1, bf8Bold);
				CommonFunctions.insertCellHeader(table, "Farmers benefitted (in no.)", Element.ALIGN_CENTER, 3, 1, bf8Bold);
				CommonFunctions.insertCellHeader(table, "Additional Area brought under Protective irrigation (in ha.)", Element.ALIGN_CENTER, 3, 1, bf8Bold);
				CommonFunctions.insertCellHeader(table, "Employment Generated (in mandays)", Element.ALIGN_CENTER, 3, 1, bf8Bold);
				CommonFunctions.insertCellHeader(table, "Average Total", Element.ALIGN_CENTER, 1, 2, bf8Bold);
				
				CommonFunctions.insertCellHeader(table, "Target", Element.ALIGN_CENTER, 1, 1, bf8Bold);
				CommonFunctions.insertCellHeader(table, "Achievement", Element.ALIGN_CENTER, 1, 1, bf8Bold);
				CommonFunctions.insertCellHeader(table, "Achievement %", Element.ALIGN_CENTER, 1, 1, bf8Bold);
				CommonFunctions.insertCellHeader(table, "Target", Element.ALIGN_CENTER, 1, 1, bf8Bold);
				CommonFunctions.insertCellHeader(table, "Achievement", Element.ALIGN_CENTER, 1, 1, bf8Bold);
				CommonFunctions.insertCellHeader(table, "Achievement %", Element.ALIGN_CENTER, 1, 1, bf8Bold);
				CommonFunctions.insertCellHeader(table, "Target", Element.ALIGN_CENTER, 1, 1, bf8Bold);
				CommonFunctions.insertCellHeader(table, "Achievement", Element.ALIGN_CENTER, 1, 1, bf8Bold);
				CommonFunctions.insertCellHeader(table, "Achievement %", Element.ALIGN_CENTER, 1, 1, bf8Bold);
				CommonFunctions.insertCellHeader(table, "Target", Element.ALIGN_CENTER, 1, 1, bf8Bold);
				CommonFunctions.insertCellHeader(table, "Achievement", Element.ALIGN_CENTER, 1, 1, bf8Bold);
				CommonFunctions.insertCellHeader(table, "Achievement %", Element.ALIGN_CENTER, 1, 1, bf8Bold);
				CommonFunctions.insertCellHeader(table, "Target", Element.ALIGN_CENTER, 1, 1, bf8Bold);
				CommonFunctions.insertCellHeader(table, "Achievement", Element.ALIGN_CENTER, 1, 1, bf8Bold);
				CommonFunctions.insertCellHeader(table, "Achievement %", Element.ALIGN_CENTER, 1, 1, bf8Bold);
				CommonFunctions.insertCellHeader(table, "Target", Element.ALIGN_CENTER, 1, 1, bf8Bold);
				CommonFunctions.insertCellHeader(table, "Achievement", Element.ALIGN_CENTER, 1, 1, bf8Bold);
				CommonFunctions.insertCellHeader(table, "Achievement %", Element.ALIGN_CENTER, 1, 1, bf8Bold);
				CommonFunctions.insertCellHeader(table, "Target", Element.ALIGN_CENTER, 1, 1, bf8Bold);
				CommonFunctions.insertCellHeader(table, "Achievement", Element.ALIGN_CENTER, 1, 1, bf8Bold);
				CommonFunctions.insertCellHeader(table, "Achievement %", Element.ALIGN_CENTER, 1, 1, bf8Bold);
				
				
				int k=1;
				if(list.size()!=0)
					for(int i=0;i<list.size();i++) 
					{
						CommonFunctions.insertCell(table, String.valueOf(k), Element.ALIGN_LEFT, 1, 1, bf8);
						CommonFunctions.insertCell(table, list.get(i).getSt_name(), Element.ALIGN_LEFT, 1, 1, bf8);
						if(level1.equals("district"))
							CommonFunctions.insertCell(table, list.get(i).getDist_name(), Element.ALIGN_LEFT, 1, 1, bf8);
						if(level1.equals("project")) {
							CommonFunctions.insertCell(table, list.get(i).getDist_name(), Element.ALIGN_LEFT, 1, 1, bf8);
							CommonFunctions.insertCell(table, list.get(i).getProj_name(), Element.ALIGN_LEFT, 1, 1, bf8);
						}
						CommonFunctions.insertCell(table, list.get(i).getDegraded_rainfed_target()==null?"0.00": String.format(Locale.US, "%.4f",list.get(i).getDegraded_rainfed_target()), Element.ALIGN_RIGHT, 1, 1, bf8);
						CommonFunctions.insertCell(table, list.get(i).getDegraded_rainfed_achie()==null?"0.00":  String.format(Locale.US, "%.4f",list.get(i).getDegraded_rainfed_achie()), Element.ALIGN_RIGHT, 1, 1, bf8);
						CommonFunctions.insertCell(table, list.get(i).getDegradedper()==null?"0.00":  String.format(Locale.US, "%.4f",list.get(i).getDegradedper()), Element.ALIGN_RIGHT, 1, 1, bf8);
						
						CommonFunctions.insertCell(table, list.get(i).getSoilmoisture_target()==null?"0.00": String.format(Locale.US, "%.4f",list.get(i).getSoilmoisture_target()), Element.ALIGN_RIGHT, 1, 1, bf8);
						CommonFunctions.insertCell(table, list.get(i).getSoilmoisture_achie()==null?"0.00":  String.format(Locale.US, "%.4f",list.get(i).getSoilmoisture_achie()), Element.ALIGN_RIGHT, 1, 1, bf8);
						CommonFunctions.insertCell(table, list.get(i).getSoilmoisture_per()==null?"0.00":  String.format(Locale.US, "%.4f",list.get(i).getSoilmoisture_per()), Element.ALIGN_RIGHT, 1, 1, bf8);
						
						CommonFunctions.insertCell(table, list.get(i).getAfforestation_horticulture_target()==null?"0.00": String.format(Locale.US, "%.4f",list.get(i).getAfforestation_horticulture_target()), Element.ALIGN_RIGHT, 1, 1, bf8);
						CommonFunctions.insertCell(table, list.get(i).getAfforestation_horticulture_achie()==null?"0.00":  String.format(Locale.US, "%.4f",list.get(i).getAfforestation_horticulture_achie()), Element.ALIGN_RIGHT, 1, 1, bf8);
						CommonFunctions.insertCell(table, list.get(i).getAfforestation_horticulture_per()==null?"0.00":  String.format(Locale.US, "%.4f",list.get(i).getAfforestation_horticulture_per()), Element.ALIGN_RIGHT, 1, 1, bf8);
						
						CommonFunctions.insertCell(table, list.get(i).getWater_harvest_target()==null?"0":list.get(i).getWater_harvest_target().toString(), Element.ALIGN_RIGHT, 1, 1, bf8);
						CommonFunctions.insertCell(table, list.get(i).getWater_harvest_achie()==null?"0":list.get(i).getWater_harvest_achie().toString(), Element.ALIGN_RIGHT, 1, 1, bf8);
						CommonFunctions.insertCell(table, list.get(i).getWater_harvest_per()==null?"0":list.get(i).getWater_harvest_per().toString(), Element.ALIGN_RIGHT, 1, 1, bf8);
						
						CommonFunctions.insertCell(table, list.get(i).getFarmer_benefitte_target()==null?"0":list.get(i).getFarmer_benefitte_target().toString(), Element.ALIGN_RIGHT, 1, 1, bf8);
						CommonFunctions.insertCell(table, list.get(i).getFarmer_benefitte_achie()==null?"0":list.get(i).getFarmer_benefitte_achie().toString(), Element.ALIGN_RIGHT, 1, 1, bf8);
						CommonFunctions.insertCell(table, list.get(i).getFarmer_benefitte_per()==null?"0":list.get(i).getFarmer_benefitte_per().toString(), Element.ALIGN_RIGHT, 1, 1, bf8);
						
						CommonFunctions.insertCell(table, list.get(i).getProtective_irrigation_target()==null?"0.00": String.format(Locale.US, "%.4f",list.get(i).getProtective_irrigation_target()), Element.ALIGN_RIGHT, 1, 1, bf8);
						CommonFunctions.insertCell(table, list.get(i).getProtective_irrigation_achie()==null?"0.00":  String.format(Locale.US, "%.4f",list.get(i).getProtective_irrigation_achie()), Element.ALIGN_RIGHT, 1, 1, bf8);
						CommonFunctions.insertCell(table, list.get(i).getProtective_irrigation_per()==null?"0.00":  String.format(Locale.US, "%.4f",list.get(i).getProtective_irrigation_per()), Element.ALIGN_RIGHT, 1, 1, bf8);
						
						CommonFunctions.insertCell(table, list.get(i).getMandays_generated_target()==null?"0":list.get(i).getMandays_generated_target().toString(), Element.ALIGN_RIGHT, 1, 1, bf8);
						CommonFunctions.insertCell(table, list.get(i).getMandays_generated_achie()==null?"0":list.get(i).getMandays_generated_achie().toString(), Element.ALIGN_RIGHT, 1, 1, bf8);
						CommonFunctions.insertCell(table, list.get(i).getMandays_generated_per()==null?"0":list.get(i).getMandays_generated_per().toString(), Element.ALIGN_RIGHT, 1, 1, bf8);
						
						CommonFunctions.insertCell(table, list.get(i).getTotal_per()==null?"0.00":  String.format(Locale.US, "%.4f",list.get(i).getTotal_per()), Element.ALIGN_RIGHT, 1, 1, bf8);
						
						k=k+1;
						
				//		areaof_Rainfed_degraded=areaof_Rainfed_degraded.add(list.get(i).getDegraded_rainfed()==null?BigDecimal.ZERO:list.get(i).getDegraded_rainfed());
				//		areaof_getArea_soilmoisture_activities_achie=areaof_getArea_soilmoisture_activities_achie.add(list.get(i).getArea_soilmoisture_activities_achie()==null?BigDecimal.ZERO:list.get(i).getArea_soilmoisture_activities_achie());
						
				//		areaof_getArea_afforestation_horticulture_achie=areaof_getArea_afforestation_horticulture_achie.add(list.get(i).getArea_afforestation_horticulture_achie()==null?BigDecimal.ZERO:list.get(i).getArea_afforestation_horticulture_achie());
				//		areaof_getWater_created_renovated_achie=areaof_getWater_created_renovated_achie.add(list.get(i).getWater_created_renovated_achie()==null?BigDecimal.ZERO:list.get(i).getWater_created_renovated_achie());
						
				//		areaof_getFarmer_benefitted_achie=areaof_getFarmer_benefitted_achie.add(list.get(i).getFarmer_benefitted_achie()==null?BigDecimal.ZERO:list.get(i).getFarmer_benefitted_achie());
				//		areaof_getProtective_irrigation_achie=areaof_getProtective_irrigation_achie.add(list.get(i).getProtective_irrigation_achie()==null?BigDecimal.ZERO:list.get(i).getProtective_irrigation_achie());
						
				//		areaof_getMandays_generated_achie=areaof_getMandays_generated_achie.add(list.get(i).getMan_days_gen()==null?BigDecimal.ZERO:list.get(i).getMan_days_gen());
						

						
					}
			/*		CommonFunctions.insertCell3(table, "Grand Total", Element.ALIGN_CENTER, 2, 1, bf10Bold);
					CommonFunctions.insertCell3(table, String.valueOf(areaof_Rainfed_degraded), Element.ALIGN_RIGHT, 1, 1, bf10Bold);
					CommonFunctions.insertCell3(table, String.valueOf(areaof_getArea_soilmoisture_activities_achie), Element.ALIGN_RIGHT, 1, 1, bf10Bold);
					CommonFunctions.insertCell3(table, String.valueOf(areaof_getArea_afforestation_horticulture_achie), Element.ALIGN_RIGHT, 1, 1, bf10Bold);
					CommonFunctions.insertCell3(table, String.valueOf(areaof_getWater_created_renovated_achie), Element.ALIGN_RIGHT, 1, 1, bf10Bold);
					CommonFunctions.insertCell3(table, String.valueOf(areaof_getFarmer_benefitted_achie), Element.ALIGN_RIGHT, 1, 1, bf10Bold);
					CommonFunctions.insertCell3(table, String.valueOf(areaof_getProtective_irrigation_achie), Element.ALIGN_RIGHT, 1, 1, bf10Bold);
					CommonFunctions.insertCell3(table, String.valueOf(areaof_getMandays_generated_achie), Element.ALIGN_RIGHT, 1, 1, bf10Bold);
					*/
					
					//if(list.size()==0) 
					//CommonFunctions.insertCell(table, " Data not found", Element.ALIGN_CENTER, 11, 1, bf8);
				
				
		document.add(table);
		table = new PdfPTable(1);
		table.setWidthPercentage(70);
		table.setSpacingBefore(15f);
		table.setSpacingAfter(0f);
		CommonFunctions.insertCellPageHeader(table,"wdcpmksy 2.0 - MIS Website hosted and maintained by National Informatics Center. Data presented in this site has been updated by respective State Govt./UT Administration and DoLR "+ 
		CommonFunctions.dateToString(null, "dd/MM/yyyy hh:mm aaa"), Element.ALIGN_LEFT, 1, 4, bf8);
		document.add(table);
		document.close();
		response.setContentType("application/pdf");
		response.setHeader("Expires", "0");
		response.setHeader("Cache-Control", "must-revalidate, post-check=0, pre-check=0");
		response.setHeader("Content-Disposition", "attachment;filename=ME11-Report.pdf");
		response.setHeader("Pragma", "public");
		response.setContentLength(baos.size());
		OutputStream os = response.getOutputStream();
		baos.writeTo(os);
		os.flush();
		os.close();
	
	} 
	catch (Exception ex) 
	{
		ex.printStackTrace();
	} 
	
	return null;
}
	
	
	@RequestMapping(value="/getPhysicalOutcomeProject", method = RequestMethod.GET)
	public ModelAndView getPhysicalOutcomeProject(HttpServletRequest request, HttpServletResponse response)
	{
		String stcode= request.getParameter("states");
		String district= request.getParameter("district");
		String year= request.getParameter("year");
		String monthdtl = request.getParameter("monthdtl");
		String level =request.getParameter("option");
		List<IwmpMMonth> month = null;
		ModelAndView mav = new ModelAndView();
		mav = new ModelAndView("reports/monitoringPhysicalOutcomeProject");
		
		mav.addObject("stateList",stateMasterService.getAllState());
		mav.addObject("financialYear", ser.getYearonward22());
		
		if(stcode!=null && !stcode.equals("") && Integer.parseInt(stcode)>0) 
		{
			districtList = userService.getDistrictList(Integer.parseInt(stcode));
			mav.addObject("districtList", districtList);
		}
		
		if(year!=null && !year.equals("") && !year.equals("0")) {
			month = outcomeserv.getAllMonths();
			mav.addObject("months", month);
		}
		mav.addObject("stcode", stcode);
		mav.addObject("distcode", district);
		mav.addObject("year", year);
		mav.addObject("monthdtl", monthdtl);
		mav.addObject("level", level);
		return mav;
	}
	
	@RequestMapping(value="/getPhysicalOutcomeProject", method = RequestMethod.POST)
	public ModelAndView getPhysicalOutcomeProjectPost(HttpServletRequest request, HttpServletResponse response)
	{
	
		ModelAndView mav = new ModelAndView();
		
		Integer stcode= Integer.parseInt(request.getParameter("states"));
		Integer district= Integer.parseInt(request.getParameter("district"));
		Integer finCode = Integer.parseInt(request.getParameter("year"));
		Integer month = Integer.parseInt(request.getParameter("monthdtl"));
		
		String stName= request.getParameter("stName");
		String distName= request.getParameter("distName");
		String finName= request.getParameter("finName");
		String monthname=request.getParameter("month");
		
		String data[] = null;
		int i=1;
		String levels =null;
		List<String[]> dataList = new ArrayList<String[]>();
		ArrayList dataListNetTotal = new ArrayList();
		List<PrayasAchievementBean> list=new  ArrayList<PrayasAchievementBean>();
		mav = new ModelAndView("reports/monitoringPhysicalOutcomeProject");
		String[] dataArrNetTotalStr = null;
		Integer[] dataArrNetTotal = null;
		
	//	BigDecimal [] dataArrNetTotalBD = {BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO,BigDecimal.ZERO, BigDecimal.ZERO,BigDecimal.ZERO,
	//			BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO,BigDecimal.ZERO, BigDecimal.ZERO,BigDecimal.ZERO,
	//			BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO,BigDecimal.ZERO, BigDecimal.ZERO,BigDecimal.ZERO,BigDecimal.ZERO};
		
		list=ser.getPhysicalOutcomeProject(stcode, district, finCode, month);
		
		dataArrNetTotalStr = new String[] { "", "", "", "", "", "", ""};
		if(list != null) 
		{
			for(PrayasAchievementBean bean : list) 
			{
				  data = new String[27]; 
				  if(bean.getSt_name()!=null) {
						
						data[0] = String.valueOf(i); // serial no
					  	data[1] = bean.getProj_id().toString();
						data[2] = bean.getSt_name();
						data[3] = bean.getDist_name();
						data[4] = bean.getProj_name();
						
						// degraded_rainfed
						if(bean.getDegraded_rainfed_target()==null)
							data[5]="0.00";
						else
							data[5]=bean.getDegraded_rainfed_target().toString();
						if(bean.getDegraded_rainfed_achie()==null)
							data[6]="0.00";
						else
							data[6]=bean.getDegraded_rainfed_achie().toString();
						if(bean.getDegradedper()==null)
							data[7]="0.00";
						else
							data[7]=bean.getDegradedper().toString();
						
						// soilmoisture
						if(bean.getSoilmoisture_target()==null)
							data[8]="0.00";
						else
							data[8]=bean.getSoilmoisture_target().toString();
						if(bean.getSoilmoisture_achie()==null)
							data[9]="0.00";
						else
							data[9]=bean.getSoilmoisture_achie().toString();
						if(bean.getSoilmoisture_per()==null)
							data[10]="0.00";
						else
							data[10]=bean.getSoilmoisture_per().toString();
						
						// afforestation_horticulture
						if(bean.getAfforestation_horticulture_target()==null)
							data[11]="0.00";
						else
							data[11]=bean.getAfforestation_horticulture_target().toString();
						if(bean.getAfforestation_horticulture_achie()==null)
							data[12]="0.00";
						else
							data[12]=bean.getAfforestation_horticulture_achie().toString();
						if(bean.getAfforestation_horticulture_per()==null)
							data[13]="0.00";
						else
							data[13]=bean.getAfforestation_horticulture_per().toString();
						
						// water_harvest
						if(bean.getWater_harvest_target()==null)
							data[14]="0";
						else
							data[14]=bean.getWater_harvest_target().toString();
						if(bean.getWater_harvest_achie()==null)
							data[15]="0";
						else
							data[15]=bean.getWater_harvest_achie().toString();
						if(bean.getWater_harvest_per()==null)
							data[16]="0";
						else
							data[16]=bean.getWater_harvest_per().toString();
						
						// farmer_benefitte
						if(bean.getFarmer_benefitte_target()==null)
							data[17]="0";
						else
							data[17]=bean.getFarmer_benefitte_target().toString();
						if(bean.getFarmer_benefitte_achie()==null)
							data[18]="0";
						else
							data[18]=bean.getFarmer_benefitte_achie().toString();
						if(bean.getFarmer_benefitte_per()==null)
							data[19]="0";
						else
							data[19]=bean.getFarmer_benefitte_per().toString();
						
						// protective_irrigation
						if(bean.getProtective_irrigation_target()==null)
							data[20]="0.00";
						else
							data[20]=bean.getProtective_irrigation_target().toString();
						if(bean.getProtective_irrigation_achie()==null)
							data[21]="0.00";
						else
							data[21]=bean.getProtective_irrigation_achie().toString();
						if(bean.getProtective_irrigation_per()==null)
							data[22]="0.00";
						else
							data[22]=bean.getProtective_irrigation_per().toString();
						
						// mandays_generated
						if(bean.getMandays_generated_target()==null)
							data[23]="0";
						else
							data[23]=bean.getMandays_generated_target().toString();
						if(bean.getMandays_generated_achie()==null)
							data[24]="0";
						else
							data[24]=bean.getMandays_generated_achie().toString();
						if(bean.getMandays_generated_per()==null)
							data[25]="0";
						else
							data[25]=bean.getMandays_generated_per().toString();
						
						// Avg Total
						if(bean.getTotal_per()==null)
							data[26]="0";
						else
							data[26]=bean.getTotal_per().toString();
						
						
						
						
						
						
						i++;
						
					//	dataArrNetTotalBD[0] = dataArrNetTotalBD[0].add(BigDecimal.valueOf(Double.valueOf(data[9])));
					//	dataArrNetTotalBD[1] = dataArrNetTotalBD[1].add(BigDecimal.valueOf(Double.valueOf(data[3])));
					//	dataArrNetTotalBD[2] = dataArrNetTotalBD[2].add(BigDecimal.valueOf(Double.valueOf(data[4])));
					//	dataArrNetTotalBD[3] = dataArrNetTotalBD[3].add(BigDecimal.valueOf(Double.valueOf(data[5])));
					//	dataArrNetTotalBD[4] = dataArrNetTotalBD[4].add(BigDecimal.valueOf(Double.valueOf(data[8])));
					//	dataArrNetTotalBD[5] = dataArrNetTotalBD[5].add(BigDecimal.valueOf(Double.valueOf(data[6])));
					//	dataArrNetTotalBD[6] = dataArrNetTotalBD[6].add(BigDecimal.valueOf(Double.valueOf(data[7])));
						
				  }
				  dataList.add(data);	
			}
			dataListNetTotal = new ArrayList();
		//	dataArrNetTotalStr[0] = dataArrNetTotalBD[0].toString();
		//	dataArrNetTotalStr[1] = dataArrNetTotalBD[1].toString();
		//	dataArrNetTotalStr[2] = dataArrNetTotalBD[2].toString();
		//	dataArrNetTotalStr[3] = dataArrNetTotalBD[3].toString();
		//	dataArrNetTotalStr[4] = dataArrNetTotalBD[4].toString();
		//	dataArrNetTotalStr[5] = dataArrNetTotalBD[5].toString();
		//	dataArrNetTotalStr[6] = dataArrNetTotalBD[6].toString();
		//	dataListNetTotal.add(dataArrNetTotalStr);
			mav.addObject("dataListNetTotal", dataListNetTotal);
		}
		if( stcode>0) 
		{
			districtList = userService.getDistrictList(stcode);
			mav.addObject("districtList", districtList);
		}
		
		
		mav.addObject("dataList", dataList);
		mav.addObject("dataListsize", dataList.size());
		mav.addObject("stateList",stateMasterService.getAllState());
		mav.addObject("months", outcomeserv.getAllMonths());
		mav.addObject("financialYear", ser.getYearonward22());
		
		mav.addObject("stcode", stcode);
		mav.addObject("distcode", district);
		mav.addObject("monthdtl", month);
		mav.addObject("year", finCode);
		
		mav.addObject("stName", stName);
		mav.addObject("distName", distName);
		mav.addObject("finName", finName);
		mav.addObject("monthname", monthname);
		mav.addObject("levels", levels);
		
		return mav;
	}
	

}
