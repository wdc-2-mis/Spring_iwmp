package app.bean;

import java.math.BigDecimal;

public class PrayasAchievementBean {

	private Integer st_code;
	private String st_name;
	private Integer dcode;
	private String dist_name;
	private Integer proj_id;
	private String proj_name;
	private BigDecimal degraded_rainfed;
	private BigDecimal croppedarea;
	private BigDecimal income;
	private BigDecimal area_soilmoisture_activities_achie;
	private BigDecimal area_afforestation_horticulture_achie;
	private BigDecimal water_created_renovated_achie;
	private BigDecimal farmer_benefitted_achie;
	private BigDecimal protective_irrigation_achie;
	private BigDecimal man_days_gen;
	private Integer cmonth;
	private Integer cfin_yr;
	
	private BigDecimal soilmoisture_target;
	private BigDecimal soilmoisture_achie;
	private BigDecimal soilmoisture_per;
	private BigDecimal afforestation_horticulture_target;
	private BigDecimal afforestation_horticulture_achie;
	private BigDecimal afforestation_horticulture_per;
	private BigDecimal water_harvest_target;
	private BigDecimal water_harvest_achie;
	private BigDecimal water_harvest_per;
	private BigDecimal protective_irrigation_target;
	//private BigDecimal protective_irrigation_achie;
	private BigDecimal protective_irrigation_per;
	private BigDecimal farmer_benefitte_target;
	private BigDecimal farmer_benefitte_achie;
	private BigDecimal farmer_benefitte_per;
	private BigDecimal mandays_generated_target;
	private BigDecimal mandays_generated_achie;
	private BigDecimal mandays_generated_per;
	private BigDecimal degraded_rainfed_target;
	private BigDecimal degraded_rainfed_achie;
	private BigDecimal degradedper;
	private BigDecimal total_per;
	
	
	public Integer getSt_code() {
		return st_code;
	}
	public void setSt_code(Integer st_code) {
		this.st_code = st_code;
	}
	public String getSt_name() {
		return st_name;
	}
	public void setSt_name(String st_name) {
		this.st_name = st_name;
	}
	public Integer getDcode() {
		return dcode;
	}
	public void setDcode(Integer dcode) {
		this.dcode = dcode;
	}
	public String getDist_name() {
		return dist_name;
	}
	public void setDist_name(String dist_name) {
		this.dist_name = dist_name;
	}
	
	public Integer getProj_id() {
		return proj_id;
	}
	public void setProj_id(Integer proj_id) {
		this.proj_id = proj_id;
	}
	public String getProj_name() {
		return proj_name;
	}
	public void setProj_name(String proj_name) {
		this.proj_name = proj_name;
	}
	public BigDecimal getDegraded_rainfed() {
		return degraded_rainfed;
	}
	public void setDegraded_rainfed(BigDecimal degraded_rainfed) {
		this.degraded_rainfed = degraded_rainfed;
	}
	public BigDecimal getMan_days_gen() {
		return man_days_gen;
	}
	public void setMan_days_gen(BigDecimal man_days_gen) {
		this.man_days_gen = man_days_gen;
	}
	public BigDecimal getCroppedarea() {
		return croppedarea;
	}
	public void setCroppedarea(BigDecimal croppedarea) {
		this.croppedarea = croppedarea;
	}
	public BigDecimal getIncome() {
		return income;
	}
	public void setIncome(BigDecimal income) {
		this.income = income;
	}
	public BigDecimal getArea_soilmoisture_activities_achie() {
		return area_soilmoisture_activities_achie;
	}
	public void setArea_soilmoisture_activities_achie(BigDecimal area_soilmoisture_activities_achie) {
		this.area_soilmoisture_activities_achie = area_soilmoisture_activities_achie;
	}
	public BigDecimal getArea_afforestation_horticulture_achie() {
		return area_afforestation_horticulture_achie;
	}
	public void setArea_afforestation_horticulture_achie(BigDecimal area_afforestation_horticulture_achie) {
		this.area_afforestation_horticulture_achie = area_afforestation_horticulture_achie;
	}
	public BigDecimal getWater_created_renovated_achie() {
		return water_created_renovated_achie;
	}
	public void setWater_created_renovated_achie(BigDecimal water_created_renovated_achie) {
		this.water_created_renovated_achie = water_created_renovated_achie;
	}
	
	public BigDecimal getFarmer_benefitted_achie() {
		return farmer_benefitted_achie;
	}
	public void setFarmer_benefitted_achie(BigDecimal farmer_benefitted_achie) {
		this.farmer_benefitted_achie = farmer_benefitted_achie;
	}
	public BigDecimal getProtective_irrigation_achie() {
		return protective_irrigation_achie;
	}
	public void setProtective_irrigation_achie(BigDecimal protective_irrigation_achie) {
		this.protective_irrigation_achie = protective_irrigation_achie;
	}
	
	public Integer getCmonth() {
		return cmonth;
	}
	public void setCmonth(Integer cmonth) {
		this.cmonth = cmonth;
	}
	public Integer getCfin_yr() {
		return cfin_yr;
	}
	public void setCfin_yr(Integer cfin_yr) {
		this.cfin_yr = cfin_yr;
	}
	public BigDecimal getSoilmoisture_target() {
		return soilmoisture_target;
	}
	public void setSoilmoisture_target(BigDecimal soilmoisture_target) {
		this.soilmoisture_target = soilmoisture_target;
	}
	public BigDecimal getSoilmoisture_achie() {
		return soilmoisture_achie;
	}
	public void setSoilmoisture_achie(BigDecimal soilmoisture_achie) {
		this.soilmoisture_achie = soilmoisture_achie;
	}
	public BigDecimal getSoilmoisture_per() {
		return soilmoisture_per;
	}
	public void setSoilmoisture_per(BigDecimal soilmoisture_per) {
		this.soilmoisture_per = soilmoisture_per;
	}
	public BigDecimal getAfforestation_horticulture_target() {
		return afforestation_horticulture_target;
	}
	public void setAfforestation_horticulture_target(BigDecimal afforestation_horticulture_target) {
		this.afforestation_horticulture_target = afforestation_horticulture_target;
	}
	public BigDecimal getAfforestation_horticulture_achie() {
		return afforestation_horticulture_achie;
	}
	public void setAfforestation_horticulture_achie(BigDecimal afforestation_horticulture_achie) {
		this.afforestation_horticulture_achie = afforestation_horticulture_achie;
	}
	public BigDecimal getAfforestation_horticulture_per() {
		return afforestation_horticulture_per;
	}
	public void setAfforestation_horticulture_per(BigDecimal afforestation_horticulture_per) {
		this.afforestation_horticulture_per = afforestation_horticulture_per;
	}
	public BigDecimal getWater_harvest_target() {
		return water_harvest_target;
	}
	public void setWater_harvest_target(BigDecimal water_harvest_target) {
		this.water_harvest_target = water_harvest_target;
	}
	public BigDecimal getWater_harvest_achie() {
		return water_harvest_achie;
	}
	public void setWater_harvest_achie(BigDecimal water_harvest_achie) {
		this.water_harvest_achie = water_harvest_achie;
	}
	public BigDecimal getWater_harvest_per() {
		return water_harvest_per;
	}
	public void setWater_harvest_per(BigDecimal water_harvest_per) {
		this.water_harvest_per = water_harvest_per;
	}
	public BigDecimal getProtective_irrigation_target() {
		return protective_irrigation_target;
	}
	public void setProtective_irrigation_target(BigDecimal protective_irrigation_target) {
		this.protective_irrigation_target = protective_irrigation_target;
	}
	public BigDecimal getProtective_irrigation_per() {
		return protective_irrigation_per;
	}
	public void setProtective_irrigation_per(BigDecimal protective_irrigation_per) {
		this.protective_irrigation_per = protective_irrigation_per;
	}
	public BigDecimal getFarmer_benefitte_target() {
		return farmer_benefitte_target;
	}
	public void setFarmer_benefitte_target(BigDecimal farmer_benefitte_target) {
		this.farmer_benefitte_target = farmer_benefitte_target;
	}
	public BigDecimal getFarmer_benefitte_achie() {
		return farmer_benefitte_achie;
	}
	public void setFarmer_benefitte_achie(BigDecimal farmer_benefitte_achie) {
		this.farmer_benefitte_achie = farmer_benefitte_achie;
	}
	public BigDecimal getFarmer_benefitte_per() {
		return farmer_benefitte_per;
	}
	public void setFarmer_benefitte_per(BigDecimal farmer_benefitte_per) {
		this.farmer_benefitte_per = farmer_benefitte_per;
	}
	public BigDecimal getMandays_generated_target() {
		return mandays_generated_target;
	}
	public void setMandays_generated_target(BigDecimal mandays_generated_target) {
		this.mandays_generated_target = mandays_generated_target;
	}
	public BigDecimal getMandays_generated_achie() {
		return mandays_generated_achie;
	}
	public void setMandays_generated_achie(BigDecimal mandays_generated_achie) {
		this.mandays_generated_achie = mandays_generated_achie;
	}
	public BigDecimal getMandays_generated_per() {
		return mandays_generated_per;
	}
	public void setMandays_generated_per(BigDecimal mandays_generated_per) {
		this.mandays_generated_per = mandays_generated_per;
	}
	public BigDecimal getDegraded_rainfed_target() {
		return degraded_rainfed_target;
	}
	public void setDegraded_rainfed_target(BigDecimal degraded_rainfed_target) {
		this.degraded_rainfed_target = degraded_rainfed_target;
	}
	public BigDecimal getDegraded_rainfed_achie() {
		return degraded_rainfed_achie;
	}
	public void setDegraded_rainfed_achie(BigDecimal degraded_rainfed_achie) {
		this.degraded_rainfed_achie = degraded_rainfed_achie;
	}
	public BigDecimal getDegradedper() {
		return degradedper;
	}
	public void setDegradedper(BigDecimal degradedper) {
		this.degradedper = degradedper;
	}
	public BigDecimal getTotal_per() {
		return total_per;
	}
	public void setTotal_per(BigDecimal total_per) {
		this.total_per = total_per;
	}
	
	
	
}
