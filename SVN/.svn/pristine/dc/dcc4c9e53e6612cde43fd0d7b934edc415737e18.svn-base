package com.nettom.ace.ucmdb.domain.service.common;

import java.util.ArrayList;
import java.util.List;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.ImporterNeType.NeTypes;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.customer.data.element.ElementRsvp;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.UserDemandsTrafficTypes;
import com.nettom.ace.ucmdb.domain.model.network.threeg.Router;
import com.nettom.ace.ucmdb.domain.model.rsvp.Rsvp;
import com.nettom.ace.ucmdb.domain.service.RouterService;
import com.nettom.ace.ucmdb.domain.service.RsvpService;

public class RSVPServerCsvHandler extends ServerCsvHandler {

	private RouterService routerService;
	private RsvpService rsvpService;

	public RSVPServerCsvHandler(Attribute[] attribute, String versionId, RsvpService rsvpService,
			RouterService routerService) {
		super(attribute, versionId);

		this.rsvpService = rsvpService;
		this.routerService = routerService;
	}

	@Override
	public void line(Object object, int lineNumber) {
		String[] cols = new String[0];

		if (object instanceof ElementRsvp)
			cols = buildValues((ElementRsvp) object);

		line(cols, lineNumber);
	}

	protected String[] buildValues(ElementRsvp element) {
		String[] cols = new String[5];

		cols[0] = strValue(element.getRsvpObjectId());
		cols[1] = strValue(element.getSourceObjectId());
		cols[2] = strValue(element.getDestinationObjectId());
		cols[3] = strValue(element.getFlowType());
		cols[4] = strValue(element.getFlowLoad());

		if (attribute == null || attribute.length == 0) {
			attribute = new Attribute[5];

			for (int i = 0; i < attribute.length; i++) {
				attribute[i] = new Attribute("");
				attribute[i].setCol(i);
			}
		}

		return cols;
	}

	@Override
	public void line(String[] _cols, int _lineNumber) {
		super.line(_cols, _lineNumber);

		if (valueTab != null) {
			try {
				String rsvpObjectId = valueTab[0];
				String sourceObjectId = valueTab[1];
				String destinationObjectId = valueTab[2];
				String flowType = valueTab[3];
				String flowLoad = valueTab[4];
				// String route = valueTab[5];

				StringBuffer message = new StringBuffer();
				boolean result = true;
				boolean isOk = true;

				try {
					testRsvp(rsvpObjectId, sourceObjectId, destinationObjectId, flowType, flowLoad);
				} catch (UcmdbException e) {

					isOk = false;
					message.append(e.getMessage());
					addError(e.getMessage(), NeTypes.RSVP, e.getCat());
				}
				result = isOk && test(rsvpObjectId, rsvpObjectId, message);

				if (!result && isOk)
					addError("error.handler.rsvp.alreadyExist", Category.NE_AlREADY_EXIST, _lineNumber, rsvpObjectId,
							rsvpObjectId);

				if (result) {
//					buffer.append(message.toString());
//				else {
					List<String> rvp = new ArrayList<String>();
					rvp.add(0, rsvpObjectId);
					rvp.add(1, sourceObjectId);
					rvp.add(2, destinationObjectId);
					rvp.add(3, flowType);
					rvp.add(4, flowLoad);
					lineList.add(rvp);
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}

	@Override
	public void endDocument() {
		if (lineList.size() != 0) {
			try {
				for (int i = 0; i < lineList.size(); i++) {
					List<String> line = lineList.get(i);

					if (line != null) {
						try {
							String rsvpObjectId = line.get(0);
							String sourceObjectId = line.get(1);
							String destinationObjectId = line.get(2);

							UserDemandsTrafficTypes flowType = UserDemandsTrafficTypes.demandValueOf(line.get(3));
							Float flowLoad = Float.parseFloat(line.get(4));

							// get router source & router destination
							Router source = routerService.findByVersionIdAndElementId(versionId, sourceObjectId);
							Router destination = routerService.findByVersionIdAndElementId(versionId,
									destinationObjectId);

							String errorMessage = null;

							if (source == null)
								errorMessage = UcmdbI18nManager.getTextParam("exception.rsvp.router.notFound",
										sourceObjectId);
							if (destination == null)
								errorMessage = UcmdbI18nManager.getTextParam("exception.rsvp.destination.notFound",
										destinationObjectId);

							if (errorMessage != null) {
								UcmdbException e = new UcmdbException(errorMessage);
								e.setCat(Category.MISSING_NETWORK_ELEMENT);
								throw e;
							}

							Rsvp rsvp = rsvpService.findByVersionIdAndObjectId(versionId, rsvpObjectId);

							rsvp = new Rsvp();
							rsvp.setFlowLoad(flowLoad);
							rsvp.setObjectId(rsvpObjectId);
							rsvp.setRouter(source.getId());
							rsvp.setDestination(destination.getId());
							rsvp.setFlowType(flowType);

							rsvpService.saveRsvp(rsvp, versionId);
						} catch (UcmdbException e) {
							addError(e.getMessage(), NeTypes.VPN, e.getCat());
						}
					}
				}
			} catch (Exception e) {
				throw new RuntimeException(e);
			}
		}

		if (!getErrorList().isEmpty() && getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
	}

	public void testRsvp(String objectId, String sourceObjectId, String destinationObjectId, String flowType,
			String flowLoad) throws UcmdbException {
		String message = UcmdbI18nManager.getTextParam("exception.rsvp.missing.data", objectId);
		boolean added = true;
		Category cat = null;

		if (objectId != null && objectId.length() > 100) {
			message += "\n" + UcmdbI18nManager.getText("exception.rsvp.id.less.characters");
			cat = Category.LESS_CHARACTTERS;
			added = false;
		}

		if (sourceObjectId == null || sourceObjectId.isEmpty()) {
			message += "\n" + UcmdbI18nManager.getText("exception.rsvp.sourceNodeId.notNull");
			cat = Category.MUST_BE_NOT_NULL;
			added = false;
		} else if (sourceObjectId.length() > 100) {
			message += "\n" + UcmdbI18nManager.getText("exception.rsvp.sourceNodeId.less.characters");
			cat = Category.LESS_CHARACTTERS;
			added = false;
		}

		if (destinationObjectId == null || destinationObjectId.isEmpty()) {
			message += "\n" + UcmdbI18nManager.getText("exception.rsvp.destinationNodeId.notNull");
			cat = Category.MUST_BE_NOT_NULL;
			added = false;
		} else if (destinationObjectId.length() > 100) {
			message += "\n" + UcmdbI18nManager.getText("exception.rsvp.destinationNodeId.less.characters");
			cat = Category.LESS_CHARACTTERS;
			added = false;
		}

		if (flowType == null || flowType.isEmpty()) {
			message += "\n" + UcmdbI18nManager.getText("exception.rsvp.flowType.notNull");
			cat = Category.MUST_BE_NOT_NULL;
			added = false;
		} else if (UserDemandsTrafficTypes.demandValueOf(flowType).equals(UserDemandsTrafficTypes.UNKNOWN)) {
			message += "\n" + UcmdbI18nManager.getText("exception.rsvp.flowType.unknown");
			cat = Category.UNKNOUWN_FLOW_TYPE;
			added = false;
		}

		if (flowLoad == null || flowLoad.isEmpty()) {
			message += "\n" + UcmdbI18nManager.getText("exception.rsvp.flowLoad.notNull");
			cat = Category.MUST_BE_NOT_NULL;
			added = false;
		} else {
			try {
				Float.parseFloat(flowLoad);
			} catch (NumberFormatException e) {
				message += "\n" + UcmdbI18nManager.getText("exception.rsvp.flowLoad.wrongFormat");
				cat = Category.FLOW_LOAD_WRONG_FORMAT;
				added = false;
			}
		}

		if (!added) {
			UcmdbException e = new UcmdbException(message);
			e.setCat(cat);
			throw e;
		}
	}
}