package com.nettom.ace.ucmdb.ui.form;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMss;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;

public class MiscellaneousForm extends AbstractAceElementEditComponent<InvMss>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 6492711359976742377L;
	public static final String SOFTWARE_VERSION = getTranslation("ucmdb.form.mss.software-version");
	public static final String COUNTRY_CODE = getTranslation("ucmdb.form.mss.country-code");
	public static final String NETWORK_CODE = getTranslation("ucmdb.form.mss.network-code");
	public static final String INTERNATIONAL_PREFIX = getTranslation("ucmdb.form.mss.iPrefix");
	public static final String NATIONAL_PREFIX = getTranslation("ucmdb.form.mss.nPrefix");
	public static final String NUMBER_RANGE = getTranslation("ucmdb.form.mss.numberRange");
	public static final String NUMBER_OF_SUBSCRIBERS = getTranslation("ucmdb.form.mss.nbSubscirbers");
	private static final String ACCEPTED_VALUE = getTranslation("ucmdb.form.mss.accepted-value");
	
	
	
	private TextField txtSoftwareVersion;
	private TextField txtMssRange;// MSS Number Range e.g:Handover : 931005000-931005099
	
	private IntegerField txtICountryCode;// e.g 961
	private IntegerField txtINetworkCode;// e.g 03
	private IntegerField txtIIPrefix; // International Prefix
	private IntegerField txtINPrefix; // National Prefix
	private IntegerField txtISubscribers; // # of Subscribers
	
	
	public MiscellaneousForm(String elementObjectId, PossibleNodeType possibleNodeType) {
		super(UcmdbServices.getInstance().getInvMssService(), elementObjectId, possibleNodeType);
		
		txtSoftwareVersion = new TextField(SOFTWARE_VERSION);
		txtMssRange = new TextField(COUNTRY_CODE);
		txtICountryCode = new IntegerField(NETWORK_CODE);
		txtINetworkCode = new IntegerField(INTERNATIONAL_PREFIX);
		txtIIPrefix = new IntegerField(NATIONAL_PREFIX);
		txtINPrefix = new IntegerField(NUMBER_RANGE);
		txtISubscribers = new IntegerField(NUMBER_OF_SUBSCRIBERS);
		
		txtSoftwareVersion.setWidthFull();
		txtMssRange.setWidthFull();
		txtICountryCode.setWidthFull();
		txtINetworkCode.setWidthFull();
		txtIIPrefix.setWidthFull();
		txtINPrefix.setWidthFull();
		txtISubscribers.setWidthFull();
		
		
		invElementBinder.forField(txtSoftwareVersion).bind(InvMss::getSoftwareVersion, InvMss::setSoftwareVersion);
		invElementBinder.forField(txtMssRange).bind(InvMss::getMssRange, InvMss::setMssRange);
		invElementBinder.forField(txtICountryCode)
				.withValidator(value -> value == null || (value >= 0 && value <= 100000), ACCEPTED_VALUE)
				.bind(InvMss::getCountryCode, InvMss::setCountryCode);
		invElementBinder.forField(txtINetworkCode)
				.withValidator(value -> value == null || (value >= 0 && value <= 100000), ACCEPTED_VALUE)
				.bind(InvMss::getCountryCode, InvMss::setCountryCode);
		invElementBinder.forField(txtIIPrefix)
				.withValidator(value -> value == null || (value >= 0 && value <= 100000), ACCEPTED_VALUE)
				.bind(InvMss::getCountryCode, InvMss::setCountryCode);
		invElementBinder.forField(txtINPrefix)
				.withValidator(value -> value == null || (value >= 0 && value <= 100000), ACCEPTED_VALUE)
				.bind(InvMss::getCountryCode, InvMss::setCountryCode);
		invElementBinder.forField(txtISubscribers)
				.withValidator(value -> value == null || (value >= 0 && value <= 100000), ACCEPTED_VALUE)
				.bind(InvMss::getCountryCode, InvMss::setCountryCode);
		
		
		elementPropertiesformLayout.add(txtSoftwareVersion);
		elementPropertiesformLayout.add(txtMssRange);
		elementPropertiesformLayout.add(txtICountryCode);
		elementPropertiesformLayout.add(txtINetworkCode);
		elementPropertiesformLayout.add(txtIIPrefix);
		elementPropertiesformLayout.add(txtINPrefix);
		elementPropertiesformLayout.add(txtISubscribers);

	}

	public InvMss getInvMss() {
		return editedElement;
	}

	

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.MSS;
	}

	@Override
	public boolean includeMap() {
		return false;
	}

	@Override
	protected InvMss loadElement(String elementObjectId) {
		if (elementObjectId != null) {
			editedElement = UcmdbServices.getInstance().getInvMssService().findByObjectIdAndVersionId(elementObjectId,
					getSelectedVersionId());
		}
		invElementBinder = new Binder<InvMss>();
		invElementBinder.setBean(editedElement);
		return editedElement;

	}

	@Override
	protected void saveAction() throws UcmdbException {
	    if (invElementBinder.isValid()) {
	        invElementBinder.writeBeanIfValid(editedElement);
	        UcmdbServices.getInstance().getMssService().saveMiscellaneousMss(editedElement, getSelectedVersionId());
	    }
	}

	public void setInvMss(InvMss invMss) {
		this.editedElement = invMss;
	}


}
