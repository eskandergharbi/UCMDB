package com.nettom.ace.ucmdb.domain.model.transientinfo;

import java.util.TreeMap;

import com.nettom.ace.ucmdb.domain.model.network.gsm.GsmCell;
import com.nettom.ace.ucmdb.domain.model.network.threeg.RegistrationArea;
import com.nettom.ace.ucmdb.domain.model.network.threeg.ServiceArea;
import com.nettom.ace.ucmdb.domain.model.network.threeg.ThreeGCarrier;
import com.nettom.ace.ucmdb.domain.model.network.threeg.ThreeGCell;
import com.nettom.ace.ucmdb.domain.model.network.threeg.ThreeGLocationArea;
import com.nettom.ace.ucmdb.domain.model.network.threeg.ThreeGRoutingArea;

/**
 * @author majouz
 *
 */
public class TransientThreegCell extends TransientBean {

	private static final long serialVersionUID = 1L;
	
	private ThreeGLocationArea lacBean;
	private ThreeGRoutingArea racBean;
	private ServiceArea sacBean;
	private RegistrationArea uraBean;
	
	private TreeMap<String, ThreeGCell> threegneighbours = new TreeMap<String, ThreeGCell>();
	private TreeMap<String, Double> threeghandOver = new TreeMap<String, Double>();
	
	private TreeMap<String, GsmCell> gsmneighbours = new TreeMap<String, GsmCell>();
	private TreeMap<String, Double> gsmhandOver = new TreeMap<String, Double>();
	private transient TreeMap<String, ThreeGCarrier> threegCarrierMap = new TreeMap<String, ThreeGCarrier>();

	
	public TreeMap<String, Double> getThreeghandOver() {
		return threeghandOver;
	}
	
	public void setThreeghandOver(TreeMap<String, Double> threeghandOver) {
		this.threeghandOver = threeghandOver;
	}
	
	public TreeMap<String, GsmCell> getGsmneighbours() {
		return gsmneighbours;
	}
	
	public void setGsmneighbours(TreeMap<String, GsmCell> gsmneighbours) {
		this.gsmneighbours = gsmneighbours;
	}
	
	public TreeMap<String, Double> getGsmhandOver() {
		return gsmhandOver;
	}
	
	public void setGsmhandOver(TreeMap<String, Double> gsmhandOver) {
		this.gsmhandOver = gsmhandOver;
	}
	
	public TreeMap<String, ThreeGCell> getThreegneighbours() {
		return threegneighbours;
	}

	public void setThreegneighbours(TreeMap<String, ThreeGCell> threegneighbours) {
		this.threegneighbours = threegneighbours;
	}
	
	public ThreeGLocationArea getLacBean() {
		return lacBean;
	}
	
	public void setLacBean(ThreeGLocationArea lacBean) {
		this.lacBean = lacBean;	
	}
	
	public ThreeGRoutingArea getRacBean() {
		return racBean;
	}
	
	public void setRacBean(ThreeGRoutingArea racBean) {
		this.racBean = racBean;
	}
	
	
	public void add2GNeighbour(GsmCell cell, double hoValue) {
		
		gsmhandOver.put(cell.getID_NPT(), hoValue);
		gsmneighbours.put(cell.getID_NPT(), cell);
		
	}
	
	public void add3GNeighbour(ThreeGCell cell, double hoValue) {
		
		threeghandOver.put(cell.getID_NPT(), hoValue);
		threegneighbours.put(cell.getID_NPT(), cell);
		
	}
	
	public TreeMap<String, ThreeGCarrier> getThreegCarrierMap() {
		return threegCarrierMap;
	}
	
	public void setThreegCarrierMap(TreeMap<String, ThreeGCarrier> threegCarrierMap) {
		this.threegCarrierMap = threegCarrierMap;
	}
	
	
	public void setSacBean(ServiceArea sacBean) {
		this.sacBean = sacBean;
	}
	
	public ServiceArea getSacBean() {
		return sacBean;
	}
	
	public void setUraBean(RegistrationArea uraBean) {
		this.uraBean = uraBean;
	}
	
	public RegistrationArea getUraBean() {
		return uraBean;
	}
	
	public int getNbOfCarriers() {
		return threegCarrierMap != null ? threegCarrierMap.size() : 0;
	}

}