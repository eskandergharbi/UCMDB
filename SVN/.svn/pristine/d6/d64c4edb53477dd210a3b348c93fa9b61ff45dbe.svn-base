package com.nettom.ace.ucmdb.ui.explorer.views;

import com.nettom.ace.ucmdb.domain.model.view.network.InvCCInformation;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvCCInformation;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.QInvBts;
import com.nettom.ace.ucmdb.domain.service.view.InvCCInformationService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.csvimport.containers.CCInformationCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;

//@Route(value = "cc-information", layout = InventoryLayout.class)
public class CCInformationView extends GenericEntityCrudView<InvCCInformation, String> {

	private static final long serialVersionUID = 6914734718536103587L;

	protected static final String INSERT_DATE = getTranslation("ucmdb.view.nodeb.insert.date.report");
	protected static final String CHANGE_DATE = getTranslation("ucmdb.view.nodeb.change.date.report");

	public CCInformationView(InvCCInformationService service) {
		super(QInvCCInformation.invCCInformation, service);
		exportItem(UcmdbActionConst.EXPORT_CC_INFORMATION);
		addButtons();
	}

	@Override
	protected void setupGrid() {
		super.setupGrid();

		addLocaleDateColumn(InvCCInformation::getInsertDate, "insertDate", INSERT_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvBts.invBts.insertdate);
		addLocaleDateColumn(InvCCInformation::getChangeDate, "changeDate", CHANGE_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvBts.invBts.changedate);

		exportItem("EXPORT_CC_INFORMATION");
	}

	@Override
	protected void addButtons() {
		addImportCsvButton(CCInformationCsvImportContainer.class);
		super.addButtons();
	}
	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.CC_INFORMATION_SHOW_REPORT);
	}
}
