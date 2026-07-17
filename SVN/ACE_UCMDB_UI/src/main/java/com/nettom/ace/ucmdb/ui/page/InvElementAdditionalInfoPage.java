package com.nettom.ace.ucmdb.ui.page;

import java.util.List;

import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvAdditionalInformation;
import com.nettom.ace.ucmdb.domain.service.view.InvAdditionalInformationService;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.explorer.views.ElementAdditionalInformationView;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.data.provider.ListDataProvider;

public class InvElementAdditionalInfoPage extends HorizontalLayout {

	private static final long serialVersionUID = 1L;

	private static final String ALL = getTranslation("ucmdb.views.all");
	private static final String UNCATEGORIZED = getTranslation("ucmdb.views.Uncategorized");

	ElementAdditionalInformationView additionalInformationView;
	CategoryGridView categoryGridView;

	public InvElementAdditionalInfoPage(InvAdditionalInformationService service, PossibleNodeType possibleNodeType,
			String elementObjectId) {
		String elementId = "";
		if (elementObjectId != null) {
			NepObject object = UcmdbServices.getInstance().getVersionService().loadNepObject(possibleNodeType,
					elementObjectId, UcmdbConstantUtils.getSelectedVersionId());
			if (object != null) {
				elementId = object.getId();
			}
		}
		additionalInformationView = new ElementAdditionalInformationView(service, false, elementId, possibleNodeType);

		categoryGridView = new CategoryGridView(service, false, elementId, possibleNodeType);

		Predicate predicate = QInvAdditionalInformation.invAdditionalInformation.elementId.eq(elementId)
				.and(QInvAdditionalInformation.invAdditionalInformation.versionId
						.eq(UcmdbConstantUtils.getSelectedVersionId()));

		additionalInformationView.setFilter(predicate);
		categoryGridView.setUpClickListener(el -> {

			BooleanExpression predicates = QInvAdditionalInformation.invAdditionalInformation.versionId
					.eq(UcmdbConstantUtils.getSelectedVersionId());

			predicates = predicates.and(predicate);

			if (el.equals(ALL))
				predicates = (BooleanExpression) predicate;

			else if (el.equals(UNCATEGORIZED))
				predicates = predicates.and(QInvAdditionalInformation.invAdditionalInformation.category.isNull());
			else {
				predicates = predicates.and(QInvAdditionalInformation.invAdditionalInformation.category.eq(el));
			}

			additionalInformationView.setFilter(predicates);
		});

		additionalInformationView.getCrud().addSaveListener(listener_ -> {
			List<String> ls = additionalInformationView.getListCategory(listener_.getItem());
			ListDataProvider<String> dataProvider_ = new ListDataProvider<>(ls);
			categoryGridView.setDataProvider(dataProvider_);
		});

		additionalInformationView.getCrud().addDeleteListener(listener_ -> {
			List<String> ls = additionalInformationView.getListCategoryOnDelete(listener_.getItem());
			ListDataProvider<String> dataProvider_ = new ListDataProvider<>(ls);
			categoryGridView.setDataProvider(dataProvider_);
		});

		additionalInformationView.setAfterDeletionAction((item) -> {
			List<String> ls = additionalInformationView.getListCategoryOnDelete(item);
			ListDataProvider<String> dataProvider_ = new ListDataProvider<>(ls);
			categoryGridView.setDataProvider(dataProvider_);
		});

		setSizeFull();
		setSpacing(false);
		setPadding(false);

		additionalInformationView.setWidth("80%");
		categoryGridView.setWidth("20%");

		categoryGridView.setHeightFull();

		add(categoryGridView, additionalInformationView);
	}

	public static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}
}
