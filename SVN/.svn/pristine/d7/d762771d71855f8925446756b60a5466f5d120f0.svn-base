package com.nettom.ace.ucmdb.domain.jasperreports;

/**
 * DynamicReports - Free Java reporting library for creating reports dynamically
 *
 * Copyright (C) 2010 - 2014 Ricardo Mariaca
 * http://www.dynamicreports.org
 *
 * This file is part of DynamicReports.
 *
 * DynamicReports is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Lesser General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * DynamicReports is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public License
 * along with DynamicReports. If not, see <http://www.gnu.org/licenses/>.
 */



import static net.sf.dynamicreports.report.builder.DynamicReports.cmp;
import static net.sf.dynamicreports.report.builder.DynamicReports.report;
import static net.sf.dynamicreports.report.builder.DynamicReports.stl;
import static net.sf.dynamicreports.report.builder.DynamicReports.tableOfContentsCustomizer;
import static net.sf.dynamicreports.report.builder.DynamicReports.template;

import java.awt.Color;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Locale;

import com.nettom.ace.ucmdb.domain.model.network.TelecomNodeBean;

import net.sf.dynamicreports.jasper.builder.JasperReportBuilder;
import net.sf.dynamicreports.report.base.expression.AbstractValueFormatter;
import net.sf.dynamicreports.report.builder.ReportTemplateBuilder;
import net.sf.dynamicreports.report.builder.column.TextColumnBuilder;
import net.sf.dynamicreports.report.builder.component.ComponentBuilder;
import net.sf.dynamicreports.report.builder.datatype.BigDecimalType;
import net.sf.dynamicreports.report.builder.style.SimpleStyleBuilder;
import net.sf.dynamicreports.report.builder.style.StyleBuilder;
import net.sf.dynamicreports.report.builder.tableofcontents.TableOfContentsCustomizerBuilder;
import net.sf.dynamicreports.report.constant.HorizontalAlignment;
import net.sf.dynamicreports.report.constant.VerticalAlignment;
import net.sf.dynamicreports.report.definition.ReportParameters;

/**
 * @author Ricardo Mariaca (r.mariaca@dynamicreports.org)
 */
public class Templates {
	public static final StyleBuilder rootStyle;
	public static final StyleBuilder boldStyle;
	public static final StyleBuilder italicStyle;
	public static final StyleBuilder boldCenteredStyle;
	public static final StyleBuilder bold12CenteredStyle;
	public static final StyleBuilder bold18CenteredStyle;
	public static final StyleBuilder bold22CenteredStyle;
	public static final StyleBuilder columnStyle;
	public static final StyleBuilder whiteValuesColumnStyle;
	public static final StyleBuilder columnTitleStyle;
	public static final StyleBuilder groupStyle;
	public static final StyleBuilder subtotalStyle;
	
	public static final StyleBuilder title2Style;
	public static final StyleBuilder simpleWhiteTitleStyle;
	public static final StyleBuilder simpleColorTitleStyle;
	
	public static final ReportTemplateBuilder reportTemplate;
	public static final ReportTemplateBuilder blancValuesTemplate;
	public static final CurrencyType currencyType;
	//public static final ComponentBuilder<?, ?> dynamicReportsComponent;
	public static final ComponentBuilder<?, ?> footerComponent;
	public static StyleBuilder columnBorderStyle;
	public static SimpleStyleBuilder highlightRowStyle;
	public static  SimpleStyleBuilder oddRowStyle;
	

	static {
		highlightRowStyle = stl.simpleStyle().setBackgroundColor(new Color(191, 219, 227));
		rootStyle           = stl.style().setPadding(2);
		boldStyle           = stl.style(rootStyle).bold();
		italicStyle         = stl.style(rootStyle).italic();
		boldCenteredStyle   = stl.style(boldStyle)
		                         .setAlignment(HorizontalAlignment.CENTER, VerticalAlignment.MIDDLE);
		bold12CenteredStyle = stl.style(boldCenteredStyle)
		                         .setFontSize(12);
		bold18CenteredStyle = stl.style(boldCenteredStyle)
		                         .setFontSize(18);
		bold22CenteredStyle = stl.style(boldCenteredStyle)
                             .setFontSize(22);
		columnStyle         = stl.style(rootStyle).setVerticalAlignment(VerticalAlignment.MIDDLE);
		
		whiteValuesColumnStyle = stl.style(rootStyle).setBorder(stl.penThin()).setVerticalAlignment(VerticalAlignment.MIDDLE).setBackgroundColor(new Color(255, 255, 255));
		columnTitleStyle = stl.style(boldCenteredStyle).setBorder(stl.pen1Point()).setBackgroundColor(new Color(21, 186, 232));
		
		groupStyle          = stl.style(boldStyle)
		                         .setHorizontalAlignment(HorizontalAlignment.LEFT);
		subtotalStyle       = stl.style(boldStyle)
		                         .setTopBorder(stl.pen1Point());
		title2Style = stl.style(boldStyle).setFontSize(14);
		simpleWhiteTitleStyle = stl.style().setBackgroundColor(new Color(255, 255, 255));
		simpleColorTitleStyle = stl.style().bold().setBackgroundColor(new Color(21, 186, 232));
		
		StyleBuilder crosstabGroupStyle      = stl.style(columnTitleStyle);
		StyleBuilder crosstabGroupTotalStyle = stl.style(columnTitleStyle)
		                                          .setBackgroundColor(new Color(170, 170, 170));
		StyleBuilder crosstabGrandTotalStyle = stl.style(columnTitleStyle)
		                                          .setBackgroundColor(new Color(140, 140, 140));
		StyleBuilder crosstabCellStyle       = stl.style(columnStyle)
		                                          .setBorder(stl.pen1Point());

		TableOfContentsCustomizerBuilder tableOfContentsCustomizer = tableOfContentsCustomizer()
			.setHeadingStyle(0, stl.style(rootStyle).bold());

		columnBorderStyle = stl.style(Templates.columnStyle).setBorder(stl.penThin());
		
		reportTemplate = template()
		                   .setLocale(Locale.ENGLISH)
		                   .setColumnStyle(columnStyle)
		                   .setColumnTitleStyle(columnTitleStyle)
		                   .setGroupStyle(groupStyle)
		                   .setGroupTitleStyle(groupStyle)
		                   .setSubtotalStyle(subtotalStyle)
		                   .highlightDetailEvenRows()
		                   .crosstabHighlightEvenRows()
		                   .setCrosstabGroupStyle(crosstabGroupStyle)
		                   .setCrosstabGroupTotalStyle(crosstabGroupTotalStyle)
		                   .setCrosstabGrandTotalStyle(crosstabGrandTotalStyle)
		                   .setCrosstabCellStyle(crosstabCellStyle)
		                   .setTableOfContentsCustomizer(tableOfContentsCustomizer);
		blancValuesTemplate = template()
				.setLocale(Locale.ENGLISH)
                .setColumnStyle(whiteValuesColumnStyle)
                .setColumnTitleStyle(columnTitleStyle);
                
		currencyType = new CurrencyType(); 

		footerComponent = cmp.pageNumber().setStyle(stl.style(boldCenteredStyle))
		                     .setStyle(
		                     	stl.style(boldCenteredStyle)
		                     	   .setTopBorder(stl.pen1Point()));
	}

	/**
	 * Creates custom component which is possible to add to any report band component
	 */
	public static ComponentBuilder<?, ?> createTitleComponent(String label) {
		return cmp.horizontalList()
		        .add(
		        	cmp.text(label).setStyle(bold18CenteredStyle).setHorizontalAlignment(HorizontalAlignment.LEFT))
		        .newRow()
		        .add(cmp.line())
		        .newRow()
		        .add(cmp.verticalGap(10));
	}

	public static CurrencyValueFormatter createCurrencyValueFormatter(String label) {
		return new CurrencyValueFormatter(label);
	}

	public static class CurrencyType extends BigDecimalType {
		private static final long serialVersionUID = 1L;

		@Override
		public String getPattern() {
			return "$ #,###.00";
		}
	}

	private static class CurrencyValueFormatter extends AbstractValueFormatter<String, Number> {
		private static final long serialVersionUID = 1L;

		private String label;

		public CurrencyValueFormatter(String label) {
			this.label = label;
		}

		@Override
		public String format(Number value, ReportParameters reportParameters) {
			return label + currencyType.valueToString(value, reportParameters.getLocale());
		}
	}
	
	public static ComponentBuilder<?, ?> createfooterWithText(String text)
	{
		return cmp.verticalList(cmp.text(text), cmp.pageNumber().setStyle(stl.style(boldCenteredStyle)))
				  .setStyle(stl.style(boldCenteredStyle).setTopBorder(stl.penDotted()));
	}
	
	public static ComponentBuilder<?, ?> createfooterWithText(String nodeName, String nodeType)
	{
		String nodeNameAndType = nodeType + "	" + nodeName;
		return cmp.verticalList(cmp.text(nodeNameAndType), cmp.pageNumber().setStyle(stl.style(boldCenteredStyle)))
				  .setStyle(stl.style(boldCenteredStyle).setTopBorder(stl.penDotted()));
	}

	public static ComponentBuilder<?, ?> createTitle2Component(String titleShelfReport) {
	    return cmp.text(titleShelfReport).setStyle(Templates.title2Style.setBorder(stl.penThin()).setAlignment(HorizontalAlignment.CENTER, VerticalAlignment.MIDDLE));
    }
	
	public static ComponentBuilder<?,?> createSimpleWhiteTitleComponent(String title) {
	    return cmp.text(title).setStyle(Templates.simpleWhiteTitleStyle.setBorder(stl.penThin()).setAlignment(HorizontalAlignment.CENTER, VerticalAlignment.MIDDLE));
	}
	
	public static ComponentBuilder<?,?> createSimpleColorTitleComponent(String title) {
		return cmp.text(title).setStyle(Templates.simpleColorTitleStyle.setBorder(stl.penThin()).setAlignment(HorizontalAlignment.CENTER, VerticalAlignment.MIDDLE));
	}
	
	/*public static JasperReportBuilder createVrfSubreport(NodeCommissioningReportModel reportModel) {
		String interfaceS = UcmdbI18nManager.getText("window.commisionningReport.report.interfaceConfig.interface");
		String vrfName = I18nManager.getText("window.commisionningReport.report.interfaceConfig.vrfName");
		String rd = I18nManager.getText("window.commisionningReport.report.interfaceConfig.rd");
		String vrfTitle = I18nManager.getText("window.commisionningReport.report.interfaceConfig.VRF.title");
		
		Collection<VRFInfo> vrfInfos = reportModel.getVrfInfos();
		
		TextColumnBuilder<String> interfaceCol = col.column(interfaceS, "vrfInterface", type.stringType()).setHorizontalAlignment(HorizontalAlignment.LEFT);
		TextColumnBuilder<String> vrfNameCol = col.column(vrfName, "vrfName", type.stringType()).setHorizontalAlignment(HorizontalAlignment.LEFT);
		TextColumnBuilder<String> rdCol = col.column(rd, "rd", type.stringType()).setHorizontalAlignment(HorizontalAlignment.LEFT);
		 
		LinkedHashSet<TextColumnBuilder<?>> columns = new LinkedHashSet<TextColumnBuilder<?>>();
		columns.add(interfaceCol);
		columns.add(vrfNameCol);
		columns.add(rdCol);
		return createReport(vrfTitle, vrfInfos, columns);
	}
	*/
	public static JasperReportBuilder createReport(String title, Collection<? extends Object> ds, LinkedHashSet<TextColumnBuilder<? extends Object>> columns){
		JasperReportBuilder report = report()
				.setColumnStyle(Templates.columnBorderStyle)
				.setColumnTitleStyle(Templates.columnTitleStyle)
				.setDetailEvenRowStyle(Templates.highlightRowStyle)
		        .highlightDetailEvenRows()
		        .setDataSource(ds);
		
		for(TextColumnBuilder<?> column : columns)
			report.columns(column);
		
		if(title!=null)
			report.title(Templates.createTitle2Component(title));
		
		return report;
	}
	
	public static ComponentBuilder<?, ?> createTitleReport(TelecomNodeBean<?> node)
	{
		String nodeNameAndType = node.getNptName() + " Route Report";		
		return cmp.horizontalList()
		        .add(cmp.text(nodeNameAndType)
		        .setStyle(bold18CenteredStyle)
		        .setHorizontalAlignment(HorizontalAlignment.LEFT))
		        .newRow()
		        .add(cmp.line())
		        .newRow()
		        .add(cmp.verticalGap(10));
	}
}