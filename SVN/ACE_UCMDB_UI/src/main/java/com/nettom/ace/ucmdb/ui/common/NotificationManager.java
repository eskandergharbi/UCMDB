package com.nettom.ace.ucmdb.ui.common;

/* Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 * 
 *      http://www.apache.org/licenses/LICENSE-2.0
 * 
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

import java.io.Serializable;
import java.text.MessageFormat;

import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.vaadin.flow.component.Text;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.Notification.Position;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.spring.annotation.SpringComponent;

@SpringComponent
public class NotificationManager implements Serializable {

	private static final long serialVersionUID = 7520422915233716977L;

	private static NotificationManager instance;
	private static Notification notification;
	public static NotificationManager getInstance() {
		if (instance == null)
			instance = new NotificationManager();
		return instance;
	}

	public static void showErrorNotification(String captionKey, String description) {
		createCustomNotication(UcmdbI18NProvider.getTranslation(captionKey), description, NotificationVariant.LUMO_ERROR,
				VaadinIcon.WARNING.create());
	}

	public static void showErrorNotification(String captionKey, Exception exception) {
		createCustomNotication(UcmdbI18NProvider.getTranslation(captionKey), exception.getMessage(), NotificationVariant.LUMO_ERROR,
				VaadinIcon.WARNING.create());
	}

	public static void showWarningNotification(String captionKey, String descriptionKey) {
		createCustomNotication(UcmdbI18NProvider.getTranslation(captionKey), UcmdbI18NProvider.getTranslation(descriptionKey),
				NotificationVariant.LUMO_ERROR, VaadinIcon.EXCLAMATION.create());
	}

	public static void showWarningNotification(String captionKey, String descriptionKey, Object... params) {
		Notification
				.show(UcmdbI18NProvider.getTranslation(captionKey) + "<br/>"
						+ MessageFormat.format(UcmdbI18NProvider.getTranslation(descriptionKey), params))
				.addThemeVariants(NotificationVariant.LUMO_ERROR);
	}

	public static void showInformationNotification(String i18nKey) {
		removeAll();
		createCustomNotication(UcmdbI18NProvider.getTranslation(i18nKey), "", NotificationVariant.LUMO_SUCCESS,
				VaadinIcon.INFO_CIRCLE.create());
	}

	public static void showInformationNotification(String captionKey, String descriptionKey) {
		createCustomNotication(UcmdbI18NProvider.getTranslation(captionKey), UcmdbI18NProvider.getTranslation(descriptionKey),
				NotificationVariant.LUMO_SUCCESS, VaadinIcon.INFO_CIRCLE.create());
	}

	public static void showInformationNotification(String i18nKey,Integer duration, Object... params) {
		int dur=3000;
		if(duration!=null)
			dur=duration.intValue();
		Notification.show(MessageFormat.format(UcmdbI18NProvider.getTranslation(i18nKey), params), dur, Position.BOTTOM_CENTER);
	}
	public static void autoCloseableSuccessNotification(String captionKey,Integer duration, Object... params) {
		autoCloseableCustomNotication(UcmdbI18NProvider.getTranslation(captionKey, params),"",
				NotificationVariant.LUMO_SUCCESS, VaadinIcon.INFO_CIRCLE.create(),duration);
		}
	public static void autoCloseableErrorNotification(String captionKey,Integer duration, Object... params) {
		autoCloseableCustomNotication(UcmdbI18NProvider.getTranslation(captionKey, params),"",
				NotificationVariant.LUMO_ERROR, VaadinIcon.INFO_CIRCLE.create(),duration);
		}
	public static void autoCloseablePrimaryNotification(String captionKey,Integer duration, Object... params) {
		autoCloseableCustomNotication(UcmdbI18NProvider.getTranslation(captionKey, params),"",
				NotificationVariant.LUMO_PRIMARY, VaadinIcon.INFO_CIRCLE.create(),duration);
		}
	private static void createCustomNotication(String caption, String desc, NotificationVariant variant, Icon icon) {
        notification = new Notification();

		Div header = new Div(new Text(caption));
		header.getStyle().set("font-weight", "600");

		Div info = new Div(header, new Div(new Text(desc)));
		info.getStyle().set("font-size", "var(--lumo-font-size-s)").set("color", "white");

		HorizontalLayout layout = new HorizontalLayout(icon, info, createCloseBtn(notification));
		layout.setAlignItems(Alignment.CENTER);

		notification.add(layout);
		notification.setPosition(Position.TOP_CENTER);
		notification.addThemeVariants(variant);
		notification.open();
	}
	private static void autoCloseableCustomNotication(String caption, String desc, NotificationVariant variant, Icon icon,int duration) {
        notification = new Notification();

		Div header = new Div(new Text(caption));
		header.getStyle().set("font-weight", "600");

		Div info = new Div(header, new Div(new Text(desc)));
		info.getStyle().set("font-size", "var(--lumo-font-size-s)").set("color", "white");

		HorizontalLayout layout = new HorizontalLayout(icon, info);
		layout.setAlignItems(Alignment.CENTER);

		notification.add(layout);
		notification.setPosition(Position.TOP_CENTER);
		notification.addThemeVariants(variant);
		notification.setDuration(duration);
		notification.open();
	}
	private static Button createCloseBtn(Notification notification) {
		Button closeBtn = new Button(VaadinIcon.CLOSE_SMALL.create(), clickEvent -> notification.close());
		closeBtn.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);

		return closeBtn;
	}

	public static void removeAll() {
		if(instance!=null)
            instance.removeAll();		
	}

	public static void showNotification(String captionKey, NotificationVariant notifVariant,Object...params) {
		autoCloseableCustomNotication(UcmdbI18NProvider.getTranslation(captionKey, params),"",
				notifVariant, VaadinIcon.INFO_CIRCLE.create(),2500);
		
		
	}

	public static void autoClosebleWarningNotification(String captionKey, int duration,Object ... params) {
		autoCloseableCustomNotication(UcmdbI18NProvider.getTranslation(captionKey, params),"",
				NotificationVariant.LUMO_CONTRAST, VaadinIcon.INFO_CIRCLE.create(),duration);
	
		
	}
}
