package com.nettom.ace.ucmdb.domain.model.transientinfo;

import java.io.Serializable;
import java.util.ArrayList;

public class TransientGroupLabels extends TransientBean implements Serializable{
	

	private static final long serialVersionUID = 1L;
	
	private boolean isSelected;
	private ArrayList<String> groupLabels = new ArrayList<String>();
	
	public String getGroupLabel() {
		String vide = "";
		if(groupLabels != null && groupLabels.isEmpty())
			return vide;
		else
			return (groupLabels.get(0) == null) ? vide : (String) groupLabels.get(0);
		
	}
	
	
	public void setGroupLabel(String groupLabel) {
		
		if(groupLabels == null)
			groupLabels = new ArrayList<>();
		
		if(!this.groupLabels.contains(groupLabel))
		{
			if(groupLabels.isEmpty())
				this.groupLabels.add(0, groupLabel);
			else
				this.groupLabels.add(groupLabel);
		}
	}
	
	public ArrayList<String> getGroupLabels() {		
		return groupLabels;
	}
	
	@SuppressWarnings("unchecked")
	public void setGroupLabels(ArrayList<String> labels) {
		if(labels != null)
			groupLabels = (ArrayList<String>) labels.clone();
		else
			groupLabels = null;
	}
	
	
	/*public void initGroupLabels(Set<Group> groups){
		ArrayList<String> list = new ArrayList<String>();
		if(groups != null)
		{
			Iterator<Group> it = groups.iterator();
			while (it.hasNext())
			{
				Group grp = (Group) it.next();
				list.add(grp.getDescription());
			}
		}
		setGroupLabels(list);
	}*/
	
	public boolean getIsSelected() {
		return isSelected;
	}
	
	
	public void setSelected(boolean isSelected) {
		this.isSelected = isSelected;
	}

}
