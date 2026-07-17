package com.nettom.ace.ucmdb.domain.model;

import java.awt.Color;
import java.util.UUID;

import javax.persistence.Column;
import javax.persistence.DiscriminatorColumn;
import javax.persistence.DiscriminatorType;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlTransient;

@Entity
@Table(name = "IMT_GROUP")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "is_project", discriminatorType = DiscriminatorType.INTEGER)
@DiscriminatorValue("0")
public class Group extends Followed implements NptObject<Group> /**play the double role CacheEntity and PersistentEntity*/{
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	// Fields
	private String color;
	private String description;
	private String versionId;
	private Integer linewidth;
	private Integer lineStroke;
	
	
	// Constructors
	
	/** default constructor */
	public Group() {
	}
	
	/** minimal constructor */
	public Group(String id) {
		this.id = id;
	}
	
	// Property accessors
	@Id
	@Column(name = "GroupID", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "Color", length = 200)
	public String getColor() {
		return this.color;
	}
	
	
	
	public void setColor(String color) {
		this.color = color;
	}
	
	
	
	@Column(name = "Description", length = 200)
	public String getDescription() {
		return this.description;
	}
	
	public void setDescription(String description) {
		this.description = description;
	}
	
	@Column(name = "linewidth", nullable = false)
	public Integer getLineWidth() {
		return this.linewidth;
	}
	
	public void setLineWidth(Integer linewidth) {
		this.linewidth = linewidth;
	}
	
	@Column(name = "VersionID")
	public String getVersionId() {
		return this.versionId;
	}
	
	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	
	@Column(name = "linestroke", nullable = false)
	public Integer getLineStroke() {
		return lineStroke;
	}
	
	public void setLineStroke(Integer lineStroke) {
		this.lineStroke = lineStroke;
	}
	
	@Override
	@Transient
	@XmlTransient
	public String getID_NPT() {		
		return String.valueOf(getId());
	}
		
	@Override
	@Transient
	@XmlTransient
	public Group getNptView() {
		return this;
	}
	
	@Override
	public String toString() {		
		return getName();
	}
	

	@Transient
	@XmlTransient
	public String getName() {		
		return getDescription();
	}
	
	@Override
	public int compareTo(Object o) {
		return toString().compareTo(o.toString());
	}
	
	@Transient
	@XmlTransient
	public String getGroupLabel() {
		return getDescription();
	}
	
	@Transient
	@XmlTransient
	public Color getGroupColor() {
		return Group.toColorFromString(getColor());
	}
	
	public static String toStringFromColor(Color c){
		Color color = c;
		if(color == null)
			color = Color.WHITE;
		return color.getRed() + "_" + color.getGreen() + "_" + color.getBlue();
	}
	
	public static Color toColorFromString(String strColor){
		if(strColor == null)
			return Color.WHITE;
		
		try
		{
			String[] rgb = strColor.toLowerCase().trim().split("_");
			int red = Integer.parseInt(rgb[0]);
			int green = Integer.parseInt(rgb[1]);
			int blue = Integer.parseInt(rgb[2]);
			return new Color(red, green, blue);
		}
		catch(Exception e)
		{
			return Color.WHITE;
		}
	}
	
	
	public static Group newInstance(String versionId, String label, Color col, int lineWidth, int lineStroke) {		
		Group grpView = new Group();
		grpView.setId(UUID.randomUUID().toString().replaceAll("-", "").toUpperCase());
		grpView.setDescription(label);
		grpView.setColor(Group.toStringFromColor(col));
		grpView.setVersionId(versionId);
		grpView.setLineStroke(lineStroke);
		grpView.setLineWidth(lineWidth);
		return grpView;
	}


	@Override
	@Transient
	public String getEntryName() {
		return getName();
	}
	
	@Override
	@Transient
	public String getNptName() {
		return getName();
	}
	
	

}